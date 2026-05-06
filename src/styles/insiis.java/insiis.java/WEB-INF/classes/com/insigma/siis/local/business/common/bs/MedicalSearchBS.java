/*     */ package WEB.com.insigma.siis.local.business.common.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac60;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.business.common.entity.Sb_qzsr_card_mobile;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalorganizationmgmt.entity.Kc54;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseespecialexpensemgmt.entity.Kc55;
/*     */ import com.insigma.siis.local.module.medicalmgmt.reimburseexpense.BankInfoDTO;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ import org.hibernate.SQLQuery;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class MedicalSearchBS
/*     */   extends BSSupport
/*     */ {
/*     */   public String getTelToAcc001(Long aac001) throws AppException {
/*  29 */     HBSession sess = HBUtil.getHBSession();
/*  30 */     SQLQuery sQLQuery = sess.createSQLQuery("select b.name,b.mobile_no from Ac01 a,Sb_qzsr_card_mobile b where a.aae135=b.cert_no and b.clbz='1' and a.aac001=:aac001");
/*  31 */     sQLQuery.setLong("aac001", aac001.longValue());
/*  32 */     List<Object[]> lists = sQLQuery.list();
/*  33 */     if (lists.size() > 0) {
/*  34 */       Object[] obj = lists.get(0);
/*  35 */       if (obj != null && obj[1] != null && obj[1] != "") {
/*  36 */         return obj[1].toString();
/*     */       }
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  47 */     return "";
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getTelToAae135(String aae135) throws AppException {
/*  54 */     HBSession sess = HBUtil.getHBSession();
/*  55 */     Query query = sess.createQuery("from Sb_qzsr_card_mobile a where a.aae135=:aae135");
/*  56 */     query.setString("aae135", aae135);
/*  57 */     List<Sb_qzsr_card_mobile> lists = query.list();
/*  58 */     if (lists.size() > 0) {
/*  59 */       return ((Sb_qzsr_card_mobile)lists.get(0)).getMobile_no();
/*     */     }
/*  61 */     return "";
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public String getAae005dy(Long aac001) throws AppException {
/*  67 */     HBSession sess = HBUtil.getHBSession();
/*  68 */     Query query = sess.createQuery("from Ac60 a where a.id.eae003 in ('10','11','13') and a.id.aac001=:aac001");
/*  69 */     query.setLong("aac001", aac001.longValue());
/*  70 */     List<Ac60> lists = query.list();
/*  71 */     if (lists.size() > 0) {
/*  72 */       return ((Ac60)lists.get(0)).getAae005();
/*     */     }
/*  74 */     return "";
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public String getAae006dy(Long aac001) throws AppException {
/*  80 */     HBSession sess = HBUtil.getHBSession();
/*  81 */     Query query = sess.createQuery("from Ac60 a where a.id.eae003 in ('10','11','13') and a.id.aac001=:aac001");
/*  82 */     query.setLong("aac001", aac001.longValue());
/*  83 */     List<Ac60> lists = query.list();
/*  84 */     if (lists.size() > 0) {
/*  85 */       return ((Ac60)lists.get(0)).getAae006();
/*     */     }
/*  87 */     return "";
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public String getAae007dy(Long aac001) throws AppException {
/*  93 */     HBSession sess = HBUtil.getHBSession();
/*  94 */     Query query = sess.createQuery("from Ac60 a where a.id.eae003 in ('10','11','13') and a.id.aac001=:aac001");
/*  95 */     query.setLong("aac001", aac001.longValue());
/*  96 */     List<Ac60> lists = query.list();
/*  97 */     if (lists.size() > 0) {
/*  98 */       return ((Ac60)lists.get(0)).getAae007();
/*     */     }
/* 100 */     return "";
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getAae005zj(Long aac001) throws AppException {
/* 107 */     HBSession sess = HBUtil.getHBSession();
/* 108 */     Query query = sess.createQuery("from Ac01 a where a.aac001=:aac001");
/* 109 */     query.setLong("aac001", aac001.longValue());
/* 110 */     List<Ac01> lists = query.list();
/* 111 */     if (lists.size() > 0) {
/* 112 */       return ((Ac01)lists.get(0)).getAae005();
/*     */     }
/* 114 */     return "";
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public String getEac101zj(Long aac001) throws AppException {
/* 120 */     HBSession sess = HBUtil.getHBSession();
/* 121 */     Query query = sess.createQuery("from Ac01 a where a.aac001=:aac001");
/* 122 */     query.setLong("aac001", aac001.longValue());
/* 123 */     List<Ac01> lists = query.list();
/* 124 */     if (lists.size() > 0) {
/* 125 */       return ((Ac01)lists.get(0)).getEac101();
/*     */     }
/* 127 */     return "";
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getEac101yb(Long aac001) throws AppException {
/* 134 */     HBSession sess = HBUtil.getHBSession();
/* 135 */     Query query = sess.createQuery("from Kc55 a where a.aac001=:aac001");
/* 136 */     query.setLong("aac001", aac001.longValue());
/* 137 */     List<Kc55> lists = query.list();
/* 138 */     if (lists.size() > 0) {
/* 139 */       return ((Kc55)lists.get(0)).getEac101();
/*     */     }
/* 141 */     return "";
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public String getAae014yb(Long aac001) throws AppException {
/* 147 */     HBSession sess = HBUtil.getHBSession();
/* 148 */     Query query = sess.createQuery("from Kc55 a where a.aac001=:aac001");
/* 149 */     query.setLong("aac001", aac001.longValue());
/* 150 */     List<Kc55> lists = query.list();
/* 151 */     if (lists.size() > 0) {
/* 152 */       return ((Kc55)lists.get(0)).getAae014();
/*     */     }
/* 154 */     return "";
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getEac014(Long aac001) throws AppException {
/* 162 */     HBSession sess = HBUtil.getHBSession();
/* 163 */     Query query = sess.createQuery("from Kc54 a where a.aac001=:aac001 and aae100='1' and aae145='12'");
/* 164 */     query.setLong("aac001", aac001.longValue());
/* 165 */     List<Kc54> lists = query.list();
/* 166 */     if (lists.size() > 0) {
/* 167 */       return ((Kc54)lists.get(0)).getEac014();
/*     */     }
/* 169 */     return "";
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getEaz050(Long aac001) throws AppException {
/* 176 */     HBSession sess = HBUtil.getHBSession();
/* 177 */     Query query = sess.createQuery("from Kc54 a where a.aac001=:aac001 and aae100='1' and aae145='12'");
/* 178 */     query.setLong("aac001", aac001.longValue());
/* 179 */     List<Kc54> lists = query.list();
/* 180 */     if (lists.size() > 0) {
/* 181 */       return ((Kc54)lists.get(0)).getEaz050();
/*     */     }
/* 183 */     return "";
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public String getEaz049(Long aac001) throws AppException {
/* 189 */     HBSession sess = HBUtil.getHBSession();
/* 190 */     Query query = sess.createQuery("from Kc54 a where a.aac001=:aac001 and aae100='1' and aae145='12'");
/* 191 */     query.setLong("aac001", aac001.longValue());
/* 192 */     List<Kc54> lists = query.list();
/* 193 */     if (lists.size() > 0) {
/* 194 */       return ((Kc54)lists.get(0)).getEaz049();
/*     */     }
/* 196 */     return "";
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public String getAae010(Long aac001) throws AppException {
/* 202 */     HBSession sess = HBUtil.getHBSession();
/* 203 */     Query query = sess.createQuery("from Kc54 a where a.aac001=:aac001 and aae100='1' and aae145='12'");
/* 204 */     query.setLong("aac001", aac001.longValue());
/* 205 */     List<Kc54> lists = query.list();
/* 206 */     if (lists.size() > 0) {
/* 207 */       return ((Kc54)lists.get(0)).getAae010();
/*     */     }
/* 209 */     return "";
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public String getEac015(Long aac001) throws AppException {
/* 215 */     HBSession sess = HBUtil.getHBSession();
/* 216 */     Query query = sess.createQuery("from Kc54 a where a.aac001=:aac001 and aae100='1' and aae145='12' ");
/* 217 */     query.setLong("aac001", aac001.longValue());
/* 218 */     List<Kc54> lists = query.list();
/* 219 */     if (lists.size() > 0) {
/* 220 */       return ((Kc54)lists.get(0)).getEac015();
/*     */     }
/* 222 */     return "";
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getEac016(Long aac001) throws AppException {
/* 229 */     HBSession sess = HBUtil.getHBSession();
/* 230 */     Query query = sess.createQuery("from Kc54 a where a.aac001=:aac001 and aae100='1' and aae145='12'");
/* 231 */     query.setLong("aac001", aac001.longValue());
/* 232 */     List<Kc54> lists = query.list();
/* 233 */     if (lists.size() > 0) {
/* 234 */       return ((Kc54)lists.get(0)).getEac016();
/*     */     }
/* 236 */     return "";
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void updateTelInfo(Long aac001, String eac101, String aae014) throws AppException {
/* 247 */     HBSession sess = HBUtil.getHBSession();
/* 248 */     if ((eac101 != null && !"".equals(eac101)) || (aae014 != null && !"".equals(aae014))) {
/* 249 */       Query query = sess.createQuery("from Kc55 a where a.aac001=:aac001");
/* 250 */       query.setLong("aac001", aac001.longValue());
/* 251 */       List<Kc55> listsKc55 = query.list();
/* 252 */       if (listsKc55.size() > 0) {
/* 253 */         if (eac101 != null && !"".equals(eac101) && (((Kc55)listsKc55.get(0)).getEac101() == null || !((Kc55)listsKc55.get(0)).getEac101().equals(eac101))) {
/* 254 */           ((Kc55)listsKc55.get(0)).setEac101(eac101);
/*     */         }
/* 256 */         if (aae014 != null && !"".equals(aae014) && (((Kc55)listsKc55.get(0)).getAae014() == null || !((Kc55)listsKc55.get(0)).getAae014().equals(aae014))) {
/* 257 */           ((Kc55)listsKc55.get(0)).setAae014(aae014);
/*     */         }
/* 259 */         sess.update(listsKc55.get(0));
/*     */       } else {
/* 261 */         Kc55 kc55 = new Kc55();
/* 262 */         kc55.setAac001(aac001);
/* 263 */         kc55.setEkz041(Long.valueOf(HBUtil.getSequence("SQ_EKZ041")));
/* 264 */         if (eac101 != null && !"".equals(eac101)) {
/* 265 */           kc55.setEac101(eac101);
/*     */         }
/* 267 */         if (aae014 != null && !"".equals(aae014)) {
/* 268 */           kc55.setAae014(aae014);
/*     */         }
/* 270 */         sess.save(kc55);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getKc54Eac015(Long aac001) throws AppException {
/* 282 */     HBSession sess = HBUtil.getHBSession();
/* 283 */     Query queryKc54 = sess.createQuery("from Kc54 a where a.aac001=:aac001 and a.aae145='12' and a.aae100='1' ");
/* 284 */     queryKc54.setLong("aac001", aac001.longValue());
/* 285 */     List<Kc54> kc54Lists = queryKc54.list();
/* 286 */     if (kc54Lists.size() > 0) {
/* 287 */       return ((Kc54)kc54Lists.get(0)).getEac015();
/*     */     }
/* 289 */     return "";
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void saveEac015(Long aac001, String eac015) throws AppException {
/* 298 */     HBSession sess = HBUtil.getHBSession();
/* 299 */     if (eac015 != null && !"".equals(eac015)) {
/* 300 */       Query queryKc54 = sess.createQuery("from Kc54 a where a.aac001=:aac001 and a.aae145='12' and a.aae100='1'");
/* 301 */       queryKc54.setLong("aac001", aac001.longValue());
/* 302 */       List<Kc54> kc54Lists = queryKc54.list();
/* 303 */       if (kc54Lists.size() > 0) {
/* 304 */         if (((Kc54)kc54Lists.get(0)).getEac015() == null || "".equals(((Kc54)kc54Lists.get(0)).getEac015())) {
/* 305 */           Kc54 kc54 = new Kc54();
/* 306 */           CopyIgnoreProperty.copy(kc54Lists.get(0), kc54);
/* 307 */           kc54.setEke100(Long.valueOf(HBUtil.getSequence("SQ_EKE100")));
/* 308 */           kc54.setAae145("12");
/* 309 */           kc54.setEac015(eac015);
/* 310 */           kc54.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 311 */           kc54.setAae036(HBUtil.getSysdate());
/* 312 */           kc54.setAae036_2(null);
/* 313 */           sess.save(kc54);
/*     */           
/* 315 */           ((Kc54)kc54Lists.get(0)).setAae100("0");
/* 316 */           ((Kc54)kc54Lists.get(0)).setAae036_2(HBUtil.getSysdate());
/* 317 */           sess.update(kc54Lists.get(0));
/*     */         }
/* 319 */         else if (!eac015.equals(((Kc54)kc54Lists.get(0)).getEac015())) {
/* 320 */           Kc54 kc54 = new Kc54();
/* 321 */           CopyIgnoreProperty.copy(kc54Lists.get(0), kc54);
/* 322 */           kc54.setEke100(Long.valueOf(HBUtil.getSequence("SQ_EKE100")));
/* 323 */           kc54.setAae145("12");
/* 324 */           kc54.setEac015(eac015);
/* 325 */           kc54.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 326 */           kc54.setAae036(HBUtil.getSysdate());
/* 327 */           kc54.setAae036_2(null);
/* 328 */           sess.save(kc54);
/*     */           
/* 330 */           ((Kc54)kc54Lists.get(0)).setAae100("0");
/* 331 */           ((Kc54)kc54Lists.get(0)).setAae036_2(HBUtil.getSysdate());
/* 332 */           sess.update(kc54Lists.get(0));
/*     */         } 
/*     */       } else {
/* 335 */         Kc54 kc54 = new Kc54();
/* 336 */         kc54.setEke100(Long.valueOf(HBUtil.getSequence("SQ_EKE100")));
/* 337 */         kc54.setAac001(aac001);
/* 338 */         kc54.setAae145("12");
/* 339 */         kc54.setEac015(eac015);
/* 340 */         kc54.setAae100("1");
/* 341 */         kc54.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 342 */         kc54.setAae036(HBUtil.getSysdate());
/* 343 */         sess.save(kc54);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public BankInfoDTO getBankInfo(Long aac001, String eaz050) throws AppException {
/* 351 */     BankInfoDTO dto = new BankInfoDTO();
/* 352 */     HBSession sess = HBUtil.getHBSession();
/* 353 */     String sql = new String();
/* 354 */     sql = String.valueOf(sql) + " select aaa.aae145,aaa.eaz050,aaa.aae008,aaa.eaz049,aaa.aae009,aaa.aae010 from (select a.aae145,nvl(a.eaz050,'2') eaz050,a.aae008,a.eaz049,case when (a.aae009 is null or a.aae009 = '') then (select aa.aac003 from ac01 aa where aa.aac001=a.aac001) else a.aae009 end aae009,a.aae010  from kc54 a where a.aae145 in ('11','51') and a.aae100='1' and a.aac001=" + aac001 + ") aaa  ";
/* 355 */     if (eaz050 != null && !eaz050.equals("3")) {
/* 356 */       sql = String.valueOf(sql) + " where aaa.eaz050='" + eaz050 + "' ";
/*     */     }
/* 358 */     sql = String.valueOf(sql) + " order by aaa.eaz050";
/* 359 */     SQLQuery sQLQuery = sess.createSQLQuery(sql);
/* 360 */     if (sQLQuery.list().size() > 0) {
/* 361 */       Object[] obj = sQLQuery.list().get(0);
/* 362 */       dto.setAae145((String)obj[0]);
/* 363 */       dto.setEaz050((String)obj[1]);
/* 364 */       dto.setAae008((String)obj[2]);
/* 365 */       dto.setEaz049((String)obj[3]);
/* 366 */       dto.setAae009((String)obj[4]);
/* 367 */       dto.setAae010((String)obj[5]);
/* 368 */       checkBankCount(aac001, dto.getEaz050());
/*     */     } 
/* 370 */     return dto;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void checkBankCount(Long aac001, String eaz050) throws AppException {
/* 376 */     HBSession sess = HBUtil.getHBSession();
/* 377 */     String sql = "from Kc54 where aae145 in ('11','51') and aae100='1' ";
/* 378 */     sql = String.valueOf(sql) + " and aac001=" + aac001;
/* 379 */     if (eaz050.equals("1")) {
/* 380 */       sql = String.valueOf(sql) + " and eaz050='1' ";
/* 381 */     } else if (eaz050.equals("2")) {
/* 382 */       sql = String.valueOf(sql) + " and (eaz050='2' or eaz050 is null) ";
/*     */     } 
/*     */     
/* 385 */     Query queryKc54 = sess.createQuery(sql);
/* 386 */     List<Kc54> kc54List = queryKc54.list();
/* 387 */     if (kc54List.size() > 1) {
/* 388 */       if (eaz050.equals("1")) {
/* 389 */         throw new AppException("璇ヤ汉鍛樼殑缁戝畾閾惰鍗℃湁澶氭潯锛?);
/*     */       }
/* 391 */       if (eaz050.equals("2"))
/* 392 */         throw new AppException("璇ヤ汉鍛樼殑鑷畾涔夐摱琛屽崱鏈夊鏉★紒"); 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\common\bs\MedicalSearchBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
