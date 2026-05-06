/*     */ package WEB.com.insigma.siis.local.business.injury.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.injury.bs.CheckRegDTO;
/*     */ import com.insigma.siis.local.business.injury.bs.HisPatientRelocatedDTO;
/*     */ import com.insigma.siis.local.business.injury.bs.PatientRelocatedRegDTO;
/*     */ import com.insigma.siis.local.business.injury.bs.RetCodeDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.entity.Kc41;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.entity.Kc45;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.entity.Kc48;
/*     */ import com.insigma.siis.local.common.IEvent;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ 
/*     */ public class RelocationBS
/*     */   extends BSSupport
/*     */   implements IEvent
/*     */ {
/*     */   private List<Kc41> kc41List;
/*     */   private Long aaz308;
/*     */   
/*     */   public void invalidRegister(Long aaz267) throws AppException {
/*  30 */     HBSession sess = HBUtil.getHBSession();
/*  31 */     Query query = sess
/*  32 */       .createQuery("from Kc41 a where a.aae140='30' and a.aaz267=:aaz267");
/*  33 */     query.setLong("aaz267", aaz267.longValue());
/*  34 */     List<Kc41> kc41Lst = query.list();
/*  35 */     Kc41 kc41 = kc41Lst.get(0);
/*     */     
/*  37 */     kc41.setAae016("2");
/*  38 */     kc41.setAae011(
/*  39 */         SysUtil.getCacheCurrentUser().getUser().getUsername());
/*     */     
/*  41 */     kc41.setAae036(HBUtil.getSysdate());
/*     */     
/*  43 */     sess.update(kc41);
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
/*     */ 
/*     */ 
/*     */   
/*     */   public void doSave(PatientRelocatedRegDTO prrdto) throws AppException {
/*  58 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/*  60 */     Kc41 kc41 = new Kc41();
/*     */     
/*  62 */     kc41.setAae140("30");
/*  63 */     kc41.setEae020("30");
/*  64 */     prrdto.setAae140(kc41.getAae140());
/*  65 */     prrdto.setEae020(kc41.getEae020());
/*  66 */     CopyIgnoreProperty.copy(prrdto, kc41);
/*  67 */     if (kc41.getAae031() == null) {
/*  68 */       kc41.setAae031(new Long(99999999L));
/*     */     }
/*  70 */     kc41.setAka083("31");
/*  71 */     kc41.setAaa027("330400");
/*     */     
/*  73 */     kc41.setAae127(new Long(DateUtil.dateToString(HBUtil.getSysdate(), "yyyyMMdd")));
/*  74 */     kc41.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/*  75 */     kc41.setAae036(HBUtil.getSysdate());
/*  76 */     kc41.setAae016("1");
/*  77 */     this.aaz308 = kc41.getAaz308();
/*  78 */     kc41.setAaz267(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ267"))));
/*  79 */     sess.save(kc41);
/*     */     
/*  81 */     Kc45 kc45 = new Kc45();
/*  82 */     CopyIgnoreProperty.copy(prrdto, kc45);
/*  83 */     kc45.setAaz071(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ071"))));
/*  84 */     kc45.setAaz267(kc41.getAaz267());
/*  85 */     kc45.setAaa130(prrdto.getAaa170());
/*     */     
/*  87 */     sess.save(kc45);
/*     */     
/*  89 */     for (int i = 0; i < 4; i++) {
/*  90 */       Kc48 kc48new = new Kc48();
/*  91 */       kc48new.setAaz071(kc45.getAaz071());
/*  92 */       kc48new.setAaz267(kc45.getAaz267());
/*  93 */       kc48new.setAac001(prrdto.getAac001());
/*  94 */       kc48new.setEkz005(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_EKZ005"))));
/*     */       try {
/*  96 */         switch (i) {
/*     */           case 0:
/*  98 */             if (prrdto.getAkb021_1().equals("") || prrdto.getAkb021_1().equals(null)) {
/*     */               break;
/*     */             }
/* 101 */             kc48new.setAkb021(prrdto.getAkb021_1());
/*     */             
/* 103 */             kc48new.setAaz107(Long.valueOf(Long.parseLong(prrdto.getAkb0201())));
/*     */ 
/*     */ 
/*     */           
/*     */           case 1:
/* 108 */             if (prrdto.getAkb021_2().equals("") || prrdto.getAkb021_2().equals(null)) {
/*     */               break;
/*     */             }
/* 111 */             kc48new.setAkb021(prrdto.getAkb021_2());
/*     */             
/* 113 */             kc48new.setAaz107(Long.valueOf(Long.parseLong(prrdto.getAkb0202())));
/*     */ 
/*     */ 
/*     */           
/*     */           case 2:
/* 118 */             if (prrdto.getAkb021_3().equals("") || prrdto.getAkb021_3().equals(null)) {
/*     */               break;
/*     */             }
/* 121 */             kc48new.setAkb021(prrdto.getAkb021_3());
/*     */             
/* 123 */             kc48new.setAaz107(Long.valueOf(Long.parseLong(prrdto.getAkb0203())));
/*     */ 
/*     */ 
/*     */           
/*     */           case 3:
/* 128 */             if (prrdto.getAkb021_4().equals("") || prrdto.getAkb021_4().equals(null)) {
/*     */               break;
/*     */             }
/* 131 */             kc48new.setAkb021(prrdto.getAkb021_4());
/*     */             
/* 133 */             kc48new.setAaz107(Long.valueOf(Long.parseLong(prrdto.getAkb0204())));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*     */           default:
/* 141 */             sess.save(kc48new);
/*     */             break;
/*     */         } 
/*     */       } catch (Exception e) {
/*     */         throw new AppException("璇烽€夋嫨瀹氱偣鏈烘瀯绫诲瀷 锛?);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void audit() throws AppException {
/* 152 */     HBSession sess = HBUtil.getHBSession();
/* 153 */     if (this.kc41List.size() <= 0) {
/* 154 */       throw new AppException("鏃犲紓鍦板畨缃敵璇蜂簨浠?);
/*     */     }
/* 156 */     Kc41 kc41 = this.kc41List.get(0);
/* 157 */     kc41.setAae014(SysUtil.getCacheCurrentUser().getUser().getOperatorname());
/* 158 */     kc41.setAae015(HBUtil.getSysdate());
/* 159 */     kc41.setAae016("1");
/* 160 */     sess.update(kc41);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void load(Long aaz308) throws AppException {
/* 169 */     Query query = HBUtil.getHBSession().createQuery("from Kc41 a where a.aae140='30' and a.aaz308=:aaz308");
/* 170 */     query.setLong("aaz308", aaz308.longValue());
/* 171 */     this.kc41List = query.list();
/*     */   }
/*     */ 
/*     */   
/*     */   public Object save() throws AppException {
/* 176 */     return null;
/*     */   }
/*     */   public List<Kc41> getKc41List() {
/* 179 */     return this.kc41List;
/*     */   }
/*     */   public void setKc41List(List<Kc41> kc41List) {
/* 182 */     this.kc41List = kc41List;
/*     */   }
/*     */   public Long getAaz308() {
/* 185 */     return this.aaz308;
/*     */   }
/*     */   public void setAaz308(Long aaz308) {
/* 188 */     this.aaz308 = aaz308;
/*     */   }
/*     */   
/*     */   public Kc41 isTheBody(PatientRelocatedRegDTO prrdto) throws AppException {
/* 192 */     StringBuffer sql = new StringBuffer();
/* 193 */     Long nowDate = DateUtil.sysDateToNum();
/* 194 */     sql.append("from Kc41 a where a.aae140='30' and a.aka083='31' and a.aae016='1' and a.aac001 = " + prrdto.getAac001());
/* 195 */     sql.append(" and (a.aae031 is null or a.aae031 >" + nowDate + ")");
/* 196 */     HBSession sess = HBUtil.getHBSession();
/* 197 */     Query query = sess.createQuery(sql.toString());
/* 198 */     List<?> queryList = query.list();
/* 199 */     if (queryList.size() == 0) {
/* 200 */       return null;
/*     */     }
/* 202 */     Kc41 kc41 = (Kc41)queryList.get(0);
/* 203 */     return kc41;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void goBack(PatientRelocatedRegDTO prrdto) throws AppException {
/* 211 */     StringBuffer sql = new StringBuffer();
/* 212 */     Long nowDate = DateUtil.sysDateToNum();
/* 213 */     sql.append("from Kc41 a where a.aae140='30' and a.aaz267 = " + prrdto.getAaz267());
/* 214 */     HBSession sess = HBUtil.getHBSession();
/* 215 */     Query query = sess.createQuery(sql.toString());
/* 216 */     List<?> queryList = query.list();
/* 217 */     if (queryList.size() == 0) {
/* 218 */       throw new AppException("鏃犲紓鍦板畨缃敵璇蜂簨浠?);
/*     */     }
/* 220 */     Kc41 kc41 = (Kc41)queryList.get(0);
/* 221 */     if (prrdto.getAae031() != null) {
/* 222 */       String aae031 = prrdto.getAae031().replace("-", "");
/*     */       
/* 224 */       kc41.setAae031(nowDate);
/*     */     } else {
/* 226 */       kc41.setAae031(nowDate);
/*     */     } 
/* 228 */     kc41.setAae016("2");
/* 229 */     kc41.setAae011(
/* 230 */         SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 231 */     kc41.setAae036(HBUtil.getSysdate());
/* 232 */     sess.update(kc41);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Kc45 getKc45(PatientRelocatedRegDTO prrdto) throws AppException {
/* 242 */     StringBuffer sql = new StringBuffer();
/* 243 */     sql.append("from Kc45 a where a.aae140='30' and a.aaz267 = " + prrdto.getAaz267());
/* 244 */     HBSession sess = HBUtil.getHBSession();
/* 245 */     Query query = sess.createQuery(sql.toString());
/* 246 */     List<?> queryList = query.list();
/* 247 */     if (queryList.size() == 0) {
/* 248 */       throw new AppException("鏃犲紓鍦板畨缃敵璇稫C45");
/*     */     }
/* 250 */     Kc45 kc45 = (Kc45)queryList.get(0);
/* 251 */     return kc45;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List getKc48(PatientRelocatedRegDTO prrdto) throws AppException {
/* 261 */     StringBuffer sql = new StringBuffer();
/* 262 */     sql.append("from Kc48 a where a.aaz267 = " + prrdto.getAaz267());
/* 263 */     HBSession sess = HBUtil.getHBSession();
/* 264 */     Query query = sess.createQuery(sql.toString());
/* 265 */     List<?> queryList = query.list();
/* 266 */     if (queryList.size() == 0) {
/* 267 */       throw new AppException("鏃犲紓鍦板畨缃敵璇峰尰闄C48");
/*     */     }
/* 269 */     return queryList;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void update(PatientRelocatedRegDTO prrdto) throws AppException {
/* 278 */     HBSession sess = HBUtil.getHBSession();
/* 279 */     List<Kc45> kc20List = sess.createQuery("from Kc45 a where a.aae140='30' and aaz267=" + prrdto.getAaz267()).list();
/* 280 */     List<Kc41> kc41List = sess.createQuery("from Kc41 a where a.aae140='30' and aaz267=" + prrdto.getAaz267()).list();
/* 281 */     Kc41 kc41 = kc41List.get(0);
/* 282 */     Kc45 kc45 = kc20List.get(0);
/* 283 */     kc41.setAae030(DateUtil.strDateToNum(prrdto.getAae030()));
/* 284 */     if (prrdto.getAae031() == null || prrdto.getAae031().equals("")) {
/* 285 */       kc41.setAae031(Long.valueOf(Long.parseLong("99999999")));
/*     */     } else {
/* 287 */       kc41.setAae031(DateUtil.strDateToNum(prrdto.getAae031()));
/*     */     } 
/* 289 */     kc45.setAae006(prrdto.getAae006());
/* 290 */     kc45.setAae005(prrdto.getAae005());
/*     */     
/* 292 */     kc45.setAaa130(prrdto.getAaa170());
/* 293 */     kc45.setAkc030(prrdto.getAkc030());
/* 294 */     kc45.setAae004(prrdto.getAae004());
/* 295 */     kc45.setAae013(prrdto.getAae013());
/* 296 */     sess.update(kc41);
/* 297 */     sess.update(kc45);
/* 298 */     StringBuffer sql = new StringBuffer();
/* 299 */     sql.append("from Kc48 a where a.aaz267 = " + prrdto.getAaz267());
/* 300 */     Query query = sess.createQuery(sql.toString());
/* 301 */     List<Kc48> kc48List = query.list(); int i;
/* 302 */     for (i = 0; i < kc48List.size(); i++) {
/* 303 */       Kc48 kc48 = kc48List.get(i);
/* 304 */       sess.delete(kc48);
/*     */     } 
/* 306 */     for (i = 0; i < 3; i++) {
/* 307 */       Kc48 kc48 = new Kc48();
/* 308 */       kc48.setEkz005(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_EKZ005"))));
/* 309 */       kc48.setAaz071(kc45.getAaz071());
/* 310 */       kc48.setAaz267(kc45.getAaz267());
/* 311 */       kc48.setAac001(prrdto.getAac001());
/* 312 */       switch (i) {
/*     */         case 0:
/* 314 */           if (prrdto.getAkb021_1().equals("") || prrdto.getAkb021_1().equals(null)) {
/*     */             break;
/*     */           }
/* 317 */           kc48.setAkb021(prrdto.getAkb021_1());
/*     */           
/* 319 */           kc48.setAaz107(Long.valueOf(Long.parseLong(prrdto.getAkb0201())));
/*     */ 
/*     */         
/*     */         case 1:
/* 323 */           if (prrdto.getAkb021_2().equals("") || prrdto.getAkb021_2().equals(null)) {
/*     */             break;
/*     */           }
/* 326 */           kc48.setAkb021(prrdto.getAkb021_2());
/*     */           
/* 328 */           kc48.setAaz107(Long.valueOf(Long.parseLong(prrdto.getAkb0202())));
/*     */ 
/*     */ 
/*     */         
/*     */         case 2:
/* 333 */           if (prrdto.getAkb021_3().equals("") || prrdto.getAkb021_3().equals(null)) {
/*     */             break;
/*     */           }
/* 336 */           kc48.setAkb021(prrdto.getAkb021_3());
/*     */           
/* 338 */           kc48.setAaz107(Long.valueOf(Long.parseLong(prrdto.getAkb0203())));
/*     */ 
/*     */         
/*     */         case 3:
/* 342 */           if (prrdto.getAkb021_4().equals("") || prrdto.getAkb021_4().equals(null)) {
/*     */             break;
/*     */           }
/* 345 */           kc48.setAkb021(prrdto.getAkb021_4());
/*     */           
/* 347 */           kc48.setAaz107(Long.valueOf(Long.parseLong(prrdto.getAkb0204())));
/*     */ 
/*     */ 
/*     */         
/*     */         default:
/* 352 */           sess.save(kc48);
/*     */           break;
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   public HisPatientRelocatedDTO getHisPatientInfo(Long aac001) throws AppException {
/* 359 */     HisPatientRelocatedDTO dto = new HisPatientRelocatedDTO();
/* 360 */     StringBuffer sql = new StringBuffer();
/* 361 */     sql.append("from Kc41 a,Kc45 b where a.aka083='31' and a.aae016='1' and a.aae140='30' and a.aac001 = " + aac001);
/* 362 */     sql.append("  and a.aaz267=b.aaz267 ");
/* 363 */     HBSession sess = HBUtil.getHBSession();
/* 364 */     Query query = sess.createQuery(sql.toString());
/* 365 */     List<?> queryList = query.list();
/*     */     
/* 367 */     if (queryList.size() == 0) {
/* 368 */       throw new AppException("娌℃湁鎵惧埌鍘嗗彶淇℃伅锛?);
/*     */     }
/* 370 */     for (int i = 0; i < queryList.size(); i++);
/*     */     
/* 372 */     dto.setHisPatientRelocatedList(queryList);
/*     */ 
/*     */     
/* 375 */     return dto;
/*     */   }
/*     */   public RetCodeDTO checkPatRelReg(CheckRegDTO chrDTO) throws AppException {
/* 378 */     HBSession sess = HBUtil.getHBSession();
/*     */ 
/*     */     
/* 381 */     String sql = new String();
/* 382 */     String sql1 = new String();
/* 383 */     if (chrDTO.getAaz267() != null && !chrDTO.getAaz267().equals("")) {
/*     */ 
/*     */       
/* 386 */       sql = String.valueOf(sql) + " and a.aaz267<>" + chrDTO.getAaz267() + " ";
/* 387 */       sql1 = String.valueOf(sql1) + " and a.aaz267<>" + chrDTO.getAaz267() + " ";
/*     */     } 
/*     */     
/* 390 */     sql = " and a.aac001=" + chrDTO.getAac001() + sql;
/* 391 */     sql = String.valueOf(sql) + " and a.aae031>= " + chrDTO.getAae030();
/* 392 */     sql = String.valueOf(sql) + " and a.aae030<=" + chrDTO.getAae030();
/* 393 */     Query queryList = sess.createQuery("select count(*)from Kc41 a where a.aae140='30' and a.aka083='31' and a.aae016='1' " + sql);
/* 394 */     long l = ((Long)queryList.uniqueResult()).longValue();
/*     */     
/* 396 */     sql1 = " and a.aac001=" + chrDTO.getAac001() + sql1;
/* 397 */     sql1 = String.valueOf(sql1) + " and a.aae031>=" + chrDTO.getAae031();
/* 398 */     sql1 = String.valueOf(sql1) + " and a.aae030<=" + chrDTO.getAae031();
/* 399 */     Query queryList1 = sess.createQuery("select count(*)from Kc41 a where a.aae140='30' and a.aka083='31' and a.aae016='1' " + sql1);
/* 400 */     long l1 = ((Long)queryList.uniqueResult()).longValue() + l;
/* 401 */     RetCodeDTO dto = new RetCodeDTO();
/* 402 */     dto.setL1(Long.valueOf(l1));
/* 403 */     return dto;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\injury\bs\RelocationBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
