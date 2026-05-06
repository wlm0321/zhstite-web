/*    */ package WEB.com.insigma.siis.local.module.common.reaudit;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.odin.framework.ICommand;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.odin.framework.persistence.TransactionManager;
/*    */ import com.insigma.odin.framework.sys.entity.SbdsUserlog;
/*    */ import com.insigma.odin.framework.sys.oplog.OpLogManager;
/*    */ import com.insigma.odin.framework.util.BeanUtil;
/*    */ import com.insigma.siis.local.business.common.bs.ReAuditDTO;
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
/*    */ 
/*    */ 
/*    */ public class ReAuditAction
/*    */   extends ActionSupport
/*    */ {
/*    */   public ActionForward reAudit(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/*    */     try {
/* 42 */       ReAuditDTO reAuditDTO = new ReAuditDTO();
/* 43 */       BeanUtil.copyFormBeanToDTO(actionForm, reAuditDTO);
/*    */       
/* 45 */       JSONArray jList = JSONArray.fromObject(reAuditDTO.getAuditObjs());
/* 46 */       String auditlog = OpLogManager.getUserlog();
/*    */       
/* 48 */       for (int i = 0; i < jList.size(); i++) {
/* 49 */         HBSession session = HBUtil.getHBSession();
/* 50 */         JSONObject jObj = jList.getJSONObject(i);
/* 51 */         Long opseno = Long.valueOf(jObj.getLong("opseno"));
/* 52 */         SbdsUserlog log = (SbdsUserlog)session.load(SbdsUserlog.class, Long.valueOf(jObj.getLong("opseno")));
/* 53 */         JSONObject logJo = JSONObject.fromObject(auditlog);
/* 54 */         logJo.put("aac001", (log.getAac001() == null) ? "" : log.getAac001());
/* 55 */         logJo.put("aab001", (log.getAab001() == null) ? "" : log.getAab001());
/* 56 */         logJo.put("digest", (log.getDigest() == null) ? "" : log.getDigest());
/* 57 */         logJo.put("orisource", "");
/* 58 */         OpLogManager.setUserlog(logJo.toString());
/* 59 */         TransactionManager.trans((ICommand)new Object(this, opseno));
/*    */       } 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */       
/* 66 */       doSuccess(request, "ok", null);
/* 67 */     } catch (Exception e) {
/* 68 */       doError(request, e);
/*    */     } 
/* 70 */     return ajaxResponse(request, response);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\common\reaudit\ReAuditAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
