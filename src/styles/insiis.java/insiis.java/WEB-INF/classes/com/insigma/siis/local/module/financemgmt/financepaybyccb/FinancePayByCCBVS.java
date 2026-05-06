/*     */ package WEB.com.insigma.siis.local.module.financemgmt.financepaybyccb;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.finance.bs.Ad11DTO;
/*     */ import com.insigma.siis.local.business.finance.bs.Adc1DTO;
/*     */ import com.insigma.siis.local.business.finance.bs.DisposablePaymentDetailDTO;
/*     */ import com.insigma.siis.local.business.finance.bs.FinancePayByCCBBS;
/*     */ import com.insigma.siis.local.business.finance.bs.PerBankAccountDTO;
/*     */ import com.insigma.siis.local.business.finance.bs.PublicDefrayal;
/*     */ import com.insigma.siis.local.business.medicalmgmt.common.bs.FundReturnBS;
/*     */ import com.insigma.siis.local.module.financemgmt.financepaybyccb.FinancePayByCCBDTO;
/*     */ import com.insigma.siis.local.util.KeyAndValueDTO;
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
/*     */ public class FinancePayByCCBVS
/*     */   extends VSSupport
/*     */ {
/*     */   public List<KeyAndValueDTO<String, String>> getDataDictionary(String aaa102) throws AppException {
/*  33 */     return (new PublicDefrayal()).getDataDictionary("AAA121", aaa102);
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
/*     */   public List<Ad11DTO> getFinanceanteDefray(Long aac001, Long aaz001, String aaa121, String aae117, String begin_date, String end_date, String ccbflag) throws AppException {
/*  48 */     List<Ad11DTO> list = (new PublicDefrayal()).getFinanceanteDefray(aac001, aaz001, aaa121, aae117, begin_date, end_date);
/*  49 */     list = (new FinancePayByCCBBS()).checkCCBPay(list, ccbflag);
/*  50 */     return list;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<DisposablePaymentDetailDTO> getDisposablePaymentDetail(Long ead001) throws AppException {
/*  60 */     return (new PublicDefrayal()).getDisposablePaymentDetail(ead001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public PerBankAccountDTO getPerBankAccountDTO(Long aac001, String aaa082) throws AppException {
/*  71 */     return (new FinancePayByCCBBS()).getPerBankAccountDTO(aac001, aaa082);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void rollBack(Long ead001, String aaa121) throws AppException {
/*  81 */     (new FundReturnBS()).save(ead001);
/*  82 */     PublicDefrayal bs = new PublicDefrayal();
/*  83 */     bs.updateAae117(ead001, "4");
/*     */   }
/*     */   
/*     */   public KeyAndValueDTO<String, String> save(FinancePayByCCBDTO dto) throws AppException {
/*  87 */     Long aaz002 = BusinessLogBS.initializeBusLog("D10056", "2");
/*  88 */     FinancePayByCCBBS bs = new FinancePayByCCBBS();
/*  89 */     Adc1DTO adc1DTO = new Adc1DTO();
/*  90 */     BeanUtil.propertyCopy(dto, adc1DTO);
/*  91 */     bs.setAdc1DTO(adc1DTO);
/*  92 */     bs.setAaz002(aaz002);
/*  93 */     boolean flag1 = false;
/*  94 */     boolean flag2 = false;
/*  95 */     List<Long> ead001list = new ArrayList<Long>();
/*  96 */     JSONArray jList = JSONArray.fromObject(dto.getAd11listData());
/*  97 */     for (int i = 0; i < jList.size(); i++) {
/*  98 */       JSONObject jObj = jList.getJSONObject(i);
/*  99 */       boolean checked = jObj.getBoolean("check");
/* 100 */       if (checked) {
/* 101 */         if (jObj.getString("aae117").trim().equals("0") && (
/* 102 */           jObj.getString("aaa121").trim().contains("K1000") || 
/* 103 */           jObj.getString("aaa121").trim().equals("A20022"))) {
/* 104 */           flag1 = true;
/*     */         }
/*     */         
/* 107 */         if (jObj.getString("aaa121").trim().equals("N10001") || 
/* 108 */           jObj.getString("aaa121").trim().equals("A20034") || 
/* 109 */           jObj.getString("aaa121").trim().equals("A20068")) {
/* 110 */           flag2 = true;
/*     */         }
/*     */         
/* 113 */         ead001list.add(Long.valueOf(jObj.getLong("ead001")));
/*     */       } 
/*     */     } 
/* 116 */     bs.setEad001list(ead001list);
/* 117 */     if (flag1 && flag2) {
/* 118 */       throw new AppException("鍖讳繚涓庡啘淇濅笉鑳戒綔涓轰竴绗旇垂鐢ㄨ繘琛屾敮浠橈紒");
/*     */     }
/* 120 */     if (flag1 && !dto.getAae140().equals("20")) {
/* 121 */       throw new AppException("涓哄尰淇濆熀閲戜絾鍙楃悊鍙蜂笉涓哄熀鏈尰鐤楋紒");
/*     */     }
/* 123 */     if (flag2 && !dto.getAae140().equals("25")) {
/* 124 */       throw new AppException("涓哄啘淇濆熀閲戜絾鍙楃悊鍙蜂笉涓哄啘淇濓紒");
/*     */     }
/* 126 */     bs.check(dto.getEad202(), ead001list);
/* 127 */     KeyAndValueDTO<String, String> dto_return = bs.save();
/* 128 */     return dto_return;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\financemgmt\financepaybyccb\FinancePayByCCBVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
