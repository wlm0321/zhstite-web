/*     */ package WEB.com.insigma.siis.local.module.insuredmgmt.civildatacheck;
/*     */ 
/*     */ import com.insigma.odin.framework.ActionSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBTransaction;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.accountmanage.bs.AB02DTO;
/*     */ import com.insigma.siis.local.business.accountmanage.bs.AC01DTO;
/*     */ import com.insigma.siis.local.module.insuredmgmt.civildatacheck.NewPeopleForm;
/*     */ import com.insigma.siis.local.module.insuredmgmt.civildatacheck.NewPeopleVS;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insuresynthesize.TakeLandDTO;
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
/*     */ public class SaveAction
/*     */   extends ActionSupport
/*     */ {
/*     */   public ActionForward save(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/*  35 */     HBSession sess = HBUtil.getHBSession();
/*  36 */     HBTransaction trans = null;
/*     */     
/*     */     try {
/*  39 */       TakeLandDTO dto = new TakeLandDTO();
/*  40 */       BeanUtil.copyFormBeanToDTO(actionForm, dto);
/*  41 */       List<AB02DTO> list3Lst = new ArrayList<AB02DTO>();
/*  42 */       JSONArray jList3 = JSONArray.fromObject(((NewPeopleForm)actionForm).getList3Data());
/*  43 */       for (int i = 0; i < jList3.size(); i++) {
/*  44 */         boolean checked; JSONObject jo = jList3.getJSONObject(i);
/*     */         
/*  46 */         if (jo.containsKey("check")) {
/*  47 */           checked = jo.getBoolean("check");
/*     */         } else {
/*  49 */           checked = false;
/*     */         } 
/*  51 */         if (checked) {
/*  52 */           AB02DTO ab02 = new AB02DTO();
/*  53 */           if (jo.containsKey("aab033"))
/*  54 */             ab02.setAab033(jo.getString("aab033")); 
/*  55 */           if (jo.containsKey("aae140"))
/*  56 */             ab02.setAae140(jo.getString("aae140")); 
/*  57 */           if (jo.containsKey("aaz289"))
/*  58 */             ab02.setAaz289(jo.getString("aaz289")); 
/*  59 */           if (jo.containsKey("aaa027"))
/*  60 */             ab02.setAaa027(jo.getString("aaa027")); 
/*  61 */           if (jo.containsKey("eac086"))
/*  62 */             ab02.setEac086(jo.getString("eac086")); 
/*  63 */           if (jo.containsKey("ezd001"))
/*  64 */             ab02.setEzd001(jo.getString("ezd001")); 
/*  65 */           if (jo.containsKey("aac013"))
/*  66 */             ab02.setAac013(jo.getString("aac013")); 
/*  67 */           if (jo.containsKey("aic020"))
/*  68 */             ab02.setAic020(Double.valueOf(jo.getDouble("aic020"))); 
/*  69 */           list3Lst.add(ab02);
/*     */         } 
/*     */       } 
/*  72 */       dto.setList3List(list3Lst);
/*     */       
/*  74 */       List<AC01DTO> ac01Lst = new ArrayList<AC01DTO>();
/*  75 */       JSONArray jAc01 = JSONArray.fromObject(((NewPeopleForm)actionForm).getAc01Data());
/*  76 */       for (int j = 0; j < jAc01.size(); j++) {
/*  77 */         boolean checked; JSONObject jo = jAc01.getJSONObject(j);
/*     */         
/*  79 */         if (jo.containsKey("check")) {
/*  80 */           checked = jo.getBoolean("check");
/*     */         } else {
/*  82 */           checked = false;
/*     */         } 
/*  84 */         if (checked) {
/*  85 */           AC01DTO ac01 = new AC01DTO();
/*  86 */           if (jo.containsKey("aac003"))
/*  87 */             ac01.setAac003(jo.getString("aac003")); 
/*  88 */           if (jo.containsKey("aae135"))
/*  89 */             ac01.setAae135(jo.getString("aae135")); 
/*  90 */           if (jo.containsKey("aab301"))
/*  91 */             ac01.setAab301(jo.getString("aab301")); 
/*  92 */           if (jo.containsKey("eab009"))
/*  93 */             ac01.setEab009(jo.getString("eab009")); 
/*  94 */           if (jo.containsKey("eab030"))
/*  95 */             ac01.setEab030(jo.getString("eab030")); 
/*  96 */           if (jo.containsKey("eac101"))
/*  97 */             ac01.setEac101(jo.getString("eac101")); 
/*  98 */           if (jo.containsKey("aae006"))
/*  99 */             ac01.setAae006(jo.getString("aae006")); 
/* 100 */           if (jo.containsKey("aac013"))
/* 101 */             ac01.setAac013(jo.getString("aac013")); 
/* 102 */           if (jo.containsKey("eac068"))
/* 103 */             ac01.setEac068(jo.getString("eac068")); 
/* 104 */           ac01Lst.add(ac01);
/*     */         } 
/*     */       } 
/* 107 */       dto.setAc01List(ac01Lst);
/*     */ 
/*     */       
/* 110 */       trans = sess.beginTransaction();
/* 111 */       doSuccess(request, "ok", (new NewPeopleVS()).save(dto));
/* 112 */       trans.commit();
/* 113 */     } catch (Exception e) {
/* 114 */       if (trans != null)
/* 115 */         trans.rollback(); 
/* 116 */       doError(request, e);
/*     */     } 
/* 118 */     return ajaxResponse(request, response);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\insuredmgmt\civildatacheck\SaveAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
