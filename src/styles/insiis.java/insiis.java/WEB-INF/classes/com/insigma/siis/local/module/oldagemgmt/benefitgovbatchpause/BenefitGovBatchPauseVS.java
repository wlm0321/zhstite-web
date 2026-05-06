/*     */ package WEB.com.insigma.siis.local.module.oldagemgmt.benefitgovbatchpause;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitPayBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.FixBenefitAdjustDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.FixBenefitAdjustEventBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.FixBenefitAdjustItemDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.FixBenefitArchiveDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ import com.insigma.siis.local.business.oldage.bs.BenefitGovBatchPauseBS;
/*     */ import com.insigma.siis.local.business.oldage.bs.PersonInfoDTO;
/*     */ import com.insigma.siis.local.module.oldagemgmt.benefitgovbatchpause.BenefitGovBatchPauseDTO;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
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
/*     */ public class BenefitGovBatchPauseVS
/*     */   extends VSSupport
/*     */ {
/*     */   public List<PersonInfoDTO> loadPersonInfo(Long aaz001, String aaa036) throws AppException {
/*  45 */     BenefitGovBatchPauseBS bs = new BenefitGovBatchPauseBS();
/*  46 */     return bs.loadPersonInfo(aaz001, aaa036);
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
/*     */   public Long save(BenefitGovBatchPauseDTO benefitgovbatchpauseDTO) throws AppException {
/*  60 */     Long aaz002 = BusinessLogBS.initializeBusLog("I10012", "2");
/*     */     
/*  62 */     String eae003 = "11";
/*  63 */     Long aaz001 = benefitgovbatchpauseDTO.getAaz001();
/*  64 */     Long aaz159 = Long.valueOf("0");
/*  65 */     BenefitGovBatchPauseBS bs = new BenefitGovBatchPauseBS();
/*  66 */     List<PersonInfoDTO> list = bs.loadPersonInfo(benefitgovbatchpauseDTO.getAaz001(), benefitgovbatchpauseDTO.getAaa036());
/*  67 */     for (PersonInfoDTO i : list) {
/*  68 */       FixBenefitArchiveDTO fba = BenefitPayBS.getFixBenefitArchive(i
/*  69 */           .getAac001(), eae003);
/*  70 */       aaz159 = fba.getAaz159();
/*  71 */       Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "AC78");
/*  72 */       SysCal sysCal = new SysCal();
/*     */ 
/*     */       
/*  75 */       List<FixBenefitAdjustItemDTO> items = new ArrayList<FixBenefitAdjustItemDTO>();
/*     */       
/*  77 */       FixBenefitAdjustItemDTO dto = new FixBenefitAdjustItemDTO();
/*  78 */       dto.setAaz308(aaz308);
/*  79 */       dto.setAaa036("111801");
/*  80 */       dto.setEae019(i.getEic101());
/*  81 */       dto.setAae019(i.getEic101());
/*  82 */       dto.setAae041(i.getEae007());
/*  83 */       dto.setAae042(Long.valueOf(DateUtil.addMonths(sysCal.getPyym().intValue(), -1)));
/*  84 */       items.add(dto);
/*     */ 
/*     */       
/*  87 */       FixBenefitAdjustDTO fixBenefitAdjustDTO = new FixBenefitAdjustDTO();
/*  88 */       fixBenefitAdjustDTO.setAac001(i.getAac001());
/*  89 */       fixBenefitAdjustDTO.setAaz308(aaz308);
/*  90 */       fixBenefitAdjustDTO.setAaz159(aaz159);
/*  91 */       fixBenefitAdjustDTO.setAae002(sysCal.getPyym());
/*  92 */       fixBenefitAdjustDTO.setEae003(eae003);
/*  93 */       fixBenefitAdjustDTO.setAae041(sysCal.getPyym());
/*  94 */       fixBenefitAdjustDTO.setAae013(benefitgovbatchpauseDTO.getAae013());
/*  95 */       fixBenefitAdjustDTO.setAaz001(aaz001);
/*  96 */       fixBenefitAdjustDTO.setAaz002(aaz002);
/*  97 */       FixBenefitAdjustEventBS fixBenefitAdjustEventBS = new FixBenefitAdjustEventBS();
/*  98 */       fixBenefitAdjustEventBS.setFixBenefitAdjustDTO(fixBenefitAdjustDTO);
/*  99 */       fixBenefitAdjustEventBS.setItems(items);
/* 100 */       fixBenefitAdjustEventBS.save();
/*     */     } 
/*     */     
/* 103 */     AuditManager.addAudit(aaz002);
/*     */     
/* 105 */     return aaz002;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/* 115 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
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
/* 129 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\oldagemgmt\benefitgovbatchpause\BenefitGovBatchPauseVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
