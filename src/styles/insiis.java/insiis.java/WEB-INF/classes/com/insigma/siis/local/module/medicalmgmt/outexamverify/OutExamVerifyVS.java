/*    */ package WEB.com.insigma.siis.local.module.medicalmgmt.outexamverify;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.medicalmgmt.reimburseespecialexpensemgmt.bs.MedtijianverifyBS;
/*    */ import com.insigma.siis.local.business.medicalmgmt.reimburseespecialexpensemgmt.bs.OutExamVerifyBS;
/*    */ import com.insigma.siis.local.module.medicalmgmt.outexamverify.OutExamVerifyDTO;
/*    */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*    */ import java.util.List;
/*    */ 
/*    */ public class OutExamVerifyVS
/*    */   extends VSSupport {
/*    */   public List<?> retiredQuery(String eke054, String eke084, String eaz002, String aac001, String akc021, String aae015beg, String aae015end, String eaz051) throws AppException {
/* 14 */     return (new MedtijianverifyBS()).retiredQuery(eke054, eke084, eaz002, aac001, akc021, aae015beg, aae015end, eaz051);
/*    */   }
/*    */   
/*    */   public void retiredSave(OutExamVerifyDTO vsdto) throws AppException {
/* 18 */     OutExamVerifyDTO dto = new OutExamVerifyDTO();
/* 19 */     CopyIgnoreProperty.copy(vsdto, dto);
/* 20 */     (new OutExamVerifyBS()).retiredSave(dto);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\outexamverify\OutExamVerifyVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
