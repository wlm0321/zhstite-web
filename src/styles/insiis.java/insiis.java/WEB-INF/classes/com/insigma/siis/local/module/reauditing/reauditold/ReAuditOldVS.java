/*    */ package WEB.com.insigma.siis.local.module.reauditing.reauditold;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.common.bs.ReAuditOldBS;
/*    */ import com.insigma.siis.local.module.reauditing.reauditold.ReAuditOldDTO;
/*    */ import net.sf.json.JSONArray;
/*    */ import net.sf.json.JSONObject;
/*    */ 
/*    */ public class ReAuditOldVS extends VSSupport {
/*    */   public void reAudit(ReAuditOldDTO reAuditOldDTO) throws AppException {
/* 12 */     ReAuditOldBS reAuditBS = new ReAuditOldBS();
/* 13 */     JSONArray jList = JSONArray.fromObject(reAuditOldDTO.getAuditList());
/* 14 */     Long opseno_src = Long.valueOf(0L);
/* 15 */     String reauflag = "";
/* 16 */     for (int i = 0; i < jList.size(); i++) {
/* 17 */       JSONObject jObj = jList.getJSONObject(i);
/* 18 */       opseno_src = Long.valueOf(jObj.getLong("opseno_src"));
/* 19 */       reauflag = jObj.getString("reauflag");
/* 20 */       reAuditBS.reAudit(opseno_src, reauflag);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\reauditing\reauditold\ReAuditOldVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
