/*     */ package WEB.com.insigma.siis.local.module.suburbiamgmt.specialpay;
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
/*     */ import com.insigma.siis.local.business.suburbiamgmt.bs.SpecialPayBS;
/*     */ import com.insigma.siis.local.module.suburbiamgmt.specialpay.SpecialPayFormDTO;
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
/*     */ public class SpecialPayVS
/*     */   extends VSSupport
/*     */ {
/*     */   public BenefitChangedDTO loadBasicMessage(Long aac001) throws AppException {
/*  40 */     SpecialPayBS bs = new SpecialPayBS();
/*  41 */     return bs.loadBasicMessage(aac001);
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
/*  52 */     OldBenfitconfirmBS bs = new OldBenfitconfirmBS();
/*  53 */     return bs.basicVerify(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Long save(SpecialPayFormDTO formDTO) throws AppException {
/*  64 */     BackInputSaveDTO saveDTO = new BackInputSaveDTO();
/*  65 */     BeanUtil.propertyCopy(formDTO, saveDTO);
/*     */ 
/*     */     
/*  68 */     Long aaz002 = BusinessLogBS.initializeBusLog("T20011", "2");
/*     */     
/*  70 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "IC06");
/*     */     
/*  72 */     SysCal syscal = new SysCal();
/*  73 */     saveDTO.setAaz308(aaz308);
/*  74 */     saveDTO.setAaz002(aaz002);
/*  75 */     saveDTO.setAae002(syscal.getPyym());
/*  76 */     saveDTO.setAae140("12");
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  81 */     PayBackBS bs = new PayBackBS();
/*  82 */     bs.setSaveDTO(saveDTO);
/*     */ 
/*     */     
/*  85 */     BenefitOtherOncePayItemDTO items = new BenefitOtherOncePayItemDTO();
/*  86 */     BeanUtil.propertyCopy(formDTO, items);
/*  87 */     items.setAaz308(saveDTO.getAaz308());
/*  88 */     bs.setItem(items);
/*     */ 
/*     */     
/*  91 */     String jsonstr = formDTO.getGriddataData();
/*  92 */     List<String> aaa036Lst = new ArrayList<String>();
/*  93 */     JSONArray jsonArray = JSONArray.fromObject(jsonstr);
/*  94 */     List<BenefitConfirmItemDTO> ac73ItemLst = new ArrayList<BenefitConfirmItemDTO>();
/*  95 */     for (int i = 0; i < jsonArray.size(); i++) {
/*  96 */       JSONObject jObj = jsonArray.getJSONObject(i);
/*  97 */       String aaa036 = jObj.getString("aaa036");
/*  98 */       Double aae019 = new Double(jObj.getString("aae019"));
/*     */       
/* 100 */       BenefitConfirmItemDTO benefitConfirmItemDTO = new BenefitConfirmItemDTO();
/* 101 */       benefitConfirmItemDTO.setAaz308(aaz308);
/* 102 */       benefitConfirmItemDTO.setAaa036(aaa036);
/* 103 */       benefitConfirmItemDTO.setAae019(aae019);
/* 104 */       if (aae019.doubleValue() != 0.0D) {
/* 105 */         ac73ItemLst.add(benefitConfirmItemDTO);
/*     */       }
/* 107 */       aaa036Lst.add(aaa036);
/*     */     } 
/* 109 */     bs.setAc73ItemLst(ac73ItemLst);
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 114 */     bs.save();
/*     */ 
/*     */     
/* 117 */     long one_benefit_aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "ACD1").longValue();
/* 118 */     OnceBenefitEventBS onceBenefitEventBS = new OnceBenefitEventBS();
/*     */     
/* 120 */     OnceBenefitDTO onceBenefitDTO = new OnceBenefitDTO();
/* 121 */     CopyIgnoreProperty.copy(saveDTO, onceBenefitDTO);
/* 122 */     CopyIgnoreProperty.copy(items, onceBenefitDTO);
/* 123 */     onceBenefitDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 124 */     onceBenefitDTO.setEae003("12");
/* 125 */     onceBenefitEventBS.setOnceBenefitDTO(onceBenefitDTO);
/*     */ 
/*     */ 
/*     */     
/* 129 */     List<OnceBenefitItemDTO> onceBenefitList = new ArrayList<OnceBenefitItemDTO>();
/*     */ 
/*     */     
/* 132 */     for (int j = 0; j < ac73ItemLst.size(); j++) {
/* 133 */       OnceBenefitItemDTO onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 134 */       onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 135 */       onceBenefitItemDTO.setAaa036(((BenefitConfirmItemDTO)ac73ItemLst.get(j)).getAaa036());
/* 136 */       onceBenefitItemDTO.setAae019(((BenefitConfirmItemDTO)ac73ItemLst.get(j)).getAae019());
/* 137 */       onceBenefitItemDTO.setAaa037("灞呬繚鍏朵粬鏀舵敮");
/* 138 */       onceBenefitItemDTO.setAae041(syscal.getPyym());
/* 139 */       onceBenefitItemDTO.setAae042(syscal.getPyym());
/* 140 */       onceBenefitItemDTO.setEac062(new Long(1L));
/* 141 */       onceBenefitItemDTO.setEac063(((BenefitConfirmItemDTO)ac73ItemLst.get(j)).getAae019());
/* 142 */       onceBenefitList.add(onceBenefitItemDTO);
/*     */     } 
/* 144 */     onceBenefitEventBS.setItems(onceBenefitList);
/*     */ 
/*     */     
/* 147 */     onceBenefitEventBS.save();
/* 148 */     AuditManager.addAudit(aaz002);
/* 149 */     PrintManager.addBillPrint("JX02010072", "", "YWRZID " + aaz002, true, 1);
/* 150 */     PrintManager.addBillPrint("JX02010104", "", "YWRZID " + aaz002, true, 2);
/* 151 */     PrintManager.addBillPrint("JX02010105", "", "YWRZID " + aaz002, true, 3);
/* 152 */     return aaz002;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/* 161 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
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
/* 173 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\suburbiamgmt\specialpay\SpecialPayVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
