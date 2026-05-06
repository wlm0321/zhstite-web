/*     */ package WEB.com.insigma.siis.local.module.dependantmgmt.payback;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.sys.print.PrintManager;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitConfirmItemDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitEventBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitItemDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ import com.insigma.siis.local.business.oldage.bs.BenefitOtherOncePayItemDTO;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.bs.BackInputSaveDTO;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.bs.BenefitChangedDTO;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.bs.PayBack3BS;
/*     */ import com.insigma.siis.local.common.BankAccount.BankAccountDTO;
/*     */ import com.insigma.siis.local.common.BankAccount.BankAccountPublic;
/*     */ import com.insigma.siis.local.module.dependantmgmt.payback.PayBack3Form;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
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
/*     */ public class PayBack3VS
/*     */   extends VSSupport
/*     */ {
/*     */   public BenefitChangedDTO loadBasicMessage(Long aac001) throws AppException {
/*  40 */     PayBack3BS bs = new PayBack3BS();
/*  41 */     return bs.loadBasicMessage(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Long save(PayBack3Form formDTO) throws AppException {
/*  47 */     BackInputSaveDTO saveDTO = new BackInputSaveDTO();
/*  48 */     BeanUtil.propertyCopy(formDTO, saveDTO);
/*     */ 
/*     */     
/*  51 */     Long aaz002 = BusinessLogBS.initializeBusLog("T20028", "2");
/*     */     
/*  53 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "IC06");
/*     */     
/*  55 */     SysCal syscal = new SysCal();
/*  56 */     saveDTO.setAaz308(aaz308);
/*  57 */     saveDTO.setAaz002(aaz002);
/*  58 */     saveDTO.setAae002(syscal.getPyym());
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  63 */     PayBack3BS bs = new PayBack3BS();
/*  64 */     bs.setSaveDTO(saveDTO);
/*     */ 
/*     */     
/*  67 */     BenefitOtherOncePayItemDTO items = new BenefitOtherOncePayItemDTO();
/*  68 */     BeanUtil.propertyCopy(formDTO, items);
/*  69 */     items.setAaz308(saveDTO.getAaz308());
/*  70 */     bs.setItem(items);
/*     */ 
/*     */     
/*  73 */     String jsonstr = formDTO.getGriddataData();
/*  74 */     List<String> aaa036Lst = new ArrayList<String>();
/*  75 */     JSONArray jsonArray = JSONArray.fromObject(jsonstr);
/*  76 */     List<BenefitConfirmItemDTO> ac73ItemLst = new ArrayList<BenefitConfirmItemDTO>();
/*  77 */     for (int i = 0; i < jsonArray.size(); i++) {
/*  78 */       JSONObject jObj = jsonArray.getJSONObject(i);
/*  79 */       String aaa036 = jObj.getString("aaa036");
/*  80 */       Double aae019 = new Double(jObj.getString("aae019"));
/*     */       
/*  82 */       BenefitConfirmItemDTO benefitConfirmItemDTO = new BenefitConfirmItemDTO();
/*  83 */       benefitConfirmItemDTO.setAaz308(aaz308);
/*  84 */       benefitConfirmItemDTO.setAaa036(aaa036);
/*  85 */       benefitConfirmItemDTO.setAae019(aae019);
/*  86 */       if (aae019.doubleValue() != 0.0D) {
/*  87 */         ac73ItemLst.add(benefitConfirmItemDTO);
/*     */       }
/*  89 */       aaa036Lst.add(aaa036);
/*     */     } 
/*  91 */     bs.setAc73ItemLst(ac73ItemLst);
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  96 */     bs.save();
/*     */ 
/*     */     
/*  99 */     long one_benefit_aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "ACD1").longValue();
/* 100 */     OnceBenefitEventBS onceBenefitEventBS = new OnceBenefitEventBS();
/*     */     
/* 102 */     OnceBenefitDTO onceBenefitDTO = new OnceBenefitDTO();
/* 103 */     CopyIgnoreProperty.copy(saveDTO, onceBenefitDTO);
/* 104 */     CopyIgnoreProperty.copy(items, onceBenefitDTO);
/* 105 */     onceBenefitDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 106 */     onceBenefitDTO.setEae003(formDTO.getAae140());
/* 107 */     onceBenefitEventBS.setOnceBenefitDTO(onceBenefitDTO);
/*     */ 
/*     */ 
/*     */     
/* 111 */     List<OnceBenefitItemDTO> onceBenefitList = new ArrayList<OnceBenefitItemDTO>();
/*     */ 
/*     */     
/* 114 */     for (int j = 0; j < ac73ItemLst.size(); j++) {
/* 115 */       OnceBenefitItemDTO onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 116 */       onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 117 */       onceBenefitItemDTO.setAaa036(((BenefitConfirmItemDTO)ac73ItemLst.get(j)).getAaa036());
/* 118 */       onceBenefitItemDTO.setAae019(((BenefitConfirmItemDTO)ac73ItemLst.get(j)).getAae019());
/* 119 */       onceBenefitItemDTO.setAaa037("绀句細鏁戝姪鍏朵粬鏀舵敮");
/* 120 */       onceBenefitItemDTO.setAae041(syscal.getPyym());
/* 121 */       onceBenefitItemDTO.setAae042(syscal.getPyym());
/* 122 */       onceBenefitItemDTO.setEac062(new Long(1L));
/* 123 */       onceBenefitItemDTO.setEac063(((BenefitConfirmItemDTO)ac73ItemLst.get(j)).getAae019());
/* 124 */       onceBenefitList.add(onceBenefitItemDTO);
/*     */     } 
/* 126 */     onceBenefitEventBS.setItems(onceBenefitList);
/*     */ 
/*     */     
/* 129 */     onceBenefitEventBS.save();
/* 130 */     AuditManager.addAudit(aaz002);
/* 131 */     PrintManager.addBillPrint("JX02010120", "", "YWRZID " + aaz002, true, 1);
/* 132 */     PrintManager.addBillPrint("JX02010121", "", "YWRZID " + aaz002, true, 2);
/* 133 */     PrintManager.addBillPrint("JX02010122", "", "YWRZID " + aaz002, true, 3);
/* 134 */     PrintManager.addBillPrint("JX02010141", "", "YWRZID " + aaz002, true, 4);
/* 135 */     return aaz002;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/* 144 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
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
/* 158 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public BankAccountDTO getReciAcc(String aae136) throws AppException {
/* 169 */     return BankAccountPublic.getBankAcc(aae136);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\dependantmgmt\payback\PayBack3VS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
