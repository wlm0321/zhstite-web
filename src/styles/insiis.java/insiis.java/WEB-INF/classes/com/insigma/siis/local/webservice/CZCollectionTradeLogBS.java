/*    */ package WEB.com.insigma.siis.local.webservice;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import java.sql.CallableStatement;
/*    */ import java.sql.SQLException;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class CZCollectionTradeLogBS
/*    */ {
/*    */   public static String getTradeID() throws AppException {
/* 17 */     return HBUtil.getSequence("SQ_CZTRADEID").toString();
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static boolean insertTradeLog(String tradeid, String sendxml, String serviceMame, String keyWord) throws AppException {
/* 26 */     HBSession session = HBUtil.getHBSession();
/*    */     
/* 28 */     String return_msg = "";
/* 29 */     int return_ret = 0;
/*    */     try {
/* 31 */       CallableStatement proc = session
/* 32 */         .connection()
/* 33 */         .prepareCall(
/* 34 */           "{ call Sbp_Czjf_Interface_Sty_jx.p_Inserttranslog(?,?,?,?,?,?,?) }");
/* 35 */       proc.setLong(1, Long.parseLong(tradeid));
/* 36 */       proc.setString(2, keyWord);
/* 37 */       proc.setString(3, serviceMame);
/* 38 */       proc.setString(4, "1");
/* 39 */       proc.setString(5, sendxml);
/* 40 */       proc.registerOutParameter(6, 4);
/* 41 */       proc.registerOutParameter(7, 12);
/* 42 */       proc.execute();
/* 43 */       return_ret = proc.getInt(6);
/* 44 */       return_msg = proc.getString(7);
/* 45 */       if (proc != null) {
/* 46 */         proc.close();
/*    */       }
/* 48 */     } catch (SQLException e) {
/* 49 */       throw new AppException("淇濆瓨浜ゆ槗鏃ュ織鍙戠敓寮傚父锛?);
/*    */     } 
/* 51 */     if (return_ret != 0) {
/* 52 */       throw new AppException("淇濆瓨浜ゆ槗鏃ュ織澶辫触:" + return_msg);
/*    */     }
/* 54 */     return true;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static boolean updateTradeLog(String tradeid, String reveiceXml) throws AppException {
/* 63 */     HBSession session = HBUtil.getHBSession();
/*    */     
/* 65 */     String return_msg = "";
/* 66 */     int return_ret = 0;
/*    */     try {
/* 68 */       CallableStatement proc = session.connection().prepareCall(
/* 69 */           "{ call Sbp_Czjf_Interface_Sty_jx.p_Updatetranslog(?,?,?,?) }");
/* 70 */       proc.setLong(1, Long.parseLong(tradeid));
/* 71 */       proc.setString(2, reveiceXml);
/* 72 */       proc.registerOutParameter(3, 4);
/* 73 */       proc.registerOutParameter(4, 12);
/* 74 */       proc.execute();
/* 75 */       return_ret = proc.getInt(3);
/* 76 */       return_msg = proc.getString(4);
/* 77 */       if (proc != null) {
/* 78 */         proc.close();
/*    */       }
/* 80 */     } catch (SQLException e) {
/* 81 */       throw new AppException("淇濆瓨浜ゆ槗鏃ュ織鍙戠敓寮傚父锛?);
/*    */     } 
/* 83 */     if (return_ret != 0) {
/* 84 */       throw new AppException("淇濆瓨浜ゆ槗鏃ュ織澶辫触:" + return_msg);
/*    */     }
/* 86 */     return true;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\webservice\CZCollectionTradeLogBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
