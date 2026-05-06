/*    */ package WEB.com.insigma.siis.local.module.medicalmgmt.reimburseverify;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs.ExpenseMasterDTO;
/*    */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs.QueryExpMasterDTO;
/*    */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs.ReimburseVerifyBS;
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
/*    */ public class ReimburseVerifyVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<ExpenseMasterDTO> queryExpMaster(QueryExpMasterDTO qemDTO) throws AppException {
/* 26 */     return (new ReimburseVerifyBS()).queryExpMaster(qemDTO);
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
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(QueryExpMasterDTO qemDTO) throws Exception {
/* 45 */     ReimburseVerifyBS bs = new ReimburseVerifyBS();
/* 46 */     bs.save(qemDTO);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\reimburseverify\ReimburseVerifyVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
