/*    */ package WEB.com.insigma.siis.local.module.insuredmgmt.shixishenglaorengpiliang;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBTransaction;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.module.insuredmgmt.shixishenglaorengpiliang.ShixishengpiliangVS;
/*    */ import javax.servlet.http.HttpServletRequest;
/*    */ import javax.servlet.http.HttpServletResponse;
/*    */ import net.sf.json.JSONObject;
/*    */ import net.sf.json.JSONSerializer;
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
/*    */ public class CheckpiliangAction
/*    */   extends ActionSupport
/*    */ {
/*    */   public ActionForward checkpiliang(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/* 28 */     HBSession sess = HBUtil.getHBSession();
/* 29 */     HBTransaction trans = null;
/*    */     try {
/* 31 */       String jsonstr = request.getParameter("_ODA_TRANSMIT_OBJECT");
/* 32 */       JSONObject jsonObject = (JSONObject)JSONSerializer.toJSON(jsonstr);
/* 33 */       String ac01Data = jsonObject.getString("ac01Data");
/* 34 */       String aac012 = jsonObject.getString("aac012");
/* 35 */       Long aaz001 = new Long(jsonObject.getLong("aaz001"));
/* 36 */       String ab02Data = jsonObject.getString("ab02Data");
/* 37 */       trans = sess.beginTransaction();
/* 38 */       Object ret = (new ShixishengpiliangVS()).checkpiliang(ac01Data, 
/* 39 */           aac012, aaz001, ab02Data);
/* 40 */       doSuccess(request, "ok", ret);
/* 41 */       trans.commit();
/* 42 */     } catch (Exception e) {
/* 43 */       if (trans != null)
/* 44 */         trans.rollback(); 
/* 45 */       doError(request, e);
/*    */     } 
/* 47 */     return ajaxResponse(request, response);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\insuredmgmt\shixishenglaorengpiliang\CheckpiliangAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
