/*     */ package WEB.com.insigma.siis.local.module.oldagemgmt.landspecialbenefit;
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
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitChangeDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitChangeEventBS;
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
/*     */ import com.insigma.siis.local.business.oldage.bs.EnterbenefitConfirmDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.LandSpecialBenefitBS;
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
/*     */ public class LandSpecialBenefitVS
/*     */   extends VSSupport
/*     */ {
/*     */   public RetireAdminAuditDTO canEnjoyFixBenefit(Long aac001, String param1) throws Exception {
/*  60 */     return (new LandSpecialBenefitBS()).canEnjoyFixBenefit(aac001, param1);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public BankAccountDTO getBankAcc(String aae136) throws AppException {
/*  70 */     return BankAccountPublic.getBankAcc(aae136);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<CalcRuleDTO> retrieveCalcRule(String aae140) throws AppException {
/*  78 */     return (new LandSpecialBenefitBS()).retrieveCalcRule(aae140);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public RecalDTO checkReCalc(Long aac001) throws AppException {
/*  88 */     return (new LandSpecialBenefitBS()).checkReCalc(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public CalcResultDTO calcBenefit(List<CalcRuleDTO> iaa1Lst) throws AppException {
/*  98 */     return (new LandSpecialBenefitBS()).calcBenefit(iaa1Lst);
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
/* 109 */     String aae140s = null;
/* 110 */     if (enterbenefitConfirmDTO.getParams().equals("RTTRMT_CALC_LAND")) {
/* 111 */       aae140s = "13";
/*     */     } else {
/* 113 */       aae140s = "16";
/*     */     } 
/*     */     
/* 116 */     SysCal syscal = new SysCal();
/*     */     
/* 118 */     Long aaz002 = BusinessLogBS.initializeBusLog("I10042", "2");
/* 119 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "IC09");
/* 120 */     Long aac001 = enterbenefitConfirmDTO.getAac001();
/* 121 */     String aae140 = enterbenefitConfirmDTO.getAae140();
/*     */     
/* 123 */     PersonnelCollectBS personnelCollectBS = new PersonnelCollectBS();
/* 124 */     PeopleInsuranceDTO personelDto = personnelCollectBS.getPersonInsureInfoByStatus(aac001, aae140);
/* 125 */     PeopleInsuranceDTO personelDto1 = personnelCollectBS.getPersonInsureInfoByStatus1(aac001, aae140s);
/*     */     
/* 127 */     LandSpecialBenefitBS landSpecialBenefitBS = new LandSpecialBenefitBS();
/* 128 */     enterbenefitConfirmDTO.setAaz159(personelDto.getAaz159());
/* 129 */     enterbenefitConfirmDTO.setAaz308(aaz308);
/* 130 */     enterbenefitConfirmDTO.setAae002(syscal.getPyym());
/* 131 */     enterbenefitConfirmDTO.setAaz002(aaz002);
/* 132 */     enterbenefitConfirmDTO.setAae199(enterbenefitConfirmDTO.getAaz001());
/* 133 */     if (enterbenefitConfirmDTO.getEie002() == null || !enterbenefitConfirmDTO.getEie002().equals("1")) {
/* 134 */       enterbenefitConfirmDTO.setEie002("0");
/*     */     }
/* 136 */     RelationDTO relationDTO = new RelationDTO();
/* 137 */     BeanUtil.propertyCopy(enterbenefitConfirmDTO, relationDTO);
/* 138 */     AcceptConfirmDTO ic09DTO = new AcceptConfirmDTO();
/* 139 */     BeanUtil.propertyCopy(enterbenefitConfirmDTO, ic09DTO);
/* 140 */     ic09DTO.setEkc002(new Long(0L));
/* 141 */     ic09DTO.setEac115("0");
/* 142 */     ic09DTO.setAic334(DateUtil.strDateToNum(enterbenefitConfirmDTO.getAic334s()));
/* 143 */     ic09DTO.setAaz101(enterbenefitConfirmDTO.getAaz001old());
/*     */     
/* 145 */     if (enterbenefitConfirmDTO.getEic020() != null && enterbenefitConfirmDTO.getEic020().intValue() != 0) {
/* 146 */       ic09DTO.setEic072("1");
/*     */     } else {
/* 148 */       Long num = BankAccountInfoBS.loadSJSBMonth(aac001);
/* 149 */       if (num.longValue() > 0L) {
/* 150 */         ic09DTO.setEic072("2");
/*     */       }
/*     */     } 
/*     */     
/* 154 */     landSpecialBenefitBS.setIc09DTO(ic09DTO);
/* 155 */     landSpecialBenefitBS.setRelationDTO(relationDTO);
/* 156 */     String jsonstr = enterbenefitConfirmDTO.getGridresultData();
/* 157 */     List<String> aaa036Lst = new ArrayList<String>();
/* 158 */     JSONArray jsonArray = JSONArray.fromObject(jsonstr);
/* 159 */     List<BenefitConfirmItemDTO> ac73ItemLst = new ArrayList<BenefitConfirmItemDTO>();
/* 160 */     for (int i = 0; i < jsonArray.size(); i++) {
/* 161 */       JSONObject jObj = jsonArray.getJSONObject(i);
/* 162 */       String aaa036 = jObj.getString("aaa036");
/* 163 */       Double aae019 = new Double(jObj.getString("eia008"));
/*     */       
/* 165 */       BenefitConfirmItemDTO benefitConfirmItemDTO = new BenefitConfirmItemDTO();
/* 166 */       benefitConfirmItemDTO.setAaz308(aaz308);
/* 167 */       benefitConfirmItemDTO.setAaa036(aaa036);
/* 168 */       benefitConfirmItemDTO.setAae019(aae019);
/* 169 */       if (aae019.doubleValue() != 0.0D) {
/* 170 */         ac73ItemLst.add(benefitConfirmItemDTO);
/*     */       }
/* 172 */       aaa036Lst.add(aaa036);
/*     */     } 
/* 174 */     landSpecialBenefitBS.setAc73ItemLst(ac73ItemLst);
/* 175 */     List<AcceptItemsDTO> iaa2ItemLst = new ArrayList<AcceptItemsDTO>();
/* 176 */     String iaa2Jsonstr = enterbenefitConfirmDTO.getIaa1data();
/* 177 */     JSONArray iaa2JsonArray = JSONArray.fromObject(iaa2Jsonstr);
/* 178 */     for (int j = 0; j < iaa2JsonArray.size(); j++) {
/* 179 */       JSONObject jObj = iaa2JsonArray.getJSONObject(j);
/* 180 */       AcceptItemsDTO eaa2DTO = new AcceptItemsDTO();
/* 181 */       eaa2DTO.setAaz308(aaz308);
/* 182 */       eaa2DTO.setEia003(jObj.getString("eia003"));
/* 183 */       eaa2DTO.setEia004(jObj.getString("eia004"));
/* 184 */       eaa2DTO.setEia008(jObj.getString("eia008"));
/* 185 */       iaa2ItemLst.add(eaa2DTO);
/*     */     } 
/* 187 */     landSpecialBenefitBS.setIaa2ItemLst(iaa2ItemLst);
/* 188 */     landSpecialBenefitBS.save();
/*     */     
/* 190 */     Long aaz308_acd7 = BusinessLogBS.initializeBusEvent(aaz002, "ACD7");
/* 191 */     BenefitChangeEventBS benefitChangeEventBS = new BenefitChangeEventBS();
/* 192 */     BenefitChangeDTO benefitChangeDTO = new BenefitChangeDTO();
/* 193 */     BeanUtil.propertyCopy(enterbenefitConfirmDTO, benefitChangeDTO);
/* 194 */     benefitChangeDTO.setAaz002(aaz002);
/* 195 */     benefitChangeDTO.setAaz308(aaz308_acd7);
/* 196 */     benefitChangeDTO.setAae002(syscal.getPyym());
/* 197 */     benefitChangeDTO.setEae003(aae140s);
/* 198 */     benefitChangeDTO.setEac059("1003");
/* 199 */     benefitChangeDTO.setEac060("100305");
/* 200 */     benefitChangeDTO.setAaz001(enterbenefitConfirmDTO.getAaz001old());
/* 201 */     benefitChangeDTO.setAaz159(personelDto1.getAaz159());
/* 202 */     benefitChangeDTO.setEac061(syscal.getPjym());
/* 203 */     benefitChangeEventBS.setBenefitChangeDTO(benefitChangeDTO);
/* 204 */     benefitChangeEventBS.save();
/*     */ 
/*     */     
/* 207 */     Long aaz308_once = BusinessLogBS.initializeBusEvent(aaz002, "ACD1");
/* 208 */     OnceBenefitEventBS onceBenefitEventBS = new OnceBenefitEventBS();
/* 209 */     List<OnceBenefitItemDTO> onceBenefitList = new ArrayList<OnceBenefitItemDTO>();
/* 210 */     for (int k = 0; k < ac73ItemLst.size(); k++) {
/* 211 */       String aaa036 = ((BenefitConfirmItemDTO)ac73ItemLst.get(k)).getAaa036();
/* 212 */       Double aae019 = ((BenefitConfirmItemDTO)ac73ItemLst.get(k)).getAae019();
/* 213 */       BenefitItemDTO benefitItemDTO = BenefitPayBS.getFixBenefitItem(aaa036);
/* 214 */       OnceBenefitItemDTO onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 215 */       onceBenefitItemDTO.setAaz308(aaz308_once);
/* 216 */       onceBenefitItemDTO.setAaa036(aaa036);
/* 217 */       onceBenefitItemDTO.setAae019(aae019);
/* 218 */       if (benefitItemDTO.getEae004().equals("1")) {
/* 219 */         if (aaa036.equals("101962")) {
/* 220 */           onceBenefitItemDTO.setAae041(Long.valueOf(201201L));
/* 221 */           onceBenefitItemDTO.setAae042(Long.valueOf(201201L));
/*     */         } else {
/* 223 */           onceBenefitItemDTO.setAae041(syscal.getPjym());
/* 224 */           onceBenefitItemDTO.setAae042(syscal.getPjym());
/*     */         } 
/*     */       }
/* 227 */       if (benefitItemDTO.getEae004().equals("0")) {
/* 228 */         if (aaa036.equals("103075") || aaa036.equals("103067") || aaa036.equals("103068")) {
/* 229 */           onceBenefitItemDTO.setAae041(Long.valueOf(201201L));
/*     */         } else {
/* 231 */           onceBenefitItemDTO.setAae041(enterbenefitConfirmDTO.getEae007());
/*     */         } 
/*     */       }
/* 234 */       onceBenefitItemDTO.setEac062(enterbenefitConfirmDTO.getEac062());
/* 235 */       Double eac062 = new Double(enterbenefitConfirmDTO.getEac062().longValue());
/* 236 */       onceBenefitItemDTO.setEac063(Double.valueOf(Arith.mul(enterbenefitConfirmDTO.getEac063().doubleValue(), eac062.doubleValue())));
/* 237 */       onceBenefitList.add(onceBenefitItemDTO);
/*     */     } 
/*     */     
/* 240 */     List<FixBenefitItemDTO> oldLst = BenefitPayBS.retrieveFixBenefitItems(aac001, aae140s);
/* 241 */     int flag = 0;
/* 242 */     List<FixBenefitItemDTO> aae019Lst = new ArrayList<FixBenefitItemDTO>(); int m;
/* 243 */     for (m = 0; m < oldLst.size(); m++) {
/* 244 */       String aaa036 = ((FixBenefitItemDTO)oldLst.get(m)).getAaa036();
/* 245 */       flag = 0;
/* 246 */       for (int n = 0; n < aaa036Lst.size(); n++) {
/* 247 */         if (aaa036.equals(aaa036Lst.get(n))) {
/* 248 */           flag = 1;
/*     */         }
/*     */       } 
/* 251 */       if (flag == 0) {
/* 252 */         aae019Lst.add(oldLst.get(m));
/*     */       }
/*     */     } 
/*     */ 
/*     */     
/* 257 */     for (m = 0; m < aae019Lst.size(); m++) {
/* 258 */       OnceBenefitItemDTO onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 259 */       onceBenefitItemDTO.setAaz308(aaz308_once);
/* 260 */       onceBenefitItemDTO.setAaa036(((FixBenefitItemDTO)aae019Lst.get(m)).getAaa036());
/* 261 */       onceBenefitItemDTO.setAae019(new Double(0.0D));
/* 262 */       onceBenefitItemDTO.setAae041(enterbenefitConfirmDTO.getEae007());
/* 263 */       onceBenefitItemDTO.setEac062(new Long(0L));
/* 264 */       onceBenefitItemDTO.setEac063(new Double(0.0D));
/* 265 */       onceBenefitList.add(onceBenefitItemDTO);
/*     */     } 
/*     */     
/* 268 */     onceBenefitEventBS.setItems(onceBenefitList);
/*     */     
/* 270 */     OnceBenefitDTO onceBenefitDTO = new OnceBenefitDTO();
/* 271 */     BeanUtil.propertyCopy(enterbenefitConfirmDTO, onceBenefitDTO);
/* 272 */     onceBenefitDTO.setAaz001(enterbenefitConfirmDTO.getAae199());
/* 273 */     onceBenefitDTO.setEae003(enterbenefitConfirmDTO.getAae140());
/* 274 */     onceBenefitDTO.setAaz308(aaz308_once);
/* 275 */     onceBenefitDTO.setEac046(enterbenefitConfirmDTO.getEac063());
/* 276 */     onceBenefitEventBS.setOnceBenefitDTO(onceBenefitDTO);
/* 277 */     onceBenefitEventBS.save();
/*     */     
/* 279 */     String eie001 = enterbenefitConfirmDTO.getEie001();
/* 280 */     if (eie001 == null || !eie001.equals("1"))
/*     */     {
/*     */       
/* 283 */       if (enterbenefitConfirmDTO.getParams().equals("RTTRMT_CALC_LAND")) {
/* 284 */         PrintManager.addBillPrint("JX02010111", "", "YWRZID " + aaz002 + " RYNM " + enterbenefitConfirmDTO.getAac001(), true, 1);
/*     */       } else {
/* 286 */         PrintManager.addBillPrint("JX02010110", "", "YWRZID " + aaz002 + " RYNM " + enterbenefitConfirmDTO.getAac001(), true, 1);
/*     */       } 
/*     */     }
/*     */ 
/*     */     
/* 291 */     AuditManager.addAudit(aaz002);
/*     */     
/* 293 */     return aaz002;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/* 300 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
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
/* 321 */     (new QmcbService()).qmcb_send(Long.valueOf(OpLogManager.getOpseno()));
/*     */     
/* 323 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\oldagemgmt\landspecialbenefit\LandSpecialBenefitVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
