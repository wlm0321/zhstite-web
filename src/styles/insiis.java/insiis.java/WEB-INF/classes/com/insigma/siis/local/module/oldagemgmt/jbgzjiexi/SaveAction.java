/*    */ package WEB.com.insigma.siis.local.module.oldagemgmt.jbgzjiexi;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBTransaction;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.odin.framework.util.BeanUtil;
/*    */ import com.insigma.siis.local.business.oldage.bs.JBgzjiexiDTO;
/*    */ import com.insigma.siis.local.module.oldagemgmt.jbgzjiexi.Grid1DataDTO;
/*    */ import com.insigma.siis.local.module.oldagemgmt.jbgzjiexi.JBgzjiexiForm;
/*    */ import com.insigma.siis.local.module.oldagemgmt.jbgzjiexi.JBgzjiexiVS;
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
/*    */ public class SaveAction
/*    */   extends ActionSupport
/*    */ {
/*    */   public ActionForward save(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/* 36 */     HBSession sess = HBUtil.getHBSession();
/* 37 */     HBTransaction trans = null;
/*    */     try {
/* 39 */       JBgzjiexiDTO jbdto = new JBgzjiexiDTO();
/* 40 */       BeanUtil.copyFormBeanToDTO(actionForm, jbdto);
/* 41 */       List<Grid1DataDTO> grid1list = new ArrayList<Grid1DataDTO>();
/* 42 */       JSONArray jList = JSONArray.fromObject(((JBgzjiexiForm)actionForm).getGrid1Data());
/* 43 */       for (int i = 0; i < jList.size(); i++) {
/* 44 */         JSONObject jo = jList.getJSONObject(i);
/* 45 */         Grid1DataDTO grid1 = new Grid1DataDTO();
/* 46 */         grid1.setAac001(Long.valueOf(jo.getLong("aac001")));
/* 47 */         grid1.setAaz001(Long.valueOf(jo.getLong("aaz001")));
/* 48 */         grid1.setAaz159(Long.valueOf(jo.getLong("aaz159")));
/* 49 */         grid1.setAae140(jo.getString("aae140"));
/* 50 */         grid1.setEac040(jo.getString("eac040"));
/* 51 */         grid1.setEac038(Long.valueOf(jo.getLong("eac038")));
/* 52 */         grid1.setAac003(jo.getString("aac001"));
/* 53 */         grid1.setEac001(jo.getString("eac001"));
/* 54 */         grid1.setAae135(jo.getString("aae135"));
/* 55 */         grid1list.add(grid1);
/*    */       } 
/*    */       
/* 58 */       jbdto.setGrid1List(grid1list);
/*    */ 
/*    */       
/* 61 */       trans = sess.beginTransaction();
/* 62 */       (new JBgzjiexiVS()).save(jbdto);
/* 63 */       doSuccess(request, "ok", null);
/* 64 */       trans.commit();
/* 65 */     } catch (Exception e) {
/* 66 */       if (trans != null)
/* 67 */         trans.rollback(); 
/* 68 */       doError(request, e);
/*    */     } 
/* 70 */     return ajaxResponse(request, response);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\oldagemgmt\jbgzjiexi\SaveAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
