/*    */ package WEB.com.insigma.siis.local.module.medicalmgmt.examexpensereturn;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.medicalmgmt.reimburseespecialexpensemgmt.bs.ExamExpenseReturnBS;
/*    */ import com.insigma.siis.local.module.medicalmgmt.examexpensereturn.ExamExpenseReturnDTO;
/*    */ 
/*    */ public class ExamExpenseReturnVS extends VSSupport {
/*    */   public ExamExpenseReturnDTO getExamInfo(ExamExpenseReturnDTO merDTO) throws AppException {
/* 11 */     return (new ExamExpenseReturnBS()).getExpInfo(merDTO);
/*    */   }
/*    */   
/*    */   public void examReturn(ExamExpenseReturnDTO examDTO) throws AppException {
/* 15 */     ExamExpenseReturnBS examBS = new ExamExpenseReturnBS();
/* 16 */     Long aaz002 = new Long(0L);
/*    */     try {
/* 18 */       aaz002 = BusinessLogBS.initializeBusLog("K10094", "1");
/*    */     }
/* 20 */     catch (Exception e) {
/* 21 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!");
/*    */     } 
/* 23 */     examDTO.setAaz002(aaz002);
/* 24 */     examBS.expReturn(examDTO);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\examexpensereturn\ExamExpenseReturnVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
