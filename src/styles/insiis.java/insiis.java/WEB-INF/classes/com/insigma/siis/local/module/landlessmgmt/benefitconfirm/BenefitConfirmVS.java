/*     */ package WEB.com.insigma.siis.local.module.landlessmgmt.benefitconfirm;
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
/*     */ import com.insigma.siis.local.business.landlessmgmt.bs.BenefitConfirmBS;
/*     */ import com.insigma.siis.local.business.landlessmgmt.bs.BenefitConfirmDTO;
/*     */ import com.insigma.siis.local.business.landlessmgmt.bs.BenefitConfirmSaveDTO;
/*     */ import com.insigma.siis.local.module.landlessmgmt.benefitconfirm.LandLessBenefitConfirmFormDTO;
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
/*  45 */       .getPersonnelInsuranceOne(aac001.longValue(), "13");
/*     */     
/*  47 */     if (!personelDto.getEac070().equals("0")) {
/*  48 */       throw new AppException("璇ヤ汉鍛樺凡鍔炵悊杩囧湡淇濋€€浼?");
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void checkJoinInsurance(Long aac001) throws AppException {
/* 100 */     String str = (new PersonnelInsuranceBS()).get_EndowmentInsurance(aac001);
/* 101 */     if (str != null) {
/* 102 */       if (str.equals("10"))
/* 103 */         throw new AppException("璇ヤ汉鍛樺凡鍙傚姞浼佷笟鍏昏€佷繚闄?浣嗚繕鏈€€浼戯紒"); 
/* 104 */       if (str.equals("11")) {
/* 105 */         throw new AppException("璇ヤ汉鍛樺凡鍙傚姞鏈哄叧鍏昏€佷繚闄?浣嗚繕鏈€€浼戯紒");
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
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public BenefitConfirmDTO calculateBenefit(Long aac001, String aic162, Long eae007) throws AppException {
/* 126 */     BenefitConfirmDTO benefitConfirmDTO = new BenefitConfirmDTO();
/* 127 */     benefitConfirmDTO.setAac001(aac001);
/* 128 */     benefitConfirmDTO.setEae007(eae007);
/* 129 */     benefitConfirmDTO.setAic162(aic162);
/*     */     
/* 131 */     BenefitConfirmBS benefitConfirmBS = new BenefitConfirmBS();
/* 132 */     return benefitConfirmBS.calculateBenefit(benefitConfirmDTO);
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
/*     */   public void save(LandLessBenefitConfirmFormDTO benefitConfirmFormDTO) throws AppException {
/* 149 */     Long aaz002 = BusinessLogBS.initializeBusLog("T10001", "2");
/*     */     
/* 151 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "IC09");
/*     */     
/* 153 */     BenefitConfirmSaveDTO saveDTO = new BenefitConfirmSaveDTO();
/*     */ 
/*     */     
/* 156 */     SysCal syscal = new SysCal();
/*     */     
/* 158 */     saveDTO.setAaz308(aaz308);
/* 159 */     saveDTO.setAaz002(aaz002);
/* 160 */     saveDTO.setAae002(syscal.getPyym());
/* 161 */     saveDTO.setAac001(benefitConfirmFormDTO.getAac001());
/*     */ 
/*     */     
/* 164 */     PersonnelInsuranceDTO personelDto = (new PersonnelInsuranceBS())
/* 165 */       .getPersonnelInsuranceOne(benefitConfirmFormDTO.getAac001().longValue(), "13");
/*     */     
/* 167 */     saveDTO.setAae199(personelDto.getAaz001());
/* 168 */     saveDTO.setAaz159(personelDto.getAaz159());
/* 169 */     saveDTO.setAae140("13");
/* 170 */     saveDTO.setAic161("20");
/* 171 */     saveDTO.setAic162(DateUtil.parseDate(benefitConfirmFormDTO.getAic162()));
/* 172 */     saveDTO.setEie001("0");
/* 173 */     saveDTO.setEie002("0");
/* 174 */     saveDTO.setEae032("0");
/* 175 */     saveDTO.setEae033("0");
/* 176 */     saveDTO.setEae007(benefitConfirmFormDTO.getEae007());
/* 177 */     saveDTO.setAkc021("41");
/* 178 */     saveDTO.setAae200(new Long(0L));
/* 179 */     saveDTO.setAae201(new Long(0L));
/* 180 */     saveDTO.setEae027(new Long(0L));
/* 181 */     saveDTO.setAaa154("000");
/* 182 */     saveDTO.setAaa152("00");
/* 183 */     saveDTO.setAac022(new Long(0L));
/* 184 */     saveDTO.setAae203(new Long(0L));
/* 185 */     saveDTO.setAac019("0");
/* 186 */     saveDTO.setEac065(new Long(0L));
/* 187 */     saveDTO.setAae204(new Long(0L));
/* 188 */     saveDTO.setEkc002(new Long(0L));
/* 189 */     saveDTO.setAic164(new Double(0.0D));
/* 190 */     saveDTO.setAic165(benefitConfirmFormDTO.getAic165());
/* 191 */     saveDTO.setEic009(benefitConfirmFormDTO.getEic009());
/* 192 */     saveDTO.setAic166(Double.valueOf(Arith.round(Arith.div(benefitConfirmFormDTO.getElc002().doubleValue(), benefitConfirmFormDTO.getEic009().doubleValue()), 4)));
/* 193 */     saveDTO.setAic167(new Double(1.0D));
/* 194 */     saveDTO.setEac048("0");
/* 195 */     saveDTO.setEae028("0");
/* 196 */     saveDTO.setEae035("0");
/* 197 */     saveDTO.setEac062(benefitConfirmFormDTO.getEac062());
/* 198 */     saveDTO.setEac063(benefitConfirmFormDTO.getEac063());
/* 199 */     saveDTO.setAae013(benefitConfirmFormDTO.getAae013());
/*     */     
/* 201 */     saveDTO.setAae145(benefitConfirmFormDTO.getAae145());
/* 202 */     saveDTO.setAae008(benefitConfirmFormDTO.getAae008());
/* 203 */     saveDTO.setAae010(benefitConfirmFormDTO.getAae010());
/* 204 */     saveDTO.setEaz049(benefitConfirmFormDTO.getEaz049());
/* 205 */     saveDTO.setAae009(benefitConfirmFormDTO.getAae009());
/* 206 */     saveDTO.setEac014(benefitConfirmFormDTO.getEac014());
/* 207 */     saveDTO.setEac015(benefitConfirmFormDTO.getEac015());
/* 208 */     saveDTO.setEac016(benefitConfirmFormDTO.getEac016());
/* 209 */     saveDTO.setEae021(benefitConfirmFormDTO.getEae021());
/* 210 */     saveDTO.setAae133(benefitConfirmFormDTO.getAae133());
/* 211 */     saveDTO.setAae136(benefitConfirmFormDTO.getAae136());
/*     */ 
/*     */     
/* 214 */     BenefitConfirmBS benefitConfirmBS = new BenefitConfirmBS();
/* 215 */     benefitConfirmBS.setBenefitConfirmSaveDTO(saveDTO);
/*     */ 
/*     */ 
/*     */     
/* 219 */     List<BenefitConfirmItemDTO> items = new ArrayList<BenefitConfirmItemDTO>();
/*     */     
/* 221 */     BenefitConfirmItemDTO dto = new BenefitConfirmItemDTO();
/* 222 */     dto.setAaz308(aaz308);
/* 223 */     dto.setAaa036("130001");
/* 224 */     dto.setAae019(benefitConfirmFormDTO.getElc001());
/* 225 */     items.add(dto);
/*     */     
/* 227 */     dto = new BenefitConfirmItemDTO();
/* 228 */     dto.setAaz308(aaz308);
/* 229 */     dto.setAaa036("130002");
/* 230 */     dto.setAae019(benefitConfirmFormDTO.getElc002());
/* 231 */     items.add(dto);
/*     */ 
/*     */     
/* 234 */     benefitConfirmBS.setItems(items);
/*     */     
/* 236 */     benefitConfirmBS.save();
/*     */ 
/*     */     
/* 239 */     long one_benefit_aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "ACD1").longValue();
/*     */     
/* 241 */     OnceBenefitEventBS onceBenefitEventBS = new OnceBenefitEventBS();
/*     */ 
/*     */     
/* 244 */     OnceBenefitDTO onceBenefitDTO = new OnceBenefitDTO();
/* 245 */     BeanUtil.propertyCopy(saveDTO, onceBenefitDTO);
/* 246 */     onceBenefitDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 247 */     onceBenefitDTO.setEae003("13");
/* 248 */     onceBenefitDTO.setAaz001(saveDTO.getAae199());
/* 249 */     onceBenefitDTO.setEac046(benefitConfirmFormDTO.getEac063());
/* 250 */     onceBenefitEventBS.setOnceBenefitDTO(onceBenefitDTO);
/*     */ 
/*     */     
/* 253 */     List<OnceBenefitItemDTO> onceBenefitList = new ArrayList<OnceBenefitItemDTO>();
/*     */     
/* 255 */     OnceBenefitItemDTO onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 256 */     onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 257 */     onceBenefitItemDTO.setAaa036("130001");
/* 258 */     onceBenefitItemDTO.setAae019(benefitConfirmFormDTO.getElc001());
/* 259 */     onceBenefitItemDTO.setAae041(benefitConfirmFormDTO.getEae007());
/* 260 */     onceBenefitItemDTO.setAae042(null);
/* 261 */     onceBenefitItemDTO.setEac062(benefitConfirmFormDTO.getEac062());
/* 262 */     onceBenefitItemDTO.setEac063(Double.valueOf(Arith.round(Arith.mul(benefitConfirmFormDTO.getElc001().doubleValue(), benefitConfirmFormDTO.getEac062().longValue()), 2)));
/* 263 */     onceBenefitList.add(onceBenefitItemDTO);
/*     */     
/* 265 */     onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 266 */     onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 267 */     onceBenefitItemDTO.setAaa036("130002");
/* 268 */     onceBenefitItemDTO.setAae019(benefitConfirmFormDTO.getElc002());
/* 269 */     onceBenefitItemDTO.setAae041(benefitConfirmFormDTO.getEae007());
/* 270 */     onceBenefitItemDTO.setAae042(null);
/* 271 */     onceBenefitItemDTO.setEac062(benefitConfirmFormDTO.getEac062());
/* 272 */     onceBenefitItemDTO.setEac063(Double.valueOf(Arith.round(Arith.mul(benefitConfirmFormDTO.getElc002().doubleValue(), benefitConfirmFormDTO.getEac062().longValue()), 2)));
/* 273 */     onceBenefitList.add(onceBenefitItemDTO);
/*     */     
/* 275 */     onceBenefitEventBS.setItems(onceBenefitList);
/*     */ 
/*     */     
/* 278 */     onceBenefitEventBS.save();
/*     */     
/* 280 */     AuditManager.addAudit(aaz002);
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
/* 294 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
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
/* 306 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\landlessmgmt\benefitconfirm\BenefitConfirmVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
