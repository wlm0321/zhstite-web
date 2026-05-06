/*    */ package WEB.com.insigma.siis.local.module.medicalmgmt.outexamgene;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.medicalmgmt.reimburseespecialexpensemgmt.bs.OutExamGeneBS;
/*    */ import com.insigma.siis.local.module.medicalmgmt.outexamgene.OutExamGeneDTO;
/*    */ 
/*    */ public class OutExamGeneVS extends VSSupport {
/*    */   public void save(OutExamGeneDTO dto) throws AppException {
/* 11 */     Long aaz002 = new Long(0L);
/*    */     try {
/* 13 */       aaz002 = BusinessLogBS.initializeBusLog("K10059", "2");
/* 14 */     } catch (Exception e) {
/* 15 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!");
/*    */     } 
/* 17 */     dto.setAaz002(aaz002.longValue());
/* 18 */     (new OutExamGeneBS()).save(dto);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\outexamgene\OutExamGeneVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
