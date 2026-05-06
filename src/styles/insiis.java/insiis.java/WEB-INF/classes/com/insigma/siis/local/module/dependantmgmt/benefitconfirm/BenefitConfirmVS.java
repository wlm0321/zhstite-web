/*     */ package WEB.com.insigma.siis.local.module.dependantmgmt.benefitconfirm;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.sys.oplog.OpLogManager;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PeopleInsuranceDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20ac25;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitEventBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitItemDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac60;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac61;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ import com.insigma.siis.local.business.common.search.IntelligentSearchBS;
/*     */ import com.insigma.siis.local.business.common.search.PersonDetailsDTO;
/*     */ import com.insigma.siis.local.business.dependant.bs.AcceptConfirmDTO;
/*     */ import com.insigma.siis.local.business.dependant.bs.BenefitCalculateDTO;
/*     */ import com.insigma.siis.local.business.dependant.bs.BenefitConfirmDTO;
/*     */ import com.insigma.siis.local.business.dependant.bs.BenefitConfirmEventBS;
/*     */ import com.insigma.siis.local.business.dependant.bs.CheckDeathDTO;
/*     */ import com.insigma.siis.local.business.dependant.bs.PersonInfoDTO;
/*     */ import com.insigma.siis.local.business.dependant.bs.RelationDTO;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.PersonnelCollectBS;
/*     */ import com.insigma.siis.local.business.injury.entity.Lc13;
/*     */ import com.insigma.siis.local.business.injury.entity.Lc13Id;
/*     */ import com.insigma.siis.local.business.injury.entity.Lc31;
/*     */ import com.insigma.siis.local.business.injury.entity.SYWMessage;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.bs.BackInputBS;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.bs.BackInputSaveDTO;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.bs.OldBenfitconfirmBS;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.bs.OldBenfitconfirmDTO;
/*     */ import com.insigma.siis.local.business.ygzwutil.bs.YgBS;
/*     */ import com.insigma.siis.local.business.ygzwutil.bs.YgDTO;
/*     */ import com.insigma.siis.local.common.BankAccount.BankAccountDTO;
/*     */ import com.insigma.siis.local.common.BankAccount.BankAccountPublic;
/*     */ import com.insigma.siis.local.common.qmcb.QmcbService;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import net.sf.json.JSONArray;
/*     */ import net.sf.json.JSONObject;
/*     */ import org.hibernate.Query;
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
/*     */ public class BenefitConfirmVS
/*     */   extends VSSupport
/*     */ {
/*     */   public String searchaae010(Long aac001) throws AppException {
/*  67 */     return (new BenefitConfirmEventBS()).searchaae010(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<OldBenfitconfirmDTO> basicVerify(Long aac001) throws AppException {
/*  78 */     OldBenfitconfirmBS bs = new OldBenfitconfirmBS();
/*  79 */     return bs.basicVerify(aac001);
/*     */   }
/*     */ 
/*     */   
/*     */   public List<OldBenfitconfirmDTO> getEae003(String aac001) throws AppException {
/*  84 */     OldBenfitconfirmBS bs = new OldBenfitconfirmBS();
/*  85 */     return bs.getEae003(aac001);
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
/*     */   public CheckDeathDTO checkDeath(Long aac001) throws AppException {
/*  98 */     return (new BenefitConfirmEventBS()).checkDeath(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public PersonInfoDTO findAddress(Long aac001) throws AppException {
/* 105 */     return (new BenefitConfirmEventBS()).findAddressBS(aac001);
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
/*     */   public PersonDetailsDTO aac001_find(String eac001) throws AppException {
/* 119 */     return (new BenefitConfirmEventBS()).aac001Search(eac001);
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
/*     */   public PersonDetailsDTO checkStatus(String eac001) throws AppException {
/* 132 */     (new BenefitConfirmEventBS()).checkStatus(eac001);
/* 133 */     return (new IntelligentSearchBS()).getPersonByCode(eac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean checkInsurance(String eac001) throws AppException {
/* 142 */     return (new BenefitConfirmEventBS()).checkInsurance(eac001);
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
/*     */   public List<BenefitCalculateDTO> calculateBenefit(String eac049, Long eae007) throws AppException {
/* 156 */     BenefitCalculateDTO dto = new BenefitCalculateDTO();
/* 157 */     dto.setEac049(eac049);
/* 158 */     dto.setAae041(eae007);
/* 159 */     return (new BenefitConfirmEventBS()).calcBenefit(dto);
/*     */   }
/*     */   public List<BenefitCalculateDTO> calculateInjuryBenefit(String eac049, Long eae007, String aae144, String aic333, String aaz253, String eie001, String aac006, String elc001, String alc040) throws AppException {
/* 162 */     BenefitCalculateDTO dto = new BenefitCalculateDTO();
/* 163 */     dto.setEac049(eac049);
/* 164 */     dto.setAae144(aae144);
/* 165 */     dto.setAic333(aic333);
/* 166 */     dto.setAaz253(aaz253);
/* 167 */     dto.setEie001(eie001);
/* 168 */     dto.setAac006(Long.valueOf(aac006));
/* 169 */     dto.setElc001(Double.valueOf(elc001));
/* 170 */     dto.setAlc040(alc040);
/* 171 */     dto.setAae041(eae007);
/* 172 */     return (new BenefitConfirmEventBS()).calculateBenefit(dto);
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
/*     */   public void save(BenefitConfirmDTO benefitConfirmDTO) throws Exception {
/*     */     Long aaz002;
/* 185 */     BenefitConfirmEventBS benefitConfirmEventBS = new BenefitConfirmEventBS();
/* 186 */     String eac049 = benefitConfirmDTO.getEac049();
/* 187 */     if (eac049.equals("17")) {
/* 188 */       aaz002 = BusinessLogBS.initializeBusLog("L20001", "2");
/*     */     } else {
/* 190 */       aaz002 = BusinessLogBS.initializeBusLog("I20001", "2");
/*     */     } 
/* 192 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "AC80");
/*     */ 
/*     */     
/* 195 */     if (benefitConfirmDTO.getSendflag() != null && !"".equals(benefitConfirmDTO.getSendflag())) {
/* 196 */       SYWMessage sywm = new SYWMessage();
/* 197 */       sywm.setAac001(benefitConfirmDTO.getAac001());
/* 198 */       sywm.setEac101(benefitConfirmDTO.getEac101s());
/* 199 */       sywm.setAae006(benefitConfirmDTO.getAae006s());
/* 200 */       sywm.setAae007(benefitConfirmDTO.getAae007s());
/* 201 */       sywm.setMessagecontent(benefitConfirmDTO.getMessagecontents());
/* 202 */       sywm.setAddressee(benefitConfirmDTO.getAddressee());
/* 203 */       sywm.setSendflag(benefitConfirmDTO.getSendflag());
/* 204 */       sywm.setAaz002(aaz002);
/* 205 */       sywm.setAaz308(aaz308);
/* 206 */       sywm.setAaa121("L10001");
/* 207 */       sywm.save();
/*     */     } 
/*     */ 
/*     */     
/* 211 */     Long aaz159 = Long.valueOf(0L);
/* 212 */     SysCal sysCal = new SysCal();
/* 213 */     Long aae002 = sysCal.getPyym();
/* 214 */     benefitConfirmDTO.setAae002(aae002);
/* 215 */     benefitConfirmDTO.setAaz308(aaz308);
/* 216 */     benefitConfirmDTO.setAaz002(aaz002);
/* 217 */     benefitConfirmDTO.setAaz159(aaz159);
/* 218 */     String aaa036 = null;
/* 219 */     String eae003 = null;
/* 220 */     benefitConfirmDTO.setAaz002(aaz002);
/*     */ 
/*     */     
/* 223 */     if (benefitConfirmDTO.getAaz001().equals("37402") || benefitConfirmDTO.getAaz001().longValue() == 37402L) {
/* 224 */       aaa036 = "901700";
/* 225 */       eae003 = "92";
/* 226 */     } else if (benefitConfirmDTO.getAaz001().equals("38214") || benefitConfirmDTO.getAaz001().longValue() == 38214L) {
/* 227 */       aaa036 = "111700";
/* 228 */       eae003 = "91";
/* 229 */     } else if (eac049.equals("17")) {
/* 230 */       if (benefitConfirmDTO.getEie001().equals("1")) {
/* 231 */         aaa036 = "301800";
/* 232 */         eae003 = "93";
/*     */       } else {
/* 234 */         aaa036 = "301700";
/* 235 */         eae003 = "93";
/*     */       } 
/* 237 */     } else if (eac049.equals("20")) {
/* 238 */       aaa036 = "900015";
/* 239 */       eae003 = "92";
/*     */     } else {
/* 241 */       aaa036 = "101700";
/* 242 */       eae003 = "90";
/*     */     } 
/*     */     
/* 245 */     benefitConfirmDTO.setAaa036(aaa036);
/* 246 */     benefitConfirmDTO.setEae003(eae003);
/*     */ 
/*     */     
/* 249 */     benefitConfirmEventBS.setBenefitConfirmDTO(benefitConfirmDTO);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 255 */     RelationDTO relationDTO = new RelationDTO();
/* 256 */     BeanUtil.propertyCopy(benefitConfirmDTO, relationDTO);
/*     */ 
/*     */     
/* 259 */     JSONArray jsonArray = JSONArray.fromObject(benefitConfirmDTO.getListData());
/* 260 */     List<AcceptConfirmDTO> ac73ItemLst = new ArrayList<AcceptConfirmDTO>();
/* 261 */     for (int i = 0; i < jsonArray.size(); i++) {
/* 262 */       AcceptConfirmDTO ac73DTO = new AcceptConfirmDTO();
/*     */       
/* 264 */       JSONObject jObj = jsonArray.getJSONObject(i);
/* 265 */       String aaa036_mx = jObj.getString("aaa036");
/* 266 */       Long aae041 = new Long(jObj.getString("aae041"));
/* 267 */       Double aae019 = new Double(jObj.getString("aae019"));
/* 268 */       ac73DTO.setAaz308(aaz308);
/* 269 */       ac73DTO.setAaa036(aaa036_mx);
/* 270 */       ac73DTO.setAae041(aae041);
/* 271 */       ac73DTO.setAae019(aae019);
/* 272 */       ac73ItemLst.add(ac73DTO);
/*     */     } 
/*     */ 
/*     */     
/* 276 */     benefitConfirmEventBS.setAc73DTO_List(ac73ItemLst);
/* 277 */     benefitConfirmEventBS.setRelationDTO(relationDTO);
/* 278 */     benefitConfirmEventBS.save();
/*     */     
/* 280 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/* 282 */     boolean flag = false;
/*     */     
/* 284 */     if (benefitConfirmDTO.getEac049().equals("17") && benefitConfirmDTO.getEie001().equals("1")) {
/* 285 */       Query query = sess.createQuery("from Lc31 a where a.aac001=:aac001 and a.ala040='00'");
/* 286 */       query.setLong("aac001", benefitConfirmDTO.getAaz253().longValue());
/* 287 */       Lc31 lc31 = (Lc31)query.uniqueResult();
/* 288 */       if (lc31 == null) {
/* 289 */         throw new AppException("璇ヤ汉鍛樻病鏈夋浜＄殑鐧昏淇℃伅锛?);
/*     */       }
/* 291 */       if (lc31.getElc054().equals("1")) {
/* 292 */         flag = true;
/*     */       }
/*     */     } 
/*     */     
/* 296 */     if (flag) {
/*     */ 
/*     */       
/* 299 */       PeopleInsuranceDTO dto = new PeopleInsuranceDTO();
/* 300 */       PersonnelCollectBS personnelCollectBS = new PersonnelCollectBS();
/* 301 */       dto = personnelCollectBS.getPersonInsureInfo(benefitConfirmDTO.getAaz253(), "30");
/* 302 */       if (dto.getAaz159() == null) {
/* 303 */         throw new AppException("璇ヤ汉鍛樻病鏈夊弬鍔犲伐浼や繚闄╋紒");
/*     */       }
/* 305 */       benefitConfirmDTO.setAaz159(dto.getAaz159());
/*     */       
/* 307 */       Query query = sess.createQuery("from Lc31 a where a.aac001=:aac001 and a.ala040='00'");
/* 308 */       query.setLong("aac001", benefitConfirmDTO.getAaz253().longValue());
/* 309 */       Lc31 lc31 = (Lc31)query.uniqueResult();
/* 310 */       if (lc31 == null) {
/* 311 */         throw new AppException("璇ヤ汉鍛樻病鏈夋浜＄殑鐧昏淇℃伅锛?);
/*     */       }
/*     */       
/* 314 */       Lc13Id lc13id = new Lc13Id();
/* 315 */       lc13id.setAac001(benefitConfirmDTO.getAaz253());
/* 316 */       lc13id.setAaa036("301800");
/* 317 */       lc13id.setAaz308(benefitConfirmDTO.getAaz308());
/* 318 */       Lc13 lc13 = new Lc13();
/* 319 */       lc13.setAaz001(((Ac20ac25)dto.getAc20List().get(0)).getAaz001());
/* 320 */       lc13.setId(lc13id);
/* 321 */       BeanUtil.propertyCopy(benefitConfirmDTO, lc13);
/* 322 */       lc13.setAaz127(lc31.getAaz127());
/* 323 */       lc13.setAae019(benefitConfirmDTO.getEac050());
/* 324 */       lc13.setEjc005("0");
/* 325 */       sess.save(lc13);
/*     */     } else {
/* 327 */       Long aaz308_once = BusinessLogBS.initializeBusEvent(aaz002, "ACD1");
/* 328 */       OnceBenefitEventBS onceBenefitEventBS = new OnceBenefitEventBS();
/* 329 */       List<OnceBenefitItemDTO> onceBenefitList = new ArrayList<OnceBenefitItemDTO>();
/*     */ 
/*     */       
/* 332 */       Double eac046 = Double.valueOf(0.0D);
/* 333 */       for (int j = 0; j < jsonArray.size(); j++) {
/* 334 */         JSONObject jObj = jsonArray.getJSONObject(j);
/* 335 */         String aaa036_mx = jObj.getString("aaa036");
/* 336 */         Long aae041 = new Long(jObj.getString("aae041"));
/* 337 */         Double aae019 = new Double(jObj.getString("aae019"));
/* 338 */         Long eac062 = new Long(jObj.getString("eac062"));
/* 339 */         Double eac063 = new Double(jObj.getString("eac063"));
/*     */         
/* 341 */         OnceBenefitItemDTO onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 342 */         onceBenefitItemDTO.setAaz308(aaz308_once);
/* 343 */         onceBenefitItemDTO.setAaa036(aaa036_mx);
/* 344 */         onceBenefitItemDTO.setAae019(aae019);
/* 345 */         onceBenefitItemDTO.setAae041(aae041);
/* 346 */         onceBenefitItemDTO.setEac062(eac062);
/* 347 */         onceBenefitItemDTO.setEac063(eac063);
/* 348 */         onceBenefitList.add(onceBenefitItemDTO);
/*     */         
/* 350 */         eac046 = Double.valueOf(eac046.doubleValue() + eac063.doubleValue());
/*     */       } 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 356 */       onceBenefitEventBS.setItems(onceBenefitList);
/*     */       
/* 358 */       OnceBenefitDTO onceBenefitDTO = new OnceBenefitDTO();
/* 359 */       BeanUtil.propertyCopy(benefitConfirmDTO, onceBenefitDTO);
/* 360 */       onceBenefitDTO.setAaz001(benefitConfirmDTO.getAaz001());
/* 361 */       onceBenefitDTO.setEae003(benefitConfirmDTO.getEae003());
/* 362 */       onceBenefitDTO.setAaz308(aaz308_once);
/* 363 */       onceBenefitDTO.setEac046(eac046);
/* 364 */       onceBenefitEventBS.setOnceBenefitDTO(onceBenefitDTO);
/* 365 */       onceBenefitEventBS.save();
/*     */     } 
/*     */     
/* 368 */     Query ac60Query = sess.createQuery("from Ac60 t where t.id.aac001=:aac001 and t.id.eae003 in ('12') and t.aae116='0' ");
/* 369 */     ac60Query.setLong("aac001", benefitConfirmDTO.getAac001().longValue());
/* 370 */     List<Ac60> ac60Lst = ac60Query.list();
/*     */ 
/*     */     
/* 373 */     if (benefitConfirmDTO.getEac049().equals("20") && 
/* 374 */       !ac60Lst.isEmpty()) {
/*     */       
/* 376 */       String hql = "from Ac61 a where a.aac001=:aac001 and a.aaa036 in ('121108','121007','121008','121921','122512','122513')";
/* 377 */       Query query1 = sess.createQuery(hql);
/* 378 */       query1.setLong("aac001", benefitConfirmDTO.getAac001().longValue());
/* 379 */       Ac61 ac61s = (Ac61)query1.uniqueResult();
/* 380 */       List<Ac61> list = query1.list();
/* 381 */       if (list.size() > 0) {
/*     */         
/* 383 */         Long nowTime = sysCal.getPyym();
/* 384 */         Double aa = Double.valueOf(0.0D);
/* 385 */         for (Ac61 ac61ss : list) {
/* 386 */           ac61s.setAae042(new Long(DateUtil.addMonths(nowTime.intValue(), -1)));
/* 387 */           aa = Double.valueOf(aa.doubleValue() + ac61ss.getAae019().doubleValue());
/*     */         } 
/*     */         
/* 390 */         sess.update(ac61s);
/*     */ 
/*     */ 
/*     */         
/* 394 */         BenefitConfirmEventBS benefitConfirmEventBS1 = new BenefitConfirmEventBS();
/* 395 */         Double money = benefitConfirmEventBS1.calcJBReturn(benefitConfirmDTO.getAac001(), Long.valueOf(201110L));
/* 396 */         BackInputSaveDTO savedto = new BackInputSaveDTO();
/* 397 */         SysCal syscal = new SysCal();
/*     */ 
/*     */         
/* 400 */         Long aaz308_back = BusinessLogBS.initializeBusEvent(aaz002, "AC67");
/* 401 */         savedto.setAae002(syscal.getPyym());
/* 402 */         savedto.setAaz308(aaz308_back);
/* 403 */         savedto.setAae140("12");
/* 404 */         savedto.setAac001(benefitConfirmDTO.getAac001());
/* 405 */         savedto.setAae019(Double.valueOf(-money.doubleValue()));
/* 406 */         savedto.setAae013("绀句細鏁戝姪鏂板寰呴亣鑷姩鎵ｉ櫎灞呬繚寰呴亣锛?);
/*     */         
/* 408 */         BackInputBS backBS = new BackInputBS();
/*     */         
/* 410 */         backBS.setSavedto(savedto);
/* 411 */         backBS.save();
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
/* 452 */     YgBS bs = new YgBS();
/* 453 */     YgDTO ygdto = new YgDTO();
/* 454 */     ygdto.setAaa121("L20001");
/* 455 */     ygdto.setAac001(benefitConfirmDTO.getAac001().toString());
/* 456 */     ygdto.setEae024("0");
/* 457 */     ygdto.setFunctionid("5229c23fe45c608f7f57bb9235ea63d7");
/* 458 */     ygdto.setFromdata("0");
/* 459 */     ygdto.setSyncStatus("I");
/* 460 */     ygdto.setSystemid("003");
/* 461 */     bs.jfjlbanli(ygdto);
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 466 */     AuditManager.addAudit(aaz002);
/*     */   }
/*     */   public void audit(Long aaz002) throws AppException {
/* 469 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 513 */     BenefitConfirmEventBS dbs = new BenefitConfirmEventBS();
/* 514 */     if (dbs.aaz002getAaa121(aaz002).equalsIgnoreCase("L20001")) {
/* 515 */       (new QmcbService()).qmcb_send(Long.valueOf(OpLogManager.getOpseno()));
/*     */     }
/* 517 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Double searchEac050(String eac049) {
/* 524 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public BankAccountDTO getReciAcc(String aae136) throws AppException {
/* 531 */     return BankAccountPublic.getBankAcc(aae136);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\dependantmgmt\benefitconfirm\BenefitConfirmVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
