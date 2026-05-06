/*     */ package WEB.com.insigma.siis.local.module.oldagemgmt.enterlowsecbenefit;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.sys.print.PrintManager;
/*     */ import com.insigma.odin.framework.util.Arith;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PeopleInsuranceDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BankAccountInfoBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitConfirmItemDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitItemDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitPayBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitEventBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitItemDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.PersonnelCollectBS;
/*     */ import com.insigma.siis.local.business.oldage.bs.AcceptConfirmDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.AcceptItemsDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.CalcResultDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.CalcRuleDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.EnterLowSecBenefitBS;
/*     */ import com.insigma.siis.local.business.oldage.bs.EnterbenefitConfirmDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.RecalDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.RelationDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.RetireAdminAuditDTO;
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
/*     */ public class EnterLowSecBenefitVS
/*     */   extends VSSupport
/*     */ {
/*     */   public RetireAdminAuditDTO canEnjoyFixBenefit(Long aac001, String param1) throws Exception {
/*  49 */     return (new EnterLowSecBenefitBS()).canEnjoyFixBenefit(aac001, param1);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<CalcRuleDTO> retrieveCalcRule(String aae140) throws AppException {
/*  58 */     return (new EnterLowSecBenefitBS()).retrieveCalcRule(aae140);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public RecalDTO checkReCalc(Long aac001) throws AppException {
/*  68 */     return (new EnterLowSecBenefitBS()).checkReCalc(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public CalcResultDTO calcBenefit(List<CalcRuleDTO> iaa1Lst) throws AppException {
/*  78 */     return (new EnterLowSecBenefitBS()).calcBenefit(iaa1Lst);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Long save(EnterbenefitConfirmDTO enterbenefitConfirmDTO) throws AppException {
/*  89 */     String aae140s = null;
/*  90 */     if (enterbenefitConfirmDTO.getParams().equals("RTTRMT_CALC_LAND")) {
/*  91 */       aae140s = "13";
/*     */     } else {
/*  93 */       aae140s = "16";
/*     */     } 
/*     */     
/*  96 */     SysCal syscal = new SysCal();
/*     */     
/*  98 */     Long aaz002 = BusinessLogBS.initializeBusLog("I10042", "2");
/*  99 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "IC09");
/* 100 */     Long aac001 = enterbenefitConfirmDTO.getAac001();
/* 101 */     String aae140 = enterbenefitConfirmDTO.getAae140();
/*     */     
/* 103 */     PersonnelCollectBS personnelCollectBS = new PersonnelCollectBS();
/* 104 */     PeopleInsuranceDTO personelDto = personnelCollectBS.getPersonInsureInfoByStatus(aac001, aae140);
/*     */ 
/*     */     
/* 107 */     EnterLowSecBenefitBS EnterLowSecBenefitBS = new EnterLowSecBenefitBS();
/* 108 */     enterbenefitConfirmDTO.setAaz159(personelDto.getAaz159());
/* 109 */     enterbenefitConfirmDTO.setAaz308(aaz308);
/* 110 */     enterbenefitConfirmDTO.setAae002(syscal.getPyym());
/* 111 */     enterbenefitConfirmDTO.setAaz002(aaz002);
/* 112 */     enterbenefitConfirmDTO.setAae199(enterbenefitConfirmDTO.getAaz001());
/* 113 */     if (enterbenefitConfirmDTO.getEie002() == null || !enterbenefitConfirmDTO.getEie002().equals("1")) {
/* 114 */       enterbenefitConfirmDTO.setEie002("0");
/*     */     }
/* 116 */     RelationDTO relationDTO = new RelationDTO();
/* 117 */     BeanUtil.propertyCopy(enterbenefitConfirmDTO, relationDTO);
/* 118 */     AcceptConfirmDTO ic09DTO = new AcceptConfirmDTO();
/* 119 */     BeanUtil.propertyCopy(enterbenefitConfirmDTO, ic09DTO);
/* 120 */     ic09DTO.setEkc002(new Long(0L));
/* 121 */     ic09DTO.setEac115("0");
/* 122 */     ic09DTO.setAic334(DateUtil.strDateToNum(enterbenefitConfirmDTO.getAic334s()));
/* 123 */     ic09DTO.setAaz101(enterbenefitConfirmDTO.getAaz001old());
/*     */     
/* 125 */     if (enterbenefitConfirmDTO.getEic020() != null && enterbenefitConfirmDTO.getEic020().intValue() != 0) {
/* 126 */       ic09DTO.setEic072("1");
/*     */     } else {
/* 128 */       Long num = BankAccountInfoBS.loadSJSBMonth(aac001);
/* 129 */       if (num.longValue() > 0L) {
/* 130 */         ic09DTO.setEic072("2");
/*     */       }
/*     */     } 
/*     */     
/* 134 */     EnterLowSecBenefitBS.setIc09DTO(ic09DTO);
/* 135 */     EnterLowSecBenefitBS.setRelationDTO(relationDTO);
/* 136 */     String jsonstr = enterbenefitConfirmDTO.getGridresultData();
/* 137 */     List<String> aaa036Lst = new ArrayList<String>();
/* 138 */     JSONArray jsonArray = JSONArray.fromObject(jsonstr);
/* 139 */     List<BenefitConfirmItemDTO> ac73ItemLst = new ArrayList<BenefitConfirmItemDTO>();
/* 140 */     for (int i = 0; i < jsonArray.size(); i++) {
/* 141 */       JSONObject jObj = jsonArray.getJSONObject(i);
/* 142 */       String aaa036 = jObj.getString("aaa036");
/* 143 */       Double aae019 = new Double(jObj.getString("eia008"));
/*     */       
/* 145 */       BenefitConfirmItemDTO benefitConfirmItemDTO = new BenefitConfirmItemDTO();
/* 146 */       benefitConfirmItemDTO.setAaz308(aaz308);
/* 147 */       benefitConfirmItemDTO.setAaa036(aaa036);
/* 148 */       benefitConfirmItemDTO.setAae019(aae019);
/* 149 */       if (aae019.doubleValue() != 0.0D) {
/* 150 */         ac73ItemLst.add(benefitConfirmItemDTO);
/*     */       }
/* 152 */       aaa036Lst.add(aaa036);
/*     */     } 
/* 154 */     EnterLowSecBenefitBS.setAc73ItemLst(ac73ItemLst);
/* 155 */     List<AcceptItemsDTO> iaa2ItemLst = new ArrayList<AcceptItemsDTO>();
/* 156 */     String iaa2Jsonstr = enterbenefitConfirmDTO.getIaa1data();
/* 157 */     JSONArray iaa2JsonArray = JSONArray.fromObject(iaa2Jsonstr);
/* 158 */     for (int j = 0; j < iaa2JsonArray.size(); j++) {
/* 159 */       JSONObject jObj = iaa2JsonArray.getJSONObject(j);
/* 160 */       AcceptItemsDTO eaa2DTO = new AcceptItemsDTO();
/* 161 */       eaa2DTO.setAaz308(aaz308);
/* 162 */       eaa2DTO.setEia003(jObj.getString("eia003"));
/* 163 */       eaa2DTO.setEia004(jObj.getString("eia004"));
/* 164 */       eaa2DTO.setEia008(jObj.getString("eia008"));
/* 165 */       iaa2ItemLst.add(eaa2DTO);
/*     */     } 
/* 167 */     EnterLowSecBenefitBS.setIaa2ItemLst(iaa2ItemLst);
/* 168 */     EnterLowSecBenefitBS.save();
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
/* 187 */     Long aaz308_once = BusinessLogBS.initializeBusEvent(aaz002, "ACD1");
/* 188 */     OnceBenefitEventBS onceBenefitEventBS = new OnceBenefitEventBS();
/* 189 */     List<OnceBenefitItemDTO> onceBenefitList = new ArrayList<OnceBenefitItemDTO>();
/* 190 */     for (int k = 0; k < ac73ItemLst.size(); k++) {
/* 191 */       String aaa036 = ((BenefitConfirmItemDTO)ac73ItemLst.get(k)).getAaa036();
/* 192 */       Double aae019 = ((BenefitConfirmItemDTO)ac73ItemLst.get(k)).getAae019();
/* 193 */       BenefitItemDTO benefitItemDTO = BenefitPayBS.getFixBenefitItem(aaa036);
/* 194 */       OnceBenefitItemDTO onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 195 */       onceBenefitItemDTO.setAaz308(aaz308_once);
/* 196 */       onceBenefitItemDTO.setAaa036(aaa036);
/* 197 */       onceBenefitItemDTO.setAae019(aae019);
/* 198 */       onceBenefitItemDTO.setAae041(Long.valueOf(201401L));
/* 199 */       if (aaa036.equals("101962")) {
/* 200 */         onceBenefitItemDTO.setAae041(Long.valueOf(201201L));
/* 201 */         onceBenefitItemDTO.setAae042(Long.valueOf(201201L));
/*     */       } 
/*     */ 
/*     */       
/* 205 */       onceBenefitItemDTO.setEac062(enterbenefitConfirmDTO.getEac062());
/* 206 */       Double eac062 = new Double(enterbenefitConfirmDTO.getEac062().longValue());
/* 207 */       onceBenefitItemDTO.setEac063(Double.valueOf(Arith.mul(enterbenefitConfirmDTO.getEac063().doubleValue(), eac062.doubleValue())));
/* 208 */       onceBenefitList.add(onceBenefitItemDTO);
/*     */     } 
/*     */ 
/*     */     
/* 212 */     onceBenefitEventBS.setItems(onceBenefitList);
/*     */     
/* 214 */     OnceBenefitDTO onceBenefitDTO = new OnceBenefitDTO();
/* 215 */     BeanUtil.propertyCopy(enterbenefitConfirmDTO, onceBenefitDTO);
/* 216 */     onceBenefitDTO.setAaz001(enterbenefitConfirmDTO.getAae199());
/* 217 */     onceBenefitDTO.setEae003(enterbenefitConfirmDTO.getAae140());
/* 218 */     onceBenefitDTO.setAaz308(aaz308_once);
/* 219 */     onceBenefitDTO.setEac046(enterbenefitConfirmDTO.getEac063());
/* 220 */     onceBenefitEventBS.setOnceBenefitDTO(onceBenefitDTO);
/* 221 */     onceBenefitEventBS.save();
/* 222 */     if (enterbenefitConfirmDTO.getEae007().longValue() < 201101L) {
/* 223 */       PrintManager.addBillPrint("JX02010159", "", "YWRZID " + aaz002 + " RYNM " + enterbenefitConfirmDTO.getAac001(), true, 1);
/*     */     } else {
/* 225 */       PrintManager.addBillPrint("JX02010160", "", "YWRZID " + aaz002 + " RYNM " + enterbenefitConfirmDTO.getAac001(), true, 1);
/*     */     } 
/*     */ 
/*     */     
/* 229 */     AuditManager.addAudit(aaz002);
/*     */     
/* 231 */     return aaz002;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/* 238 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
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
/* 259 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\oldagemgmt\enterlowsecbenefit\EnterLowSecBenefitVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
