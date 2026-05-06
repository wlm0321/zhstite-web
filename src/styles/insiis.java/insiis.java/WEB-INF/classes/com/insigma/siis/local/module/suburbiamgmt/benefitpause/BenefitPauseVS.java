/*     */ package WEB.com.insigma.siis.local.module.suburbiamgmt.benefitpause;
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
/*     */ import com.insigma.siis.local.business.suburbiamgmt.bs.BenefitPauseBS;
/*     */ import com.insigma.siis.local.common.qmcb.QmcbService;
/*     */ import com.insigma.siis.local.module.suburbiamgmt.benefitpause.SuburbiaBenefitPauseFormDTO;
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
/*     */ public class BenefitPauseVS
/*     */   extends VSSupport
/*     */ {
/*     */   public BenefitChangedDTO loadBasicMessage(Long aac001) throws AppException {
/*  34 */     BenefitPauseBS benefitPauseBS = new BenefitPauseBS();
/*  35 */     return benefitPauseBS.loadBasicMessage(aac001);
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
/*     */   public BenefitPauseDTO loadMessage(Long aac001) throws AppException {
/*  48 */     BenefitPauseBS benefitPauseBS = new BenefitPauseBS();
/*  49 */     return benefitPauseBS.loadMessage(aac001);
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
/*     */   public void save(SuburbiaBenefitPauseFormDTO benefitPauseFormDTO) throws AppException {
/*  63 */     Long aaz002 = BusinessLogBS.initializeBusLog("T20002", "2");
/*     */     
/*  65 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "ACD7");
/*     */     
/*  67 */     SysCal syscal = new SysCal();
/*     */     
/*  69 */     BenefitChangeDTO benefitChangeDTO = new BenefitChangeDTO();
/*  70 */     BeanUtil.propertyCopy(benefitPauseFormDTO, benefitChangeDTO);
/*     */     
/*  72 */     benefitChangeDTO.setAaz308(aaz308);
/*  73 */     benefitChangeDTO.setAaz002(aaz002);
/*  74 */     benefitChangeDTO.setAae002(syscal.getPyym());
/*  75 */     benefitChangeDTO.setEae003("12");
/*  76 */     benefitChangeDTO.setEac059("6001");
/*     */     
/*  78 */     BenefitPauseBS benefitPauseBS = new BenefitPauseBS();
/*  79 */     benefitPauseBS.setBenefitChangeDTO(benefitChangeDTO);
/*     */     
/*  81 */     benefitPauseBS.save();
/*     */     
/*  83 */     AuditManager.addAudit(aaz002);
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
/*     */   public void audit(Long aaz002) throws AppException {
/*  97 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 105 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*     */     
/* 107 */     (new QmcbService()).qmcb_send(Long.valueOf(OpLogManager.getOpseno()));
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\suburbiamgmt\benefitpause\BenefitPauseVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
