/*     */ package WEB.com.insigma.siis.local.module.unemploymentmgmt.unemploymentreg;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.sys.print.PrintManager;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PeopleInsuranceDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonnelShuXingDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ShuXingAlterBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20ac25;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitConfirmItemDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.CollectArrearageDTO;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.PersonnelCollectBS;
/*     */ import com.insigma.siis.local.business.unemployment.bs.CalcUnemploymentBenefitOutDTO;
/*     */ import com.insigma.siis.local.business.unemployment.bs.TotalMonthsDTO;
/*     */ import com.insigma.siis.local.business.unemployment.bs.UnemploymentPayFeeDTO;
/*     */ import com.insigma.siis.local.business.unemployment.bs.UnemploymentReg1DTO;
/*     */ import com.insigma.siis.local.business.unemployment.bs.UnemploymentRegDTO;
/*     */ import com.insigma.siis.local.business.unemployment.bs.UnemploymentRegEventBS;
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
/*     */ public class UnemploymentRegVS
/*     */   extends VSSupport
/*     */ {
/*     */   public String returnejc001(String ejc004) throws AppException {
/*  44 */     UnemploymentRegEventBS bs = new UnemploymentRegEventBS();
/*     */     
/*  46 */     return bs.returnejc001(ejc004);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void checkIDIsNotExist(String ejc001, String eje002) throws AppException {
/*  54 */     (new UnemploymentRegEventBS()).checkIDIsNotExist(ejc001, eje002);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public UnemploymentReg1DTO checkCanReg(Long aac001) throws AppException {
/*  65 */     PersonnelCollectBS personnelCollectBS = new PersonnelCollectBS();
/*  66 */     PeopleInsuranceDTO personelDto = personnelCollectBS.getPersonInsureInfo(aac001, "50");
/*     */     
/*  68 */     String ajc090 = "";
/*  69 */     String aac031 = ((Ac20ac25)personelDto.getAc20List().get(0)).getAac031();
/*  70 */     if (aac031.equals("1")) {
/*     */       
/*  72 */       ajc090 = DateUtil.formatDate((new SysCal()).getSysdate());
/*     */     } else {
/*  74 */       long aae030 = ((Ac20ac25)personelDto.getAc20List().get(0)).getAae030().longValue();
/*  75 */       if (aae030 > 1000000L) {
/*  76 */         ajc090 = String.valueOf(aae030 / 10000L) + "-";
/*  77 */         long month = aae030 % 10000L / 100L;
/*  78 */         if (month < 10L) {
/*  79 */           ajc090 = String.valueOf(ajc090) + "0" + month + "-";
/*     */         } else {
/*  81 */           ajc090 = String.valueOf(ajc090) + month + "-";
/*     */         } 
/*     */         
/*  84 */         long day = aae030 % 100L;
/*  85 */         if (day < 10L) {
/*  86 */           ajc090 = String.valueOf(ajc090) + "0" + day;
/*     */         } else {
/*  88 */           ajc090 = String.valueOf(ajc090) + day;
/*     */         } 
/*     */       } else {
/*  91 */         ajc090 = String.valueOf(aae030 / 100L) + "-";
/*  92 */         long month = aae030 % 100L;
/*  93 */         if (month < 10L) {
/*  94 */           ajc090 = String.valueOf(ajc090) + "0" + month + "-01";
/*     */         } else {
/*  96 */           ajc090 = String.valueOf(ajc090) + month + "-01";
/*     */         } 
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 102 */     UnemploymentRegEventBS regBS = new UnemploymentRegEventBS();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 108 */     UnemploymentReg1DTO dto1 = new UnemploymentReg1DTO();
/* 109 */     dto1.setAae013(regBS.checkaae013(aac001));
/* 110 */     dto1.setAjc090(ajc090);
/*     */ 
/*     */     
/* 113 */     return dto1;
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
/* 128 */     String aae140 = "50";
/* 129 */     List<CollectArrearageDTO> oweList = (new PersonnelCollectBS())
/* 130 */       .getCollectArrearage(aac001.longValue(), aae140);
/* 131 */     return oweList;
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
/* 143 */     return (new UnemploymentRegEventBS()).calcTotalMonth(aac001);
/*     */   }
/*     */ 
/*     */   
/*     */   public String getEjc001(String ejc004, String eje002) throws AppException {
/* 148 */     UnemploymentRegEventBS regBS = new UnemploymentRegEventBS();
/* 149 */     return regBS.getEjc001(ejc004, eje002);
/*     */   }
/*     */ 
/*     */   
/*     */   public CalcUnemploymentBenefitOutDTO calcUnemploymentBenefit(Long aac001, Long ajc092, Long ajc059, Long ejc006, String eje002) throws AppException {
/* 154 */     return (new UnemploymentRegEventBS()).calcUnemploymentBenefit(aac001, ajc092, ajc059, ejc006, eje002);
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
/* 168 */     String aaa121 = "J10001";
/* 169 */     String bus_Type = "2";
/* 170 */     String aaz309 = "JC20";
/* 171 */     Long aaz002 = BusinessLogBS.initializeBusLog(aaa121, bus_Type);
/* 172 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, aaz309);
/*     */     
/* 174 */     PersonnelCollectBS personnelCollectBS = new PersonnelCollectBS();
/* 175 */     PeopleInsuranceDTO personelDto = personnelCollectBS.getPersonInsureInfo(unemploymentRegDTO.getAac001(), "50");
/*     */     
/* 177 */     UnemploymentRegEventBS regBS = new UnemploymentRegEventBS();
/* 178 */     SysCal syscal = new SysCal();
/* 179 */     unemploymentRegDTO.setAae002(new Long(DateUtil.getYM(syscal.getSysdate()).intValue()));
/* 180 */     unemploymentRegDTO.setAaz002(aaz002);
/* 181 */     unemploymentRegDTO.setAaz308(aaz308);
/* 182 */     unemploymentRegDTO.setAaz159(personelDto.getAaz159());
/* 183 */     unemploymentRegDTO.setEjc005("0");
/* 184 */     unemploymentRegDTO.setEjc013("02");
/* 185 */     unemploymentRegDTO.setEac046(new Double(0.0D));
/* 186 */     regBS.setUnemploymentRegDTO(unemploymentRegDTO);
/*     */     
/* 188 */     List<BenefitConfirmItemDTO> ac73ItemLst = new ArrayList<BenefitConfirmItemDTO>();
/* 189 */     BenefitConfirmItemDTO benefitConfirmItemDTO = new BenefitConfirmItemDTO();
/* 190 */     benefitConfirmItemDTO.setAaa036("500001");
/* 191 */     benefitConfirmItemDTO.setAae019(unemploymentRegDTO.getAjc151());
/* 192 */     benefitConfirmItemDTO.setAaz308(aaz308);
/* 193 */     ac73ItemLst.add(benefitConfirmItemDTO);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 199 */     regBS.setAc73ItemLst(ac73ItemLst);
/*     */     
/* 201 */     List<UnemploymentPayFeeDTO> list = new ArrayList<UnemploymentPayFeeDTO>();
/* 202 */     String iaa2Jsonstr = unemploymentRegDTO.getGridItemData();
/* 203 */     JSONArray jc21JsonArray = JSONArray.fromObject(iaa2Jsonstr);
/* 204 */     for (int i = 0; i < jc21JsonArray.size(); i++) {
/* 205 */       JSONObject jObj = jc21JsonArray.getJSONObject(i);
/*     */       
/* 207 */       if (jObj.getString("flag") != null && !jObj.getString("flag").equals("1")) {
/* 208 */         UnemploymentPayFeeDTO unemploymentPayFeeDTO = new UnemploymentPayFeeDTO();
/* 209 */         unemploymentPayFeeDTO.setAae041(Long.valueOf(String.valueOf(jObj.getString("aae041").substring(0, 4)) + jObj.getString("aae041").substring(5, 7)));
/* 210 */         unemploymentPayFeeDTO.setAae042(Long.valueOf(String.valueOf(jObj.getString("aae042").substring(0, 4)) + jObj.getString("aae042").substring(5, 7)));
/* 211 */         unemploymentPayFeeDTO.setAaz001(Long.valueOf(jObj.getString("aaz001")));
/* 212 */         unemploymentPayFeeDTO.setAjc092(Long.valueOf(jObj.getString("ajc092")));
/* 213 */         unemploymentPayFeeDTO.setEjc006(Long.valueOf(jObj.getString("ejc006")));
/* 214 */         if (jObj.containsKey("ejc013")) {
/* 215 */           unemploymentPayFeeDTO.setEjc013(String.valueOf(jObj.getString("ejc013")));
/*     */         }
/* 217 */         list.add(unemploymentPayFeeDTO);
/*     */       } 
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 223 */     regBS.setList(list);
/* 224 */     regBS.save();
/*     */     
/* 226 */     if (((Ac20ac25)personelDto.getAc20List().get(0)).getAac031().equals("1")) {
/* 227 */       (new PersonnelCollectBS()).cutInsureSave(unemploymentRegDTO.getAac001(), unemploymentRegDTO.getAaz001(), 
/* 228 */           syscal.getOpym(), aaz002);
/*     */     }
/*     */ 
/*     */ 
/*     */     
/* 233 */     PrintManager.addBillPrint("JX02010019", "", "YWRZID " + aaz002 + " MKBM 1", true, 1);
/* 234 */     PrintManager.addBillPrint("JX02010020", "", "YWRZID " + aaz002 + " MKBM 1", true, 2);
/*     */ 
/*     */     
/* 237 */     PrintManager.addBillPrint("JX02010091", "", "YWRZID " + aaz002 + " MKBM 1", true, 3);
/* 238 */     PrintManager.addBillPrint("JX02010093", "", "YWRZID " + aaz002 + " MKBM 1", true, 4);
/* 239 */     PrintManager.addBillPrint("JX02010094", "", "YWRZID " + aaz002 + " MKBM 1", true, 5);
/* 240 */     PrintManager.addBillPrint("JX02010095", "", "YWRZID " + aaz002 + " MKBM 1", true, 6);
/* 241 */     PrintManager.addBillPrint("JX02010096", "", "YWRZID " + aaz002 + " MKBM 1", true, 7);
/* 242 */     AuditManager.addAudit(aaz002);
/*     */     
/* 244 */     return aaz002;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public PersonnelShuXingDTO shuxingDao(Long aac001) throws AppException {
/* 255 */     ShuXingAlterBS bs = new ShuXingAlterBS();
/* 256 */     return bs.getshuxingDao(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/* 263 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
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
/* 275 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\modul\\unemploymentmgm\\unemploymentreg\UnemploymentRegVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
