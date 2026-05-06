/*    */ package WEB.com.insigma.siis.local.module.medicalmgmt.medorgaccountsmgmt;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalmaintainmgmt.bs.MedOrgAccountsMgmtBS;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalorganizationmgmt.bs.MedOrgMgmtDTO;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalorganizationmgmt.entity.Kb01;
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
/*    */ public class MedOrgAccountsMgmtVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<Kb01> query(MedOrgMgmtDTO momdto) {
/* 25 */     MedOrgAccountsMgmtBS mombs = new MedOrgAccountsMgmtBS();
/* 26 */     return mombs.query(momdto);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(MedOrgMgmtDTO momdto) throws AppException {
/* 35 */     MedOrgAccountsMgmtBS mombs = new MedOrgAccountsMgmtBS();
/* 36 */     mombs.save(momdto);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\medorgaccountsmgmt\MedOrgAccountsMgmtVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
