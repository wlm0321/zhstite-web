/*    */ package WEB.com.insigma.siis.local.module.netbank.netbankpayment;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.netbank.bs.NetBankPaymentBS;
/*    */ import com.insigma.siis.local.business.netbank.bs.NetBankPaymentDTO;
/*    */ import java.util.ArrayList;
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
/*    */ public class NetBankPaymentVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<NetBankPaymentDTO> doQuery(String eae054, String aae036_b, String aae036_a, String aac003) throws AppException {
/* 27 */     return (new NetBankPaymentBS()).doQuery(eae054, aae036_b, aae036_a, aac003);
/*    */   }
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
/*    */   public void doPayByNetBank(String gridJsonStr) throws AppException {
/* 40 */     List<NetBankPaymentDTO> items = new ArrayList<NetBankPaymentDTO>();
/* 41 */     JSONArray jList = JSONArray.fromObject(gridJsonStr);
/*    */     
/* 43 */     for (int i = 0; i < jList.size(); i++) {
/* 44 */       JSONObject jObj = jList.getJSONObject(i);
/* 45 */       NetBankPaymentDTO dto = new NetBankPaymentDTO();
/* 46 */       dto.setEad001(Long.valueOf(jObj.getLong("ead001")));
/* 47 */       dto.setAac003(jObj.getString("aac003"));
/* 48 */       dto.setEaz122(jObj.getString("eaz122"));
/* 49 */       dto.setEae055(jObj.getString("eae055"));
/* 50 */       dto.setEae056(jObj.getString("eae056"));
/* 51 */       items.add(dto);
/*    */     } 
/*    */     
/* 54 */     (new NetBankPaymentBS()).doPayByNetBank(items);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\netbank\netbankpayment\NetBankPaymentVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
