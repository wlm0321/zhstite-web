/*     */ package WEB.com.insigma.siis.local.module.landlessmgmt.landlessinsurereg;
/*     */ 
/*     */ import com.insigma.odin.framework.ActionSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBTransaction;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.accountmanage.bs.AB02DTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.BatchInsureAndTerminateDTO;
/*     */ import com.insigma.siis.local.module.landlessmgmt.landlessinsurereg.InsureTakeLandDTO;
/*     */ import com.insigma.siis.local.module.landlessmgmt.landlessinsurereg.LandlessInsureForm;
/*     */ import com.insigma.siis.local.module.landlessmgmt.landlessinsurereg.LandlessInsureVS;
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
/*     */ public class SaveAction
/*     */   extends ActionSupport
/*     */ {
/*     */   public ActionForward save(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/*  40 */     HBSession sess = HBUtil.getHBSession();
/*  41 */     HBTransaction trans = null;
/*     */     
/*     */     try {
/*  44 */       InsureTakeLandDTO dto = new InsureTakeLandDTO();
/*  45 */       BeanUtil.copyFormBeanToDTO(actionForm, dto);
/*  46 */       List<AB02DTO> ab02Lst = new ArrayList<AB02DTO>();
/*  47 */       JSONArray jList1 = JSONArray.fromObject(((LandlessInsureForm)actionForm).getList1Data());
/*  48 */       for (int i = 0; i < jList1.size(); i++) {
/*  49 */         JSONObject jo = jList1.getJSONObject(i);
/*  50 */         if (jo.getBoolean("check")) {
/*  51 */           AB02DTO ab02 = new AB02DTO();
/*  52 */           if (jo.containsKey("aab033"))
/*  53 */             ab02.setAab033(jo.getString("aab033")); 
/*  54 */           if (jo.containsKey("aae140"))
/*  55 */             ab02.setAae140(jo.getString("aae140")); 
/*  56 */           if (jo.containsKey("aaz289"))
/*  57 */             ab02.setAaz289(jo.getString("aaz289")); 
/*  58 */           if (jo.containsKey("aaa027"))
/*  59 */             ab02.setAaa027(jo.getString("aaa027")); 
/*  60 */           if (jo.containsKey("eac086"))
/*  61 */             ab02.setEac086(jo.getString("eac086")); 
/*  62 */           if (jo.containsKey("ezd001"))
/*  63 */             ab02.setEzd001(jo.getString("ezd001")); 
/*  64 */           if (jo.containsKey("aae180_lower"))
/*  65 */             ab02.setAae180_lower(Double.valueOf(jo.getDouble("aae180_lower"))); 
/*  66 */           if (jo.containsKey("aae180_upper"))
/*  67 */             ab02.setAae180_upper(Double.valueOf(jo.getDouble("aae180_upper"))); 
/*  68 */           ab02Lst.add(ab02);
/*     */         } 
/*     */       } 
/*  71 */       dto.setList1Data(ab02Lst);
/*     */       
/*  73 */       List<BatchInsureAndTerminateDTO> list2Lst = new ArrayList<BatchInsureAndTerminateDTO>();
/*  74 */       JSONArray jList2 = JSONArray.fromObject(((LandlessInsureForm)actionForm).getList2Data());
/*  75 */       for (int j = 0; j < jList2.size(); j++) {
/*  76 */         JSONObject jo = jList2.getJSONObject(j);
/*  77 */         if (jo.getBoolean("check")) {
/*  78 */           BatchInsureAndTerminateDTO ab02 = new BatchInsureAndTerminateDTO();
/*  79 */           if (jo.containsKey("aac001"))
/*  80 */             ab02.setAac001(Long.valueOf(jo.getLong("aac001"))); 
/*  81 */           if (jo.containsKey("aac003"))
/*  82 */             ab02.setAac003(jo.getString("aac003")); 
/*  83 */           if (jo.containsKey("aae135"))
/*  84 */             ab02.setAae135(jo.getString("aae135")); 
/*  85 */           if (jo.containsKey("aab301"))
/*  86 */             ab02.setAab301(jo.getString("aab301")); 
/*  87 */           if (jo.containsKey("eab009"))
/*  88 */             ab02.setEab009(jo.getString("eab009")); 
/*  89 */           if (jo.containsKey("eab030"))
/*  90 */             ab02.setEab030(jo.getString("eab030")); 
/*  91 */           if (jo.containsKey("eaa082"))
/*  92 */             ab02.setEaa082(Long.valueOf(jo.getLong("eaa082"))); 
/*  93 */           if (jo.containsKey("eaa083"))
/*  94 */             ab02.setEaa083(Long.valueOf(jo.getLong("eaa083"))); 
/*  95 */           if (jo.containsKey("aac009"))
/*  96 */             ab02.setAac009(jo.getString("aac009")); 
/*  97 */           if (jo.containsKey("eac101")) {
/*  98 */             ab02.setEac101(jo.getString("eac101"));
/*     */           }
/* 100 */           list2Lst.add(ab02);
/*     */         } 
/*     */       } 
/* 103 */       dto.setList2Data(list2Lst);
/*     */       
/* 105 */       List<BatchInsureAndTerminateDTO> list3Lst = new ArrayList<BatchInsureAndTerminateDTO>();
/* 106 */       JSONArray jList3 = JSONArray.fromObject(((LandlessInsureForm)actionForm).getList3Data());
/* 107 */       for (int k = 0; k < jList3.size(); k++) {
/* 108 */         JSONObject jo = jList3.getJSONObject(k);
/* 109 */         if (jo.getBoolean("check")) {
/* 110 */           BatchInsureAndTerminateDTO ab02 = new BatchInsureAndTerminateDTO();
/* 111 */           if (jo.containsKey("aac001"))
/* 112 */             ab02.setAac001(Long.valueOf(jo.getLong("aac001"))); 
/* 113 */           if (jo.containsKey("aac003"))
/* 114 */             ab02.setAac003(jo.getString("aac003")); 
/* 115 */           if (jo.containsKey("aae135"))
/* 116 */             ab02.setAae135(jo.getString("aae135")); 
/* 117 */           if (jo.containsKey("aac004"))
/* 118 */             ab02.setAac004(jo.getString("aac004")); 
/* 119 */           if (jo.containsKey("aae030"))
/* 120 */             ab02.setAae030(jo.getString("aae030")); 
/* 121 */           if (jo.containsKey("aae031"))
/* 122 */             ab02.setAae031(jo.getString("aae031")); 
/* 123 */           if (jo.containsKey("eic022"))
/* 124 */             ab02.setEic022(Long.valueOf(jo.getLong("eic022"))); 
/* 125 */           if (jo.containsKey("eic019"))
/* 126 */             ab02.setEic019(jo.getString("eic019")); 
/* 127 */           if (jo.containsKey("eab009"))
/* 128 */             ab02.setEab009(jo.getString("eab009")); 
/* 129 */           if (jo.containsKey("aae006"))
/* 130 */             ab02.setAae006(jo.getString("aae006")); 
/* 131 */           if (jo.containsKey("aae007"))
/* 132 */             ab02.setAae007(jo.getString("aae007")); 
/* 133 */           if (jo.containsKey("aae005"))
/* 134 */             ab02.setAae005(jo.getString("aae005")); 
/* 135 */           if (jo.containsKey("aab001"))
/* 136 */             ab02.setAab001(jo.getString("aab001")); 
/* 137 */           if (jo.containsKey("jfje")) {
/* 138 */             ab02.setJfje(Double.valueOf(jo.getDouble("jfje")));
/*     */           } else {
/* 140 */             ab02.setJfje(Double.valueOf(0.0D));
/*     */           } 
/* 142 */           if (jo.containsKey("jfsj"))
/* 143 */             ab02.setJfsj(jo.getString("jfsj")); 
/* 144 */           if (jo.containsKey("aic162"))
/* 145 */             ab02.setAic162(jo.getString("aic162")); 
/* 146 */           if (jo.containsKey("ffje")) {
/* 147 */             ab02.setFfje(Double.valueOf(jo.getDouble("ffje")));
/*     */           } else {
/* 149 */             ab02.setFfje(Double.valueOf(0.0D));
/*     */           } 
/* 151 */           if (jo.containsKey("eac063")) {
/* 152 */             ab02.setEac063(Double.valueOf(jo.getDouble("eac063")));
/*     */           } else {
/* 154 */             ab02.setEac063(Double.valueOf(0.0D));
/*     */           } 
/* 156 */           if (jo.containsKey("aae008"))
/* 157 */             ab02.setAae008(jo.getString("aae008")); 
/* 158 */           if (jo.containsKey("aae010")) {
/* 159 */             ab02.setAae010(jo.getString("aae010"));
/*     */           }
/* 161 */           list3Lst.add(ab02);
/*     */         } 
/*     */       } 
/* 164 */       dto.setList3Data(list3Lst);
/* 165 */       trans = sess.beginTransaction();
/* 166 */       doSuccess(request, "ok", (new LandlessInsureVS()).save(dto));
/* 167 */       trans.commit();
/* 168 */     } catch (Exception e) {
/* 169 */       if (trans != null)
/* 170 */         trans.rollback(); 
/* 171 */       doError(request, e);
/*     */     } 
/* 173 */     return ajaxResponse(request, response);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\landlessmgmt\landlessinsurereg\SaveAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
