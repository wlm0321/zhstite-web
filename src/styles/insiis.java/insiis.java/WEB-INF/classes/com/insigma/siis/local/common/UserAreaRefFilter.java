/*    */ package WEB.com.insigma.siis.local.common;
/*    */ 
/*    */ import com.insigma.odin.framework.util.GlobalNames;
/*    */ import com.insigma.siis.local.common.UserArea;
/*    */ import com.insigma.siis.local.common.UserAreaRef;
/*    */ import java.io.IOException;
/*    */ import java.util.Map;
/*    */ import java.util.Set;
/*    */ import javax.servlet.Filter;
/*    */ import javax.servlet.FilterChain;
/*    */ import javax.servlet.FilterConfig;
/*    */ import javax.servlet.ServletException;
/*    */ import javax.servlet.ServletRequest;
/*    */ import javax.servlet.ServletResponse;
/*    */ import javax.servlet.http.HttpServletRequest;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class UserAreaRefFilter
/*    */   implements Filter
/*    */ {
/*    */   public void destroy() {}
/*    */   
/*    */   public void doFilter(ServletRequest arg0, ServletResponse arg1, FilterChain arg2) throws IOException, ServletException {
/*    */     try {
/* 29 */       HttpServletRequest httpServletRequest = (HttpServletRequest)arg0;
/* 30 */       String path = httpServletRequest.getServletPath();
/* 31 */       if (GlobalNames.LOGON_ACTION.equals(path)) {
/* 32 */         String userid = httpServletRequest.getParameter(GlobalNames.USERNAME);
/* 33 */         Map<String, Set<String>> map = (new UserAreaRef()).getAreaList(userid);
/* 34 */         httpServletRequest.getSession(false).setAttribute("UserArea", map);
/* 35 */         UserArea.setUserArea(userid, map);
/*    */       } 
/* 37 */     } catch (Exception e) {
/* 38 */       throw new ServletException(e.getMessage());
/*    */     } 
/* 40 */     arg2.doFilter(arg0, arg1);
/*    */   }
/*    */   
/*    */   public void init(FilterConfig arg0) throws ServletException {}
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\common\UserAreaRefFilter.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
