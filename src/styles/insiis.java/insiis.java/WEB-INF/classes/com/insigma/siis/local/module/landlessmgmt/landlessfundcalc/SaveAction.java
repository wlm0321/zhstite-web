/*    */ package WEB.com.insigma.siis.local.module.landlessmgmt.landlessfundcalc;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBTransaction;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.odin.framework.util.BeanUtil;
/*    */ import com.insigma.siis.local.business.fundcollect.bs.Ac64DTO;
/*    */ import com.insigma.siis.local.module.landlessmgmt.landlessfundcalc.LandlessFundCalcDTO;
/*    */ import com.insigma.siis.local.module.landlessmgmt.landlessfundcalc.LandlessFundCalcForm;
/*    */ import com.insigma.siis.local.module.landlessmgmt.landlessfundcalc.LandlessFundCalcVS;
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
/*    */ 
/*    */ public class SaveAction
/*    */   extends ActionSupport
/*    */ {
/*    */   public ActionForward save(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/* 40 */     HBSession sess = HBUtil.getHBSession();
/* 41 */     HBTransaction trans = null;
/*    */     try {
/* 43 */       LandlessFundCalcDTO FundCalcDTO = new LandlessFundCalcDTO();
/* 44 */       BeanUtil.copyFormBeanToDTO(actionForm, FundCalcDTO);
/* 45 */       List<Ac64DTO> gridlist = new ArrayList<Ac64DTO>();
/* 46 */       JSONArray jList = JSONArray.fromObject(((LandlessFundCalcForm)actionForm).getGridData());
/* 47 */       for (int i = 0; i < jList.size(); i++) {
/* 48 */         JSONObject jObj = jList.getJSONObject(i);
/* 49 */         if (jObj.getBoolean("check")) {
/* 50 */           Ac64DTO dto = new Ac64DTO();
/* 51 */           dto.setAac001(Long.valueOf(jObj.getLong("aac001")));
/* 52 */           dto.setAaz001(Long.valueOf(jObj.getLong("aaz001")));
/* 53 */           dto.setAaz157(Long.valueOf(jObj.getLong("aaz157")));
/* 54 */           dto.setAaz159(Long.valueOf(jObj.getLong("aaz159")));
/* 55 */           dto.setAaz289(Long.valueOf(jObj.getLong("aaz289")));
/* 56 */           dto.setEaa082(Long.valueOf(jObj.getLong("eaa082")));
/* 57 */           dto.setEaa083(Long.valueOf(jObj.getLong("eaa083")));
/* 58 */           dto.setAae135(jObj.getString("aae135"));
/* 59 */           dto.setAac003(jObj.getString("aac003"));
/* 60 */           dto.setAic020(Double.valueOf(jObj.getDouble("aic020")));
/* 61 */           dto.setAae035(Long.valueOf(jObj.getLong("aae035")));
/* 62 */           gridlist.add(dto);
/*    */         } 
/*    */       } 
/* 65 */       FundCalcDTO.setGridDataList(gridlist);
/* 66 */       trans = sess.beginTransaction();
/* 67 */       LandlessFundCalcVS bs = new LandlessFundCalcVS();
/* 68 */       doSuccess(request, "ok", bs.save(FundCalcDTO));
/* 69 */       trans.commit();
/* 70 */     } catch (Exception e) {
/* 71 */       if (trans != null)
/* 72 */         trans.rollback(); 
/* 73 */       doError(request, e);
/*    */     } 
/* 75 */     return ajaxResponse(request, response);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\landlessmgmt\landlessfundcalc\SaveAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
