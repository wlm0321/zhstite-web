/*    */ package WEB.com.insigma.siis.local.module.medicalmgmt.returnverify;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalinterfacemgmt.bs.ReturnVerifyEventBS;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalinterfacemgmt.bs.RtnVerifyDTO;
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
/*    */ public class ReturnVerifyVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<?> getApplyInfo(RtnVerifyDTO rvDTO) throws AppException {
/* 23 */     return (new ReturnVerifyEventBS()).getApplyInfo(rvDTO);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(RtnVerifyDTO rvDTO) throws AppException {
/* 34 */     ReturnVerifyEventBS bs = new ReturnVerifyEventBS();
/* 35 */     bs.setRtnVerifyDTO(rvDTO);
/* 36 */     bs.save(rvDTO);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\returnverify\ReturnVerifyVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
