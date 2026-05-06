/*     */ package WEB.com.insigma.siis.local.module.oldagemgmt.benefitbackpay;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.sys.print.PrintManager;
/*     */ import com.insigma.odin.framework.util.Arith;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitEventBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitItemDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Aa17;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ import com.insigma.siis.local.business.oldage.bs.BenefitBackPayBS;
/*     */ import com.insigma.siis.local.business.oldage.bs.BenefitOtherOncePayDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.BenefitOtherOncePayItemDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.BenefitOtherOncePaySaveDTO;
/*     */ import com.insigma.siis.local.module.oldagemgmt.benefitbackpay.BenefitBackPayFormDTO;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import net.sf.json.JSONArray;
/*     */ import net.sf.json.JSONObject;
/*     */ 
/*     */ public class BenefitBackPayVS
/*     */   extends VSSupport
/*     */ {
/*     */   public BenefitOtherOncePayDTO loadBasicMessage(Long aac001, String param1) throws AppException {
/*  32 */     BenefitBackPayBS bs = new BenefitBackPayBS();
/*  33 */     return bs.loadBasicMessage(aac001, param1);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<BenefitBackPayFormDTO> getItemsDetails(Long aac001) throws AppException {
/*  43 */     return (new BenefitBackPayBS()).getItemsDetails(aac001);
/*     */   }
/*     */ 
/*     */   
/*     */   public Long save(BenefitBackPayFormDTO formDTO) throws AppException {
/*     */     Long aaz002, aaz308;
/*  49 */     BenefitOtherOncePaySaveDTO saveDTO = new BenefitOtherOncePaySaveDTO();
/*  50 */     BeanUtil.propertyCopy(formDTO, saveDTO);
/*     */ 
/*     */     
/*  53 */     if (formDTO.getParam1() != null && formDTO.getParam1().equals("RTTRMT_CALC_GOV")) {
/*     */ 
/*     */       
/*  56 */       aaz002 = BusinessLogBS.initializeBusLog("I10052", "2");
/*     */       
/*  58 */       aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "IC06");
/*     */     }
/*     */     else {
/*     */       
/*  62 */       aaz002 = BusinessLogBS.initializeBusLog("I10046", "2");
/*     */       
/*  64 */       aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "IC06");
/*     */     } 
/*     */     
/*  67 */     SysCal syscal = new SysCal();
/*  68 */     saveDTO.setAaz308(aaz308);
/*  69 */     saveDTO.setAaz002(aaz002);
/*  70 */     saveDTO.setAae002(syscal.getPyym());
/*  71 */     saveDTO.setAae140(formDTO.getEae003());
/*  72 */     saveDTO.setEac046(Double.valueOf(Arith.mul(formDTO.getEac046().doubleValue(), -1.0D)));
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  77 */     BenefitBackPayBS bs = new BenefitBackPayBS();
/*  78 */     bs.setSaveDTO(saveDTO);
/*     */ 
/*     */     
/*  81 */     BenefitOtherOncePayItemDTO items = new BenefitOtherOncePayItemDTO();
/*  82 */     BeanUtil.propertyCopy(formDTO, items);
/*  83 */     items.setAaz308(saveDTO.getAaz308());
/*  84 */     bs.setItem(items);
/*     */     
/*  86 */     bs.save();
/*     */ 
/*     */     
/*  89 */     long one_benefit_aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "ACD1").longValue();
/*  90 */     OnceBenefitEventBS onceBenefitEventBS = new OnceBenefitEventBS();
/*     */     
/*  92 */     OnceBenefitDTO onceBenefitDTO = new OnceBenefitDTO();
/*  93 */     CopyIgnoreProperty.copy(saveDTO, onceBenefitDTO);
/*  94 */     CopyIgnoreProperty.copy(items, onceBenefitDTO);
/*  95 */     onceBenefitDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/*  96 */     onceBenefitDTO.setEae003(formDTO.getEae003());
/*  97 */     onceBenefitEventBS.setOnceBenefitDTO(onceBenefitDTO);
/*     */     
/*  99 */     List<OnceBenefitItemDTO> onceBenefitList = new ArrayList<OnceBenefitItemDTO>();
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
/* 112 */     String jsonstr = formDTO.getGridItemData();
/* 113 */     JSONArray jsonArray = JSONArray.fromObject(jsonstr);
/* 114 */     for (int i = 0; i < jsonArray.size(); i++) {
/* 115 */       JSONObject jObj = jsonArray.getJSONObject(i);
/* 116 */       OnceBenefitItemDTO onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 117 */       onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 118 */       String flag = jObj.getString("flag");
/* 119 */       if (flag.equals("true")) {
/* 120 */         onceBenefitItemDTO.setAaa036(jObj.getString("aaa036"));
/* 121 */         onceBenefitItemDTO.setAaa037(jObj.getString("aaa037"));
/*     */         
/* 123 */         List<Aa17> aa17List = HBUtil.getHBSession().createQuery("from Aa17 where aaa036=" + jObj.getString("aaa036")).list();
/* 124 */         Aa17 aa17 = aa17List.get(0);
/*     */         
/* 126 */         if (aa17.getEae004().equals("1")) {
/* 127 */           onceBenefitItemDTO.setAae019(Double.valueOf(0.0D - Double.valueOf(jObj.getString("eae046s")).doubleValue()));
/*     */         } else {
/* 129 */           onceBenefitItemDTO.setAae019(Double.valueOf(0.0D));
/*     */         } 
/* 131 */         onceBenefitItemDTO.setAae041(Long.valueOf(jObj.getString("aae041")));
/* 132 */         onceBenefitItemDTO.setAae042(Long.valueOf(jObj.getString("aae042")));
/* 133 */         onceBenefitItemDTO.setEac062(Long.valueOf("0"));
/* 134 */         onceBenefitItemDTO.setEac063(Double.valueOf(0.0D - Double.valueOf(jObj.getString("eae046s")).doubleValue()));
/* 135 */         onceBenefitList.add(onceBenefitItemDTO);
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 140 */     onceBenefitEventBS.setItems(onceBenefitList);
/*     */ 
/*     */     
/* 143 */     onceBenefitEventBS.save();
/* 144 */     AuditManager.addAudit(aaz002);
/* 145 */     PrintManager.addBillPrint("JX02010136", "", "sno " + aaz002, true, 1);
/* 146 */     PrintManager.addBillPrint("JX02010137", "", "sno " + aaz002, true, 2);
/* 147 */     PrintManager.addBillPrint("JX02010138", "", "sno " + aaz002, true, 3);
/* 148 */     PrintManager.addBillPrint("JX02010139", "", "sno " + aaz002, true, 4);
/* 149 */     return aaz002;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/* 158 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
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
/* 172 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\oldagemgmt\benefitbackpay\BenefitBackPayVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
