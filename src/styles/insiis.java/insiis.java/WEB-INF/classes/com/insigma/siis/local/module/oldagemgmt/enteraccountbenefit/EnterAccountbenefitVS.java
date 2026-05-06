/*     */ package WEB.com.insigma.siis.local.module.oldagemgmt.enteraccountbenefit;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.sys.oplog.OpLogManager;
/*     */ import com.insigma.odin.framework.sys.print.PrintManager;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ import com.insigma.siis.local.business.oldage.bs.AcceptConfirmDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.EnterAccountbenefitBS;
/*     */ import com.insigma.siis.local.business.oldage.bs.EnterbenefitConfirmDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.RetireAdminAuditDTO;
/*     */ import com.insigma.siis.local.common.BankAccount.BankAccountDTO;
/*     */ import com.insigma.siis.local.common.BankAccount.BankAccountPublic;
/*     */ import com.insigma.siis.local.common.qmcb.QmcbService;
/*     */ import com.insigma.siis.local.util.DateUtil;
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
/*     */ public class EnterAccountbenefitVS
/*     */   extends VSSupport
/*     */ {
/*     */   public RetireAdminAuditDTO canEnjoyFixBenefit(Long aac001) throws Exception {
/*  36 */     return (new EnterAccountbenefitBS()).canEnjoyFixBenefit(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public BankAccountDTO getBankAcc(String aae136) throws AppException {
/*  47 */     return BankAccountPublic.getBankAcc(aae136);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Long save(EnterbenefitConfirmDTO enterbenefitConfirmDTO) throws AppException {
/*  58 */     SysCal syscal = new SysCal();
/*     */     
/*  60 */     Long aaz002 = BusinessLogBS.initializeBusLog("I10040", "2");
/*  61 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "IC09");
/*     */     
/*  63 */     enterbenefitConfirmDTO.setAaz308(aaz308);
/*  64 */     enterbenefitConfirmDTO.setAae002(syscal.getPyym());
/*  65 */     enterbenefitConfirmDTO.setAaz002(aaz002);
/*  66 */     enterbenefitConfirmDTO.setAae199(enterbenefitConfirmDTO.getAaz001());
/*  67 */     enterbenefitConfirmDTO.setEie001("0");
/*  68 */     enterbenefitConfirmDTO.setEie002("1");
/*     */     
/*  70 */     EnterAccountbenefitBS enterAccountbenefitBS = new EnterAccountbenefitBS();
/*  71 */     AcceptConfirmDTO ic09DTO = new AcceptConfirmDTO();
/*  72 */     BeanUtil.propertyCopy(enterbenefitConfirmDTO, ic09DTO);
/*  73 */     ic09DTO.setEkc002(new Long(0L));
/*  74 */     ic09DTO.setEac115("0");
/*  75 */     ic09DTO.setAae140("10");
/*  76 */     ic09DTO.setAic334(DateUtil.strDateToNum(enterbenefitConfirmDTO.getAic334s()));
/*     */     
/*  78 */     enterAccountbenefitBS.setIc09DTO(ic09DTO);
/*  79 */     enterAccountbenefitBS.save();
/*     */     
/*  81 */     PrintManager.addBillPrint("JX02010109", "", "YWRZID " + aaz002 + " RYNM " + enterbenefitConfirmDTO.getAac001(), true, 1);
/*     */     
/*  83 */     AuditManager.addAudit(aaz002);
/*  84 */     return aaz002;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/*  91 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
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
/* 104 */     (new QmcbService()).qmcb_send(Long.valueOf(OpLogManager.getOpseno()));
/*     */     
/* 106 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\oldagemgmt\enteraccountbenefit\EnterAccountbenefitVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
