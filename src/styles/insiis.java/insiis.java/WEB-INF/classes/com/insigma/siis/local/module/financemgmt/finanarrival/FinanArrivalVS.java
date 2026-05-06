/*    */ package WEB.com.insigma.siis.local.module.financemgmt.finanarrival;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.common.finance.FinanceBill;
/*    */ import com.insigma.siis.local.common.finance.FinanceService;
/*    */ import com.insigma.siis.local.util.DateUtil;
/*    */ import com.lbs.leaf.cp.util.SysUtil;
/*    */ import java.util.Date;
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
/*    */ public class FinanArrivalVS
/*    */   extends VSSupport
/*    */ {
/*    */   public static List<FinanceBill> getFinanceBills0554(String start, String end) throws AppException {
/* 30 */     return FinanceService.s0554(start, end);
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
/*    */   public static void save(FinanceBill bill) throws AppException {
/* 43 */     FinanceService dosave = new FinanceService();
/* 44 */     String eaz108 = null;
/* 45 */     String eaz101 = null;
/* 46 */     Double eaz106 = null;
/* 47 */     Date aae079 = null;
/* 48 */     String aae011 = null;
/* 49 */     JSONArray jList = JSONArray.fromObject(bill.getBillgridData());
/* 50 */     for (int i = 0; i < jList.size(); i++) {
/* 51 */       JSONObject jObj = jList.getJSONObject(i);
/* 52 */       boolean checked = jObj.getBoolean("check");
/* 53 */       if (checked) {
/* 54 */         eaz108 = jObj.getString("eaz108");
/* 55 */         aae079 = DateUtil.parseDateTime(jObj.getString("aae079"));
/* 56 */         eaz101 = jObj.getString("eaz101");
/* 57 */         eaz106 = Double.valueOf(jObj.getDouble("eaz106"));
/* 58 */         aae011 = SysUtil.getCacheCurrentUser().getUser().getUsername();
/* 59 */         FinanceService.financeInAcct(eaz108, aae079, eaz101, eaz106, aae011);
/*    */       } 
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\financemgmt\finanarrival\FinanArrivalVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
