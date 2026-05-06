/*     */ package WEB.com.insigma.siis.local.module.suburbiamgmt.benefitrecover;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.sys.oplog.OpLogManager;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitChangeDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ import com.insigma.siis.local.business.oldage.bs.BenefitPauseDTO;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.bs.BenefitChangedDTO;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.bs.BenefitRecoverBS;
/*     */ import com.insigma.siis.local.common.qmcb.QmcbService;
/*     */ import com.insigma.siis.local.module.suburbiamgmt.benefitrecover.SuburbiaBenefitRecoverFormDTO;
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
/*     */ public class BenefitRecoverVS
/*     */   extends VSSupport
/*     */ {
/*     */   public BenefitChangedDTO loadBasicMessage(Long aac001) throws AppException {
/*  34 */     BenefitRecoverBS benefitRecoverBS = new BenefitRecoverBS();
/*  35 */     return benefitRecoverBS.loadBasicMessage(aac001, null);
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
/*  50 */     BenefitRecoverBS benefitRecoverBS = new BenefitRecoverBS();
/*  51 */     return benefitRecoverBS.loadBasicMessage(aac001, eac061);
/*     */   }
/*     */ 
/*     */   
/*     */   public BenefitPauseDTO loadMessage(Long aac001) throws AppException {
/*  56 */     BenefitRecoverBS benefitRecoverBS = new BenefitRecoverBS();
/*  57 */     return benefitRecoverBS.loadMessage(aac001);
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
/*     */   public void save(SuburbiaBenefitRecoverFormDTO benefitRecoverFormDTO) throws AppException {
/*  71 */     Long aaz002 = BusinessLogBS.initializeBusLog("T20003", "2");
/*     */     
/*  73 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "ACD7");
/*     */ 
/*     */     
/*  76 */     SysCal syscal = new SysCal();
/*     */     
/*  78 */     BenefitChangeDTO benefitChangeDTO = new BenefitChangeDTO();
/*  79 */     BeanUtil.propertyCopy(benefitRecoverFormDTO, benefitChangeDTO);
/*     */     
/*  81 */     benefitChangeDTO.setAaz308(aaz308);
/*  82 */     benefitChangeDTO.setAaz002(aaz002);
/*  83 */     benefitChangeDTO.setAae002(syscal.getPyym());
/*  84 */     benefitChangeDTO.setEae003("12");
/*  85 */     benefitChangeDTO.setEac059("6002");
/*     */     
/*  87 */     BenefitRecoverBS benefitRecoverBS = new BenefitRecoverBS();
/*  88 */     benefitRecoverBS.setBenefitChangeDTO(benefitChangeDTO);
/*     */     
/*  90 */     benefitRecoverBS.save();
/*     */     
/*  92 */     AuditManager.addAudit(aaz002);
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
/* 105 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 113 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*     */     
/* 115 */     (new QmcbService()).qmcb_send(Long.valueOf(OpLogManager.getOpseno()));
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\suburbiamgmt\benefitrecover\BenefitRecoverVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
