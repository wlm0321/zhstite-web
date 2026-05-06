/*    */ package WEB.com.insigma.siis.local.module.financemgmt.finanquery;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.finance.bs.Adf1DTO;
/*    */ import com.insigma.siis.local.business.finance.bs.FinanQueryBS;
/*    */ import com.insigma.siis.local.common.finance.FinanceService;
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
/*    */ public class FinanQueryVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<Adf1DTO> getFinanceInfo(String start, String end, String eaz109) throws AppException {
/* 29 */     return (new FinanQueryBS()).getAdf1Info(start, end, eaz109);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static void save(Adf1DTO bill) throws AppException {
/* 39 */     JSONArray jList = JSONArray.fromObject(bill.getBillgridData());
/* 40 */     String eaz108 = null;
/* 41 */     for (int i = 0; i < jList.size(); i++) {
/* 42 */       JSONObject jObj = jList.getJSONObject(i);
/* 43 */       boolean checked = jObj.getBoolean("check");
/* 44 */       if (checked) {
/* 45 */         eaz108 = jObj.getString("eaz108");
/* 46 */         FinanceService.deleteUninAcctData(eaz108);
/*    */       } 
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\financemgmt\finanquery\FinanQueryVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
