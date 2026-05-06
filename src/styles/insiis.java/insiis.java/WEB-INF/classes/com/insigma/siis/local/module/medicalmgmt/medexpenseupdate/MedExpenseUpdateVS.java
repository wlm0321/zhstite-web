/*    */ package WEB.com.insigma.siis.local.module.medicalmgmt.medexpenseupdate;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medexpenseupdate.MedExpenseUpdateBS;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medexpenseupdate.MedExpenseUpdateDTO;
/*    */ 
/*    */ public class MedExpenseUpdateVS extends VSSupport {
/*    */   public void save(MedExpenseUpdateDTO merDTO) throws AppException {
/* 10 */     MedExpenseUpdateBS merBS = new MedExpenseUpdateBS();
/* 11 */     merBS.save(merDTO);
/*    */   }
/*    */   
/*    */   public MedExpenseUpdateDTO getExpInfo(MedExpenseUpdateDTO merDTO) throws AppException {
/* 15 */     return (new MedExpenseUpdateBS()).getExpInfo(merDTO);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\medexpenseupdate\MedExpenseUpdateVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
