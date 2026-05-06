/*    */ package WEB.com.insigma.siis.local.module.insuredmgmt.aloneinjury;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBTransaction;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.odin.framework.util.BeanUtil;
/*    */ import com.insigma.siis.local.business.accountmanage.bs.AB02DTO;
/*    */ import com.insigma.siis.local.module.insuredmgmt.aloneinjury.AloneInjuryForm;
/*    */ import com.insigma.siis.local.module.insuredmgmt.aloneinjury.AloneInjuryVS;
/*    */ import com.insigma.siis.local.module.insuredmgmt.insurereg.UmemploymentInsureDTO;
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
/*    */ public class SaveAction
/*    */   extends ActionSupport
/*    */ {
/*    */   public ActionForward save(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/* 35 */     HBSession sess = HBUtil.getHBSession();
/* 36 */     HBTransaction trans = null;
/*    */     try {
/* 38 */       UmemploymentInsureDTO vsdto = new UmemploymentInsureDTO();
/* 39 */       BeanUtil.copyFormBeanToDTO(actionForm, vsdto);
/*    */       
/* 41 */       List<AB02DTO> ab02list = new ArrayList<AB02DTO>();
/* 42 */       JSONArray jList2 = JSONArray.fromObject(((AloneInjuryForm)actionForm).getList2Data());
/* 43 */       for (int i = 0; i < jList2.size(); i++) {
/* 44 */         JSONObject jo = jList2.getJSONObject(i);
/* 45 */         boolean checked = jo.getBoolean("check");
/* 46 */         if (checked) {
/* 47 */           AB02DTO ab02 = new AB02DTO();
/* 48 */           ab02.setAab033(jo.getString("aab033"));
/* 49 */           ab02.setAae140(jo.getString("aae140"));
/* 50 */           ab02.setAaz289(jo.getString("aaz289"));
/* 51 */           ab02.setAaa027(jo.getString("aaa027"));
/* 52 */           ab02.setEac086(jo.getString("eac086"));
/* 53 */           ab02.setEzd001(jo.getString("ezd001"));
/* 54 */           ab02.setAic020(Double.valueOf(jo.getDouble("aic020")));
/* 55 */           ab02list.add(ab02);
/*    */         } 
/*    */       } 
/* 58 */       vsdto.setList2Data(ab02list);
/*    */       
/* 60 */       trans = sess.beginTransaction();
/* 61 */       doSuccess(request, "ok", (new AloneInjuryVS()).save(vsdto));
/* 62 */       trans.commit();
/* 63 */     } catch (Exception e) {
/* 64 */       if (trans != null)
/* 65 */         trans.rollback(); 
/* 66 */       doError(request, e);
/*    */     } 
/* 68 */     return ajaxResponse(request, response);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\insuredmgmt\aloneinjury\SaveAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
