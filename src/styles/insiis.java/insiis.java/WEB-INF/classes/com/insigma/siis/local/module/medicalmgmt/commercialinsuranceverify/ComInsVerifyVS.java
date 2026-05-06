/*    */ package WEB.com.insigma.siis.local.module.medicalmgmt.commercialinsuranceverify;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.medicalmgmt.commercialinsurance.bs.ComInsVerifyBS;
/*    */ import com.insigma.siis.local.module.medicalmgmt.commercialinsuranceverify.ComInsVerifyDTO;
/*    */ import com.insigma.siis.local.module.medicalmgmt.commercialinsuranceverify.ExpenseMasterDTO;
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
/*    */ public class ComInsVerifyVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<ExpenseMasterDTO> queryExpMaster(ComInsVerifyDTO qemDTO) throws AppException {
/* 24 */     return (new ComInsVerifyBS()).queryExpMaster(qemDTO);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(ComInsVerifyDTO qemDTO) throws Exception {
/* 32 */     ComInsVerifyBS bs = new ComInsVerifyBS();
/* 33 */     bs.save(qemDTO);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\commercialinsuranceverify\ComInsVerifyVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
