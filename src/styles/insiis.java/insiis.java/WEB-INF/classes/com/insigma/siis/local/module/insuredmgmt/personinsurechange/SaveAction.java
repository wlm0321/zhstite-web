/*     */ package WEB.com.insigma.siis.local.module.insuredmgmt.personinsurechange;
/*     */ 
/*     */ import com.insigma.odin.framework.ActionSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBTransaction;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.Ac01DataDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.InsureDTO;
/*     */ import com.insigma.siis.local.module.insuredmgmt.personinsurechange.PersonInsureChangeDTO;
/*     */ import com.insigma.siis.local.module.insuredmgmt.personinsurechange.PersonInsureChangeForm;
/*     */ import com.insigma.siis.local.module.insuredmgmt.personinsurechange.PersonInsureChangeVS;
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
/*     */ public class SaveAction
/*     */   extends ActionSupport
/*     */ {
/*     */   public ActionForward Save(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/*  43 */     HBSession sess = HBUtil.getHBSession();
/*  44 */     HBTransaction trans = null;
/*     */     try {
/*  46 */       PersonInsureChangeDTO savedto = new PersonInsureChangeDTO();
/*     */ 
/*     */       
/*  49 */       BeanUtil.copyFormBeanToDTO(actionForm, savedto);
/*  50 */       List<Ac01DataDTO> ac01List = new ArrayList<Ac01DataDTO>();
/*  51 */       List<InsureDTO> ab02List = new ArrayList<InsureDTO>();
/*  52 */       List<InsureDTO> ab03List = new ArrayList<InsureDTO>();
/*  53 */       JSONArray jList1 = JSONArray.fromObject(((PersonInsureChangeForm)actionForm).getAb02Data());
/*  54 */       for (int i = 0; i < jList1.size(); i++) {
/*  55 */         JSONObject jo = jList1.getJSONObject(i);
/*  56 */         boolean checked = jo.getBoolean("check2");
/*  57 */         if (checked) {
/*  58 */           InsureDTO dto = new InsureDTO();
/*  59 */           dto.setAae140(jo.getString("aae140"));
/*  60 */           dto.setEzd001(jo.getString("ezd001"));
/*  61 */           dto.setAab033(jo.getString("aab033"));
/*  62 */           dto.setAaz289(Long.valueOf(jo.getLong("aaz289")));
/*  63 */           ab02List.add(dto);
/*     */         } 
/*     */       } 
/*     */       
/*  67 */       JSONArray jList2 = JSONArray.fromObject(((PersonInsureChangeForm)actionForm).getAb03Data());
/*  68 */       for (int j = 0; j < jList2.size(); j++) {
/*  69 */         JSONObject jo = jList2.getJSONObject(j);
/*  70 */         boolean checked = jo.getBoolean("check1");
/*  71 */         if (checked) {
/*  72 */           InsureDTO dto = new InsureDTO();
/*  73 */           dto.setAae140(jo.getString("aae140"));
/*  74 */           dto.setEzd001(jo.getString("ezd001"));
/*  75 */           dto.setAab033(jo.getString("aab033"));
/*  76 */           dto.setAaz289(Long.valueOf(jo.getLong("aaz289")));
/*  77 */           ab03List.add(dto);
/*     */         } 
/*     */       } 
/*     */       
/*  81 */       JSONArray jList3 = JSONArray.fromObject(((PersonInsureChangeForm)actionForm).getAc01Data());
/*  82 */       for (int k = 0; k < jList3.size(); k++) {
/*  83 */         JSONObject jo = jList3.getJSONObject(k);
/*  84 */         boolean checked = jo.getBoolean("check");
/*  85 */         if (checked) {
/*  86 */           Ac01DataDTO dto = new Ac01DataDTO();
/*  87 */           dto.setAac003(jo.getString("aac003"));
/*  88 */           dto.setAae135(jo.getString("aae135"));
/*  89 */           dto.setAac001(Long.valueOf(jo.getLong("aac001")));
/*  90 */           ac01List.add(dto);
/*     */         } 
/*     */       } 
/*     */       
/*  94 */       savedto.setAc01List(ac01List);
/*  95 */       savedto.setAb02List(ab02List);
/*  96 */       savedto.setAb03List(ab03List);
/*     */ 
/*     */       
/*  99 */       trans = sess.beginTransaction();
/* 100 */       (new PersonInsureChangeVS()).Save(savedto);
/* 101 */       doSuccess(request, "ok", null);
/* 102 */       trans.commit();
/* 103 */     } catch (Exception e) {
/* 104 */       if (trans != null)
/* 105 */         trans.rollback(); 
/* 106 */       doError(request, e);
/*     */     } 
/* 108 */     return ajaxResponse(request, response);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\insuredmgmt\personinsurechange\SaveAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
