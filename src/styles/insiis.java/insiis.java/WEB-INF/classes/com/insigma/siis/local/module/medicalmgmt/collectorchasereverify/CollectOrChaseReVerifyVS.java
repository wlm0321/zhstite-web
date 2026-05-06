/*    */ package WEB.com.insigma.siis.local.module.medicalmgmt.collectorchasereverify;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs.CollectOrChaseDTO;
/*    */ import com.insigma.siis.local.module.medicalmgmt.collectorchasereverify.CollectOrChaseReVerifyBS;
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
/*    */ public class CollectOrChaseReVerifyVS
/*    */   extends VSSupport
/*    */ {
/*    */   public void audit(CollectOrChaseDTO ccdto) throws AppException {
/* 22 */     JSONArray jList = JSONArray.fromObject(ccdto.getKc59Data());
/* 23 */     CollectOrChaseReVerifyBS ccvbs = new CollectOrChaseReVerifyBS();
/* 24 */     String reflag = ccdto.getReflag();
/* 25 */     for (int i = 0; i < jList.size(); i++) {
/* 26 */       JSONObject jObj = jList.getJSONObject(i);
/* 27 */       boolean checked = jObj.getBoolean("check");
/* 28 */       if (checked) {
/* 29 */         Long aaz328 = Long.valueOf(jObj.getLong("aaz328"));
/* 30 */         ccdto.setAaz328(aaz328);
/* 31 */         ccdto.setAaz002(Long.valueOf(jObj.getLong("aaz002")));
/* 32 */         ccdto.setAke008(Double.valueOf(jObj.getDouble("ake008")));
/* 33 */         ccdto.setAke009(Double.valueOf(jObj.getDouble("ake009")));
/* 34 */         ccdto.setAke010(Double.valueOf(jObj.getDouble("ake010")));
/* 35 */         ccdto.setAkc264(jObj.getString("akc264"));
/* 36 */         ccdto.setAkc265(jObj.getString("akc265"));
/* 37 */         ccdto.setAac001(Long.valueOf(jObj.getLong("aac001")));
/* 38 */         ccdto.setEac001(jObj.getString("eac001"));
/* 39 */         ccdto.setAac003(jObj.getString("aac003"));
/* 40 */         if ("1".equals(reflag)) {
/* 41 */           ccvbs.auditpass(ccdto);
/*    */         } else {
/*    */           
/* 44 */           ccvbs.auditnopass(ccdto);
/*    */         } 
/*    */       } 
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\collectorchasereverify\CollectOrChaseReVerifyVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
