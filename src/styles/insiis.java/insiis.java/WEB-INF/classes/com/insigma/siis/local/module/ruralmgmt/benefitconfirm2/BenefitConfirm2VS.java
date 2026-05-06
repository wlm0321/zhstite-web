/*     */ package WEB.com.insigma.siis.local.module.ruralmgmt.benefitconfirm2;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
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
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac82;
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
/*     */ import com.insigma.siis.local.module.ruralmgmt.benefitconfirm2.RuralBenefitConfirmForm2DTO;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.insigma.siis.local.util.KeyAndValueDTO;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Date;
/*     */ import java.util.List;
/*     */ import net.sf.json.JSONArray;
/*     */ import net.sf.json.JSONObject;
/*     */ import org.hibernate.Query;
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
/*     */ public class BenefitConfirm2VS
/*     */   extends VSSupport
/*     */ {
/*     */   public BenefitConfirmDTO basicVerify(Long aac001, Long aac006, String aac004) throws AppException {
/*  58 */     BenefitConfirmDTO dto = new BenefitConfirmDTO();
/*     */     
/*  60 */     PeopleInsuranceDTO personelDto = (new PersonnelCollectBS()).getPersonInsureInfoByStatus(aac001, "14");
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  65 */     BenefitConfirmBS benefitConfirmBS = new BenefitConfirmBS();
/*     */     
/*  67 */     benefitConfirmBS.checkIsRetire(aac001);
/*  68 */     Long eae007s = null;
/*  69 */     eae007s = benefitConfirmBS.findac60(aac001);
/*  70 */     dto.setEae007s(eae007s);
/*  71 */     Long today = Long.valueOf(Long.parseLong(DateUtil.formatDate(HBUtil.getSysdate()).replaceAll("-", "")) / 100L);
/*  72 */     Long retire = Long.valueOf(aac006.longValue() / 100L);
/*  73 */     retire = Long.valueOf(retire.longValue() + 6000L);
/*     */ 
/*     */     
/*  76 */     if (retire.intValue() > today.intValue()) {
/*  77 */       throw new AppException("璇ヤ汉鍛樿" + retire.toString().substring(0, 4) + "骞? + retire.toString().substring(4, 6) + "鏈堟墠鍒伴€€浼戝勾榫?");
/*     */     }
/*     */ 
/*     */     
/*  81 */     dto.setAic162(DateUtil.numDateToStr(Long.valueOf(aac006.longValue() + 600000L)));
/*     */ 
/*     */     
/*  84 */     Long eae007 = new Long(DateUtil.addMonths(Integer.parseInt(dto.getAic162().replaceAll("-", "").substring(0, 6)), 1));
/*  85 */     dto.setEae007(eae007);
/*     */ 
/*     */     
/*  88 */     dto.setAaz159(personelDto.getAaz159());
/*     */ 
/*     */     
/*  91 */     CompanyInfoDTO companyInfoDTO = new CompanyInfoDTO();
/*  92 */     companyInfoDTO.setAaz001(((Ac20ac25)personelDto.getAc20List().get(0)).getAaz001());
/*  93 */     InjuryRegEventBS injuryRegEventBS = new InjuryRegEventBS();
/*  94 */     companyInfoDTO = injuryRegEventBS.findCompanyCode(companyInfoDTO);
/*     */     
/*  96 */     dto.setAab001(companyInfoDTO.getAab001());
/*  97 */     dto.setAab004(companyInfoDTO.getAab004());
/*     */ 
/*     */     
/* 100 */     BenefitConfirmDTO dto1 = new BenefitConfirmDTO();
/* 101 */     dto1 = benefitConfirmBS.foundmessage(aac001);
/*     */     
/* 103 */     String enc110 = dto1.getEnc110();
/* 104 */     if (enc110 == null || enc110.equals("")) {
/* 105 */       enc110 = benefitConfirmBS.findEnc110(aac001);
/*     */     }
/* 107 */     dto.setEnc110(enc110);
/*     */ 
/*     */     
/* 110 */     KeyAndValueDTO<String, String> bankDTO = benefitConfirmBS.findbank(aac001);
/* 111 */     dto.setAae008((String)bankDTO.getKey());
/* 112 */     dto.setAae010((String)bankDTO.getValue());
/*     */     
/* 114 */     return dto;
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
/*     */   public BenefitConfirmDTO calculateBenefit(Long aac001, String aic162, Long eae007, Long eae007s, Long aac006) throws AppException {
/* 129 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/* 131 */     BenefitConfirmDTO benefitConfirmDTO = new BenefitConfirmDTO();
/* 132 */     benefitConfirmDTO.setAac001(aac001);
/* 133 */     benefitConfirmDTO.setEae007(eae007);
/* 134 */     benefitConfirmDTO.setAic162(aic162);
/* 135 */     benefitConfirmDTO.setEae007s(eae007s);
/* 136 */     benefitConfirmDTO.setAac006(aac006);
/*     */     
/* 138 */     BenefitConfirmBS benefitConfirmBS = new BenefitConfirmBS();
/* 139 */     BenefitConfirmDTO dto = benefitConfirmBS.calculateBenefit(benefitConfirmDTO);
/*     */ 
/*     */     
/* 142 */     Double eac0632 = Double.valueOf(0.0D);
/* 143 */     Query queryAc82 = sess.createQuery("from Ac82 a where a.eae003='14' and a.eae014='1' and a.aac001=:aac001");
/* 144 */     queryAc82.setLong("aac001", aac001.longValue());
/* 145 */     List<Ac82> ac82List = queryAc82.list();
/* 146 */     if (ac82List.size() > 0) {
/* 147 */       for (int i = 0; i < ac82List.size(); i++) {
/* 148 */         eac0632 = Double.valueOf(eac0632.doubleValue() + ((Ac82)ac82List.get(0)).getEac046().doubleValue());
/*     */       }
/*     */     }
/* 151 */     dto.setEac0632(eac0632);
/*     */     
/* 153 */     return dto;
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
/*     */   public void save(RuralBenefitConfirmForm2DTO benefitConfirmFormDTO) throws AppException {
/* 167 */     Long aaz002 = BusinessLogBS.initializeBusLog("T30001", "2");
/*     */     
/* 169 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "ICN3");
/*     */     
/* 171 */     Long now_time = (new SysCal()).getPyym();
/* 172 */     Acn0 acn0 = new Acn0();
/* 173 */     acn0.setAac001(benefitConfirmFormDTO.getAac001());
/* 174 */     acn0.setAae058(Double.valueOf(0.0D));
/* 175 */     acn0.setEae046(new Date());
/* 176 */     acn0.setErz002(benefitConfirmFormDTO.getErz002());
/* 177 */     acn0.setErz001("5");
/* 178 */     acn0.setErz003(Long.valueOf(Long.parseLong(DateFactory.nowDate("yyyyMMdd"))));
/* 179 */     HBUtil.getHBSession().saveOrUpdate(acn0);
/* 180 */     List<ListDTO> list = new ArrayList<ListDTO>();
/* 181 */     JSONArray jList = JSONArray.fromObject(benefitConfirmFormDTO.getListData());
/*     */     
/* 183 */     for (int i = 0; i < jList.size(); i++) {
/* 184 */       JSONObject jo = jList.getJSONObject(i);
/* 185 */       ListDTO listDTO = new ListDTO();
/* 186 */       listDTO.setAaz308(aaz308);
/* 187 */       listDTO.setAac001(benefitConfirmFormDTO.getAac001());
/* 188 */       if (jo.containsKey("aae058")) {
/* 189 */         listDTO.setAae058(Double.valueOf(jo.getDouble("aae058")));
/*     */       }
/* 191 */       if (jo.containsKey("eae046")) {
/* 192 */         listDTO.setEae046(jo.getString("eae046"));
/*     */       }
/* 194 */       if (jo.containsKey("eac046")) {
/* 195 */         listDTO.setEac046(Double.valueOf(jo.getDouble("eac046")));
/*     */       }
/* 197 */       list.add(listDTO);
/*     */     } 
/*     */ 
/*     */     
/* 201 */     BenefitConfirmSaveDTO saveDTO = new BenefitConfirmSaveDTO();
/*     */ 
/*     */     
/* 204 */     SysCal syscal = new SysCal();
/*     */     
/* 206 */     saveDTO.setAaz308(aaz308);
/* 207 */     saveDTO.setAaz002(aaz002);
/* 208 */     saveDTO.setAae002(syscal.getPyym());
/* 209 */     saveDTO.setAac001(benefitConfirmFormDTO.getAac001());
/*     */ 
/*     */     
/* 212 */     PersonnelInsuranceDTO personelDto = (new PersonnelInsuranceBS())
/* 213 */       .getPersonnelInsuranceOne(benefitConfirmFormDTO.getAac001().longValue(), "14");
/*     */     
/* 215 */     saveDTO.setAae199(personelDto.getAaz001());
/* 216 */     saveDTO.setAaz159(personelDto.getAaz159());
/* 217 */     saveDTO.setAae140("14");
/* 218 */     saveDTO.setAic162(DateUtil.parseDate(benefitConfirmFormDTO.getAic162()));
/* 219 */     BeanUtil.propertyCopy(benefitConfirmFormDTO, saveDTO);
/*     */ 
/*     */     
/* 222 */     BenefitConfirmBS benefitConfirmBS = new BenefitConfirmBS();
/* 223 */     benefitConfirmBS.setBenefitConfirmSaveDTO(saveDTO);
/*     */ 
/*     */     
/* 226 */     List<BenefitConfirmItemDTO> items = new ArrayList<BenefitConfirmItemDTO>();
/*     */     
/* 228 */     BenefitConfirmItemDTO dto = new BenefitConfirmItemDTO();
/* 229 */     dto.setAaz308(aaz308);
/* 230 */     dto.setAaa036("140001");
/* 231 */     dto.setAae019(benefitConfirmFormDTO.getEic009());
/* 232 */     items.add(dto);
/*     */ 
/*     */     
/* 235 */     benefitConfirmBS.setItems(items);
/* 236 */     benefitConfirmBS.setList1(list);
/*     */     
/* 238 */     benefitConfirmBS.save();
/*     */     
/* 240 */     if (benefitConfirmFormDTO.getEac062().longValue() > 0L) {
/*     */ 
/*     */       
/* 243 */       long one_benefit_aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "ACD1").longValue();
/*     */       
/* 245 */       OnceBenefitEventBS onceBenefitEventBS = new OnceBenefitEventBS();
/*     */ 
/*     */       
/* 248 */       OnceBenefitDTO onceBenefitDTO = new OnceBenefitDTO();
/* 249 */       BeanUtil.propertyCopy(saveDTO, onceBenefitDTO);
/* 250 */       onceBenefitDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 251 */       onceBenefitDTO.setEae003("14");
/* 252 */       onceBenefitDTO.setAaz001(saveDTO.getAae199());
/* 253 */       onceBenefitDTO.setEac046(benefitConfirmFormDTO.getEac063());
/* 254 */       onceBenefitEventBS.setOnceBenefitDTO(onceBenefitDTO);
/*     */ 
/*     */       
/* 257 */       List<OnceBenefitItemDTO> onceBenefitList = new ArrayList<OnceBenefitItemDTO>();
/* 258 */       if (benefitConfirmFormDTO.getFlag().equals("1")) {
/*     */         
/* 260 */         OnceBenefitItemDTO onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 261 */         onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 262 */         onceBenefitItemDTO.setAaa036("140003");
/* 263 */         onceBenefitItemDTO.setAae019(Double.valueOf(benefitConfirmFormDTO.getEic009().doubleValue() * -1.0D));
/* 264 */         onceBenefitItemDTO.setAae041(benefitConfirmFormDTO.getEae007s());
/* 265 */         onceBenefitItemDTO.setAae042(new Long(200912L));
/* 266 */         onceBenefitItemDTO.setEac062(new Long(DateUtil.monthsBetween(benefitConfirmFormDTO.getEae007().intValue(), benefitConfirmFormDTO.getEae007s().intValue())));
/* 267 */         onceBenefitItemDTO.setEac063(Double.valueOf((new Long(DateUtil.monthsBetween(benefitConfirmFormDTO.getEae007().intValue(), benefitConfirmFormDTO.getEae007s().intValue()))).longValue() * benefitConfirmFormDTO.getEic009().doubleValue() * -1.0D));
/* 268 */         onceBenefitList.add(onceBenefitItemDTO);
/*     */         
/* 270 */         OnceBenefitItemDTO onceBenefitItemDTO1 = new OnceBenefitItemDTO();
/* 271 */         onceBenefitItemDTO1.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 272 */         onceBenefitItemDTO1.setAaa036("140001");
/* 273 */         onceBenefitItemDTO1.setAae019(benefitConfirmFormDTO.getEic009());
/* 274 */         onceBenefitItemDTO1.setAae041(benefitConfirmFormDTO.getEae007());
/* 275 */         onceBenefitItemDTO1.setAae042(null);
/* 276 */         onceBenefitItemDTO1.setEac062(new Long(DateUtil.monthsBetween(benefitConfirmFormDTO.getEae007().intValue(), now_time.intValue())));
/* 277 */         onceBenefitItemDTO1.setEac063(Double.valueOf((new Long(DateUtil.monthsBetween(benefitConfirmFormDTO.getEae007().intValue(), now_time.intValue()))).longValue() * benefitConfirmFormDTO.getEic009().doubleValue()));
/*     */         
/* 279 */         onceBenefitList.add(onceBenefitItemDTO1);
/*     */       
/*     */       }
/*     */       else {
/*     */         
/* 284 */         OnceBenefitItemDTO onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 285 */         onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 286 */         onceBenefitItemDTO.setAaa036("140001");
/* 287 */         onceBenefitItemDTO.setAae019(benefitConfirmFormDTO.getEic009());
/* 288 */         onceBenefitItemDTO.setAae041(benefitConfirmFormDTO.getEae007());
/* 289 */         onceBenefitItemDTO.setAae042(null);
/* 290 */         onceBenefitItemDTO.setEac062(benefitConfirmFormDTO.getEac062());
/* 291 */         onceBenefitItemDTO.setEac063(benefitConfirmFormDTO.getEac063());
/* 292 */         onceBenefitList.add(onceBenefitItemDTO);
/*     */       } 
/*     */ 
/*     */       
/* 296 */       onceBenefitEventBS.setItems(onceBenefitList);
/*     */ 
/*     */       
/* 299 */       onceBenefitEventBS.save();
/*     */     } 
/*     */ 
/*     */     
/* 303 */     AuditManager.addAudit(aaz002);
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
/* 316 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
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
/* 328 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\ruralmgmt\benefitconfirm2\BenefitConfirm2VS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
