/*     */ package WEB.com.insigma.siis.local.module.oldagemgmt.enterprisereg;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.sys.print.PrintManager;
/*     */ import com.insigma.odin.framework.util.Arith;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PeopleInsuranceDTO;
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
/*     */ import com.insigma.siis.local.business.oldage.bs.EnterpriseRegBS;
/*     */ import com.insigma.siis.local.business.oldage.bs.EnterpriseRegDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.OldAgeArchivesAlterEventBS;
/*     */ import com.insigma.siis.local.business.oldage.bs.RelationDTO;
/*     */ import com.insigma.siis.local.common.BankAccount.BankAccountDTO;
/*     */ import com.insigma.siis.local.common.BankAccount.BankAccountPublic;
/*     */ import com.insigma.siis.local.module.oldagemgmt.enterprisereg.EnterpriseRegFormDTO;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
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
/*     */ public class EnterpriseRegVS
/*     */   extends VSSupport
/*     */ {
/*     */   public BankAccountDTO getBankAcc(String aae136) throws AppException {
/*  49 */     return BankAccountPublic.getBankAcc(aae136);
/*     */   }
/*     */   public void checkTreat(Long aac001) throws AppException {
/*  52 */     (new EnterpriseRegBS()).checkTreat(aac001);
/*     */   }
/*     */   public String checkSame(Long aac001) throws AppException {
/*  55 */     return (new EnterpriseRegBS()).checkSame(aac001);
/*     */   }
/*     */ 
/*     */   
/*     */   public void searchaae010(String aae010, Long aac001) throws AppException {
/*  60 */     OldAgeArchivesAlterEventBS bs = new OldAgeArchivesAlterEventBS();
/*  61 */     bs.searchaae010(aae010, aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<OnceBenefitItemDTO> checkPersonInfo(String eac152) throws AppException {
/*  70 */     EnterpriseRegBS bs = new EnterpriseRegBS();
/*  71 */     return bs.checkPersonInfo(eac152);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public EnterpriseRegDTO checkOld(Long aac001) throws AppException {
/*  78 */     EnterpriseRegBS bs = new EnterpriseRegBS();
/*  79 */     return bs.checkOld(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public EnterpriseRegDTO checkMonth(Long aac001, Long aaz159) throws AppException {
/*  90 */     EnterpriseRegBS bs = new EnterpriseRegBS();
/*  91 */     return bs.checkMonth(aac001, aaz159);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<OnceBenefitItemDTO> cal(Long aac001, Long eae007, String Json) throws AppException {
/*  98 */     EnterpriseRegBS bs = new EnterpriseRegBS();
/*  99 */     return bs.cal(aac001, eae007, Json);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Long save(EnterpriseRegFormDTO dto) throws AppException {
/* 107 */     SysCal syscal = new SysCal();
/*     */     
/* 109 */     Long aaz002 = null;
/* 110 */     aaz002 = BusinessLogBS.initializeBusLog("I10003", "2");
/* 111 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "IC09");
/* 112 */     Long aac001 = dto.getAac001();
/*     */     
/* 114 */     PersonnelCollectBS personnelCollectBS = new PersonnelCollectBS();
/* 115 */     PeopleInsuranceDTO personelDto = personnelCollectBS.getPersonInsureInfoByStatus(aac001, "11");
/*     */     
/* 117 */     dto.setAaz159(personelDto.getAaz159());
/* 118 */     dto.setAaz308(aaz308);
/* 119 */     dto.setAae002(syscal.getPyym());
/* 120 */     dto.setAaz002(aaz002);
/* 121 */     dto.setAae199(dto.getAaz001());
/* 122 */     dto.setEie002("0");
/* 123 */     dto.setEie001("0");
/* 124 */     RelationDTO relationDTO = new RelationDTO();
/* 125 */     BeanUtil.propertyCopy(dto, relationDTO);
/* 126 */     EnterpriseRegBS bs = new EnterpriseRegBS();
/* 127 */     AcceptConfirmDTO ic09DTO = new AcceptConfirmDTO();
/* 128 */     CopyIgnoreProperty.copy(dto, ic09DTO);
/* 129 */     if (dto.getAac007() != null && !dto.getAac007().trim().equals("")) {
/*     */       
/* 131 */       ic09DTO.setAac007(DateUtil.compactStringToDate(String.valueOf(dto.getAac007())));
/*     */ 
/*     */     
/*     */     }
/*     */     else {
/*     */ 
/*     */       
/* 138 */       ic09DTO.setAac007(null);
/*     */     } 
/* 140 */     ic09DTO.setAae199(dto.getAaz001());
/* 141 */     ic09DTO.setEkc002(new Long(0L));
/* 142 */     ic09DTO.setEac115("0");
/* 143 */     ic09DTO.setAae199(dto.getAaz001());
/* 144 */     ic09DTO.setAae140("11");
/* 145 */     ic09DTO.setAaa152("00");
/* 146 */     ic09DTO.setAae203(new Long(0L));
/* 147 */     ic09DTO.setAac022(new Long(0L));
/* 148 */     ic09DTO.setAic164(new Double(0.0D));
/* 149 */     ic09DTO.setAic164(new Double(0.0D));
/* 150 */     ic09DTO.setAic166(new Double(0.0D));
/* 151 */     ic09DTO.setAic167(new Double(0.0D));
/* 152 */     ic09DTO.setEac048("0");
/* 153 */     ic09DTO.setEae032("0");
/* 154 */     ic09DTO.setEae033("0");
/* 155 */     ic09DTO.setEae035("0");
/* 156 */     ic09DTO.setEic010("0");
/* 157 */     ic09DTO.setEic016(new Long(0L));
/* 158 */     ic09DTO.setEic017(new Double(0.0D));
/*     */     
/* 160 */     ic09DTO.setEae027(new Long(0L));
/* 161 */     ic09DTO.setEac065(new Long(0L));
/* 162 */     ic09DTO.setAic165(Double.valueOf(Arith.add(dto.getAic165().doubleValue(), dto.getAaaa11().doubleValue())));
/* 163 */     bs.setIc09DTO(ic09DTO);
/* 164 */     bs.setRelationDTO(relationDTO);
/* 165 */     String jsonstr = dto.getGriddataData();
/* 166 */     List<String> aaa036Lst = new ArrayList<String>();
/* 167 */     JSONArray jsonArray = JSONArray.fromObject(jsonstr);
/* 168 */     List<BenefitConfirmItemDTO> ac73ItemLst = new ArrayList<BenefitConfirmItemDTO>();
/* 169 */     for (int i = 0; i < jsonArray.size(); i++) {
/* 170 */       JSONObject jObj = jsonArray.getJSONObject(i);
/* 171 */       String aaa036 = jObj.getString("aaa036");
/* 172 */       Double aae019 = new Double(jObj.getString("aae019"));
/*     */       
/* 174 */       BenefitConfirmItemDTO benefitConfirmItemDTO = new BenefitConfirmItemDTO();
/* 175 */       benefitConfirmItemDTO.setAaz308(aaz308);
/* 176 */       benefitConfirmItemDTO.setAaa036(aaa036);
/* 177 */       benefitConfirmItemDTO.setAae019(aae019);
/* 178 */       if (aae019.doubleValue() != 0.0D) {
/* 179 */         ac73ItemLst.add(benefitConfirmItemDTO);
/*     */       }
/* 181 */       aaa036Lst.add(aaa036);
/*     */     } 
/* 183 */     bs.setAc73ItemLst(ac73ItemLst);
/* 184 */     bs.save();
/*     */     
/* 186 */     Long aaz308_once = BusinessLogBS.initializeBusEvent(aaz002, "ACD1");
/* 187 */     OnceBenefitEventBS onceBenefitEventBS = new OnceBenefitEventBS();
/* 188 */     List<OnceBenefitItemDTO> onceBenefitList = new ArrayList<OnceBenefitItemDTO>();
/* 189 */     for (int j = 0; j < jsonArray.size(); j++) {
/* 190 */       JSONObject jObj = jsonArray.getJSONObject(j);
/* 191 */       String aaa036 = jObj.getString("aaa036");
/* 192 */       Double aae019 = new Double(jObj.getString("aae019"));
/* 193 */       Long eac062 = new Long(jObj.getString("eac062"));
/* 194 */       Double eac063 = new Double(jObj.getString("eac063"));
/* 195 */       BenefitItemDTO benefitItemDTO = BenefitPayBS.getFixBenefitItem(aaa036);
/* 196 */       OnceBenefitItemDTO onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 197 */       onceBenefitItemDTO.setAaz308(aaz308_once);
/* 198 */       onceBenefitItemDTO.setAaa036(aaa036);
/* 199 */       onceBenefitItemDTO.setAae019(aae019);
/* 200 */       if (benefitItemDTO.getEae004().equals("1")) {
/* 201 */         onceBenefitItemDTO.setAae041(syscal.getPjym());
/* 202 */         onceBenefitItemDTO.setAae042(syscal.getPjym());
/*     */       } 
/* 204 */       if (benefitItemDTO.getEae004().equals("0")) {
/* 205 */         onceBenefitItemDTO.setAae041(dto.getEae007());
/*     */       }
/* 207 */       onceBenefitItemDTO.setEac062(eac062);
/* 208 */       onceBenefitItemDTO.setEac063(eac063);
/* 209 */       onceBenefitList.add(onceBenefitItemDTO);
/*     */     } 
/*     */     
/* 212 */     onceBenefitEventBS.setItems(onceBenefitList);
/*     */     
/* 214 */     OnceBenefitDTO onceBenefitDTO = new OnceBenefitDTO();
/* 215 */     BeanUtil.propertyCopy(dto, onceBenefitDTO);
/* 216 */     onceBenefitDTO.setAaz001(dto.getAae199());
/* 217 */     onceBenefitDTO.setEae003("11");
/* 218 */     onceBenefitDTO.setAaz308(aaz308_once);
/* 219 */     onceBenefitDTO.setEac046(dto.getEac063());
/* 220 */     onceBenefitEventBS.setOnceBenefitDTO(onceBenefitDTO);
/* 221 */     onceBenefitEventBS.save();
/*     */     
/* 223 */     AuditManager.addAudit(aaz002);
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 228 */     if (ic09DTO.getEac152().equals("1")) {
/* 229 */       PrintManager.addBillPrint("JX02030018", "", "YWRZID " + aaz002, true, 1);
/*     */     }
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
/* 255 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\oldagemgmt\enterprisereg\EnterpriseRegVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
