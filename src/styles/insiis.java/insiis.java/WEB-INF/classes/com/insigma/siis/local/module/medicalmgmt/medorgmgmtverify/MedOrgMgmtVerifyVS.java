/*    */ package WEB.com.insigma.siis.local.module.medicalmgmt.medorgmgmtverify;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalorganizationmgmt.bs.MedOrgMgmtDTO;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalorganizationmgmt.entity.Kf04;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalorganizationmgmtverify.bs.MedOrgMgmtVerifyBS;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class MedOrgMgmtVerifyVS
/*    */   extends VSSupport
/*    */ {
/*    */   public void doaudit(MedOrgMgmtDTO momdto) throws AppException {
/* 18 */     MedOrgMgmtVerifyBS bs = new MedOrgMgmtVerifyBS();
/* 19 */     bs.doaudit(momdto);
/*    */   }
/*    */   public List<Kf04> findPersonTypeInfoVerify(Long aaz107, Long aaz106) throws AppException {
/* 22 */     return (new MedOrgMgmtVerifyBS()).findPersonTypeInfoVerify(aaz107, aaz106);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\medorgmgmtverify\MedOrgMgmtVerifyVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
