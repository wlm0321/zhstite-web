/*    */ package WEB.com.insigma.siis.local.module.oldagemgmt.oldaccountcompute;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.oldage.bs.OldAccountComBS;
/*    */ import com.insigma.siis.local.business.oldage.bs.OldAccountComDTO;
/*    */ import java.sql.CallableStatement;
/*    */ import java.sql.Connection;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class OldAccountComVS
/*    */   extends VSSupport
/*    */ {
/*    */   public Long getAaz159ById(Long aac001, String aae140) throws AppException {
/* 19 */     OldAccountComBS bs = new OldAccountComBS();
/* 20 */     return bs.getAaz159ById(aac001, aae140);
/*    */   }
/*    */   
/*    */   public void save(OldAccountComDTO dto) throws AppException {
/*    */     try {
/* 25 */       Connection conn = HBUtil.getHBSession().connection();
/* 26 */       CallableStatement proc = conn
/* 27 */         .prepareCall("{ call SBP_ACCOUNT.p_Calculatepsaccountpri(?,?,?,?,?) }");
/* 28 */       proc.setLong(1, dto.getAaz159().longValue());
/* 29 */       proc.setLong(2, dto.getEac038().longValue());
/* 30 */       proc.setString(3, dto.getEac040());
/* 31 */       proc.registerOutParameter(4, 4);
/* 32 */       proc.registerOutParameter(5, 12);
/* 33 */       proc.execute();
/* 34 */       Integer retcode = Integer.valueOf(proc.getInt(4));
/* 35 */       if (retcode.intValue() < 0) {
/* 36 */         throw new AppException(proc.getString(5));
/*    */       }
/* 38 */     } catch (Exception e) {
/* 39 */       if (e instanceof AppException) {
/* 40 */         throw (AppException)e;
/*    */       }
/* 42 */       throw new AppException("鍏昏€佽处鎴风粨鎭け璐?, e);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\oldagemgmt\oldaccountcompute\OldAccountComVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
