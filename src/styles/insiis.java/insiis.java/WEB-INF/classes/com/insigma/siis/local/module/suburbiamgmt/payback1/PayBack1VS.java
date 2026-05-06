/*     */ package WEB.com.insigma.siis.local.module.suburbiamgmt.payback1;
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
/*     */ import com.insigma.siis.local.business.suburbiamgmt.bs.PayBack1BS;
/*     */ import com.insigma.siis.local.module.suburbiamgmt.payback1.PayBack1Form;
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
/*     */ public class PayBack1VS
/*     */   extends VSSupport
/*     */ {
/*     */   public BenefitChangedDTO loadBasicMessage(Long aac001) throws AppException {
/*  40 */     PayBack1BS bs = new PayBack1BS();
/*  41 */     return bs.loadBasicMessage(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Long save(PayBack1Form formDTO) throws AppException {
/*  47 */     BackInputSaveDTO saveDTO = new BackInputSaveDTO();
/*  48 */     BeanUtil.propertyCopy(formDTO, saveDTO);
/*     */ 
/*     */     
/*  51 */     Long aaz002 = BusinessLogBS.initializeBusLog("T20020", "2");
/*     */     
/*  53 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "IC06");
/*     */     
/*  55 */     SysCal syscal = new SysCal();
/*  56 */     saveDTO.setAaz308(aaz308);
/*  57 */     saveDTO.setAaz002(aaz002);
/*  58 */     saveDTO.setAae002(syscal.getPyym());
/*  59 */     saveDTO.setAae140("12");
/*  60 */     PayBack1BS bs = new PayBack1BS();
/*  61 */     saveDTO.setEac046(Double.valueOf(saveDTO.getEac046().doubleValue() * -1.0D));
/*  62 */     bs.setSaveDTO(saveDTO);
/*     */ 
/*     */     
/*  65 */     BenefitOtherOncePayItemDTO items = new BenefitOtherOncePayItemDTO();
/*  66 */     BeanUtil.propertyCopy(formDTO, items);
/*  67 */     items.setAaz308(saveDTO.getAaz308());
/*  68 */     bs.setItem(items);
/*     */ 
/*     */     
/*  71 */     String jsonstr = formDTO.getGriddataData();
/*  72 */     List<String> aaa036Lst = new ArrayList<String>();
/*  73 */     JSONArray jsonArray = JSONArray.fromObject(jsonstr);
/*  74 */     List<BenefitConfirmItemDTO> ac73ItemLst = new ArrayList<BenefitConfirmItemDTO>();
/*  75 */     for (int i = 0; i < jsonArray.size(); i++) {
/*  76 */       JSONObject jObj = jsonArray.getJSONObject(i);
/*  77 */       String aaa036 = jObj.getString("aaa036");
/*  78 */       Double aae019 = new Double(jObj.getString("aae019"));
/*     */       
/*  80 */       BenefitConfirmItemDTO benefitConfirmItemDTO = new BenefitConfirmItemDTO();
/*  81 */       benefitConfirmItemDTO.setAaz308(aaz308);
/*  82 */       benefitConfirmItemDTO.setAaa036(aaa036);
/*  83 */       benefitConfirmItemDTO.setAae019(Double.valueOf(aae019.doubleValue() * -1.0D));
/*  84 */       if (aae019.doubleValue() != 0.0D) {
/*  85 */         ac73ItemLst.add(benefitConfirmItemDTO);
/*     */       }
/*  87 */       aaa036Lst.add(aaa036);
/*     */     } 
/*  89 */     bs.setAc73ItemLst(ac73ItemLst);
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  94 */     bs.save();
/*     */ 
/*     */     
/*  97 */     long one_benefit_aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "ACD1").longValue();
/*  98 */     OnceBenefitEventBS onceBenefitEventBS = new OnceBenefitEventBS();
/*     */     
/* 100 */     OnceBenefitDTO onceBenefitDTO = new OnceBenefitDTO();
/* 101 */     CopyIgnoreProperty.copy(saveDTO, onceBenefitDTO);
/* 102 */     CopyIgnoreProperty.copy(items, onceBenefitDTO);
/* 103 */     onceBenefitDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 104 */     onceBenefitDTO.setEae003("12");
/* 105 */     onceBenefitEventBS.setOnceBenefitDTO(onceBenefitDTO);
/*     */ 
/*     */ 
/*     */     
/* 109 */     List<OnceBenefitItemDTO> onceBenefitList = new ArrayList<OnceBenefitItemDTO>();
/*     */ 
/*     */     
/* 112 */     for (int j = 0; j < ac73ItemLst.size(); j++) {
/* 113 */       OnceBenefitItemDTO onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 114 */       onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 115 */       onceBenefitItemDTO.setAaa036(((BenefitConfirmItemDTO)ac73ItemLst.get(j)).getAaa036());
/* 116 */       onceBenefitItemDTO.setAae019(((BenefitConfirmItemDTO)ac73ItemLst.get(j)).getAae019());
/* 117 */       onceBenefitItemDTO.setAaa037("221鏂囦欢璐㈠姟鏀跺洖");
/* 118 */       onceBenefitItemDTO.setAae041(syscal.getPyym());
/* 119 */       onceBenefitItemDTO.setAae042(syscal.getPyym());
/* 120 */       onceBenefitItemDTO.setEac062(new Long(1L));
/* 121 */       onceBenefitItemDTO.setEac063(((BenefitConfirmItemDTO)ac73ItemLst.get(j)).getAae019());
/* 122 */       onceBenefitList.add(onceBenefitItemDTO);
/*     */     } 
/* 124 */     onceBenefitEventBS.setItems(onceBenefitList);
/*     */ 
/*     */     
/* 127 */     onceBenefitEventBS.save();
/* 128 */     AuditManager.addAudit(aaz002);
/* 129 */     PrintManager.addBillPrint("JX02010112", "", "YWRZID " + aaz002, false, 1);
/* 130 */     PrintManager.addBillPrint("JX02010113", "", "YWRZID " + aaz002, false, 2);
/* 131 */     PrintManager.addBillPrint("JX02010114", "", "YWRZID " + aaz002, false, 3);
/* 132 */     PrintManager.addBillPrint("JX02010118", "", "YWRZID " + aaz002, false, 4);
/* 133 */     return aaz002;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/* 142 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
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
/* 154 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\suburbiamgmt\payback1\PayBack1VS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
