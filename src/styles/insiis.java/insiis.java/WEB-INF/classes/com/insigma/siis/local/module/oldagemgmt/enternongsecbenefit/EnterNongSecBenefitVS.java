/*     */ package WEB.com.insigma.siis.local.module.oldagemgmt.enternongsecbenefit;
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
/*     */ import com.insigma.siis.local.business.oldage.bs.EnterNongSecBenefitBS;
/*     */ import com.insigma.siis.local.business.oldage.bs.EnterbenefitConfirmDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.RecalDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.RelationDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.RetireAdminAuditDTO;
/*     */ import com.insigma.siis.local.common.BankAccount.BankAccountDTO;
/*     */ import com.insigma.siis.local.common.BankAccount.BankAccountPublic;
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
/*     */ public class EnterNongSecBenefitVS
/*     */   extends VSSupport
/*     */ {
/*     */   public RetireAdminAuditDTO canEnjoyFixBenefit(Long aac001, String param1) throws Exception {
/*  55 */     return (new EnterNongSecBenefitBS()).canEnjoyFixBenefit(aac001, param1);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public BankAccountDTO getBankAcc(String aae136) throws AppException {
/*  65 */     return BankAccountPublic.getBankAcc(aae136);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<CalcRuleDTO> retrieveCalcRule(String aae140) throws AppException {
/*  73 */     return (new EnterNongSecBenefitBS()).retrieveCalcRule(aae140);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public RecalDTO checkReCalc(Long aac001) throws AppException {
/*  83 */     return (new EnterNongSecBenefitBS()).checkReCalc(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public CalcResultDTO calcBenefit(List<CalcRuleDTO> iaa1Lst) throws AppException {
/*  93 */     return (new EnterNongSecBenefitBS()).calcBenefit(iaa1Lst);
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
/*     */   public Long save(EnterbenefitConfirmDTO enterbenefitConfirmDTO) throws AppException {
/* 105 */     String aae140s = null;
/* 106 */     if (enterbenefitConfirmDTO.getParams().equals("RTTRMT_CALC_LAND")) {
/* 107 */       aae140s = "13";
/*     */     } else {
/* 109 */       aae140s = "16";
/*     */     } 
/*     */     
/* 112 */     SysCal syscal = new SysCal();
/*     */     
/* 114 */     Long aaz002 = BusinessLogBS.initializeBusLog("I10042", "2");
/* 115 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "IC09");
/* 116 */     Long aac001 = enterbenefitConfirmDTO.getAac001();
/* 117 */     String aae140 = enterbenefitConfirmDTO.getAae140();
/*     */     
/* 119 */     PersonnelCollectBS personnelCollectBS = new PersonnelCollectBS();
/* 120 */     PeopleInsuranceDTO personelDto = personnelCollectBS.getPersonInsureInfoByStatus(aac001, aae140);
/*     */ 
/*     */     
/* 123 */     EnterNongSecBenefitBS EnterNongSecBenefitBS = new EnterNongSecBenefitBS();
/* 124 */     enterbenefitConfirmDTO.setAaz159(personelDto.getAaz159());
/* 125 */     enterbenefitConfirmDTO.setAaz308(aaz308);
/* 126 */     enterbenefitConfirmDTO.setAae002(syscal.getPyym());
/* 127 */     enterbenefitConfirmDTO.setAaz002(aaz002);
/* 128 */     enterbenefitConfirmDTO.setAae199(enterbenefitConfirmDTO.getAaz001());
/* 129 */     if (enterbenefitConfirmDTO.getEie002() == null || !enterbenefitConfirmDTO.getEie002().equals("1")) {
/* 130 */       enterbenefitConfirmDTO.setEie002("0");
/*     */     }
/* 132 */     RelationDTO relationDTO = new RelationDTO();
/* 133 */     BeanUtil.propertyCopy(enterbenefitConfirmDTO, relationDTO);
/* 134 */     AcceptConfirmDTO ic09DTO = new AcceptConfirmDTO();
/* 135 */     BeanUtil.propertyCopy(enterbenefitConfirmDTO, ic09DTO);
/* 136 */     ic09DTO.setEkc002(new Long(0L));
/* 137 */     ic09DTO.setEac115("0");
/* 138 */     ic09DTO.setAic334(DateUtil.strDateToNum(enterbenefitConfirmDTO.getAic334s()));
/* 139 */     ic09DTO.setAaz101(enterbenefitConfirmDTO.getAaz001old());
/*     */     
/* 141 */     if (enterbenefitConfirmDTO.getEic020() != null && enterbenefitConfirmDTO.getEic020().intValue() != 0) {
/* 142 */       ic09DTO.setEic072("1");
/*     */     } else {
/* 144 */       Long num = BankAccountInfoBS.loadSJSBMonth(aac001);
/* 145 */       if (num.longValue() > 0L) {
/* 146 */         ic09DTO.setEic072("2");
/*     */       }
/*     */     } 
/*     */     
/* 150 */     EnterNongSecBenefitBS.setIc09DTO(ic09DTO);
/* 151 */     EnterNongSecBenefitBS.setRelationDTO(relationDTO);
/* 152 */     String jsonstr = enterbenefitConfirmDTO.getGridresultData();
/* 153 */     List<String> aaa036Lst = new ArrayList<String>();
/* 154 */     JSONArray jsonArray = JSONArray.fromObject(jsonstr);
/* 155 */     List<BenefitConfirmItemDTO> ac73ItemLst = new ArrayList<BenefitConfirmItemDTO>();
/* 156 */     for (int i = 0; i < jsonArray.size(); i++) {
/* 157 */       JSONObject jObj = jsonArray.getJSONObject(i);
/* 158 */       String aaa036 = jObj.getString("aaa036");
/* 159 */       Double aae019 = new Double(jObj.getString("eia008"));
/*     */       
/* 161 */       BenefitConfirmItemDTO benefitConfirmItemDTO = new BenefitConfirmItemDTO();
/* 162 */       benefitConfirmItemDTO.setAaz308(aaz308);
/* 163 */       benefitConfirmItemDTO.setAaa036(aaa036);
/* 164 */       benefitConfirmItemDTO.setAae019(aae019);
/* 165 */       if (aae019.doubleValue() != 0.0D) {
/* 166 */         ac73ItemLst.add(benefitConfirmItemDTO);
/*     */       }
/* 168 */       aaa036Lst.add(aaa036);
/*     */     } 
/* 170 */     EnterNongSecBenefitBS.setAc73ItemLst(ac73ItemLst);
/* 171 */     List<AcceptItemsDTO> iaa2ItemLst = new ArrayList<AcceptItemsDTO>();
/* 172 */     String iaa2Jsonstr = enterbenefitConfirmDTO.getIaa1data();
/* 173 */     JSONArray iaa2JsonArray = JSONArray.fromObject(iaa2Jsonstr);
/* 174 */     for (int j = 0; j < iaa2JsonArray.size(); j++) {
/* 175 */       JSONObject jObj = iaa2JsonArray.getJSONObject(j);
/* 176 */       AcceptItemsDTO eaa2DTO = new AcceptItemsDTO();
/* 177 */       eaa2DTO.setAaz308(aaz308);
/* 178 */       eaa2DTO.setEia003(jObj.getString("eia003"));
/* 179 */       eaa2DTO.setEia004(jObj.getString("eia004"));
/* 180 */       eaa2DTO.setEia008(jObj.getString("eia008"));
/* 181 */       iaa2ItemLst.add(eaa2DTO);
/*     */     } 
/* 183 */     EnterNongSecBenefitBS.setIaa2ItemLst(iaa2ItemLst);
/* 184 */     EnterNongSecBenefitBS.save();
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
/* 203 */     Long aaz308_once = BusinessLogBS.initializeBusEvent(aaz002, "ACD1");
/* 204 */     OnceBenefitEventBS onceBenefitEventBS = new OnceBenefitEventBS();
/* 205 */     List<OnceBenefitItemDTO> onceBenefitList = new ArrayList<OnceBenefitItemDTO>();
/* 206 */     for (int k = 0; k < ac73ItemLst.size(); k++) {
/* 207 */       String aaa036 = ((BenefitConfirmItemDTO)ac73ItemLst.get(k)).getAaa036();
/* 208 */       Double aae019 = ((BenefitConfirmItemDTO)ac73ItemLst.get(k)).getAae019();
/*     */       
/* 210 */       BenefitItemDTO benefitItemDTO = BenefitPayBS.getFixBenefitItem(aaa036);
/* 211 */       OnceBenefitItemDTO onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 212 */       onceBenefitItemDTO.setAaz308(aaz308_once);
/* 213 */       onceBenefitItemDTO.setAaa036(aaa036);
/* 214 */       onceBenefitItemDTO.setAae019(aae019);
/* 215 */       onceBenefitItemDTO.setAae041(Long.valueOf(201401L));
/* 216 */       if (aaa036.equals("101962")) {
/* 217 */         onceBenefitItemDTO.setAae041(Long.valueOf(201201L));
/* 218 */         onceBenefitItemDTO.setAae042(Long.valueOf(201201L));
/*     */       } 
/*     */ 
/*     */       
/* 222 */       onceBenefitItemDTO.setEac062(enterbenefitConfirmDTO.getEac062());
/* 223 */       Double eac062 = new Double(enterbenefitConfirmDTO.getEac062().longValue());
/* 224 */       onceBenefitItemDTO.setEac063(Double.valueOf(Arith.mul(enterbenefitConfirmDTO.getEac063().doubleValue(), eac062.doubleValue())));
/* 225 */       onceBenefitList.add(onceBenefitItemDTO);
/*     */     } 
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
/* 256 */     onceBenefitEventBS.setItems(onceBenefitList);
/*     */     
/* 258 */     OnceBenefitDTO onceBenefitDTO = new OnceBenefitDTO();
/* 259 */     BeanUtil.propertyCopy(enterbenefitConfirmDTO, onceBenefitDTO);
/* 260 */     onceBenefitDTO.setAaz001(enterbenefitConfirmDTO.getAae199());
/* 261 */     onceBenefitDTO.setEae003(enterbenefitConfirmDTO.getAae140());
/* 262 */     onceBenefitDTO.setAaz308(aaz308_once);
/* 263 */     onceBenefitDTO.setEac046(enterbenefitConfirmDTO.getEac063());
/* 264 */     onceBenefitEventBS.setOnceBenefitDTO(onceBenefitDTO);
/* 265 */     onceBenefitEventBS.save();
/*     */ 
/*     */ 
/*     */     
/* 269 */     PrintManager.addBillPrint("JX02010158", "", "YWRZID " + aaz002 + " RYNM " + enterbenefitConfirmDTO.getAac001(), true, 1);
/*     */ 
/*     */ 
/*     */     
/* 273 */     AuditManager.addAudit(aaz002);
/*     */     
/* 275 */     return aaz002;
/*     */   }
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 303 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\oldagemgmt\enternongsecbenefit\EnterNongSecBenefitVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
