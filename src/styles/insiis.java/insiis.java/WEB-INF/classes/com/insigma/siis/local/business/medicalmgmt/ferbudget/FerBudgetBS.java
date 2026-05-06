/*    */ package WEB.com.insigma.siis.local.business.medicalmgmt.ferbudget;
/*    */ 
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import java.sql.CallableStatement;
/*    */ import java.sql.SQLException;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class FerBudgetBS
/*    */   extends BSSupport
/*    */ {
/*    */   public void save(Long ksny, Long jsny, String aae011) {
/* 16 */     HBSession session = HBUtil.getHBSession();
/* 17 */     CallableStatement proc = null;
/*    */     try {
/* 19 */       proc = session.connection().prepareCall("call sbp_benefitpaybala.maternityinbudget(?,?,?)");
/* 20 */       proc.setLong(1, ksny.longValue());
/* 21 */       proc.setLong(2, jsny.longValue());
/* 22 */       proc.setString(3, aae011);
/* 23 */       proc.execute();
/* 24 */       proc.close();
/* 25 */     } catch (SQLException e) {
/*    */       
/* 27 */       e.printStackTrace();
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\ferbudget\FerBudgetBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
