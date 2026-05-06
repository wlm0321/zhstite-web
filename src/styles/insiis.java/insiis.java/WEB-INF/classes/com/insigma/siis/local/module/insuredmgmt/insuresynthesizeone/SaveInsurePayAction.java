/*     */ package WEB.com.insigma.siis.local.module.insuredmgmt.insuresynthesizeone;
/*     */ 
/*     */ import com.insigma.odin.framework.ActionSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBTransaction;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.BatchInsureAndTerminateDTO;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insuresynthesizeone.Ab02DTO;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insuresynthesizeone.InsurePayDTO;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insuresynthesizeone.InsurePayForm;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insuresynthesizeone.InsurePayVS;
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
/*     */ public class SaveInsurePayAction
/*     */   extends ActionSupport
/*     */ {
/*     */   public ActionForward saveInsurePay(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/*  34 */     HBSession sess = HBUtil.getHBSession();
/*  35 */     HBTransaction trans = null;
/*     */     try {
/*  37 */       InsurePayDTO dto = new InsurePayDTO();
/*  38 */       BeanUtil.copyFormBeanToDTO(actionForm, dto);
/*  39 */       List<BatchInsureAndTerminateDTO> ac01list = 
/*     */         
/*  41 */         new ArrayList<BatchInsureAndTerminateDTO>();
/*  42 */       JSONArray jList = JSONArray.fromObject((
/*     */           
/*  44 */           (InsurePayForm)actionForm).getAc01Data());
/*  45 */       for (int i = 0; i < jList.size(); i++) {
/*  46 */         JSONObject jo = jList.getJSONObject(i);
/*  47 */         boolean checked = jo.getBoolean("check");
/*  48 */         if (checked) {
/*  49 */           BatchInsureAndTerminateDTO ac01 = new BatchInsureAndTerminateDTO();
/*  50 */           ac01.setAac003(jo.getString("aac003"));
/*  51 */           ac01.setAae135(jo.getString("aae135"));
/*  52 */           ac01.setAac001(Long.valueOf(jo.getLong("aac001")));
/*  53 */           ac01.setAae035(Long.valueOf(jo.getLong("aae035")));
/*  54 */           ac01.setFlag1(jo.getString("ylcb"));
/*  55 */           ac01.setFlag2(jo.getString("ybcb"));
/*  56 */           ac01.setFlag3(jo.getString("yljf"));
/*  57 */           ac01.setFlag4(jo.getString("ybjf"));
/*  58 */           ac01list.add(ac01);
/*     */         } 
/*     */       } 
/*  61 */       dto.setAc01Data(ac01list);
/*     */       
/*  63 */       List<Ab02DTO> list3Lst = new ArrayList<Ab02DTO>();
/*  64 */       JSONArray jList3 = JSONArray.fromObject(((InsurePayForm)actionForm).getListData());
/*  65 */       for (int j = 0; j < jList3.size(); j++) {
/*  66 */         JSONObject jo = jList3.getJSONObject(j);
/*  67 */         boolean checked = jo.getBoolean("check");
/*  68 */         if (checked) {
/*  69 */           Ab02DTO ab02 = new Ab02DTO();
/*     */           
/*  71 */           if (jo.containsKey("aae140")) {
/*  72 */             ab02.setAae140(jo.getString("aae140"));
/*     */           }
/*  74 */           if (jo.containsKey("eac086")) {
/*  75 */             ab02.setEac086(jo.getString("eac086"));
/*     */           }
/*  77 */           if (jo.containsKey("aaz289")) {
/*  78 */             ab02.setAaz289(Long.valueOf(jo.getLong("aaz289")));
/*     */           }
/*  80 */           if (jo.containsKey("aab033")) {
/*  81 */             ab02.setAab033(jo.getString("aab033"));
/*     */           }
/*     */           
/*  84 */           if (jo.containsKey("ezd001")) {
/*  85 */             ab02.setEzd001(jo.getString("ezd001"));
/*     */           }
/*     */           
/*  88 */           if (jo.containsKey("aae180_upper")) {
/*  89 */             ab02.setAae180_upper(Double.valueOf(jo.getDouble("aae180_upper")));
/*     */           }
/*     */           
/*  92 */           if (jo.containsKey("aae180_lower")) {
/*  93 */             ab02.setAae180_lower(Double.valueOf(jo.getDouble("aae180_lower")));
/*     */           }
/*     */           
/*  96 */           list3Lst.add(ab02);
/*     */         } 
/*     */       } 
/*  99 */       dto.setListData(list3Lst);
/* 100 */       trans = sess.beginTransaction();
/* 101 */       (new InsurePayVS()).saveInsurePay(dto);
/* 102 */       doSuccess(request, "ok", null);
/* 103 */       trans.commit();
/* 104 */     } catch (Exception e) {
/* 105 */       if (trans != null)
/* 106 */         trans.rollback(); 
/* 107 */       doError(request, e);
/*     */     } 
/* 109 */     return ajaxResponse(request, response);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\insuredmgmt\insuresynthesizeone\SaveInsurePayAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
