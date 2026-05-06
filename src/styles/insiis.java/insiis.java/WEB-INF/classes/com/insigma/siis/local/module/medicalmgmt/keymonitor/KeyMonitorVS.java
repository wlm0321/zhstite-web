/*    */ package WEB.com.insigma.siis.local.module.medicalmgmt.keymonitor;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.medicalmgmt.blacklistmgmt.bs.KeyMonitorBS;
/*    */ import com.insigma.siis.local.business.medicalmgmt.blacklistmgmt.bs.KeyMonitorDTO;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class KeyMonitorVS
/*    */   extends VSSupport
/*    */ {
/*    */   public int createData(KeyMonitorDTO dto) throws AppException {
/* 15 */     if ("1".equals(dto.getType())) {
/* 16 */       return (new KeyMonitorBS()).createData(dto);
/*    */     }
/*    */     
/* 19 */     return (new KeyMonitorBS()).createUnusualData(dto);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\keymonitor\KeyMonitorVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
