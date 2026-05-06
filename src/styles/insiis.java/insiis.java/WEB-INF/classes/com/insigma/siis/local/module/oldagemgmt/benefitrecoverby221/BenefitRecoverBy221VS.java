/*     */ package WEB.com.insigma.siis.local.module.oldagemgmt.benefitrecoverby221;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitChangeDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ import com.insigma.siis.local.business.oldage.bs.BenefitRecoverBy221DTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.BenefitRecoverBy221EventBS;
/*     */ import com.insigma.siis.local.business.oldage.bs.BenefitRecoverEventBS;
/*     */ import com.insigma.siis.local.business.oldage.bs.BenefitTerminateEventBS;
/*     */ import com.insigma.siis.local.util.SysCal;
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
/*     */ public class BenefitRecoverBy221VS
/*     */   extends VSSupport
/*     */ {
/*     */   public BenefitRecoverBy221DTO canChange(Long aac001, String param1) throws AppException {
/*  32 */     return (new BenefitRecoverBy221EventBS()).canChange(aac001, param1);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void save(BenefitRecoverBy221DTO benefitRecoverBy221DTO) throws AppException {
/*  40 */     Long aaz002 = BusinessLogBS.initializeBusLog("I10007", "2");
/*  41 */     Long aae002 = (new SysCal()).getPyym();
/*     */ 
/*     */     
/*  44 */     Long aaz308_ter = BusinessLogBS.initializeBusEvent(aaz002, "IC05");
/*  45 */     BenefitChangeDTO benefitTerminateDTO = new BenefitChangeDTO();
/*  46 */     BeanUtil.propertyCopy(benefitRecoverBy221DTO, benefitTerminateDTO);
/*  47 */     benefitTerminateDTO.setAaz002(aaz002);
/*  48 */     benefitTerminateDTO.setAaz308(aaz308_ter);
/*  49 */     benefitTerminateDTO.setAae002(aae002);
/*  50 */     benefitTerminateDTO.setEac059("1003");
/*  51 */     benefitTerminateDTO.setEac060("100305");
/*  52 */     benefitTerminateDTO.setAaz001(benefitRecoverBy221DTO.getAaz001_old());
/*  53 */     benefitTerminateDTO.setAaz159(benefitRecoverBy221DTO.getAaz159_old());
/*  54 */     benefitTerminateDTO.setEae003(benefitRecoverBy221DTO.getEae003_old());
/*  55 */     BenefitTerminateEventBS benefitTerminateEventBS = new BenefitTerminateEventBS();
/*  56 */     benefitTerminateEventBS.setBenefitChangeDTO(benefitTerminateDTO);
/*  57 */     benefitTerminateEventBS.save();
/*     */ 
/*     */     
/*  60 */     Long aaz308_rec = BusinessLogBS.initializeBusEvent(aaz002, "ACD7");
/*  61 */     BenefitChangeDTO benefitChangeDTO = new BenefitChangeDTO();
/*  62 */     BeanUtil.propertyCopy(benefitRecoverBy221DTO, benefitChangeDTO);
/*  63 */     benefitChangeDTO.setAaz002(aaz002);
/*  64 */     benefitChangeDTO.setAaz308(aaz308_rec);
/*  65 */     benefitChangeDTO.setAae002(aae002);
/*  66 */     benefitChangeDTO.setEac059("1002");
/*  67 */     benefitChangeDTO.setAaz001(benefitRecoverBy221DTO.getAaz001_land());
/*  68 */     benefitChangeDTO.setAaz159(benefitRecoverBy221DTO.getAaz159_land());
/*  69 */     benefitChangeDTO.setEae003(benefitRecoverBy221DTO.getEae003_land());
/*  70 */     BenefitRecoverEventBS benefitRecoverEventBS = new BenefitRecoverEventBS();
/*  71 */     benefitRecoverEventBS.setBenefitChangeDTO(benefitChangeDTO);
/*  72 */     benefitRecoverEventBS.save();
/*     */ 
/*     */ 
/*     */     
/*  76 */     AuditManager.addAudit(aaz002);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/*  84 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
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
/* 102 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\oldagemgmt\benefitrecoverby221\BenefitRecoverBy221VS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
