/*     */ package WEB.com.insigma.siis.local.module.oldagemgmt.enterspeciallandbenefit;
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
/*     */ import com.insigma.siis.local.business.benefitpay.bs.FixBenefitItemDTO;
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
/*     */ import com.insigma.siis.local.business.oldage.bs.EnterSpecialLandbenefitBS;
/*     */ import com.insigma.siis.local.business.oldage.bs.RecalDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.RelationDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.RetireAdminAuditDTO;
/*     */ import com.insigma.siis.local.common.BankAccount.BankAccountDTO;
/*     */ import com.insigma.siis.local.common.BankAccount.BankAccountPublic;
/*     */ import com.insigma.siis.local.module.oldagemgmt.enterspeciallandbenefit.EnterSpecialLandBenefitForm;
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
/*     */ public class EnterSpecialLandBenefitVS
/*     */   extends VSSupport
/*     */ {
/*     */   public RetireAdminAuditDTO canEnjoyFixBenefit(Long aac001, String param1) throws Exception {
/*  53 */     return (new EnterSpecialLandbenefitBS()).canEnjoyFixBenefit(aac001, param1);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public BankAccountDTO getBankAcc(String aae136) throws AppException {
/*  63 */     return BankAccountPublic.getBankAcc(aae136);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<CalcRuleDTO> retrieveCalcRule(String aae140) throws AppException {
/*  71 */     return (new EnterSpecialLandbenefitBS()).retrieveCalcRule(aae140);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public RecalDTO checkReCalc(Long aac001) throws AppException {
/*  80 */     return (new EnterSpecialLandbenefitBS()).checkReCalc(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public CalcResultDTO calcBenefit(List<CalcRuleDTO> iaa1Lst) throws AppException {
/*  89 */     return (new EnterSpecialLandbenefitBS()).calcBenefit(iaa1Lst);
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
/*     */   public Long save(EnterSpecialLandBenefitForm enterbenefitlandConfirmDTO) throws AppException {
/* 101 */     SysCal syscal = new SysCal();
/*     */     
/* 103 */     Long aaz002 = null;
/* 104 */     if (enterbenefitlandConfirmDTO.getParams().equals("RTTRMT_CALC_SPEC")) {
/* 105 */       aaz002 = BusinessLogBS.initializeBusLog("I10038", "2");
/*     */     } else {
/* 107 */       aaz002 = BusinessLogBS.initializeBusLog("I10039", "2");
/*     */     } 
/*     */     
/* 110 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "IC09");
/* 111 */     Long aac001 = enterbenefitlandConfirmDTO.getAac001();
/* 112 */     String aae140 = enterbenefitlandConfirmDTO.getAae140();
/*     */     
/* 114 */     PersonnelCollectBS personnelCollectBS = new PersonnelCollectBS();
/* 115 */     PeopleInsuranceDTO personelDto = personnelCollectBS.getPersonInsureInfoByStatus(aac001, aae140);
/*     */     
/* 117 */     enterbenefitlandConfirmDTO.setAaz159(personelDto.getAaz159());
/* 118 */     enterbenefitlandConfirmDTO.setAaz308(aaz308);
/* 119 */     enterbenefitlandConfirmDTO.setAae002(syscal.getPyym());
/* 120 */     enterbenefitlandConfirmDTO.setAaz002(aaz002);
/* 121 */     enterbenefitlandConfirmDTO.setAae199(enterbenefitlandConfirmDTO.getAaz001());
/* 122 */     if (enterbenefitlandConfirmDTO.getEie002() == null || !enterbenefitlandConfirmDTO.getEie002().equals("1")) {
/* 123 */       enterbenefitlandConfirmDTO.setEie002("0");
/*     */     }
/* 125 */     RelationDTO relationDTO = new RelationDTO();
/* 126 */     BeanUtil.propertyCopy(enterbenefitlandConfirmDTO, relationDTO);
/* 127 */     EnterSpecialLandbenefitBS enterSpecialbenefitBS = new EnterSpecialLandbenefitBS();
/* 128 */     AcceptConfirmDTO ic09DTO = new AcceptConfirmDTO();
/* 129 */     BeanUtil.propertyCopy(enterbenefitlandConfirmDTO, ic09DTO);
/* 130 */     ic09DTO.setEkc002(new Long(0L));
/* 131 */     ic09DTO.setEac115("0");
/* 132 */     ic09DTO.setAic334(DateUtil.strDateToNum(enterbenefitlandConfirmDTO.getAic334s()));
/*     */     
/* 134 */     if (enterbenefitlandConfirmDTO.getEic020() != null && enterbenefitlandConfirmDTO.getEic020().intValue() != 0) {
/* 135 */       ic09DTO.setEic072("1");
/*     */     } else {
/* 137 */       Long num = BankAccountInfoBS.loadSJSBMonth(aac001);
/* 138 */       if (num.longValue() > 0L) {
/* 139 */         ic09DTO.setEic072("2");
/*     */       }
/*     */     } 
/*     */     
/* 143 */     enterSpecialbenefitBS.setIc09DTO(ic09DTO);
/* 144 */     enterSpecialbenefitBS.setRelationDTO(relationDTO);
/* 145 */     String jsonstr = enterbenefitlandConfirmDTO.getGridresultData();
/* 146 */     List<String> aaa036Lst = new ArrayList<String>();
/* 147 */     JSONArray jsonArray = JSONArray.fromObject(jsonstr);
/* 148 */     List<BenefitConfirmItemDTO> ac73ItemLst = new ArrayList<BenefitConfirmItemDTO>();
/* 149 */     for (int i = 0; i < jsonArray.size(); i++) {
/* 150 */       JSONObject jObj = jsonArray.getJSONObject(i);
/* 151 */       String aaa036 = jObj.getString("aaa036");
/* 152 */       Double aae019 = new Double(jObj.getString("eia008"));
/*     */       
/* 154 */       BenefitConfirmItemDTO benefitConfirmItemDTO = new BenefitConfirmItemDTO();
/* 155 */       benefitConfirmItemDTO.setAaz308(aaz308);
/* 156 */       benefitConfirmItemDTO.setAaa036(aaa036);
/* 157 */       benefitConfirmItemDTO.setAae019(aae019);
/* 158 */       if (aae019.doubleValue() != 0.0D) {
/* 159 */         ac73ItemLst.add(benefitConfirmItemDTO);
/*     */       }
/* 161 */       aaa036Lst.add(aaa036);
/*     */     } 
/* 163 */     enterSpecialbenefitBS.setAc73ItemLst(ac73ItemLst);
/* 164 */     List<AcceptItemsDTO> iaa2ItemLst = new ArrayList<AcceptItemsDTO>();
/* 165 */     String iaa2Jsonstr = enterbenefitlandConfirmDTO.getIaa1data();
/* 166 */     JSONArray iaa2JsonArray = JSONArray.fromObject(iaa2Jsonstr);
/* 167 */     for (int j = 0; j < iaa2JsonArray.size(); j++) {
/* 168 */       JSONObject jObj = iaa2JsonArray.getJSONObject(j);
/* 169 */       AcceptItemsDTO eaa2DTO = new AcceptItemsDTO();
/* 170 */       eaa2DTO.setAaz308(aaz308);
/* 171 */       eaa2DTO.setEia003(jObj.getString("eia003"));
/* 172 */       eaa2DTO.setEia004(jObj.getString("eia004"));
/* 173 */       eaa2DTO.setEia008(jObj.getString("eia008"));
/* 174 */       iaa2ItemLst.add(eaa2DTO);
/*     */     } 
/* 176 */     enterSpecialbenefitBS.setIaa2ItemLst(iaa2ItemLst);
/* 177 */     enterSpecialbenefitBS.save();
/*     */ 
/*     */ 
/*     */     
/* 181 */     Long aaz308_once = BusinessLogBS.initializeBusEvent(aaz002, "ACD1");
/* 182 */     OnceBenefitEventBS onceBenefitEventBS = new OnceBenefitEventBS();
/* 183 */     List<OnceBenefitItemDTO> onceBenefitList = new ArrayList<OnceBenefitItemDTO>();
/* 184 */     for (int k = 0; k < ac73ItemLst.size(); k++) {
/* 185 */       String aaa036 = ((BenefitConfirmItemDTO)ac73ItemLst.get(k)).getAaa036();
/* 186 */       Double aae019 = ((BenefitConfirmItemDTO)ac73ItemLst.get(k)).getAae019();
/* 187 */       BenefitItemDTO benefitItemDTO = BenefitPayBS.getFixBenefitItem(aaa036);
/* 188 */       OnceBenefitItemDTO onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 189 */       onceBenefitItemDTO.setAaz308(aaz308_once);
/* 190 */       onceBenefitItemDTO.setAaa036(aaa036);
/* 191 */       onceBenefitItemDTO.setAae019(aae019);
/* 192 */       if (benefitItemDTO.getEae004().equals("1")) {
/* 193 */         if (aaa036.equals("101962")) {
/* 194 */           onceBenefitItemDTO.setAae041(Long.valueOf(201201L));
/* 195 */           onceBenefitItemDTO.setAae042(Long.valueOf(201201L));
/*     */         } else {
/* 197 */           onceBenefitItemDTO.setAae041(syscal.getPjym());
/* 198 */           onceBenefitItemDTO.setAae042(syscal.getPjym());
/*     */         } 
/*     */       }
/* 201 */       if (benefitItemDTO.getEae004().equals("0")) {
/* 202 */         if (aaa036.equals("103075") || aaa036.equals("103067") || aaa036.equals("103068")) {
/* 203 */           onceBenefitItemDTO.setAae041(Long.valueOf(201201L));
/*     */         } else {
/* 205 */           onceBenefitItemDTO.setAae041(enterbenefitlandConfirmDTO.getEae007());
/*     */         } 
/*     */       }
/* 208 */       onceBenefitItemDTO.setEac062(enterbenefitlandConfirmDTO.getEac062());
/* 209 */       Double eac062 = new Double(enterbenefitlandConfirmDTO.getEac062().longValue());
/* 210 */       onceBenefitItemDTO.setEac063(Double.valueOf(Arith.mul(enterbenefitlandConfirmDTO.getEac063().doubleValue(), eac062.doubleValue())));
/* 211 */       onceBenefitList.add(onceBenefitItemDTO);
/*     */     } 
/*     */     
/* 214 */     List<FixBenefitItemDTO> oldLst = BenefitPayBS.retrieveHistoryItems(aac001, enterbenefitlandConfirmDTO.getAae140());
/* 215 */     int flag = 0;
/* 216 */     List<FixBenefitItemDTO> aae019Lst = new ArrayList<FixBenefitItemDTO>(); int m;
/* 217 */     for (m = 0; m < oldLst.size(); m++) {
/* 218 */       String aaa036 = ((FixBenefitItemDTO)oldLst.get(m)).getAaa036();
/* 219 */       flag = 0;
/* 220 */       for (int n = 0; n < aaa036Lst.size(); n++) {
/* 221 */         if (aaa036.equals(aaa036Lst.get(n))) {
/* 222 */           flag = 1;
/*     */         }
/*     */       } 
/* 225 */       if (flag == 0) {
/* 226 */         aae019Lst.add(oldLst.get(m));
/*     */       }
/*     */     } 
/*     */ 
/*     */     
/* 231 */     for (m = 0; m < aae019Lst.size(); m++) {
/* 232 */       OnceBenefitItemDTO onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 233 */       onceBenefitItemDTO.setAaz308(aaz308_once);
/* 234 */       onceBenefitItemDTO.setAaa036(((FixBenefitItemDTO)aae019Lst.get(m)).getAaa036());
/* 235 */       onceBenefitItemDTO.setAae019(new Double(0.0D));
/* 236 */       onceBenefitItemDTO.setAae041(enterbenefitlandConfirmDTO.getEae007());
/* 237 */       onceBenefitItemDTO.setEac062(new Long(0L));
/* 238 */       onceBenefitItemDTO.setEac063(new Double(0.0D));
/* 239 */       onceBenefitList.add(onceBenefitItemDTO);
/*     */     } 
/*     */     
/* 242 */     onceBenefitEventBS.setItems(onceBenefitList);
/*     */     
/* 244 */     OnceBenefitDTO onceBenefitDTO = new OnceBenefitDTO();
/* 245 */     BeanUtil.propertyCopy(enterbenefitlandConfirmDTO, onceBenefitDTO);
/* 246 */     onceBenefitDTO.setAaz001(enterbenefitlandConfirmDTO.getAae199());
/* 247 */     onceBenefitDTO.setEae003(enterbenefitlandConfirmDTO.getAae140());
/* 248 */     onceBenefitDTO.setAaz308(aaz308_once);
/* 249 */     onceBenefitDTO.setEac046(enterbenefitlandConfirmDTO.getEac063());
/* 250 */     onceBenefitEventBS.setOnceBenefitDTO(onceBenefitDTO);
/* 251 */     onceBenefitEventBS.save();
/*     */     
/* 253 */     String eie001 = enterbenefitlandConfirmDTO.getEie001();
/* 254 */     if (eie001 == null || !eie001.equals("1"))
/*     */     {
/*     */       
/* 257 */       PrintManager.addBillPrint("JX02010074", "", " YWRZID " + aaz002 + " RYNM " + enterbenefitlandConfirmDTO.getAac001(), true, 1);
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
/* 274 */     AuditManager.addAudit(aaz002);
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
/* 299 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\oldagemgmt\enterspeciallandbenefit\EnterSpecialLandBenefitVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
