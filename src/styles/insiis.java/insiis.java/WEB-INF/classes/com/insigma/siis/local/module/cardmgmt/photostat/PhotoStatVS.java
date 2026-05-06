/*    */ package WEB.com.insigma.siis.local.module.cardmgmt.photostat;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.comm.query.PageQueryData;
/*    */ import com.insigma.siis.local.business.archivesmgmt.cardmgmt.bs.PhotoBS;
/*    */ import com.insigma.siis.local.business.common.search.SearchDTO;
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
/*    */ public class PhotoStatVS
/*    */   extends VSSupport
/*    */ {
/*    */   public PageQueryData getPhotoInfoByAaz001(String searchText, Long aaz001, String aab019, String aaz001_beg, String aaz001_end, int start, int limit) throws AppException {
/* 28 */     SearchDTO searchDTO = new SearchDTO();
/* 29 */     searchDTO.setSearchText((searchText == null) ? "" : searchText.trim());
/* 30 */     searchDTO.setStart(start);
/* 31 */     searchDTO.setLimit(limit);
/* 32 */     return (new PhotoBS()).getPhotoInfoByAaz001(searchDTO, aaz001, aab019, aaz001_beg, aaz001_end);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\cardmgmt\photostat\PhotoStatVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
