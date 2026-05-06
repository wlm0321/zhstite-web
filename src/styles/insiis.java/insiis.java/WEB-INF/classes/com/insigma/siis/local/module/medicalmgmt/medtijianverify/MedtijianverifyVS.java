/*    */ package WEB.com.insigma.siis.local.module.medicalmgmt.medtijianverify;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.medicalmgmt.reimburseespecialexpensemgmt.bs.MedtijianverifyBS;
/*    */ import com.insigma.siis.local.business.medicalmgmt.reimburseespecialexpensemgmt.bs.MedtijianverifyBSDTO;
/*    */ import com.insigma.siis.local.module.medicalmgmt.medtijianverify.MedtijianverifyVSDTO;
/*    */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*    */ import java.util.List;
/*    */ 
/*    */ public class MedtijianverifyVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<?> retiredQuery(String eke054, String eke084, String eaz002, String aac001, String akc021, String aae015beg, String aae015end, String eaz051) throws AppException {
/* 15 */     return (new MedtijianverifyBS()).retiredQuery(eke054, eke084, eaz002, aac001, akc021, aae015beg, aae015end, eaz051);
/*    */   }
/*    */   public void retiredSave(MedtijianverifyVSDTO vsdto) throws AppException {
/* 18 */     MedtijianverifyBSDTO bsdto = new MedtijianverifyBSDTO();
/* 19 */     CopyIgnoreProperty.copy(vsdto, bsdto);
/* 20 */     (new MedtijianverifyBS()).retiredSave(bsdto);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\medtijianverify\MedtijianverifyVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
