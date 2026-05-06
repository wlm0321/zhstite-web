/*     */ package WEB.com.insigma.siis.local.module.oldagemgmt.individualrollout;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitChangeDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ import com.insigma.siis.local.business.oldage.bs.IndividualRolloutBS;
/*     */ import com.insigma.siis.local.business.oldage.bs.IndividualRolloutDTO;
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
/*     */ public class IndividualRolloutVS
/*     */   extends VSSupport
/*     */ {
/*     */   public IndividualRolloutDTO canChange(Long aac001, String param1) throws AppException {
/*  45 */     return (new IndividualRolloutBS()).canChange(aac001, param1);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void save(IndividualRolloutDTO individualrolloutDTO) throws AppException {
/*  55 */     Long aaz002 = BusinessLogBS.initializeBusLog("I10006", "2");
/*  56 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "IC30");
/*  57 */     Long aae002 = (new SysCal()).getPyym();
/*  58 */     individualrolloutDTO.setAaz002(aaz002);
/*  59 */     individualrolloutDTO.setAaz308(aaz308);
/*  60 */     individualrolloutDTO.setAae002(aae002);
/*  61 */     BenefitChangeDTO benefitChangeDTO = new BenefitChangeDTO();
/*  62 */     BeanUtil.propertyCopy(individualrolloutDTO, benefitChangeDTO);
/*  63 */     IndividualRolloutBS individualrolloutBS = new IndividualRolloutBS();
/*  64 */     individualrolloutBS.setBenefitChangeDTO(benefitChangeDTO);
/*  65 */     individualrolloutBS.save();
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
/*  92 */     AuditManager.addAudit(aaz002);
/*     */   }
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
/*     */     
/* 115 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\oldagemgmt\individualrollout\IndividualRolloutVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
