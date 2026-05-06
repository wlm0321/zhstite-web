/*     */ package WEB.com.insigma.siis.local.module.insuredmgmt.batchinsure;
/*     */ 
/*     */ import com.insigma.odin.framework.ActionSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBTransaction;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.accountmanage.bs.AB02DTO;
/*     */ import com.insigma.siis.local.business.accountmanage.bs.AC01DTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonBatchInsureDTO;
/*     */ import com.insigma.siis.local.module.insuredmgmt.batchinsure.PersonBatchInsureForm;
/*     */ import com.insigma.siis.local.module.insuredmgmt.batchinsure.PersonBatchInsureVS;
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
/*     */ 
/*     */ public class SaveAction
/*     */   extends ActionSupport
/*     */ {
/*     */   public ActionForward save(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/*  45 */     HBSession sess = HBUtil.getHBSession();
/*  46 */     HBTransaction trans = null;
/*     */     try {
/*  48 */       PersonBatchInsureDTO dto = new PersonBatchInsureDTO();
/*  49 */       BeanUtil.copyFormBeanToDTO(actionForm, dto);
/*  50 */       List<AC01DTO> ac01list = new ArrayList<AC01DTO>();
/*  51 */       JSONArray jList = JSONArray.fromObject(((PersonBatchInsureForm)actionForm).getAc01Data());
/*  52 */       for (int i = 0; i < jList.size(); i++) {
/*  53 */         JSONObject jo = jList.getJSONObject(i);
/*  54 */         boolean checked = jo.getBoolean("check");
/*  55 */         if (checked) {
/*  56 */           AC01DTO ac01 = new AC01DTO();
/*  57 */           ac01.setAac003(jo.getString("aac003"));
/*  58 */           ac01.setAae135(jo.getString("aae135"));
/*  59 */           if (jo.containsKey("alerttime")) {
/*  60 */             ac01.setAlerttime(Long.valueOf(jo.getLong("alerttime")));
/*     */           }
/*  62 */           if (jo.containsKey("aac013")) {
/*  63 */             ac01.setAac013(jo.getString("aac013"));
/*     */           }
/*  65 */           if (jo.containsKey("aic020")) {
/*  66 */             ac01.setAic020(Double.valueOf(jo.getString("aic020")));
/*     */           }
/*  68 */           if (jo.containsKey("aac009")) {
/*  69 */             ac01.setAac009(jo.getString("aac009"));
/*     */           }
/*  71 */           if (jo.containsKey("eaa030")) {
/*     */             try {
/*  73 */               ac01.setEaa030(Long.valueOf(jo.getLong("eaa030")));
/*  74 */             } catch (Exception e) {
/*  75 */               ac01.setEaa030(Long.valueOf(0L));
/*     */             } 
/*     */           }
/*     */           
/*  79 */           if (jo.containsKey("eaa031")) {
/*     */             try {
/*  81 */               ac01.setEaa031(Long.valueOf(jo.getLong("eaa031")));
/*  82 */             } catch (Exception e) {
/*  83 */               ac01.setEaa031(Long.valueOf(0L));
/*     */             } 
/*     */           }
/*     */           
/*  87 */           if (jo.containsKey("aac011")) {
/*     */             try {
/*  89 */               ac01.setAac011(jo.getString("aac011"));
/*  90 */             } catch (Exception e) {
/*  91 */               ac01.setAac011("");
/*     */             } 
/*     */           }
/*     */           
/*  95 */           ac01list.add(ac01);
/*     */         } 
/*     */       } 
/*  98 */       dto.setAc01List(ac01list);
/*  99 */       List<AB02DTO> ab02list = new ArrayList<AB02DTO>();
/* 100 */       JSONArray jList2 = JSONArray.fromObject(((PersonBatchInsureForm)actionForm).getAb02Data());
/* 101 */       for (int j = 0; j < jList2.size(); j++) {
/* 102 */         JSONObject jo = jList2.getJSONObject(j);
/* 103 */         boolean checked = jo.getBoolean("check");
/* 104 */         if (checked) {
/* 105 */           AB02DTO ab02 = new AB02DTO();
/* 106 */           ab02.setAab033(jo.getString("aab033"));
/* 107 */           ab02.setAae140(jo.getString("aae140"));
/* 108 */           ab02.setAaz289(jo.getString("aaz289"));
/* 109 */           ab02.setAaa027(jo.getString("aaa027"));
/* 110 */           ab02.setEac086(jo.getString("eac086"));
/* 111 */           ab02.setEzd001(jo.getString("ezd001"));
/* 112 */           ab02.setAae180_lower(Double.valueOf(jo.getDouble("aae180_lower")));
/* 113 */           ab02.setAae180_upper(Double.valueOf(jo.getDouble("aae180_upper")));
/* 114 */           ab02list.add(ab02);
/*     */         } 
/*     */       } 
/* 117 */       dto.setAb02List(ab02list);
/* 118 */       trans = sess.beginTransaction();
/* 119 */       Long aaz002 = (new PersonBatchInsureVS()).save(dto);
/* 120 */       doSuccess(request, "ok", aaz002);
/* 121 */       trans.commit();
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
/*     */     }
/* 137 */     catch (Exception e) {
/* 138 */       if (trans != null)
/* 139 */         trans.rollback(); 
/* 140 */       doError(request, e);
/*     */     } 
/* 142 */     return ajaxResponse(request, response);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\insuredmgmt\batchinsure\SaveAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
