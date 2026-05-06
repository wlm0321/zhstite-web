/*    */ package WEB.com.insigma.siis.local.module.common.feereleasecal;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.siis.local.business.common.bs.RetiredFeeReleaseCalBS;
/*    */ import com.insigma.siis.local.business.common.bs.RetiredFeeReleaseCalBSDTO;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalcatalogmgmt.bs.MedDTO;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class RetiredFeeReleaseCalVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<?> queryByRetire(MedDTO dto) throws AppException {
/* 18 */     return (new RetiredFeeReleaseCalBS()).queryByRetire(dto);
/*    */   }
/*    */   public void saveRetire(RetiredFeeReleaseCalBSDTO bsdto) throws AppException {
/* 21 */     Long aaz002 = new Long(0L);
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 27 */     RetiredFeeReleaseCalBS rfrc = new RetiredFeeReleaseCalBS();
/*    */     
/* 29 */     bsdto.setAaz002(aaz002);
/* 30 */     rfrc.saveRetire(bsdto);
/*    */     
/* 32 */     AuditManager.addAudit(aaz002);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\common\feereleasecal\RetiredFeeReleaseCalVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
