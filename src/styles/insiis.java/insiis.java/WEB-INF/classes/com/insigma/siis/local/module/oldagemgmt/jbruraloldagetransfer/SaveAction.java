/*    */ package WEB.com.insigma.siis.local.module.oldagemgmt.jbruraloldagetransfer;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBTransaction;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.odin.framework.util.BeanUtil;
/*    */ import com.insigma.siis.local.module.oldagemgmt.jbruraloldagetransfer.Grid1DataDTO;
/*    */ import com.insigma.siis.local.module.oldagemgmt.jbruraloldagetransfer.jbRuralOldageTransferForm;
/*    */ import com.insigma.siis.local.module.oldagemgmt.jbruraloldagetransfer.jbRuralOldageTransferTDO;
/*    */ import com.insigma.siis.local.module.oldagemgmt.jbruraloldagetransfer.jbRuralOldageTransferVS;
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
/* 38 */       jbRuralOldageTransferTDO JBCalcDTO = new jbRuralOldageTransferTDO();
/* 39 */       BeanUtil.copyFormBeanToDTO(actionForm, JBCalcDTO);
/* 40 */       List<Grid1DataDTO> grid1list = new ArrayList<Grid1DataDTO>();
/* 41 */       JSONArray jList = JSONArray.fromObject(((jbRuralOldageTransferForm)actionForm).getGrid1Data());
/* 42 */       for (int i = 0; i < jList.size(); i++) {
/* 43 */         JSONObject jo = jList.getJSONObject(i);
/* 44 */         Grid1DataDTO grid1 = new Grid1DataDTO();
/* 45 */         grid1.setAac001(Long.valueOf(jo.getLong("aac001")));
/* 46 */         grid1.setAae013(jo.getString("aae013"));
/* 47 */         grid1.setAae079(Long.valueOf(jo.getLong("aae079")));
/* 48 */         grid1.setEac046(Double.valueOf(jo.getDouble("eac046")));
/* 49 */         grid1.setEac061(Long.valueOf(jo.getLong("eac061")));
/* 50 */         grid1.setEac062(Long.valueOf(jo.getLong("eac062")));
/* 51 */         grid1.setMoney_s(Double.valueOf(jo.getDouble("money_s")));
/* 52 */         grid1.setYear_m(Double.valueOf(jo.getDouble("year_m")));
/* 53 */         grid1.setYear_s(Long.valueOf(jo.getLong("year_s")));
/* 54 */         grid1list.add(grid1);
/*    */       } 
/* 56 */       JBCalcDTO.setGrid1List(grid1list);
/* 57 */       trans = sess.beginTransaction();
/* 58 */       doSuccess(request, "ok", (
/* 59 */           new jbRuralOldageTransferVS()).save(JBCalcDTO));
/* 60 */       trans.commit();
/* 61 */     } catch (Exception e) {
/* 62 */       if (trans != null)
/* 63 */         trans.rollback(); 
/* 64 */       doError(request, e);
/*    */     } 
/* 66 */     return ajaxResponse(request, response);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\oldagemgmt\jbruraloldagetransfer\SaveAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
