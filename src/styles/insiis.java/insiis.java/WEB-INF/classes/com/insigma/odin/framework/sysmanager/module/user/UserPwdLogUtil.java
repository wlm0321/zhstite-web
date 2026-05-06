/*    */ package WEB.com.insigma.odin.framework.sysmanager.module.user;
/*    */ 
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.odin.framework.util.GlobalNames;
/*    */ import com.insigma.siis.local.business.common.entity.SysUserPwdLog;
/*    */ import com.lbs.leaf.CurrentUser;
/*    */ import java.text.SimpleDateFormat;
/*    */ import javax.servlet.http.HttpServletRequest;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class UserPwdLogUtil
/*    */ {
/*    */   public static String getUpdateTime(HttpServletRequest request) {
/* 15 */     CurrentUser cu = (CurrentUser)request.getSession().getAttribute(GlobalNames.CURRENT_USER);
/* 16 */     String userid = cu.getUser().getUserid();
/* 17 */     SysUserPwdLog sysUserPwdLog = (SysUserPwdLog)HBUtil.getHBSession().get(SysUserPwdLog.class, userid);
/* 18 */     if (sysUserPwdLog != null) {
/* 19 */       SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
/* 20 */       return sdf.format(sysUserPwdLog.getUpdatetime());
/*    */     } 
/* 22 */     return null;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\odin\framework\sysmanager\modul\\user\UserPwdLogUtil.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
