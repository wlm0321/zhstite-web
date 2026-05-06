/*     */ package WEB.com.insigma.siis.local.module.insuredmgmt.insuresynthesizetowns;
/*     */ 
/*     */ import com.insigma.odin.framework.ActionSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBTransaction;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.BatchInsureAndTerminateDTO;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insuresynthesize.Ab02DTO;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insuresynthesize.InsurePayDTO;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insuresynthesizetowns.InsurePayForm;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insuresynthesizetowns.InsuresynthesizeTownsVS;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import javax.servlet.http.HttpServletRequest;
/*     */ import javax.servlet.http.HttpServletResponse;
/*     */ import net.sf.json.JSONArray;
/*     */ import net.sf.json.JSONObject;
/*     */ import org.apache.struts.action.ActionForm;
/*     */ import org.apache.struts.action.ActionForward;
/*     */ import org.apache.struts.action.ActionMapping;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class SaveInsurePayAction
/*     */   extends ActionSupport
/*     */ {
/*     */   public ActionForward saveInsurePay(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/*  36 */     HBSession sess = HBUtil.getHBSession();
/*  37 */     HBTransaction trans = null;
/*     */     try {
/*  39 */       InsurePayDTO dto = new InsurePayDTO();
/*  40 */       BeanUtil.copyFormBeanToDTO(actionForm, dto);
/*  41 */       List<BatchInsureAndTerminateDTO> ac01list = 
/*     */         
/*  43 */         new ArrayList<BatchInsureAndTerminateDTO>();
/*  44 */       JSONArray jList = JSONArray.fromObject((
/*     */           
/*  46 */           (InsurePayForm)actionForm).getAc01Data());
/*  47 */       for (int i = 0; i < jList.size(); i++) {
/*  48 */         JSONObject jo = jList.getJSONObject(i);
/*  49 */         boolean checked = jo.getBoolean("check");
/*  50 */         if (checked) {
/*  51 */           BatchInsureAndTerminateDTO ac01 = new BatchInsureAndTerminateDTO();
/*  52 */           ac01.setAac003(jo.getString("aac003"));
/*  53 */           ac01.setAae135(jo.getString("aae135"));
/*  54 */           ac01.setAac001(Long.valueOf(jo.getLong("aac001")));
/*  55 */           ac01.setAae035(Long.valueOf(jo.getLong("aae035")));
/*  56 */           ac01.setFlag1(jo.getString("ylcb"));
/*  57 */           ac01.setFlag2(jo.getString("ybcb"));
/*  58 */           ac01.setFlag3(jo.getString("yljf"));
/*  59 */           ac01.setFlag4(jo.getString("ybjf"));
/*  60 */           ac01list.add(ac01);
/*     */         } 
/*     */       } 
/*  63 */       dto.setAc01Data(ac01list);
/*     */       
/*  65 */       List<Ab02DTO> list3Lst = new ArrayList<Ab02DTO>();
/*  66 */       JSONArray jList3 = JSONArray.fromObject(((InsurePayForm)actionForm).getListData());
/*  67 */       for (int j = 0; j < jList3.size(); j++) {
/*  68 */         JSONObject jo = jList3.getJSONObject(j);
/*  69 */         boolean checked = jo.getBoolean("check");
/*  70 */         if (checked) {
/*  71 */           Ab02DTO ab02 = new Ab02DTO();
/*     */           
/*  73 */           if (jo.containsKey("aae140")) {
/*  74 */             ab02.setAae140(jo.getString("aae140"));
/*     */           }
/*  76 */           if (jo.containsKey("eac086")) {
/*  77 */             ab02.setEac086(jo.getString("eac086"));
/*     */           }
/*  79 */           if (jo.containsKey("aaz289")) {
/*  80 */             ab02.setAaz289(Long.valueOf(jo.getLong("aaz289")));
/*     */           }
/*  82 */           if (jo.containsKey("aab033")) {
/*  83 */             ab02.setAab033(jo.getString("aab033"));
/*     */           }
/*     */           
/*  86 */           if (jo.containsKey("ezd001")) {
/*  87 */             ab02.setEzd001(jo.getString("ezd001"));
/*     */           }
/*     */           
/*  90 */           if (jo.containsKey("aae180_upper")) {
/*  91 */             ab02.setAae180_upper(Double.valueOf(jo.getDouble("aae180_upper")));
/*     */           }
/*     */           
/*  94 */           if (jo.containsKey("aae180_lower")) {
/*  95 */             ab02.setAae180_lower(Double.valueOf(jo.getDouble("aae180_lower")));
/*     */           }
/*     */           
/*  98 */           list3Lst.add(ab02);
/*     */         } 
/*     */       } 
/* 101 */       dto.setListData(list3Lst);
/* 102 */       trans = sess.beginTransaction();
/* 103 */       (new InsuresynthesizeTownsVS()).saveInsurePay(dto);
/* 104 */       doSuccess(request, "ok", null);
/* 105 */       trans.commit();
/* 106 */     } catch (Exception e) {
/* 107 */       if (trans != null)
/* 108 */         trans.rollback(); 
/* 109 */       doError(request, e);
/*     */     } 
/* 111 */     return ajaxResponse(request, response);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\insuredmgmt\insuresynthesizetowns\SaveInsurePayAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
