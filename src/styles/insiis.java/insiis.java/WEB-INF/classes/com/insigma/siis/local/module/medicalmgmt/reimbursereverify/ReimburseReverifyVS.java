/*    */ package WEB.com.insigma.siis.local.module.medicalmgmt.reimbursereverify;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs.ExpenseMasterDTO;
/*    */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs.QueryExpMasterDTO;
/*    */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs.ReimburseReverifyBS;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class ReimburseReverifyVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<ExpenseMasterDTO> queryExpMaster(QueryExpMasterDTO qemDTO) throws AppException {
/* 20 */     return (new ReimburseReverifyBS()).queryExpMaster(qemDTO);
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
/*    */   public void save(QueryExpMasterDTO qemDTO) throws AppException {
/* 39 */     ReimburseReverifyBS bs = new ReimburseReverifyBS();
/* 40 */     bs.save(qemDTO);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\reimbursereverify\ReimburseReverifyVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
