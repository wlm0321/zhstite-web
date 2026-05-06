/*    */ package WEB.com.insigma.siis.local.module.fundcollection.batchexecutebusiness;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBTransaction;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.odin.framework.util.BeanUtil;
/*    */ import com.insigma.siis.local.business.fundcollect.bs.Aa60AndAa61DTO;
/*    */ import com.insigma.siis.local.business.fundcollect.bs.BatchExecuteBusinessDTO;
/*    */ import com.insigma.siis.local.module.fundcollection.batchexecutebusiness.BatchExecuteBusinessForm;
/*    */ import com.insigma.siis.local.module.fundcollection.batchexecutebusiness.BatchExecuteBusinessVS;
/*    */ import java.util.LinkedList;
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
/*    */ 
/*    */ 
/*    */ public class ExecuteAction
/*    */   extends ActionSupport
/*    */ {
/*    */   public ActionForward execute(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/* 41 */     HBSession sess = HBUtil.getHBSession();
/* 42 */     HBTransaction trans = null;
/*    */     try {
/* 44 */       BatchExecuteBusinessDTO dto = new BatchExecuteBusinessDTO();
/* 45 */       BeanUtil.copyFormBeanToDTO(actionForm, dto);
/* 46 */       List<Aa60AndAa61DTO> arraylist = new LinkedList<Aa60AndAa61DTO>();
/* 47 */       JSONArray jList = JSONArray.fromObject(((BatchExecuteBusinessForm)actionForm).getAa60listData());
/* 48 */       for (int i = 0; i < jList.size(); i++) {
/* 49 */         JSONObject jObj = jList.getJSONObject(i);
/* 50 */         boolean checked = jObj.getBoolean("check");
/* 51 */         if (checked) {
/* 52 */           Aa60AndAa61DTO aa60dto = new Aa60AndAa61DTO();
/* 53 */           aa60dto.setEaz083(Long.valueOf(jObj.getLong("eaz083")));
/* 54 */           aa60dto.setAae002(Long.valueOf(jObj.getLong("aae002")));
/* 55 */           aa60dto.setEaa027(jObj.getString("eaa027"));
/* 56 */           arraylist.add(aa60dto);
/*    */         } 
/*    */       } 
/* 59 */       dto.setAa60dtolist(arraylist);
/* 60 */       trans = sess.beginTransaction();
/* 61 */       doSuccess(request, "ok", (
/* 62 */           new BatchExecuteBusinessVS()).execute(dto));
/* 63 */       trans.commit();
/* 64 */     } catch (Exception e) {
/* 65 */       if (trans != null)
/* 66 */         trans.rollback(); 
/* 67 */       doError(request, e);
/*    */     } 
/* 69 */     return ajaxResponse(request, response);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\fundcollection\batchexecutebusiness\ExecuteAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
