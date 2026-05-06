/*     */ package WEB.com.insigma.siis.local.module.insuredmgmt.medicaremovedelay;
/*     */ 
/*     */ import com.insigma.odin.framework.ActionSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBTransaction;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.BatchInsureAndTerminateDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.MedicaRemoveDelayDTO;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insuresynthesize.Ab02DTO;
/*     */ import com.insigma.siis.local.module.insuredmgmt.medicaremovedelay.MedicaRemoveDelayForm;
/*     */ import com.insigma.siis.local.module.insuredmgmt.medicaremovedelay.MedicaRemoveDelayVS;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class SaveAction
/*     */   extends ActionSupport
/*     */ {
/*     */   public ActionForward save(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/*  44 */     HBSession sess = HBUtil.getHBSession();
/*  45 */     HBTransaction trans = null;
/*     */     try {
/*  47 */       MedicaRemoveDelayDTO dto = new MedicaRemoveDelayDTO();
/*  48 */       BeanUtil.copyFormBeanToDTO(actionForm, dto);
/*  49 */       List<BatchInsureAndTerminateDTO> ac01list = new ArrayList<BatchInsureAndTerminateDTO>();
/*  50 */       JSONArray jList = JSONArray.fromObject(((MedicaRemoveDelayForm)actionForm).getAc01Data());
/*  51 */       for (int i = 0; i < jList.size(); i++) {
/*  52 */         JSONObject jo = jList.getJSONObject(i);
/*  53 */         boolean checked = jo.getBoolean("check");
/*  54 */         if (checked) {
/*  55 */           BatchInsureAndTerminateDTO ac01 = new BatchInsureAndTerminateDTO();
/*  56 */           ac01.setAac003(jo.getString("aac003"));
/*  57 */           ac01.setAae135(jo.getString("aae135"));
/*  58 */           ac01.setAac001(Long.valueOf(jo.getLong("aac001")));
/*  59 */           ac01list.add(ac01);
/*     */         } 
/*     */       } 
/*  62 */       dto.setAc01Data(ac01list);
/*     */       
/*  64 */       List<Ab02DTO> list3Lst = new ArrayList<Ab02DTO>();
/*  65 */       JSONArray jList3 = JSONArray.fromObject(((MedicaRemoveDelayForm)actionForm).getListData());
/*  66 */       for (int j = 0; j < jList3.size(); j++) {
/*  67 */         JSONObject jo = jList3.getJSONObject(j);
/*  68 */         boolean checked = jo.getBoolean("check");
/*  69 */         if (checked) {
/*  70 */           Ab02DTO ab02 = new Ab02DTO();
/*     */           
/*  72 */           if (jo.containsKey("aae140")) {
/*  73 */             ab02.setAae140(jo.getString("aae140"));
/*     */           }
/*  75 */           if (jo.containsKey("eac086")) {
/*  76 */             ab02.setEac086(jo.getString("eac086"));
/*     */           }
/*  78 */           if (jo.containsKey("aaz289")) {
/*  79 */             ab02.setAaz289(Long.valueOf(jo.getLong("aaz289")));
/*     */           }
/*  81 */           if (jo.containsKey("aab033")) {
/*  82 */             ab02.setAab033(jo.getString("aab033"));
/*     */           }
/*     */           
/*  85 */           if (jo.containsKey("ezd001")) {
/*  86 */             ab02.setEzd001(jo.getString("ezd001"));
/*     */           }
/*     */           
/*  89 */           if (jo.containsKey("aae180_upper")) {
/*  90 */             ab02.setAae180_upper(Double.valueOf(jo.getDouble("aae180_upper")));
/*     */           }
/*     */           
/*  93 */           if (jo.containsKey("aae180_lower")) {
/*  94 */             ab02.setAae180_lower(Double.valueOf(jo.getDouble("aae180_lower")));
/*     */           }
/*     */           
/*  97 */           list3Lst.add(ab02);
/*     */         } 
/*     */       } 
/* 100 */       dto.setListData(list3Lst);
/* 101 */       (new MedicaRemoveDelayVS()).save(dto);
/* 102 */       doSuccess(request, "ok", null);
/* 103 */     } catch (Exception e) {
/*     */       
/* 105 */       doError(request, e);
/*     */     } 
/* 107 */     return ajaxResponse(request, response);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\insuredmgmt\medicaremovedelay\SaveAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
