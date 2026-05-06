/*    */ package WEB.com.insigma.siis.local.module.financemgmt.fundtransinreg;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBTransaction;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.odin.framework.util.BeanUtil;
/*    */ import com.insigma.siis.local.business.finance.bs.Ad54DTO;
/*    */ import com.insigma.siis.local.business.finance.bs.Ad55DTO;
/*    */ import com.insigma.siis.local.module.financemgmt.fundtransinreg.FundTransInRegForm;
/*    */ import com.insigma.siis.local.module.financemgmt.fundtransinreg.FundTransInRegVS;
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
/*    */ 
/*    */ public class SaveAction
/*    */   extends ActionSupport
/*    */ {
/*    */   public ActionForward save(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/* 58 */     HBSession sess = HBUtil.getHBSession();
/* 59 */     HBTransaction trans = null;
/*    */     try {
/* 61 */       Ad54DTO dto = new Ad54DTO();
/* 62 */       BeanUtil.propertyCopy(actionForm, dto);
/* 63 */       dto.setEad131(((FundTransInRegForm)actionForm).getEad131());
/* 64 */       ArrayList<Ad55DTO> arraylist = new ArrayList<Ad55DTO>();
/* 65 */       JSONArray jList = JSONArray.fromObject(((FundTransInRegForm)actionForm).getAd55ListData());
/* 66 */       for (int i = 0; i < jList.size(); i++) {
/* 67 */         JSONObject jObj = jList.getJSONObject(i);
/* 68 */         boolean checked = jObj.getBoolean("check");
/* 69 */         if (checked) {
/* 70 */           Ad55DTO ad55dto = new Ad55DTO();
/* 71 */           ad55dto.setEad137(Long.valueOf(jObj.getLong("ead137")));
/* 72 */           ad55dto.setAac003(jObj.getString("aac003"));
/* 73 */           ad55dto.setAaz308(Long.valueOf(jObj.getLong("aaz308")));
/* 74 */           ad55dto.setAaa157(jObj.getString("aaa157"));
/* 75 */           ad55dto.setAae135(jObj.getString("aae135"));
/* 76 */           ad55dto.setEad041(jObj.getDouble("ead041"));
/* 77 */           ad55dto.setEad138(jObj.getString("ead138"));
/* 78 */           arraylist.add(ad55dto);
/*    */         } 
/*    */       } 
/* 81 */       dto.setAd55DTOList(arraylist);
/* 82 */       trans = sess.beginTransaction();
/* 83 */       doSuccess(request, "ok", (new FundTransInRegVS()).save(dto));
/* 84 */       trans.commit();
/* 85 */     } catch (Exception e) {
/* 86 */       if (trans != null)
/* 87 */         trans.rollback(); 
/* 88 */       doError(request, e);
/*    */     } 
/* 90 */     return ajaxResponse(request, response);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\financemgmt\fundtransinreg\SaveAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
