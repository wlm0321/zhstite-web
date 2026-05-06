/*     */ package WEB.com.insigma.siis.local.module.landtransmgmt.landtranstolandless;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.sys.print.PrintManager;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonnelInsuranceBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonnelInsuranceDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitItemDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitPayBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitEventBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitItemDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ import com.insigma.siis.local.business.landtransmgmt.bs.LandtransToLandlessBS;
/*     */ import com.insigma.siis.local.business.landtransmgmt.bs.LandtransToLandlessDTO;
/*     */ import com.insigma.siis.local.business.landtransmgmt.bs.LandtransToLandlessSaveDTO;
/*     */ import com.insigma.siis.local.module.landtransmgmt.landtranstolandless.LandtransToLandlessFormDTO;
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
/*     */ public class LandtransToLandlessVS
/*     */   extends VSSupport
/*     */ {
/*     */   public LandtransToLandlessDTO loadBasicMessage(Long aac001) throws AppException {
/*  42 */     return (new LandtransToLandlessBS()).loadBasicMessage(aac001);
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
/*     */   public LandtransToLandlessDTO calculateBenefit(Long aac001, Long aaz159, Long eac061, Long aaz289) throws AppException {
/*  57 */     PersonnelInsuranceDTO personelDto = (new PersonnelInsuranceBS())
/*  58 */       .getPersonnelInsuranceOne(aac001.longValue(), "15");
/*     */     
/*  60 */     LandtransToLandlessDTO landtransToLandlessDTO = new LandtransToLandlessDTO();
/*  61 */     landtransToLandlessDTO.setAac001(aac001);
/*  62 */     landtransToLandlessDTO.setAaz159(aaz159);
/*  63 */     landtransToLandlessDTO.setEac061(eac061);
/*  64 */     landtransToLandlessDTO.setAaz289(aaz289);
/*  65 */     landtransToLandlessDTO.setEac070(personelDto.getEac070());
/*     */     
/*  67 */     LandtransToLandlessBS landtransToLandlessBS = new LandtransToLandlessBS();
/*  68 */     return landtransToLandlessBS.calculateBenefit(landtransToLandlessDTO);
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
/*     */   public Long save(LandtransToLandlessFormDTO landtransToLandlessFormDTO) throws AppException {
/*  83 */     Long aaz002 = BusinessLogBS.initializeBusLog("T40008", "2");
/*     */     
/*  85 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "ACD9");
/*     */ 
/*     */     
/*  88 */     SysCal syscal = new SysCal();
/*     */     
/*  90 */     LandtransToLandlessSaveDTO saveDTO = new LandtransToLandlessSaveDTO();
/*  91 */     BeanUtil.propertyCopy(landtransToLandlessFormDTO, saveDTO);
/*  92 */     saveDTO.setAaz308(aaz308);
/*  93 */     saveDTO.setAaz002(aaz002);
/*  94 */     saveDTO.setAae002(syscal.getPjym());
/*  95 */     saveDTO.setEac059("7005");
/*     */     
/*  97 */     LandtransToLandlessBS landtransToLandlessBS = new LandtransToLandlessBS();
/*  98 */     landtransToLandlessBS.setLandtransToLandlessSaveDTO(saveDTO);
/*  99 */     landtransToLandlessBS.save();
/*     */     
/* 101 */     if (landtransToLandlessFormDTO.getEzz003().doubleValue() > 0.0D) {
/*     */ 
/*     */       
/* 104 */       long one_benefit_aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "ACD1").longValue();
/*     */       
/* 106 */       List<OnceBenefitItemDTO> onceBenefitList = new ArrayList<OnceBenefitItemDTO>();
/*     */       
/* 108 */       OnceBenefitItemDTO onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 109 */       onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 110 */       onceBenefitItemDTO.setAaa036("150004");
/* 111 */       BenefitItemDTO benefitItemDTO = BenefitPayBS.getFixBenefitItem(onceBenefitItemDTO.getAaa036());
/* 112 */       onceBenefitItemDTO.setAaa037(benefitItemDTO.getAaa037());
/* 113 */       onceBenefitItemDTO.setAae019(landtransToLandlessFormDTO.getEzz003());
/* 114 */       onceBenefitItemDTO.setAae041(syscal.getPjym());
/* 115 */       onceBenefitItemDTO.setAae042(syscal.getPjym());
/* 116 */       onceBenefitItemDTO.setEac062(Long.valueOf(1L));
/* 117 */       onceBenefitItemDTO.setEac063(landtransToLandlessFormDTO.getEzz003());
/* 118 */       onceBenefitList.add(onceBenefitItemDTO);
/*     */       
/* 120 */       OnceBenefitEventBS onceBenefitEventBS = new OnceBenefitEventBS();
/* 121 */       onceBenefitEventBS.setItems(onceBenefitList);
/*     */       
/* 123 */       OnceBenefitDTO onceBenefitDTO = new OnceBenefitDTO();
/* 124 */       BeanUtil.propertyCopy(saveDTO, onceBenefitDTO);
/* 125 */       onceBenefitDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 126 */       onceBenefitDTO.setEae003("15");
/* 127 */       onceBenefitDTO.setEac046(saveDTO.getEzz003());
/* 128 */       onceBenefitEventBS.setOnceBenefitDTO(onceBenefitDTO);
/* 129 */       onceBenefitEventBS.save();
/*     */     } 
/*     */ 
/*     */     
/* 133 */     AuditManager.addAudit(aaz002);
/* 134 */     if (landtransToLandlessFormDTO.getEzz003().doubleValue() > 0.0D) {
/* 135 */       PrintManager.addBillPrint("YW02010022", "", "YWRZID " + aaz002, true, 1);
/*     */     }
/*     */     
/* 138 */     return aaz002;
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
/* 151 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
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
/* 163 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\landtransmgmt\landtranstolandless\LandtransToLandlessVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
