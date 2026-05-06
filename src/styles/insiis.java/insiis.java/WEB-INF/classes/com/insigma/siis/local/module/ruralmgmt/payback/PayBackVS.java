/*     */ package WEB.com.insigma.siis.local.module.ruralmgmt.payback;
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
/*     */ import com.insigma.siis.local.business.ruralmgmt.bs.PayBackBS;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.bs.BackInputSaveDTO;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.bs.BenefitChangedDTO;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.bs.OldBenfitconfirmBS;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.bs.OldBenfitconfirmDTO;
/*     */ import com.insigma.siis.local.common.BankAccount.BankAccountDTO;
/*     */ import com.insigma.siis.local.common.BankAccount.BankAccountPublic;
/*     */ import com.insigma.siis.local.module.ruralmgmt.payback.PayBackFormDTO;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class PayBackVS
/*     */   extends VSSupport
/*     */ {
/*     */   public BenefitChangedDTO loadBasicMessage(Long aac001) throws AppException {
/*  49 */     PayBackBS bs = new PayBackBS();
/*  50 */     return bs.loadBasicMessage(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<OldBenfitconfirmDTO> basicVerify(Long aac001) throws AppException {
/*  61 */     OldBenfitconfirmBS bs = new OldBenfitconfirmBS();
/*  62 */     return bs.basicVerify(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public OnceBenefitDTO getReciAcc(String aae136) {
/*  73 */     return (new PayBackBS()).getReciAcc(aae136);
/*     */   }
/*     */ 
/*     */   
/*     */   public BankAccountDTO takeBindingBankCard(Long aac001) throws AppException {
/*  78 */     return BankAccountPublic.takeBindingBankCard(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Long save(PayBackFormDTO formDTO) throws AppException {
/*  85 */     BackInputSaveDTO saveDTO = new BackInputSaveDTO();
/*  86 */     BeanUtil.propertyCopy(formDTO, saveDTO);
/*     */ 
/*     */     
/*  89 */     Long aaz002 = BusinessLogBS.initializeBusLog("T30021", "2");
/*     */     
/*  91 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "IC06");
/*     */     
/*  93 */     SysCal syscal = new SysCal();
/*  94 */     saveDTO.setAaz308(aaz308);
/*  95 */     saveDTO.setAaz002(aaz002);
/*  96 */     saveDTO.setAae002(syscal.getPyym());
/*  97 */     saveDTO.setAae140("14");
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 102 */     PayBackBS bs = new PayBackBS();
/* 103 */     bs.setSaveDTO(saveDTO);
/*     */ 
/*     */     
/* 106 */     BenefitOtherOncePayItemDTO items = new BenefitOtherOncePayItemDTO();
/* 107 */     BeanUtil.propertyCopy(formDTO, items);
/* 108 */     items.setAaz308(saveDTO.getAaz308());
/* 109 */     bs.setItem(items);
/*     */ 
/*     */     
/* 112 */     String jsonstr = formDTO.getGriddataData();
/* 113 */     List<String> aaa036Lst = new ArrayList<String>();
/* 114 */     JSONArray jsonArray = JSONArray.fromObject(jsonstr);
/* 115 */     List<BenefitConfirmItemDTO> ac73ItemLst = new ArrayList<BenefitConfirmItemDTO>();
/* 116 */     for (int i = 0; i < jsonArray.size(); i++) {
/* 117 */       JSONObject jObj = jsonArray.getJSONObject(i);
/* 118 */       String aaa036 = jObj.getString("aaa036");
/* 119 */       Double aae019 = new Double(jObj.getString("aae019"));
/*     */       
/* 121 */       BenefitConfirmItemDTO benefitConfirmItemDTO = new BenefitConfirmItemDTO();
/* 122 */       benefitConfirmItemDTO.setAaz308(aaz308);
/* 123 */       benefitConfirmItemDTO.setAaa036(aaa036);
/* 124 */       benefitConfirmItemDTO.setAae019(aae019);
/* 125 */       if (aae019.doubleValue() != 0.0D) {
/* 126 */         ac73ItemLst.add(benefitConfirmItemDTO);
/*     */       }
/* 128 */       aaa036Lst.add(aaa036);
/*     */     } 
/* 130 */     bs.setAc73ItemLst(ac73ItemLst);
/* 131 */     bs.save();
/*     */     
/* 133 */     long one_benefit_aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "ACD1").longValue();
/* 134 */     OnceBenefitEventBS onceBenefitEventBS = new OnceBenefitEventBS();
/*     */     
/* 136 */     OnceBenefitDTO onceBenefitDTO = new OnceBenefitDTO();
/* 137 */     CopyIgnoreProperty.copy(saveDTO, onceBenefitDTO);
/* 138 */     CopyIgnoreProperty.copy(items, onceBenefitDTO);
/* 139 */     onceBenefitDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 140 */     onceBenefitDTO.setEae003("14");
/* 141 */     onceBenefitEventBS.setOnceBenefitDTO(onceBenefitDTO);
/*     */ 
/*     */     
/* 144 */     List<OnceBenefitItemDTO> onceBenefitList = new ArrayList<OnceBenefitItemDTO>();
/* 145 */     for (int j = 0; j < ac73ItemLst.size(); j++) {
/* 146 */       OnceBenefitItemDTO onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 147 */       onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 148 */       onceBenefitItemDTO.setAaa036(((BenefitConfirmItemDTO)ac73ItemLst.get(j)).getAaa036());
/* 149 */       onceBenefitItemDTO.setAae019(((BenefitConfirmItemDTO)ac73ItemLst.get(j)).getAae019());
/* 150 */       onceBenefitItemDTO.setAaa037("鍐滀繚鍏朵粬鏀舵敮");
/* 151 */       onceBenefitItemDTO.setAae041(syscal.getPyym());
/* 152 */       onceBenefitItemDTO.setAae042(syscal.getPyym());
/* 153 */       onceBenefitItemDTO.setEac062(new Long(1L));
/* 154 */       onceBenefitItemDTO.setEac063(((BenefitConfirmItemDTO)ac73ItemLst.get(j)).getAae019());
/* 155 */       onceBenefitList.add(onceBenefitItemDTO);
/*     */     } 
/* 157 */     onceBenefitEventBS.setItems(onceBenefitList);
/*     */ 
/*     */     
/* 160 */     onceBenefitEventBS.save();
/*     */     
/* 162 */     PrintManager.addBillPrint("JX02010161", "", "YWRZID " + aaz002, true, 1);
/* 163 */     PrintManager.addBillPrint("JX02010162", "", "YWRZID " + aaz002, true, 2);
/* 164 */     PrintManager.addBillPrint("JX02010163", "", "YWRZID " + aaz002, true, 3);
/* 165 */     PrintManager.addBillPrint("JX02010164", "", "YWRZID " + aaz002, true, 4);
/* 166 */     AuditManager.addAudit(aaz002);
/* 167 */     return aaz002;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/* 177 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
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
/* 211 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\ruralmgmt\payback\PayBackVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
