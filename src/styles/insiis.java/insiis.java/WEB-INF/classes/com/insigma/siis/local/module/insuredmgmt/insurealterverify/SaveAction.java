/*     */ package WEB.com.insigma.siis.local.module.insuredmgmt.insurealterverify;
/*     */ 
/*     */ import com.insigma.odin.framework.ActionSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBTransaction;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.accountmanage.bs.AB02DTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ShuXingAlterBS;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.common.Tax.TaxParam;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insurealterverify.PensionInsuredDTO;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insurealterverify.PensionInsuredForm;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insurealterverify.PensionInsuredVS;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import javax.servlet.http.HttpServletRequest;
/*     */ import javax.servlet.http.HttpServletResponse;
/*     */ import net.sf.json.JSONArray;
/*     */ import net.sf.json.JSONObject;
/*     */ import org.apache.struts.action.ActionForm;
/*     */ import org.apache.struts.action.ActionForward;
/*     */ import org.apache.struts.action.ActionMapping;
/*     */ import org.hibernate.Query;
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
/*     */     try {
/*  43 */       PensionInsuredDTO vsdto = new PensionInsuredDTO();
/*  44 */       BeanUtil.copyFormBeanToDTO(actionForm, vsdto);
/*     */       
/*  46 */       List<AB02DTO> ab02list = new ArrayList<AB02DTO>();
/*  47 */       JSONArray jList2 = JSONArray.fromObject(((PensionInsuredForm)actionForm).getList2Data());
/*  48 */       for (int i = 0; i < jList2.size(); i++) {
/*  49 */         JSONObject jo = jList2.getJSONObject(i);
/*  50 */         boolean checked = jo.getBoolean("check");
/*  51 */         if (checked) {
/*  52 */           AB02DTO ab02 = new AB02DTO();
/*  53 */           ab02.setAab033(jo.getString("aab033"));
/*  54 */           ab02.setAae140(jo.getString("aae140"));
/*  55 */           ab02.setAaz289(jo.getString("aaz289"));
/*  56 */           ab02.setAaa027(jo.getString("aaa027"));
/*  57 */           ab02.setEac086(jo.getString("eac086"));
/*  58 */           ab02.setEzd001(jo.getString("ezd001"));
/*  59 */           ab02.setAic020(Double.valueOf(jo.getDouble("aic020")));
/*  60 */           ab02list.add(ab02);
/*     */         } 
/*     */       } 
/*  63 */       vsdto.setList2Data(ab02list);
/*     */       
/*  65 */       trans = sess.beginTransaction();
/*  66 */       Long aaz002 = (new PensionInsuredVS()).save(vsdto);
/*  67 */       doSuccess(request, "ok", aaz002);
/*  68 */       trans.commit();
/*     */       
/*  70 */       if (Long.valueOf(vsdto.getAaz001_1()).longValue() == 47206L) {
/*  71 */         ShuXingAlterBS sxbs = new ShuXingAlterBS();
/*  72 */         List<Long> aac001Lst = sxbs.checkAac001(aaz002);
/*  73 */         if (aac001Lst != null && !aac001Lst.isEmpty()) {
/*  74 */           for (int j = 0; j < aac001Lst.size(); j++) {
/*  75 */             Long aac001 = aac001Lst.get(j);
/*     */             
/*  77 */             String eac151 = null;
/*  78 */             trans = sess.beginTransaction();
/*  79 */             Query query = sess.createQuery(" from Ac01 where aac001=:aac001 ");
/*  80 */             query.setLong("aac001", aac001.longValue());
/*  81 */             List<Ac01> ac01lst = query.list();
/*  82 */             if (ac01lst != null && !ac01lst.isEmpty()) {
/*  83 */               eac151 = ((Ac01)ac01lst.get(0)).getAae135();
/*     */             } else {
/*  85 */               eac151 = HBUtil.getSequence("SQ_EAC151");
/*     */             } 
/*  87 */             sxbs.alertEac151(aac001, "EAC151", eac151);
/*  88 */             trans.commit();
/*     */             
/*  90 */             trans = sess.beginTransaction();
/*  91 */             (new TaxParam()).getUnitRegs(aac001, aaz002, "2");
/*  92 */             trans.commit();
/*     */           
/*     */           }
/*     */ 
/*     */         
/*     */         }
/*     */       }
/*     */     
/*     */     }
/* 101 */     catch (Exception e) {
/* 102 */       if (trans != null)
/* 103 */         trans.rollback(); 
/* 104 */       doError(request, e);
/*     */     } 
/* 106 */     return ajaxResponse(request, response);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\insuredmgmt\insurealterverify\SaveAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
