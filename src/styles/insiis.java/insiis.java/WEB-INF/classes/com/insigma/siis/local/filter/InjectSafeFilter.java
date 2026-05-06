/*     */ package WEB.com.insigma.siis.local.filter;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import java.io.IOException;
/*     */ import java.util.Enumeration;
/*     */ import javax.servlet.Filter;
/*     */ import javax.servlet.FilterChain;
/*     */ import javax.servlet.FilterConfig;
/*     */ import javax.servlet.ServletException;
/*     */ import javax.servlet.ServletRequest;
/*     */ import javax.servlet.ServletResponse;
/*     */ import javax.servlet.http.HttpServletRequest;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class InjectSafeFilter
/*     */   implements Filter
/*     */ {
/*  21 */   private static String BADSTR = " and |exec|execute|insert|select |delete|update|drop|master|truncate|char |declare|sitename|net user|xp_cmdshell|like'|exec|execute|insert|create |table|from|grant| use |group_concat|column_name|information_schema.columns|table_schema|union|where| or |--|(+)|like";
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void destroy() {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void doFilter(ServletRequest args0, ServletResponse args1, FilterChain chain) throws IOException, ServletException {
/*  43 */     HttpServletRequest req = (HttpServletRequest)args0;
/*     */     
/*  45 */     Enumeration<E> params = req.getParameterNames();
/*  46 */     String sql = "";
/*  47 */     while (params.hasMoreElements()) {
/*     */       
/*  49 */       String name = params.nextElement().toString();
/*  50 */       if (name.equals("querySQL") || name.equals("userlog")) {
/*     */         continue;
/*     */       }
/*     */ 
/*     */ 
/*     */       
/*  56 */       String[] value = req.getParameterValues(name);
/*  57 */       for (int i = 0; i < value.length; i++) {
/*  58 */         sql = String.valueOf(sql) + value[i];
/*     */       }
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  66 */     if (!req.getRequestURI().equals("/sionline/logonAction.do")) {
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*  71 */       if (sqlValidate(sql)) {
/*  72 */         throw new IOException("鎮ㄥ彂閫佽姹傜殑鍙傛暟涓惈鏈夐潪娉曞瓧绗?);
/*     */       }
/*     */       
/*  75 */       chain.doFilter(args0, args1);
/*     */     } else {
/*     */       
/*  78 */       chain.doFilter(args0, args1);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   protected static boolean sqlValidate(String str) {
/*  84 */     str = str.toLowerCase();
/*  85 */     String badStr = BADSTR;
/*  86 */     String[] badStrs = badStr.split("\\|");
/*  87 */     for (int i = 0; i < badStrs.length; i++) {
/*  88 */       if (str.indexOf(badStrs[i]) >= 0) {
/*  89 */         System.out.println(str);
/*  90 */         System.out.println("鏁堥獙闈炴硶瀛楃涓?" + badStrs[i]);
/*  91 */         return true;
/*     */       } 
/*     */     } 
/*  94 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void init(FilterConfig fConfig) throws ServletException {
/* 101 */     String badstr = fConfig.getInitParameter("badstr");
/* 102 */     if (badstr != null && !badstr.trim().equals("")) {
/* 103 */       BADSTR = badstr;
/*     */     }
/*     */   }
/*     */   
/*     */   public static void main(String[] args) throws AppException {
/* 108 */     sqlValidate("V%2BSTCw13lCusOMzQyLlaxw%3D%3D");
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\filter\InjectSafeFilter.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
