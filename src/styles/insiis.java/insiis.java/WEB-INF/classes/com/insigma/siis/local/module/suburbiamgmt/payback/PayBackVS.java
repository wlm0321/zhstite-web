/*     */ package WEB.com.insigma.siis.local.module.suburbiamgmt.payback;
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
/*     */ import com.insigma.siis.local.business.suburbiamgmt.bs.OldBenfitconfirmBS;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.bs.OldBenfitconfirmDTO;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.bs.PayBackBS;
/*     */ import com.insigma.siis.local.common.BankAccount.BankAccountDTO;
/*     */ import com.insigma.siis.local.common.BankAccount.BankAccountPublic;
/*     */ import com.insigma.siis.local.module.suburbiamgmt.payback.PayBackForm;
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
/*     */ public class PayBackVS
/*     */   extends VSSupport
/*     */ {
/*     */   public BenefitChangedDTO loadBasicMessage(Long aac001) throws AppException {
/*  46 */     PayBackBS bs = new PayBackBS();
/*  47 */     return bs.loadBasicMessage(aac001);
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
/*  58 */     OldBenfitconfirmBS bs = new OldBenfitconfirmBS();
/*  59 */     return bs.basicVerify(aac001);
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
/*  70 */     return (new PayBackBS()).getReciAcc(aae136);
/*     */   }
/*     */ 
/*     */   
/*     */   public BankAccountDTO takeBindingBankCard(Long aac001) throws AppException {
/*  75 */     return BankAccountPublic.takeBindingBankCard(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Long save(PayBackForm formDTO) throws AppException {
/*  82 */     BackInputSaveDTO saveDTO = new BackInputSaveDTO();
/*  83 */     BeanUtil.propertyCopy(formDTO, saveDTO);
/*     */ 
/*     */     
/*  86 */     Long aaz002 = BusinessLogBS.initializeBusLog("T20011", "2");
/*     */     
/*  88 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "IC06");
/*     */     
/*  90 */     SysCal syscal = new SysCal();
/*  91 */     saveDTO.setAaz308(aaz308);
/*  92 */     saveDTO.setAaz002(aaz002);
/*  93 */     saveDTO.setAae002(syscal.getPyym());
/*  94 */     saveDTO.setAae140("12");
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  99 */     PayBackBS bs = new PayBackBS();
/* 100 */     bs.setSaveDTO(saveDTO);
/*     */ 
/*     */     
/* 103 */     BenefitOtherOncePayItemDTO items = new BenefitOtherOncePayItemDTO();
/* 104 */     BeanUtil.propertyCopy(formDTO, items);
/* 105 */     items.setAaz308(saveDTO.getAaz308());
/* 106 */     bs.setItem(items);
/*     */ 
/*     */     
/* 109 */     String jsonstr = formDTO.getGriddataData();
/* 110 */     List<String> aaa036Lst = new ArrayList<String>();
/* 111 */     JSONArray jsonArray = JSONArray.fromObject(jsonstr);
/* 112 */     List<BenefitConfirmItemDTO> ac73ItemLst = new ArrayList<BenefitConfirmItemDTO>();
/* 113 */     for (int i = 0; i < jsonArray.size(); i++) {
/* 114 */       JSONObject jObj = jsonArray.getJSONObject(i);
/* 115 */       String aaa036 = jObj.getString("aaa036");
/* 116 */       Double aae019 = new Double(jObj.getString("aae019"));
/*     */       
/* 118 */       BenefitConfirmItemDTO benefitConfirmItemDTO = new BenefitConfirmItemDTO();
/* 119 */       benefitConfirmItemDTO.setAaz308(aaz308);
/* 120 */       benefitConfirmItemDTO.setAaa036(aaa036);
/* 121 */       benefitConfirmItemDTO.setAae019(aae019);
/* 122 */       if (aae019.doubleValue() != 0.0D) {
/* 123 */         ac73ItemLst.add(benefitConfirmItemDTO);
/*     */       }
/* 125 */       aaa036Lst.add(aaa036);
/*     */     } 
/* 127 */     bs.setAc73ItemLst(ac73ItemLst);
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 132 */     bs.save();
/*     */ 
/*     */     
/* 135 */     long one_benefit_aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "ACD1").longValue();
/* 136 */     OnceBenefitEventBS onceBenefitEventBS = new OnceBenefitEventBS();
/*     */     
/* 138 */     OnceBenefitDTO onceBenefitDTO = new OnceBenefitDTO();
/* 139 */     CopyIgnoreProperty.copy(saveDTO, onceBenefitDTO);
/* 140 */     CopyIgnoreProperty.copy(items, onceBenefitDTO);
/* 141 */     onceBenefitDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 142 */     onceBenefitDTO.setEae003("12");
/* 143 */     onceBenefitEventBS.setOnceBenefitDTO(onceBenefitDTO);
/*     */ 
/*     */ 
/*     */     
/* 147 */     List<OnceBenefitItemDTO> onceBenefitList = new ArrayList<OnceBenefitItemDTO>();
/*     */ 
/*     */     
/* 150 */     for (int j = 0; j < ac73ItemLst.size(); j++) {
/* 151 */       OnceBenefitItemDTO onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 152 */       onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 153 */       onceBenefitItemDTO.setAaa036(((BenefitConfirmItemDTO)ac73ItemLst.get(j)).getAaa036());
/* 154 */       onceBenefitItemDTO.setAae019(((BenefitConfirmItemDTO)ac73ItemLst.get(j)).getAae019());
/* 155 */       onceBenefitItemDTO.setAaa037("灞呬繚鍏朵粬鏀舵敮");
/* 156 */       onceBenefitItemDTO.setAae041(syscal.getPyym());
/* 157 */       onceBenefitItemDTO.setAae042(syscal.getPyym());
/* 158 */       onceBenefitItemDTO.setEac062(new Long(1L));
/* 159 */       onceBenefitItemDTO.setEac063(((BenefitConfirmItemDTO)ac73ItemLst.get(j)).getAae019());
/* 160 */       onceBenefitList.add(onceBenefitItemDTO);
/*     */     } 
/* 162 */     onceBenefitEventBS.setItems(onceBenefitList);
/*     */ 
/*     */     
/* 165 */     onceBenefitEventBS.save();
/* 166 */     AuditManager.addAudit(aaz002);
/* 167 */     PrintManager.addBillPrint("JX02010072", "", "YWRZID " + aaz002, true, 1);
/* 168 */     PrintManager.addBillPrint("JX02010104", "", "YWRZID " + aaz002, true, 2);
/* 169 */     PrintManager.addBillPrint("JX02010105", "", "YWRZID " + aaz002, true, 3);
/* 170 */     PrintManager.addBillPrint("JX02010140", "", "YWRZID " + aaz002, true, 3);
/* 171 */     return aaz002;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/* 180 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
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
/* 215 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\suburbiamgmt\payback\PayBackVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
