/*    */ package WEB.com.insigma.siis.local.module.medicalmgmt.payforhrandrslbverify;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.medicalmgmt.reimburseespecialexpensemgmt.bs.PayForEspeialServantDTO;
/*    */ import com.insigma.siis.local.business.medicalmgmt.reimburseespecialexpensemgmt.bs.PayForHrAndRslbVerifyBS;
/*    */ import com.insigma.siis.local.business.medicalmgmt.reimburseespecialexpensemgmt.entity.Kcl9;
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
/*    */ public class PayForHrAndRslbVerifyVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<?> query(PayForEspeialServantDTO pfesdto) throws AppException {
/* 26 */     PayForHrAndRslbVerifyBS pfharvbs = new PayForHrAndRslbVerifyBS();
/* 27 */     return pfharvbs.query(pfesdto);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public Kcl9 audit(PayForEspeialServantDTO pfesdto) throws AppException {
/* 35 */     PayForHrAndRslbVerifyBS pfharvbs = new PayForHrAndRslbVerifyBS();
/* 36 */     Kcl9 kcl9 = new Kcl9();
/* 37 */     String flag = pfesdto.getFlag();
/* 38 */     JSONArray jList = JSONArray.fromObject(pfesdto.getGrid1Data());
/* 39 */     for (int i = 0; i < jList.size(); i++) {
/* 40 */       JSONObject jObj = jList.getJSONObject(i);
/* 41 */       boolean checked = jObj.getBoolean("check");
/* 42 */       if (checked) {
/* 43 */         Long ekz009 = Long.valueOf(jObj.getLong("ekz009"));
/* 44 */         String eke103 = jObj.getString("eke103");
/* 45 */         if (flag.equals("1")) {
/* 46 */           kcl9 = pfharvbs.audit(ekz009, eke103);
/*    */         } else {
/* 48 */           pfharvbs.unAudit(ekz009);
/* 49 */           kcl9 = null;
/*    */         } 
/*    */       } 
/*    */     } 
/* 53 */     return kcl9;
/*    */   }
/*    */   public List queryDetailDept(PayForEspeialServantDTO pfesdto) {
/* 56 */     PayForHrAndRslbVerifyBS pfharvbs = new PayForHrAndRslbVerifyBS();
/* 57 */     return pfharvbs.queryDetailDept(pfesdto);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\payforhrandrslbverify\PayForHrAndRslbVerifyVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
