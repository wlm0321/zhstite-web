/*     */ package WEB.com.insigma.siis.local.module.landtransmgmt.benefitconfirm;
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
/*     */ import com.insigma.siis.local.business.landtransmgmt.bs.BenefitConfirmBS;
/*     */ import com.insigma.siis.local.business.landtransmgmt.bs.BenefitConfirmDTO;
/*     */ import com.insigma.siis.local.business.landtransmgmt.bs.BenefitConfirmSaveDTO;
/*     */ import com.insigma.siis.local.module.landtransmgmt.benefitconfirm.LandtransBenefitConfirmFormDTO;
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
/*     */ public class BenefitConfirmVS
/*     */   extends VSSupport
/*     */ {
/*     */   public BenefitConfirmDTO basicVerify(Long aac001, Long aac006, String aac004) throws AppException {
/*  43 */     PersonnelInsuranceDTO personelDto = (new PersonnelInsuranceBS())
/*  44 */       .getPersonnelInsuranceOne(aac001.longValue(), "15");
/*     */     
/*  46 */     if (!personelDto.getEac070().equals("0")) {
/*  47 */       throw new AppException("璇ヤ汉鍛樺凡鍔炵悊杩囧湡鍦版祦杞€€浼?");
/*     */     }
/*     */ 
/*     */     
/*  51 */     (new BenefitConfirmBS()).checkIsNotAudit(aac001);
/*     */     
/*  53 */     Long today = Long.valueOf(Long.parseLong(DateUtil.formatDate(HBUtil.getSysdate()).replaceAll("-", "")) / 100L);
/*  54 */     Long retire = Long.valueOf(aac006.longValue() / 100L);
/*     */     
/*  56 */     if (aac004.equals("1")) {
/*  57 */       retire = Long.valueOf(retire.longValue() + 6000L);
/*  58 */     } else if (aac004.equals("2")) {
/*  59 */       retire = Long.valueOf(retire.longValue() + 5500L);
/*     */     } 
/*     */ 
/*     */     
/*  63 */     if (retire.intValue() > today.intValue()) {
/*  64 */       throw new AppException("璇ヤ汉鍛樿" + retire.toString().substring(0, 4) + "骞? + retire.toString().substring(4, 6) + "鏈堟墠鍒伴€€浼戝勾榫?");
/*     */     }
/*     */ 
/*     */     
/*  68 */     (new BenefitConfirmBS()).checkCanRetire(aac001);
/*     */ 
/*     */     
/*  71 */     BenefitConfirmDTO dto = new BenefitConfirmDTO();
/*  72 */     dto.setAic162(DateUtil.formatDate(HBUtil.getSysdate()));
/*     */ 
/*     */     
/*  75 */     Long eae007 = new Long(DateUtil.addMonths(Integer.parseInt(DateUtil.formatDate(HBUtil.getSysdate()).replaceAll("-", "").substring(0, 6)), 1));
/*  76 */     dto.setEae007(eae007);
/*     */ 
/*     */     
/*  79 */     dto.setAaz159(personelDto.getAaz159());
/*     */     
/*  81 */     return dto;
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
/*     */   public BenefitConfirmDTO calculateBenefit(Long aac001, String aic162, Long eae007) throws AppException {
/*  97 */     BenefitConfirmDTO benefitConfirmDTO = new BenefitConfirmDTO();
/*  98 */     benefitConfirmDTO.setAac001(aac001);
/*  99 */     benefitConfirmDTO.setEae007(eae007);
/* 100 */     benefitConfirmDTO.setAic162(aic162);
/*     */     
/* 102 */     BenefitConfirmBS benefitConfirmBS = new BenefitConfirmBS();
/* 103 */     return benefitConfirmBS.calculateBenefit(benefitConfirmDTO);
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
/*     */   public void save(LandtransBenefitConfirmFormDTO benefitConfirmFormDTO) throws AppException {
/* 120 */     Long aaz002 = BusinessLogBS.initializeBusLog("T40001", "2");
/*     */     
/* 122 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "IC09");
/*     */     
/* 124 */     BenefitConfirmSaveDTO saveDTO = new BenefitConfirmSaveDTO();
/*     */ 
/*     */     
/* 127 */     SysCal syscal = new SysCal();
/*     */     
/* 129 */     saveDTO.setAaz308(aaz308);
/* 130 */     saveDTO.setAaz002(aaz002);
/* 131 */     saveDTO.setAae002(syscal.getPyym());
/* 132 */     saveDTO.setAac001(benefitConfirmFormDTO.getAac001());
/*     */ 
/*     */     
/* 135 */     PersonnelInsuranceDTO personelDto = (new PersonnelInsuranceBS())
/* 136 */       .getPersonnelInsuranceOne(benefitConfirmFormDTO.getAac001().longValue(), "15");
/*     */     
/* 138 */     saveDTO.setAae199(personelDto.getAaz001());
/* 139 */     saveDTO.setAaz159(personelDto.getAaz159());
/* 140 */     saveDTO.setAae140("15");
/* 141 */     saveDTO.setAic161("20");
/* 142 */     saveDTO.setAic162(DateUtil.parseDate(benefitConfirmFormDTO.getAic162()));
/* 143 */     saveDTO.setEie001("0");
/* 144 */     saveDTO.setEie002("0");
/* 145 */     saveDTO.setEae032("0");
/* 146 */     saveDTO.setEae033("0");
/* 147 */     saveDTO.setEae007(benefitConfirmFormDTO.getEae007());
/* 148 */     saveDTO.setAkc021("41");
/* 149 */     saveDTO.setAae200(new Long(0L));
/* 150 */     saveDTO.setAae201(new Long(0L));
/* 151 */     saveDTO.setEae027(new Long(0L));
/* 152 */     saveDTO.setAaa154("000");
/* 153 */     saveDTO.setAaa152("00");
/* 154 */     saveDTO.setAac022(new Long(0L));
/* 155 */     saveDTO.setAae203(new Long(0L));
/* 156 */     saveDTO.setAac019("0");
/* 157 */     saveDTO.setEac065(new Long(0L));
/* 158 */     saveDTO.setAae204(new Long(0L));
/* 159 */     saveDTO.setEkc002(new Long(0L));
/* 160 */     saveDTO.setAic164(new Double(0.0D));
/* 161 */     saveDTO.setAic165(benefitConfirmFormDTO.getAic165());
/* 162 */     saveDTO.setEic009(benefitConfirmFormDTO.getEic009());
/* 163 */     saveDTO.setAic166(Double.valueOf(Arith.round(Arith.div(benefitConfirmFormDTO.getElc002().doubleValue(), benefitConfirmFormDTO.getEic009().doubleValue()), 4)));
/* 164 */     saveDTO.setAic167(new Double(1.0D));
/* 165 */     saveDTO.setEac048("0");
/* 166 */     saveDTO.setEae028("0");
/* 167 */     saveDTO.setEae035("0");
/* 168 */     saveDTO.setEac062(benefitConfirmFormDTO.getEac062());
/* 169 */     saveDTO.setEac063(benefitConfirmFormDTO.getEac063());
/* 170 */     saveDTO.setAae013(benefitConfirmFormDTO.getAae013());
/*     */     
/* 172 */     saveDTO.setAae145(benefitConfirmFormDTO.getAae145());
/* 173 */     saveDTO.setAae008(benefitConfirmFormDTO.getAae008());
/* 174 */     saveDTO.setAae010(benefitConfirmFormDTO.getAae010());
/* 175 */     saveDTO.setEaz049(benefitConfirmFormDTO.getEaz049());
/* 176 */     saveDTO.setAae009(benefitConfirmFormDTO.getAae009());
/* 177 */     saveDTO.setEac014(benefitConfirmFormDTO.getEac014());
/* 178 */     saveDTO.setEac015(benefitConfirmFormDTO.getEac015());
/* 179 */     saveDTO.setEac016(benefitConfirmFormDTO.getEac016());
/* 180 */     saveDTO.setEae021(benefitConfirmFormDTO.getEae021());
/* 181 */     saveDTO.setAae133(benefitConfirmFormDTO.getAae133());
/* 182 */     saveDTO.setAae136(benefitConfirmFormDTO.getAae136());
/*     */ 
/*     */     
/* 185 */     BenefitConfirmBS benefitConfirmBS = new BenefitConfirmBS();
/* 186 */     benefitConfirmBS.setBenefitConfirmSaveDTO(saveDTO);
/*     */ 
/*     */     
/* 189 */     List<BenefitConfirmItemDTO> items = new ArrayList<BenefitConfirmItemDTO>();
/*     */     
/* 191 */     BenefitConfirmItemDTO dto = new BenefitConfirmItemDTO();
/* 192 */     dto.setAaz308(aaz308);
/* 193 */     dto.setAaa036("150001");
/* 194 */     dto.setAae019(benefitConfirmFormDTO.getElc001());
/* 195 */     items.add(dto);
/*     */     
/* 197 */     dto = new BenefitConfirmItemDTO();
/* 198 */     dto.setAaz308(aaz308);
/* 199 */     dto.setAaa036("150002");
/* 200 */     dto.setAae019(benefitConfirmFormDTO.getElc002());
/* 201 */     items.add(dto);
/*     */ 
/*     */     
/* 204 */     benefitConfirmBS.setItems(items);
/*     */     
/* 206 */     benefitConfirmBS.save();
/*     */ 
/*     */     
/* 209 */     long one_benefit_aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "ACD1").longValue();
/*     */     
/* 211 */     OnceBenefitEventBS onceBenefitEventBS = new OnceBenefitEventBS();
/*     */ 
/*     */     
/* 214 */     OnceBenefitDTO onceBenefitDTO = new OnceBenefitDTO();
/* 215 */     BeanUtil.propertyCopy(saveDTO, onceBenefitDTO);
/* 216 */     onceBenefitDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 217 */     onceBenefitDTO.setEae003("15");
/* 218 */     onceBenefitDTO.setAaz001(saveDTO.getAae199());
/* 219 */     onceBenefitDTO.setEac046(benefitConfirmFormDTO.getEac063());
/* 220 */     onceBenefitEventBS.setOnceBenefitDTO(onceBenefitDTO);
/*     */ 
/*     */     
/* 223 */     List<OnceBenefitItemDTO> onceBenefitList = new ArrayList<OnceBenefitItemDTO>();
/*     */     
/* 225 */     OnceBenefitItemDTO onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 226 */     onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 227 */     onceBenefitItemDTO.setAaa036("150001");
/* 228 */     onceBenefitItemDTO.setAae019(benefitConfirmFormDTO.getElc001());
/* 229 */     onceBenefitItemDTO.setAae041(benefitConfirmFormDTO.getEae007());
/* 230 */     onceBenefitItemDTO.setAae042(null);
/* 231 */     onceBenefitItemDTO.setEac062(benefitConfirmFormDTO.getEac062());
/* 232 */     onceBenefitItemDTO.setEac063(Double.valueOf(Arith.round(Arith.mul(benefitConfirmFormDTO.getElc001().doubleValue(), benefitConfirmFormDTO.getEac062().longValue()), 2)));
/* 233 */     onceBenefitList.add(onceBenefitItemDTO);
/*     */     
/* 235 */     onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 236 */     onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 237 */     onceBenefitItemDTO.setAaa036("150002");
/* 238 */     onceBenefitItemDTO.setAae019(benefitConfirmFormDTO.getElc002());
/* 239 */     onceBenefitItemDTO.setAae041(benefitConfirmFormDTO.getEae007());
/* 240 */     onceBenefitItemDTO.setAae042(null);
/* 241 */     onceBenefitItemDTO.setEac062(benefitConfirmFormDTO.getEac062());
/* 242 */     onceBenefitItemDTO.setEac063(Double.valueOf(Arith.round(Arith.mul(benefitConfirmFormDTO.getElc002().doubleValue(), benefitConfirmFormDTO.getEac062().longValue()), 2)));
/* 243 */     onceBenefitList.add(onceBenefitItemDTO);
/*     */     
/* 245 */     onceBenefitEventBS.setItems(onceBenefitList);
/*     */ 
/*     */     
/* 248 */     onceBenefitEventBS.save();
/*     */     
/* 250 */     AuditManager.addAudit(aaz002);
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
/* 263 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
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
/* 275 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\landtransmgmt\benefitconfirm\BenefitConfirmVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
