/*    */ package WEB.com.insigma.siis.local.module.common.search;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.siis.local.module.common.search.PhotoSearchVS;
/*    */ import java.io.InputStream;
/*    */ import java.sql.Blob;
/*    */ import javax.servlet.ServletOutputStream;
/*    */ import javax.servlet.http.HttpServletRequest;
/*    */ import javax.servlet.http.HttpServletResponse;
/*    */ import org.apache.struts.action.ActionForm;
/*    */ import org.apache.struts.action.ActionForward;
/*    */ import org.apache.struts.action.ActionMapping;
/*    */ 
/*    */ public class PhotoSearchAction
/*    */   extends ActionSupport {
/*    */   public ActionForward findPersonPhotoInfo(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/*    */     try {
/* 18 */       String aac001 = request.getParameter("aac001");
/* 19 */       Blob blob = (new PhotoSearchVS()).findPersonPhotoInfo(Long.valueOf(aac001));
/* 20 */       ServletOutputStream sos = response.getOutputStream();
/*    */       
/* 22 */       if (blob != null) {
/* 23 */         response.setContentType("image/jpeg");
/* 24 */         InputStream stream = blob.getBinaryStream();
/* 25 */         byte[] buffer = new byte[1024];
/* 26 */         int len = 0;
/* 27 */         while ((len = stream.read(buffer)) != -1) {
/* 28 */           sos.write(buffer, 0, len);
/*    */         }
/* 30 */         sos.flush();
/*    */       } 
/* 32 */       sos.close();
/*    */     }
/* 34 */     catch (Exception exception) {}
/*    */ 
/*    */     
/* 37 */     return null;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\common\search\PhotoSearchAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
