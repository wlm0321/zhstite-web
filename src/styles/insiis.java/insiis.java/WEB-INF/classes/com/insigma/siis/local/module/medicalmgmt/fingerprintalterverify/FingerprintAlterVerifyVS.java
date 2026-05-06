/*    */ package WEB.com.insigma.siis.local.module.medicalmgmt.fingerprintalterverify;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.medicalmgmt.fingerprintmgmt.bs.FingerprintAlterVerifyEventBS;
/*    */ import com.insigma.siis.local.business.medicalmgmt.fingerprintmgmt.bs.FingerprintDTO;
/*    */ import com.insigma.siis.local.business.medicalmgmt.fingerprintmgmt.bs.QueryFingerAlterDTO;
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
/*    */ public class FingerprintAlterVerifyVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<?> queryFingerVerify(QueryFingerAlterDTO qfDTO) throws AppException {
/* 26 */     return (new FingerprintAlterVerifyEventBS()).queryFingerVerify(qfDTO);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(FingerprintDTO fpDTO) throws AppException {
/* 35 */     FingerprintAlterVerifyEventBS bs = new FingerprintAlterVerifyEventBS();
/* 36 */     bs.setFpDTO(fpDTO);
/* 37 */     bs.save(fpDTO);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\fingerprintalterverify\FingerprintAlterVerifyVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
