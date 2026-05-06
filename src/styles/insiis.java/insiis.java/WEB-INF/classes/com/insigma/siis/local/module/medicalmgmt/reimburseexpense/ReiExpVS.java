/*     */ package WEB.com.insigma.siis.local.module.medicalmgmt.reimburseexpense;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.sys.print.PrintManager;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.search.HospitalInfoDTO;
/*     */ import com.insigma.siis.local.business.common.search.HospitalInfoSearchBS;
/*     */ import com.insigma.siis.local.business.common.search.ProjectNameDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalorganizationmgmt.bs.OrgInstitusectionDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs.AllocateDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs.ExpenseEntryBS;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs.ExpenseItemDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs.MedFundPaySectionDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs.MedReiRegInfDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs.MedicineDetailsDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs.MedicineSearchBS;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs.MedicineSearchCandidateDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs.QueryExpMasterDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs.ReiExpBS;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs.ReiExpEventBS;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs.ReimburseInfoDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs.RetCodeDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs.SearchDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.entity.Kc25;
/*     */ import com.insigma.siis.local.module.medicalmgmt.expenseentry.ExpenseEntryDTO;
/*     */ import com.insigma.siis.local.module.medicalmgmt.reimburseexpense.ywslInfoReturnDto;
/*     */ import com.insigma.siis.local.util.KeyAndValueDTO;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ReiExpVS
/*     */   extends VSSupport
/*     */ {
/*     */   protected static final int MIN_SEARCH_LEN = 2;
/*     */   
/*     */   public MedicineSearchCandidateDTO searchMedicine(String searchText, int start, int limit) throws AppException {
/*  60 */     SearchDTO searchDTO = new SearchDTO();
/*  61 */     searchDTO.setSearchText((searchText == null) ? "" : searchText.trim());
/*  62 */     searchDTO.setStart(start);
/*  63 */     searchDTO.setLimit(limit);
/*     */ 
/*     */     
/*  66 */     if ((searchText.getBytes()).length < 2) {
/*  67 */       return makeEmptyCandidateDTO();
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
/*  83 */     return (new MedicineSearchBS()).searchMedicine(searchDTO);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public MedicineDetailsDTO getMedicineById(ExpenseItemDTO eiDTO) throws AppException {
/*  92 */     return (new MedicineSearchBS()).getMedicineById(eiDTO);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public MedicineDetailsDTO getInfoByTime(ExpenseItemDTO eiDTO) throws AppException {
/* 101 */     return (new MedicineSearchBS()).getInfoByTime(eiDTO);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<KeyAndValueDTO> getAka035KeyAndValue(OrgInstitusectionDTO oiDTO) throws AppException {
/* 111 */     return (new ReiExpEventBS()).getAka035KeyAndValue(oiDTO);
/*     */   }
/*     */ 
/*     */   
/*     */   public List<KeyAndValueDTO> getAaz267KeyAndValue(OrgInstitusectionDTO oiDTO) throws AppException {
/* 116 */     return (new ReiExpEventBS()).getAaz267KeyAndValue(oiDTO);
/*     */   }
/*     */ 
/*     */   
/*     */   public MedReiRegInfDTO doDisease(OrgInstitusectionDTO oiDTO) throws AppException {
/* 121 */     return null;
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
/*     */   public AllocateDTO checkPeople(MedReiRegInfDTO mrriDTO) throws AppException {
/* 133 */     return (new ReiExpEventBS()).checkPeople(mrriDTO);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public MedReiRegInfDTO findRegInfo(Long aaz217) throws AppException {
/* 144 */     return (new ReiExpEventBS()).findRegInfo(aaz217);
/*     */   }
/*     */   
/*     */   public List<ExpenseItemDTO> findRecListInfo(QueryExpMasterDTO qemDTO) throws AppException {
/* 148 */     return (new ReiExpEventBS()).findRecListInfo(qemDTO);
/*     */   }
/*     */   
/*     */   public List<MedFundPaySectionDTO> findPayListInfo(Long aaz217) throws AppException {
/* 152 */     return (new ReiExpEventBS()).findPayListInfo(aaz217);
/*     */   }
/*     */   
/*     */   public MedFundPaySectionDTO findAcountInfo(Long aaz217) throws AppException {
/* 156 */     return (new ReiExpEventBS()).findAcountInfo(aaz217);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public RetCodeDTO checkMedReiReg(QueryExpMasterDTO qemDTO) throws AppException {
/* 166 */     return (new ReiExpBS()).checkMedReiReg(qemDTO);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public RetCodeDTO checkMedReiReg1(QueryExpMasterDTO qemDTO) throws AppException {
/* 176 */     return (new ReiExpBS()).checkMedReiReg1(qemDTO);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public MedReiRegInfDTO getHospital(MedReiRegInfDTO mrriDTO) throws AppException {
/* 185 */     return (new ReiExpEventBS()).getHospital(mrriDTO);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public MedReiRegInfDTO queryQualification(MedReiRegInfDTO mrriDTO) throws AppException {
/* 194 */     return (new ReiExpEventBS()).queryQualification(mrriDTO);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public MedicineDetailsDTO getMedicineByCode(String aaz231) throws AppException {
/* 204 */     return (new MedicineSearchBS()).getMedicineByCode(aaz231);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private MedicineSearchCandidateDTO makeEmptyCandidateDTO() {
/* 213 */     MedicineSearchCandidateDTO dto = new MedicineSearchCandidateDTO();
/* 214 */     dto.setTotalCount(0L);
/* 215 */     dto.setData(new ArrayList());
/* 216 */     return dto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public HospitalInfoDTO getHospitalInfoByCode(HospitalInfoDTO dto) throws AppException {
/* 226 */     return (new HospitalInfoSearchBS()).getHospitalInfoByCode(dto);
/*     */   }
/*     */   
/*     */   public List<HospitalInfoDTO> getHospitalInfo(HospitalInfoDTO dto) throws AppException {
/* 230 */     return (new HospitalInfoSearchBS()).getHospitalInfo(dto);
/*     */   }
/*     */   
/*     */   public List<ProjectNameDTO> getProjectName(ProjectNameDTO dto) throws AppException {
/* 234 */     return (new HospitalInfoSearchBS()).getProjectName(dto);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ExpenseEntryDTO getSelfPay(ExpenseEntryDTO dto) throws AppException {
/* 244 */     return (new ExpenseEntryBS()).getSelfPay(dto);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public MedFundPaySectionDTO saveMedExpInf(MedReiRegInfDTO mrriDTO) throws AppException {
/* 252 */     Long aaz002 = new Long(0L);
/* 253 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "KCI1");
/*     */     
/* 255 */     mrriDTO.setAaz002(aaz002);
/* 256 */     mrriDTO.setAaz308(aaz308);
/* 257 */     ReiExpEventBS reeBS = new ReiExpEventBS();
/* 258 */     AllocateDTO aeDTO = new AllocateDTO();
/* 259 */     ExpenseItemDTO eiDTO = new ExpenseItemDTO();
/* 260 */     reeBS.setEiDTO(eiDTO);
/* 261 */     reeBS.setMrriDTO(mrriDTO);
/* 262 */     reeBS.setAeDTO(aeDTO);
/* 263 */     return reeBS.saveMedExpInf();
/*     */   }
/*     */ 
/*     */   
/*     */   public MedFundPaySectionDTO update2(MedReiRegInfDTO mrriDTO) throws AppException {
/*     */     Long aaz002;
/* 269 */     if (mrriDTO.getEae020().equals("27")) {
/* 270 */       aaz002 = BusinessLogBS.initializeBusLog("K10053", "2");
/*     */     }
/* 272 */     else if (mrriDTO.getEae020().equals("29")) {
/* 273 */       aaz002 = BusinessLogBS.initializeBusLog("K10056", "2");
/*     */     }
/* 275 */     else if (mrriDTO.getEae020().equals("25")) {
/* 276 */       aaz002 = BusinessLogBS.initializeBusLog("N10001", "2");
/*     */     
/*     */     }
/* 279 */     else if (mrriDTO.getAka130().substring(0, 1).equals("1")) {
/* 280 */       aaz002 = BusinessLogBS.initializeBusLog("K10057", "2");
/*     */     } else {
/* 282 */       aaz002 = BusinessLogBS.initializeBusLog("K10001", "2");
/*     */     } 
/*     */     
/* 285 */     mrriDTO.setAaz002(aaz002);
/* 286 */     ReiExpEventBS reeBS = new ReiExpEventBS();
/* 287 */     MedFundPaySectionDTO mfpsDTO = reeBS.update2(mrriDTO);
/* 288 */     com.insigma.siis.local.module.medicalmgmt.reimburseexpense.ReiExpVS rev = new com.insigma.siis.local.module.medicalmgmt.reimburseexpense.ReiExpVS();
/* 289 */     rev.getPrint(mfpsDTO);
/* 290 */     AuditManager.addAudit(aaz002);
/* 291 */     HBSession sess = HBUtil.getHBSession();
/* 292 */     if (mrriDTO.getAka130().equals("12") || mrriDTO.getAka130().equals("13") || mrriDTO.getAka130().equals("17") || 
/* 293 */       mrriDTO.getAka130().equals("18") || mrriDTO.getAka130().equals("19")) {
/* 294 */       if (mrriDTO.getEae020().equals("27")) {
/* 295 */         PrintManager.addBillPrint("JX03010004", "", "JSID " + mfpsDTO.getAaz216(), true, 1);
/*     */       }
/* 297 */       else if (mrriDTO.getEae020().equals("29")) {
/* 298 */         PrintManager.addBillPrint("JX03010013", "", "AAZ216 " + mfpsDTO.getAaz216(), true, 1);
/*     */       }
/* 300 */       else if (mrriDTO.getEae020().equals("25")) {
/* 301 */         PrintManager.addBillPrint("JX03010052", "", "JSID " + mfpsDTO.getAaz216() + " JSCXH 1 ", true, 1);
/*     */       } else {
/*     */         
/* 304 */         PrintManager.addBillPrint("JX03010002", "", "JSID " + mfpsDTO.getAaz216() + " JSCXH 1 ", true, 1);
/*     */       }
/*     */     
/* 307 */     } else if (mrriDTO.getAka130().equals("21") || mrriDTO.getAka130().equals("23") || 
/* 308 */       mrriDTO.getAka130().equals("26") || mrriDTO.getAka130().equals("27") || 
/* 309 */       mrriDTO.getAka130().equals("28") || mrriDTO.getAka130().equals("22") || 
/* 310 */       mrriDTO.getAka130().equals("24") || mrriDTO.getAka130().equals("29")) {
/* 311 */       if (mrriDTO.getEae020().equals("27")) {
/* 312 */         PrintManager.addBillPrint("JX03010004", "", "JSID " + mfpsDTO.getAaz216(), true, 1);
/*     */       }
/* 314 */       else if (mrriDTO.getEae020().equals("29")) {
/* 315 */         PrintManager.addBillPrint("JX03010013", "", "AAZ216 " + mfpsDTO.getAaz216(), true, 1);
/*     */       }
/* 317 */       else if (mrriDTO.getEae020().equals("25")) {
/* 318 */         PrintManager.addBillPrint("JX03010051", "", "JSID " + mfpsDTO.getAaz216() + " JSCXH 1 ", true, 1);
/*     */       } else {
/*     */         
/* 321 */         PrintManager.addBillPrint("JX03010001", "", "JSID " + mfpsDTO.getAaz216() + " JSCXH 1 ", true, 1);
/*     */       }
/*     */     
/* 324 */     } else if (mrriDTO.getAka130().equals("15")) {
/* 325 */       if (mrriDTO.getEae020().equals("27")) {
/* 326 */         PrintManager.addBillPrint("JX03010004", "", "JSID " + mfpsDTO.getAaz216(), true, 1);
/*     */       }
/* 328 */       else if (mrriDTO.getEae020().equals("29")) {
/* 329 */         PrintManager.addBillPrint("JX03010013", "", "AAZ216 " + mfpsDTO.getAaz216(), true, 1);
/*     */       }
/* 331 */       else if (mrriDTO.getEae020().equals("25")) {
/* 332 */         Query queryKc25 = sess.createQuery("from Kc25 a where a.aaz216=:aaz216");
/* 333 */         queryKc25.setLong("aaz216", mfpsDTO.getAaz216().longValue());
/* 334 */         List<Kc25> kc25Lists = queryKc25.list();
/* 335 */         if (kc25Lists.size() > 0) {
/* 336 */           for (int i = 0; i < kc25Lists.size(); i++) {
/* 337 */             Kc25 kc25 = kc25Lists.get(i);
/* 338 */             if (kc25.getAka130().equals("15")) {
/* 339 */               PrintManager.addBillPrint("JX03010051", "", "JSID " + kc25.getAaz216() + " JSCXH " + kc25.getAae283(), true, 1);
/*     */             } else {
/* 341 */               PrintManager.addBillPrint("JX03010052", "", "JSID " + kc25.getAaz216() + " JSCXH " + kc25.getAae283(), true, 1);
/*     */             } 
/*     */           } 
/*     */         }
/*     */       } else {
/*     */         
/* 347 */         Query queryKc25 = sess.createQuery("from Kc25 a where a.aaz216=:aaz216");
/* 348 */         queryKc25.setLong("aaz216", mfpsDTO.getAaz216().longValue());
/* 349 */         List<Kc25> kc25Lists = queryKc25.list();
/* 350 */         if (kc25Lists.size() > 0) {
/* 351 */           for (int i = 0; i < kc25Lists.size(); i++) {
/* 352 */             Kc25 kc25 = kc25Lists.get(i);
/* 353 */             if (kc25.getAka130().equals("15")) {
/* 354 */               PrintManager.addBillPrint("JX03010001", "", "JSID " + kc25.getAaz216() + " JSCXH " + kc25.getAae283(), true, 1);
/*     */             } else {
/* 356 */               PrintManager.addBillPrint("JX03010002", "", "JSID " + kc25.getAaz216() + " JSCXH " + kc25.getAae283(), true, 1);
/*     */             }
/*     */           
/*     */           }
/*     */         
/*     */         }
/*     */       } 
/* 363 */     } else if (mrriDTO.getEae020().equals("27")) {
/* 364 */       PrintManager.addBillPrint("JX03010004", "", "JSID ", true, 1);
/*     */     }
/* 366 */     else if (mrriDTO.getEae020().equals("25")) {
/* 367 */       PrintManager.addBillPrint("JX03010051", "", "JSID " + mfpsDTO.getAaz216() + " JSCXH 1 ", true, 1);
/*     */     } else {
/*     */       
/* 370 */       PrintManager.addBillPrint("JX03010001", "", "JSID " + mfpsDTO.getAaz216() + " JSCXH 1 ", true, 1);
/*     */     } 
/*     */     
/* 373 */     return mfpsDTO;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {}
/*     */ 
/*     */   
/*     */   public MedFundPaySectionDTO saveInfo(ReimburseInfoDTO riDTO) throws AppException {
/* 382 */     Long aaz002 = BusinessLogBS.initializeBusLog("K10001", "2");
/* 383 */     riDTO.setAaz002a(aaz002);
/* 384 */     ReiExpEventBS reeBS = new ReiExpEventBS();
/* 385 */     MedFundPaySectionDTO mfpsDTO = reeBS.saveInfo(riDTO);
/*     */     
/* 387 */     if (riDTO.getDayinga().equals("1")) {
/* 388 */       if (riDTO.getAka130a().equals("13") || riDTO.getAka130a().equals("16")) {
/* 389 */         PrintManager.addBillPrint("YW03010020", "", "JZID " + mfpsDTO.getAaz217(), true, 1);
/*     */       } else {
/* 391 */         if (mfpsDTO.getEae020().equals("25")) {
/* 392 */           PrintManager.addBillPrint("YW03010016", "", "JZID " + mfpsDTO.getAaz217(), true, 1);
/*     */         }
/* 394 */         if (mfpsDTO.getEae020().equals("26")) {
/* 395 */           PrintManager.addBillPrint("YW03010012", "", "JZID " + mfpsDTO.getAaz217(), true, 1);
/*     */         }
/*     */       }
/*     */     
/* 399 */     } else if (riDTO.getAka130a().equals("15") || riDTO.getAka130a().equals("18")) {
/* 400 */       PrintManager.addBillPrint("YW03010004", "", "JZID " + mfpsDTO.getAaz217(), true, 1);
/*     */     } else {
/* 402 */       PrintManager.addBillPrint("YW03010001", "", "JZID " + mfpsDTO.getAaz217(), true, 1);
/*     */     } 
/*     */ 
/*     */     
/* 406 */     return mfpsDTO;
/*     */   }
/*     */   
/*     */   public void ReimburseDel(RetCodeDTO dto) throws AppException {
/* 410 */     JSONArray jList = JSONArray.fromObject(dto.getInjuryRegListData());
/* 411 */     for (int i = 0; i < jList.size(); i++) {
/* 412 */       JSONObject jo = jList.getJSONObject(i);
/* 413 */       if (jo.get("check") != null && jo.getBoolean("check")) {
/* 414 */         Long s = Long.valueOf(jo.getLong("aaz217"));
/* 415 */         (new ReiExpEventBS()).reimburseDel(s);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public RetCodeDTO getAddress(SearchDTO dto) throws AppException {
/* 423 */     return (new ReiExpEventBS()).getAddress(dto);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void getPrint(MedFundPaySectionDTO mfpsDTO) throws AppException {
/* 434 */     (new ReiExpEventBS()).getPrint(mfpsDTO);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<ywslInfoReturnDto> getywslInfo(Long aac001) throws AppException {
/* 444 */     ReiExpEventBS bs = new ReiExpEventBS();
/* 445 */     return bs.getywslInfo(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ExpenseEntryDTO getHandlingInfo(ExpenseEntryDTO dto) throws AppException {
/* 456 */     return (new ReiExpEventBS()).getHandlingInfo(dto);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\reimburseexpense\ReiExpVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
