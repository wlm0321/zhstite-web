/*     */ package WEB.com.insigma.siis.local.business.cooperativemedicalcare.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac02;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.entity.Ac24;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.cooperativemedicalcare.entity.Acn2;
/*     */ import com.insigma.siis.local.business.cooperativemedicalcare.entity.Acn3;
/*     */ import com.insigma.siis.local.business.medicalmgmt.blacklistmgmt.entity.Kc51;
/*     */ import com.insigma.siis.local.business.transfer.entity.IC01B;
/*     */ import com.insigma.siis.local.module.cooperativemedicalcare.treatmenttimechange.TreatmentTimeChangeDTO;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class TreatmentTimeChangeBS
/*     */   extends BSSupport
/*     */ {
/*     */   private Long aaz308_2;
/*     */   
/*     */   public Long getAaz308_2() {
/*  33 */     return this.aaz308_2;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setAaz308_2(Long aaz308_2) {
/*  38 */     this.aaz308_2 = aaz308_2;
/*     */   }
/*     */ 
/*     */   
/*     */   public void save(TreatmentTimeChangeDTO dto) throws AppException {
/*  43 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/*  45 */     if (dto.getEkz004() != null && !"".equals(dto.getEkz004()) && dto.getAae030() != null && dto.getAae030().longValue() > 0L) {
/*     */       
/*  47 */       Query queryKc51 = sess.createQuery("from Kc51 where ekz004=:ekz004 and aae100='1' ");
/*  48 */       queryKc51.setLong("ekz004", dto.getEkz004().longValue());
/*  49 */       List<Kc51> kc51List = queryKc51.list();
/*  50 */       if (kc51List.size() == 1)
/*  51 */       { if (((Kc51)kc51List.get(0)).getAae030().longValue() - dto.getAae030().longValue() == 0L && ((Kc51)kc51List.get(0)).getAae031().longValue() - dto.getAae031().longValue() == 0L) {
/*  52 */           throw new AppException("淇敼鐨勫緟閬囨椂闂村拰鍘熸潵鐨勭浉鍚岋紝涓嶉渶瑕佷繚瀛?);
/*     */         }
/*  54 */         if (((Kc51)kc51List.get(0)).getAae030().longValue() > dto.getAae031().longValue()) {
/*  55 */           throw new AppException("淇敼鐨勫緟閬囧紑濮嬫椂闂村ぇ浜庡緟閬囩粨鏉熸椂闂?);
/*     */         }
/*  57 */         Kc51 kc51 = new Kc51();
/*  58 */         CopyIgnoreProperty.copy(kc51List.get(0), kc51);
/*  59 */         ((Kc51)kc51List.get(0)).setAae100("0");
/*  60 */         sess.update(kc51List.get(0));
/*     */         
/*  62 */         kc51.setEkz004(Long.valueOf(HBUtil.getSequence("SQ_EKZ004")));
/*  63 */         kc51.setAae030(dto.getAae030());
/*  64 */         kc51.setAae031(dto.getAae031());
/*  65 */         kc51.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/*  66 */         kc51.setAae036(HBUtil.getSysdate());
/*  67 */         IC01B ic01b = new IC01B();
/*  68 */         ic01b.setAac001((String)kc51.getAac001());
/*  69 */         ic01b.setAaz002(dto.getAaz002());
/*  70 */         ic01b.setAaz308(dto.getAaz308());
/*  71 */         ic01b.setAaz340("Kc51");
/*  72 */         ic01b.setAaz341((String)kc51.getEkz004());
/*  73 */         kc51.setAae100("0");
/*  74 */         sess.save(ic01b);
/*     */         
/*  76 */         sess.save(kc51); }
/*  77 */       else { if (kc51List.size() > 1)
/*  78 */           throw new AppException("鑾峰彇浜哄憳寰呴亣淇℃伅鏈夎"); 
/*  79 */         if (kc51List.size() < 0) {
/*  80 */           throw new AppException("鑾峰彇浜哄憳寰呴亣淇℃伅鏈夎");
/*     */         } }
/*     */ 
/*     */ 
/*     */       
/*  85 */       Query ac02Query = sess.createQuery(" from Ac02 where aac001=:aac001 and aae140='25'");
/*  86 */       ac02Query.setLong("aac001", dto.getAac001().longValue());
/*  87 */       List<Ac02> ac02List = ac02Query.list();
/*  88 */       Ac02 ac02 = null;
/*  89 */       if (ac02List.size() > 0) {
/*  90 */         ac02 = ac02List.get(0);
/*     */         
/*  92 */         if (Long.valueOf(dto.getAae030().toString().trim().substring(0, 6)).longValue() < Long.valueOf(ac02.getAae030().toString().trim().substring(0, 6)).longValue()) {
/*  93 */           Long aaz308 = null;
/*     */           try {
/*  95 */             aaz308 = BusinessLogBS.initializeBusEvent(dto.getAaz002(), "AC21");
/*  96 */           } catch (Exception exception) {}
/*     */ 
/*     */           
/*  99 */           Ac24 ac24 = new Ac24();
/* 100 */           ac24.setAaz162(Long.valueOf(HBUtil.getSequence("SQ_AAZ162")));
/* 101 */           ac24.setAaz308(aaz308);
/* 102 */           ac24.setEae001("AC02");
/* 103 */           ac24.setAae122("aae030");
/* 104 */           ac24.setAae123(ac02.getAae030().toString());
/* 105 */           ac24.setAae124(dto.getAae030().toString().substring(0, 6).trim());
/* 106 */           ac24.setAae121("寮€濮嬫棩鏈?);
/* 107 */           sess.save(ac24);
/*     */           
/* 109 */           Ac24 ac24_2 = new Ac24();
/* 110 */           ac24_2.setAaz162(Long.valueOf(HBUtil.getSequence("SQ_AAZ162")));
/* 111 */           ac24_2.setAaz308(aaz308);
/* 112 */           ac24_2.setEae001("AC02");
/* 113 */           ac24_2.setAae122("aab050");
/* 114 */           ac24_2.setAae123(ac02.getAab050().toString());
/* 115 */           ac24_2.setAae124(dto.getAae030().toString().substring(0, 6).trim());
/* 116 */           ac24_2.setAae121("鍙備繚鏃ユ湡");
/* 117 */           sess.save(ac24_2);
/*     */           
/* 119 */           Ac24 ac24_3 = new Ac24();
/* 120 */           ac24_3.setAaz162(Long.valueOf(HBUtil.getSequence("SQ_AAZ162")));
/* 121 */           ac24_3.setAaz308(aaz308);
/* 122 */           ac24_3.setEae001("AC02");
/* 123 */           ac24_3.setAae122("aac033");
/* 124 */           ac24_3.setAae123(ac02.getAac033().toString());
/* 125 */           ac24_3.setAae124(String.valueOf(Long.valueOf(dto.getAae030().toString().substring(0, 6).trim()).longValue() * 100L + 1L));
/* 126 */           ac24_3.setAae121("棣栨鍙備繚鏃ユ湡");
/* 127 */           sess.save(ac24_3);
/*     */           
/* 129 */           Ac24 ac24_4 = new Ac24();
/* 130 */           ac24_4.setAaz162(Long.valueOf(HBUtil.getSequence("SQ_AAZ162")));
/* 131 */           ac24_4.setAaz308(aaz308);
/* 132 */           ac24_4.setEae001("AC02");
/* 133 */           ac24_4.setAae122("aae206");
/* 134 */           ac24_4.setAae123(ac02.getAae206().toString());
/* 135 */           ac24_4.setAae124(dto.getAae030().toString().substring(0, 6).trim());
/* 136 */           ac24_4.setAae121("璐︽埛寤虹珛骞存湀");
/* 137 */           sess.save(ac24_4);
/*     */           
/* 139 */           Ac24 ac24_5 = new Ac24();
/* 140 */           ac24_5.setAaz162(Long.valueOf(HBUtil.getSequence("SQ_AAZ162")));
/* 141 */           ac24_5.setAaz308(aaz308);
/* 142 */           ac24_5.setEae001("AC02");
/* 143 */           ac24_5.setAae122("aac001");
/* 144 */           ac24_5.setAae123(ac02.getAac001().toString().trim());
/* 145 */           ac24_5.setAae124("0");
/* 146 */           ac24_5.setAae121("  ");
/* 147 */           sess.save(ac24_5);
/*     */         } 
/*     */       } else {
/* 150 */         throw new AppException("鑾峰彇浜哄憳鍙備繚鍏崇郴鍑洪敊");
/*     */       } 
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 157 */     if (dto.getEac167() != null && !"".equals(dto.getEac167()) && dto.getEac168() != null && !"".equals(dto.getEac168())) {
/* 158 */       Query queryAcn2 = sess.createQuery("from Acn2 where aac001=:aac001");
/* 159 */       queryAcn2.setLong("aac001", dto.getAac001().longValue());
/* 160 */       List<Acn2> acn2List = queryAcn2.list();
/* 161 */       if (acn2List.size() > 0) {
/* 162 */         if (dto.getEac167().equals(((Acn2)acn2List.get(0)).getEac167()) && dto.getEac168().equals(((Acn2)acn2List.get(0)).getEac168())) {
/* 163 */           throw new AppException("鍙備繚绫诲瀷鍜屽師鍥?涓?绯荤粺涓凡鏈夌殑鏁版嵁鐩稿悓璇ュ唴瀹逛笉闇€瑕佷繚瀛?);
/*     */         }
/* 165 */         Acn3 acn3 = new Acn3();
/* 166 */         CopyIgnoreProperty.copy(acn2List.get(0), acn3);
/* 167 */         acn3.setAaz308(dto.getAaz308());
/* 168 */         sess.save(acn3);
/*     */         
/* 170 */         ((Acn2)acn2List.get(0)).setEac167(dto.getEac167());
/* 171 */         ((Acn2)acn2List.get(0)).setEac168(dto.getEac168());
/* 172 */         sess.update(acn2List.get(0));
/*     */       } else {
/*     */         
/* 175 */         throw new AppException("鑾峰彇璇ヤ汉鍛樼殑鍚堜綔鍖荤枟淇℃伅鍑洪敊");
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void audit() throws AppException {
/* 182 */     HBSession sess = HBUtil.getHBSession();
/* 183 */     Query queryAc24 = sess.createQuery("from Ac24 where aaz308=:aaz308");
/* 184 */     queryAc24.setLong("aaz308", this.aaz308_2.longValue());
/* 185 */     List<Ac24> ac24Lst = queryAc24.list();
/*     */     
/* 187 */     String aae030 = null;
/* 188 */     String aab050 = null;
/* 189 */     String aac033 = null;
/* 190 */     String aae206 = null;
/* 191 */     String aac001 = null;
/* 192 */     if (ac24Lst.size() > 0) {
/* 193 */       for (int i = 0; i < ac24Lst.size(); i++) {
/* 194 */         if ("AC02".equals(((Ac24)ac24Lst.get(i)).getEae001().trim()) && "aae030".equals(((Ac24)ac24Lst.get(i)).getAae122().trim())) {
/* 195 */           aae030 = ((Ac24)ac24Lst.get(i)).getAae124();
/*     */         }
/* 197 */         if ("AC02".equals(((Ac24)ac24Lst.get(i)).getEae001().trim()) && "aab050".equals(((Ac24)ac24Lst.get(i)).getAae122().trim())) {
/* 198 */           aab050 = ((Ac24)ac24Lst.get(i)).getAae124();
/*     */         }
/* 200 */         if ("AC02".equals(((Ac24)ac24Lst.get(i)).getEae001().trim()) && "aac033".equals(((Ac24)ac24Lst.get(i)).getAae122().trim())) {
/* 201 */           aac033 = ((Ac24)ac24Lst.get(i)).getAae124();
/*     */         }
/* 203 */         if ("AC02".equals(((Ac24)ac24Lst.get(i)).getEae001().trim()) && "aae206".equals(((Ac24)ac24Lst.get(i)).getAae122().trim())) {
/* 204 */           aae206 = ((Ac24)ac24Lst.get(i)).getAae124();
/*     */         }
/* 206 */         if ("AC02".equals(((Ac24)ac24Lst.get(i)).getEae001().trim()) && "aac001".equals(((Ac24)ac24Lst.get(i)).getAae122().trim())) {
/* 207 */           aac001 = ((Ac24)ac24Lst.get(i)).getAae123();
/*     */         }
/*     */       } 
/*     */     } else {
/* 211 */       throw new AppException("鑾峰彇浜哄憳鍙備繚鐧昏浜嬩欢鍑洪敊");
/*     */     } 
/*     */     
/* 214 */     Query queryAc02 = sess.createQuery(" from Ac02 where aac001=:aac001 and aae140='25'");
/* 215 */     queryAc02.setLong("aac001", Long.valueOf(aac001).longValue());
/* 216 */     List<Ac02> ac02List = queryAc02.list();
/* 217 */     if (ac02List.size() > 0) {
/* 218 */       Ac02 ac02 = ac02List.get(0);
/* 219 */       ac02.setAaz308(this.aaz308_2);
/* 220 */       ac02.setAab050(Long.valueOf(aab050.trim()));
/* 221 */       ac02.setAac033(Long.valueOf(aac033.trim()));
/* 222 */       ac02.setAae206(Long.valueOf(aae206.trim()));
/* 223 */       ac02.setAae030(Long.valueOf(aae030.trim()));
/* 224 */       sess.update(ac02);
/*     */     } else {
/* 226 */       throw new AppException("鑾峰彇浜哄憳鍙備繚鍏崇郴鍑洪敊");
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\cooperativemedicalcare\bs\TreatmentTimeChangeBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
