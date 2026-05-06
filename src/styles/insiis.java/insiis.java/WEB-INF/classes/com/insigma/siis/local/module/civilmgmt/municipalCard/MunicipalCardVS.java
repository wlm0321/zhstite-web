/*    */ package WEB.com.insigma.siis.local.module.civilmgmt.municipalCard;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import java.sql.CallableStatement;
/*    */ import java.sql.Connection;
/*    */ import java.text.ParseException;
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
/*    */ public class MunicipalCardVS
/*    */   extends VSSupport
/*    */ {
/*    */   public void query(String aae135) throws AppException, ParseException {
/* 24 */     Connection conn = HBUtil.getHBSession().connection();
/*    */     try {
/* 26 */       CallableStatement proc = conn.prepareCall("{ call SBK_SMKTS.MZSCDS(?) }");
/* 27 */       proc.setString(1, aae135.toString());
/* 28 */       proc.execute();
/* 29 */     } catch (Exception e) {
/* 30 */       e.printStackTrace();
/* 31 */       throw new AppException("甯傛皯鍗℃帹閫佸け璐ワ紒");
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\civilmgmt\municipalCard\MunicipalCardVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
