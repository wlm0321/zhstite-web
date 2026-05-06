/*     */ package WEB.com.insigma.siis.local.module.medicalmgmt.expenseentry;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs.AllocateDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs.ExpenseEntryBS;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs.ExpenseItemDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs.MedFundPaySectionDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs.MedReiRegInfDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs.MedicineDetailsDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs.MedicineSearchBS;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs.QueryExpMasterDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs.ReiExpBS;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs.ReiExpEventBS;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs.RetCodeDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs.SearchDTO;
/*     */ import com.insigma.siis.local.module.medicalmgmt.expenseentry.ExpenseEntryDTO;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ExpenseEntryVS
/*     */   extends VSSupport
/*     */ {
/*     */   public ExpenseEntryDTO getHandlingInfo(ExpenseEntryDTO dto) throws AppException {
/*  31 */     return (new ExpenseEntryBS()).getHandlingInfo(dto);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public AllocateDTO checkPeople(MedReiRegInfDTO mrriDTO) throws AppException {
/*  42 */     return (new ReiExpEventBS()).checkPeople(mrriDTO);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public MedReiRegInfDTO findRegInfo(Long aaz217) throws AppException {
/*  52 */     return (new ReiExpEventBS()).findRegInfo(aaz217);
/*     */   }
/*     */   public List<ExpenseItemDTO> findRecListInfo(QueryExpMasterDTO qemDTO) throws AppException {
/*  55 */     return (new ReiExpEventBS()).findRecListInfo(qemDTO);
/*     */   }
/*     */   
/*     */   public List<MedFundPaySectionDTO> findPayListInfo(Long aaz217) throws AppException {
/*  59 */     return (new ReiExpEventBS()).findPayListInfo(aaz217);
/*     */   }
/*     */   
/*     */   public MedFundPaySectionDTO findAcountInfo(Long aaz217) throws AppException {
/*  63 */     return (new ReiExpEventBS()).findAcountInfo(aaz217);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ExpenseEntryDTO getSelfPay(ExpenseEntryDTO dto) throws AppException {
/*  72 */     return (new ExpenseEntryBS()).getSelfPay(dto);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public MedReiRegInfDTO queryQualification(MedReiRegInfDTO mrriDTO) throws AppException {
/*  80 */     return (new ReiExpEventBS()).queryQualification1(mrriDTO);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public RetCodeDTO checkMedReiReg(QueryExpMasterDTO qemDTO) throws AppException {
/*  90 */     return (new ReiExpBS()).checkMedReiReg(qemDTO);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public RetCodeDTO checkMedReiReg1(QueryExpMasterDTO qemDTO) throws AppException {
/*  98 */     return (new ReiExpBS()).checkMedReiReg1(qemDTO);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public RetCodeDTO getAddress(SearchDTO dto) throws AppException {
/* 107 */     return (new ReiExpEventBS()).getAddress(dto);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public MedicineDetailsDTO getMedicineById(ExpenseItemDTO eiDTO) throws AppException {
/* 115 */     return (new MedicineSearchBS()).getMedicineById(eiDTO);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public MedFundPaySectionDTO saveMedExpInf(MedReiRegInfDTO mrriDTO) throws AppException {
/* 124 */     Long aaz002 = null;
/* 125 */     if (mrriDTO.getFlag().equals("25")) {
/* 126 */       aaz002 = BusinessLogBS.initializeBusLog("N10001", "2");
/*     */     } else {
/* 128 */       aaz002 = BusinessLogBS.initializeBusLog("K10301", "2");
/*     */     } 
/* 130 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "KCI1");
/*     */     
/* 132 */     mrriDTO.setAaz002(aaz002);
/* 133 */     mrriDTO.setAaz308(aaz308);
/* 134 */     ReiExpEventBS reeBS = new ReiExpEventBS();
/* 135 */     AllocateDTO aeDTO = new AllocateDTO();
/* 136 */     ExpenseItemDTO eiDTO = new ExpenseItemDTO();
/* 137 */     reeBS.setEiDTO(eiDTO);
/* 138 */     reeBS.setMrriDTO(mrriDTO);
/* 139 */     reeBS.setAeDTO(aeDTO);
/* 140 */     return reeBS.saveMedExpInf();
/*     */   }
/*     */   public MedFundPaySectionDTO update2(MedReiRegInfDTO mrriDTO) throws Exception {
/*     */     Long aaz002;
/* 144 */     if (mrriDTO.getEae020().equals("27")) {
/* 145 */       aaz002 = BusinessLogBS.initializeBusLog("K10053", "2");
/* 146 */     } else if (mrriDTO.getEae020().equals("29")) {
/* 147 */       aaz002 = BusinessLogBS.initializeBusLog("K10056", "2");
/*     */     }
/* 149 */     else if (mrriDTO.getAka130().substring(0, 1).equals("1")) {
/* 150 */       aaz002 = BusinessLogBS.initializeBusLog("K10057", "2");
/*     */     } else {
/* 152 */       aaz002 = BusinessLogBS.initializeBusLog("K10001", "2");
/*     */     } 
/*     */     
/* 155 */     mrriDTO.setAaz002(aaz002);
/* 156 */     ReiExpEventBS reeBS = new ReiExpEventBS();
/* 157 */     MedFundPaySectionDTO mfpsDTO = reeBS.update2(mrriDTO);
/* 158 */     AuditManager.addAudit(aaz002);
/* 159 */     return mfpsDTO;
/*     */   }
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {}
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\expenseentry\ExpenseEntryVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
