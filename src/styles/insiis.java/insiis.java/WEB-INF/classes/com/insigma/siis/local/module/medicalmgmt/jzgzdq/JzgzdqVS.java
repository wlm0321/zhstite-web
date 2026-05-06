/*    */ package WEB.com.insigma.siis.local.module.medicalmgmt.jzgzdq;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.bs.JzgzdqBS;
/*    */ import com.insigma.siis.local.module.medicalmgmt.jzgzdq.JzgzdqDTO;
/*    */ import net.sf.json.JSONArray;
/*    */ import net.sf.json.JSONObject;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class JzgzdqVS
/*    */   extends VSSupport
/*    */ {
/*    */   public JzgzdqDTO getJzgzdqInfo(Long aac001, String aae016) throws AppException {
/* 19 */     return (new JzgzdqBS()).getJzgzdqInfo(aac001, aae016);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(JzgzdqDTO jzdto) throws AppException {
/* 27 */     (new JzgzdqBS()).save(jzdto);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void audit(JzgzdqDTO jzdto) throws AppException {
/* 35 */     String aae016 = jzdto.getAae016();
/* 36 */     JzgzdqBS bzbs = new JzgzdqBS();
/* 37 */     JSONArray jList = JSONArray.fromObject(jzdto.getGridData());
/* 38 */     for (int m = 0; m < jList.size(); m++) {
/* 39 */       JSONObject jObj = jList.getJSONObject(m);
/* 40 */       boolean checked = jObj.getBoolean("check");
/* 41 */       if (checked) {
/* 42 */         Long aaz401 = Long.valueOf(jObj.getString("aaz401"));
/* 43 */         bzbs.audit(aaz401, aae016);
/*    */       } 
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\jzgzdq\JzgzdqVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
