/*     */ package WEB.com.insigma.siis.local.module.suburbiamgmt.benefitconfirm;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.util.Arith;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.odin.framework.util.DateUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonnelInsuranceBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonnelInsuranceDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitConfirmItemDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitEventBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitItemDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.bs.BenefitConfirmBS;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.bs.BenefitConfirmDTO;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.bs.BenefitConfirmSaveDTO;
/*     */ import com.insigma.siis.local.module.suburbiamgmt.benefitconfirm.SuburbiaBenefitConfirmFormDTO;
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
/*     */ public class BenefitConfirmVS
/*     */   extends VSSupport
/*     */ {
/*     */   public BenefitConfirmDTO basicVerify(Long aac001, Long aac006, String aac004) throws AppException {
/*  44 */     PersonnelInsuranceDTO personelDto = (new PersonnelInsuranceBS())
/*  45 */       .getPersonnelInsuranceOne(aac001.longValue(), "12");
/*     */     
/*  47 */     if (!personelDto.getEac070().equals("0")) {
/*  48 */       throw new AppException("璇ヤ汉鍛樺凡鍔炵悊杩囧煄涔″眳姘戝吇鑰侀€€浼?");
/*     */     }
/*     */ 
/*     */     
/*  52 */     (new BenefitConfirmBS()).checkIsNotAudit(aac001);
/*     */     
/*  54 */     Long today = Long.valueOf(Long.parseLong(DateUtil.formatDate(HBUtil.getSysdate()).replaceAll("-", "")) / 100L);
/*  55 */     Long retire = Long.valueOf(aac006.longValue() / 100L);
/*     */     
/*  57 */     if (aac004.equals("1")) {
/*  58 */       retire = Long.valueOf(retire.longValue() + 6000L);
/*  59 */     } else if (aac004.equals("2")) {
/*  60 */       retire = Long.valueOf(retire.longValue() + 5500L);
/*     */     } 
/*     */ 
/*     */     
/*  64 */     if (retire.intValue() > today.intValue()) {
/*  65 */       throw new AppException("璇ヤ汉鍛樿" + retire.toString().substring(0, 4) + "骞? + retire.toString().substring(4, 6) + "鏈堟墠鍒伴€€浼戝勾榫?");
/*     */     }
/*     */ 
/*     */     
/*  69 */     (new BenefitConfirmBS()).checkIsRetire(aac001);
/*     */ 
/*     */     
/*  72 */     BenefitConfirmDTO dto = new BenefitConfirmDTO();
/*  73 */     dto.setAic162(DateUtil.formatDate(HBUtil.getSysdate()));
/*     */ 
/*     */     
/*  76 */     Long eae007 = new Long(DateUtil.addMonths(Integer.parseInt(DateUtil.formatDate(HBUtil.getSysdate()).replaceAll("-", "").substring(0, 6)), 1));
/*  77 */     dto.setEae007(eae007);
/*     */ 
/*     */     
/*  80 */     dto.setAaz159(personelDto.getAaz159());
/*     */     
/*  82 */     return dto;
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
/*     */   public void checkJoinInsurance(Long aac001) throws AppException {
/*  95 */     String str = (new PersonnelInsuranceBS()).get_EndowmentInsurance(aac001);
/*  96 */     if (str != null) {
/*  97 */       if (str.equals("10"))
/*  98 */         throw new AppException("璇ヤ汉鍛樺凡鍙傚姞浼佷笟鍏昏€佷繚闄?浣嗚繕鏈€€浼戯紒"); 
/*  99 */       if (str.equals("11")) {
/* 100 */         throw new AppException("璇ヤ汉鍛樺凡鍙傚姞鏈哄叧鍏昏€佷繚闄?浣嗚繕鏈€€浼戯紒");
/*     */       }
/*     */     } 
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
/*     */   public BenefitConfirmDTO calculateBenefit(Long aac001, String aic162, Long eae007) throws AppException {
/* 117 */     BenefitConfirmDTO benefitConfirmDTO = new BenefitConfirmDTO();
/* 118 */     benefitConfirmDTO.setAac001(aac001);
/* 119 */     benefitConfirmDTO.setEae007(eae007);
/* 120 */     benefitConfirmDTO.setAic162(aic162);
/*     */     
/* 122 */     BenefitConfirmBS benefitConfirmBS = new BenefitConfirmBS();
/* 123 */     return benefitConfirmBS.calculateBenefit(benefitConfirmDTO);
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
/*     */   
/*     */   public void save(SuburbiaBenefitConfirmFormDTO benefitConfirmFormDTO) throws AppException {
/* 140 */     Long aaz002 = BusinessLogBS.initializeBusLog("T20001", "2");
/*     */     
/* 142 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "IC09");
/*     */     
/* 144 */     BenefitConfirmSaveDTO saveDTO = new BenefitConfirmSaveDTO();
/*     */ 
/*     */     
/* 147 */     SysCal syscal = new SysCal();
/*     */     
/* 149 */     saveDTO.setAaz308(aaz308);
/* 150 */     saveDTO.setAaz002(aaz002);
/* 151 */     saveDTO.setAae002(syscal.getPyym());
/* 152 */     saveDTO.setAac001(benefitConfirmFormDTO.getAac001());
/*     */ 
/*     */     
/* 155 */     PersonnelInsuranceDTO personelDto = (new PersonnelInsuranceBS())
/* 156 */       .getPersonnelInsuranceOne(benefitConfirmFormDTO.getAac001().longValue(), "12");
/*     */     
/* 158 */     saveDTO.setAae199(personelDto.getAaz001());
/* 159 */     saveDTO.setAaz159(personelDto.getAaz159());
/* 160 */     saveDTO.setAae140("12");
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
/* 188 */     saveDTO.setEac062(benefitConfirmFormDTO.getEac062());
/* 189 */     saveDTO.setEac063(benefitConfirmFormDTO.getEac063());
/* 190 */     saveDTO.setAae013(benefitConfirmFormDTO.getAae013());
/*     */     
/* 192 */     saveDTO.setAae145(benefitConfirmFormDTO.getAae145());
/* 193 */     saveDTO.setAae008(benefitConfirmFormDTO.getAae008());
/* 194 */     saveDTO.setAae010(benefitConfirmFormDTO.getAae010());
/* 195 */     saveDTO.setEaz049(benefitConfirmFormDTO.getEaz049());
/* 196 */     saveDTO.setAae009(benefitConfirmFormDTO.getAae009());
/* 197 */     saveDTO.setEac014(benefitConfirmFormDTO.getEac014());
/* 198 */     saveDTO.setEac015(benefitConfirmFormDTO.getEac015());
/* 199 */     saveDTO.setEac016(benefitConfirmFormDTO.getEac016());
/* 200 */     saveDTO.setEae021(benefitConfirmFormDTO.getEae021());
/* 201 */     saveDTO.setAae133(benefitConfirmFormDTO.getAae133());
/* 202 */     saveDTO.setAae136(benefitConfirmFormDTO.getAae136());
/*     */ 
/*     */     
/* 205 */     BenefitConfirmBS benefitConfirmBS = new BenefitConfirmBS();
/* 206 */     benefitConfirmBS.setBenefitConfirmSaveDTO(saveDTO);
/*     */ 
/*     */     
/* 209 */     List<BenefitConfirmItemDTO> items = new ArrayList<BenefitConfirmItemDTO>();
/*     */     
/* 211 */     BenefitConfirmItemDTO dto = new BenefitConfirmItemDTO();
/* 212 */     dto.setAaz308(aaz308);
/* 213 */     dto.setAaa036("120001");
/* 214 */     dto.setAae019(benefitConfirmFormDTO.getElc001());
/* 215 */     items.add(dto);
/*     */     
/* 217 */     dto = new BenefitConfirmItemDTO();
/* 218 */     dto.setAaz308(aaz308);
/* 219 */     dto.setAaa036("120002");
/* 220 */     dto.setAae019(benefitConfirmFormDTO.getElc002());
/* 221 */     items.add(dto);
/*     */ 
/*     */     
/* 224 */     benefitConfirmBS.setItems(items);
/*     */     
/* 226 */     benefitConfirmBS.save();
/*     */ 
/*     */     
/* 229 */     long one_benefit_aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "ACD1").longValue();
/*     */     
/* 231 */     OnceBenefitEventBS onceBenefitEventBS = new OnceBenefitEventBS();
/*     */     
/* 233 */     OnceBenefitDTO onceBenefitDTO = new OnceBenefitDTO();
/* 234 */     BeanUtil.propertyCopy(saveDTO, onceBenefitDTO);
/* 235 */     onceBenefitDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 236 */     onceBenefitDTO.setEae003("12");
/* 237 */     onceBenefitDTO.setAaz001(saveDTO.getAae199());
/* 238 */     onceBenefitDTO.setEac046(benefitConfirmFormDTO.getEac063());
/* 239 */     onceBenefitEventBS.setOnceBenefitDTO(onceBenefitDTO);
/*     */ 
/*     */     
/* 242 */     List<OnceBenefitItemDTO> onceBenefitList = new ArrayList<OnceBenefitItemDTO>();
/*     */     
/* 244 */     OnceBenefitItemDTO onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 245 */     onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 246 */     onceBenefitItemDTO.setAaa036("120001");
/* 247 */     onceBenefitItemDTO.setAae019(benefitConfirmFormDTO.getElc001());
/* 248 */     onceBenefitItemDTO.setAae041(benefitConfirmFormDTO.getEae007());
/* 249 */     onceBenefitItemDTO.setAae042(null);
/* 250 */     onceBenefitItemDTO.setEac062(benefitConfirmFormDTO.getEac062());
/* 251 */     onceBenefitItemDTO.setEac063(Double.valueOf(Arith.round(Arith.mul(benefitConfirmFormDTO.getElc001().doubleValue(), benefitConfirmFormDTO.getEac062().longValue()), 2)));
/* 252 */     onceBenefitList.add(onceBenefitItemDTO);
/*     */     
/* 254 */     onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 255 */     onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 256 */     onceBenefitItemDTO.setAaa036("120002");
/* 257 */     onceBenefitItemDTO.setAae019(benefitConfirmFormDTO.getElc002());
/* 258 */     onceBenefitItemDTO.setAae041(benefitConfirmFormDTO.getEae007());
/* 259 */     onceBenefitItemDTO.setAae042(null);
/* 260 */     onceBenefitItemDTO.setEac062(benefitConfirmFormDTO.getEac062());
/* 261 */     onceBenefitItemDTO.setEac063(Double.valueOf(Arith.round(Arith.mul(benefitConfirmFormDTO.getElc002().doubleValue(), benefitConfirmFormDTO.getEac062().longValue()), 2)));
/* 262 */     onceBenefitList.add(onceBenefitItemDTO);
/*     */     
/* 264 */     onceBenefitEventBS.setItems(onceBenefitList);
/*     */ 
/*     */     
/* 267 */     onceBenefitEventBS.save();
/*     */     
/* 269 */     AuditManager.addAudit(aaz002);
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
/* 282 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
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
/* 294 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\suburbiamgmt\benefitconfirm\BenefitConfirmVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
