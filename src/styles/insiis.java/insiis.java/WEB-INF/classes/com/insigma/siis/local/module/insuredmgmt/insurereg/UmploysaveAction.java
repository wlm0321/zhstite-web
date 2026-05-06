/*    */ package WEB.com.insigma.siis.local.module.insuredmgmt.insurereg;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBTransaction;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.odin.framework.util.BeanUtil;
/*    */ import com.insigma.siis.local.business.accountmanage.bs.AB02DTO;
/*    */ import com.insigma.siis.local.module.insuredmgmt.insurereg.UmemploymentInsureDTO;
/*    */ import com.insigma.siis.local.module.insuredmgmt.insurereg.UmemploymentInsureForm;
/*    */ import com.insigma.siis.local.module.insuredmgmt.insurereg.UmemploymentInsureVS;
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
/*    */ public class UmploysaveAction
/*    */   extends ActionSupport
/*    */ {
/*    */   public ActionForward Umploysave(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/* 34 */     HBSession sess = HBUtil.getHBSession();
/* 35 */     HBTransaction trans = null;
/*    */     try {
/* 37 */       UmemploymentInsureDTO vsdto = new UmemploymentInsureDTO();
/* 38 */       BeanUtil.copyFormBeanToDTO(actionForm, vsdto);
/* 39 */       List<AB02DTO> ab02list = new ArrayList<AB02DTO>();
/* 40 */       JSONArray jList2 = JSONArray.fromObject(((UmemploymentInsureForm)actionForm).getList2Data());
/* 41 */       for (int i = 0; i < jList2.size(); i++) {
/* 42 */         JSONObject jo = jList2.getJSONObject(i);
/* 43 */         boolean checked = jo.getBoolean("check");
/* 44 */         if (checked) {
/* 45 */           AB02DTO ab02 = new AB02DTO();
/* 46 */           ab02.setAab033(jo.getString("aab033"));
/* 47 */           ab02.setAae140(jo.getString("aae140"));
/* 48 */           ab02.setAaz289(jo.getString("aaz289"));
/* 49 */           ab02.setAaa027(jo.getString("aaa027"));
/* 50 */           ab02.setEac086(jo.getString("eac086"));
/* 51 */           ab02.setEzd001(jo.getString("ezd001"));
/* 52 */           ab02list.add(ab02);
/*    */         } 
/*    */       } 
/* 55 */       vsdto.setList2Data(ab02list);
/* 56 */       trans = sess.beginTransaction();
/* 57 */       doSuccess(request, "ok", (
/* 58 */           new UmemploymentInsureVS()).Umploysave(vsdto));
/* 59 */       trans.commit();
/* 60 */     } catch (Exception e) {
/* 61 */       if (trans != null)
/* 62 */         trans.rollback(); 
/* 63 */       doError(request, e);
/*    */     } 
/* 65 */     return ajaxResponse(request, response);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\insuredmgmt\insurereg\UmploysaveAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
