/*     */ package WEB.com.insigma.siis.local.module.maternitymgmt.fertility;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.sys.print.PrintManager;
/*     */ import com.insigma.odin.framework.sysmanager.business.sysoprightacl.SysOpRightCommonBS;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PeopleInsuranceDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20ac25;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BankAccountInfoBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BankAccountInfoDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitEventBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitItemDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.CollectArrearageDTO;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.PersonnelCollectBS;
/*     */ import com.insigma.siis.local.business.maternity.bs.BeneficSelectItrmDTO;
/*     */ import com.insigma.siis.local.business.maternity.bs.CalcMaternityBenefitDTO;
/*     */ import com.insigma.siis.local.business.maternity.bs.CheckAreadyConfirmOutDTO;
/*     */ import com.insigma.siis.local.business.maternity.bs.CompanyInfoDTO;
/*     */ import com.insigma.siis.local.business.maternity.bs.FertilityBS;
/*     */ import com.insigma.siis.local.business.maternity.bs.FertilityDTO;
/*     */ import com.insigma.siis.local.business.ygzwutil.bs.YgBS;
/*     */ import com.insigma.siis.local.business.ygzwutil.bs.YgDTO;
/*     */ import com.insigma.siis.local.common.BankAccount.BankAccountDTO;
/*     */ import com.insigma.siis.local.common.BankAccount.BankAccountPublic;
/*     */ import com.insigma.siis.local.module.maternitymgmt.fertility.FertilityFormDTO;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import net.sf.json.JSONArray;
/*     */ import net.sf.json.JSONObject;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class FertilityVS
/*     */   extends VSSupport
/*     */ {
/*  42 */   String aac001 = null;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public BankAccountInfoDTO getBankAccountInfo(Long aaz001) throws AppException {
/*  50 */     return BankAccountInfoBS.getBankAccountInfo(aaz001, "240");
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public CompanyInfoDTO checkJoinInsurance(Long aac001) throws AppException {
/*  61 */     PersonnelCollectBS personnelCollectBS = new PersonnelCollectBS();
/*     */     
/*  63 */     PeopleInsuranceDTO personelDto = personnelCollectBS.getPersonInsureInfoByStatus(aac001, "20");
/*     */     
/*  65 */     CompanyInfoDTO companyInfoDTO = new CompanyInfoDTO();
/*  66 */     companyInfoDTO.setAaz001(((Ac20ac25)personelDto.getAc20List().get(0)).getAaz001());
/*  67 */     companyInfoDTO.setAaz159(personelDto.getAaz159());
/*  68 */     return (new FertilityBS()).findCompanyCode(companyInfoDTO);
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
/*     */   public boolean loadMaternityBenefitFlag() throws AppException {
/*  82 */     return SysOpRightCommonBS.checkIsHoldTheRight("400001");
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
/*  93 */     return BankAccountPublic.getBankAcc(aae136);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<CheckAreadyConfirmOutDTO> checkAreadyConfirm(Long aac001) throws AppException {
/* 101 */     return (new FertilityBS()).checkAreadyConfirm(aac001);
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
/* 116 */     String aae140 = "40";
/* 117 */     List<CollectArrearageDTO> oweList = (new PersonnelCollectBS())
/* 118 */       .getCollect(aac001.longValue(), aae140);
/*     */     
/* 120 */     if (oweList == null) {
/* 121 */       oweList = new ArrayList<CollectArrearageDTO>();
/*     */     }
/* 123 */     return oweList;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public CalcMaternityBenefitDTO selectBenefit(Long aac001, String amc020) throws AppException {
/* 133 */     return (new FertilityBS()).selectBenefit(aac001, amc020);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Long save(FertilityFormDTO fertilityFormDTO) throws Exception {
/* 142 */     Long aaz002 = BusinessLogBS.initializeBusLog("M10003", "2");
/* 143 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "MC02");
/*     */     
/* 145 */     SysCal syscal = new SysCal();
/*     */     
/* 147 */     this.aac001 = fertilityFormDTO.getAac001().toString();
/*     */     
/* 149 */     FertilityDTO fertilityDTO = new FertilityDTO();
/*     */     
/* 151 */     BeanUtil.propertyCopy(fertilityFormDTO, fertilityDTO);
/* 152 */     fertilityDTO.setAae002(syscal.getPyym());
/* 153 */     fertilityDTO.setAaz002(aaz002);
/* 154 */     fertilityDTO.setAaz308(aaz308);
/*     */ 
/*     */     
/* 157 */     FertilityBS fertilityBS = new FertilityBS();
/* 158 */     fertilityBS.setFertilityDTO(fertilityDTO);
/* 159 */     List<BeneficSelectItrmDTO> items1 = new ArrayList<BeneficSelectItrmDTO>();
/* 160 */     JSONArray List1 = JSONArray.fromObject(fertilityFormDTO.getBenefitList1Data());
/* 161 */     for (int i = 0; i < List1.size(); i++) {
/* 162 */       JSONObject Obj1 = List1.getJSONObject(i);
/*     */       
/* 164 */       if (Obj1.containsKey("check") && (
/* 165 */         Obj1.getString("check").equals("1") || Obj1.getString("check").equals("true"))) {
/* 166 */         BeneficSelectItrmDTO dto = new BeneficSelectItrmDTO();
/* 167 */         dto.setAaz308(aaz308);
/* 168 */         dto.setAmc029(Obj1.getString("amc029"));
/* 169 */         dto.setAae019(Double.valueOf(Obj1.getDouble("benefit")));
/* 170 */         items1.add(dto);
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 175 */     fertilityBS.setItems1(items1);
/* 176 */     fertilityBS.save();
/*     */     
/* 178 */     long one_benefit_aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "ACD1").longValue();
/*     */     
/* 180 */     List<OnceBenefitItemDTO> onceBenefitList = new ArrayList<OnceBenefitItemDTO>();
/*     */ 
/*     */     
/* 183 */     OnceBenefitItemDTO onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 184 */     onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 185 */     onceBenefitItemDTO.setAaa036("400003");
/* 186 */     onceBenefitItemDTO.setAae019(new Double(fertilityDTO.getEac046()));
/* 187 */     onceBenefitItemDTO.setAae041(syscal.getPjym());
/* 188 */     onceBenefitItemDTO.setAae042(syscal.getPjym());
/* 189 */     onceBenefitItemDTO.setEac062(new Long(1L));
/* 190 */     onceBenefitItemDTO.setEac063(new Double(fertilityDTO.getEac046()));
/* 191 */     onceBenefitList.add(onceBenefitItemDTO);
/*     */     
/* 193 */     OnceBenefitEventBS onceBenefitEventBS = new OnceBenefitEventBS();
/* 194 */     onceBenefitEventBS.setItems(onceBenefitList);
/*     */     
/* 196 */     OnceBenefitDTO onceBenefitDTO = new OnceBenefitDTO();
/* 197 */     BeanUtil.propertyCopy(fertilityDTO, onceBenefitDTO);
/* 198 */     onceBenefitDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 199 */     onceBenefitDTO.setEae003("40");
/* 200 */     onceBenefitEventBS.setOnceBenefitDTO(onceBenefitDTO);
/* 201 */     onceBenefitEventBS.save();
/*     */     
/* 203 */     AuditManager.addAudit(aaz002);
/*     */ 
/*     */     
/* 206 */     if (fertilityFormDTO.getAae145().trim().equals("21")) {
/*     */       
/* 208 */       PrintManager.addBillPrint("JX02010027", "", "YWRZID " + aaz002, true, 1);
/* 209 */       PrintManager.addBillPrint("JX20800885", "", "YWRZID " + aaz002, true, 1);
/*     */     } 
/* 211 */     YgBS bs = new YgBS();
/* 212 */     YgDTO ygdto = new YgDTO();
/* 213 */     ygdto.setAaa121("M10003");
/* 214 */     ygdto.setAac001(fertilityFormDTO.getAac001().toString());
/* 215 */     ygdto.setEae024("0");
/* 216 */     ygdto.setFunctionid("4C4858A22FAF3462AA28FDF493C5CF64");
/* 217 */     ygdto.setFromdata("0");
/* 218 */     ygdto.setSyncStatus("I");
/* 219 */     ygdto.setSystemid("003");
/* 220 */     bs.jfjlbanli(ygdto);
/*     */ 
/*     */     
/* 223 */     return aaz002;
/*     */   }
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/* 227 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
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
/* 280 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\maternitymgmt\fertility\FertilityVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
