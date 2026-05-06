/*    */ package WEB.com.insigma.siis.local.module.netbank.netbankquery;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.netbank.bs.NetBankPaymentDTO;
/*    */ import com.insigma.siis.local.business.netbank.bs.NetBankQueryBS;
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
/*    */ public class NetBankQueryVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<NetBankPaymentDTO> doQuery(String aae036_b, String aae036_a) throws AppException {
/* 26 */     return (new NetBankQueryBS()).doQuery(aae036_b, aae036_a);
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
/*    */   public void doQueryByNetBank(String gridJsonStr) throws AppException {
/* 39 */     List<NetBankPaymentDTO> items = new ArrayList<NetBankPaymentDTO>();
/* 40 */     JSONArray jList = JSONArray.fromObject(gridJsonStr);
/*    */     
/* 42 */     for (int i = 0; i < jList.size(); i++) {
/* 43 */       JSONObject jObj = jList.getJSONObject(i);
/* 44 */       NetBankPaymentDTO dto = new NetBankPaymentDTO();
/* 45 */       dto.setEad001(Long.valueOf(jObj.getLong("ead001")));
/* 46 */       dto.setEaz111(jObj.getString("eaz111"));
/* 47 */       dto.setEaz112(jObj.getString("eaz112"));
/* 48 */       items.add(dto);
/*    */     } 
/*    */     
/* 51 */     (new NetBankQueryBS()).doQueryByNetBank(items);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\netbank\netbankquery\NetBankQueryVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
