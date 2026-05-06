/*    */ package WEB.com.insigma.siis.local.module.communitymgmt.societyinsurequery;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.comm.query.PageQueryData;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonnelInsuranceBS;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonnelInsuranceDTO;
/*    */ import com.insigma.siis.local.business.common.search.SearchDTO;
/*    */ import com.insigma.siis.local.business.communitymgmt.bs.SocietyInsureQueryBS;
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
/*    */ 
/*    */ public class SocietyInsureQueryVS
/*    */   extends VSSupport
/*    */ {
/*    */   public PageQueryData getSocietyInsureInCommunity(String eaz076, String aac031, int start, int limit) throws AppException {
/* 29 */     SearchDTO searchDTO = new SearchDTO();
/* 30 */     searchDTO.setStart(start);
/* 31 */     searchDTO.setLimit(limit);
/* 32 */     SocietyInsureQueryBS bs = new SocietyInsureQueryBS();
/* 33 */     return bs.getSocietyInsureInCommunity(searchDTO, eaz076, aac031);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public List<PersonnelInsuranceDTO> getPersonnelInsuranceInfo(Long aac001) throws AppException {
/* 43 */     PersonnelInsuranceBS bs = new PersonnelInsuranceBS();
/* 44 */     List<PersonnelInsuranceDTO> dtoLst = bs.getPersonnelInsuranceInfoFromAc02AndAc20(aac001, "", "currentInsure");
/* 45 */     return dtoLst;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\communitymgmt\societyinsurequery\SocietyInsureQueryVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
