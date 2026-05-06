/*     */ package WEB.com.insigma.siis.local.module.landtransmgmt.benefitrecover;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitChangeDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ import com.insigma.siis.local.business.landtransmgmt.bs.BenefitChangedDTO;
/*     */ import com.insigma.siis.local.business.landtransmgmt.bs.BenefitRecoverBS;
/*     */ import com.insigma.siis.local.module.landtransmgmt.benefitrecover.LandtransBenefitRecoverFormDTO;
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
/*     */ public class BenefitRecoverVS
/*     */   extends VSSupport
/*     */ {
/*     */   public BenefitChangedDTO loadBasicMessage(Long aac001) throws AppException {
/*  27 */     BenefitRecoverBS benefitRecoverBS = new BenefitRecoverBS();
/*  28 */     return benefitRecoverBS.loadBasicMessage(aac001, null);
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
/*     */   public BenefitChangedDTO calculateBenefit(Long aac001, Long eac061) throws AppException {
/*  43 */     BenefitRecoverBS benefitRecoverBS = new BenefitRecoverBS();
/*  44 */     return benefitRecoverBS.loadBasicMessage(aac001, eac061);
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
/*     */   public void save(LandtransBenefitRecoverFormDTO benefitRecoverFormDTO) throws AppException {
/*  59 */     Long aaz002 = BusinessLogBS.initializeBusLog("T40003", "2");
/*     */     
/*  61 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "ACD7");
/*     */ 
/*     */     
/*  64 */     SysCal syscal = new SysCal();
/*     */     
/*  66 */     BenefitChangeDTO benefitChangeDTO = new BenefitChangeDTO();
/*  67 */     BeanUtil.propertyCopy(benefitRecoverFormDTO, benefitChangeDTO);
/*     */     
/*  69 */     benefitChangeDTO.setAaz308(aaz308);
/*  70 */     benefitChangeDTO.setAaz002(aaz002);
/*  71 */     benefitChangeDTO.setAae002(syscal.getPjym());
/*  72 */     benefitChangeDTO.setEae003("15");
/*  73 */     benefitChangeDTO.setEac059("7002");
/*     */     
/*  75 */     BenefitRecoverBS benefitRecoverBS = new BenefitRecoverBS();
/*  76 */     benefitRecoverBS.setBenefitChangeDTO(benefitChangeDTO);
/*     */     
/*  78 */     benefitRecoverBS.save();
/*     */     
/*  80 */     AuditManager.addAudit(aaz002);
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
/*     */   public void audit(Long aaz002) throws AppException {
/*  93 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 101 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\landtransmgmt\benefitrecover\BenefitRecoverVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
