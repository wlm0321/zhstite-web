/*    */ package WEB.com.insigma.siis.local.module.medicalmgmt.drugrecordregQuery;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalquery.DrugRecordRegBS;
/*    */ import com.insigma.siis.local.module.medicalmgmt.drugrecordreg.DrugRecordRegDTO;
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
/*    */ public class DrugRecordRegQueryVS
/*    */   extends VSSupport
/*    */ {
/*    */   private Long aaz002;
/*    */   private Long aaz308;
/*    */   
/*    */   public DrugRecordRegDTO checkMsgInfo(Long aac001) throws AppException {
/* 24 */     DrugRecordRegBS bs = new DrugRecordRegBS();
/* 25 */     return bs.isTheBody(aac001);
/*    */   }
/*    */   
/*    */   public DrugRecordRegDTO getHospital(Long ekc207) throws AppException {
/* 29 */     DrugRecordRegBS bs = new DrugRecordRegBS();
/* 30 */     return bs.getHospital(ekc207);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\drugrecordregQuery\DrugRecordRegQueryVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
