/*    */ package WEB.com.insigma.siis.local.module.accoutmgmt.mergeoldageaccount;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonnelInsuranceBS;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonnelInsuranceDTO;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.MergeEmployeeBS;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.module.accoutmgmt.mergeoldageaccount.MergeOldageAccountDTO;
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
/*    */ public class MergeOldageAccountVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<PersonnelInsuranceDTO> getPersonnelInsuranceInfo(Long aac001) throws AppException {
/* 27 */     PersonnelInsuranceBS bs = new PersonnelInsuranceBS();
/* 28 */     List<PersonnelInsuranceDTO> dtoLst = bs.getPersonnelInsuranceInfoFromAc02AndAc20(aac001, "", "currentInsure");
/* 29 */     if (dtoLst.size() == 0) {
/* 30 */       dtoLst = bs.getPersonnelInsuranceInfoFromAc02AndAc20(aac001, "", "allInsure");
/*    */     }
/* 32 */     for (int i = 0; i < dtoLst.size(); i++) {
/* 33 */       PersonnelInsuranceDTO dto = dtoLst.get(i);
/* 34 */       if (!dto.getAae140().equalsIgnoreCase("10") && !dto.getAae140().equalsIgnoreCase("11")) {
/* 35 */         dtoLst.remove(i);
/* 36 */         i--;
/*    */       } 
/*    */     } 
/* 39 */     return dtoLst;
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
/*    */   public void save(MergeOldageAccountDTO dto) throws AppException {
/* 51 */     Long aaz002 = null;
/*    */     try {
/* 53 */       aaz002 = BusinessLogBS.initializeBusLog("A20075", "1");
/* 54 */     } catch (Exception e) {
/* 55 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!", e);
/*    */     } 
/* 57 */     dto.setAaz002(aaz002);
/*    */     
/* 59 */     MergeEmployeeBS bs = new MergeEmployeeBS();
/* 60 */     bs.saveMergeOldage(dto);
/* 61 */     AuditManager.addAudit(aaz002);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void audit(Long aaz002) throws AppException {
/* 68 */     MergeEmployeeBS bs = new MergeEmployeeBS();
/* 69 */     bs.auditMergeOldage(aaz002);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\accoutmgmt\mergeoldageaccount\MergeOldageAccountVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
