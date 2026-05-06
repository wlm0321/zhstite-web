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
/*    */ 
/*    */ public class ReAuditBS
/*    */   extends BSSupport
/*    */ {
/*    */   public void reAudit(Long opseno) throws AppException {
/* 18 */     HBSession session = HBUtil.getHBSession();
/* 19 */     CommonQueryBS query = new CommonQueryBS();
/* 20 */     query.setConnection(session.connection());
/* 21 */     query.setQuerySQL("select a.reauflag from operationaudit a where a.opseno=" + opseno);
/* 22 */     Vector<?> vector = query.query();
/* 23 */     Iterator<?> iterator = vector.iterator();
/*    */     
/* 25 */     String reauflag = null;
/* 26 */     while (iterator.hasNext()) {
/* 27 */       HashMap tmp = (HashMap)iterator.next();
/* 28 */       reauflag = (String)tmp.get("reauflag");
/*    */     } 
/*    */     
/* 31 */     if (reauflag == null || reauflag.trim().equals("0")) {
/* 32 */       String username = SysUtil.getCacheCurrentUser().getUser().getUsername();
/* 33 */       String sql = "update Operationaudit a set a.reauuser='" + 
/* 34 */         username + 
/* 35 */         "', a.reaudate=sysdate" + 
/* 36 */         ", a.reauflag='1'" + 
/* 37 */         " where a.opseno=" + opseno;
/*    */       
/* 39 */       HBUtil.executeUpdate(sql);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\common\bs\ReAuditBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
