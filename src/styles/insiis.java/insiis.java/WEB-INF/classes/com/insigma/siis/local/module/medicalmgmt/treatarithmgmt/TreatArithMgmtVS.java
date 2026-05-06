/*    */ package WEB.com.insigma.siis.local.module.medicalmgmt.treatarithmgmt;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalmaintainmgmt.QueryTreatArithDTO;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalmaintainmgmt.TreatArithMgmtDTO;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalmaintainmgmt.TreatArithMgmtEventBS;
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
/*    */ public class TreatArithMgmtVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<?> query(TreatArithMgmtDTO taDTO) throws AppException {
/* 26 */     return (new TreatArithMgmtEventBS()).query(taDTO);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public List<QueryTreatArithDTO> queryInfo(Long eke029) throws AppException {
/* 36 */     return (new TreatArithMgmtEventBS()).queryInfo(eke029);
/*    */   }
/*    */   
/*    */   public void doDelete(TreatArithMgmtDTO taDTO) throws AppException {
/* 40 */     TreatArithMgmtEventBS bs = new TreatArithMgmtEventBS();
/* 41 */     bs.doDelete(taDTO);
/*    */   }
/*    */   
/*    */   public void save(TreatArithMgmtDTO taDTO) throws AppException {
/* 45 */     TreatArithMgmtEventBS tabs = new TreatArithMgmtEventBS();
/* 46 */     tabs.save(taDTO);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\treatarithmgmt\TreatArithMgmtVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
