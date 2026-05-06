/*     */ package WEB.com.insigma.siis.local.module.unemploymentmgmt.benefittransin;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.util.DateUtil;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ import com.insigma.siis.local.business.finance.bs.FundTransInDetailDTO;
/*     */ import com.insigma.siis.local.business.finance.bs.FundTransInRegEventBS;
/*     */ import com.insigma.siis.local.business.unemployment.bs.BenefitTransInBS;
/*     */ import com.insigma.siis.local.business.unemployment.bs.BenefitTransInDTO;
/*     */ import com.insigma.siis.local.business.unemployment.bs.CalcUnemploymentBenefitOutDTO;
/*     */ import com.insigma.siis.local.business.unemployment.bs.UnemploymentRegEventBS;
/*     */ import com.insigma.siis.local.module.unemploymentmgmt.benefittransin.BenefitTransInFormDTO;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class BenefitTransInVS
/*     */   extends VSSupport
/*     */ {
/*     */   public CalcUnemploymentBenefitOutDTO retriveAjc151(Long aac001) throws AppException {
/*  30 */     return (new BenefitTransInBS()).retriveAjc151();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String retriveEjc001(String ejc004) throws AppException {
/*  40 */     return (new UnemploymentRegEventBS()).getEjc001(ejc004, "0");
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
/*     */   public List<FundTransInDetailDTO> fundTransInDetail(String ead134, String aaa121, String ead164, String aac003) throws AppException {
/*  53 */     FundTransInRegEventBS bs = new FundTransInRegEventBS();
/*  54 */     return bs.fundTransInDetail(ead134, "D10032", ead164, aac003);
/*     */   }
/*     */   
/*     */   public CalcUnemploymentBenefitOutDTO calcUnemploymentBenefit(Long aac001, Long aae041, Long aae042) throws AppException {
/*  58 */     Long ajc092 = new Long((DateUtil.monthsBetween(aae041.intValue(), aae042.intValue()) + 1));
/*  59 */     return (new UnemploymentRegEventBS()).calcUnemploymentBenefit(aac001, ajc092, new Long(0L), new Long(0L), "0");
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Long save(BenefitTransInFormDTO benefitTransInFormDTO) throws AppException {
/*  69 */     Long aaz002 = BusinessLogBS.initializeBusLog("J10007", "2");
/*  70 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "JCA2");
/*  71 */     Long aae002 = new Long(DateUtil.getYM((new SysCal()).getSysdate()).intValue());
/*     */ 
/*     */     
/*  74 */     BenefitTransInDTO benefitTransInDTO = new BenefitTransInDTO();
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  79 */     benefitTransInDTO.setAae002(aae002);
/*  80 */     benefitTransInDTO.setAaz002(aaz002);
/*  81 */     benefitTransInDTO.setAaz308(aaz308);
/*     */ 
/*     */     
/*  84 */     benefitTransInDTO.setAac001(benefitTransInFormDTO.getAac001());
/*  85 */     benefitTransInDTO.setAaz001(new Long(24661L));
/*  86 */     benefitTransInDTO.setEac071(benefitTransInFormDTO.getEac071());
/*  87 */     benefitTransInDTO.setAac076(benefitTransInFormDTO.getAac076());
/*  88 */     benefitTransInDTO.setAac077(benefitTransInFormDTO.getAac077());
/*  89 */     benefitTransInDTO.setAac078(benefitTransInFormDTO.getAac078());
/*  90 */     benefitTransInDTO.setAac080(benefitTransInFormDTO.getAac080());
/*     */     
/*  92 */     benefitTransInDTO.setEjc002(benefitTransInFormDTO.getEjc002());
/*  93 */     if (benefitTransInFormDTO.getEjc003() != null && !benefitTransInFormDTO.getEjc003().equals("")) {
/*  94 */       benefitTransInDTO.setEjc003(new Double(benefitTransInFormDTO.getEjc003()));
/*     */     } else {
/*  96 */       benefitTransInDTO.setEjc003(new Double(0.0D));
/*     */     } 
/*  98 */     benefitTransInDTO.setEac170("1");
/*  99 */     benefitTransInDTO.setAae041(new Long(String.valueOf(benefitTransInFormDTO.getAae041().substring(0, 4)) + benefitTransInFormDTO.getAae041().substring(5, 7)));
/* 100 */     benefitTransInDTO.setAae042(new Long(String.valueOf(benefitTransInFormDTO.getAae042().substring(0, 4)) + benefitTransInFormDTO.getAae042().substring(5, 7)));
/*     */     
/* 102 */     BenefitTransInBS bs = new BenefitTransInBS();
/* 103 */     bs.setBenefitTransInDTO(benefitTransInDTO);
/* 104 */     bs.save();
/*     */     
/* 106 */     AuditManager.addAudit(aaz002);
/* 107 */     return aaz002;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/* 116 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\modul\\unemploymentmgmt\benefittransin\BenefitTransInVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
