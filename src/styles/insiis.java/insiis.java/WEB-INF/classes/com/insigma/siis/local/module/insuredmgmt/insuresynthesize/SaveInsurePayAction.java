/*     */ package WEB.com.insigma.siis.local.module.insuredmgmt.insuresynthesize;
/*     */ 
/*     */ import com.insigma.odin.framework.ActionSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBTransaction;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.BatchInsureAndTerminateDTO;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insuresynthesize.Ab02DTO;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insuresynthesize.InsurePayDTO;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insuresynthesize.InsurePayForm;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insuresynthesize.InsurePayVS;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ public class SaveInsurePayAction
/*     */   extends ActionSupport
/*     */ {
/*     */   public ActionForward saveInsurePay(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/*  39 */     HBSession sess = HBUtil.getHBSession();
/*  40 */     HBTransaction trans = null;
/*     */     try {
/*  42 */       InsurePayDTO dto = new InsurePayDTO();
/*  43 */       BeanUtil.copyFormBeanToDTO(actionForm, dto);
/*  44 */       List<BatchInsureAndTerminateDTO> ac01list = 
/*     */         
/*  46 */         new ArrayList<BatchInsureAndTerminateDTO>();
/*  47 */       JSONArray jList = JSONArray.fromObject((
/*     */           
/*  49 */           (InsurePayForm)actionForm).getAc01Data());
/*  50 */       for (int i = 0; i < jList.size(); i++) {
/*  51 */         JSONObject jo = jList.getJSONObject(i);
/*  52 */         boolean checked = jo.getBoolean("check");
/*  53 */         if (checked) {
/*  54 */           BatchInsureAndTerminateDTO ac01 = new BatchInsureAndTerminateDTO();
/*  55 */           ac01.setAac003(jo.getString("aac003"));
/*  56 */           ac01.setAae135(jo.getString("aae135"));
/*  57 */           ac01.setAac001(Long.valueOf(jo.getLong("aac001")));
/*  58 */           ac01.setAae035(Long.valueOf(jo.getLong("aae035")));
/*  59 */           ac01.setFlag1(jo.getString("ylcb"));
/*  60 */           ac01.setFlag2(jo.getString("ybcb"));
/*  61 */           ac01.setFlag3(jo.getString("yljf"));
/*  62 */           ac01.setFlag4(jo.getString("ybjf"));
/*  63 */           ac01list.add(ac01);
/*     */         } 
/*     */       } 
/*  66 */       dto.setAc01Data(ac01list);
/*     */       
/*  68 */       List<Ab02DTO> list3Lst = new ArrayList<Ab02DTO>();
/*  69 */       JSONArray jList3 = JSONArray.fromObject(((InsurePayForm)actionForm).getListData());
/*  70 */       for (int j = 0; j < jList3.size(); j++) {
/*  71 */         JSONObject jo = jList3.getJSONObject(j);
/*  72 */         boolean checked = jo.getBoolean("check");
/*  73 */         if (checked) {
/*  74 */           Ab02DTO ab02 = new Ab02DTO();
/*     */           
/*  76 */           if (jo.containsKey("aae140")) {
/*  77 */             ab02.setAae140(jo.getString("aae140"));
/*     */           }
/*  79 */           if (jo.containsKey("eac086")) {
/*  80 */             ab02.setEac086(jo.getString("eac086"));
/*     */           }
/*  82 */           if (jo.containsKey("aaz289")) {
/*  83 */             ab02.setAaz289(Long.valueOf(jo.getLong("aaz289")));
/*     */           }
/*  85 */           if (jo.containsKey("aab033")) {
/*  86 */             ab02.setAab033(jo.getString("aab033"));
/*     */           }
/*     */           
/*  89 */           if (jo.containsKey("ezd001")) {
/*  90 */             ab02.setEzd001(jo.getString("ezd001"));
/*     */           }
/*     */           
/*  93 */           if (jo.containsKey("aae180_upper")) {
/*  94 */             ab02.setAae180_upper(Double.valueOf(jo.getDouble("aae180_upper")));
/*     */           }
/*     */           
/*  97 */           if (jo.containsKey("aae180_lower")) {
/*  98 */             ab02.setAae180_lower(Double.valueOf(jo.getDouble("aae180_lower")));
/*     */           }
/*     */           
/* 101 */           list3Lst.add(ab02);
/*     */         } 
/*     */       } 
/* 104 */       dto.setListData(list3Lst);
/* 105 */       trans = sess.beginTransaction();
/* 106 */       (new InsurePayVS()).saveInsurePay(dto);
/* 107 */       doSuccess(request, "ok", null);
/* 108 */       trans.commit();
/* 109 */     } catch (Exception e) {
/* 110 */       if (trans != null)
/* 111 */         trans.rollback(); 
/* 112 */       doError(request, e);
/*     */     } 
/* 114 */     return ajaxResponse(request, response);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\insuredmgmt\insuresynthesize\SaveInsurePayAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
