/*    */ package WEB.com.insigma.siis.local.module.cardmgmt.madecardinfoquery;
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
/*    */ public class FindPersonPhotoInfoAction
/*    */   extends ActionSupport
/*    */ {
/*    */   public ActionForward findPersonPhotoInfo(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/*    */     try {
/* 34 */       Long aac001 = Long.valueOf(request.getParameter("aac001"));
/* 35 */       Blob blob = (new PhotoSearchVS()).findPersonPhotoInfo(aac001);
/* 36 */       ServletOutputStream sos = response.getOutputStream();
/*    */       
/* 38 */       if (blob != null) {
/* 39 */         response.setContentType("image/jpeg");
/* 40 */         InputStream stream = blob.getBinaryStream();
/* 41 */         byte[] buffer = new byte[1024];
/* 42 */         int len = 0;
/* 43 */         while ((len = stream.read(buffer)) != -1) {
/* 44 */           sos.write(buffer, 0, len);
/*    */         }
/* 46 */         sos.flush();
/*    */       } 
/* 48 */       sos.close();
/* 49 */     } catch (Exception e) {
/* 50 */       doError(request, e);
/*    */     } 
/* 52 */     return ajaxResponse(request, response);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\cardmgmt\madecardinfoquery\FindPersonPhotoInfoAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
