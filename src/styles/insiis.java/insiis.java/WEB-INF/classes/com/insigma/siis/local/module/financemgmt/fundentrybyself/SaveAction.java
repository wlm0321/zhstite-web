/*    */ package WEB.com.insigma.siis.local.module.financemgmt.fundentrybyself;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBTransaction;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.odin.framework.util.BeanUtil;
/*    */ import com.insigma.siis.local.business.finance.bs.Ad10DTO;
/*    */ import com.insigma.siis.local.module.financemgmt.fundentrybyself.FundEntryBySelfDTO;
/*    */ import com.insigma.siis.local.module.financemgmt.fundentrybyself.FundEntryBySelfForm;
/*    */ import com.insigma.siis.local.module.financemgmt.fundentrybyself.FundEntryBySelfVS;
/*    */ import java.util.ArrayList;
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
/*    */ public class SaveAction
/*    */   extends ActionSupport
/*    */ {
/*    */   public ActionForward save(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/* 39 */     HBSession sess = HBUtil.getHBSession();
/* 40 */     HBTransaction trans = null;
/*    */     try {
/* 42 */       FundEntryBySelfDTO dto = new FundEntryBySelfDTO();
/* 43 */       BeanUtil.copyFormBeanToDTO(actionForm, dto);
/* 44 */       ArrayList<Ad10DTO> arraylist = new ArrayList<Ad10DTO>();
/* 45 */       JSONArray jList = JSONArray.fromObject(((FundEntryBySelfForm)actionForm).getAd10listData());
/* 46 */       for (int i = 0; i < jList.size(); i++) {
/* 47 */         JSONObject jObj = jList.getJSONObject(i);
/* 48 */         boolean checked = jObj.getBoolean("check");
/* 49 */         if (checked) {
/* 50 */           Ad10DTO ad10dto = new Ad10DTO();
/* 51 */           ad10dto.setEad001(Long.valueOf(jObj.getLong("ead001")));
/* 52 */           ad10dto.setEad168(Double.valueOf(jObj.getDouble("ead168")));
/* 53 */           ad10dto.setEad169(Double.valueOf(jObj.getDouble("ead169")));
/* 54 */           ad10dto.setAac001(Long.valueOf(jObj.getLong("aac001")));
/* 55 */           ad10dto.setAac003(jObj.getString("aac003"));
/* 56 */           ad10dto.setAae140(jObj.getString("aae140"));
/* 57 */           ad10dto.setAaa121(jObj.getString("aaa121"));
/* 58 */           ad10dto.setEad168(Double.valueOf(jObj.getDouble("ead168")));
/* 59 */           arraylist.add(ad10dto);
/*    */         } 
/*    */       } 
/* 62 */       dto.setList(arraylist);
/* 63 */       trans = sess.beginTransaction();
/* 64 */       doSuccess(request, "ok", (new FundEntryBySelfVS()).save(dto));
/* 65 */       trans.commit();
/* 66 */     } catch (Exception e) {
/* 67 */       if (trans != null)
/* 68 */         trans.rollback(); 
/* 69 */       doError(request, e);
/*    */     } 
/* 71 */     return ajaxResponse(request, response);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\financemgmt\fundentrybyself\SaveAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
