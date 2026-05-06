/*    */ package WEB.com.insigma.siis.local.business.accountmanage.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.util.SysCal;
/*    */ import com.lbs.leaf.cp.util.SysUtil;
/*    */ import java.sql.CallableStatement;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class OldAgeFundBackBS
/*    */   extends BSSupport
/*    */ {
/*    */   public void audit(Long aaz308) throws AppException {
/* 20 */     HBSession sess = HBUtil.getHBSession();
/* 21 */     String aae011 = SysUtil.getCacheCurrentUser().getUser().getUsername();
/* 22 */     Long aae002 = Long.valueOf(0L);
/* 23 */     String aaa121 = "A21022";
/* 24 */     SysCal syscal = new SysCal();
/* 25 */     aae002 = syscal.getOpym();
/*    */     try {
/* 27 */       CallableStatement proc = sess.connection().prepareCall(
/* 28 */           "{call SBP_FUNDCOLLECT.p_Backfee(?,?,?,?,?,?)}");
/* 29 */       proc.setLong(1, aaz308.longValue());
/* 30 */       proc.setLong(2, aae002.longValue());
/* 31 */       proc.setString(3, aaa121);
/* 32 */       proc.setString(4, aae011);
/* 33 */       proc.registerOutParameter(5, 4);
/* 34 */       proc.registerOutParameter(6, 12);
/* 35 */       proc.execute();
/* 36 */       int return_ret = proc.getInt(5);
/* 37 */       String return_msg = proc.getString(6);
/* 38 */       proc.close();
/* 39 */       if (return_ret == -1) {
/* 40 */         throw new AppException(return_msg);
/*    */       }
/* 42 */     } catch (Exception e) {
/* 43 */       throw new AppException("璋冪敤鍩洪噾閫€杩樺瓨鍌ㄨ繃绋嬪紓甯?, e);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\accountmanage\bs\OldAgeFundBackBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
