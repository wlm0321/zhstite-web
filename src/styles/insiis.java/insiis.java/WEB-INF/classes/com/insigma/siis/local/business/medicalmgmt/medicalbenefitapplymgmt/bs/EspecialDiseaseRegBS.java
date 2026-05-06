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
/*     */ public class EspecialDiseaseRegBS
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
/*  67 */       kc41.setAae016("6");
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
/*  86 */       kc41.setAae016("5");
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
/* 115 */       kc41.setAae016("4");
/*     */     } else {
/* 117 */       kc41.setAae016("0");
/*     */     } 
/* 119 */     kc41.setAae030(DateUtil.strDateToNum(edrDTO.getAae030()));
/* 120 */     this.aaz308 = kc41.getAaz308();
/* 121 */     kc41.setAaz267(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ267"))));
/* 122 */     kc41.setAaa027("330400");
/*     */ 
/*     */     
/* 125 */     if (edrDTO.getProjid() != null && !"".equals(edrDTO.getProjid())) {
/* 126 */       kc41.setAae189(edrDTO.getProjid());
/*     */     }
/*     */     
/* 129 */     sess.save(kc41);
/*     */     
/* 131 */     Kc47 kc47 = new Kc47();
/* 132 */     kc47.setEkz001(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_EKZ001"))));
/* 133 */     kc47.setAaz267(kc41.getAaz267());
/* 134 */     kc47.setAac001(kc41.getAac001());
/* 135 */     kc47.setAae140(kc41.getAae140());
/* 136 */     kc47.setAka120(edrDTO.getAka120());
/* 137 */     kc47.setAka121(ka08.getEke070());
/* 138 */     kc47.setEka003("0");
/* 139 */     kc47.setAae013(edrDTO.getAae013());
/* 140 */     kc47.setAae005(edrDTO.getAae005());
/*     */     
/* 142 */     kc47.setAke024(edrDTO.getAke024());
/* 143 */     kc47.setEkc030(edrDTO.getEkc030());
/* 144 */     kc47.setGah001(ka08.getGah001());
/*     */     
/* 146 */     String aaz107 = edrDTO.getAaz107();
/* 147 */     if (aaz107 != null && !aaz107.equals("")) {
/* 148 */       kc47.setAaz107(Long.valueOf(Long.parseLong(edrDTO.getAaz107())));
/* 149 */       Kb01 kb01 = sess.createQuery("from Kb01 where aaz107=:aaz107").setLong("aaz107", Long.parseLong(edrDTO.getAaz107())).list().get(0);
/* 150 */       kc47.setGaa001(kb01.getGaa001());
/*     */     } 
/* 152 */     sess.save(kc47);
/*     */     
/* 154 */     String aaz107_2 = edrDTO.getAaz107_2();
/* 155 */     if (aaz107_2 != null && !aaz107_2.equals("")) {
/* 156 */       Kc47 kc47_2 = new Kc47();
/* 157 */       CopyIgnoreProperty.copy(kc47, kc47_2);
/* 158 */       kc47_2.setEkz001(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_EKZ001"))));
/* 159 */       kc47_2.setAaz107(Long.valueOf(Long.parseLong(edrDTO.getAaz107_2())));
/* 160 */       Kb01 kb01 = sess.createQuery("from Kb01 where aaz107=:aaz107").setLong("aaz107", Long.parseLong(aaz107_2)).list().get(0);
/* 161 */       kc47_2.setGaa001(kb01.getGaa001());
/* 162 */       sess.save(kc47_2);
/*     */     } 
/*     */ 
/*     */     
/* 166 */     String aaz107_1 = edrDTO.getAaz107_1();
/* 167 */     if (aaz107_1 != null && !aaz107_1.equals("")) {
/* 168 */       Kc47 kc47_1 = new Kc47();
/* 169 */       CopyIgnoreProperty.copy(kc47, kc47_1);
/* 170 */       kc47_1.setEkz001(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_EKZ001"))));
/* 171 */       kc47_1.setAaz107(Long.valueOf(Long.parseLong(edrDTO.getAaz107_1())));
/* 172 */       if (DateUtil.sysDateToNum().longValue() < 20200101L) {
/* 173 */         kc47_1.setAkc030("涓崏鑽氨璇?);
/*     */       }
/* 175 */       Kb01 kb01 = sess.createQuery("from Kb01 where aaz107=:aaz107").setLong("aaz107", Long.parseLong(aaz107_1)).list().get(0);
/* 176 */       kc47_1.setGaa001(kb01.getGaa001());
/* 177 */       sess.save(kc47_1);
/*     */     } 
/*     */     
/* 180 */     if (DateUtil.sysDateToNum().longValue() < 20200101L) {
/* 181 */       String aaz107_3 = edrDTO.getAaz107_3();
/* 182 */       if (aaz107_3 != null && !aaz107_3.equals("")) {
/* 183 */         Kc47 kc47_3 = new Kc47();
/* 184 */         CopyIgnoreProperty.copy(kc47, kc47_3);
/* 185 */         kc47_3.setEkz001(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_EKZ001"))));
/* 186 */         kc47_3.setAaz107(Long.valueOf(Long.parseLong(edrDTO.getAaz107_3())));
/* 187 */         if (DateUtil.sysDateToNum().longValue() < 20200101L) {
/* 188 */           kc47_3.setAkc030("涓崏鑽氨璇?);
/*     */         }
/* 190 */         Kb01 kb01 = sess.createQuery("from Kb01 where aaz107=:aaz107").setLong("aaz107", Long.parseLong(aaz107_3)).list().get(0);
/* 191 */         kc47_3.setGaa001(kb01.getGaa001());
/* 192 */         sess.save(kc47_3);
/*     */       } 
/*     */     } 
/* 195 */     return edrDTO;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit() throws AppException {
/* 203 */     HBSession sess = HBUtil.getHBSession();
/* 204 */     if (this.kc41List.size() <= 0) {
/* 205 */       throw new AppException("鏃犲熀鏈壒娈婄梾鐧昏浜嬩欢!");
/*     */     }
/* 207 */     Kc41 kc41 = this.kc41List.get(0);
/* 208 */     kc41.setAae014(SysUtil.getCacheCurrentUser().getUser().getOperatorname());
/* 209 */     kc41.setAae015(HBUtil.getSysdate());
/* 210 */     kc41.setAae016("1");
/* 211 */     sess.update(kc41);
/*     */   }
/*     */   public List<Kc41> getKc41List() {
/* 214 */     return this.kc41List;
/*     */   }
/*     */   public void setKc41List(List<Kc41> kc41List) {
/* 217 */     this.kc41List = kc41List;
/*     */   }
/*     */   public Long getAaz308() {
/* 220 */     return this.aaz308;
/*     */   }
/*     */   public void setAaz308(Long aaz308) {
/* 223 */     this.aaz308 = aaz308;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public EgDTO isTheBody(Long aac001) throws AppException {
/* 229 */     EgDTO dto = new EgDTO();
/*     */     try {
/* 231 */       MedicalCommonBS.getQualification1(aac001, HBUtil.getSysdate());
/* 232 */     } catch (Exception e) {
/* 233 */       if (e instanceof AppException) {
/* 234 */         dto.setFlag(-1);
/*     */       }
/*     */     } 
/* 237 */     HBSession sess = HBUtil.getHBSession();
/* 238 */     List<?> kc41List = sess.createQuery("from Kc41 a, Kc47 b,Kb01 c,Sysuser s where c.aaz107(+)=b.aaz107 and a.aka083 = '33' and a.aae140 in('20','25') and a.aaz267 = b.aaz267 and a.aae016='1' and a.aac001 =" + 
/* 239 */         aac001 + " and b.aac001=" + aac001 + " and s.username(+)=a.aae011 order by a.aaz267,b.ekz001").list();
/* 240 */     if (kc41List.isEmpty()) {
/* 241 */       dto.setFlag2(-1);
/*     */     }
/* 243 */     dto.setKc20List(kc41List);
/* 244 */     return dto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public EgDTO isTheBodys(Long aac001) throws AppException {
/* 251 */     EgDTO dto = new EgDTO();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 259 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/* 261 */     List<?> kc41List = null;
/* 262 */     if (aac001.longValue() == -1L) {
/* 263 */       kc41List = sess.createQuery("from Kc41 a, Kc47 b,Kb01 c,Sysuser s where c.aaz107(+)=b.aaz107 and a.aka083 = '33' and a.aae140 in('20','25') and a.aaz267 = b.aaz267 and a.aae016 in ('0','4','5') and s.username(+)=a.aae011 order by a.aaz267,b.ekz001")
/* 264 */         .list();
/*     */     } else {
/* 266 */       kc41List = sess.createQuery("from Kc41 a, Kc47 b,Kb01 c,Sysuser s where c.aaz107(+)=b.aaz107 and a.aka083 = '33' and a.aae140 in('20','25') and a.aaz267 = b.aaz267 and a.aae016 in ('0','4','5') and a.aac001 =" + 
/* 267 */           aac001 + " and b.aac001=" + aac001 + " and s.username(+)=a.aae011 order by a.aaz267,b.ekz001").list();
/*     */     } 
/* 269 */     if (kc41List.isEmpty()) {
/* 270 */       dto.setFlag2(-1);
/*     */     }
/* 272 */     dto.setKc20List(kc41List);
/* 273 */     return dto;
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
/* 284 */     Query query = HBUtil.getHBSession().createQuery("from Kc41 a where a.aaz308=:aaz308");
/* 285 */     query.setLong("aaz308", aaz308.longValue());
/* 286 */     this.kc41List = query.list();
/*     */   }
/*     */   
/*     */   public Object save() throws AppException {
/* 290 */     return null;
/*     */   }
/*     */   
/*     */   public List getAka035KeyAndValue(OrgInstitusectionDTO oiDTO) throws AppException {
/* 294 */     HBSession sess = HBUtil.getHBSession();
/* 295 */     Iterator<?> iterator = sess
/* 296 */       .createQuery("select distinct a.aka035,a.eke070 from Ka08 a where a.eke071='1' and aae100='1'").iterate();
/* 297 */     List<KeyAndValueDTO> keyLst = new ArrayList<KeyAndValueDTO>();
/* 298 */     while (iterator.hasNext()) {
/* 299 */       Object[] tmp = (Object[])iterator.next();
/* 300 */       String aka035 = (String)tmp[0];
/* 301 */       String eke070 = (String)tmp[1];
/* 302 */       KeyAndValueDTO dto = new KeyAndValueDTO();
/* 303 */       dto.setKey(aka035);
/* 304 */       dto.setValue(eke070);
/* 305 */       keyLst.add(dto);
/*     */     } 
/* 307 */     return keyLst;
/*     */   }
/*     */   public EgDTO checkAka120(String aka120, Long aac001) {
/* 310 */     EgDTO dot = new EgDTO();
/* 311 */     List<?> kc41List = HBUtil.getHBSession().createQuery(" from Kc41 a, Kc47 b,Kb01 c where c.aaz107(+)=b.aaz107 and a.aka083 = '33' and a.aae140='20' and a.aaz267 = b.aaz267 and a.aae016='1' and a.aac001 =" + aac001 + "and b.aka120=" + aka120).list();
/*     */     
/* 313 */     if (kc41List.isEmpty()) {
/* 314 */       dot.setFlag2(-1);
/*     */     } else {
/* 316 */       dot.setFlag2(0);
/* 317 */       dot.setKc20List(kc41List);
/*     */     } 
/* 319 */     return dot;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\medicalbenefitapplymgmt\bs\EspecialDiseaseRegBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
