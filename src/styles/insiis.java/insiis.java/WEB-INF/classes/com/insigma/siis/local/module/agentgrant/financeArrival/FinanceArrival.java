/*    */ package WEB.com.insigma.siis.local.module.agentgrant.financeArrival;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.module.agentgrant.financeArrival.FinanceArrivalForm;
/*    */ import com.lbs.leaf.cp.util.SysUtil;
/*    */ import java.sql.CallableStatement;
/*    */ import java.sql.Connection;
/*    */ 
/*    */ public class FinanceArrival
/*    */   extends VSSupport {
/*    */   public void save(FinanceArrivalForm form) throws AppException {
/* 15 */     HBSession session = HBUtil.getHBSession();
/* 16 */     Connection connection = session.connection();
/* 17 */     CallableStatement proc = null;
/* 18 */     String msg = "";
/*    */     try {
/* 20 */       proc = connection.prepareCall("{ call TEST_ZSY.yldf_eaz035(?,?,?) }");
/* 21 */       proc.setString(1, SysUtil.getCacheCurrentUser().getUser().getOperatorname());
/* 22 */       proc.registerOutParameter(2, 4);
/* 23 */       proc.registerOutParameter(3, 12);
/* 24 */       proc.execute();
/* 25 */       Integer ret = Integer.valueOf(proc.getInt(2));
/* 26 */       msg = proc.getString(3);
/* 27 */       if (ret.intValue() < 0)
/* 28 */         throw new AppException(msg); 
/* 29 */       if (ret.intValue() < 0)
/*    */       {
/*    */         
/* 32 */         throw new AppException(msg);
/*    */       }
/* 34 */       if (proc != null) {
/* 35 */         proc.close();
/*    */       }
/* 37 */     } catch (Exception e) {
/* 38 */       throw new AppException(msg, e);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\agentgrant\financeArrival\FinanceArrival.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
