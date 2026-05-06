/*     */ package WEB.com.insigma.siis.local.module.oldagemgmt.benefitgovbatchrecover;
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
/*     */ import com.insigma.siis.local.business.oldage.bs.BenefitGovBatchRecoverBS;
/*     */ import com.insigma.siis.local.business.oldage.bs.PersonInfoDTO;
/*     */ import com.insigma.siis.local.module.oldagemgmt.benefitgovbatchrecover.BenefitGovBatchRecoverDTO;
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
/*     */ public class BenefitGovBatchRecoverVS
/*     */   extends VSSupport
/*     */ {
/*     */   public List<PersonInfoDTO> loadPersonInfo(Long aaz001) throws AppException {
/*  30 */     BenefitGovBatchRecoverBS bs = new BenefitGovBatchRecoverBS();
/*  31 */     return bs.loadPersonInfo(aaz001);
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
/*     */   public Long save(BenefitGovBatchRecoverDTO benefitgovbatchrecoverDTO) throws AppException {
/*  45 */     Long aaz002 = BusinessLogBS.initializeBusLog("I10012", "2");
/*     */     
/*  47 */     String eae003 = "11";
/*  48 */     Long aaz001 = benefitgovbatchrecoverDTO.getAaz001();
/*  49 */     Long aaz159 = Long.valueOf("0");
/*  50 */     BenefitGovBatchRecoverBS bs = new BenefitGovBatchRecoverBS();
/*  51 */     List<PersonInfoDTO> list = bs.loadPersonInfo(benefitgovbatchrecoverDTO.getAaz001());
/*  52 */     for (PersonInfoDTO i : list) {
/*  53 */       FixBenefitArchiveDTO fba = BenefitPayBS.getFixBenefitArchive(i
/*  54 */           .getAac001(), eae003);
/*  55 */       aaz159 = fba.getAaz159();
/*  56 */       Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "AC78");
/*  57 */       SysCal sysCal = new SysCal();
/*     */ 
/*     */       
/*  60 */       List<FixBenefitAdjustItemDTO> items = new ArrayList<FixBenefitAdjustItemDTO>();
/*     */       
/*  62 */       FixBenefitAdjustItemDTO dto = new FixBenefitAdjustItemDTO();
/*  63 */       dto.setAaz308(aaz308);
/*  64 */       dto.setAaa036("111801");
/*  65 */       dto.setEae019(i.getEic101());
/*  66 */       dto.setAae019(i.getEic101());
/*  67 */       dto.setAae041(i.getAae041());
/*  68 */       dto.setAae042(null);
/*  69 */       items.add(dto);
/*     */ 
/*     */       
/*  72 */       FixBenefitAdjustDTO fixBenefitAdjustDTO = new FixBenefitAdjustDTO();
/*  73 */       fixBenefitAdjustDTO.setAac001(i.getAac001());
/*  74 */       fixBenefitAdjustDTO.setAaz308(aaz308);
/*  75 */       fixBenefitAdjustDTO.setAaz159(aaz159);
/*  76 */       fixBenefitAdjustDTO.setAae002(sysCal.getPyym());
/*  77 */       fixBenefitAdjustDTO.setEae003(eae003);
/*  78 */       fixBenefitAdjustDTO.setAae041(i.getAae041());
/*  79 */       fixBenefitAdjustDTO.setAae013(benefitgovbatchrecoverDTO.getAae013());
/*  80 */       fixBenefitAdjustDTO.setAaz001(aaz001);
/*  81 */       fixBenefitAdjustDTO.setAaz002(aaz002);
/*  82 */       FixBenefitAdjustEventBS fixBenefitAdjustEventBS = new FixBenefitAdjustEventBS();
/*  83 */       fixBenefitAdjustEventBS.setFixBenefitAdjustDTO(fixBenefitAdjustDTO);
/*  84 */       fixBenefitAdjustEventBS.setItems(items);
/*  85 */       fixBenefitAdjustEventBS.save();
/*     */     } 
/*     */     
/*  88 */     AuditManager.addAudit(aaz002);
/*     */     
/*  90 */     return aaz002;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/* 100 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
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
/* 114 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\oldagemgmt\benefitgovbatchrecover\BenefitGovBatchRecoverVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
