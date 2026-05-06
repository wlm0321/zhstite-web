/*    */ package WEB.com.insigma.siis.local.module.insuredmgmt.archivequery;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ArchiveQueryDTO;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonnelInsuranceDTO;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonnelShuXingDTO;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PropertyAlterBS;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PropertyAlterDTO;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ShuXingAlterBS;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class RecordQueryVS
/*    */   extends VSSupport
/*    */ {
/*    */   public PropertyAlterDTO getPersonJbInfo(Long aac001) throws AppException {
/* 24 */     PropertyAlterBS bs = new PropertyAlterBS();
/* 25 */     return bs.getPersonInfo(aac001);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public PersonnelShuXingDTO getPersonnelShuXing(Long aac001) throws AppException {
/* 35 */     ShuXingAlterBS bs = new ShuXingAlterBS();
/* 36 */     return bs.getPersonnelShuXing(aac001);
/*    */   }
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
/*    */   public List<PersonnelInsuranceDTO> getPeopleInsuranceInfo(Long aac001, String eac070, String queryFlag) throws AppException {
/* 50 */     PropertyAlterBS bs = new PropertyAlterBS();
/* 51 */     return bs.getPersonnelInsuranceInfoFromAc02AndAc20(aac001, eac070, queryFlag);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public ArchiveQueryDTO getPeopleArchiveQuery(Long aac001) throws AppException {
/* 61 */     PropertyAlterBS bs = new PropertyAlterBS();
/* 62 */     return bs.getPersonArchiveQuery(aac001, "change");
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\insuredmgmt\archivequery\RecordQueryVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
