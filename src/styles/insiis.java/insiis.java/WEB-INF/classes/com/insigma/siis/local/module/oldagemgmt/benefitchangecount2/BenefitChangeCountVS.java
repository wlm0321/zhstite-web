/*    */ package WEB.com.insigma.siis.local.module.oldagemgmt.benefitchangecount2;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import java.sql.CallableStatement;
/*    */ import java.sql.Connection;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class BenefitChangeCountVS
/*    */   extends VSSupport
/*    */ {
/*    */   public void ylzsjt(String str) throws AppException {
/* 16 */     HBSession sess = HBUtil.getHBSession();
/* 17 */     Connection connection = sess.connection();
/* 18 */     CallableStatement proc = null;
/*    */     try {
/* 20 */       proc = connection.prepareCall("{ call p_ylzsjt(?) }");
/* 21 */       proc.setString(1, str);
/*    */       
/* 23 */       proc.execute();
/*    */     
/*    */     }
/* 26 */     catch (Exception e) {
/* 27 */       throw new AppException(e);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\oldagemgmt\benefitchangecount2\BenefitChangeCountVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
