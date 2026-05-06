/*    */ package WEB.com.insigma.siis.local.module.medicalmgmt.payforespoutptverify;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.medicalmgmt.reimburseespecialexpensemgmt.bs.PayForEspOutptVerifyBS;
/*    */ import com.insigma.siis.local.business.medicalmgmt.reimburseespecialexpensemgmt.bs.PayForEspOutptVerifyDTO;
/*    */ import com.insigma.siis.local.business.medicalmgmt.reimburseespecialexpensemgmt.bs.PayForEspOutptVerifyQueryDTO;
/*    */ import org.hibernate.HibernateException;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class PayForEspOutptVerifyVS
/*    */   extends VSSupport
/*    */ {
/*    */   public PayForEspOutptVerifyDTO queryEspVerify(PayForEspOutptVerifyQueryDTO pfeoDTO) throws HibernateException, AppException {
/* 20 */     return (new PayForEspOutptVerifyBS()).queryEspVerify(pfeoDTO);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public PayForEspOutptVerifyDTO queryInfoItem(Long ekz006) throws AppException {
/* 29 */     return (new PayForEspOutptVerifyBS()).queryItem(ekz006);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void saveInfo(PayForEspOutptVerifyDTO pvDTO) throws AppException {
/* 37 */     PayForEspOutptVerifyBS pfeovBS = new PayForEspOutptVerifyBS();
/* 38 */     pfeovBS.saveInfo(pvDTO);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\payforespoutptverify\PayForEspOutptVerifyVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
