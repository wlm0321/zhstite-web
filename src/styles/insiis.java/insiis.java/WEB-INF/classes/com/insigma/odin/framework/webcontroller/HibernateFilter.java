/*    */ package WEB.com.insigma.odin.framework.webcontroller;
/*    */ 
/*    */ import com.lbs.commons.IPublished;
/*    */ import com.lbs.leaf.persistence.HibernateHelper;
/*    */ import java.io.IOException;
/*    */ import javax.servlet.Filter;
/*    */ import javax.servlet.FilterChain;
/*    */ import javax.servlet.FilterConfig;
/*    */ import javax.servlet.ServletException;
/*    */ import javax.servlet.ServletRequest;
/*    */ import javax.servlet.ServletResponse;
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
/*    */ public class HibernateFilter
/*    */   implements Filter, IPublished
/*    */ {
/*    */   protected FilterConfig config;
/*    */   
/*    */   public void destroy() {}
/*    */   
/*    */   public void doFilter(ServletRequest servletrequest, ServletResponse servletresponse, FilterChain filterchain) throws IOException, ServletException {
/*    */     try {
/* 31 */       filterchain.doFilter(servletrequest, servletresponse);
/*    */     }
/*    */     finally {
/*    */       
/* 35 */       HibernateHelper.closeSession();
/*    */     } 
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void init(FilterConfig filterconfig) throws ServletException {
/* 43 */     this.config = filterconfig;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\odin\framework\webcontroller\HibernateFilter.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
