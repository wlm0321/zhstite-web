/*     */ package WEB.com.insigma.siis.local.module.insuredmgmt.insuresynthesize;
/*     */ 
/*     */ import com.insigma.odin.framework.ActionSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBTransaction;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.accountmanage.bs.AB02DTO;
/*     */ import com.insigma.siis.local.business.accountmanage.bs.AC01DTO;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insuresynthesize.InsureTakeLandForm;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insuresynthesize.InsureTakeLandVS;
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
/*  41 */     HBSession sess = HBUtil.getHBSession();
/*  42 */     HBTransaction trans = null;
/*     */     try {
/*  44 */       TakeLandDTO dto = new TakeLandDTO();
/*  45 */       BeanUtil.copyFormBeanToDTO(actionForm, dto);
/*  46 */       List<AC01DTO> ac01list = new ArrayList<AC01DTO>();
/*  47 */       JSONArray jList = JSONArray.fromObject(((InsureTakeLandForm)actionForm).getAc01Data());
/*  48 */       for (int i = 0; i < jList.size(); i++) {
/*  49 */         JSONObject jo = jList.getJSONObject(i);
/*  50 */         boolean checked = jo.getBoolean("check");
/*  51 */         if (checked) {
/*  52 */           AC01DTO ac01 = new AC01DTO();
/*  53 */           if (jo.containsKey("aac003"))
/*  54 */             ac01.setAac003(jo.getString("aac003")); 
/*  55 */           if (jo.containsKey("aae135"))
/*  56 */             ac01.setAae135(jo.getString("aae135")); 
/*  57 */           if (jo.containsKey("aac007"))
/*  58 */             ac01.setAac007(Long.valueOf(jo.getString("aac007"))); 
/*  59 */           if (jo.containsKey("aac013"))
/*  60 */             ac01.setAac013(jo.getString("aac013")); 
/*  61 */           if (jo.containsKey("aab301"))
/*  62 */             ac01.setAab301(jo.getString("aab301")); 
/*  63 */           if (jo.containsKey("eab009"))
/*  64 */             ac01.setEab009(jo.getString("eab009")); 
/*  65 */           if (jo.containsKey("eab030"))
/*  66 */             ac01.setEab030(jo.getString("eab030")); 
/*  67 */           if (jo.containsKey("aac009"))
/*  68 */             ac01.setAac009(jo.getString("aac009")); 
/*  69 */           if (jo.containsKey("eac101"))
/*  70 */             ac01.setEac101(jo.getString("eac101")); 
/*  71 */           if (jo.containsKey("aae006"))
/*  72 */             ac01.setAae006(jo.getString("aae006")); 
/*  73 */           if (jo.containsKey("eaa082"))
/*  74 */             ac01.setEaa082(Long.valueOf(jo.getLong("eaa082"))); 
/*  75 */           if (jo.containsKey("eaa083"))
/*  76 */             ac01.setEaa083(Long.valueOf(jo.getLong("eaa083"))); 
/*  77 */           ac01list.add(ac01);
/*     */         } 
/*     */       } 
/*     */       
/*  81 */       dto.setAc01List(ac01list);
/*  82 */       List<AB02DTO> ab02list = new ArrayList<AB02DTO>();
/*  83 */       JSONArray jList2 = JSONArray.fromObject(((InsureTakeLandForm)actionForm).getList2Data());
/*  84 */       for (int j = 0; j < jList2.size(); j++) {
/*  85 */         boolean checked; JSONObject jo = jList2.getJSONObject(j);
/*     */         
/*  87 */         if (jo.containsKey("check")) {
/*  88 */           checked = jo.getBoolean("check");
/*     */         } else {
/*  90 */           checked = false;
/*     */         } 
/*  92 */         if (checked) {
/*  93 */           AB02DTO ab02 = new AB02DTO();
/*  94 */           if (jo.containsKey("flag1"))
/*  95 */             ab02.setFlag1(jo.getInt("flag1")); 
/*  96 */           if (jo.containsKey("aab033"))
/*  97 */             ab02.setAab033(jo.getString("aab033")); 
/*  98 */           if (jo.containsKey("aae140"))
/*  99 */             ab02.setAae140(jo.getString("aae140")); 
/* 100 */           if (jo.containsKey("aaz289"))
/* 101 */             ab02.setAaz289(jo.getString("aaz289")); 
/* 102 */           if (jo.containsKey("aaa027"))
/* 103 */             ab02.setAaa027(jo.getString("aaa027")); 
/* 104 */           if (jo.containsKey("eac086"))
/* 105 */             ab02.setEac086(jo.getString("eac086")); 
/* 106 */           if (jo.containsKey("ezd001"))
/* 107 */             ab02.setEzd001(jo.getString("ezd001")); 
/* 108 */           if (jo.containsKey("aac013"))
/* 109 */             ab02.setAac013(jo.getString("aac013")); 
/* 110 */           if (jo.containsKey("aae180_lower"))
/* 111 */             ab02.setAae180_lower(Double.valueOf(jo.getDouble("aae180_lower"))); 
/* 112 */           if (jo.containsKey("aae180_upper"))
/* 113 */             ab02.setAae180_upper(Double.valueOf(jo.getDouble("aae180_upper"))); 
/* 114 */           ab02list.add(ab02);
/*     */         } 
/*     */       } 
/* 117 */       dto.setAb02List(ab02list);
/*     */       
/* 119 */       List<AB02DTO> list3Lst = new ArrayList<AB02DTO>();
/* 120 */       JSONArray jList3 = JSONArray.fromObject((
/*     */           
/* 122 */           (InsureTakeLandForm)actionForm).getList3Data());
/* 123 */       for (int k = 0; k < jList3.size(); k++) {
/* 124 */         boolean checked; JSONObject jo = jList3.getJSONObject(k);
/*     */         
/* 126 */         if (jo.containsKey("check")) {
/* 127 */           checked = jo.getBoolean("check");
/*     */         } else {
/* 129 */           checked = false;
/*     */         } 
/* 131 */         if (checked) {
/* 132 */           AB02DTO ab02 = new AB02DTO();
/* 133 */           if (jo.containsKey("flag1"))
/* 134 */             ab02.setFlag1(jo.getInt("flag1")); 
/* 135 */           if (jo.containsKey("aab033"))
/* 136 */             ab02.setAab033(jo.getString("aab033")); 
/* 137 */           if (jo.containsKey("aae140"))
/* 138 */             ab02.setAae140(jo.getString("aae140")); 
/* 139 */           if (jo.containsKey("aaz289"))
/* 140 */             ab02.setAaz289(jo.getString("aaz289")); 
/* 141 */           if (jo.containsKey("aaa027"))
/* 142 */             ab02.setAaa027(jo.getString("aaa027")); 
/* 143 */           if (jo.containsKey("eac086"))
/* 144 */             ab02.setEac086(jo.getString("eac086")); 
/* 145 */           if (jo.containsKey("ezd001"))
/* 146 */             ab02.setEzd001(jo.getString("ezd001")); 
/* 147 */           if (jo.containsKey("aac013"))
/* 148 */             ab02.setAac013(jo.getString("aac013")); 
/* 149 */           if (jo.containsKey("aic020"))
/* 150 */             ab02.setAic020(Double.valueOf(jo.getDouble("aic020"))); 
/* 151 */           list3Lst.add(ab02);
/*     */         } 
/*     */       } 
/* 154 */       dto.setList3List(list3Lst);
/*     */ 
/*     */       
/* 157 */       trans = sess.beginTransaction();
/* 158 */       doSuccess(request, "ok", (new InsureTakeLandVS()).save(dto));
/* 159 */       trans.commit();
/* 160 */     } catch (Exception e) {
/* 161 */       if (trans != null)
/* 162 */         trans.rollback(); 
/* 163 */       doError(request, e);
/*     */     } 
/* 165 */     return ajaxResponse(request, response);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\insuredmgmt\insuresynthesize\SaveAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
