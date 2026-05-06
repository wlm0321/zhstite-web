/*    */ package WEB.com.insigma.siis.local.module.medicalmgmt.reimburseexpense;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs.AllocateDTO;
/*    */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs.FeeForSericePrintDTO;
/*    */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs.FeeForServicePrintBS;
/*    */ import net.sf.json.JSONArray;
/*    */ import net.sf.json.JSONObject;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class FeeForServicePrintVS
/*    */   extends VSSupport
/*    */ {
/*    */   public void updateprint(AllocateDTO aDTO) throws AppException {
/* 21 */     FeeForServicePrintBS ffsp = new FeeForServicePrintBS();
/* 22 */     ffsp.updateprintbs(aDTO);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void saveprint(FeeForSericePrintDTO ffspDTO) throws AppException {
/* 33 */     FeeForServicePrintBS ffsp = new FeeForServicePrintBS();
/* 34 */     JSONArray jList = JSONArray.fromObject(ffspDTO.getGrid1ListData());
/* 35 */     for (int i = 0; i < jList.size(); i++) {
/* 36 */       JSONObject jObj = jList.getJSONObject(i);
/* 37 */       boolean checked = jObj.getBoolean("check");
/* 38 */       if (checked) {
/* 39 */         ffspDTO.setAaz308(Long.valueOf(jObj.getLong("aaz308")));
/* 40 */         ffsp.saveprintbs(ffspDTO);
/*    */       } 
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\reimburseexpense\FeeForServicePrintVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
