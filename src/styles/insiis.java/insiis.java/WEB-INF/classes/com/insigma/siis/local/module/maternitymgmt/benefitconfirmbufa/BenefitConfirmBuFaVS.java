/*     */ package WEB.com.insigma.siis.local.module.maternitymgmt.benefitconfirmbufa;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.sys.print.PrintManager;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BankAccountInfoBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BankAccountInfoDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitConfirmItemDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitEventBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitItemDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ import com.insigma.siis.local.business.common.search.IntelligentSearchBS;
/*     */ import com.insigma.siis.local.business.common.search.PersonDetailsDTO;
/*     */ import com.insigma.siis.local.business.injury.bs.BenefitConfirmBuFaBS;
/*     */ import com.insigma.siis.local.business.maternity.bs.MaternityBenefitConfirmDTO;
/*     */ import com.insigma.siis.local.common.BankAccount.BankAccountDTO;
/*     */ import com.insigma.siis.local.common.BankAccount.BankAccountPublic;
/*     */ import com.insigma.siis.local.module.maternitymgmt.benefitconfirmbufa.BenefitConfirmBuFaForm;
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
/*     */ public class BenefitConfirmBuFaVS
/*     */   extends VSSupport
/*     */ {
/*     */   public BankAccountInfoDTO getBankAccountInfo(Long aaz001) throws AppException {
/*  42 */     return BankAccountInfoBS.getBankAccountInfo(aaz001, "240");
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public BankAccountDTO getBankAcc(String aae136) throws AppException {
/*  52 */     return BankAccountPublic.getBankAcc(aae136);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public PersonDetailsDTO querySpouseinfo(String eac001) throws AppException {
/*  61 */     return (new IntelligentSearchBS()).getPersonByCode(eac001);
/*     */   }
/*     */   public Long save(BenefitConfirmBuFaForm form) throws AppException {
/*  64 */     Long aaz002 = BusinessLogBS.initializeBusLog("M10010", "2");
/*  65 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "MC02");
/*     */ 
/*     */     
/*  68 */     SysCal syscal = new SysCal();
/*     */     
/*  70 */     MaternityBenefitConfirmDTO maternityBenefitConfirmDTO = new MaternityBenefitConfirmDTO();
/*     */     
/*  72 */     BeanUtil.propertyCopy(form, maternityBenefitConfirmDTO);
/*  73 */     maternityBenefitConfirmDTO.setAae002(syscal.getPyym());
/*  74 */     maternityBenefitConfirmDTO.setAaz002(aaz002);
/*  75 */     maternityBenefitConfirmDTO.setAaz308(aaz308);
/*     */     
/*  77 */     maternityBenefitConfirmDTO.setAaz159(form.getAaz159());
/*     */     
/*  79 */     List<BenefitConfirmItemDTO> items = new ArrayList<BenefitConfirmItemDTO>();
/*  80 */     JSONArray jList = JSONArray.fromObject(form.getGrid2Data());
/*  81 */     BenefitConfirmBuFaBS bs = new BenefitConfirmBuFaBS();
/*  82 */     bs.save(form, aaz308, aaz002);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  88 */     long one_benefit_aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "ACD1").longValue();
/*     */     
/*  90 */     List<OnceBenefitItemDTO> onceBenefitList = new ArrayList<OnceBenefitItemDTO>();
/*  91 */     for (int i = 0; i < jList.size(); i++) {
/*  92 */       JSONObject jObj = jList.getJSONObject(i);
/*  93 */       OnceBenefitItemDTO onceBenefitItemDTO = new OnceBenefitItemDTO();
/*  94 */       if (form.getAaz313().equals("1")) {
/*  95 */         if (!jObj.getString("aaa036").equals("400001")) {
/*  96 */           onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/*  97 */           onceBenefitItemDTO.setAaa036(jObj.getString("aaa036"));
/*  98 */           onceBenefitItemDTO.setAae019(Double.valueOf(jObj.getDouble("benefit")));
/*  99 */           onceBenefitItemDTO.setAae041(syscal.getPjym());
/* 100 */           onceBenefitItemDTO.setAae042(syscal.getPjym());
/* 101 */           onceBenefitItemDTO.setEac062(new Long(1L));
/* 102 */           onceBenefitItemDTO.setEac063(Double.valueOf(jObj.getDouble("benefit")));
/* 103 */           onceBenefitList.add(onceBenefitItemDTO);
/*     */         } 
/*     */       } else {
/* 106 */         onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 107 */         onceBenefitItemDTO.setAaa036(jObj.getString("aaa036"));
/* 108 */         onceBenefitItemDTO.setAae019(Double.valueOf(jObj.getDouble("benefit")));
/* 109 */         onceBenefitItemDTO.setAae041(syscal.getPjym());
/* 110 */         onceBenefitItemDTO.setAae042(syscal.getPjym());
/* 111 */         onceBenefitItemDTO.setEac062(new Long(1L));
/* 112 */         onceBenefitItemDTO.setEac063(Double.valueOf(jObj.getDouble("benefit")));
/* 113 */         onceBenefitList.add(onceBenefitItemDTO);
/*     */       } 
/*     */     } 
/* 116 */     OnceBenefitEventBS onceBenefitEventBS = new OnceBenefitEventBS();
/* 117 */     onceBenefitEventBS.setItems(onceBenefitList);
/*     */     
/* 119 */     OnceBenefitDTO onceBenefitDTO = new OnceBenefitDTO();
/* 120 */     BeanUtil.propertyCopy(maternityBenefitConfirmDTO, onceBenefitDTO);
/* 121 */     onceBenefitDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 122 */     onceBenefitDTO.setEae003("40");
/* 123 */     onceBenefitEventBS.setOnceBenefitDTO(onceBenefitDTO);
/* 124 */     onceBenefitEventBS.save();
/* 125 */     AuditManager.addAudit(aaz002);
/*     */ 
/*     */     
/* 128 */     if (form.getAae145().trim().equals("21"))
/*     */     {
/* 130 */       PrintManager.addBillPrint("JX02010024", "", "YWRZID " + aaz002, true, 1);
/*     */     }
/* 132 */     return aaz002;
/*     */   }
/*     */   public void audit(Long aaz002) throws AppException {
/* 135 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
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
/* 148 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\maternitymgmt\benefitconfirmbufa\BenefitConfirmBuFaVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
