/*    */ package WEB.com.insigma.siis.local.module.medicalmgmt.examlistgene;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.medicalmgmt.reimburseespecialexpensemgmt.bs.ExamListGeneBS;
/*    */ import com.insigma.siis.local.module.medicalmgmt.examlistgene.ExamListGeneDTO;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class ExamListGeneVS
/*    */   extends VSSupport
/*    */ {
/*    */   public void gene(ExamListGeneDTO dto) throws AppException {
/* 16 */     ExamListGeneBS bs = new ExamListGeneBS();
/* 17 */     bs.gene(dto);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\examlistgene\ExamListGeneVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
