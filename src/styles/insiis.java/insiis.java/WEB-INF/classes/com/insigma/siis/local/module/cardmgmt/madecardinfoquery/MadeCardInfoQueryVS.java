/*    */ package WEB.com.insigma.siis.local.module.cardmgmt.madecardinfoquery;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonPublicBS;
/*    */ import com.insigma.siis.local.business.archivesmgmt.cardmgmt.bs.CardDTO;
/*    */ import com.insigma.siis.local.business.archivesmgmt.cardmgmt.bs.PhotoBS;
/*    */ import java.sql.Blob;
/*    */ import java.util.List;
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
/*    */ public class MadeCardInfoQueryVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<CardDTO> getMadeCardInfo(String eab001, String aae135, String eac052, String eac116, Boolean flag1, Boolean flag2) throws AppException {
/* 24 */     PhotoBS bs = new PhotoBS();
/* 25 */     return bs.queryMadeCardInfo(eab001, aae135, eac052, eac116, flag1, flag2);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public Blob findPersonPhotoInfo(Long aac001, int index) throws AppException {
/* 34 */     PersonPublicBS bs = new PersonPublicBS();
/* 35 */     return bs.findPersonPhotoInfo(aac001, index);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\cardmgmt\madecardinfoquery\MadeCardInfoQueryVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
