/*    */ package WEB.com.insigma.siis.local.module.unemploymentmgmt.farmerworkerquery;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.unemployment.bs.FarmerWorkerQueryBS;
/*    */ import com.insigma.siis.local.business.unemployment.bs.FarmerWorkerQueryDTO;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class FarmerWorkerQueryVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<FarmerWorkerQueryDTO> findInfomation(String aac001, String aae135, String aac003, String ejc001, String aa, String bb) throws AppException {
/* 15 */     return (new FarmerWorkerQueryBS()).findInfomation(aac001, aae135, aac003, ejc001, aa, bb);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\modul\\unemploymentmgmt\farmerworkerquery\FarmerWorkerQueryVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
