/*    */ package WEB.com.insigma.siis.local.module.cardmgmt.photomaintenance;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonPublicBS;
/*    */ import com.insigma.siis.local.business.archivesmgmt.cardmgmt.bs.PhotoBS;
/*    */ import com.insigma.siis.local.business.archivesmgmt.cardmgmt.bs.PhotoDTO;
/*    */ import java.sql.Blob;
/*    */ import java.util.List;
/*    */ import net.sf.json.JSONArray;
/*    */ import net.sf.json.JSONObject;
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
/*    */ public class PhotoMaintenanceVS
/*    */   extends VSSupport
/*    */ {
/*    */   public Blob findPersonPhotoInfo(Long aac001, int index) throws AppException {
/* 28 */     PersonPublicBS bs = new PersonPublicBS();
/* 29 */     return bs.findPersonPhotoInfo(aac001, index);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public List<PhotoDTO> findPersonPhotoInfoFromCzrkxp(Long aac001) throws AppException {
/* 39 */     PersonPublicBS bs = new PersonPublicBS();
/* 40 */     return bs.findPersonPhotoInfoFromCzrkxp(aac001);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(PhotoDTO dto) throws AppException {
/* 49 */     JSONArray jList = JSONArray.fromObject(dto.getPhotoinfoData());
/* 50 */     PhotoBS bs = new PhotoBS();
/* 51 */     for (int i = 0; i < jList.size(); i++) {
/* 52 */       JSONObject jObj = jList.getJSONObject(i);
/* 53 */       boolean checked = jObj.getBoolean("check");
/* 54 */       if (!checked) {
/* 55 */         Long czrkxpid = Long.valueOf(jObj.getLong("czrkxpid"));
/* 56 */         bs.deletePhoto(czrkxpid);
/*    */       } 
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\cardmgmt\photomaintenance\PhotoMaintenanceVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
