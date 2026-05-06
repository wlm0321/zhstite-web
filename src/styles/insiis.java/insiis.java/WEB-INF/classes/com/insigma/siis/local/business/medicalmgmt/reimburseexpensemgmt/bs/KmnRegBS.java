/*     */ package WEB.com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs.KmnRegDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.entity.Kc44;
/*     */ import com.insigma.siis.local.business.ygzwutil.bs.YgBS;
/*     */ import com.insigma.siis.local.business.ygzwutil.bs.YgDTO;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class KmnRegBS
/*     */   extends BSSupport
/*     */ {
/*     */   public void save(KmnRegDTO kmndto) throws AppException {
/*  23 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/*  25 */     if (kmndto.getAaz237().longValue() <= 0L) {
/*  26 */       boolean isExists = checkRepeat(kmndto.getAae030(), kmndto.getAae031(), kmndto.getAac001());
/*  27 */       if (!isExists) {
/*  28 */         throw new AppException("瑕佹柊澧炵殑鏁版嵁涓庣幇鏈夋暟鎹殑鏃堕棿瀛樺湪閲嶅彔");
/*     */       }
/*     */     } 
/*  31 */     Kc44 kc44 = new Kc44();
/*  32 */     CopyIgnoreProperty.copy(kmndto, kc44);
/*  33 */     if (kc44.getaaz237().longValue() == 0L) {
/*  34 */       kc44.setaaz237(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ237"))));
/*     */     }
/*  36 */     kc44.setAae016("1");
/*  37 */     kc44.setAae100("1");
/*  38 */     kc44.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/*  39 */     kc44.setAae036(HBUtil.getSysdate());
/*  40 */     sess.saveOrUpdate(kc44);
/*     */   }
/*     */   public void save2(KmnRegDTO kmndto) throws Exception {
/*  43 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/*  45 */     if (kmndto.getAaz237().longValue() <= 0L) {
/*  46 */       boolean isExists = checkRepeat(kmndto.getAae030(), kmndto.getAae031(), kmndto.getAac001());
/*  47 */       if (!isExists) {
/*  48 */         throw new AppException("瑕佹柊澧炵殑鏁版嵁涓庣幇鏈夋暟鎹殑鏃堕棿瀛樺湪閲嶅彔");
/*     */       }
/*     */     } 
/*  51 */     Long aaz002 = null;
/*     */     try {
/*  53 */       aaz002 = BusinessLogBS.initializeBusLog("A20151", "1");
/*  54 */     } catch (Exception e) {
/*  55 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!", e);
/*     */     } 
/*  57 */     Kc44 kc44 = new Kc44();
/*  58 */     CopyIgnoreProperty.copy(kmndto, kc44);
/*  59 */     YgBS bs = new YgBS();
/*  60 */     YgDTO ygdto = new YgDTO();
/*  61 */     ygdto.setAaa121("A20151");
/*  62 */     ygdto.setFunctionid("3a5adbefddb3b5d87a54c2e9af64444f");
/*  63 */     ygdto.setAac001(kc44.getaac001().toString());
/*  64 */     ygdto.setSyncStatus("I");
/*  65 */     ygdto.setEae024("0");
/*  66 */     ygdto.setFromdata("0");
/*  67 */     ygdto.setSystemid("004");
/*     */     
/*  69 */     if (kmndto.getFlag().equals("0")) {
/*  70 */       if (kc44.getaaz237().longValue() == 0L) {
/*  71 */         kc44.setaaz237(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ237"))));
/*     */       }
/*  73 */       ygdto.setSyncStatus("I");
/*  74 */       ygdto.setEae024("0");
/*  75 */       kc44.setAae016("0");
/*  76 */       kc44.setAae100("0");
/*  77 */       kc44.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/*  78 */       kc44.setAae036(HBUtil.getSysdate());
/*  79 */       sess.saveOrUpdate(kc44);
/*  80 */     }  if (kmndto.getFlag().equals("3")) {
/*  81 */       if (kc44.getaaz237().longValue() == 0L) {
/*  82 */         kc44.setaaz237(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ237"))));
/*     */       }
/*  84 */       ygdto.setSyncStatus("U");
/*  85 */       ygdto.setEae024("1");
/*  86 */       kc44.setAae016("0");
/*  87 */       kc44.setAae100("3");
/*  88 */       kc44.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/*  89 */       kc44.setAae036(HBUtil.getSysdate());
/*  90 */       sess.saveOrUpdate(kc44);
/*     */     } 
/*  92 */     if (kmndto.getFlag().equals("4")) {
/*  93 */       if (kc44.getaaz237().longValue() == 0L) {
/*  94 */         kc44.setaaz237(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ237"))));
/*     */       }
/*  96 */       ygdto.setSyncStatus("D");
/*  97 */       ygdto.setEae024("2");
/*  98 */       kc44.setAae016("0");
/*  99 */       kc44.setAae100("4");
/* 100 */       kc44.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 101 */       kc44.setAae036(HBUtil.getSysdate());
/* 102 */       sess.saveOrUpdate(kc44);
/*     */     } 
/* 104 */     bs.shouli(ygdto);
/*     */   }
/*     */   public void save3(KmnRegDTO kmndto) throws Exception {
/* 107 */     HBSession sess = HBUtil.getHBSession();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 125 */     Long aaz002 = null;
/*     */     try {
/* 127 */       aaz002 = BusinessLogBS.initializeBusLog("A20152", "1");
/* 128 */     } catch (Exception e) {
/* 129 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!", e);
/*     */     } 
/* 131 */     YgBS bs = new YgBS();
/* 132 */     YgDTO ygdto = new YgDTO();
/* 133 */     ygdto.setAaa121("A20152");
/* 134 */     ygdto.setFunctionid("5293D3E6D787C5BE9699E4CDF25B4344");
/*     */     
/* 136 */     ygdto.setSyncStatus("I");
/* 137 */     ygdto.setEae024("0");
/* 138 */     ygdto.setFromdata("0");
/* 139 */     ygdto.setSystemid("005");
/*     */     
/* 141 */     List<Kc44> li = sess.createQuery("from Kc44 where AAZ237 in(" + kmndto.getAaz237ff() + ")").list();
/* 142 */     for (int i = 0; i < li.size(); i++) {
/* 143 */       ygdto.setAac001(((Kc44)li.get(i)).getaac001().toString());
/* 144 */       if (kmndto.getAae100().equals("1") && ((Kc44)li.get(i)).getAae100().equals("4")) {
/* 145 */         ((Kc44)li.get(i)).setAae100("0");
/* 146 */         ((Kc44)li.get(i)).setAae016("1");
/*     */       } 
/* 148 */       if (kmndto.getAae100().equals("0") && ((Kc44)li.get(i)).getAae100().equals("4")) {
/* 149 */         ((Kc44)li.get(i)).setAae100("1");
/* 150 */         ((Kc44)li.get(i)).setAae016("1");
/*     */       } 
/* 152 */       if (!((Kc44)li.get(i)).getAae100().equals("4")) {
/* 153 */         ((Kc44)li.get(i)).setAae100(kmndto.getAae100());
/* 154 */         ((Kc44)li.get(i)).setAae016("1");
/*     */       } 
/* 156 */       sess.update(li.get(i));
/* 157 */       bs.banli(ygdto);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void delete(KmnRegDTO kmndto) throws AppException {
/* 166 */     HBSession sess = HBUtil.getHBSession();
/* 167 */     Kc44 kc44 = (Kc44)sess.get(Kc44.class, kmndto.getAaz237());
/* 168 */     kc44.setAae016("2");
/* 169 */     kc44.setAae100("0");
/* 170 */     kc44.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 171 */     kc44.setAae036(HBUtil.getSysdate());
/* 172 */     sess.update(kc44);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean checkRepeat(String aae030, String aae031, Long aac001) throws AppException {
/* 184 */     HBSession sess = HBUtil.getHBSession();
/* 185 */     boolean isExists = true;
/* 186 */     StringBuffer hql = new StringBuffer();
/* 187 */     hql.append("from Kc44 a where aae100='1' and aae016='1' and  (");
/* 188 */     hql.append("    (a.aae030<=" + aae030 + " and a.aae031>=" + aae030 + ")");
/* 189 */     hql.append(" or (a.aae030<=" + aae031 + " and a.aae031>=" + aae031 + ")");
/* 190 */     hql.append(" or (a.aae030>=" + aae030 + " and a.aae031<=" + aae031 + ")");
/* 191 */     hql.append(" ) ");
/* 192 */     if (aac001 != null && aac001.longValue() > 0L) {
/* 193 */       hql.append(" and a.aac001 = '" + aac001 + "'");
/*     */     }
/* 195 */     List<Kc44> list = sess.createQuery(hql.toString()).list();
/* 196 */     if (list.size() > 0) {
/* 197 */       isExists = false;
/*     */     }
/* 199 */     return isExists;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\reimburseexpensemgmt\bs\KmnRegBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
