/*    */ package WEB.com.insigma.siis.local.business.medicalmgmt.covid19payment.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.module.medicalmgmt.covid19expsum.Covid19ExpSumDTO;
/*    */ import com.lbs.leaf.cp.util.SysUtil;
/*    */ import java.sql.CallableStatement;
/*    */ import java.sql.Connection;
/*    */ 
/*    */ 
/*    */ public class Covid19ExpSumBS
/*    */   extends BSSupport
/*    */ {
/*    */   public void save(Covid19ExpSumDTO dto) throws AppException {
/*    */     try {
/* 17 */       String aae011 = SysUtil.getCacheCurrentUser().getUser().getUsername();
/*    */       
/* 19 */       Connection conn = HBUtil.getHBSession().connection();
/* 20 */       CallableStatement proc = conn.prepareCall("{ call Sbm_Medcare.p_Covid19expsum(?,?,?,?) }");
/* 21 */       proc.setString(1, dto.getAae002());
/* 22 */       proc.setString(2, aae011);
/* 23 */       proc.registerOutParameter(3, 4);
/* 24 */       proc.registerOutParameter(4, 12);
/* 25 */       proc.execute();
/* 26 */       Integer retcode = Integer.valueOf(proc.getInt(3));
/* 27 */       if (retcode.intValue() < 0) {
/* 28 */         throw new AppException(proc.getString(4));
/*    */       }
/* 30 */     } catch (Exception e) {
/* 31 */       if (e instanceof AppException) {
/* 32 */         throw (AppException)e;
/*    */       }
/* 34 */       throw new AppException("璐圭敤姹囨€诲け璐?, e);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\covid19payment\bs\Covid19ExpSumBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
