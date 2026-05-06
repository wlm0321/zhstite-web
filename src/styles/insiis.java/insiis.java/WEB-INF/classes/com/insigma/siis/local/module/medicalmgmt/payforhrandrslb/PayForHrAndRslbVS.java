/*    */ package WEB.com.insigma.siis.local.module.medicalmgmt.payforhrandrslb;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.medicalmgmt.reimburseespecialexpensemgmt.bs.PayForHrAndRslbBS;
/*    */ import com.insigma.siis.local.business.medicalmgmt.reimburseespecialexpensemgmt.bs.PayForSlbCalDTO;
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
/*    */ 
/*    */ public class PayForHrAndRslbVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<?> query(PayForSlbCalDTO dto) throws AppException {
/* 29 */     PayForHrAndRslbBS pffarbs = new PayForHrAndRslbBS();
/* 30 */     return pffarbs.query(dto);
/*    */   }
/*    */   
/*    */   public void save(PayForSlbCalDTO dto) throws AppException {
/* 34 */     Long aaz002 = null;
/*    */     try {
/* 36 */       aaz002 = BusinessLogBS.initializeBusLog("K10008", "2");
/*    */     }
/* 38 */     catch (Exception e) {
/* 39 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!");
/*    */     } 
/*    */ 
/*    */     
/* 43 */     PayForHrAndRslbBS bs = new PayForHrAndRslbBS();
/* 44 */     dto.setAaz002(aaz002);
/* 45 */     bs.save(dto);
/*    */     
/* 47 */     AuditManager.addAudit(aaz002);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\payforhrandrslb\PayForHrAndRslbVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
