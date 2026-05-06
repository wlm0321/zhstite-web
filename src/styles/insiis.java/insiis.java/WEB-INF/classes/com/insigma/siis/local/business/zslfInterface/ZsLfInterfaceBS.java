/*    */ package WEB.com.insigma.siis.local.business.zslfInterface;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import java.sql.CallableStatement;
/*    */ import java.sql.Connection;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class ZsLfInterfaceBS
/*    */ {
/*    */   public void SvaeYbmx(Long aaz002) throws AppException {
/* 16 */     HBSession sess = HBUtil.getHBSession();
/* 17 */     Connection connection = sess.connection();
/* 18 */     CallableStatement proc = null;
/* 19 */     String msg = "";
/*    */     try {
/* 21 */       proc = connection.prepareCall("{ call Sbp_Lfjkbdh_Interface_jx.p_SaveAc43Ybcs(?,?,?) }");
/* 22 */       proc.setLong(1, aaz002.longValue());
/* 23 */       proc.registerOutParameter(2, 12);
/* 24 */       proc.registerOutParameter(3, 12);
/* 25 */       proc.execute();
/* 26 */       Integer ret = Integer.valueOf(proc.getInt(2));
/* 27 */       msg = proc.getString(3);
/*    */ 
/*    */ 
/*    */       
/* 31 */       if (proc != null) {
/* 32 */         proc.close();
/*    */       }
/* 34 */     } catch (Exception e) {
/* 35 */       throw new AppException(msg, e);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\zslfInterface\ZsLfInterfaceBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
