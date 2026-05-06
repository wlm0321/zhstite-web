/*    */ package WEB.com.insigma.siis.local.module.medicalmgmt.jzgzdqrescue;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.bs.JzgzdqRescueBS;
/*    */ import com.insigma.siis.local.module.medicalmgmt.jzgzdqrescue.JzgzdqRescueDTO;
/*    */ import net.sf.json.JSONArray;
/*    */ import net.sf.json.JSONObject;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class JzgzdqRescueVS
/*    */   extends VSSupport
/*    */ {
/*    */   public JzgzdqRescueDTO getJzgzdqInfo(JzgzdqRescueDTO dto) throws AppException {
/* 19 */     return (new JzgzdqRescueBS()).getJzgzdqInfo(dto);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(JzgzdqRescueDTO jzdto) throws AppException {
/* 27 */     (new JzgzdqRescueBS()).save(jzdto);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void audit(JzgzdqRescueDTO jzdto) throws AppException {
/* 35 */     String aae016 = jzdto.getAae016();
/*    */     
/* 37 */     JzgzdqRescueBS bzbs = new JzgzdqRescueBS();
/* 38 */     JSONArray jList = JSONArray.fromObject(jzdto.getGridData());
/* 39 */     for (int m = 0; m < jList.size(); m++) {
/* 40 */       JSONObject jObj = jList.getJSONObject(m);
/* 41 */       boolean checked = jObj.getBoolean("check");
/* 42 */       if (checked) {
/* 43 */         Long aaz216 = Long.valueOf(jObj.getString("aaz216"));
/* 44 */         String eaz051 = jObj.getString("eaz051");
/* 45 */         bzbs.audit(aaz216, aae016, eaz051);
/*    */       } 
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\jzgzdqrescue\JzgzdqRescueVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
