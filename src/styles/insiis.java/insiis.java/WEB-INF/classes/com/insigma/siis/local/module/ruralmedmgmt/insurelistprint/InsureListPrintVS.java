/*    */ package WEB.com.insigma.siis.local.module.ruralmedmgmt.insurelistprint;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.ruralmedmgmt.bs.PoliceDataMaintainBS;
/*    */ import com.insigma.siis.local.util.KeyAndValueDTO;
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
/*    */ public class InsureListPrintVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<KeyAndValueDTO<String, String>> getEaz077(String eaz076, Long aae001) throws AppException {
/* 23 */     PoliceDataMaintainBS bs = new PoliceDataMaintainBS();
/* 24 */     return bs.getEaz077(eaz076, aae001);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public List<String> getEaz076(String eab009) throws AppException {
/* 34 */     PoliceDataMaintainBS bs = new PoliceDataMaintainBS();
/* 35 */     return bs.getEaz076(eab009);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\ruralmedmgmt\insurelistprint\InsureListPrintVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
