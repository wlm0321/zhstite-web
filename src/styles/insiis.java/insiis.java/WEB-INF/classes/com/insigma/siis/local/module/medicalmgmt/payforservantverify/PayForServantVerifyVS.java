/*    */ package WEB.com.insigma.siis.local.module.medicalmgmt.payforservantverify;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.medicalmgmt.reimburseespecialexpensemgmt.bs.PayForEspeialServantBS;
/*    */ import com.insigma.siis.local.business.medicalmgmt.reimburseespecialexpensemgmt.bs.PayForEspeialServantDTO;
/*    */ import java.util.List;
/*    */ import net.sf.json.JSONArray;
/*    */ import net.sf.json.JSONObject;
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
/*    */ public class PayForServantVerifyVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<?> applyQuery(PayForEspeialServantDTO pfesdto) throws AppException {
/* 27 */     return (new PayForEspeialServantBS()).applyQuery(pfesdto);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void audit(PayForEspeialServantDTO pfesdto) throws AppException {
/* 35 */     PayForEspeialServantBS bs = new PayForEspeialServantBS();
/* 36 */     JSONArray jList = JSONArray.fromObject(pfesdto.getGridReiExpData());
/* 37 */     String flag = pfesdto.getFlag();
/* 38 */     if (flag.equals("1")) {
/* 39 */       for (int i = 0; i < jList.size(); i++) {
/* 40 */         JSONObject jObj = jList.getJSONObject(i);
/* 41 */         boolean checked = jObj.getBoolean("check");
/* 42 */         if (checked) {
/* 43 */           Long ekz009 = Long.valueOf(jObj.getLong("ekz009"));
/* 44 */           bs.audit(ekz009);
/*    */         } 
/*    */       } 
/*    */     } else {
/* 48 */       for (int i = 0; i < jList.size(); i++) {
/* 49 */         JSONObject jObj = jList.getJSONObject(i);
/* 50 */         boolean checked = jObj.getBoolean("check");
/* 51 */         if (checked) {
/* 52 */           Long ekz009 = Long.valueOf(jObj.getLong("ekz009"));
/* 53 */           bs.unAudit(ekz009);
/*    */         } 
/*    */       } 
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\payforservantverify\PayForServantVerifyVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
