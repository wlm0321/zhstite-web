/*    */ package WEB.com.insigma.siis.local.module.organizationmgmt.abnormalrecover;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.archivesmgmt.abnormalunit.AbnormalUnitBS;
/*    */ import com.insigma.siis.local.module.organizationmgmt.abnormalunit.UnitInsureDTO;
/*    */ import java.util.List;
/*    */ 
/*    */ public class AbnormalRecoverVS
/*    */   extends VSSupport {
/*    */   public List<UnitInsureDTO> getAbnormalInfo(UnitInsureDTO dto) throws AppException {
/* 12 */     AbnormalUnitBS bs = new AbnormalUnitBS();
/* 13 */     return bs.getAbnormalInfo(dto);
/*    */   }
/*    */   
/*    */   public void saveRecover(UnitInsureDTO dto) throws AppException {
/* 17 */     AbnormalUnitBS bs = new AbnormalUnitBS();
/* 18 */     bs.saveRecover(dto);
/*    */   }
/*    */   
/*    */   public List<UnitInsureDTO> getAbnormalInsure(UnitInsureDTO dto) throws AppException {
/* 22 */     AbnormalUnitBS bs = new AbnormalUnitBS();
/* 23 */     return bs.getAbnormalInsure(dto);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\organizationmgmt\abnormalrecover\AbnormalRecoverVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
