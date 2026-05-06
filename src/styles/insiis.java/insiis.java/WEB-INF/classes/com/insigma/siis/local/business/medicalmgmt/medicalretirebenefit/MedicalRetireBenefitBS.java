/*     */ package WEB.com.insigma.siis.local.business.medicalmgmt.medicalretirebenefit;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.comm.CodeManager;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonnelInsuranceDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.UnitsPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac02;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac05;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac21;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac22;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac25;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.entity.Ac24;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.ArchivesPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.InsuranceRelation;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.InsuranceRelationInterFace;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessEventDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.business.common.entity.Ab01;
/*     */ import com.insigma.siis.local.business.common.entity.Ae10;
/*     */ import com.insigma.siis.local.business.common.search.CorpInfoDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.entity.Kcit;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalretirebenefit.MedInsurDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalretirebenefit.MedicalRetireBenefitDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs.SearchDTO;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insurereg.Ac02DTO;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insurereg.Ac20DTO;
/*     */ import com.insigma.siis.local.util.CopyEventBeanExtends;
/*     */ import com.insigma.siis.local.util.CopyEventBeanInterfaceTwo;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.util.ArrayList;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Vector;
/*     */ import net.sf.json.JSONArray;
/*     */ import net.sf.json.JSONObject;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ public class MedicalRetireBenefitBS
/*     */   extends BSSupport {
/*     */   private MedicalRetireBenefitDTO medicalRetireBenefitDTO;
/*     */   private List<Ac05> ac05List;
/*     */   
/*     */   public PersonnelInsuranceDTO getPersonnelInsuranceOne(long aac001, String aae140) throws AppException {
/*  52 */     HBSession session = HBUtil.getHBSession();
/*  53 */     PersonnelInsuranceDTO pi = new PersonnelInsuranceDTO();
/*     */     
/*  55 */     if (!aae140.equalsIgnoreCase("25") && !aae140.equalsIgnoreCase("26")) {
/*  56 */       Query query = session
/*  57 */         .createQuery("from Ac02 a where a.aac001=:aac001 and a.aae140 =:aae140 and a.aac008='1'");
/*  58 */       query.setLong("aac001", aac001);
/*  59 */       query.setString("aae140", aae140);
/*  60 */       List<Ac02> list = query.list();
/*  61 */       if (list.size() <= 0) {
/*  62 */         throw new AppException("璇ヤ汉鍛樻病鏈夋甯稿弬淇? + 
/*  63 */             CodeManager.getValueByCode("AAE140", aae140) + "闄╃!");
/*     */       }
/*  65 */       Ac02 ac02 = list.get(0);
/*  66 */       BeanUtil.propertyCopy(ac02, pi);
/*  67 */       query = session
/*  68 */         .createQuery("from Ac20 a where a.aaz157 = (select max(b.aaz157) from Ac20 b where b.aaz159 = :aaz159 and aac031<>'3')");
/*  69 */       query.setLong("aaz159", pi.getAaz159().longValue());
/*  70 */       List<Ac20> listac20 = query.list();
/*  71 */       if (listac20.size() > 0) {
/*     */         
/*  73 */         Ac20 ac20 = new Ac20();
/*  74 */         ac20 = listac20.get(0);
/*  75 */         BeanUtil.propertyCopy(ac20, pi);
/*  76 */         pi.setFlag("0");
/*     */       } else {
/*  78 */         query = session
/*  79 */           .createQuery("from Ac25 a where   a.aaz159 = :aaz159  and aac031<>'3' ");
/*  80 */         query.setLong("aaz159", pi.getAaz159().longValue());
/*  81 */         List<Ac25> listac25 = query.list();
/*  82 */         if (listac25.size() > 0) {
/*     */           
/*  84 */           Ac25 ac25 = new Ac25();
/*  85 */           ac25 = listac25.get(0);
/*  86 */           BeanUtil.propertyCopy(ac25, pi);
/*  87 */           pi.setFlag("1");
/*     */         } else {
/*  89 */           throw new AppException("璇ヤ汉鍛樻病鏈夊鎵樺叧绯?");
/*     */         } 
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
/* 101 */     return pi;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public CorpInfoDTO getCorpInfoByCode(Long aaz001) throws AppException {
/* 107 */     CorpInfoDTO dto = new CorpInfoDTO();
/* 108 */     HBSession sess = HBUtil.getHBSession();
/* 109 */     String hql = "from Ae10 a where a.aaz001=:aaz001";
/* 110 */     Query query = sess.createQuery(hql);
/* 111 */     query.setLong("aaz001", aaz001.longValue());
/* 112 */     Ae10 ae10 = (Ae10)query.uniqueResult();
/*     */     
/* 114 */     hql = "from Ab01 a where a.aaz001=:aaz001";
/* 115 */     query = sess.createQuery(hql);
/* 116 */     query.setLong("aaz001", aaz001.longValue());
/* 117 */     Ab01 ab01 = (Ab01)query.uniqueResult();
/*     */     
/* 119 */     if (ab01 == null) {
/* 120 */       throw new AppException("鍗曚綅缂栫爜涓嶅瓨鍦?);
/*     */     }
/*     */     
/* 123 */     BeanUtil.propertyCopy(ab01, dto);
/* 124 */     dto.setAab004(ae10.getAab004());
/* 125 */     return dto;
/*     */   }
/*     */   
/*     */   public Double calculateBenefit(String aac001) throws AppException {
/* 129 */     HBSession session = HBUtil.getHBSession();
/*     */     
/* 131 */     SysCal syscal = new SysCal();
/* 132 */     syscal.getPjym();
/* 133 */     String hql = "select eaa023 from aa02 where eaa022='95'  and eaa021=" + syscal.getPjym();
/* 134 */     List<E> s = session.createSQLQuery(hql).list();
/* 135 */     if (s.isEmpty()) {
/* 136 */       hql = "select max(eaa023) from aa02 where eaa022='95' ";
/*     */       
/* 138 */       return new Double(session.createSQLQuery(hql).uniqueResult().toString());
/*     */     } 
/* 140 */     return new Double(s.get(0).toString());
/*     */   }
/*     */ 
/*     */   
/*     */   public List<MedInsurDTO> getMedInsurInfo(SearchDTO dto) throws AppException {
/* 145 */     HBSession session = HBUtil.getHBSession();
/* 146 */     CommonQueryBS query = new CommonQueryBS();
/* 147 */     query.setConnection(session.connection());
/* 148 */     StringBuffer buffer = new StringBuffer();
/* 149 */     SysCal syscal = new SysCal();
/* 150 */     buffer.append("select  a.aae140,a.ezd001,a.aac031,a.aac001,a.aaz289,b.aac008,b.eac070 ,c.aaa044 from ac20ac25 a,ac02 b ,aa05 c  where  c.aaz289=a.aaz289 and  a.aaz159=b.aaz159 and a.aae140 like '2%' and a.aac031=1 and b.eac070='1'  and c.aae100='1' and  " + syscal.getPjym() + " between AAE041 and AAE042  and a.aac001=" + dto.getAac001() + " order by a.aae140");
/* 151 */     query.setQuerySQL(buffer.toString());
/* 152 */     Vector<?> vector = query.query();
/* 153 */     Iterator<?> iterator = vector.iterator();
/* 154 */     List<MedInsurDTO> list = null;
/* 155 */     if (iterator.hasNext()) {
/* 156 */       list = new ArrayList<MedInsurDTO>();
/* 157 */       while (iterator.hasNext()) {
/* 158 */         MedInsurDTO meddto = new MedInsurDTO();
/* 159 */         HashMap tmp = (HashMap)iterator.next();
/*     */         
/* 161 */         CopyEventBeanExtends.copyHashMap(tmp, meddto);
/* 162 */         list.add(meddto);
/*     */       } 
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 169 */     return list;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public MedicalRetireBenefitDTO getMedicalRetireBenefitDTO() {
/* 175 */     return this.medicalRetireBenefitDTO;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setMedicalRetireBenefitDTO(MedicalRetireBenefitDTO medicalRetireBenefitDTO) {
/* 181 */     this.medicalRetireBenefitDTO = medicalRetireBenefitDTO;
/*     */   }
/*     */ 
/*     */   
/*     */   public Object save(MedicalRetireBenefitDTO medicalRetireBenefitDTO) throws AppException {
/* 186 */     HBSession sess = HBUtil.getHBSession();
/* 187 */     Kcit kcit = new Kcit();
/* 188 */     BeanUtil.propertyCopy(medicalRetireBenefitDTO, kcit);
/* 189 */     kcit.setEac059("08");
/* 190 */     kcit.setEac060("鍖讳繚閫€浼戞牳瀹?);
/* 191 */     kcit.setEae003("1");
/* 192 */     kcit.setEac061(Long.valueOf(medicalRetireBenefitDTO.getEae007().toString().substring(0, 6)));
/* 193 */     sess.save(kcit);
/* 194 */     sess.flush();
/* 195 */     return null;
/*     */   }
/*     */   public Object saveToadd(MedicalRetireBenefitDTO retirebenefitdto) throws AppException {
/* 198 */     retirebenefitdto.getAc20();
/* 199 */     String cb = "AC20";
/* 200 */     String aae140 = "";
/* 201 */     Long aaz308 = null;
/*     */     
/* 203 */     HBSession sess = HBUtil.getHBSession();
/* 204 */     StringBuffer hql = new StringBuffer();
/* 205 */     List<E> s = null;
/* 206 */     Ac20 ac20_1 = null;
/* 207 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/* 208 */     JSONArray jList = JSONArray.fromObject(retirebenefitdto.getGrid2Data());
/* 209 */     eventDto.setAaz002(retirebenefitdto.getAaz002());
/*     */ 
/*     */     
/* 212 */     for (int i = 0; i < jList.size(); i++) {
/* 213 */       JSONObject jObj = jList.getJSONObject(i);
/* 214 */       if (jObj.getBoolean("check") && jObj.getString("aae140").equals("20")) {
/* 215 */         s = sess.createSQLQuery("select aae140 from ka_tx t where eke029='0'  and inStr(t.eke030," + jObj.getString("aaz289") + ",1,1)>0 ").list();
/* 216 */         if (!s.isEmpty()) {
/* 217 */           cb = "AC25";
/* 218 */           aae140 = s.get(0).toString();
/*     */         
/*     */         }
/* 221 */         else if (retirebenefitdto.getAaz001().longValue() == 125741L || retirebenefitdto.getAaz001().longValue() == 216876L || retirebenefitdto.getAaz001().longValue() == 249042L || 
/* 222 */           retirebenefitdto.getAaz001().longValue() == 249043L || retirebenefitdto.getAaz001().longValue() == 129881L || retirebenefitdto.getAaz001().longValue() == 216877L) {
/* 223 */           cb = "AC25";
/* 224 */           aae140 = "20";
/*     */         } 
/*     */       } 
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 233 */     for (int k = 0; k < retirebenefitdto.getAc20().size(); k++) {
/* 234 */       ac20_1 = retirebenefitdto.getAc20().get(k);
/* 235 */       for (int j = 0; j < jList.size(); j++) {
/* 236 */         JSONObject jo = jList.getJSONObject(j);
/*     */         
/* 238 */         if (jo.getBoolean("check") && jo.getString("aae140").equals(ac20_1.getAae140())) {
/* 239 */           if (!aae140.equals(""))
/*     */           {
/*     */             
/* 242 */             if (jo.getString("aae140").equals("20")) {
/* 243 */               ac20_1.setEzd001(aae140);
/*     */             }
/*     */           }
/* 246 */           ac20_1.setAaz289(Long.valueOf(jo.getLong("aaz289")));
/*     */           
/* 248 */           if (jo.getString("aae140").equals("21"))
/*     */           {
/*     */             
/* 251 */             if (jo.getString("aaz289").equals("2102")) {
/*     */ 
/*     */               
/* 254 */               ac20_1.setEzd001("29");
/*     */             } else {
/* 256 */               ac20_1.setEzd001("21");
/*     */             } 
/*     */           }
/*     */ 
/*     */           
/* 261 */           SysCal syscal = new SysCal();
/*     */           
/* 263 */           ac20_1.setAae030(syscal.getOpym());
/*     */ 
/*     */           
/* 266 */           eventDto.setAaz309("AC22");
/*     */           try {
/* 268 */             aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/* 269 */           } catch (Exception e) {
/* 270 */             throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */           } 
/* 272 */           Ac22 ac22 = new Ac22();
/* 273 */           CopyEventBeanExtends.copy(ac20_1, ac22);
/* 274 */           if (cb.equals("AC20")) {
/* 275 */             ac22.setEzd002("0");
/*     */           } else {
/* 277 */             ac22.setEzd002("1");
/*     */           } 
/* 279 */           ac22.setAaz308(aaz308);
/* 280 */           ac22.setAaz157(
/* 281 */               Long.valueOf(HBUtil.getSequence("SQ_AAZ157")));
/* 282 */           ac22.setAac050("02");
/* 283 */           ac22.setEaz132("5");
/* 284 */           ac22.setAae002(syscal.getOpym());
/* 285 */           ac22.setAae036(HBUtil.getSysdate());
/* 286 */           ac22.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/*     */ 
/*     */           
/* 289 */           if (ac22.getAaz001().longValue() == 1169L || ac22.getAaz001().longValue() == 47206L || ac22.getAaz001().longValue() == 19471L) {
/* 290 */             ac22.setAaz001(Long.valueOf(125741L));
/* 291 */             ac22.setAab033("0");
/* 292 */             ac22.setEzd002("1");
/*     */           } 
/* 294 */           if (ac22.getAaz001().longValue() == 246852L) {
/* 295 */             ac22.setAaz001(Long.valueOf(249042L));
/* 296 */             ac22.setAab033("0");
/* 297 */             ac22.setEzd002("1");
/*     */           } 
/* 299 */           if (ac22.getAaz001().longValue() == 3689L) {
/* 300 */             ac22.setAaz001(Long.valueOf(216876L));
/* 301 */             ac22.setAab033("0");
/* 302 */             ac22.setEzd002("1");
/*     */           } 
/* 304 */           if (ac22.getAaz001().longValue() == 246853L) {
/* 305 */             ac22.setAaz001(Long.valueOf(249043L));
/* 306 */             ac22.setAab033("0");
/* 307 */             ac22.setEzd002("1");
/*     */           } 
/*     */           
/* 310 */           if (ac22.getAae140().equals("20")) {
/* 311 */             ac22.setEzd001("20");
/*     */           }
/* 313 */           sess.save(ac22);
/* 314 */           sess.flush();
/*     */           
/* 316 */           Ac05 ac05 = new Ac05();
/* 317 */           ac05.setAac050("08");
/* 318 */           ac05.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/*     */           
/* 320 */           ac05.setAae035(syscal.getOpym());
/* 321 */           ac05.setAae036(HBUtil.getSysdate());
/* 322 */           ac05.setAae160("鍖讳繚閫€浼?);
/* 323 */           ac05.setAaz159(ac20_1.getAaz159());
/* 324 */           ac05.setAaz157(ac20_1.getAaz157());
/* 325 */           eventDto.setAaz309("AC05");
/*     */           try {
/* 327 */             aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/* 328 */           } catch (Exception e) {
/* 329 */             throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */           } 
/* 331 */           ac05.setAaz308(aaz308);
/* 332 */           sess.save(ac05);
/* 333 */           sess.flush();
/* 334 */           Ac02 dto_old = (Ac02)sess.createQuery("from Ac02 where aaz159=" + ac20_1.getAaz159()).uniqueResult();
/* 335 */           Ac02 dto = new Ac02();
/* 336 */           CopyEventBeanExtends.copy(dto_old, dto);
/* 337 */           dto.setAaz308(dto_old.getAaz308());
/*     */           
/* 339 */           dto.setEac070("2");
/*     */           
/* 341 */           List<Ac24> ac24Lst = CopyEventBeanExtends.sidelongToLongitudinals(true, dto_old, dto, Ac24.class, (CopyEventBeanInterfaceTwo)new Object(this));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 351 */           if (ac24Lst.size() > 0) {
/* 352 */             for (int m = 0; m < ac24Lst.size(); m++) {
/* 353 */               ((Ac24)ac24Lst.get(m)).setAaz162(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ162"))));
/* 354 */               ((Ac24)ac24Lst.get(m)).setAaz308(aaz308);
/* 355 */               if (((Ac24)ac24Lst.get(m)).getAae122().equals("eac070")) {
/* 356 */                 ((Ac24)ac24Lst.get(m)).setEae001("AC02");
/*     */               }
/* 358 */               else if (cb.equals("AC20")) {
/* 359 */                 ((Ac24)ac24Lst.get(m)).setEae001("AC20");
/*     */               } else {
/* 361 */                 ((Ac24)ac24Lst.get(m)).setEae001("AC25");
/*     */               } 
/*     */ 
/*     */ 
/*     */               
/* 366 */               sess.save(ac24Lst.get(m));
/* 367 */               sess.flush();
/*     */             } 
/*     */           }
/* 370 */           Ac21 ac21_1 = new Ac21();
/* 371 */           CopyEventBeanExtends.copy(dto, ac21_1);
/* 372 */           ac21_1.setAaz308(aaz308);
/* 373 */           ac21_1.setEac070("2");
/* 374 */           ac21_1.setAae030(syscal.getOpym());
/* 375 */           ac21_1.setAac050("08");
/* 376 */           ac21_1.setEaz132("5");
/* 377 */           ac21_1.setAae002(syscal.getOpym());
/* 378 */           sess.save(ac21_1);
/*     */         } 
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
/*     */ 
/*     */     
/* 392 */     sess.flush();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 398 */     return null;
/*     */   }
/*     */   public List<Ac20> saveToLong(MedicalRetireBenefitDTO retirebenefitdto) throws AppException {
/* 401 */     List<Ac20> dd = new ArrayList<Ac20>();
/*     */     
/* 403 */     Long aaz308 = null;
/* 404 */     String flag = "";
/* 405 */     List<Ac20> s = null;
/* 406 */     MedInsurDTO mdto = new MedInsurDTO();
/* 407 */     HBSession sess = HBUtil.getHBSession();
/* 408 */     UnitsPublicBS bs = new UnitsPublicBS();
/* 409 */     SysCal syscal = new SysCal();
/* 410 */     String name = SysUtil.getCacheCurrentUser().getUser().getUsername();
/* 411 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/* 412 */     eventDto.setAaz002(retirebenefitdto.getAaz002());
/* 413 */     s = sess.createQuery(" from Ac20 where aac001=" + retirebenefitdto.getAac001() + "  and aac031='1' and aae140<>'27' ").list();
/*     */     
/* 415 */     if (!s.isEmpty()) {
/* 416 */       flag = "AC20";
/*     */     } else {
/*     */       
/* 419 */       s = sess.createQuery(" from Ac25 where aac001=" + retirebenefitdto.getAac001() + " and aac031='1' and aae140<>'27'  ").list();
/* 420 */       flag = "AC25";
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 426 */     for (int i = 0; i < s.size(); i++) {
/* 427 */       Ac20 d1 = new Ac20();
/* 428 */       if (flag.equals("AC20")) {
/* 429 */         Ac20 a = s.get(i);
/* 430 */         Ac20 ac2 = s.get(i);
/* 431 */         CopyEventBeanExtends.copy(s.get(i), mdto);
/*     */       } else {
/*     */         
/* 434 */         CopyEventBeanExtends.copy(s.get(i), mdto);
/*     */       } 
/*     */       
/* 437 */       CopyEventBeanExtends.copy(mdto, d1);
/* 438 */       dd.add(d1);
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*     */       try {
/* 444 */         aaz308 = BusinessLogBS.initializeBusEvent(retirebenefitdto.getAaz002(), "AC05");
/* 445 */       } catch (Exception e) {
/* 446 */         throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */       } 
/* 448 */       Ac05 ac05 = new Ac05();
/* 449 */       ac05.setAaz308(aaz308);
/* 450 */       ac05.setAac050("05");
/* 451 */       ac05.setAaz159(new Long(mdto.getAaz159()));
/* 452 */       ac05.setAaz157(new Long(mdto.getAaz157()));
/* 453 */       ac05.setAae035(syscal.getOpym());
/* 454 */       ac05.setAae160("鍖讳繚閫€浼?);
/* 455 */       ac05.setAae036(HBUtil.getSysdate());
/* 456 */       ac05.setAae011(name);
/* 457 */       sess.save(ac05);
/* 458 */       Ac24 ac24 = new Ac24();
/* 459 */       ac24.setAaz308(aaz308);
/* 460 */       ac24.setEae001(flag);
/* 461 */       ac24.setAaz162(Long.valueOf(HBUtil.getSequence("SQ_AAZ162")));
/* 462 */       ac24.setAae122("aac031");
/* 463 */       ac24.setAae123(mdto.getAac031());
/* 464 */       ac24.setAae124("3");
/* 465 */       ac24.setAae121("涓汉缂磋垂鐘舵€?);
/* 466 */       sess.save(ac24);
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 471 */     return dd;
/*     */   }
/*     */   
/*     */   public void load(Long aaz308) throws AppException {
/* 475 */     HBSession session = HBUtil.getHBSession();
/* 476 */     String s = "";
/* 477 */     SysCal syscal = new SysCal();
/* 478 */     ArchivesPublicBS bs = new ArchivesPublicBS();
/* 479 */     List<Ac02DTO> list_ac02 = new ArrayList<Ac02DTO>();
/* 480 */     List<Ac20DTO> list_ac20 = new ArrayList<Ac20DTO>();
/*     */     
/* 482 */     Query query_ac05 = HBUtil.getHBSession().createQuery(
/* 483 */         "from Ac05 a where  aac050='08' and  a.aaz308=:aaz308");
/* 484 */     query_ac05.setLong("aaz308", aaz308.longValue());
/* 485 */     List<Ac05> ac05Lst = query_ac05.list();
/* 486 */     if (ac05Lst != null && !ac05Lst.isEmpty()) {
/*     */       
/* 488 */       for (int i = 0; i < ac05Lst.size(); i++) {
/* 489 */         Ac21 ac21 = (Ac21)session.load(Ac21.class, ((Ac05)ac05Lst.get(i)).getAaz308());
/* 490 */         Ac02DTO ac02 = new Ac02DTO();
/* 491 */         CopyEventBeanExtends.copy(ac21, ac02);
/*     */         
/* 493 */         ac02.setAac008("1");
/* 494 */         ac02.setAae031(ac21.getAae030());
/* 495 */         ac02.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 496 */         ac02.setAae036(HBUtil.getSysdate());
/* 497 */         list_ac02.add(ac02);
/*     */       } 
/*     */ 
/*     */ 
/*     */       
/* 502 */       if (!list_ac02.isEmpty()) {
/* 503 */         list_ac02.size();
/* 504 */         bs.insuredRelationMaintain(list_ac02, "", (InsuranceRelationInterFace)new InsuranceRelation());
/* 505 */         session.flush();
/*     */       } 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\medicalretirebenefit\MedicalRetireBenefitBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
