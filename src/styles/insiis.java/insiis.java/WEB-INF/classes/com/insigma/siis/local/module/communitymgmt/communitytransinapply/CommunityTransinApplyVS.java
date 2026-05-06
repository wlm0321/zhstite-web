/*    */ package WEB.com.insigma.siis.local.module.communitymgmt.communitytransinapply;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.communitymgmt.bs.CommunityTransApplyBS;
/*    */ import com.insigma.siis.local.business.communitymgmt.bs.CommunityTransDTO;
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
/*    */ public class CommunityTransinApplyVS
/*    */   extends VSSupport
/*    */ {
/*    */   public CommunityTransDTO getTransinPersonInfo(Long aac001) throws AppException {
/* 23 */     CommunityTransApplyBS bs = new CommunityTransApplyBS();
/* 24 */     return bs.getTransPersonInfo(aac001);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(CommunityTransDTO dto) throws AppException {
/* 33 */     (new CommunityTransApplyBS()).save(dto);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\communitymgmt\communitytransinapply\CommunityTransinApplyVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
