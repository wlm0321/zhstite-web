/*     */ package WEB.com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.medicalmgmt.common.bs.MedicalCommonBS;
/*     */ import com.insigma.siis.local.business.medicalmgmt.diseasecatalogmgmt.entity.Ka08;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.bs.EgDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.bs.EspecialDiseaseRegDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.entity.Kc41;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.entity.Kc47;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalorganizationmgmt.bs.OrgInstitusectionDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalorganizationmgmt.entity.Kb01;
/*     */ import com.insigma.siis.local.common.IEvent;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.insigma.siis.local.util.KeyAndValueDTO;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.util.ArrayList;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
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
/*     */ public class EspecialDiseaseReghosBS
/*     */   extends BSSupport
/*     */   implements IEvent
/*     */ {
/*     */   private Long aaz308;
/*     */   private List<Kc41> kc41List;
/*     */   
/*     */   public void goBack(EspecialDiseaseRegDTO edrDTO) throws AppException {
/*  41 */     HBSession sess = HBUtil.getHBSession();
/*  42 */     Query query = sess.createQuery("from Kc41 a where a.aaz267=:aaz267 and aae016='1'");
/*  43 */     query.setLong("aaz267", edrDTO.getAaz267().longValue());
/*  44 */     List<Kc41> kc41Lst = query.list();
/*  45 */     if (kc41Lst.size() > 0) {
/*  46 */       Kc41 kc41 = kc41Lst.get(0);
/*  47 */       kc41.setAae016("2");
/*  48 */       kc41.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/*  49 */       kc41.setAae036(HBUtil.getSysdate());
/*  50 */       sess.update(kc41);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void goBack1(EspecialDiseaseRegDTO edrDTO) throws AppException {
/*  61 */     HBSession sess = HBUtil.getHBSession();
/*  62 */     Query query = sess.createQuery("from Kc41 a where a.aaz267=:aaz267 and aae016='1'");
/*  63 */     query.setLong("aaz267", edrDTO.getAaz267().longValue());
/*  64 */     List<Kc41> kc41Lst = query.list();
/*  65 */     if (kc41Lst.size() > 0) {
/*  66 */       Kc41 kc41 = kc41Lst.get(0);
/*  67 */       kc41.setAae016("2");
/*  68 */       kc41.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/*  69 */       kc41.setAae036(HBUtil.getSysdate());
/*  70 */       sess.update(kc41);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void go_Back(EspecialDiseaseRegDTO edrDTO) throws AppException {
/*  80 */     HBSession sess = HBUtil.getHBSession();
/*  81 */     Query query = sess.createQuery("from Kc41 a where a.aaz267=:aaz267 and aae016='1'");
/*  82 */     query.setLong("aaz267", edrDTO.getAaz267().longValue());
/*  83 */     List<Kc41> kc41Lst = query.list();
/*  84 */     if (kc41Lst.size() > 0) {
/*  85 */       Kc41 kc41 = kc41Lst.get(0);
/*  86 */       kc41.setAae016("2");
/*  87 */       kc41.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/*  88 */       kc41.setAae036(HBUtil.getSysdate());
/*  89 */       sess.update(kc41);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public EspecialDiseaseRegDTO saveInfo1(EspecialDiseaseRegDTO edrDTO) throws NumberFormatException, AppException {
/*  95 */     HBSession sess = HBUtil.getHBSession();
/*  96 */     Ka08 ka08 = sess.createQuery("from Ka08 where aka035=:aka035").setString("aka035", edrDTO.getAka120()).list().get(0);
/*     */     
/*  98 */     Kc41 kc41 = new Kc41();
/*  99 */     CopyIgnoreProperty.copy(edrDTO, kc41);
/* 100 */     if (kc41.getAae031() == null) {
/* 101 */       kc41.setAae031(new Long(99991231L));
/*     */     }
/* 103 */     kc41.setAka083("33");
/* 104 */     kc41.setAka084("0");
/* 105 */     HashMap<Object, Object> tmp = new HashMap<Object, Object>();
/*     */     
/* 107 */     tmp = MedicalCommonBS.getQualification1(edrDTO.getAac001(), DateUtil.stringToDate(edrDTO.getAae030(), "yyyy-MM-dd"));
/*     */     
/* 109 */     kc41.setAae140((String)tmp.get(Integer.valueOf(1)));
/* 110 */     kc41.setEae020((String)tmp.get(Integer.valueOf(2)));
/* 111 */     kc41.setAae127(DateUtil.sysDateToNum());
/* 112 */     kc41.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 113 */     kc41.setAae036(HBUtil.getSysdate());
/* 114 */     if (edrDTO.getAaz267() != null) {
/* 115 */       kc41.setAae016("1");
/*     */     } else {
/* 117 */       kc41.setAae016("1");
/*     */     } 
/* 119 */     kc41.setAae030(DateUtil.strDateToNum(edrDTO.getAae030()));
/* 120 */     this.aaz308 = kc41.getAaz308();
/* 121 */     kc41.setAaz267(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ267"))));
/* 122 */     kc41.setAaa027("330400");
/*     */     
/* 124 */     sess.save(kc41);
/*     */     
/* 126 */     Kc47 kc47 = new Kc47();
/* 127 */     kc47.setAaz267(kc41.getAaz267());
/* 128 */     kc47.setAac001(kc41.getAac001());
/* 129 */     kc47.setAae140(kc41.getAae140());
/* 130 */     kc47.setAka120(edrDTO.getAka120());
/* 131 */     kc47.setAka121(ka08.getEke070());
/* 132 */     kc47.setEka003("0");
/* 133 */     kc47.setAae013(edrDTO.getAae013());
/* 134 */     kc47.setAae005(edrDTO.getAae005());
/*     */     
/* 136 */     kc47.setAke024(edrDTO.getAke024());
/* 137 */     kc47.setEkc030(edrDTO.getEkc030());
/* 138 */     kc47.setGah001(ka08.getGah001());
/*     */     
/* 140 */     String aaz107 = edrDTO.getAaz107();
/* 141 */     if (aaz107 != null && !aaz107.equals("")) {
/* 142 */       kc47.setEkz001(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_EKZ001"))));
/* 143 */       kc47.setAaz107(Long.valueOf(Long.parseLong(edrDTO.getAaz107())));
/* 144 */       Kb01 kb01 = sess.createQuery("from Kb01 where aaz107=:aaz107").setLong("aaz107", Long.parseLong(edrDTO.getAaz107())).list().get(0);
/* 145 */       kc47.setGaa001(kb01.getGaa001());
/* 146 */       sess.save(kc47);
/*     */     } 
/*     */     
/* 149 */     String aaz107_2 = edrDTO.getAaz107_2();
/* 150 */     if (aaz107_2 != null && !aaz107_2.equals("")) {
/* 151 */       Kc47 kc47_2 = new Kc47();
/* 152 */       CopyIgnoreProperty.copy(kc47, kc47_2);
/* 153 */       kc47_2.setEkz001(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_EKZ001"))));
/* 154 */       kc47_2.setAaz107(Long.valueOf(Long.parseLong(edrDTO.getAaz107_2())));
/* 155 */       Kb01 kb01 = sess.createQuery("from Kb01 where aaz107=:aaz107").setLong("aaz107", Long.parseLong(aaz107_2)).list().get(0);
/* 156 */       kc47_2.setGaa001(kb01.getGaa001());
/* 157 */       sess.save(kc47_2);
/*     */     } 
/*     */ 
/*     */     
/* 161 */     String aaz107_1 = edrDTO.getAaz107_1();
/* 162 */     if (aaz107_1 != null && !aaz107_1.equals("")) {
/* 163 */       Kc47 kc47_1 = new Kc47();
/* 164 */       CopyIgnoreProperty.copy(kc47, kc47_1);
/* 165 */       kc47_1.setEkz001(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_EKZ001"))));
/* 166 */       kc47_1.setAaz107(Long.valueOf(Long.parseLong(edrDTO.getAaz107_1())));
/* 167 */       if (DateUtil.sysDateToNum().longValue() < 20200101L) {
/* 168 */         kc47_1.setAkc030("涓崏鑽氨璇?);
/*     */       }
/* 170 */       Kb01 kb01 = sess.createQuery("from Kb01 where aaz107=:aaz107").setLong("aaz107", Long.parseLong(aaz107_1)).list().get(0);
/* 171 */       kc47_1.setGaa001(kb01.getGaa001());
/* 172 */       sess.save(kc47_1);
/*     */     } 
/* 174 */     if (DateUtil.sysDateToNum().longValue() < 20200101L) {
/*     */       
/* 176 */       String aaz107_3 = edrDTO.getAaz107_3();
/* 177 */       if (aaz107_3 != null && !aaz107_3.equals("")) {
/* 178 */         Kc47 kc47_3 = new Kc47();
/* 179 */         CopyIgnoreProperty.copy(kc47, kc47_3);
/* 180 */         kc47_3.setEkz001(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_EKZ001"))));
/* 181 */         kc47_3.setAaz107(Long.valueOf(Long.parseLong(edrDTO.getAaz107_3())));
/* 182 */         if (DateUtil.sysDateToNum().longValue() < 20200101L) {
/* 183 */           kc47_3.setAkc030("涓崏鑽氨璇?);
/*     */         }
/* 185 */         Kb01 kb01 = sess.createQuery("from Kb01 where aaz107=:aaz107").setLong("aaz107", Long.parseLong(aaz107_3)).list().get(0);
/* 186 */         kc47_3.setGaa001(kb01.getGaa001());
/* 187 */         sess.save(kc47_3);
/*     */       } 
/*     */     } 
/* 190 */     return edrDTO;
/*     */   }
/*     */ 
/*     */   
/*     */   public EspecialDiseaseRegDTO updateInfo(EspecialDiseaseRegDTO edrDTO) throws NumberFormatException, AppException {
/* 195 */     HBSession sess = HBUtil.getHBSession();
/* 196 */     Query query = sess.createQuery("from Kc41 a where a.aaz267=:aaz267 and aae016='1'");
/* 197 */     query.setLong("aaz267", edrDTO.getAaz267().longValue());
/* 198 */     List<Kc41> kc41Lst = query.list();
/* 199 */     if (kc41Lst.size() > 0) {
/* 200 */       Kc41 kc41 = kc41Lst.get(0);
/* 201 */       kc41.setAae031(DateUtil.strDateToNum(edrDTO.getAae031()));
/* 202 */       kc41.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 203 */       kc41.setAae036(HBUtil.getSysdate());
/* 204 */       sess.update(kc41);
/*     */     } 
/* 206 */     return edrDTO;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit() throws AppException {
/* 214 */     HBSession sess = HBUtil.getHBSession();
/* 215 */     if (this.kc41List.size() <= 0) {
/* 216 */       throw new AppException("鏃犲熀鏈壒娈婄梾鐧昏浜嬩欢!");
/*     */     }
/* 218 */     Kc41 kc41 = this.kc41List.get(0);
/* 219 */     kc41.setAae014(SysUtil.getCacheCurrentUser().getUser().getOperatorname());
/* 220 */     kc41.setAae015(HBUtil.getSysdate());
/* 221 */     kc41.setAae016("1");
/* 222 */     sess.update(kc41);
/*     */   }
/*     */   public List<Kc41> getKc41List() {
/* 225 */     return this.kc41List;
/*     */   }
/*     */   public void setKc41List(List<Kc41> kc41List) {
/* 228 */     this.kc41List = kc41List;
/*     */   }
/*     */   public Long getAaz308() {
/* 231 */     return this.aaz308;
/*     */   }
/*     */   public void setAaz308(Long aaz308) {
/* 234 */     this.aaz308 = aaz308;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public EgDTO isTheBody(Long aac001, String flag) throws AppException {
/* 240 */     EgDTO dto = new EgDTO();
/*     */     try {
/* 242 */       MedicalCommonBS.getQualification1(aac001, HBUtil.getSysdate());
/* 243 */     } catch (Exception e) {
/* 244 */       if (e instanceof AppException) {
/* 245 */         dto.setFlag(-1);
/*     */       }
/*     */     } 
/* 248 */     HBSession sess = HBUtil.getHBSession();
/* 249 */     if (flag.equals("1")) {
/* 250 */       List<?> kc41List = sess.createQuery("from Kc41 a, Kc47 b,Kb01 c,Sysuser s where c.aaz107(+)=b.aaz107 and a.aka083 = '33' and b.aka120='0000025' and a.aae140 in('20','25') and a.aaz267 = b.aaz267 and a.aae016='1' and a.aac001 =" + 
/* 251 */           aac001 + " and b.aac001=" + aac001 + " and s.username(+)=a.aae011 order by a.aaz267,b.ekz001").list();
/* 252 */       if (kc41List.isEmpty()) {
/* 253 */         dto.setFlag2(-1);
/*     */       }
/* 255 */       dto.setKc20List(kc41List);
/* 256 */     } else if (flag.equals("2")) {
/* 257 */       List<?> kc41List = sess.createQuery("from Kc41 a, Kc47 b,Kb01 c,Sysuser s where c.aaz107(+)=b.aaz107 and a.aka083 = '33' and b.aka120='0000023' and a.aae140 in('20','25') and a.aaz267 = b.aaz267 and a.aae016='1' and a.aac001 =" + 
/* 258 */           aac001 + " and b.aac001=" + aac001 + " and s.username(+)=a.aae011 order by a.aaz267,b.ekz001").list();
/* 259 */       if (kc41List.isEmpty()) {
/* 260 */         dto.setFlag2(-1);
/*     */       }
/* 262 */       dto.setKc20List(kc41List);
/*     */     } else {
/* 264 */       List<?> kc41List = sess.createQuery("from Kc41 a, Kc47 b,Kb01 c,Sysuser s where c.aaz107(+)=b.aaz107 and a.aka083 = '33' and a.aae140 in('20','25') and a.aaz267 = b.aaz267 and a.aae016='1' and a.aac001 =" + 
/* 265 */           aac001 + " and b.aac001=" + aac001 + " and s.username(+)=a.aae011 order by a.aaz267,b.ekz001").list();
/* 266 */       if (kc41List.isEmpty()) {
/* 267 */         dto.setFlag2(-1);
/*     */       }
/* 269 */       dto.setKc20List(kc41List);
/*     */     } 
/* 271 */     return dto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public EgDTO isTheBodys(Long aac001) throws AppException {
/* 278 */     EgDTO dto = new EgDTO();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 286 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/* 288 */     List<?> kc41List = null;
/* 289 */     if (aac001.longValue() == -1L) {
/* 290 */       kc41List = sess.createQuery("from Kc41 a, Kc47 b,Kb01 c,Sysuser s where c.aaz107(+)=b.aaz107 and a.aka083 = '33' and a.aae140 in('20','25') and a.aaz267 = b.aaz267 and a.aae016 in ('0','4','5') and s.username(+)=a.aae011 order by a.aaz267,b.ekz001")
/* 291 */         .list();
/*     */     } else {
/* 293 */       kc41List = sess.createQuery("from Kc41 a, Kc47 b,Kb01 c,Sysuser s where c.aaz107(+)=b.aaz107 and a.aka083 = '33' and a.aae140 in('20','25') and a.aaz267 = b.aaz267 and a.aae016 in ('0','4','5') and a.aac001 =" + 
/* 294 */           aac001 + " and b.aac001=" + aac001 + " and s.username(+)=a.aae011 order by a.aaz267,b.ekz001").list();
/*     */     } 
/* 296 */     if (kc41List.isEmpty()) {
/* 297 */       dto.setFlag2(-1);
/*     */     }
/* 299 */     dto.setKc20List(kc41List);
/* 300 */     return dto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void load(Long aaz308) throws AppException {
/* 311 */     Query query = HBUtil.getHBSession().createQuery("from Kc41 a where a.aaz308=:aaz308");
/* 312 */     query.setLong("aaz308", aaz308.longValue());
/* 313 */     this.kc41List = query.list();
/*     */   }
/*     */   
/*     */   public Object save() throws AppException {
/* 317 */     return null;
/*     */   }
/*     */   
/*     */   public List getAka035KeyAndValue(OrgInstitusectionDTO oiDTO) throws AppException {
/* 321 */     HBSession sess = HBUtil.getHBSession();
/* 322 */     Iterator<?> iterator = sess
/* 323 */       .createQuery("select distinct a.aka035,a.eke070 from Ka08 a where a.eke071='1' and aae100='1'").iterate();
/* 324 */     List<KeyAndValueDTO> keyLst = new ArrayList<KeyAndValueDTO>();
/* 325 */     while (iterator.hasNext()) {
/* 326 */       Object[] tmp = (Object[])iterator.next();
/* 327 */       String aka035 = (String)tmp[0];
/* 328 */       String eke070 = (String)tmp[1];
/* 329 */       KeyAndValueDTO dto = new KeyAndValueDTO();
/* 330 */       dto.setKey(aka035);
/* 331 */       dto.setValue(eke070);
/* 332 */       keyLst.add(dto);
/*     */     } 
/* 334 */     return keyLst;
/*     */   }
/*     */   public EgDTO checkAka120(String aka120, Long aac001) {
/* 337 */     EgDTO dot = new EgDTO();
/* 338 */     List<?> kc41List = HBUtil.getHBSession().createQuery(" from Kc41 a, Kc47 b,Kb01 c where c.aaz107(+)=b.aaz107 and a.aka083 = '33' and a.aae140='20' and a.aaz267 = b.aaz267 and a.aae016='1' and a.aac001 =" + aac001 + "and b.aka120=" + aka120).list();
/*     */     
/* 340 */     if (kc41List.isEmpty()) {
/* 341 */       dot.setFlag2(-1);
/*     */     } else {
/* 343 */       dot.setFlag2(0);
/* 344 */       dot.setKc20List(kc41List);
/*     */     } 
/* 346 */     return dot;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\medicalbenefitapplymgmt\bs\EspecialDiseaseReghosBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
