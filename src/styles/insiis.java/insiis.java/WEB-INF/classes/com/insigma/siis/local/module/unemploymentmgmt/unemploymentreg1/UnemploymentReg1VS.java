/*     */ package WEB.com.insigma.siis.local.module.unemploymentmgmt.unemploymentreg1;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.sys.print.PrintManager;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PeopleInsuranceDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20ac25;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitEventBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitItemDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.CollectArrearageDTO;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.PersonnelCollectBS;
/*     */ import com.insigma.siis.local.business.unemployment.bs.CalcUnemploymentBenefitOutDTO;
/*     */ import com.insigma.siis.local.business.unemployment.bs.TotalMonthsDTO;
/*     */ import com.insigma.siis.local.business.unemployment.bs.UnemploymentPayFeeDTO;
/*     */ import com.insigma.siis.local.business.unemployment.bs.UnemploymentReg1DTO;
/*     */ import com.insigma.siis.local.business.unemployment.bs.UnemploymentRegDTO;
/*     */ import com.insigma.siis.local.business.unemployment.bs.UnemploymentRegEvent1BS;
/*     */ import com.insigma.siis.local.util.DateUtil;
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
/*     */ public class UnemploymentReg1VS
/*     */   extends VSSupport
/*     */ {
/*     */   public String returnejc001(String ejc004) throws AppException {
/*  47 */     UnemploymentRegEvent1BS bs = new UnemploymentRegEvent1BS();
/*     */     
/*  49 */     return bs.returnejc001(ejc004);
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
/*     */   public void checkIDIsNotExist(String ejc001, String eje002) throws AppException {
/*  63 */     (new UnemploymentRegEvent1BS()).checkIDIsNotExist(ejc001, eje002);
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
/*     */   public UnemploymentReg1DTO checkCanReg(Long aac001) throws AppException {
/*  76 */     PersonnelCollectBS personnelCollectBS = new PersonnelCollectBS();
/*  77 */     PeopleInsuranceDTO personelDto = personnelCollectBS.getPersonInsureInfo(aac001, "50");
/*     */     
/*  79 */     String ajc090 = "";
/*  80 */     String aac031 = ((Ac20ac25)personelDto.getAc20List().get(0)).getAac031();
/*  81 */     if (aac031.equals("1")) {
/*     */       
/*  83 */       ajc090 = DateUtil.formatDate((new SysCal()).getSysdate());
/*     */     } else {
/*  85 */       long aae030 = ((Ac20ac25)personelDto.getAc20List().get(0)).getAae030().longValue();
/*  86 */       if (aae030 > 1000000L) {
/*  87 */         ajc090 = String.valueOf(aae030 / 10000L) + "-";
/*  88 */         long month = aae030 % 10000L / 100L;
/*  89 */         if (month < 10L) {
/*  90 */           ajc090 = String.valueOf(ajc090) + "0" + month + "-";
/*     */         } else {
/*  92 */           ajc090 = String.valueOf(ajc090) + month + "-";
/*     */         } 
/*     */         
/*  95 */         long day = aae030 % 100L;
/*  96 */         if (day < 10L) {
/*  97 */           ajc090 = String.valueOf(ajc090) + "0" + day;
/*     */         } else {
/*  99 */           ajc090 = String.valueOf(ajc090) + day;
/*     */         } 
/*     */       } else {
/* 102 */         ajc090 = String.valueOf(aae030 / 100L) + "-";
/* 103 */         long month = aae030 % 100L;
/* 104 */         if (month < 10L) {
/* 105 */           ajc090 = String.valueOf(ajc090) + "0" + month + "-01";
/*     */         } else {
/* 107 */           ajc090 = String.valueOf(ajc090) + month + "-01";
/*     */         } 
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 113 */     UnemploymentRegEvent1BS regBS = new UnemploymentRegEvent1BS();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 123 */     regBS.checktrue(aac001);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 129 */     UnemploymentReg1DTO dto1 = new UnemploymentReg1DTO();
/* 130 */     dto1.setAae013(regBS.checkaae013(aac001));
/* 131 */     dto1.setAjc090(ajc090);
/* 132 */     return dto1;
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
/*     */   public List<CollectArrearageDTO> retrieveOwe(Long aac001) throws AppException {
/* 147 */     String aae140 = "50";
/* 148 */     List<CollectArrearageDTO> oweList = (new PersonnelCollectBS())
/* 149 */       .getCollectArrearage(aac001.longValue(), aae140);
/* 150 */     return oweList;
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
/*     */   public TotalMonthsDTO calcTotalMonths(Long aac001) throws AppException {
/* 162 */     return (new UnemploymentRegEvent1BS()).calcTotalMonth(aac001);
/*     */   }
/*     */ 
/*     */   
/*     */   public String getEjc001(String ejc004, String eje002) throws AppException {
/* 167 */     UnemploymentRegEvent1BS regBS = new UnemploymentRegEvent1BS();
/* 168 */     return regBS.getEjc001(ejc004, eje002);
/*     */   }
/*     */ 
/*     */   
/*     */   public CalcUnemploymentBenefitOutDTO calcUnemploymentBenefit(Long aac001, Long ajc092, Long ajc059, Long ejc006, String eje002) throws AppException {
/* 173 */     return (new UnemploymentRegEvent1BS()).calcUnemploymentBenefit(aac001, ajc092, ajc059, ejc006, eje002);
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
/*     */   public Long save(UnemploymentRegDTO unemploymentRegDTO) throws AppException {
/* 187 */     String aaa121 = "J10001";
/* 188 */     String bus_Type = "2";
/* 189 */     String aaz309 = "JC20";
/* 190 */     Long aaz002 = BusinessLogBS.initializeBusLog(aaa121, bus_Type);
/* 191 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, aaz309);
/*     */ 
/*     */ 
/*     */     
/* 195 */     PersonnelCollectBS personnelCollectBS = new PersonnelCollectBS();
/* 196 */     PeopleInsuranceDTO personelDto = personnelCollectBS.getPersonInsureInfo(unemploymentRegDTO.getAac001(), "50");
/*     */     
/* 198 */     UnemploymentRegEvent1BS regBS = new UnemploymentRegEvent1BS();
/* 199 */     SysCal syscal = new SysCal();
/* 200 */     unemploymentRegDTO.setAae002(new Long(DateUtil.getYM(syscal.getSysdate()).intValue()));
/* 201 */     unemploymentRegDTO.setAaz002(aaz002);
/* 202 */     unemploymentRegDTO.setAaz308(aaz308);
/* 203 */     unemploymentRegDTO.setAaz159(personelDto.getAaz159());
/* 204 */     unemploymentRegDTO.setEjc005("0");
/* 205 */     unemploymentRegDTO.setEjc013("02");
/* 206 */     regBS.setUnemploymentRegDTO(unemploymentRegDTO);
/*     */     
/* 208 */     List<UnemploymentPayFeeDTO> list = new ArrayList<UnemploymentPayFeeDTO>();
/* 209 */     String iaa2Jsonstr = unemploymentRegDTO.getGridItemData();
/* 210 */     JSONArray jc21JsonArray = JSONArray.fromObject(iaa2Jsonstr);
/* 211 */     for (int i = 0; i < jc21JsonArray.size(); i++) {
/* 212 */       JSONObject jObj = jc21JsonArray.getJSONObject(i);
/*     */       
/* 214 */       if (jObj.getString("flag") != null && !jObj.getString("flag").equals("1")) {
/*     */         
/* 216 */         UnemploymentPayFeeDTO unemploymentPayFeeDTO = new UnemploymentPayFeeDTO();
/* 217 */         unemploymentPayFeeDTO.setAae041(Long.valueOf(String.valueOf(jObj.getString("aae041").substring(0, 4)) + jObj.getString("aae041").substring(5, 7)));
/* 218 */         unemploymentPayFeeDTO.setAae042(Long.valueOf(String.valueOf(jObj.getString("aae042").substring(0, 4)) + jObj.getString("aae042").substring(5, 7)));
/* 219 */         unemploymentPayFeeDTO.setAaz001(Long.valueOf(jObj.getString("aaz001")));
/* 220 */         unemploymentPayFeeDTO.setAjc092(Long.valueOf(jObj.getString("ajc092")));
/* 221 */         unemploymentPayFeeDTO.setEjc006(Long.valueOf(jObj.getString("ejc006")));
/* 222 */         if (jObj.containsKey("ejc013")) {
/* 223 */           unemploymentPayFeeDTO.setEjc013(String.valueOf(jObj.getString("ejc013")));
/*     */         }
/* 225 */         list.add(unemploymentPayFeeDTO);
/*     */       } 
/*     */     } 
/* 228 */     regBS.setList(list);
/* 229 */     regBS.save();
/*     */ 
/*     */ 
/*     */     
/* 233 */     List<OnceBenefitItemDTO> onceBenefitList = new ArrayList<OnceBenefitItemDTO>();
/* 234 */     Long aaz308_once = BusinessLogBS.initializeBusEvent(aaz002, "ACD1");
/*     */ 
/*     */     
/* 237 */     OnceBenefitItemDTO onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 238 */     onceBenefitItemDTO.setAaz308(aaz308_once);
/* 239 */     onceBenefitItemDTO.setAaa036("500005");
/* 240 */     onceBenefitItemDTO.setAae019(unemploymentRegDTO.getEac046());
/* 241 */     onceBenefitItemDTO.setAae041(new Long(DateUtil.getYM(syscal.getSysdate()).intValue()));
/* 242 */     onceBenefitItemDTO.setAae042(new Long(DateUtil.getYM(syscal.getSysdate()).intValue()));
/* 243 */     onceBenefitItemDTO.setEac062(new Long(1L));
/* 244 */     onceBenefitItemDTO.setEac063(unemploymentRegDTO.getEac046());
/* 245 */     onceBenefitList.add(onceBenefitItemDTO);
/*     */ 
/*     */ 
/*     */     
/* 249 */     OnceBenefitEventBS onceBenefitEventBS = new OnceBenefitEventBS();
/* 250 */     onceBenefitEventBS.setItems(onceBenefitList);
/*     */ 
/*     */     
/* 253 */     OnceBenefitDTO onceBenefitDTO = new OnceBenefitDTO();
/* 254 */     BeanUtil.propertyCopy(unemploymentRegDTO, onceBenefitDTO);
/* 255 */     onceBenefitDTO.setAaz308(aaz308_once);
/* 256 */     onceBenefitDTO.setEae003("50");
/* 257 */     onceBenefitDTO.setEac046(unemploymentRegDTO.getEac046());
/* 258 */     onceBenefitEventBS.setOnceBenefitDTO(onceBenefitDTO);
/* 259 */     onceBenefitEventBS.save();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 268 */     if (((Ac20ac25)personelDto.getAc20List().get(0)).getAac031().equals("1")) {
/* 269 */       (new PersonnelCollectBS()).cutInsureSave(unemploymentRegDTO.getAac001(), unemploymentRegDTO.getAaz001(), 
/* 270 */           syscal.getOpym(), aaz002);
/*     */     }
/*     */ 
/*     */     
/* 274 */     PrintManager.addBillPrint("JX02010130", "", "YWRZID " + aaz002, true, 1);
/*     */     
/* 276 */     PrintManager.addBillPrint("JX02010091", "", "YWRZID " + aaz002, true, 2);
/* 277 */     PrintManager.addBillPrint("JX02010093", "", "YWRZID " + aaz002, true, 3);
/* 278 */     PrintManager.addBillPrint("JX02010094", "", "YWRZID " + aaz002, true, 4);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 286 */     AuditManager.addAudit(aaz002);
/*     */     
/* 288 */     return aaz002;
/*     */   }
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
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 310 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\modul\\unemploymentmgm\\unemploymentreg1\UnemploymentReg1VS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
