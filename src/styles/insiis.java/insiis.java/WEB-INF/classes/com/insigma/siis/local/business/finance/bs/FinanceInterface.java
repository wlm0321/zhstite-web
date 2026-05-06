/*    */ package WEB.com.insigma.siis.local.business.finance.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.finance.bs.Ifinance;
/*    */ import com.insigma.siis.local.util.KeyAndValueDTO;
/*    */ import java.sql.CallableStatement;
/*    */ import java.sql.SQLException;
/*    */ import java.util.List;
/*    */ import net.sf.json.JSONArray;
/*    */ import net.sf.json.JSONObject;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class FinanceInterface
/*    */   implements Ifinance
/*    */ {
/*    */   public String financeinterface(String paraIn) throws AppException {
/* 22 */     HBSession session = HBUtil.getHBSession();
/* 23 */     session.flush();
/*    */     
/* 25 */     String paraOut = null;
/* 26 */     CallableStatement proc = null;
/*    */     try {
/* 28 */       proc = session.connection().prepareCall("{ call SBP_FINANCEINTERFACE.p_Financeinterface(?,?) }");
/* 29 */       proc.setString(1, paraIn);
/* 30 */       proc.registerOutParameter(2, 12);
/* 31 */       proc.execute();
/* 32 */       paraOut = proc.getString(2);
/* 33 */     } catch (Exception e) {
/* 34 */       throw new AppException("璋冪敤璐㈠姟鎺ュ彛澶辫触!", e);
/*    */     } finally {
/*    */       try {
/* 37 */         proc.close();
/* 38 */       } catch (SQLException e) {
/* 39 */         throw new AppException("璋冪敤璐㈠姟鎺ュ彛澶辫触!", e);
/*    */       } 
/*    */     } 
/*    */     
/* 43 */     return paraOut;
/*    */   }
/*    */   
/*    */   public KeyAndValueDTO<HBSession, String> financeInterface(String paraIn) throws AppException {
/* 47 */     HBSession session = HBUtil.getHBSession();
/* 48 */     CallableStatement proc = null;
/* 49 */     String paraOut = null;
/* 50 */     KeyAndValueDTO<HBSession, String> dto = null;
/* 51 */     String rv_msg = "";
/*    */     try {
/* 53 */       proc = session.connection().prepareCall("{ call SBP_FINANCEINTERFACE.p_Financeinterface(?,?) }");
/* 54 */       proc.setString(1, paraIn);
/* 55 */       proc.registerOutParameter(2, 12);
/* 56 */       proc.execute();
/* 57 */       paraOut = proc.getString(2);
/* 58 */       JSONObject obj = JSONObject.fromObject(paraOut);
/* 59 */       if (obj.getInt("ri_ret") == -1) {
/* 60 */         rv_msg = obj.getString("rv_msg");
/* 61 */         throw new AppException(rv_msg);
/*    */       } 
/* 63 */       dto = new KeyAndValueDTO();
/* 64 */       dto.setKey(session);
/* 65 */       dto.setValue(paraOut);
/*    */     }
/* 67 */     catch (Exception e) {
/* 68 */       throw new AppException(rv_msg, e);
/*    */     } finally {
/*    */       try {
/* 71 */         proc.close();
/* 72 */       } catch (SQLException e) {
/* 73 */         throw new AppException("璋冪敤璐㈠姟鎺ュ彛澶辫触!", e);
/*    */       } 
/*    */     } 
/*    */     
/* 77 */     return dto;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static JSONArray ParametersIn(List... lists) throws AppException {
/* 88 */     JSONArray array = null;
/* 89 */     if (lists != null && lists.length > 0) {
/* 90 */       array = new JSONArray(); byte b; int i; List[] arrayOfList;
/* 91 */       for (i = (arrayOfList = lists).length, b = 0; b < i; ) { List<?> list = arrayOfList[b];
/* 92 */         array.add(JSONArray.fromObject(list)); b++; }
/*    */     
/*    */     } else {
/* 95 */       throw new AppException("浼犲叆鍙傛暟涓嶈兘涓虹┖");
/* 96 */     }  return array;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\finance\bs\FinanceInterface.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
