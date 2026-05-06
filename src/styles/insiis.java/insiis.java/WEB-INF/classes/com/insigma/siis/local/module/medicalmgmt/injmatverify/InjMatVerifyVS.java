/*    */ package WEB.com.insigma.siis.local.module.medicalmgmt.injmatverify;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs.InjMatVerifyEventBS;
/*    */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs.InjuryMaternityDTO;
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
/*    */ public class InjMatVerifyVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<?> queryInfo(InjuryMaternityDTO imDTO) throws AppException {
/* 25 */     return (new InjMatVerifyEventBS()).queryInfo(imDTO);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(InjuryMaternityDTO imDTO) throws AppException {
/* 34 */     InjMatVerifyEventBS bs = new InjMatVerifyEventBS();
/* 35 */     bs.setImDTO(imDTO);
/* 36 */     bs.save(imDTO);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\injmatverify\InjMatVerifyVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
