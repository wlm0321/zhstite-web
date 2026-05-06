/*     */ package WEB.com.insigma.siis.local.module.dependantmgmt.survivalreg;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitChangeDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ import com.insigma.siis.local.business.dependant.bs.BenefitPauseEventBS;
/*     */ import com.insigma.siis.local.business.dependant.bs.SurvivalRegBS;
/*     */ import com.insigma.siis.local.business.dependant.bs.SurvivalRegDTO;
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
/*     */ public class SurvivalRegVS
/*     */   extends VSSupport
/*     */ {
/*     */   public SurvivalRegDTO findPersonInfo(Long aac001, Long aae001) throws AppException {
/*  41 */     return (new SurvivalRegBS()).findPersonInfo(aac001, aae001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Long save(SurvivalRegDTO survivalRegDTO) throws AppException {
/*  48 */     Long aaz002 = BusinessLogBS.initializeBusLog("I10017", "2");
/*     */ 
/*     */     
/*  51 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "LCA4");
/*     */ 
/*     */     
/*  54 */     SysCal syscal = new SysCal();
/*  55 */     survivalRegDTO.setAaz308(aaz308);
/*  56 */     survivalRegDTO.setAaz002(aaz002);
/*  57 */     survivalRegDTO.setAae002(syscal.getPyym());
/*  58 */     survivalRegDTO.setAae001(survivalRegDTO.getAae001());
/*  59 */     SurvivalRegBS bs = new SurvivalRegBS();
/*  60 */     bs.setRegDTO(survivalRegDTO);
/*     */     
/*  62 */     bs.save();
/*     */ 
/*     */     
/*  65 */     BenefitChangeDTO benefitChangeDTO = new BenefitChangeDTO();
/*  66 */     benefitChangeDTO.setAaz308(aaz308);
/*  67 */     benefitChangeDTO.setAaz002(aaz002);
/*  68 */     benefitChangeDTO.setAae002(survivalRegDTO.getAae002());
/*  69 */     benefitChangeDTO.setAac001(survivalRegDTO.getAac001());
/*  70 */     benefitChangeDTO.setAaz159(survivalRegDTO.getAaz159());
/*  71 */     benefitChangeDTO.setAaz001(survivalRegDTO.getAaz001());
/*  72 */     benefitChangeDTO.setEae003(survivalRegDTO.getEae003());
/*  73 */     benefitChangeDTO.setEac059("2002");
/*  74 */     benefitChangeDTO.setEac060("200201");
/*  75 */     benefitChangeDTO.setEac061(Long.valueOf(survivalRegDTO.getAae002().longValue() / 100L * 100L + 1L));
/*  76 */     benefitChangeDTO.setAae013("鐢熷瓨璋冩煡鐧昏鎭㈠寰呴亣");
/*  77 */     BenefitPauseEventBS benefitPauseEventBS = new BenefitPauseEventBS();
/*  78 */     benefitPauseEventBS.setBenefitChangeDTO(benefitChangeDTO);
/*  79 */     benefitPauseEventBS.save();
/*     */     
/*  81 */     AuditManager.addAudit(aaz002);
/*     */     
/*  83 */     return aaz002;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/*  92 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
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
/* 109 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\dependantmgmt\survivalreg\SurvivalRegVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
