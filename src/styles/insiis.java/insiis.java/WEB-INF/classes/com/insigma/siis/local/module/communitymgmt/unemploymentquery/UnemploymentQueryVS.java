/*    */ package WEB.com.insigma.siis.local.module.communitymgmt.unemploymentquery;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.comm.query.PageQueryData;
/*    */ import com.insigma.siis.local.business.common.search.SearchDTO;
/*    */ import com.insigma.siis.local.business.communitymgmt.bs.UnemploymentQueryBS;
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
/*    */ public class UnemploymentQueryVS
/*    */   extends VSSupport
/*    */ {
/*    */   public PageQueryData getUnemploymentInfoInCommunity(String eaz076, int start, int limit) throws AppException {
/* 24 */     SearchDTO searchDTO = new SearchDTO();
/* 25 */     searchDTO.setStart(start);
/* 26 */     searchDTO.setLimit(limit);
/* 27 */     UnemploymentQueryBS bs = new UnemploymentQueryBS();
/* 28 */     return bs.getUnemploymentInfoInCommunity(searchDTO, eaz076);
/*    */   }
/*    */   
/*    */   public PageQueryData getUnemploymentTreatmentInfo(Long aac001, int start, int limit) throws AppException {
/* 32 */     SearchDTO searchDTO = new SearchDTO();
/* 33 */     searchDTO.setStart(start);
/* 34 */     searchDTO.setLimit(limit);
/* 35 */     UnemploymentQueryBS bs = new UnemploymentQueryBS();
/* 36 */     return bs.getUnemploymentTreatmentInfo(searchDTO, aac001);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\communitymgm\\unemploymentquery\UnemploymentQueryVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
