/*    */ package WEB.com.insigma.siis.local.module.cardmgmt.photomaintenance;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.siis.local.module.cardmgmt.photomaintenance.PhotoMaintenanceVS;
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
/*    */ public class FindPersonPhotoInfoAction
/*    */   extends ActionSupport
/*    */ {
/*    */   public ActionForward findPersonPhotoInfo(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/*    */     try {
/* 29 */       String aac001 = request.getParameter("aac001");
/* 30 */       String index = request.getParameter("index");
/* 31 */       Blob blob = (new PhotoMaintenanceVS()).findPersonPhotoInfo(Long.valueOf(aac001), Integer.parseInt(index));
/* 32 */       ServletOutputStream sos = response.getOutputStream();
/*    */       
/* 34 */       if (blob != null) {
/* 35 */         response.setContentType("image/jpeg");
/* 36 */         InputStream stream = blob.getBinaryStream();
/* 37 */         byte[] buffer = new byte[1024];
/* 38 */         int len = 0;
/* 39 */         while ((len = stream.read(buffer)) != -1) {
/* 40 */           sos.write(buffer, 0, len);
/*    */         }
/* 42 */         sos.flush();
/*    */       } 
/* 44 */       sos.close();
/*    */     }
/* 46 */     catch (Exception exception) {}
/*    */ 
/*    */     
/* 49 */     return null;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\cardmgmt\photomaintenance\FindPersonPhotoInfoAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
