/*     */ package WEB.com.insigma.siis.local.module.oldagemgmt.entergovbenefitconfirm;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.sys.print.PrintManager;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitConfirmItemDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ import com.insigma.siis.local.business.oldage.bs.AcceptConfirmSyzrDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.AcceptItemsDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.CalcResultDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.CalcRuleDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.EnterGovbenefitConfirmEventBS;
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
/*     */ public class EnterGovBenefitConfirmVS
/*     */   extends VSSupport
/*     */ {
/*     */   public RetireAdminAuditDTO canEnjoyFixBenefit(Long aac001, String param1) throws Exception {
/*  42 */     return (new EnterGovbenefitConfirmEventBS()).canEnjoyFixBenefit(aac001, 
/*  43 */         param1);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<CalcRuleDTO> retrieveCalcRule(String aae140) throws AppException {
/*  54 */     return (new EnterGovbenefitConfirmEventBS()).retrieveCalcRule(aae140);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public RecalDTO checkReCalc(Long aac001) throws AppException {
/*  65 */     return (new EnterGovbenefitConfirmEventBS()).checkReCalc(aac001);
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
/*     */   public CalcResultDTO calcBenefit(List<CalcRuleDTO> iaa1Lst) throws AppException {
/*  77 */     return (new EnterGovbenefitConfirmEventBS()).calcBenefit(iaa1Lst);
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
/*  88 */     return BankAccountPublic.getBankAcc(aae136);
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
/*     */   public Long save(EnterbenefitConfirmDTO enterbenefitConfirmDTO) throws AppException {
/* 102 */     Long aaz002 = BusinessLogBS.initializeBusLog("I10029", "2");
/* 103 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "IC11");
/*     */     
/* 105 */     SysCal syscal = new SysCal();
/* 106 */     enterbenefitConfirmDTO.setAaz308(aaz308);
/* 107 */     enterbenefitConfirmDTO.setAae002(syscal.getPyym());
/* 108 */     enterbenefitConfirmDTO.setAaz002(aaz002);
/*     */     
/* 110 */     if (enterbenefitConfirmDTO.getEie002() == null || 
/* 111 */       !enterbenefitConfirmDTO.getEie002().equals("1")) {
/* 112 */       enterbenefitConfirmDTO.setEie002("0");
/*     */     }
/*     */     
/* 115 */     RelationDTO relationDTO = new RelationDTO();
/* 116 */     BeanUtil.propertyCopy(enterbenefitConfirmDTO, relationDTO);
/*     */     
/* 118 */     EnterGovbenefitConfirmEventBS enterbenefitConfirmEventBS = new EnterGovbenefitConfirmEventBS();
/* 119 */     AcceptConfirmSyzrDTO ic09DTO = new AcceptConfirmSyzrDTO();
/* 120 */     BeanUtil.propertyCopy(enterbenefitConfirmDTO, ic09DTO);
/* 121 */     ic09DTO.setEkc002(new Long(0L));
/* 122 */     ic09DTO.setEac115("0");
/* 123 */     ic09DTO.setAic334(DateUtil.strDateToNum(
/* 124 */           enterbenefitConfirmDTO.getAic334s()));
/* 125 */     if (enterbenefitConfirmDTO.getEic020() != null && 
/* 126 */       enterbenefitConfirmDTO.getEic020().intValue() != 0) {
/* 127 */       ic09DTO.setEic072("1");
/*     */     }
/*     */ 
/*     */     
/* 131 */     List<BenefitConfirmItemDTO> ac73ItemLst = new ArrayList<BenefitConfirmItemDTO>();
/* 132 */     List<String> aaa036Lst = new ArrayList<String>();
/*     */     
/* 134 */     String jsonstr = enterbenefitConfirmDTO.getGridresultData();
/* 135 */     JSONArray jsonArray = JSONArray.fromObject(jsonstr);
/* 136 */     for (int i = 0; i < jsonArray.size(); i++) {
/* 137 */       JSONObject jObj = jsonArray.getJSONObject(i);
/* 138 */       String aaa036 = jObj.getString("aaa036");
/* 139 */       Double aae019 = new Double(jObj.getString("eia008"));
/* 140 */       BenefitConfirmItemDTO benefitConfirmItemDTO = new BenefitConfirmItemDTO();
/* 141 */       benefitConfirmItemDTO.setAaz308(aaz308);
/* 142 */       benefitConfirmItemDTO.setAaa036(aaa036);
/* 143 */       benefitConfirmItemDTO.setAae019(aae019);
/* 144 */       if (aae019.doubleValue() != 0.0D) {
/* 145 */         ac73ItemLst.add(benefitConfirmItemDTO);
/*     */       }
/* 147 */       aaa036Lst.add(aaa036);
/*     */     } 
/*     */     
/* 150 */     String jsonstr1 = enterbenefitConfirmDTO.getGridconData();
/* 151 */     JSONArray jsonArray1 = JSONArray.fromObject(jsonstr1);
/* 152 */     for (int j = 0; j < jsonArray1.size(); j++) {
/* 153 */       JSONObject jObj = jsonArray1.getJSONObject(j);
/* 154 */       String aaa036 = jObj.getString("aaa036");
/* 155 */       Double aae019 = new Double(jObj.getString("eia008"));
/* 156 */       BenefitConfirmItemDTO benefitConfirmItemDTO = new BenefitConfirmItemDTO();
/* 157 */       benefitConfirmItemDTO.setAaz308(aaz308);
/* 158 */       benefitConfirmItemDTO.setAaa036(aaa036);
/* 159 */       benefitConfirmItemDTO.setAae019(aae019);
/* 160 */       if (aae019.doubleValue() != 0.0D) {
/* 161 */         ac73ItemLst.add(benefitConfirmItemDTO);
/*     */       }
/* 163 */       aaa036Lst.add(aaa036);
/*     */     } 
/* 165 */     enterbenefitConfirmEventBS.setIc09DTO(ic09DTO);
/* 166 */     enterbenefitConfirmEventBS.setRelationDTO(relationDTO);
/* 167 */     enterbenefitConfirmEventBS.setAc73ItemLst(ac73ItemLst);
/*     */     
/* 169 */     List<AcceptItemsDTO> iaa2ItemLst = new ArrayList<AcceptItemsDTO>();
/* 170 */     String iaa2Jsonstr = enterbenefitConfirmDTO.getIaa1data();
/* 171 */     JSONArray iaa2JsonArray = JSONArray.fromObject(iaa2Jsonstr);
/* 172 */     for (int k = 0; k < iaa2JsonArray.size(); k++) {
/* 173 */       JSONObject jObj = iaa2JsonArray.getJSONObject(k);
/* 174 */       AcceptItemsDTO eaa2DTO = new AcceptItemsDTO();
/* 175 */       eaa2DTO.setAaz308(aaz308);
/* 176 */       eaa2DTO.setEia003(jObj.getString("eia003"));
/* 177 */       eaa2DTO.setEia004(jObj.getString("eia004"));
/* 178 */       eaa2DTO.setEia008(jObj.getString("eia008"));
/* 179 */       iaa2ItemLst.add(eaa2DTO);
/*     */     } 
/* 181 */     enterbenefitConfirmEventBS.setIaa2ItemLst(iaa2ItemLst);
/* 182 */     enterbenefitConfirmEventBS.save();
/*     */     
/* 184 */     Long aic162 = new Long((DateUtil.getYM(
/* 185 */           enterbenefitConfirmDTO.getAic162()).intValue() / 100));
/* 186 */     Long eic020 = enterbenefitConfirmDTO.getEic020();
/* 187 */     if (eic020 != null && eic020.longValue() > 0L) {
/* 188 */       PrintManager.addBillPrint("JX02010242", "", "YWRZID " + aaz002 + 
/* 189 */           " RYNM " + enterbenefitConfirmDTO.getAac001(), true, 1);
/* 190 */       if (aic162 != null && aic162.longValue() < 2006L) {
/* 191 */         PrintManager.addBillPrint("JX02010057", "", "YWRZID " + aaz002, 
/* 192 */             true, 2);
/* 193 */       } else if (aic162 != null && aic162.longValue() == 2006L) {
/* 194 */         PrintManager.addBillPrint("JX02010057", "", "YWRZID " + aaz002, 
/* 195 */             true, 2);
/* 196 */       } else if (aic162 != null && aic162.longValue() > 2010L) {
/* 197 */         PrintManager.addBillPrint("JX02010100", "", "YWRZID " + aaz002, 
/* 198 */             true, 2);
/*     */       } else {
/* 200 */         PrintManager.addBillPrint("JX02010057", "", "YWRZID " + aaz002, 
/* 201 */             true, 2);
/*     */       }
/*     */     
/* 204 */     } else if (aic162 != null && aic162.longValue() < 2006L) {
/* 205 */       PrintManager.addBillPrint("JX02010058", "", "YWRZID " + aaz002 + 
/* 206 */           " RYNM " + enterbenefitConfirmDTO.getAac001(), true, 
/* 207 */           1);
/* 208 */       PrintManager.addBillPrint("JX02010057", "", "YWRZID " + aaz002, 
/* 209 */           true, 2);
/* 210 */     } else if (aic162 != null && aic162.longValue() == 2006L) {
/* 211 */       PrintManager.addBillPrint("JX02010059", "", "YWRZID " + aaz002 + 
/* 212 */           " RYNM " + enterbenefitConfirmDTO.getAac001(), true, 
/* 213 */           1);
/* 214 */       PrintManager.addBillPrint("JX02010057", "", "YWRZID " + aaz002, 
/* 215 */           true, 2);
/* 216 */     } else if (aic162 != null && aic162.longValue() > 2010L) {
/* 217 */       PrintManager.addBillPrint("JX02010237", "", "YWRZID " + aaz002 + 
/* 218 */           " RYNM " + enterbenefitConfirmDTO.getAac001(), true, 
/* 219 */           1);
/* 220 */       PrintManager.addBillPrint("JX02010100", "", "YWRZID " + aaz002, 
/* 221 */           true, 2);
/*     */     } else {
/* 223 */       PrintManager.addBillPrint("JX02010056", "", "YWRZID " + aaz002 + 
/* 224 */           " RYNM " + enterbenefitConfirmDTO.getAac001(), true, 
/* 225 */           1);
/* 226 */       PrintManager.addBillPrint("JX02010057", "", "YWRZID " + aaz002, 
/* 227 */           true, 2);
/*     */     } 
/*     */     
/* 230 */     AuditManager.addAudit(aaz002);
/* 231 */     return aaz002;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/* 240 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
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
/* 254 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\oldagemgmt\entergovbenefitconfirm\EnterGovBenefitConfirmVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
