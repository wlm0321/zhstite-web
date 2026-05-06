/*    */ package WEB.com.insigma.siis.local.module.fundcollection.paymentwageparamaintain;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.fundcollect.bs.PaymentWageDeclareEventBS;
/*    */ import com.insigma.siis.local.module.fundcollection.paymentwageparamaintain.PaymentWageParaMaiatainDTO;
/*    */ import java.util.List;
/*    */ import net.sf.json.JSONArray;
/*    */ import net.sf.json.JSONObject;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class PaymentWageParaMaiatainVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<PaymentWageParaMaiatainDTO> getPaymentWageParaInfo(String aab019, String eaz002) throws AppException {
/* 31 */     PaymentWageDeclareEventBS declareBs = new PaymentWageDeclareEventBS();
/* 32 */     List<PaymentWageParaMaiatainDTO> paraLst = declareBs.getPaymentWageParaInfo(aab019, eaz002);
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 52 */     return paraLst;
/*    */   }
/*    */   
/*    */   public void save(PaymentWageParaMaiatainDTO dto) throws AppException {
/* 56 */     PaymentWageDeclareEventBS bs = new PaymentWageDeclareEventBS();
/* 57 */     JSONArray jList = JSONArray.fromObject(dto.getPayment1Data()); int i;
/* 58 */     for (i = 0; i < jList.size(); i++) {
/* 59 */       JSONObject jObj = jList.getJSONObject(i);
/* 60 */       boolean checked = jObj.getBoolean("check");
/* 61 */       if (checked) {
/* 62 */         bs.savePaymentWagePara(jObj, dto.getAab019(), "0");
/*    */       }
/*    */     } 
/* 65 */     jList = JSONArray.fromObject(dto.getPayment2Data());
/* 66 */     for (i = 0; i < jList.size(); i++) {
/* 67 */       JSONObject jObj = jList.getJSONObject(i);
/* 68 */       boolean checked = jObj.getBoolean("check");
/* 69 */       if (checked)
/* 70 */         bs.savePaymentWagePara(jObj, dto.getAab019(), "1"); 
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\fundcollection\paymentwageparamaintain\PaymentWageParaMaiatainVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
