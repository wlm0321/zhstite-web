/*    */ package WEB.com.insigma.siis.local.business.injury.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import java.sql.CallableStatement;
/*    */ import java.sql.Connection;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class AddtoInsuredBS
/*    */   extends BSSupport
/*    */ {
/*    */   public void DoCounts(String eac001, String aab001, String biaoji) throws AppException {
/* 20 */     Connection conn = HBUtil.getHBSession().connection();
/*    */ 
/*    */     
/* 23 */     if (biaoji.equals("30")) {
/*    */       try {
/* 25 */         CallableStatement proc = conn.prepareCall("{ call p_initjury(?,?) }");
/* 26 */         proc.setString(1, eac001);
/* 27 */         proc.setString(2, aab001);
/* 28 */         proc.execute();
/* 29 */       } catch (Exception e) {
/* 30 */         e.printStackTrace();
/* 31 */         throw new AppException("宸ヤ激淇℃伅鎻掑叆澶辫触");
/*    */       } 
/*    */     } else {
/*    */       try {
/* 35 */         CallableStatement proc = conn.prepareCall("{ call p_initMaternity(?,?) }");
/* 36 */         proc.setString(1, eac001);
/* 37 */         proc.setString(2, aab001);
/* 38 */         proc.execute();
/* 39 */       } catch (Exception e) {
/* 40 */         e.printStackTrace();
/* 41 */         throw new AppException("鐢熻偛淇℃伅鎻掑叆澶辫触");
/*    */       } 
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\injury\bs\AddtoInsuredBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
