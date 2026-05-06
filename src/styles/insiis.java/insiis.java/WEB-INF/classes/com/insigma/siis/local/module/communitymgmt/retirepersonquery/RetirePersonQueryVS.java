/*    */ package WEB.com.insigma.siis.local.module.communitymgmt.retirepersonquery;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.comm.query.PageQueryData;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonnelInsuranceBS;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonnelInsuranceDTO;
/*    */ import com.insigma.siis.local.business.common.search.SearchDTO;
/*    */ import com.insigma.siis.local.business.communitymgmt.bs.RetirePersonQueryBS;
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
/*    */ 
/*    */ 
/*    */ 
/*    */ public class RetirePersonQueryVS
/*    */   extends VSSupport
/*    */ {
/*    */   public PageQueryData getRetireInsureInCommunity(String eaz076, String eac070, int start, int limit) throws AppException {
/* 28 */     SearchDTO searchDTO = new SearchDTO();
/* 29 */     searchDTO.setStart(start);
/* 30 */     searchDTO.setLimit(limit);
/* 31 */     RetirePersonQueryBS bs = new RetirePersonQueryBS();
/* 32 */     return bs.getRetireInsureInCommunity(searchDTO, eaz076, eac070);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public List<PersonnelInsuranceDTO> getPersonnelInsuranceInfo(Long aac001) throws AppException {
/* 42 */     PersonnelInsuranceBS bs = new PersonnelInsuranceBS();
/* 43 */     List<PersonnelInsuranceDTO> dtoLst = bs.getPersonnelInsuranceInfoFromAc02AndAc20(aac001, "", "currentInsure");
/* 44 */     return dtoLst;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\communitymgmt\retirepersonquery\RetirePersonQueryVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
