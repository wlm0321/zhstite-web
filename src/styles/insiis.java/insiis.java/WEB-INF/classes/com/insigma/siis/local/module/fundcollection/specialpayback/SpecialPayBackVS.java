/*     */ package WEB.com.insigma.siis.local.module.fundcollection.specialpayback;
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
/*     */ import com.insigma.siis.local.module.fundcollection.specialpayback.SpecialPayBackDTO;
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
/*     */ public class SpecialPayBackVS
/*     */   extends VSSupport
/*     */ {
/*     */   public Long save(SpecialPayBackDTO formDTO) throws AppException {
/*  37 */     BackInputSaveDTO saveDTO = new BackInputSaveDTO();
/*  38 */     BeanUtil.propertyCopy(formDTO, saveDTO);
/*     */ 
/*     */     
/*  41 */     Long aaz002 = BusinessLogBS.initializeBusLog(formDTO.getAaa121(), "1");
/*     */     
/*  43 */     Long aaz308 = Long.valueOf(0L);
/*     */ 
/*     */     
/*  46 */     SysCal syscal = new SysCal();
/*  47 */     saveDTO.setAaz308(aaz308);
/*  48 */     saveDTO.setAaz002(aaz002);
/*  49 */     saveDTO.setAae002(syscal.getPyym());
/*  50 */     saveDTO.setAae140("12");
/*     */     
/*  52 */     saveDTO.setAaz159(Long.valueOf(0L));
/*     */ 
/*     */     
/*  55 */     BenefitOtherOncePayItemDTO items = new BenefitOtherOncePayItemDTO();
/*  56 */     BeanUtil.propertyCopy(formDTO, items);
/*  57 */     items.setAaz308(saveDTO.getAaz308());
/*  58 */     items.setAae145("21");
/*     */     
/*  60 */     String jsonstr = formDTO.getGriddataData();
/*  61 */     List<String> aaa036Lst = new ArrayList<String>();
/*  62 */     JSONArray jsonArray = JSONArray.fromObject(jsonstr);
/*     */     
/*  64 */     List<BenefitConfirmItemDTO> ac73ItemLst = new ArrayList<BenefitConfirmItemDTO>();
/*  65 */     for (int i = 0; i < jsonArray.size(); i++) {
/*  66 */       String aaa036; Double aae019; int nowI = i + 1;
/*  67 */       JSONObject jObj = jsonArray.getJSONObject(i);
/*     */ 
/*     */       
/*  70 */       if (jObj.containsKey("eaa050")) {
/*  71 */         if (jObj.getString("eaa050") != null && !jObj.getString("eaa050").equals("")) {
/*  72 */           aaa036 = jObj.getString("eaa050");
/*     */         } else {
/*  74 */           throw new AppException("绗? + nowI + "鏉℃暟鎹敹鍥為」鐩笉鑳戒负绌?璇锋鏌?");
/*     */         } 
/*     */       } else {
/*  77 */         throw new AppException("绗? + nowI + "鏉℃暟鎹敹鍥為」鐩笉鑳戒负绌?璇锋鏌?");
/*     */       } 
/*     */       
/*  80 */       if (jObj.containsKey("aae019")) {
/*  81 */         if (jObj.getString("aae019") != null && !jObj.getString("aae019").equals("")) {
/*  82 */           aae019 = new Double(jObj.getString("aae019"));
/*     */         } else {
/*  84 */           throw new AppException("绗? + nowI + "鏉℃暟鎹」鐩噾棰濅笉鑳戒负绌?璇锋鏌?");
/*     */         } 
/*     */       } else {
/*  87 */         throw new AppException("绗? + nowI + "鏉℃暟鎹」鐩噾棰濅笉鑳戒负绌?璇锋鏌?");
/*     */       } 
/*  89 */       BenefitConfirmItemDTO benefitConfirmItemDTO = new BenefitConfirmItemDTO();
/*  90 */       benefitConfirmItemDTO.setAaz308(aaz308);
/*  91 */       benefitConfirmItemDTO.setAaa036(aaa036);
/*  92 */       benefitConfirmItemDTO.setAae019(aae019);
/*  93 */       if (aae019.doubleValue() != 0.0D) {
/*  94 */         ac73ItemLst.add(benefitConfirmItemDTO);
/*     */       }
/*  96 */       aaa036Lst.add(aaa036);
/*     */     } 
/*     */ 
/*     */     
/* 100 */     long one_benefit_aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "ACD1").longValue();
/* 101 */     OnceBenefitEventBS onceBenefitEventBS = new OnceBenefitEventBS();
/*     */     
/* 103 */     OnceBenefitDTO onceBenefitDTO = new OnceBenefitDTO();
/* 104 */     CopyIgnoreProperty.copy(saveDTO, onceBenefitDTO);
/* 105 */     CopyIgnoreProperty.copy(items, onceBenefitDTO);
/* 106 */     onceBenefitDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 107 */     onceBenefitDTO.setEae003("0");
/* 108 */     onceBenefitEventBS.setOnceBenefitDTO(onceBenefitDTO);
/* 109 */     onceBenefitDTO.setEac046(Double.valueOf(-onceBenefitDTO.getEac046().doubleValue()));
/*     */     
/* 111 */     List<OnceBenefitItemDTO> onceBenefitList = new ArrayList<OnceBenefitItemDTO>();
/*     */     
/* 113 */     for (int j = 0; j < ac73ItemLst.size(); j++) {
/* 114 */       OnceBenefitItemDTO onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 115 */       onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 116 */       onceBenefitItemDTO.setAaa036(((BenefitConfirmItemDTO)ac73ItemLst.get(j)).getAaa036());
/* 117 */       onceBenefitItemDTO.setAae019(Double.valueOf(-((BenefitConfirmItemDTO)ac73ItemLst.get(j)).getAae019().doubleValue()));
/* 118 */       onceBenefitItemDTO.setAaa037("鐗规畩鏀粯閲戦鏀跺洖");
/* 119 */       onceBenefitItemDTO.setAae041(syscal.getPyym());
/* 120 */       onceBenefitItemDTO.setAae042(syscal.getPyym());
/* 121 */       onceBenefitItemDTO.setEac062(new Long(1L));
/* 122 */       onceBenefitItemDTO.setEac063(Double.valueOf(-((BenefitConfirmItemDTO)ac73ItemLst.get(j)).getAae019().doubleValue()));
/* 123 */       onceBenefitList.add(onceBenefitItemDTO);
/*     */     } 
/* 125 */     onceBenefitEventBS.setItems(onceBenefitList);
/*     */ 
/*     */     
/* 128 */     onceBenefitEventBS.save();
/* 129 */     AuditManager.addAudit(aaz002);
/* 130 */     PrintManager.addBillPrint("JX02010148", "", " aaz002 " + aaz002, true, 1);
/* 131 */     PrintManager.addBillPrint("JX02010149", "", " aaz002 " + aaz002, true, 2);
/* 132 */     PrintManager.addBillPrint("JX02010150", "", " aaz002 " + aaz002, true, 3);
/* 133 */     PrintManager.addBillPrint("JX02010151", "", " aaz002 " + aaz002, true, 4);
/* 134 */     return aaz002;
/*     */   }
/*     */ 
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
/* 152 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\fundcollection\specialpayback\SpecialPayBackVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
