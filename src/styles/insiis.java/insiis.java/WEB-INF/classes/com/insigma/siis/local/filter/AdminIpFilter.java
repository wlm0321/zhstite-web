/*    */ package WEB.com.insigma.siis.local.filter;
/*    */ 
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.common.entity.Aa01;
/*    */ import com.insigma.siis.local.util.IpUtil;
/*    */ import java.io.IOException;
/*    */ import java.util.Arrays;
/*    */ import java.util.List;
/*    */ import javax.servlet.Filter;
/*    */ import javax.servlet.FilterChain;
/*    */ import javax.servlet.FilterConfig;
/*    */ import javax.servlet.ServletException;
/*    */ import javax.servlet.ServletRequest;
/*    */ import javax.servlet.ServletResponse;
/*    */ import javax.servlet.http.HttpServletRequest;
/*    */ import javax.servlet.http.HttpServletResponse;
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
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class AdminIpFilter
/*    */   implements Filter
/*    */ {
/*    */   public void destroy() {}
/*    */   
/*    */   public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain chain) throws IOException, ServletException {
/* 43 */     HttpServletRequest request = (HttpServletRequest)servletRequest;
/* 44 */     HttpServletResponse response = (HttpServletResponse)servletResponse;
/* 45 */     String username = request.getParameter("username");
/* 46 */     if ("admin".equals(username)) {
/* 47 */       String clientIp = IpUtil.getClientIp(request);
/* 48 */       Aa01 aa01 = (Aa01)HBUtil.getHBSession().get(Aa01.class, "ADMIN_IP_LIST");
/* 49 */       if (aa01 != null) {
/* 50 */         String ipStr = aa01.getAaa005();
/* 51 */         if (ipStr != null && !"".equals(ipStr)) {
/* 52 */           List<String> ips = Arrays.asList(ipStr.split(","));
/* 53 */           if (ips.contains(clientIp)) {
/* 54 */             chain.doFilter((ServletRequest)request, (ServletResponse)response);
/*    */             return;
/*    */           } 
/*    */         } 
/*    */       } 
/* 59 */       String errMsg = "IP銆? + clientIp + "銆戜笉鍏佽鐧诲綍admin璐︽埛锛?;
/* 60 */       System.out.println(errMsg);
/* 61 */       response.sendError(403, errMsg);
/*    */       return;
/*    */     } 
/* 64 */     chain.doFilter((ServletRequest)request, (ServletResponse)response);
/*    */   }
/*    */   
/*    */   public void init(FilterConfig arg0) throws ServletException {}
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\filter\AdminIpFilter.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
