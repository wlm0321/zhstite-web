/*     */ package WEB.com.insigma.siis.local.module.oldagemgmt.enterpausebenefitconfirm;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.sys.print.PrintManager;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PeopleInsuranceDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BankAccountInfoBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitChangeDTO;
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
/*     */ import com.insigma.siis.local.business.oldage.bs.BenefitOncePaySaveDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.CalcResultDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.CalcRuleDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.EnterPauseBenefitConfirmBS;
/*     */ import com.insigma.siis.local.business.oldage.bs.EnterPauseBenefitConfirmDTO;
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
/*     */ public class EnterPauseBenefitConfirmVS
/*     */   extends VSSupport
/*     */ {
/*     */   public RetireAdminAuditDTO canEnjoyFixBenefit(Long aac001) throws Exception {
/*  50 */     return (new EnterPauseBenefitConfirmBS()).canEnjoyFixBenefit(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<CalcRuleDTO> retrieveCalcRule(String aae140) throws AppException {
/*  60 */     return (new EnterPauseBenefitConfirmBS()).retrieveCalcRule(aae140);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public RecalDTO checkReCalc(Long aac001) throws AppException {
/*  69 */     return (new EnterPauseBenefitConfirmBS()).checkReCalc(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public CalcResultDTO calcBenefit(List<CalcRuleDTO> iaa1Lst) throws AppException {
/*  79 */     return (new EnterPauseBenefitConfirmBS()).calcBenefit(iaa1Lst);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Long save(EnterPauseBenefitConfirmDTO enterPauseBenefitConfirmDTO) throws AppException {
/*  90 */     Long aaz002 = BusinessLogBS.initializeBusLog("I10031", "2");
/*  91 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "IC09");
/*  92 */     SysCal syscal = new SysCal();
/*     */     
/*  94 */     Long aac001 = enterPauseBenefitConfirmDTO.getAac001();
/*  95 */     PersonnelCollectBS personnelCollectBS = new PersonnelCollectBS();
/*  96 */     PeopleInsuranceDTO personelDto = personnelCollectBS.getPersonInsureInfoByStatus1(aac001, "10");
/*     */     
/*  98 */     enterPauseBenefitConfirmDTO.setAaz159(personelDto.getAaz159());
/*  99 */     enterPauseBenefitConfirmDTO.setAaz308(aaz308);
/* 100 */     enterPauseBenefitConfirmDTO.setAae002((new SysCal()).getPyym());
/* 101 */     enterPauseBenefitConfirmDTO.setAaz002(aaz002);
/*     */     
/* 103 */     enterPauseBenefitConfirmDTO.setAae199(enterPauseBenefitConfirmDTO.getAaz001());
/* 104 */     if (enterPauseBenefitConfirmDTO.getEie002() == null || !enterPauseBenefitConfirmDTO.getEie002().equals("1")) {
/* 105 */       enterPauseBenefitConfirmDTO.setEie002("0");
/*     */     }
/*     */     
/* 108 */     RelationDTO relationDTO = new RelationDTO();
/* 109 */     BeanUtil.propertyCopy(enterPauseBenefitConfirmDTO, relationDTO);
/* 110 */     EnterPauseBenefitConfirmBS enterPauseBenefitConfirmBS = new EnterPauseBenefitConfirmBS();
/* 111 */     AcceptConfirmDTO ic09DTO = new AcceptConfirmDTO();
/* 112 */     BeanUtil.propertyCopy(enterPauseBenefitConfirmDTO, ic09DTO);
/* 113 */     ic09DTO.setEkc002(new Long(0L));
/* 114 */     ic09DTO.setEac115("0");
/* 115 */     ic09DTO.setAic334(DateUtil.strDateToNum(enterPauseBenefitConfirmDTO.getAic334s()));
/*     */     
/* 117 */     if (enterPauseBenefitConfirmDTO.getEic020() != null && enterPauseBenefitConfirmDTO.getEic020().intValue() != 0) {
/* 118 */       ic09DTO.setEic072("1");
/*     */     } else {
/* 120 */       Long num = BankAccountInfoBS.loadSJSBMonth(aac001);
/* 121 */       if (num.longValue() > 0L) {
/* 122 */         ic09DTO.setEic072("2");
/*     */       }
/*     */     } 
/*     */     
/* 126 */     enterPauseBenefitConfirmBS.setIc09DTO(ic09DTO);
/* 127 */     enterPauseBenefitConfirmBS.setRelationDTO(relationDTO);
/* 128 */     String jsonstr = enterPauseBenefitConfirmDTO.getGridresultData();
/* 129 */     JSONArray jsonArray = JSONArray.fromObject(jsonstr);
/* 130 */     List<BenefitConfirmItemDTO> ac73ItemLst = new ArrayList<BenefitConfirmItemDTO>();
/* 131 */     for (int i = 0; i < jsonArray.size(); i++) {
/* 132 */       JSONObject jObj = jsonArray.getJSONObject(i);
/* 133 */       String aaa036 = jObj.getString("aaa036");
/* 134 */       Double aae019 = new Double(jObj.getString("eia008"));
/*     */       
/* 136 */       BenefitConfirmItemDTO benefitConfirmItemDTO = new BenefitConfirmItemDTO();
/* 137 */       benefitConfirmItemDTO.setAaz308(aaz308);
/* 138 */       benefitConfirmItemDTO.setAaa036(aaa036);
/* 139 */       benefitConfirmItemDTO.setAae019(aae019);
/* 140 */       if (aae019.doubleValue() != 0.0D) {
/* 141 */         ac73ItemLst.add(benefitConfirmItemDTO);
/*     */       }
/*     */     } 
/*     */     
/* 145 */     enterPauseBenefitConfirmBS.setAc73ItemLst(ac73ItemLst);
/* 146 */     List<AcceptItemsDTO> iaa2ItemLst = new ArrayList<AcceptItemsDTO>();
/* 147 */     String iaa2Jsonstr = enterPauseBenefitConfirmDTO.getIaa1data();
/* 148 */     JSONArray iaa2JsonArray = JSONArray.fromObject(iaa2Jsonstr);
/* 149 */     for (int j = 0; j < iaa2JsonArray.size(); j++) {
/* 150 */       JSONObject jObj = iaa2JsonArray.getJSONObject(j);
/* 151 */       AcceptItemsDTO eaa2DTO = new AcceptItemsDTO();
/* 152 */       eaa2DTO.setAaz308(aaz308);
/* 153 */       eaa2DTO.setEia003(jObj.getString("eia003"));
/* 154 */       eaa2DTO.setEia004(jObj.getString("eia004"));
/* 155 */       eaa2DTO.setEia008(jObj.getString("eia008"));
/* 156 */       iaa2ItemLst.add(eaa2DTO);
/*     */     } 
/* 158 */     enterPauseBenefitConfirmBS.setIaa2ItemLst(iaa2ItemLst);
/*     */     
/* 160 */     BenefitOncePaySaveDTO benefitOncePaySaveDTO = new BenefitOncePaySaveDTO();
/* 161 */     BeanUtil.propertyCopy(enterPauseBenefitConfirmDTO, benefitOncePaySaveDTO);
/* 162 */     benefitOncePaySaveDTO.setEic014(enterPauseBenefitConfirmDTO.getEac063());
/* 163 */     enterPauseBenefitConfirmBS.setBenefitOncePaySaveDTO(benefitOncePaySaveDTO);
/*     */     
/* 165 */     BenefitChangeDTO benefitChangeDTO = new BenefitChangeDTO();
/* 166 */     BeanUtil.propertyCopy(enterPauseBenefitConfirmDTO, benefitChangeDTO);
/* 167 */     benefitChangeDTO.setEae003(enterPauseBenefitConfirmDTO.getAae140());
/* 168 */     enterPauseBenefitConfirmBS.setBenefitChangeDTO(benefitChangeDTO);
/*     */     
/* 170 */     enterPauseBenefitConfirmBS.save();
/*     */ 
/*     */     
/* 173 */     long one_benefit_aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "ACD1").longValue();
/*     */     
/* 175 */     List<OnceBenefitItemDTO> onceBenefitList = new ArrayList<OnceBenefitItemDTO>();
/*     */     
/* 177 */     BenefitItemDTO benefitItemDTO = null;
/* 178 */     OnceBenefitItemDTO onceBenefitItemDTO = null;
/*     */     
/* 180 */     if (enterPauseBenefitConfirmDTO.getAic249().doubleValue() != 0.0D) {
/* 181 */       onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 182 */       onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 183 */       onceBenefitItemDTO.setAaa036("101930");
/* 184 */       benefitItemDTO = BenefitPayBS.getFixBenefitItem(onceBenefitItemDTO.getAaa036());
/* 185 */       onceBenefitItemDTO.setAaa037(benefitItemDTO.getAaa037());
/* 186 */       onceBenefitItemDTO.setAae019(enterPauseBenefitConfirmDTO.getAic249());
/* 187 */       onceBenefitItemDTO.setAae041(syscal.getPjym());
/* 188 */       onceBenefitItemDTO.setAae042(syscal.getPjym());
/* 189 */       onceBenefitItemDTO.setEac062(Long.valueOf(1L));
/* 190 */       onceBenefitItemDTO.setEac063(enterPauseBenefitConfirmDTO.getAic249());
/* 191 */       onceBenefitList.add(onceBenefitItemDTO);
/*     */     } 
/*     */     
/* 194 */     if (enterPauseBenefitConfirmDTO.getAic250().doubleValue() != 0.0D) {
/* 195 */       onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 196 */       onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 197 */       onceBenefitItemDTO.setAaa036("101940");
/* 198 */       benefitItemDTO = BenefitPayBS.getFixBenefitItem(onceBenefitItemDTO.getAaa036());
/* 199 */       onceBenefitItemDTO.setAaa037(benefitItemDTO.getAaa037());
/* 200 */       onceBenefitItemDTO.setAae019(enterPauseBenefitConfirmDTO.getAic250());
/* 201 */       onceBenefitItemDTO.setAae041(syscal.getPjym());
/* 202 */       onceBenefitItemDTO.setAae042(syscal.getPjym());
/* 203 */       onceBenefitItemDTO.setEac062(Long.valueOf(1L));
/* 204 */       onceBenefitItemDTO.setEac063(enterPauseBenefitConfirmDTO.getAic250());
/* 205 */       onceBenefitList.add(onceBenefitItemDTO);
/*     */     } 
/*     */     
/* 208 */     if (enterPauseBenefitConfirmDTO.getEic007().doubleValue() != 0.0D) {
/* 209 */       onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 210 */       onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 211 */       onceBenefitItemDTO.setAaa036("109030");
/* 212 */       benefitItemDTO = BenefitPayBS.getFixBenefitItem(onceBenefitItemDTO.getAaa036());
/* 213 */       onceBenefitItemDTO.setAaa037(benefitItemDTO.getAaa037());
/* 214 */       onceBenefitItemDTO.setAae019(enterPauseBenefitConfirmDTO.getEic007());
/* 215 */       onceBenefitItemDTO.setAae041(syscal.getPjym());
/* 216 */       onceBenefitItemDTO.setAae042(syscal.getPjym());
/* 217 */       onceBenefitItemDTO.setEac062(Long.valueOf(1L));
/* 218 */       onceBenefitItemDTO.setEac063(enterPauseBenefitConfirmDTO.getEic007());
/* 219 */       onceBenefitList.add(onceBenefitItemDTO);
/*     */     } 
/*     */ 
/*     */     
/* 223 */     if (enterPauseBenefitConfirmDTO.getEic008().doubleValue() != 0.0D) {
/* 224 */       onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 225 */       onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 226 */       onceBenefitItemDTO.setAaa036("109805");
/* 227 */       benefitItemDTO = BenefitPayBS.getFixBenefitItem(onceBenefitItemDTO.getAaa036());
/* 228 */       onceBenefitItemDTO.setAaa037(benefitItemDTO.getAaa037());
/* 229 */       onceBenefitItemDTO.setAae019(enterPauseBenefitConfirmDTO.getEic008());
/* 230 */       onceBenefitItemDTO.setAae041(syscal.getPjym());
/* 231 */       onceBenefitItemDTO.setAae042(syscal.getPjym());
/* 232 */       onceBenefitItemDTO.setEac062(Long.valueOf(1L));
/* 233 */       onceBenefitItemDTO.setEac063(enterPauseBenefitConfirmDTO.getEic008());
/* 234 */       onceBenefitList.add(onceBenefitItemDTO);
/*     */     } 
/*     */     
/* 237 */     if (enterPauseBenefitConfirmDTO.getEac063().doubleValue() != 0.0D) {
/* 238 */       onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 239 */       onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 240 */       onceBenefitItemDTO.setAaa036("101910");
/* 241 */       benefitItemDTO = BenefitPayBS.getFixBenefitItem(onceBenefitItemDTO.getAaa036());
/* 242 */       onceBenefitItemDTO.setAaa037(benefitItemDTO.getAaa037());
/* 243 */       onceBenefitItemDTO.setAae019(enterPauseBenefitConfirmDTO.getEac063());
/* 244 */       onceBenefitItemDTO.setAae041(syscal.getPjym());
/* 245 */       onceBenefitItemDTO.setAae042(syscal.getPjym());
/* 246 */       onceBenefitItemDTO.setEac062(Long.valueOf(1L));
/* 247 */       onceBenefitItemDTO.setEac063(enterPauseBenefitConfirmDTO.getEac063());
/* 248 */       onceBenefitList.add(onceBenefitItemDTO);
/*     */     } 
/*     */     
/* 251 */     OnceBenefitEventBS onceBenefitEventBS = new OnceBenefitEventBS();
/* 252 */     onceBenefitEventBS.setItems(onceBenefitList);
/*     */     
/* 254 */     OnceBenefitDTO onceBenefitDTO = new OnceBenefitDTO();
/* 255 */     BeanUtil.propertyCopy(benefitOncePaySaveDTO, onceBenefitDTO);
/* 256 */     onceBenefitDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 257 */     onceBenefitDTO.setEae003(benefitOncePaySaveDTO.getAae140());
/* 258 */     onceBenefitEventBS.setOnceBenefitDTO(onceBenefitDTO);
/* 259 */     onceBenefitEventBS.save();
/*     */     
/* 261 */     AuditManager.addAudit(aaz002);
/*     */     
/* 263 */     PrintManager.addBillPrint("JX02010249", "", "YWRZID " + aaz002 + " RYNM " + enterPauseBenefitConfirmDTO.getAac001(), true, 1);
/* 264 */     PrintManager.addBillPrint("JX02010088", "", "YWRZID " + aaz002, true, 2);
/* 265 */     PrintManager.addBillPrint("JX02010089", "", "YWRZID " + aaz002, true, 3);
/* 266 */     PrintManager.addBillPrint("JX02010090", "", "YWRZID " + aaz002, true, 4);
/*     */     
/* 268 */     return aaz002;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/* 276 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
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
/* 293 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\oldagemgmt\enterpausebenefitconfirm\EnterPauseBenefitConfirmVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
