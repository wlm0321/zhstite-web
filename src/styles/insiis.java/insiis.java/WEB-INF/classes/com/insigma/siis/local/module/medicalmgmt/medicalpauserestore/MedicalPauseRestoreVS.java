/*    */ package WEB.com.insigma.siis.local.module.medicalmgmt.medicalpauserestore;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.fundcollect.bs.OrgPerInfoDTO;
/*    */ import com.insigma.siis.local.business.medicalmgmt.common.bs.MedicalPauseRestoreBS;
/*    */ import com.insigma.siis.local.module.medicalmgmt.medicalpauserestore.MedicalPauseRestoreDTO;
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
/*    */ public class MedicalPauseRestoreVS
/*    */   extends VSSupport
/*    */ {
/*    */   public String checkOrgArrearsOrNot(Long aaz001) throws AppException {
/* 23 */     return (new MedicalPauseRestoreBS()).checkOrgArrearsOrNot(aaz001);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public List<OrgPerInfoDTO> getAllPerson(Long aaz001) throws AppException {
/* 33 */     return (new MedicalPauseRestoreBS()).getAllPerson(aaz001);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(MedicalPauseRestoreDTO dto) throws AppException {
/* 42 */     (new MedicalPauseRestoreBS()).save(dto);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\medicalpauserestore\MedicalPauseRestoreVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
