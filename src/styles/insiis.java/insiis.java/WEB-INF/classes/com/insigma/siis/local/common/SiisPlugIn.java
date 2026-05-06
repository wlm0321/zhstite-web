/*    */ package WEB.com.insigma.siis.local.common;
/*    */ 
/*    */ import com.insigma.siis.local.util.GlobalNames;
/*    */ import java.io.InputStream;
/*    */ import javax.servlet.ServletContext;
/*    */ import javax.servlet.ServletException;
/*    */ import org.apache.log4j.Logger;
/*    */ import org.apache.struts.action.ActionServlet;
/*    */ import org.apache.struts.action.PlugIn;
/*    */ import org.apache.struts.config.ModuleConfig;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class SiisPlugIn
/*    */   implements PlugIn
/*    */ {
/* 22 */   private Logger log = Logger.getLogger("[Siis:]");
/*    */ 
/*    */ 
/*    */   
/*    */   public void destroy() {}
/*    */ 
/*    */ 
/*    */   
/*    */   public void init(ActionServlet actionservlet, ModuleConfig moduleconfig) throws ServletException {
/* 31 */     this.log.info("Siis Starting...");
/* 32 */     ServletContext servletcontext = actionservlet.getServletContext();
/* 33 */     InputStream inputstream = servletcontext.getResourceAsStream(GlobalNames.CONFIG_FILE);
/* 34 */     GlobalNames.readConfiguration(inputstream);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\common\SiisPlugIn.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
