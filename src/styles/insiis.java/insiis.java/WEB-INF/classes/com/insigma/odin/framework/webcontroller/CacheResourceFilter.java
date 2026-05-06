/*    */ package WEB.com.insigma.odin.framework.webcontroller;
/*    */ 
/*    */ import com.insigma.odin.framework.util.GlobalNames;
/*    */ import com.lbs.leaf.CurrentUser;
/*    */ import com.lbs.leaf.cp.util.SysUtil;
/*    */ import java.io.IOException;
/*    */ import javax.servlet.Filter;
/*    */ import javax.servlet.FilterChain;
/*    */ import javax.servlet.FilterConfig;
/*    */ import javax.servlet.ServletContext;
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
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class CacheResourceFilter
/*    */   implements Filter
/*    */ {
/*    */   protected ServletContext servCtx;
/*    */   
/*    */   public void destroy() {}
/*    */   
/*    */   public void doFilter(ServletRequest servletrequest, ServletResponse servletresponse, FilterChain filterchain) throws IOException, ServletException {
/* 34 */     HttpServletRequest httpservletrequest = (HttpServletRequest)servletrequest;
/* 35 */     CurrentUser currentuser = (CurrentUser)httpservletrequest.getSession().getAttribute(GlobalNames.CURRENT_USER);
/* 36 */     SysUtil.setCacheCurrentUser(currentuser);
/* 37 */     filterchain.doFilter(servletrequest, servletresponse);
/*    */   }
/*    */ 
/*    */   
/*    */   public void init(FilterConfig filterConfig) throws ServletException {
/* 42 */     FilterConfig filterconfig = filterConfig;
/* 43 */     this.servCtx = filterconfig.getServletContext();
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\odin\framework\webcontroller\CacheResourceFilter.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
