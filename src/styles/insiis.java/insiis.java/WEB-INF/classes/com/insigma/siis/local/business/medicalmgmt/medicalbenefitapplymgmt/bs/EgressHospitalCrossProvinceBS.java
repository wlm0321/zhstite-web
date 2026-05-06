/*     */ package WEB.com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.medicalmgmt.common.bs.MedicalCommonBS;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.bs.CheckRegDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.bs.HisPatientRelocatedDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.bs.PatientRelocatedRegDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.bs.RetCodeDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.entity.Kc41;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.entity.Kc42;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.entity.Kc45;
/*     */ import com.insigma.siis.local.common.IEvent;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.util.HashMap;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ import org.hibernate.SQLQuery;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class EgressHospitalCrossProvinceBS
/*     */   extends BSSupport
/*     */   implements IEvent
/*     */ {
/*     */   private List<Kc41> kc41List;
/*     */   private Long aaz308;
/*     */   
/*     */   public void invalidRegister(Long aaz267) throws AppException {
/*  34 */     HBSession sess = HBUtil.getHBSession();
/*  35 */     Query query = sess
/*  36 */       .createQuery("from Kc41 a where aka083='32' and a.aaz267=:aaz267");
/*  37 */     query.setLong("aaz267", aaz267.longValue());
/*  38 */     List<Kc41> kc41Lst = query.list();
/*  39 */     Kc41 kc41 = kc41Lst.get(0);
/*     */     
/*  41 */     kc41.setAae016("6");
/*  42 */     kc41.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/*     */     
/*  44 */     kc41.setAae036(HBUtil.getSysdate());
/*     */     
/*  46 */     sess.update(kc41);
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
/*  61 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/*  63 */     Kc41 kc41 = new Kc41();
/*  64 */     HashMap<Object, Object> tmp = new HashMap<Object, Object>();
/*     */     try {
/*  66 */       tmp = MedicalCommonBS.getQualification1(prrdto.getAac001(), 
/*  67 */           DateUtil.stringToDate(prrdto.getAae030(), 
/*  68 */             "yyyy-MM-dd"));
/*  69 */     } catch (Exception e) {
/*  70 */       throw (AppException)e;
/*     */     } 
/*  72 */     kc41.setAae140((String)tmp.get(Integer.valueOf(1)));
/*  73 */     kc41.setEae020((String)tmp.get(Integer.valueOf(2)));
/*  74 */     prrdto.setAae140(kc41.getAae140());
/*  75 */     prrdto.setEae020(kc41.getEae020());
/*     */     
/*  77 */     CopyIgnoreProperty.copy(prrdto, kc41);
/*  78 */     if (kc41.getAae031() == null) {
/*  79 */       kc41.setAae031(new Long(99999999L));
/*     */     }
/*     */ 
/*     */     
/*  83 */     if (prrdto.getProjid() != null && !"".equals(prrdto.getProjid())) {
/*  84 */       kc41.setAae189(prrdto.getProjid());
/*     */     }
/*     */     
/*  87 */     kc41.setAka083("32");
/*  88 */     kc41.setAaa027("330400");
/*  89 */     kc41.setAae127(new Long(
/*  90 */           DateUtil.dateToString(HBUtil.getSysdate(), "yyyyMMdd")));
/*  91 */     kc41.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/*  92 */     kc41.setAae036(HBUtil.getSysdate());
/*  93 */     kc41.setAae016("0");
/*  94 */     kc41.setEka010("0");
/*  95 */     kc41.setAka084("0");
/*  96 */     if (prrdto.getAaz267() != null && prrdto.getFlag().equals("3")) {
/*  97 */       kc41.setAae016("4");
/*     */     }
/*  99 */     this.aaz308 = kc41.getAaz308();
/* 100 */     kc41.setAaz267(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ267"))));
/* 101 */     sess.save(kc41);
/*     */ 
/*     */     
/* 104 */     Kc45 kc45 = new Kc45();
/* 105 */     CopyIgnoreProperty.copy(prrdto, kc45);
/* 106 */     kc45.setAaz071(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ071"))));
/* 107 */     kc45.setAaz267(kc41.getAaz267());
/* 108 */     kc45.setAaa130(prrdto.getAaa170());
/* 109 */     kc45.setAae006("璺ㄧ渷杞櫌鐧昏娌℃湁鍦板潃");
/* 110 */     sess.save(kc45);
/*     */     
/* 112 */     if (!prrdto.getAae044().equals("") && 
/* 113 */       !prrdto.getAae044().equals(null)) {
/*     */       
/* 115 */       Kc42 kc42 = new Kc42();
/* 116 */       kc42.setAaz286(prrdto.getAaz286());
/* 117 */       kc42.setAac001(prrdto.getAac001());
/*     */ 
/*     */ 
/*     */       
/* 121 */       kc42.setAae140(kc41.getAae140());
/* 122 */       kc42.setAaz267(kc41.getAaz267());
/*     */ 
/*     */       
/* 125 */       kc42.setAke014(DateUtil.strDateToNum(prrdto.getAae030()));
/*     */ 
/*     */       
/* 128 */       kc42.setAkc172("甯傚杞櫌鐧昏娌￠€夋嫨鍖婚櫌");
/*     */       
/* 130 */       if (prrdto.getAaz286() != null) {
/* 131 */         kc42.setAkb041(prrdto.getAaz286().toString());
/*     */       }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 139 */       sess.save(kc42);
/*     */     } 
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
/*     */   public void audit() throws AppException {
/* 152 */     HBSession sess = HBUtil.getHBSession();
/* 153 */     if (this.kc41List.size() <= 0) {
/* 154 */       throw new AppException("鏃犲紓鍦板畨缃敵璇蜂簨浠?);
/*     */     }
/* 156 */     Kc41 kc41 = this.kc41List.get(0);
/* 157 */     kc41.setAae014(
/* 158 */         SysUtil.getCacheCurrentUser().getUser().getOperatorname());
/* 159 */     kc41.setAae015(HBUtil.getSysdate());
/* 160 */     kc41.setAae016("1");
/* 161 */     sess.update(kc41);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void load(Long aaz308) throws AppException {
/* 171 */     Query query = HBUtil.getHBSession().createQuery(
/* 172 */         "from Kc41 a where a.aka083='31' and  a.aaz308=:aaz308");
/* 173 */     query.setLong("aaz308", aaz308.longValue());
/* 174 */     this.kc41List = query.list();
/*     */   }
/*     */   
/*     */   public Object save() throws AppException {
/* 178 */     return null;
/*     */   }
/*     */   
/*     */   public List<Kc41> getKc41List() {
/* 182 */     return this.kc41List;
/*     */   }
/*     */   
/*     */   public void setKc41List(List<Kc41> kc41List) {
/* 186 */     this.kc41List = kc41List;
/*     */   }
/*     */   
/*     */   public Long getAaz308() {
/* 190 */     return this.aaz308;
/*     */   }
/*     */   
/*     */   public void setAaz308(Long aaz308) {
/* 194 */     this.aaz308 = aaz308;
/*     */   }
/*     */   
/*     */   public Kc41 isTheBody(PatientRelocatedRegDTO prrdto) throws AppException {
/* 198 */     StringBuffer sql = new StringBuffer();
/* 199 */     Long nowDate = DateUtil.sysDateToNum();
/* 200 */     sql
/* 201 */       .append("from Kc41 a where a.aka083='31' and a.aae016='1' and a.aae140 in('20','28') and a.aac001 = " + 
/* 202 */         prrdto.getAac001());
/* 203 */     sql.append(" and (a.aae031 is null or a.aae031 >" + nowDate + ")");
/* 204 */     HBSession sess = HBUtil.getHBSession();
/* 205 */     Query query = sess.createQuery(sql.toString());
/* 206 */     List<?> queryList = query.list();
/* 207 */     if (queryList.size() == 0) {
/* 208 */       return null;
/*     */     }
/* 210 */     Kc41 kc41 = (Kc41)queryList.get(0);
/* 211 */     return kc41;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void goBack(PatientRelocatedRegDTO prrdto) throws AppException {
/* 222 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/* 224 */     Query query = sess
/* 225 */       .createQuery("from Kc41 a where a.aka083 ='32' and a.aaz267=:aaz267");
/* 226 */     query.setLong("aaz267", prrdto.getAaz267().longValue());
/* 227 */     List<Kc41> kc41Lst = query.list();
/* 228 */     Kc41 kc41 = kc41Lst.get(0);
/* 229 */     kc41.setAae016("5");
/* 230 */     kc41.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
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
/*     */ 
/*     */ 
/*     */   
/*     */   public List getKc42(PatientRelocatedRegDTO prrdto) {
/* 245 */     StringBuffer sql = new StringBuffer();
/* 246 */     sql.append("from Kc42 a where a.aaz267 = " + prrdto.getAaz267());
/* 247 */     HBSession sess = HBUtil.getHBSession();
/* 248 */     Query query = sess.createQuery(sql.toString());
/* 249 */     List<?> queryList = query.list();
/* 250 */     queryList.size();
/*     */ 
/*     */     
/* 253 */     return queryList;
/*     */   }
/*     */ 
/*     */   
/*     */   public List getKc49(PatientRelocatedRegDTO prrdto) throws AppException {
/* 258 */     StringBuffer sql = new StringBuffer();
/* 259 */     sql.append("from Kc49 a where a.aaz267 = " + prrdto.getAaz267());
/* 260 */     HBSession sess = HBUtil.getHBSession();
/* 261 */     Query query = sess.createQuery(sql.toString());
/* 262 */     List<?> queryList = query.list();
/* 263 */     queryList.size();
/*     */ 
/*     */     
/* 266 */     return queryList;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void update(PatientRelocatedRegDTO prrdto) throws AppException {
/* 277 */     HBSession sess = HBUtil.getHBSession();
/* 278 */     List<Kc45> kc20List = sess.createQuery(
/* 279 */         "from Kc45 a where aaz267=" + prrdto.getAaz267()).list();
/* 280 */     List<Kc41> kc41List = sess.createQuery(
/* 281 */         "from Kc41 a where aaz267=" + prrdto.getAaz267()).list();
/* 282 */     Kc41 kc41 = kc41List.get(0);
/* 283 */     Kc45 kc45 = kc20List.get(0);
/* 284 */     kc41.setAae030(DateUtil.strDateToNum(prrdto.getAae030()));
/* 285 */     if (prrdto.getAae031() == null || prrdto.getAae031().equals("")) {
/* 286 */       kc41.setAae031(Long.valueOf(Long.parseLong("99999999")));
/*     */     } else {
/* 288 */       kc41.setAae031(DateUtil.strDateToNum(prrdto.getAae031()));
/*     */     } 
/*     */     
/* 291 */     kc45.setAae005(prrdto.getAae005());
/*     */     
/* 293 */     kc45.setAaa130(prrdto.getAaa170());
/* 294 */     kc45.setAkc030(prrdto.getAkc030());
/* 295 */     kc45.setAae004(prrdto.getAae004());
/* 296 */     kc45.setAae013(prrdto.getAae013());
/* 297 */     sess.update(kc41);
/* 298 */     sess.update(kc45);
/* 299 */     StringBuffer sql = new StringBuffer();
/* 300 */     sql.append("from Kc42 a where a.aaz267 = " + prrdto.getAaz267());
/* 301 */     Query query = sess.createQuery(sql.toString());
/* 302 */     List<Kc42> kc42List = query.list();
/*     */ 
/*     */ 
/*     */     
/* 306 */     for (int i = 0; i < kc42List.size(); i++) {
/* 307 */       Kc42 kc42 = kc42List.get(i);
/* 308 */       sess.delete(kc42);
/*     */     } 
/* 310 */     if (!prrdto.getAkb021_1().equals("") && 
/* 311 */       !prrdto.getAkb021_1().equals(null)) {
/*     */       
/* 313 */       Kc42 kc42 = new Kc42();
/*     */       
/* 315 */       kc42.setAac001(prrdto.getAac001());
/*     */ 
/*     */ 
/*     */       
/* 319 */       kc42.setAae140(kc41.getAae140());
/* 320 */       kc42.setAaz267(kc41.getAaz267());
/*     */ 
/*     */       
/* 323 */       kc42.setAke014(DateUtil.strDateToNum(prrdto.getAae030()));
/*     */ 
/*     */       
/* 326 */       kc42.setAaz294(Long.valueOf(Long.parseLong(prrdto.getAkb0201())));
/* 327 */       kc42.setAkc172(prrdto.getAkb021_1());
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
/* 338 */       sess.save(kc42);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public HisPatientRelocatedDTO getHisPatientInfo(CheckRegDTO chrDTO) throws AppException {
/* 347 */     HisPatientRelocatedDTO dto = new HisPatientRelocatedDTO();
/* 348 */     StringBuffer sql = new StringBuffer();
/*     */     try {
/* 350 */       MedicalCommonBS.getQualification1(chrDTO.getAac001(), 
/* 351 */           HBUtil.getSysdate());
/* 352 */     } catch (Exception e) {
/* 353 */       if (e instanceof AppException) {
/* 354 */         dto.setFlag("-1");
/*     */       }
/*     */     } 
/*     */     
/* 358 */     sql
/* 359 */       .append("from Kc41 a,Kc45 b,Ac01 c where a.aka083='32' and a.aae016='1' and a.aae140 in('20','25') and a.aac001 = " + 
/* 360 */         chrDTO.getAac001());
/* 361 */     sql.append("  and a.aaz267=b.aaz267 and a.aac001=c.aac001 ");
/* 362 */     HBSession sess = HBUtil.getHBSession();
/* 363 */     Query query = sess.createQuery(sql.toString());
/* 364 */     List<?> queryList = query.list();
/*     */     
/* 366 */     if (queryList.size() != 0)
/*     */     {
/*     */ 
/*     */       
/* 370 */       dto.setHisPatientRelocatedList(queryList);
/*     */     }
/*     */     
/* 373 */     return dto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public HisPatientRelocatedDTO getHisPatientInfoverify(CheckRegDTO chrDTO) throws AppException {
/* 381 */     HisPatientRelocatedDTO dto = new HisPatientRelocatedDTO();
/* 382 */     StringBuffer sql = new StringBuffer();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 392 */     sql
/* 393 */       .append("from Kc41 a,Kc45 b,Ac01 c where a.aka083='32' and a.aae016 in ('4','5','0') and a.aae140 in('20','25')  ");
/* 394 */     if (chrDTO.getAac001() != null && !chrDTO.getAac001().equals("") && chrDTO.getAac001().longValue() != 0L) {
/* 395 */       sql.append(" and a.aac001=" + chrDTO.getAac001());
/*     */     }
/* 397 */     sql.append("  and a.aaz267=b.aaz267 and a.aac001=c.aac001 ");
/* 398 */     HBSession sess = HBUtil.getHBSession();
/* 399 */     Query query = sess.createQuery(sql.toString());
/* 400 */     List<?> queryList = query.list();
/*     */     
/* 402 */     if (queryList.size() != 0)
/*     */     {
/*     */ 
/*     */       
/* 406 */       dto.setHisPatientRelocatedList(queryList);
/*     */     }
/*     */     
/* 409 */     return dto;
/*     */   }
/*     */   
/*     */   public RetCodeDTO checkPatRelReg(CheckRegDTO chrDTO) throws AppException {
/* 413 */     HBSession sess = HBUtil.getHBSession();
/* 414 */     RetCodeDTO dto = new RetCodeDTO();
/* 415 */     dto.setL1(new Long(0L));
/*     */     
/* 417 */     String sql = new String();
/* 418 */     if (chrDTO.getAka083().equals("32")) {
/* 419 */       if (chrDTO.getAaz267() != null && !chrDTO.getAaz267().equals(""))
/*     */       {
/*     */         
/* 422 */         sql = " and a.aaz267<>" + chrDTO.getAaz267() + " ";
/*     */       }
/* 424 */       String sql1 = new String();
/* 425 */       sql1 = " and exists(select 1 from kc45 where aaz267=a.aaz267 and aaa130='" + chrDTO.getAaa130() + "')";
/*     */       
/* 427 */       SQLQuery sQLQuery = sess.createSQLQuery("select count(1) from kc41 a where a.aka083='32'  and aka084='0' and a.aae016='1' and a.aae140 in (20,25) and (" + 
/*     */           
/* 429 */           chrDTO.getAae030() + " between aae030 and aae031 or " + chrDTO.getAae031() + " between aae030 and aae031) " + 
/* 430 */           " and  aac001=" + chrDTO.getAac001() + sql + sql1);
/* 431 */       long l1 = Long.parseLong(sQLQuery.uniqueResult().toString());
/*     */       
/* 433 */       dto.setL1(Long.valueOf(l1));
/*     */     } 
/*     */ 
/*     */     
/* 437 */     return dto;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\medicalbenefitapplymgmt\bs\EgressHospitalCrossProvinceBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
