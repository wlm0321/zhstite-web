/*    */ package WEB.com.insigma.siis.local.business.civilmgmt.benefitpaybalance;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.common.IEvent;
/*    */ import com.lbs.leaf.cp.util.SysUtil;
/*    */ import java.sql.CallableStatement;
/*    */ import java.sql.Connection;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class MedicalRescuePayBalanceBS
/*    */   extends BSSupport
/*    */   implements IEvent
/*    */ {
/*    */   public void payBalance(Long aae002, String aab301) throws AppException {
/* 22 */     Connection conn = HBUtil.getHBSession().connection();
/*    */     try {
/* 24 */       CallableStatement proc = conn.prepareCall("{ call SBP_Mz.P_PayBalance_Rescue(?,?,?,?,?) }");
/* 25 */       proc.setLong(1, aae002.longValue());
/* 26 */       proc.setString(2, aab301);
/* 27 */       proc.setString(3, SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 28 */       proc.registerOutParameter(4, 4);
/* 29 */       proc.registerOutParameter(5, 12);
/* 30 */       proc.execute();
/* 31 */       if (proc.getInt(4) < 0) {
/* 32 */         throw new AppException(proc.getString(5));
/*    */       }
/* 34 */     } catch (Exception e) {
/* 35 */       e.printStackTrace();
/* 36 */       throw new AppException("姘戞斂鍖荤枟鏁戝姪缁撶畻澶辫触锛?);
/*    */     } 
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void audit() throws AppException {}
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void load(Long aaz308) throws AppException {}
/*    */ 
/*    */ 
/*    */   
/*    */   public Object save() throws AppException {
/* 53 */     return null;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\civilmgmt\benefitpaybalance\MedicalRescuePayBalanceBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
