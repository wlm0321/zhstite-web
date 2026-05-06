/*    */ package WEB.com.insigma.siis.local.module.communitymgmt.medicalinsurequery;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.comm.query.PageQueryData;
/*    */ import com.insigma.siis.local.business.common.search.SearchDTO;
/*    */ import com.insigma.siis.local.business.communitymgmt.bs.MedicalInsureQueryBS;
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
/*    */ public class MedicalInsureQueryVS
/*    */   extends VSSupport
/*    */ {
/*    */   public PageQueryData getMedicalInsureInCommunity(String eaz076, String aac031, int start, int limit) throws AppException {
/* 26 */     SearchDTO searchDTO = new SearchDTO();
/* 27 */     searchDTO.setStart(start);
/* 28 */     searchDTO.setLimit(limit);
/* 29 */     MedicalInsureQueryBS bs = new MedicalInsureQueryBS();
/* 30 */     return bs.getMedicalInsureInCommunity(searchDTO, eaz076, aac031);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public PageQueryData getPersonnelInsuranceInfo(Long aac001, int start, int limit) throws AppException {
/* 40 */     SearchDTO searchDTO = new SearchDTO();
/* 41 */     searchDTO.setStart(start);
/* 42 */     searchDTO.setLimit(limit);
/* 43 */     MedicalInsureQueryBS bs = new MedicalInsureQueryBS();
/* 44 */     return bs.getPersonnelInsuranceInfo(searchDTO, aac001);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\communitymgmt\medicalinsurequery\MedicalInsureQueryVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
