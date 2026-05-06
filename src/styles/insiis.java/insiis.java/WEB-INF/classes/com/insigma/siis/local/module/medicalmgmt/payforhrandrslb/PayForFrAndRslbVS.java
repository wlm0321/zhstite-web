/*    */ package WEB.com.insigma.siis.local.module.medicalmgmt.payforhrandrslb;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.medicalmgmt.reimburseespecialexpensemgmt.bs.PayForEspeialServantDTO;
/*    */ import com.insigma.siis.local.business.medicalmgmt.reimburseespecialexpensemgmt.bs.PayForFrAndRslbBS;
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
/*    */ public class PayForFrAndRslbVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<?> query(PayForEspeialServantDTO pfesdto) throws AppException {
/* 26 */     PayForFrAndRslbBS pffarbs = new PayForFrAndRslbBS();
/* 27 */     return pffarbs.query(pfesdto);
/*    */   }
/*    */   
/*    */   public PayForEspeialServantDTO calcNorm(PayForEspeialServantDTO pfesdto) throws AppException {
/* 31 */     return (new PayForFrAndRslbBS()).calcNorm(pfesdto);
/*    */   }
/*    */ 
/*    */   
/*    */   public void save(PayForEspeialServantDTO pfesdto) throws AppException {
/* 36 */     PayForFrAndRslbBS pffarbs = new PayForFrAndRslbBS();
/* 37 */     JSONArray jList = JSONArray.fromObject(pfesdto.getGrid1Data());
/* 38 */     for (int i = 0; i < jList.size(); i++) {
/* 39 */       JSONObject jObj = jList.getJSONObject(i);
/* 40 */       boolean checked = jObj.getBoolean("check");
/* 41 */       if (checked) {
/* 42 */         Long aaz002 = null;
/*    */         try {
/* 44 */           aaz002 = BusinessLogBS.initializeBusLog("K10007", "1");
/* 45 */         } catch (Exception e) {
/* 46 */           throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!", e);
/*    */         } 
/* 48 */         pfesdto.setAaz002(aaz002);
/* 49 */         pffarbs.save(pfesdto);
/*    */       } 
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\payforhrandrslb\PayForFrAndRslbVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
