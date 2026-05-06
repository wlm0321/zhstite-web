/*     */ package WEB.com.insigma.siis.local.business.ruralmgmt.nonghebingju;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac02;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac10;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac60;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac60Id;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac61;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac82;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac83;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.entity.Icn1;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.entity.Icn2;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.entity.Icn2Id;
/*     */ import com.insigma.siis.local.business.transfer.util.DateFactory;
/*     */ import com.insigma.siis.local.module.ruralmgmt.NongBHeJuBpl.NongBHeJuBplForm;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.util.Date;
/*     */ import java.util.List;
/*     */ import net.sf.json.JSONArray;
/*     */ import net.sf.json.JSONObject;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class NongBHeJuBplBS
/*     */ {
/*     */   public void save(NongBHeJuBplForm from) throws AppException {
/*  33 */     JSONArray jList = JSONArray.fromObject(from.getSaveDate());
/*     */     
/*  35 */     for (int i = 0; i < jList.size(); i++) {
/*  36 */       Long aac001; JSONObject jObj = jList.getJSONObject(i);
/*     */       
/*  38 */       if (jObj.containsKey("aac001")) {
/*  39 */         aac001 = Long.valueOf(Long.parseLong(jObj.getString("aac001")));
/*     */       } else {
/*  41 */         throw new AppException("閿欒鏁版嵁" + i);
/*     */       } 
/*  43 */       hexin(aac001);
/*     */     } 
/*     */   }
/*     */   
/*     */   public void hexin(Long aac001) throws AppException {
/*  48 */     HBSession sess = HBUtil.getHBSession();
/*  49 */     List<Ac60> li_n = sess.createQuery("from Ac60 where eae003='14' and aae116='0' and aac001=" + aac001).list();
/*  50 */     List<Ac60> li_n1 = sess.createQuery("from Ac60 where eae003 in('12') and aac001=" + aac001).list();
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  55 */     SysCal syscal = new SysCal();
/*  56 */     Ac10 ac10 = new Ac10();
/*  57 */     ac10.setAac001(aac001);
/*  58 */     ac10.setAac155("ICT001");
/*  59 */     ac10.setAac156("1");
/*  60 */     ac10.setAaz305(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ305"))));
/*  61 */     if (li_n.size() > 0) {
/*  62 */       List<Ac61> li_n61 = sess.createQuery("from Ac61 where aaa036 in('140001') and aac001=" + aac001).list();
/*  63 */       for (int j = 0; j < li_n61.size(); j++) {
/*     */ 
/*     */         
/*  66 */         Long aae042 = syscal.getPyym();
/*  67 */         Ac61 ac61 = new Ac61();
/*  68 */         CopyIgnoreProperty.copy(li_n61.get(j), ac61);
/*  69 */         ac61.setAaa036("140010");
/*  70 */         ac61.setAaz179(Long.valueOf(Long.parseLong(HBUtil.getSequence("sq_aaz179"))));
/*  71 */         ac61.setAae041(aae042);
/*  72 */         if (aae042.longValue() % 100L == 1L) {
/*  73 */           aae042 = Long.valueOf(aae042.longValue() - 89L);
/*     */         } else {
/*  75 */           aae042 = Long.valueOf(aae042.longValue() - 1L);
/*     */         } 
/*  77 */         ((Ac61)li_n61.get(j)).setAae042(aae042);
/*  78 */         sess.update(li_n61.get(j));
/*  79 */         if (((Ac61)li_n61.get(j)).getAae041().longValue() >= aae042.longValue()) {
/*  80 */           ((Ac61)li_n61.get(j)).setAae013("褰撴湀杞眳淇?);
/*     */         }
/*  82 */         sess.save(ac61);
/*     */       } 
/*  84 */       ((Ac60)li_n.get(0)).setAae116("2");
/*  85 */       sess.update(li_n.get(0));
/*  86 */       if (li_n1.size() <= 0) {
/*  87 */         ac10.setAac156("2");
/*  88 */         List<Ac02> li_ac02 = sess.createQuery("from Ac02 where aae140='12' and aac008='1' and aac001=" + aac001).list();
/*  89 */         Long aaz308 = Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ308")));
/*  90 */         Long aaz002 = Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ002")));
/*  91 */         Long date = DateFactory.DateTranLong8(new Date());
/*  92 */         Icn1 icn1 = new Icn1();
/*  93 */         icn1.setAaz308(aaz308);
/*  94 */         icn1.setAaz002(aaz002);
/*  95 */         icn1.setAae002(Long.valueOf(date.longValue() / 100L));
/*  96 */         icn1.setAac001(aac001);
/*  97 */         icn1.setAae140("12");
/*  98 */         icn1.setAae199(((Ac60)li_n.get(0)).getAaz001());
/*  99 */         icn1.setAae201(Long.valueOf(0L));
/* 100 */         icn1.setAic162(new Date());
/* 101 */         icn1.setEnc001("00");
/* 102 */         icn1.setEae007(Long.valueOf(date.longValue() / 100L));
/* 103 */         icn1.setEae008(null);
/* 104 */         icn1.setAac022(Long.valueOf(0L));
/* 105 */         icn1.setAic165(Double.valueOf(0.0D));
/* 106 */         icn1.setEnc002(Double.valueOf(0.0D));
/* 107 */         icn1.setEnc003(Double.valueOf(0.0D));
/* 108 */         icn1.setEnc004(Double.valueOf(0.0D));
/* 109 */         icn1.setEnc005(Double.valueOf(0.0D));
/* 110 */         icn1.setEnc006(Double.valueOf(0.0D));
/* 111 */         icn1.setEic009(Double.valueOf(0.0D));
/* 112 */         icn1.setAic167(Double.valueOf(0.0D));
/* 113 */         icn1.setEac062(Long.valueOf(0L));
/* 114 */         icn1.setEac063(Double.valueOf(0.0D));
/* 115 */         icn1.setEnc010("2");
/* 116 */         icn1.setEie002("0");
/*     */ 
/*     */         
/* 119 */         if (li_ac02.size() > 0) {
/* 120 */           Ac60 ac60 = new Ac60();
/* 121 */           CopyIgnoreProperty.copy(li_n.get(0), ac60);
/* 122 */           ac60.setAaz159(((Ac02)li_ac02.get(0)).getAaz159());
/* 123 */           ac60.getId().setEae003(((Ac02)li_ac02.get(0)).getAae140());
/* 124 */           ac60.getId().setAac001(((Ac02)li_ac02.get(0)).getAac001());
/* 125 */           sess.save(ac60);
/* 126 */           icn1.setAaz159(((Ac02)li_ac02.get(0)).getAaz159());
/*     */         } else {
/* 128 */           Ac02 ac02 = new Ac02();
/* 129 */           List<Ac01> li_ac01 = sess.createQuery("from Ac01 where aac001=" + aac001).list();
/* 130 */           if (li_ac01.size() > 0) {
/*     */             
/* 132 */             Long aaz159 = Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ159")));
/* 133 */             icn1.setAaz159(aaz159);
/* 134 */             ac02.setAaa027(((Ac01)li_ac01.get(0)).getAab301());
/* 135 */             ac02.setAab050(date);
/* 136 */             ac02.setAac001(aac001);
/* 137 */             ac02.setAac008("1");
/* 138 */             ac02.setAac033(date);
/* 139 */             ac02.setAae002(Long.valueOf(date.longValue() / 100L));
/* 140 */             ac02.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 141 */             ac02.setAae030(date);
/* 142 */             ac02.setAae036(new Date());
/* 143 */             ac02.setAae140("12");
/* 144 */             ac02.setAae206(Long.valueOf(date.longValue() / 100L));
/* 145 */             ac02.setAaz159(aaz159);
/* 146 */             ac02.setAaz308(aaz308);
/* 147 */             ac02.setAic001(Long.valueOf(0L));
/* 148 */             ac02.setEac070("2");
/* 149 */             ac02.setEac086("1");
/* 150 */             ac02.setEaz132("1");
/* 151 */             sess.save(ac02);
/* 152 */             List<Ac20> li_ac20 = sess.createQuery("from Ac20 where aae140='12' and aac001=" + aac001).list();
/* 153 */             if (li_ac20.size() > 0) {
/* 154 */               ((Ac20)li_ac20.get(0)).setAac031("1");
/* 155 */               sess.update(li_ac20.get(0));
/*     */             } else {
/* 157 */               Ac20 ac20 = new Ac20();
/* 158 */               ac20.setAaa027(((Ac01)li_ac01.get(0)).getAab301());
/* 159 */               ac20.setAab033("1");
/* 160 */               ac20.setAac001(aac001);
/* 161 */               ac20.setAac013("3");
/* 162 */               ac20.setAac031("1");
/* 163 */               ac20.setAae002(Long.valueOf(date.longValue() / 100L));
/* 164 */               ac20.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 165 */               ac20.setAae030(date);
/* 166 */               ac20.setAae036(new Date());
/* 167 */               ac20.setAae140("12");
/*     */               
/* 169 */               ac20.setAaz001(((Ac60)li_n.get(0)).getAaz001());
/* 170 */               ac20.setAaz157(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ157"))));
/* 171 */               ac20.setAaz159(aaz159);
/* 172 */               ac20.setAaz289(Long.valueOf(0L));
/* 173 */               ac20.setAaz308(aaz308);
/* 174 */               ac20.setAic020(Double.valueOf(0.0D));
/* 175 */               ac20.setEac066("70");
/* 176 */               ac20.setEaz132("1");
/* 177 */               ac20.setEzd001("00");
/* 178 */               sess.save(ac20);
/*     */             } 
/* 180 */             Ac60 ac60 = new Ac60();
/* 181 */             CopyIgnoreProperty.copy(li_n.get(0), ac60);
/* 182 */             ac60.setAae116("0");
/* 183 */             ac60.setEae008(null);
/* 184 */             ac60.setAaz159(aaz159);
/* 185 */             Ac60Id id = new Ac60Id();
/* 186 */             id.setEae003("12");
/* 187 */             id.setAac001(aac001);
/* 188 */             ac60.setId(id);
/* 189 */             sess.save(ac60);
/*     */           } 
/*     */         } 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 196 */         List<Icn2> li_icn2 = sess.createQuery("from Icn2 a where a.id.aae140='12' and a.id.aac001=" + aac001).list();
/* 197 */         if (li_icn2.size() <= 0)
/*     */         {
/*     */           
/* 200 */           Icn2 icn2 = new Icn2();
/* 201 */           Icn2Id id = new Icn2Id();
/* 202 */           CopyIgnoreProperty.copy(icn1, icn2);
/* 203 */           id.setAac001(aac001);
/* 204 */           id.setAae140("12");
/* 205 */           icn2.setId(id);
/* 206 */           sess.save(icn1);
/* 207 */           sess.save(icn2);
/*     */         
/*     */         }
/*     */ 
/*     */       
/*     */       }
/*     */     
/*     */     }
/*     */     else {
/*     */       
/* 217 */       throw new AppException(aac001 + "璇ヤ汉鍛樻病鏈夊啘淇濆緟閬?);
/*     */     } 
/* 219 */     List<Ac82> li_ac82 = sess.createQuery("from Ac82 where eae003='14' and aae002=" + syscal.getPyym() + " and aac001=" + aac001).list();
/* 220 */     if (li_ac82.size() > 0) {
/* 221 */       ((Ac82)li_ac82.get(0)).setEae003("12");
/* 222 */       if (li_n1.size() > 0) {
/* 223 */         ((Ac82)li_ac82.get(0)).setAae008(((Ac60)li_n1.get(0)).getAae008());
/* 224 */         ((Ac82)li_ac82.get(0)).setAae009(((Ac60)li_n1.get(0)).getAae009());
/* 225 */         ((Ac82)li_ac82.get(0)).setAae010(((Ac60)li_n1.get(0)).getAae010());
/* 226 */         ((Ac82)li_ac82.get(0)).setEaz049(((Ac60)li_n1.get(0)).getEaz049());
/*     */       } 
/* 228 */       sess.update(li_ac82.get(0));
/* 229 */       List<Ac83> li_ac83 = sess.createQuery("from Ac83 where eaz047=" + ((Ac82)li_ac82.get(0)).getEaz047()).list();
/* 230 */       for (int j = 0; j < li_ac83.size(); j++) {
/* 231 */         ((Ac83)li_ac83.get(j)).setAaa036("140010");
/* 232 */         sess.update(li_ac83.get(j));
/*     */       } 
/*     */     } 
/* 235 */     sess.save(ac10);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\ruralmgmt\nonghebingju\NongBHeJuBplBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
