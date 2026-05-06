/*     */ package WEB.com.insigma.siis.local.module.oldagemgmt.entergovcompanybenefit;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.sys.print.PrintManager;
/*     */ import com.insigma.odin.framework.util.Arith;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PeopleInsuranceDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20ac25;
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
/*     */ import com.insigma.siis.local.business.oldage.bs.AcceptConfirmSyzrDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.AcceptItemsDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.CalcResultDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.CalcRuleDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.EnterGovBenefitVerifyBS;
/*     */ import com.insigma.siis.local.business.oldage.bs.EnterGovbenefitConfirmEventBS;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class EnterGovCompanyBenefitVS
/*     */   extends VSSupport
/*     */ {
/*     */   public RetireAdminAuditDTO canEnjoyFixBenefit(Long aac001, String param1) throws Exception {
/*  60 */     return (new EnterGovbenefitConfirmEventBS()).canEnjoyFixBenefit(aac001, param1);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<CalcRuleDTO> retrieveCalcRule(String aae140) throws AppException {
/*  69 */     return (new EnterGovbenefitConfirmEventBS()).retrieveCalcRule(aae140);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public RecalDTO checkReCalc(Long aac001) throws AppException {
/*  79 */     return (new EnterGovbenefitConfirmEventBS()).checkReCalc(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public CalcResultDTO calcBenefit(List<CalcRuleDTO> iaa1Lst) throws AppException {
/*  89 */     return (new EnterGovbenefitConfirmEventBS()).calcBenefit(iaa1Lst);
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
/* 101 */     Long aaz002 = BusinessLogBS.initializeBusLog("I10029", "2");
/* 102 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "IC11");
/*     */     
/* 104 */     SysCal syscal = new SysCal();
/* 105 */     enterbenefitConfirmDTO.setAaz308(aaz308);
/* 106 */     enterbenefitConfirmDTO.setAae002(syscal.getPyym());
/* 107 */     enterbenefitConfirmDTO.setAaz002(aaz002);
/*     */     
/* 109 */     if (enterbenefitConfirmDTO.getEie002() == null || !enterbenefitConfirmDTO.getEie002().equals("1")) {
/* 110 */       enterbenefitConfirmDTO.setEie002("0");
/*     */     }
/*     */     
/* 113 */     RelationDTO relationDTO = new RelationDTO();
/* 114 */     BeanUtil.propertyCopy(enterbenefitConfirmDTO, relationDTO);
/*     */     
/* 116 */     EnterGovbenefitConfirmEventBS enterbenefitConfirmEventBS = new EnterGovbenefitConfirmEventBS();
/* 117 */     AcceptConfirmSyzrDTO ic09DTO = new AcceptConfirmSyzrDTO();
/* 118 */     BeanUtil.propertyCopy(enterbenefitConfirmDTO, ic09DTO);
/* 119 */     ic09DTO.setEkc002(new Long(0L));
/* 120 */     ic09DTO.setEac115("0");
/* 121 */     ic09DTO.setAic334(DateUtil.strDateToNum(enterbenefitConfirmDTO.getAic334s()));
/* 122 */     if (enterbenefitConfirmDTO.getEic020() != null && enterbenefitConfirmDTO.getEic020().intValue() != 0) {
/* 123 */       ic09DTO.setEic072("1");
/*     */     }
/*     */ 
/*     */ 
/*     */     
/* 128 */     List<BenefitConfirmItemDTO> ac73ItemLst = new ArrayList<BenefitConfirmItemDTO>();
/* 129 */     List<String> aaa036Lst = new ArrayList<String>();
/*     */     
/* 131 */     String jsonstr = enterbenefitConfirmDTO.getGridresultData();
/* 132 */     JSONArray jsonArray = JSONArray.fromObject(jsonstr);
/* 133 */     for (int i = 0; i < jsonArray.size(); i++) {
/* 134 */       JSONObject jObj = jsonArray.getJSONObject(i);
/* 135 */       String aaa036 = jObj.getString("aaa036");
/* 136 */       Double aae019 = new Double(jObj.getString("eia008"));
/* 137 */       BenefitConfirmItemDTO benefitConfirmItemDTO = new BenefitConfirmItemDTO();
/* 138 */       benefitConfirmItemDTO.setAaz308(aaz308);
/* 139 */       benefitConfirmItemDTO.setAaa036(aaa036);
/* 140 */       benefitConfirmItemDTO.setAae019(aae019);
/* 141 */       if (aae019.doubleValue() != 0.0D) {
/* 142 */         ac73ItemLst.add(benefitConfirmItemDTO);
/*     */       }
/* 144 */       aaa036Lst.add(aaa036);
/*     */     } 
/*     */     
/* 147 */     String jsonstr1 = enterbenefitConfirmDTO.getGridconData();
/* 148 */     JSONArray jsonArray1 = JSONArray.fromObject(jsonstr1);
/* 149 */     for (int j = 0; j < jsonArray1.size(); j++) {
/* 150 */       JSONObject jObj = jsonArray1.getJSONObject(j);
/* 151 */       String aaa036 = jObj.getString("aaa036");
/* 152 */       Double aae019 = new Double(jObj.getString("eia008"));
/* 153 */       BenefitConfirmItemDTO benefitConfirmItemDTO = new BenefitConfirmItemDTO();
/* 154 */       benefitConfirmItemDTO.setAaz308(aaz308);
/* 155 */       benefitConfirmItemDTO.setAaa036(aaa036);
/* 156 */       benefitConfirmItemDTO.setAae019(aae019);
/* 157 */       if (aae019.doubleValue() != 0.0D) {
/* 158 */         ac73ItemLst.add(benefitConfirmItemDTO);
/*     */       }
/* 160 */       aaa036Lst.add(aaa036);
/*     */     } 
/*     */     
/* 163 */     enterbenefitConfirmEventBS.setIc09DTO(ic09DTO);
/* 164 */     enterbenefitConfirmEventBS.setRelationDTO(relationDTO);
/* 165 */     enterbenefitConfirmEventBS.setAc73ItemLst(ac73ItemLst);
/*     */     
/* 167 */     List<AcceptItemsDTO> iaa2ItemLst = new ArrayList<AcceptItemsDTO>();
/* 168 */     String iaa2Jsonstr = enterbenefitConfirmDTO.getIaa1data();
/* 169 */     JSONArray iaa2JsonArray = JSONArray.fromObject(iaa2Jsonstr);
/* 170 */     for (int k = 0; k < iaa2JsonArray.size(); k++) {
/* 171 */       JSONObject jObj = iaa2JsonArray.getJSONObject(k);
/* 172 */       AcceptItemsDTO eaa2DTO = new AcceptItemsDTO();
/* 173 */       eaa2DTO.setAaz308(aaz308);
/* 174 */       eaa2DTO.setEia003(jObj.getString("eia003"));
/* 175 */       eaa2DTO.setEia004(jObj.getString("eia004"));
/* 176 */       eaa2DTO.setEia008(jObj.getString("eia008"));
/* 177 */       iaa2ItemLst.add(eaa2DTO);
/*     */     } 
/* 179 */     enterbenefitConfirmEventBS.setIaa2ItemLst(iaa2ItemLst);
/* 180 */     enterbenefitConfirmEventBS.save();
/*     */     
/* 182 */     aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "IC09");
/* 183 */     EnterGovBenefitVerifyBS enterGovBenefitVerifyBS = new EnterGovBenefitVerifyBS();
/* 184 */     AcceptConfirmSyzrDTO acceptConfirmSyzrDTO = enterGovBenefitVerifyBS
/* 185 */       .loadIC11(enterbenefitConfirmDTO.getAac001(), enterbenefitConfirmDTO.getAae140());
/* 186 */     PersonnelCollectBS personnelCollectBS = new PersonnelCollectBS();
/* 187 */     PeopleInsuranceDTO personelDto = personnelCollectBS
/* 188 */       .getPersonInsureInfoByStatus1(enterbenefitConfirmDTO.getAac001(), acceptConfirmSyzrDTO.getAae140s());
/* 189 */     double eic010 = acceptConfirmSyzrDTO.getEic010().doubleValue();
/* 190 */     acceptConfirmSyzrDTO.setEic010(null);
/* 191 */     AcceptConfirmDTO ic09DTO_new = new AcceptConfirmDTO();
/* 192 */     BeanUtil.propertyCopy(acceptConfirmSyzrDTO, ic09DTO_new);
/* 193 */     ic09DTO_new.setAaz308(aaz308);
/* 194 */     ic09DTO_new.setAae002(syscal.getPyym());
/* 195 */     ic09DTO_new.setAaz002(aaz002);
/* 196 */     ic09DTO_new.setAaz001(((Ac20ac25)personelDto.getAc20List().get(0)).getAaz001());
/* 197 */     ic09DTO_new.setAae199(((Ac20ac25)personelDto.getAc20List().get(0)).getAaz001());
/* 198 */     ic09DTO_new.setAaz159(personelDto.getAaz159());
/* 199 */     ic09DTO_new.setAae140(acceptConfirmSyzrDTO.getAae140s());
/*     */     
/* 201 */     if (enterbenefitConfirmDTO.getAae140().equals("11")) {
/* 202 */       ic09DTO.setAic165(acceptConfirmSyzrDTO.getAic165s());
/* 203 */       ic09DTO.setEic009(Double.valueOf(eic010));
/* 204 */       ic09DTO.setAic166(acceptConfirmSyzrDTO.getAic169());
/* 205 */       ic09DTO.setAic167(acceptConfirmSyzrDTO.getAic167s());
/* 206 */       ic09DTO.setEac062(acceptConfirmSyzrDTO.getEac066());
/* 207 */       ic09DTO.setEac063(acceptConfirmSyzrDTO.getEac067());
/*     */     } 
/*     */     
/* 210 */     enterGovBenefitVerifyBS.setIc09DTO(ic09DTO_new);
/*     */ 
/*     */     
/* 213 */     RelationDTO relationDTO_new = new RelationDTO();
/* 214 */     BeanUtil.propertyCopy(acceptConfirmSyzrDTO, relationDTO_new);
/* 215 */     relationDTO_new.setAaz308(aaz308);
/* 216 */     enterGovBenefitVerifyBS.setRelationDTO(relationDTO_new);
/* 217 */     enterGovBenefitVerifyBS.setAc73ItemLst(acceptConfirmSyzrDTO.getAc73Item());
/* 218 */     enterGovBenefitVerifyBS.save();
/*     */     
/* 220 */     List<String> aaa036Lst_new = new ArrayList<String>();
/* 221 */     for (BenefitConfirmItemDTO dto : acceptConfirmSyzrDTO.getAc73Item()) {
/* 222 */       aaa036Lst_new.add(dto.getAaa036());
/*     */     }
/*     */ 
/*     */ 
/*     */     
/* 227 */     Long aaz308_once = BusinessLogBS.initializeBusEvent(aaz002, "ACD1");
/* 228 */     OnceBenefitEventBS onceBenefitEventBS = new OnceBenefitEventBS();
/* 229 */     List<OnceBenefitItemDTO> onceBenefitList = new ArrayList<OnceBenefitItemDTO>();
/* 230 */     for (int m = 0; m < acceptConfirmSyzrDTO.getAc73Item().size(); m++) {
/* 231 */       String aaa036 = ((BenefitConfirmItemDTO)acceptConfirmSyzrDTO.getAc73Item().get(m)).getAaa036();
/* 232 */       Double aae019 = ((BenefitConfirmItemDTO)acceptConfirmSyzrDTO.getAc73Item().get(m)).getAae019();
/* 233 */       BenefitItemDTO benefitItemDTO = BenefitPayBS.getFixBenefitItem(aaa036);
/* 234 */       OnceBenefitItemDTO onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 235 */       onceBenefitItemDTO.setAaz308(aaz308_once);
/* 236 */       onceBenefitItemDTO.setAaa036(aaa036);
/* 237 */       onceBenefitItemDTO.setAae019(aae019);
/* 238 */       if (benefitItemDTO.getEae004().equals("1")) {
/* 239 */         onceBenefitItemDTO.setAae041(syscal.getPjym());
/* 240 */         onceBenefitItemDTO.setAae042(syscal.getPjym());
/*     */       } 
/*     */       
/* 243 */       if (benefitItemDTO.getEae004().equals("0")) {
/* 244 */         if ((aaa036.equals("119064") || aaa036.equals("119065") || aaa036.equals("105041") || aaa036.equals("105042")) && ic09DTO.getEae007().longValue() < 201101L) {
/* 245 */           onceBenefitItemDTO.setAae041(Long.valueOf(201101L));
/*     */         } else {
/* 247 */           onceBenefitItemDTO.setAae041(ic09DTO.getEae007());
/*     */         } 
/*     */       }
/*     */       
/* 251 */       onceBenefitItemDTO.setEac062(ic09DTO.getEac062());
/* 252 */       Double eac062 = new Double(ic09DTO.getEac062().longValue());
/* 253 */       onceBenefitItemDTO.setEac063(Double.valueOf(Arith.mul(ic09DTO.getEac063().doubleValue(), eac062.doubleValue())));
/* 254 */       onceBenefitList.add(onceBenefitItemDTO);
/*     */     } 
/*     */     
/* 257 */     List<FixBenefitItemDTO> oldLst = BenefitPayBS.retrieveHistoryItems(enterbenefitConfirmDTO.getAac001(), enterbenefitConfirmDTO.getAae140());
/* 258 */     int flag = 0;
/* 259 */     List<FixBenefitItemDTO> aae019Lst = new ArrayList<FixBenefitItemDTO>(); int n;
/* 260 */     for (n = 0; n < oldLst.size(); n++) {
/* 261 */       String aaa036 = ((FixBenefitItemDTO)oldLst.get(n)).getAaa036();
/* 262 */       if (aaa036.equals("111012") || aaa036.equals("111014") || aaa036.equals("101010") || aaa036.equals("101020") || 
/* 263 */         aaa036.equals("101030") || aaa036.equals("101040") || aaa036.equals("101050") || aaa036.equals("111042") || aaa036.equals("101060") || (
/* 264 */         ic09DTO.getAic161().equals("26") && aaa036.equals("101339"))) {
/* 265 */         flag = 0;
/* 266 */         for (int i1 = 0; i1 < aaa036Lst_new.size(); i1++) {
/* 267 */           if (aaa036.equals(aaa036Lst_new.get(i1))) {
/* 268 */             flag = 1;
/*     */           }
/*     */         } 
/* 271 */         if (flag == 0) {
/* 272 */           aae019Lst.add(oldLst.get(n));
/*     */         }
/*     */       } 
/*     */     } 
/*     */     
/* 277 */     for (n = 0; n < aae019Lst.size(); n++) {
/* 278 */       OnceBenefitItemDTO onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 279 */       onceBenefitItemDTO.setAaz308(aaz308_once);
/* 280 */       onceBenefitItemDTO.setAaa036(((FixBenefitItemDTO)aae019Lst.get(n)).getAaa036());
/* 281 */       onceBenefitItemDTO.setAae019(new Double(0.0D));
/* 282 */       onceBenefitItemDTO.setAae041(ic09DTO.getEae007());
/* 283 */       onceBenefitItemDTO.setEac062(new Long(0L));
/* 284 */       onceBenefitItemDTO.setEac063(new Double(0.0D));
/* 285 */       onceBenefitList.add(onceBenefitItemDTO);
/*     */     } 
/*     */     
/* 288 */     onceBenefitEventBS.setItems(onceBenefitList);
/*     */     
/* 290 */     OnceBenefitDTO onceBenefitDTO = new OnceBenefitDTO();
/* 291 */     BeanUtil.propertyCopy(ic09DTO_new, onceBenefitDTO);
/* 292 */     BeanUtil.propertyCopy(relationDTO, onceBenefitDTO);
/* 293 */     onceBenefitDTO.setAaz001(ic09DTO_new.getAae199());
/* 294 */     onceBenefitDTO.setEae003(acceptConfirmSyzrDTO.getAae140s());
/* 295 */     onceBenefitDTO.setAaz308(aaz308_once);
/* 296 */     onceBenefitDTO.setEac046(ic09DTO_new.getEac063());
/* 297 */     onceBenefitEventBS.setOnceBenefitDTO(onceBenefitDTO);
/* 298 */     onceBenefitEventBS.save();
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 303 */     Long aic162 = new Long((DateUtil.getYM(enterbenefitConfirmDTO.getAic162()).intValue() / 100));
/*     */     
/* 305 */     if (aic162 != null && aic162.longValue() < 2006L) {
/* 306 */       PrintManager.addBillPrint("JX02010058", "", "YWRZID " + aaz002 + " RYNM " + enterbenefitConfirmDTO.getAac001(), true, 1);
/* 307 */       PrintManager.addBillPrint("JX02010057", "", "YWRZID " + aaz002, true, 2);
/* 308 */     } else if (aic162 != null && aic162.longValue() == 2006L) {
/* 309 */       PrintManager.addBillPrint("JX02010059", "", "YWRZID " + aaz002 + " RYNM " + enterbenefitConfirmDTO.getAac001(), true, 1);
/* 310 */       PrintManager.addBillPrint("JX02010057", "", "YWRZID " + aaz002, true, 2);
/* 311 */     } else if (aic162 != null && aic162.longValue() > 2010L) {
/* 312 */       PrintManager.addBillPrint("JX02010255", "", "YWRZID " + aaz002 + " RYNM " + enterbenefitConfirmDTO.getAac001(), true, 1);
/* 313 */       PrintManager.addBillPrint("JX02010100", "", "YWRZID " + aaz002, true, 2);
/*     */     } else {
/* 315 */       PrintManager.addBillPrint("JX02010056", "", "YWRZID " + aaz002 + " RYNM " + enterbenefitConfirmDTO.getAac001(), true, 1);
/* 316 */       PrintManager.addBillPrint("JX02010057", "", "YWRZID " + aaz002, true, 2);
/*     */     } 
/*     */ 
/*     */     
/* 320 */     AuditManager.addAudit(aaz002);
/* 321 */     return aaz002;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/* 330 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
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
/* 343 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\oldagemgmt\entergovcompanybenefit\EnterGovCompanyBenefitVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
