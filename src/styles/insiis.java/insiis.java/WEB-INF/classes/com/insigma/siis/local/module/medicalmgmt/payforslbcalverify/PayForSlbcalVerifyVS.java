/*    */ package WEB.com.insigma.siis.local.module.medicalmgmt.payforslbcalverify;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.medicalmgmt.reimburseespecialexpensemgmt.bs.PayForEspeialServantDTO;
/*    */ import com.insigma.siis.local.business.medicalmgmt.reimburseespecialexpensemgmt.bs.PayForSlbcalVerifyBS;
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
/*    */ 
/*    */ public class PayForSlbcalVerifyVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<?> query(PayForEspeialServantDTO pfesdto) throws AppException {
/* 27 */     PayForSlbcalVerifyBS pfscvbs = new PayForSlbcalVerifyBS();
/* 28 */     return pfscvbs.query(pfesdto);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public Kcl9 audit(PayForEspeialServantDTO pfesdto) throws AppException {
/* 36 */     PayForSlbcalVerifyBS pfharvbs = new PayForSlbcalVerifyBS();
/* 37 */     Kcl9 kcl9 = new Kcl9();
/* 38 */     String flag = pfesdto.getFlag();
/* 39 */     String eke103 = "";
/* 40 */     JSONArray jList = JSONArray.fromObject(pfesdto.getGrid1Data());
/* 41 */     for (int i = 0; i < jList.size(); i++) {
/* 42 */       JSONObject jObj = jList.getJSONObject(i);
/* 43 */       boolean checked = jObj.getBoolean("check");
/* 44 */       if (checked) {
/* 45 */         Long ekz009 = Long.valueOf(jObj.getLong("ekz009"));
/* 46 */         eke103 = jObj.getString("eke103");
/* 47 */         if (flag.equals("1")) {
/*    */           
/* 49 */           Kcl9 kcl91 = pfharvbs.audit(ekz009, eke103);
/*    */         
/*    */         }
/*    */         else {
/*    */ 
/*    */           
/* 55 */           pfharvbs.unAudit(ekz009);
/* 56 */           kcl9 = null;
/*    */         } 
/*    */       } 
/*    */     } 
/* 60 */     return kcl9;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\payforslbcalverify\PayForSlbcalVerifyVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
