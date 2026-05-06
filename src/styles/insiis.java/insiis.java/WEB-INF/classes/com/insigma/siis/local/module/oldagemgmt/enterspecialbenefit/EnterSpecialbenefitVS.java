/*     */ package WEB.com.insigma.siis.local.module.oldagemgmt.enterspecialbenefit;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.sys.oplog.OpLogManager;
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
/*     */ import com.insigma.siis.local.business.oldage.bs.EnterSpecialbenefitBS;
/*     */ import com.insigma.siis.local.business.oldage.bs.EnterbenefitConfirmDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.RecalDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.RelationDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.RetireAdminAuditDTO;
/*     */ import com.insigma.siis.local.common.BankAccount.BankAccountDTO;
/*     */ import com.insigma.siis.local.common.BankAccount.BankAccountPublic;
/*     */ import com.insigma.siis.local.common.qmcb.QmcbService;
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
/*     */ 
/*     */ 
/*     */ public class EnterSpecialbenefitVS
/*     */   extends VSSupport
/*     */ {
/*     */   public RetireAdminAuditDTO canEnjoyFixBenefit(Long aac001, String param1) throws Exception {
/*  60 */     return (new EnterSpecialbenefitBS()).canEnjoyFixBenefit(aac001, param1);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<CalcRuleDTO> retrieveCalcRule(String aae140) throws AppException {
/*  69 */     return (new EnterSpecialbenefitBS()).retrieveCalcRule(aae140);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public RecalDTO checkReCalc(Long aac001) throws AppException {
/*  78 */     return (new EnterSpecialbenefitBS()).checkReCalc(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public CalcResultDTO calcBenefit(List<CalcRuleDTO> iaa1Lst) throws AppException {
/*  87 */     return (new EnterSpecialbenefitBS()).calcBenefit(iaa1Lst);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public BankAccountDTO getBankAcc(String aae136) throws AppException {
/*  98 */     return BankAccountPublic.getBankAcc(aae136);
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
/* 109 */     SysCal syscal = new SysCal();
/*     */     
/* 111 */     Long aaz002 = null;
/* 112 */     if (enterbenefitConfirmDTO.getParams().equals("RTTRMT_CALC_SPEC")) {
/* 113 */       aaz002 = BusinessLogBS.initializeBusLog("I10038", "2");
/*     */     } else {
/* 115 */       aaz002 = BusinessLogBS.initializeBusLog("I10039", "2");
/*     */     } 
/*     */     
/* 118 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "IC09");
/* 119 */     Long aac001 = enterbenefitConfirmDTO.getAac001();
/* 120 */     String aae140 = enterbenefitConfirmDTO.getAae140();
/*     */     
/* 122 */     PersonnelCollectBS personnelCollectBS = new PersonnelCollectBS();
/* 123 */     PeopleInsuranceDTO personelDto = personnelCollectBS.getPersonInsureInfoByStatus(aac001, aae140);
/*     */     
/* 125 */     enterbenefitConfirmDTO.setAaz159(personelDto.getAaz159());
/* 126 */     enterbenefitConfirmDTO.setAaz308(aaz308);
/* 127 */     enterbenefitConfirmDTO.setAae002(syscal.getPyym());
/* 128 */     enterbenefitConfirmDTO.setAaz002(aaz002);
/* 129 */     enterbenefitConfirmDTO.setAae199(enterbenefitConfirmDTO.getAaz001());
/* 130 */     if (enterbenefitConfirmDTO.getEie002() == null || !enterbenefitConfirmDTO.getEie002().equals("1")) {
/* 131 */       enterbenefitConfirmDTO.setEie002("0");
/*     */     }
/* 133 */     RelationDTO relationDTO = new RelationDTO();
/* 134 */     BeanUtil.propertyCopy(enterbenefitConfirmDTO, relationDTO);
/* 135 */     EnterSpecialbenefitBS enterSpecialbenefitBS = new EnterSpecialbenefitBS();
/* 136 */     AcceptConfirmDTO ic09DTO = new AcceptConfirmDTO();
/* 137 */     BeanUtil.propertyCopy(enterbenefitConfirmDTO, ic09DTO);
/* 138 */     ic09DTO.setEkc002(new Long(0L));
/* 139 */     ic09DTO.setEac115("0");
/* 140 */     ic09DTO.setAic334(DateUtil.strDateToNum(enterbenefitConfirmDTO.getAic334s()));
/*     */     
/* 142 */     if (enterbenefitConfirmDTO.getEic020() != null && enterbenefitConfirmDTO.getEic020().intValue() != 0) {
/* 143 */       ic09DTO.setEic072("1");
/*     */     } else {
/* 145 */       Long num = BankAccountInfoBS.loadSJSBMonth(aac001);
/* 146 */       if (num.longValue() > 0L) {
/* 147 */         ic09DTO.setEic072("2");
/*     */       }
/*     */     } 
/*     */     
/* 151 */     enterSpecialbenefitBS.setIc09DTO(ic09DTO);
/* 152 */     enterSpecialbenefitBS.setRelationDTO(relationDTO);
/* 153 */     String jsonstr = enterbenefitConfirmDTO.getGridresultData();
/* 154 */     List<String> aaa036Lst = new ArrayList<String>();
/* 155 */     JSONArray jsonArray = JSONArray.fromObject(jsonstr);
/* 156 */     List<BenefitConfirmItemDTO> ac73ItemLst = new ArrayList<BenefitConfirmItemDTO>();
/* 157 */     for (int i = 0; i < jsonArray.size(); i++) {
/* 158 */       JSONObject jObj = jsonArray.getJSONObject(i);
/* 159 */       String aaa036 = jObj.getString("aaa036");
/* 160 */       Double aae019 = new Double(jObj.getString("eia008"));
/*     */       
/* 162 */       BenefitConfirmItemDTO benefitConfirmItemDTO = new BenefitConfirmItemDTO();
/* 163 */       benefitConfirmItemDTO.setAaz308(aaz308);
/* 164 */       benefitConfirmItemDTO.setAaa036(aaa036);
/* 165 */       benefitConfirmItemDTO.setAae019(aae019);
/* 166 */       if (aae019.doubleValue() != 0.0D) {
/* 167 */         ac73ItemLst.add(benefitConfirmItemDTO);
/*     */       }
/* 169 */       aaa036Lst.add(aaa036);
/*     */     } 
/* 171 */     enterSpecialbenefitBS.setAc73ItemLst(ac73ItemLst);
/* 172 */     List<AcceptItemsDTO> iaa2ItemLst = new ArrayList<AcceptItemsDTO>();
/* 173 */     String iaa2Jsonstr = enterbenefitConfirmDTO.getIaa1data();
/* 174 */     JSONArray iaa2JsonArray = JSONArray.fromObject(iaa2Jsonstr);
/* 175 */     for (int j = 0; j < iaa2JsonArray.size(); j++) {
/* 176 */       JSONObject jObj = iaa2JsonArray.getJSONObject(j);
/* 177 */       AcceptItemsDTO eaa2DTO = new AcceptItemsDTO();
/* 178 */       eaa2DTO.setAaz308(aaz308);
/* 179 */       eaa2DTO.setEia003(jObj.getString("eia003"));
/* 180 */       eaa2DTO.setEia004(jObj.getString("eia004"));
/* 181 */       eaa2DTO.setEia008(jObj.getString("eia008"));
/* 182 */       iaa2ItemLst.add(eaa2DTO);
/*     */     } 
/* 184 */     enterSpecialbenefitBS.setIaa2ItemLst(iaa2ItemLst);
/* 185 */     enterSpecialbenefitBS.save();
/*     */ 
/*     */ 
/*     */     
/* 189 */     Long aaz308_once = BusinessLogBS.initializeBusEvent(aaz002, "ACD1");
/* 190 */     OnceBenefitEventBS onceBenefitEventBS = new OnceBenefitEventBS();
/* 191 */     List<OnceBenefitItemDTO> onceBenefitList = new ArrayList<OnceBenefitItemDTO>();
/* 192 */     for (int k = 0; k < ac73ItemLst.size(); k++) {
/* 193 */       String aaa036 = ((BenefitConfirmItemDTO)ac73ItemLst.get(k)).getAaa036();
/* 194 */       Double aae019 = ((BenefitConfirmItemDTO)ac73ItemLst.get(k)).getAae019();
/* 195 */       BenefitItemDTO benefitItemDTO = BenefitPayBS.getFixBenefitItem(aaa036);
/* 196 */       OnceBenefitItemDTO onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 197 */       onceBenefitItemDTO.setAaz308(aaz308_once);
/* 198 */       onceBenefitItemDTO.setAaa036(aaa036);
/* 199 */       onceBenefitItemDTO.setAae019(aae019);
/* 200 */       if (benefitItemDTO.getEae004().equals("1")) {
/* 201 */         if (aaa036.equals("101962")) {
/* 202 */           onceBenefitItemDTO.setAae041(Long.valueOf(201201L));
/* 203 */           onceBenefitItemDTO.setAae042(Long.valueOf(201201L));
/*     */         } else {
/* 205 */           onceBenefitItemDTO.setAae041(syscal.getPjym());
/* 206 */           onceBenefitItemDTO.setAae042(syscal.getPjym());
/*     */         } 
/*     */       }
/* 209 */       if (benefitItemDTO.getEae004().equals("0")) {
/* 210 */         if (aaa036.equals("103075") || aaa036.equals("103067") || aaa036.equals("103068")) {
/* 211 */           onceBenefitItemDTO.setAae041(Long.valueOf(201201L));
/*     */         } else {
/* 213 */           onceBenefitItemDTO.setAae041(enterbenefitConfirmDTO.getEae007());
/*     */         } 
/*     */       }
/* 216 */       onceBenefitItemDTO.setEac062(enterbenefitConfirmDTO.getEac062());
/* 217 */       Double eac062 = new Double(enterbenefitConfirmDTO.getEac062().longValue());
/* 218 */       onceBenefitItemDTO.setEac063(Double.valueOf(Arith.mul(enterbenefitConfirmDTO.getEac063().doubleValue(), eac062.doubleValue())));
/* 219 */       onceBenefitList.add(onceBenefitItemDTO);
/*     */     } 
/*     */     
/* 222 */     List<FixBenefitItemDTO> oldLst = BenefitPayBS.retrieveHistoryItems(aac001, enterbenefitConfirmDTO.getAae140());
/* 223 */     int flag = 0;
/* 224 */     List<FixBenefitItemDTO> aae019Lst = new ArrayList<FixBenefitItemDTO>(); int m;
/* 225 */     for (m = 0; m < oldLst.size(); m++) {
/* 226 */       String aaa036 = ((FixBenefitItemDTO)oldLst.get(m)).getAaa036();
/* 227 */       flag = 0;
/* 228 */       for (int n = 0; n < aaa036Lst.size(); n++) {
/* 229 */         if (aaa036.equals(aaa036Lst.get(n))) {
/* 230 */           flag = 1;
/*     */         }
/*     */       } 
/* 233 */       if (flag == 0) {
/* 234 */         aae019Lst.add(oldLst.get(m));
/*     */       }
/*     */     } 
/*     */ 
/*     */     
/* 239 */     for (m = 0; m < aae019Lst.size(); m++) {
/* 240 */       OnceBenefitItemDTO onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 241 */       onceBenefitItemDTO.setAaz308(aaz308_once);
/* 242 */       onceBenefitItemDTO.setAaa036(((FixBenefitItemDTO)aae019Lst.get(m)).getAaa036());
/* 243 */       onceBenefitItemDTO.setAae019(new Double(0.0D));
/* 244 */       onceBenefitItemDTO.setAae041(enterbenefitConfirmDTO.getEae007());
/* 245 */       onceBenefitItemDTO.setEac062(new Long(0L));
/* 246 */       onceBenefitItemDTO.setEac063(new Double(0.0D));
/* 247 */       onceBenefitList.add(onceBenefitItemDTO);
/*     */     } 
/*     */     
/* 250 */     onceBenefitEventBS.setItems(onceBenefitList);
/*     */     
/* 252 */     OnceBenefitDTO onceBenefitDTO = new OnceBenefitDTO();
/* 253 */     BeanUtil.propertyCopy(enterbenefitConfirmDTO, onceBenefitDTO);
/* 254 */     onceBenefitDTO.setAaz001(enterbenefitConfirmDTO.getAae199());
/* 255 */     onceBenefitDTO.setEae003(enterbenefitConfirmDTO.getAae140());
/* 256 */     onceBenefitDTO.setAaz308(aaz308_once);
/* 257 */     onceBenefitDTO.setEac046(enterbenefitConfirmDTO.getEac063());
/* 258 */     onceBenefitEventBS.setOnceBenefitDTO(onceBenefitDTO);
/* 259 */     onceBenefitEventBS.save();
/*     */     
/* 261 */     String eie001 = enterbenefitConfirmDTO.getEie001();
/* 262 */     if (eie001 == null || !eie001.equals("1"))
/*     */     {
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
/* 277 */       PrintManager.addBillPrint("JX02010236", "", " YWRZID " + aaz002 + " RYNM " + enterbenefitConfirmDTO.getAac001(), true, 1);
/*     */     }
/*     */ 
/*     */ 
/*     */     
/* 282 */     AuditManager.addAudit(aaz002);
/* 283 */     return aaz002;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/* 290 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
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
/* 307 */     (new QmcbService()).qmcb_send(Long.valueOf(OpLogManager.getOpseno()));
/*     */     
/* 309 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\oldagemgmt\enterspecialbenefit\EnterSpecialbenefitVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
