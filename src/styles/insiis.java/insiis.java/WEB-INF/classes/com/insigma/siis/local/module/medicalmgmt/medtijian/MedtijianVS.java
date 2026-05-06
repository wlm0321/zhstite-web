/*    */ package WEB.com.insigma.siis.local.module.medicalmgmt.medtijian;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.medicalmgmt.reimburseespecialexpensemgmt.bs.MedtijianBS;
/*    */ import com.insigma.siis.local.business.medicalmgmt.reimburseespecialexpensemgmt.bs.MedtijianBSDTO;
/*    */ import java.util.List;
/*    */ 
/*    */ public class MedtijianVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<?> queryByRetire(MedtijianBSDTO dto) throws AppException {
/* 15 */     return (new MedtijianBS()).queryByRetire(dto);
/*    */   }
/*    */   public void saveRetire(MedtijianBSDTO bsdto) throws AppException {
/* 18 */     Long aaz002 = new Long(0L);
/*    */     try {
/* 20 */       aaz002 = BusinessLogBS.initializeBusLog("K10059", "2");
/*    */     }
/* 22 */     catch (Exception e) {
/* 23 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!");
/*    */     } 
/* 25 */     MedtijianBS rfrc = new MedtijianBS();
/*    */     
/* 27 */     bsdto.setAaz002(aaz002.longValue());
/* 28 */     rfrc.saveRetire(bsdto);
/*    */     
/* 30 */     AuditManager.addAudit(aaz002);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\medtijian\MedtijianVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
