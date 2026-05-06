/*     */ package WEB.com.insigma.siis.local.module.unemploymentmgmt.benefitoutput;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.sys.print.PrintManager;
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
/*     */ import com.insigma.siis.local.business.common.bs.YearPolicyParaBS;
/*     */ import com.insigma.siis.local.business.unemployment.bs.BenefitOutputDTO;
/*     */ import com.insigma.siis.local.business.unemployment.bs.BenefitOutputEventBs;
/*     */ import com.insigma.siis.local.business.unemployment.bs.CalcBenefitOutputDTO;
/*     */ import com.insigma.siis.local.business.unemployment.bs.CalcUnemploymentBenefitOutDTO;
/*     */ import com.insigma.siis.local.business.unemployment.bs.TotalMonthsDTO;
/*     */ import com.insigma.siis.local.business.unemployment.bs.UnemploymentPayFeeDTO;
/*     */ import com.insigma.siis.local.business.unemployment.bs.UnemploymentRegEventBS;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import java.util.ArrayList;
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
/*     */ 
/*     */ 
/*     */ public class BenefitOutputVS
/*     */   extends VSSupport
/*     */ {
/*     */   public BenefitOutputDTO checkUnemploymentReg(Long aac001) throws AppException {
/*  52 */     BenefitOutputEventBs bs = new BenefitOutputEventBs();
/*  53 */     return bs.checkUnemploymentReg(aac001);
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
/*     */   public TotalMonthsDTO calcTotalMonths(Long aac001) throws AppException {
/*  69 */     return (new UnemploymentRegEventBS()).calcTotalMonth(aac001);
/*     */   }
/*     */ 
/*     */   
/*     */   public CalcUnemploymentBenefitOutDTO calcUnemploymentBenefit(Long aac001, Long ajc092, Long ajc059, Long ejc006, String eje002, String eje001, String eac071, Long ejc012) throws AppException {
/*  74 */     CalcUnemploymentBenefitOutDTO dto = new CalcUnemploymentBenefitOutDTO();
/*  75 */     dto = (new UnemploymentRegEventBS()).calcUnemploymentBenefit(aac001, ajc092, new Long(0L), ejc006, "0");
/*     */ 
/*     */     
/*  78 */     Double ajc151 = Double.valueOf((new YearPolicyParaBS()).getYearPolicyPara("12", new Long(DateUtil.getYM((new SysCal()).getSysdate()).intValue())));
/*  79 */     SysCal syscal = new SysCal();
/*  80 */     Long aae002 = Long.valueOf(DateUtil.getYM(syscal.getSysdate()).intValue());
/*  81 */     Double ajc076 = Double.valueOf(0.0D);
/*  82 */     if (aae002.longValue() > 201109L) {
/*  83 */       ajc076 = Double.valueOf((new YearPolicyParaBS()).getYearPolicyPara("13", new Long(DateUtil.getYM((new SysCal()).getSysdate()).intValue())));
/*  84 */     } else if (aae002.longValue() <= 201109L) {
/*  85 */       ajc076 = Double.valueOf(0.0D);
/*     */     } 
/*     */     
/*  88 */     if (eje001.equals("1")) {
/*  89 */       if (eac071.equals("2")) {
/*  90 */         dto.setEac046(Double.valueOf(Arith.mul((dto.getAjc097() + ejc012.longValue()), ajc151.doubleValue() + ajc076.doubleValue())));
/*     */       } else {
/*  92 */         dto.setEac046(Double.valueOf(Arith.mul((dto.getAjc097() + ejc012.longValue()), ajc151.doubleValue())));
/*     */       }
/*     */     
/*  95 */     } else if (eje001.equals("1.5")) {
/*  96 */       if (eac071.equals("2")) {
/*  97 */         dto.setEac046(Double.valueOf(Arith.mul((dto.getAjc097() + ejc012.longValue()), 1.5D * ajc151.doubleValue() + ajc076.doubleValue())));
/*     */       } else {
/*  99 */         dto.setEac046(Double.valueOf(Arith.mul((dto.getAjc097() + ejc012.longValue()), 1.5D * ajc151.doubleValue())));
/*     */       } 
/*     */     } 
/* 102 */     return dto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public CalcBenefitOutputDTO calcUnemploymentCheck(Long aac001, String eje001) throws AppException {
/* 113 */     BenefitOutputEventBs bs = new BenefitOutputEventBs();
/* 114 */     return bs.calcUnemploymentCheck(aac001, eje001);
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
/*     */   public Long save(BenefitOutputDTO benefitOutputDTO) throws AppException {
/* 127 */     String aaa121 = "J10008";
/* 128 */     String bus_Type = "2";
/* 129 */     String aaz309 = "JC22";
/* 130 */     BenefitOutputEventBs bs = new BenefitOutputEventBs();
/* 131 */     Long aaz002 = BusinessLogBS.initializeBusLog(aaa121, bus_Type);
/* 132 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, aaz309);
/* 133 */     PersonnelInsuranceDTO personelDto = (new PersonnelInsuranceBS())
/* 134 */       .getPersonnelInsuranceOneRecently(benefitOutputDTO.getAac001().longValue(), 
/* 135 */         "50");
/* 136 */     SysCal syscal = new SysCal();
/* 137 */     benefitOutputDTO.setAaz308(aaz308);
/* 138 */     benefitOutputDTO.setAaz002(aaz002);
/*     */     
/* 140 */     benefitOutputDTO.setAae002(new Long(DateUtil.getYM((new SysCal()).getSysdate()).intValue()));
/* 141 */     benefitOutputDTO.setAaz001(personelDto.getAaz001());
/* 142 */     benefitOutputDTO.setAaz159(personelDto.getAaz159());
/* 143 */     List<BenefitConfirmItemDTO> ac73ItemLst = new ArrayList<BenefitConfirmItemDTO>();
/* 144 */     BenefitConfirmItemDTO benefitConfirmItemDTO = new BenefitConfirmItemDTO();
/* 145 */     benefitConfirmItemDTO.setAaa036("500004");
/* 146 */     benefitConfirmItemDTO.setAae019(benefitOutputDTO.getEjc003());
/* 147 */     benefitConfirmItemDTO.setAaz308(aaz308);
/* 148 */     ac73ItemLst.add(benefitConfirmItemDTO);
/*     */ 
/*     */     
/* 151 */     List<UnemploymentPayFeeDTO> list = new ArrayList<UnemploymentPayFeeDTO>();
/* 152 */     String iaa2Jsonstr = benefitOutputDTO.getGridItemData();
/* 153 */     JSONArray jc21JsonArray = JSONArray.fromObject(iaa2Jsonstr);
/* 154 */     for (int i = 0; i < jc21JsonArray.size(); i++) {
/* 155 */       JSONObject jObj = jc21JsonArray.getJSONObject(i);
/* 156 */       UnemploymentPayFeeDTO unemploymentPayFeeDTO = new UnemploymentPayFeeDTO();
/* 157 */       unemploymentPayFeeDTO.setAae041(Long.valueOf(String.valueOf(jObj.getString("aae041").substring(0, 4)) + jObj.getString("aae041").substring(5, 7)));
/* 158 */       unemploymentPayFeeDTO.setAae042(Long.valueOf(String.valueOf(jObj.getString("aae042").substring(0, 4)) + jObj.getString("aae042").substring(5, 7)));
/* 159 */       unemploymentPayFeeDTO.setAaz001(Long.valueOf(jObj.getString("aaz001")));
/* 160 */       unemploymentPayFeeDTO.setAjc092(Long.valueOf(jObj.getString("ajc092")));
/* 161 */       unemploymentPayFeeDTO.setEjc006(Long.valueOf(jObj.getString("ejc006")));
/* 162 */       if (jObj.containsKey("ejc013")) {
/* 163 */         unemploymentPayFeeDTO.setEjc013(String.valueOf(jObj.getString("ejc013")));
/*     */       }
/* 165 */       list.add(unemploymentPayFeeDTO);
/*     */     } 
/*     */     
/* 168 */     bs.setList(list);
/*     */     
/* 170 */     bs.setAc73ItemLst(ac73ItemLst);
/* 171 */     bs.setbenefitOutputDTO(benefitOutputDTO);
/* 172 */     bs.save();
/*     */ 
/*     */ 
/*     */     
/* 176 */     List<OnceBenefitItemDTO> onceBenefitList = new ArrayList<OnceBenefitItemDTO>();
/*     */ 
/*     */     
/* 179 */     Long aaz308_once = BusinessLogBS.initializeBusEvent(aaz002, "ACD1");
/*     */     
/* 181 */     OnceBenefitItemDTO onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 182 */     onceBenefitItemDTO.setAaz308(aaz308_once);
/* 183 */     onceBenefitItemDTO.setAaa036("500004");
/* 184 */     onceBenefitItemDTO.setAae019(benefitOutputDTO.getEjc003());
/* 185 */     onceBenefitItemDTO.setAae041(new Long(DateUtil.getYM((new SysCal()).getSysdate()).intValue()));
/*     */     
/* 187 */     onceBenefitItemDTO.setAae042(new Long(DateUtil.getYM((new SysCal()).getSysdate()).intValue()));
/* 188 */     onceBenefitItemDTO.setEac062(new Long(1L));
/* 189 */     onceBenefitItemDTO.setEac063(benefitOutputDTO.getEjc003());
/* 190 */     onceBenefitList.add(onceBenefitItemDTO);
/*     */     
/* 192 */     OnceBenefitEventBS onceBenefitEventBS = new OnceBenefitEventBS();
/* 193 */     onceBenefitEventBS.setItems(onceBenefitList);
/*     */     
/* 195 */     OnceBenefitDTO onceBenefitDTO = new OnceBenefitDTO();
/* 196 */     BeanUtil.propertyCopy(benefitOutputDTO, onceBenefitDTO);
/* 197 */     onceBenefitDTO.setAaz308(aaz308_once);
/* 198 */     onceBenefitDTO.setEae003("50");
/* 199 */     onceBenefitDTO.setEac046(benefitOutputDTO.getEjc003());
/* 200 */     onceBenefitDTO.setAae145("0");
/* 201 */     onceBenefitDTO.setEaz049(benefitOutputDTO.getAac080());
/* 202 */     onceBenefitDTO.setAae009(benefitOutputDTO.getEac072());
/* 203 */     onceBenefitDTO.setAae010(benefitOutputDTO.getAac078());
/* 204 */     onceBenefitEventBS.setOnceBenefitDTO(onceBenefitDTO);
/* 205 */     onceBenefitEventBS.save();
/*     */ 
/*     */     
/* 208 */     AuditManager.addAudit(aaz002);
/* 209 */     PrintManager.addBillPrint("JX02010021", "", "YWRZID " + aaz002, true, 1);
/* 210 */     return aaz002;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/* 221 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 231 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\modul\\unemploymentmgmt\benefitoutput\BenefitOutputVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
