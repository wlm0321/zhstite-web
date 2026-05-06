/*    */ package WEB.com.insigma.siis.local.module.medicalmgmt.hrenteraccountverify;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.medicalmgmt.common.bs.HrEnterAccountDTO;
/*    */ import com.insigma.siis.local.business.medicalmgmt.common.bs.HrEnterAccountVerifyBS;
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
/*    */ 
/*    */ 
/*    */ public class HrEnterAccountVerifyVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<?> queryInfo(HrEnterAccountDTO heDTO) throws AppException {
/* 26 */     return (new HrEnterAccountVerifyBS()).queryInfo(heDTO);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(HrEnterAccountDTO heDTO) throws AppException {
/* 35 */     HrEnterAccountVerifyBS bs = new HrEnterAccountVerifyBS();
/* 36 */     bs.setHeDTO(heDTO);
/* 37 */     bs.save(heDTO);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\hrenteraccountverify\HrEnterAccountVerifyVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
