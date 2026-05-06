/*    */ package WEB.com.insigma.siis.local.business.common.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*    */ import com.lbs.leaf.cp.util.SysUtil;
/*    */ import java.util.HashMap;
/*    */ import java.util.Iterator;
/*    */ import java.util.Vector;
/*    */ 
/*    */ public class ReAuditOldBS extends BSSupport {
/*    */   public void reAudit(Long opseno, String auflag) throws AppException {
/* 15 */     String reauflag = "";
/* 16 */     HBSession session = HBUtil.getHBSession();
/* 17 */     CommonQueryBS query = new CommonQueryBS();
/* 18 */     query.setConnection(session.connection());
/* 19 */     query.setQuerySQL("select a.reauflag from operationaudit a where a.opseno=" + opseno);
/* 20 */     Vector<?> vector = query.query();
/* 21 */     Iterator<?> iterator = vector.iterator();
/*    */     
/* 23 */     while (iterator.hasNext()) {
/* 24 */       HashMap tmp = (HashMap)iterator.next();
/* 25 */       reauflag = (String)tmp.get("reauflag");
/*    */     } 
/*    */     
/* 28 */     if (reauflag == null || reauflag.trim().equals("0")) {
/* 29 */       String username = SysUtil.getCacheCurrentUser().getUser().getUsername();
/* 30 */       String sql = "update Operationaudit a set a.reauuser='" + 
/* 31 */         username + 
/* 32 */         "', a.reaudate=sysdate" + 
/* 33 */         ", a.reauflag=" + auflag + 
/* 34 */         " where a.opseno=" + opseno;
/*    */       
/* 36 */       HBUtil.executeUpdate(sql);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\common\bs\ReAuditOldBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
