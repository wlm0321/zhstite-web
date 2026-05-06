/*     */ package WEB.com.insigma.siis.local.module.landlessmgmt.onetimedeathcx;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitChangeDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitItemDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitPayBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitItemDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.landlessmgmt.bs.OneTimeDeathCXBS;
/*     */ import com.insigma.siis.local.business.landlessmgmt.bs.OneTimeDeathCXDTO;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.bs.BenefitTerminateDTO;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.bs.BenefitterminateBS;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.bs.RetireBenefitTerminateBS;
/*     */ import com.insigma.siis.local.common.BankAccount.BankAccountDTO;
/*     */ import com.insigma.siis.local.common.BankAccount.BankAccountPublic;
/*     */ import com.insigma.siis.local.module.suburbiamgmt.retirebenefitterminate.SuburRetireTerminateFormDTO;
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
/*     */ public class OneTimeDeathCXVS
/*     */   extends VSSupport
/*     */ {
/*     */   public OneTimeDeathCXDTO loadBasicMessage(Long aac001) throws AppException {
/*  59 */     OneTimeDeathCXBS OneTimeDeathCXBS = new OneTimeDeathCXBS();
/*  60 */     OneTimeDeathCXBS.checkJoinInsurance(aac001);
/*     */     
/*  62 */     return OneTimeDeathCXBS.loadBasicMessage(aac001);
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
/*     */   public BenefitTerminateDTO calculateBenefit(Long aac001, Long aaz159, Long eac061) throws AppException {
/*  76 */     OneTimeDeathCXDTO OneTimeDeathCXDTO = new OneTimeDeathCXDTO();
/*  77 */     OneTimeDeathCXDTO.setAac001(aac001);
/*  78 */     OneTimeDeathCXDTO.setAaz159(aaz159);
/*  79 */     OneTimeDeathCXDTO.setEac061(eac061);
/*     */     
/*  81 */     OneTimeDeathCXBS OneTimeDeathCXBS = new OneTimeDeathCXBS();
/*  82 */     return OneTimeDeathCXBS.calculateBenefit(OneTimeDeathCXDTO);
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
/*     */   
/*     */   public Long save(SuburRetireTerminateFormDTO benefitTerminateFormDTO) throws AppException {
/*  98 */     String aaa121 = "T20051";
/*  99 */     Long aaz002 = BusinessLogBS.initializeBusLog(aaa121, "2");
/*     */     
/* 101 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "ACD7");
/*     */ 
/*     */     
/* 104 */     SysCal syscal = new SysCal();
/*     */     
/* 106 */     HBSession sess = HBUtil.getHBSession();
/*     */ 
/*     */ 
/*     */     
/* 110 */     BenefitChangeDTO benefitChangeDTO = new BenefitChangeDTO();
/* 111 */     BeanUtil.propertyCopy(benefitTerminateFormDTO, benefitChangeDTO);
/*     */     
/* 113 */     benefitChangeDTO.setAaz308(aaz308);
/* 114 */     benefitChangeDTO.setAaz002(aaz002);
/* 115 */     benefitChangeDTO.setAae002(syscal.getPyym());
/* 116 */     benefitChangeDTO.setEae003("12");
/* 117 */     benefitChangeDTO.setEac059("6003");
/*     */     
/* 119 */     RetireBenefitTerminateBS benefitTerminateBS = new RetireBenefitTerminateBS();
/* 120 */     benefitTerminateBS.setBenefitChangeDTO(benefitChangeDTO);
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 125 */     BenefitTerminateDTO benefitTerminateSaveDTO = new BenefitTerminateDTO();
/* 126 */     BeanUtil.propertyCopy(benefitTerminateFormDTO, benefitTerminateSaveDTO);
/*     */     
/* 128 */     benefitTerminateSaveDTO.setEic006(benefitTerminateFormDTO.getXcysycxbtye());
/*     */ 
/*     */     
/* 131 */     benefitTerminateSaveDTO.setAaz308(aaz308);
/* 132 */     benefitTerminateSaveDTO.setAaz002(aaz002);
/* 133 */     benefitTerminateSaveDTO.setAae002(syscal.getPyym());
/* 134 */     benefitTerminateSaveDTO.setAae140("12");
/* 135 */     benefitTerminateSaveDTO.setEac070("2");
/*     */     
/* 137 */     benefitTerminateBS.setBenefitTerminateSaveDTO(benefitTerminateSaveDTO);
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 142 */     List<OnceBenefitItemDTO> onceBenefitList = new ArrayList<OnceBenefitItemDTO>();
/*     */     
/* 144 */     BenefitItemDTO benefitItemDTO = null;
/* 145 */     OnceBenefitItemDTO onceBenefitItemDTO = null;
/*     */     
/* 147 */     if (benefitTerminateFormDTO.getEic007().doubleValue() != 0.0D) {
/* 148 */       onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 149 */       onceBenefitItemDTO.setAaz308(aaz308);
/* 150 */       if (benefitTerminateFormDTO.getAac013().equals("3")) {
/* 151 */         onceBenefitItemDTO.setAaa036("122000");
/* 152 */       } else if (benefitTerminateFormDTO.getAac013().equals("2")) {
/* 153 */         onceBenefitItemDTO.setAaa036("120006");
/*     */       } else {
/* 155 */         throw new AppException("璇ヤ汉鎴风睄鎬ц川鍑洪敊锛岃鍏堜慨鏀癸紒锛?);
/*     */       } 
/*     */ 
/*     */       
/* 159 */       benefitItemDTO = BenefitPayBS.getFixBenefitItem(onceBenefitItemDTO.getAaa036());
/* 160 */       onceBenefitItemDTO.setAaa037(benefitItemDTO.getAaa037());
/* 161 */       onceBenefitItemDTO.setAae019(benefitTerminateFormDTO.getEic007());
/* 162 */       onceBenefitItemDTO.setAae041(syscal.getPjym());
/* 163 */       onceBenefitItemDTO.setAae042(syscal.getPjym());
/* 164 */       onceBenefitItemDTO.setEac062(Long.valueOf(1L));
/* 165 */       onceBenefitItemDTO.setEac063(benefitTerminateFormDTO.getEic007());
/* 166 */       onceBenefitList.add(onceBenefitItemDTO);
/*     */     } 
/*     */ 
/*     */     
/* 170 */     if (benefitTerminateFormDTO.getEic015().doubleValue() != 0.0D) {
/* 171 */       OnceBenefitItemDTO onceBenefitItemDTO_old = new OnceBenefitItemDTO();
/* 172 */       onceBenefitItemDTO_old.setAaz308(aaz308);
/*     */       
/* 174 */       if (benefitTerminateFormDTO.getAac013().equals("3")) {
/* 175 */         onceBenefitItemDTO_old.setAaa036("122001");
/* 176 */       } else if (benefitTerminateFormDTO.getAac013().equals("2")) {
/* 177 */         onceBenefitItemDTO_old.setAaa036("121920");
/*     */       } else {
/* 179 */         throw new AppException("璇ヤ汉鎴风睄鎬ц川鍑洪敊锛岃鍏堜慨鏀癸紒锛?);
/*     */       } 
/* 181 */       onceBenefitItemDTO_old.setAaa037("鎵ｅ噺鍏昏€侀噾");
/* 182 */       onceBenefitItemDTO_old.setAae019(benefitTerminateFormDTO.getEic015());
/* 183 */       onceBenefitItemDTO_old.setAae041(syscal.getPjym());
/* 184 */       onceBenefitItemDTO_old.setAae042(syscal.getPjym());
/* 185 */       onceBenefitItemDTO_old.setEac062(Long.valueOf(1L));
/* 186 */       onceBenefitItemDTO_old.setEac063(benefitTerminateFormDTO.getEic015());
/* 187 */       onceBenefitList.add(onceBenefitItemDTO_old);
/*     */     } 
/*     */     
/* 190 */     if (benefitTerminateFormDTO.getSzfje().doubleValue() != 0.0D) {
/* 191 */       OnceBenefitItemDTO onceBenefitItemDTO_old = new OnceBenefitItemDTO();
/* 192 */       onceBenefitItemDTO_old.setAaz308(aaz308);
/*     */       
/* 194 */       if (benefitTerminateFormDTO.getAac013().equals("3")) {
/* 195 */         onceBenefitItemDTO_old.setAaa036("121995");
/* 196 */       } else if (benefitTerminateFormDTO.getAac013().equals("2")) {
/* 197 */         onceBenefitItemDTO_old.setAaa036("121997");
/*     */       } else {
/* 199 */         throw new AppException("璇ヤ汉鎴风睄鎬ц川鍑洪敊锛岃鍏堜慨鏀癸紒锛?);
/*     */       } 
/* 201 */       onceBenefitItemDTO_old.setAaa037("鎵ｅ噺鍏昏€侀噾");
/* 202 */       onceBenefitItemDTO_old.setAae019(benefitTerminateFormDTO.getSzfje());
/* 203 */       onceBenefitItemDTO_old.setAae041(syscal.getPjym());
/* 204 */       onceBenefitItemDTO_old.setAae042(syscal.getPjym());
/* 205 */       onceBenefitItemDTO_old.setEac062(Long.valueOf(1L));
/* 206 */       onceBenefitItemDTO_old.setEac063(benefitTerminateFormDTO.getSzfje());
/* 207 */       onceBenefitList.add(onceBenefitItemDTO_old);
/*     */     } 
/*     */     
/* 210 */     if (benefitTerminateFormDTO.getFxjje().doubleValue() != 0.0D) {
/* 211 */       OnceBenefitItemDTO onceBenefitItemDTO_old = new OnceBenefitItemDTO();
/* 212 */       onceBenefitItemDTO_old.setAaz308(aaz308);
/*     */       
/* 214 */       if (benefitTerminateFormDTO.getAac013().equals("3")) {
/* 215 */         onceBenefitItemDTO_old.setAaa036("121994");
/* 216 */       } else if (benefitTerminateFormDTO.getAac013().equals("2")) {
/* 217 */         onceBenefitItemDTO_old.setAaa036("121996");
/*     */       } else {
/* 219 */         throw new AppException("璇ヤ汉鎴风睄鎬ц川鍑洪敊锛岃鍏堜慨鏀癸紒锛?);
/*     */       } 
/* 221 */       onceBenefitItemDTO_old.setAaa037("鎵ｅ噺鍏昏€侀噾");
/* 222 */       onceBenefitItemDTO_old.setAae019(benefitTerminateFormDTO.getFxjje());
/* 223 */       onceBenefitItemDTO_old.setAae041(syscal.getPjym());
/* 224 */       onceBenefitItemDTO_old.setAae042(syscal.getPjym());
/* 225 */       onceBenefitItemDTO_old.setEac062(Long.valueOf(1L));
/* 226 */       onceBenefitItemDTO_old.setEac063(benefitTerminateFormDTO.getFxjje());
/* 227 */       onceBenefitList.add(onceBenefitItemDTO_old);
/*     */     } 
/* 229 */     OneTimeDeathCXBS otdbs = new OneTimeDeathCXBS();
/* 230 */     otdbs.setItems(onceBenefitList);
/*     */     
/* 232 */     OnceBenefitDTO onceBenefitDTO = new OnceBenefitDTO();
/* 233 */     BeanUtil.propertyCopy(benefitTerminateSaveDTO, onceBenefitDTO);
/* 234 */     onceBenefitDTO.setAaz308(aaz308);
/* 235 */     onceBenefitDTO.setEae003("12");
/* 236 */     otdbs.setOnceBenefitDTO(onceBenefitDTO);
/* 237 */     otdbs.save(benefitTerminateFormDTO, aaz308);
/* 238 */     AuditManager.addAudit(aaz002);
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 243 */     return aaz002;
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
/*     */   public void audit(Long aaz002) throws AppException {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<String> findOther(Long aac001) throws AppException {
/* 265 */     BenefitterminateBS bs = new BenefitterminateBS();
/* 266 */     return bs.findOther(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public BankAccountDTO getReciAcc(String aae136) {
/* 273 */     return BankAccountPublic.getReciAcc(aae136);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\landlessmgmt\onetimedeathcx\OneTimeDeathCXVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
