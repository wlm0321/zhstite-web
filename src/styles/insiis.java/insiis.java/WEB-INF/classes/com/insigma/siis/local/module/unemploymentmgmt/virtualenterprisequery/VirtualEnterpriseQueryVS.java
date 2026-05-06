/*    */ package WEB.com.insigma.siis.local.module.unemploymentmgmt.virtualenterprisequery;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.unemployment.bs.VirtualEnterpriseQueryBS;
/*    */ import com.insigma.siis.local.business.unemployment.bs.VirtualEnterpriseQueryDTO;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ public class VirtualEnterpriseQueryVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<VirtualEnterpriseQueryDTO> findInfomation(String aac001, String aab004, String aae216, String aae216_1) throws AppException {
/* 14 */     return (new VirtualEnterpriseQueryBS()).findInfomation(aac001, aab004, aae216, aae216_1);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\modul\\unemploymentmgmt\virtualenterprisequery\VirtualEnterpriseQueryVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
