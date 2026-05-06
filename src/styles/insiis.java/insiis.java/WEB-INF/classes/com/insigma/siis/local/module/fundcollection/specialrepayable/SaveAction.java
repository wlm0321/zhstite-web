/*     */ package WEB.com.insigma.siis.local.module.fundcollection.specialrepayable;
/*     */ 
/*     */ import com.insigma.odin.framework.ActionSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBTransaction;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.SpecialrepayableDTO;
/*     */ import com.insigma.siis.local.module.fundcollection.specialrepayable.SpecialrepayableForm;
/*     */ import com.insigma.siis.local.module.fundcollection.specialrepayable.SpecialrepayableVS;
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
/*     */ public class SaveAction
/*     */   extends ActionSupport
/*     */ {
/*     */   public ActionForward save(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/*  29 */     HBSession sess = HBUtil.getHBSession();
/*  30 */     HBTransaction trans = null;
/*     */     try {
/*  32 */       SpecialrepayableForm form = (SpecialrepayableForm)actionForm;
/*  33 */       SpecialrepayableDTO dto = new SpecialrepayableDTO();
/*  34 */       BeanUtil.copyFormBeanToDTO((ActionForm)form, dto);
/*  35 */       JSONArray jList = JSONArray.fromObject(form.getGrid1Data());
/*  36 */       StringBuffer sb = new StringBuffer();
/*  37 */       sb.append("[");
/*  38 */       for (int i = 0; i < jList.size(); i++) {
/*  39 */         JSONObject jObj = jList.getJSONObject(i);
/*  40 */         boolean checked = jObj.getBoolean("check");
/*  41 */         if (checked) {
/*  42 */           Long eac003 = null;
/*  43 */           String flag = jObj.getString("flag");
/*  44 */           if (flag.equalsIgnoreCase("out")) {
/*  45 */             eac003 = Long.valueOf(0L);
/*     */           } else {
/*  47 */             eac003 = Long.valueOf(jObj.getLong("eac003"));
/*     */           } 
/*  49 */           String aae140 = jObj.getString("aae140");
/*  50 */           String aab033 = form.getAab033();
/*  51 */           String ezd001 = jObj.getString("ezd001");
/*  52 */           Long aae003 = Long.valueOf(jObj.getLong("aae003"));
/*  53 */           Long aaz157 = Long.valueOf(jObj.getLong("aaz157"));
/*  54 */           Long aaz159 = Long.valueOf(jObj.getLong("aaz159"));
/*  55 */           Long aaz289 = Long.valueOf(jObj.getLong("aaz289"));
/*  56 */           double aic020 = jObj.getDouble("aic020");
/*  57 */           double aae020 = jObj.getDouble("aae020");
/*  58 */           double aae021 = jObj.getDouble("aae021");
/*  59 */           double aae022 = jObj.getDouble("aae022");
/*  60 */           double aae023 = jObj.getDouble("aae023");
/*  61 */           double aae024 = jObj.getDouble("aae024");
/*  62 */           double aae025 = jObj.getDouble("aae025");
/*  63 */           double aae026 = jObj.getDouble("aae026");
/*  64 */           double aae027 = jObj.getDouble("aae027");
/*  65 */           double aae028 = jObj.getDouble("aae028");
/*  66 */           double aae029 = jObj.getDouble("aae029");
/*  67 */           dto.setAac001(form.getAac001());
/*  68 */           dto.setEaa035(form.getEaa035());
/*  69 */           dto.setEaz133(form.getEaz133());
/*  70 */           dto.setEaz137(form.getEaz137());
/*  71 */           dto.setAab033(aab033);
/*  72 */           dto.setEac003(eac003);
/*  73 */           dto.setAae003(aae003);
/*  74 */           dto.setEzd001(ezd001);
/*  75 */           dto.setAae140(aae140);
/*  76 */           dto.setAic020(Double.valueOf(aic020));
/*  77 */           dto.setAae020(Double.valueOf(aae020));
/*  78 */           dto.setAae021(Double.valueOf(aae021));
/*  79 */           dto.setAae022(Double.valueOf(aae022));
/*  80 */           dto.setAae023(Double.valueOf(aae023));
/*  81 */           dto.setAae024(Double.valueOf(aae024));
/*  82 */           dto.setAae025(Double.valueOf(aae025));
/*  83 */           dto.setAae026(Double.valueOf(aae026));
/*  84 */           dto.setAae027(Double.valueOf(aae027));
/*  85 */           dto.setAae028(Double.valueOf(aae028));
/*  86 */           dto.setAae029(Double.valueOf(aae029));
/*  87 */           dto.setAaz157(aaz157);
/*  88 */           dto.setAaz159(aaz159);
/*  89 */           dto.setAaz289(aaz289);
/*  90 */           JSONObject jsonin = JSONObject.fromObject(dto);
/*  91 */           sb.append(jsonin.toString());
/*  92 */           sb.append(",");
/*     */         } 
/*     */       } 
/*  95 */       sb.deleteCharAt(sb.length() - 1);
/*  96 */       sb.append("]");
/*  97 */       trans = sess.beginTransaction();
/*  98 */       SpecialrepayableVS vs = new SpecialrepayableVS();
/*  99 */       vs.setSpecialrepayableDTO(dto);
/*     */       
/* 101 */       doSuccess(request, "ok", vs.save(sb));
/* 102 */       trans.commit();
/* 103 */     } catch (Exception e) {
/* 104 */       if (trans != null)
/* 105 */         trans.rollback(); 
/* 106 */       doError(request, e);
/*     */     } 
/* 108 */     return ajaxResponse(request, response);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\fundcollection\specialrepayable\SaveAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
