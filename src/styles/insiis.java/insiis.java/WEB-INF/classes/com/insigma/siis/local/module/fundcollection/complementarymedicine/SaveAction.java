/*    */ package WEB.com.insigma.siis.local.module.fundcollection.complementarymedicine;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.siis.local.module.fundcollection.complementarymedicine.Abe7Dto;
/*    */ import com.insigma.siis.local.module.fundcollection.complementarymedicine.ComplementaryMedicineForm;
/*    */ import com.insigma.siis.local.module.fundcollection.complementarymedicine.ComplementaryMedicineVS;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ import javax.servlet.http.HttpServletRequest;
/*    */ import javax.servlet.http.HttpServletResponse;
/*    */ import net.sf.json.JSONArray;
/*    */ import net.sf.json.JSONObject;
/*    */ import org.apache.struts.action.ActionForm;
/*    */ import org.apache.struts.action.ActionForward;
/*    */ import org.apache.struts.action.ActionMapping;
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
/*    */ 
/*    */ public class SaveAction
/*    */   extends ActionSupport
/*    */ {
/*    */   public ActionForward save(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/*    */     try {
/* 35 */       List<Abe7Dto> lists = new ArrayList<Abe7Dto>();
/*    */       
/* 37 */       JSONArray jList = JSONArray.fromObject(((ComplementaryMedicineForm)actionForm).getGrid1Data());
/* 38 */       for (int i = 0; i < jList.size(); i++) {
/* 39 */         JSONObject jo = jList.getJSONObject(i);
/*    */         
/* 41 */         Abe7Dto a = new Abe7Dto();
/* 42 */         a.setEab014(jo.getString("eab014"));
/* 43 */         a.setAae002(Long.valueOf(jo.getLong("aae002")));
/* 44 */         a.setAab119(Long.valueOf(jo.getLong("aab119")));
/* 45 */         a.setAic020(jo.getDouble("aic020"));
/* 46 */         a.setAae058(jo.getDouble("aae058"));
/* 47 */         a.setAae024(jo.getDouble("aae024"));
/* 48 */         a.setAae020(jo.getDouble("aae020"));
/* 49 */         lists.add(a);
/*    */       } 
/*    */       
/* 52 */       doSuccess(request, "ok", (
/* 53 */           new ComplementaryMedicineVS()).save(lists));
/* 54 */     } catch (Exception e) {
/* 55 */       doError(request, e);
/*    */     } 
/* 57 */     return ajaxResponse(request, response);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\fundcollection\complementarymedicine\SaveAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
