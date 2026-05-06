/*     */ package WEB.com.insigma.siis.local.module.ruralmgmt.benefitconfirm;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PeopleInsuranceDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonnelInsuranceBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonnelInsuranceDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20ac25;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitConfirmItemDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitEventBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitItemDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.PersonnelCollectBS;
/*     */ import com.insigma.siis.local.business.injury.bs.CompanyInfoDTO;
/*     */ import com.insigma.siis.local.business.injury.bs.InjuryRegEventBS;
/*     */ import com.insigma.siis.local.business.ruralmgmt.bs.BenefitConfirmBS;
/*     */ import com.insigma.siis.local.business.ruralmgmt.bs.BenefitConfirmDTO;
/*     */ import com.insigma.siis.local.business.ruralmgmt.bs.BenefitConfirmSaveDTO;
/*     */ import com.insigma.siis.local.business.ruralmgmt.entity.Acn0;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.bs.ListDTO;
/*     */ import com.insigma.siis.local.business.transfer.util.DateFactory;
/*     */ import com.insigma.siis.local.common.BankAccount.BankAccountDTO;
/*     */ import com.insigma.siis.local.common.BankAccount.BankAccountPublic;
/*     */ import com.insigma.siis.local.module.ruralmgmt.benefitconfirm.RuralBenefitConfirmFormDTO;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.insigma.siis.local.util.KeyAndValueDTO;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Date;
/*     */ import java.util.List;
/*     */ import net.sf.json.JSONArray;
/*     */ import net.sf.json.JSONObject;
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
/*  57 */     BenefitConfirmDTO dto = new BenefitConfirmDTO();
/*     */     
/*  59 */     PeopleInsuranceDTO personelDto = (new PersonnelCollectBS()).getPersonInsureInfoByStatus(aac001, "14");
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  64 */     BenefitConfirmBS benefitConfirmBS = new BenefitConfirmBS();
/*     */     
/*  66 */     benefitConfirmBS.checkIsRetire(aac001);
/*  67 */     Long eae007s = null;
/*  68 */     eae007s = benefitConfirmBS.findac60(aac001);
/*  69 */     dto.setEae007s(eae007s);
/*  70 */     Long today = Long.valueOf(Long.parseLong(DateUtil.formatDate(HBUtil.getSysdate()).replaceAll("-", "")) / 100L);
/*  71 */     Long retire = Long.valueOf(aac006.longValue() / 100L);
/*  72 */     retire = Long.valueOf(retire.longValue() + 6000L);
/*     */ 
/*     */     
/*  75 */     if (retire.intValue() > today.intValue()) {
/*  76 */       throw new AppException("璇ヤ汉鍛樿" + retire.toString().substring(0, 4) + "骞? + retire.toString().substring(4, 6) + "鏈堟墠鍒伴€€浼戝勾榫?");
/*     */     }
/*     */ 
/*     */     
/*  80 */     dto.setAic162(DateUtil.numDateToStr(Long.valueOf(aac006.longValue() + 600000L)));
/*     */ 
/*     */     
/*  83 */     Long eae007 = new Long(DateUtil.addMonths(Integer.parseInt(dto.getAic162().replaceAll("-", "").substring(0, 6)), 1));
/*  84 */     dto.setEae007(eae007);
/*     */ 
/*     */     
/*  87 */     dto.setAaz159(personelDto.getAaz159());
/*     */ 
/*     */     
/*  90 */     CompanyInfoDTO companyInfoDTO = new CompanyInfoDTO();
/*  91 */     companyInfoDTO.setAaz001(((Ac20ac25)personelDto.getAc20List().get(0)).getAaz001());
/*  92 */     InjuryRegEventBS injuryRegEventBS = new InjuryRegEventBS();
/*  93 */     companyInfoDTO = injuryRegEventBS.findCompanyCode(companyInfoDTO);
/*     */     
/*  95 */     dto.setAab001(companyInfoDTO.getAab001());
/*  96 */     dto.setAab004(companyInfoDTO.getAab004());
/*     */ 
/*     */     
/*  99 */     BenefitConfirmDTO dto1 = new BenefitConfirmDTO();
/* 100 */     dto1 = benefitConfirmBS.foundmessage(aac001);
/*     */     
/* 102 */     String enc110 = dto1.getEnc110();
/* 103 */     if (enc110 == null || enc110.equals("")) {
/* 104 */       enc110 = benefitConfirmBS.findEnc110(aac001);
/*     */     }
/* 106 */     dto.setEnc110(enc110);
/*     */ 
/*     */     
/* 109 */     KeyAndValueDTO<String, String> bankDTO = benefitConfirmBS.findbank(aac001);
/* 110 */     dto.setAae008((String)bankDTO.getKey());
/* 111 */     dto.setAae010((String)bankDTO.getValue());
/*     */     
/* 113 */     return dto;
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
/*     */   public BenefitConfirmDTO calculateBenefit(Long aac001, String aic162, Long eae007, Long eae007s, Long aac006) throws AppException {
/* 129 */     BenefitConfirmDTO benefitConfirmDTO = new BenefitConfirmDTO();
/* 130 */     benefitConfirmDTO.setAac001(aac001);
/* 131 */     benefitConfirmDTO.setEae007(eae007);
/* 132 */     benefitConfirmDTO.setAic162(aic162);
/* 133 */     benefitConfirmDTO.setEae007s(eae007s);
/* 134 */     benefitConfirmDTO.setAac006(aac006);
/* 135 */     BenefitConfirmBS benefitConfirmBS = new BenefitConfirmBS();
/* 136 */     return benefitConfirmBS.calculateBenefit(benefitConfirmDTO);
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
/*     */   public void save(RuralBenefitConfirmFormDTO benefitConfirmFormDTO) throws AppException {
/* 150 */     Long aaz002 = BusinessLogBS.initializeBusLog("T30001", "2");
/*     */     
/* 152 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "ICN3");
/*     */     
/* 154 */     Long now_time = (new SysCal()).getPyym();
/* 155 */     List<ListDTO> list = new ArrayList<ListDTO>();
/* 156 */     JSONArray jList = JSONArray.fromObject(benefitConfirmFormDTO.getListData());
/*     */     
/* 158 */     for (int i = 0; i < jList.size(); i++) {
/* 159 */       JSONObject jo = jList.getJSONObject(i);
/* 160 */       ListDTO listDTO = new ListDTO();
/* 161 */       listDTO.setAaz308(aaz308);
/* 162 */       listDTO.setAac001(benefitConfirmFormDTO.getAac001());
/* 163 */       if (jo.containsKey("aae058")) {
/* 164 */         listDTO.setAae058(Double.valueOf(jo.getDouble("aae058")));
/*     */       }
/* 166 */       if (jo.containsKey("eae046")) {
/* 167 */         listDTO.setEae046(jo.getString("eae046"));
/*     */       }
/* 169 */       if (jo.containsKey("eac046")) {
/* 170 */         listDTO.setEac046(Double.valueOf(jo.getDouble("eac046")));
/*     */       }
/* 172 */       list.add(listDTO);
/*     */     } 
/*     */     
/* 175 */     Acn0 acn0 = new Acn0();
/* 176 */     acn0.setAac001(benefitConfirmFormDTO.getAac001());
/* 177 */     acn0.setAae058(Double.valueOf(0.0D));
/* 178 */     acn0.setEae046(new Date());
/*     */     
/* 180 */     acn0.setErz002(benefitConfirmFormDTO.getErz002());
/* 181 */     acn0.setErz001("5");
/* 182 */     acn0.setErz003(Long.valueOf(Long.parseLong(DateFactory.nowDate("yyyyMMdd"))));
/* 183 */     HBUtil.getHBSession().saveOrUpdate(acn0);
/* 184 */     BenefitConfirmSaveDTO saveDTO = new BenefitConfirmSaveDTO();
/*     */ 
/*     */     
/* 187 */     SysCal syscal = new SysCal();
/*     */     
/* 189 */     saveDTO.setAaz308(aaz308);
/* 190 */     saveDTO.setAaz002(aaz002);
/* 191 */     saveDTO.setAae002(syscal.getPyym());
/* 192 */     saveDTO.setAac001(benefitConfirmFormDTO.getAac001());
/*     */ 
/*     */     
/* 195 */     PersonnelInsuranceDTO personelDto = (new PersonnelInsuranceBS())
/* 196 */       .getPersonnelInsuranceOne(benefitConfirmFormDTO.getAac001().longValue(), "14");
/*     */     
/* 198 */     saveDTO.setAae199(personelDto.getAaz001());
/* 199 */     saveDTO.setAaz159(personelDto.getAaz159());
/* 200 */     saveDTO.setAae140("14");
/* 201 */     saveDTO.setAic162(DateUtil.parseDate(benefitConfirmFormDTO.getAic162()));
/* 202 */     BeanUtil.propertyCopy(benefitConfirmFormDTO, saveDTO);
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
/* 213 */     dto.setAaa036("140001");
/* 214 */     dto.setAae019(benefitConfirmFormDTO.getEic009());
/* 215 */     items.add(dto);
/*     */ 
/*     */     
/* 218 */     benefitConfirmBS.setItems(items);
/* 219 */     benefitConfirmBS.setList1(list);
/*     */     
/* 221 */     benefitConfirmBS.save();
/*     */     
/* 223 */     if (benefitConfirmFormDTO.getEac062().longValue() > 0L) {
/*     */ 
/*     */       
/* 226 */       long one_benefit_aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "ACD1").longValue();
/*     */       
/* 228 */       OnceBenefitEventBS onceBenefitEventBS = new OnceBenefitEventBS();
/*     */ 
/*     */       
/* 231 */       OnceBenefitDTO onceBenefitDTO = new OnceBenefitDTO();
/* 232 */       BeanUtil.propertyCopy(saveDTO, onceBenefitDTO);
/* 233 */       onceBenefitDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 234 */       onceBenefitDTO.setEae003("14");
/* 235 */       onceBenefitDTO.setAaz001(saveDTO.getAae199());
/* 236 */       onceBenefitDTO.setEac046(benefitConfirmFormDTO.getEac063());
/* 237 */       onceBenefitEventBS.setOnceBenefitDTO(onceBenefitDTO);
/*     */ 
/*     */       
/* 240 */       List<OnceBenefitItemDTO> onceBenefitList = new ArrayList<OnceBenefitItemDTO>();
/* 241 */       if (benefitConfirmFormDTO.getFlag().equals("1")) {
/*     */         
/* 243 */         OnceBenefitItemDTO onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 244 */         onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 245 */         onceBenefitItemDTO.setAaa036("140003");
/* 246 */         onceBenefitItemDTO.setAae019(Double.valueOf(benefitConfirmFormDTO.getEic009().doubleValue() * -1.0D));
/* 247 */         onceBenefitItemDTO.setAae041(benefitConfirmFormDTO.getEae007s());
/* 248 */         onceBenefitItemDTO.setAae042(new Long(200912L));
/* 249 */         onceBenefitItemDTO.setEac062(new Long(DateUtil.monthsBetween(benefitConfirmFormDTO.getEae007().intValue(), benefitConfirmFormDTO.getEae007s().intValue())));
/* 250 */         onceBenefitItemDTO.setEac063(Double.valueOf((new Long(DateUtil.monthsBetween(benefitConfirmFormDTO.getEae007().intValue(), benefitConfirmFormDTO.getEae007s().intValue()))).longValue() * benefitConfirmFormDTO.getEic009().doubleValue() * -1.0D));
/* 251 */         onceBenefitList.add(onceBenefitItemDTO);
/*     */         
/* 253 */         OnceBenefitItemDTO onceBenefitItemDTO1 = new OnceBenefitItemDTO();
/* 254 */         onceBenefitItemDTO1.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 255 */         onceBenefitItemDTO1.setAaa036("140001");
/* 256 */         onceBenefitItemDTO1.setAae019(benefitConfirmFormDTO.getEic009());
/* 257 */         onceBenefitItemDTO1.setAae041(benefitConfirmFormDTO.getEae007());
/* 258 */         onceBenefitItemDTO1.setAae042(null);
/* 259 */         onceBenefitItemDTO1.setEac062(new Long(DateUtil.monthsBetween(benefitConfirmFormDTO.getEae007().intValue(), now_time.intValue())));
/* 260 */         onceBenefitItemDTO1.setEac063(Double.valueOf((new Long(DateUtil.monthsBetween(benefitConfirmFormDTO.getEae007().intValue(), now_time.intValue()))).longValue() * benefitConfirmFormDTO.getEic009().doubleValue()));
/*     */         
/* 262 */         onceBenefitList.add(onceBenefitItemDTO1);
/*     */       
/*     */       }
/*     */       else {
/*     */         
/* 267 */         OnceBenefitItemDTO onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 268 */         onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 269 */         onceBenefitItemDTO.setAaa036("140001");
/* 270 */         onceBenefitItemDTO.setAae019(benefitConfirmFormDTO.getEic009());
/* 271 */         onceBenefitItemDTO.setAae041(benefitConfirmFormDTO.getEae007());
/* 272 */         onceBenefitItemDTO.setAae042(null);
/* 273 */         onceBenefitItemDTO.setEac062(benefitConfirmFormDTO.getEac062());
/* 274 */         onceBenefitItemDTO.setEac063(benefitConfirmFormDTO.getEac063());
/* 275 */         onceBenefitList.add(onceBenefitItemDTO);
/*     */       } 
/*     */ 
/*     */       
/* 279 */       onceBenefitEventBS.setItems(onceBenefitList);
/*     */ 
/*     */       
/* 282 */       onceBenefitEventBS.save();
/*     */     } 
/*     */ 
/*     */     
/* 286 */     AuditManager.addAudit(aaz002);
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
/* 299 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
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
/* 311 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public BankAccountDTO getReciAcc(String aae136) {
/* 319 */     return BankAccountPublic.getReciAcc(aae136);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\ruralmgmt\benefitconfirm\BenefitConfirmVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
