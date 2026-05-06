/*    */ package WEB.com.insigma.siis.local.module.medicalmgmt.collectorchaseverify;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs.CollectOrChaseDTO;
/*    */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs.CollectOrChaseVerifyBS;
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
/*    */ public class CollectOrChaseVerifyVS
/*    */   extends VSSupport
/*    */ {
/*    */   public void audit(CollectOrChaseDTO ccdto) throws AppException {
/* 22 */     JSONArray jList = JSONArray.fromObject(ccdto.getKc50Data());
/* 23 */     CollectOrChaseVerifyBS ccvbs = new CollectOrChaseVerifyBS();
/* 24 */     String flag = ccdto.getFlag();
/* 25 */     for (int i = 0; i < jList.size(); i++) {
/* 26 */       JSONObject jObj = jList.getJSONObject(i);
/* 27 */       boolean checked = jObj.getBoolean("check");
/* 28 */       if (checked) {
/* 29 */         Long aaz328 = Long.valueOf(jObj.getLong("aaz328"));
/* 30 */         ccdto.setAaz328(aaz328);
/* 31 */         ccdto.setAke008(Double.valueOf(jObj.getDouble("ake008")));
/* 32 */         ccdto.setAkc265(jObj.getString("akc265"));
/* 33 */         ccdto.setAac001(Long.valueOf(jObj.getLong("aac001")));
/* 34 */         ccdto.setAaz107(jObj.getString("aaz107"));
/* 35 */         if ("1".equals(flag)) {
/* 36 */           ccvbs.auditpass(ccdto);
/*    */         } else {
/*    */           
/* 39 */           ccvbs.auditnopass(ccdto);
/*    */         } 
/*    */       } 
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\collectorchaseverify\CollectOrChaseVerifyVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
