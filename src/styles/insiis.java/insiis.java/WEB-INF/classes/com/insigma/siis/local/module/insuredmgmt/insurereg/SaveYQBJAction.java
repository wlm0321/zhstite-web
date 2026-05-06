/*     */ package WEB.com.insigma.siis.local.module.insuredmgmt.insurereg;
/*     */ 
/*     */ import com.insigma.odin.framework.ActionSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBTransaction;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ShuXingAlterBS;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insurereg.AddRegReturnDTO;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insurereg.AddRegVSDTO;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insurereg.AddRegYQBJVS;
/*     */ import java.util.List;
/*     */ import javax.servlet.http.HttpServletRequest;
/*     */ import javax.servlet.http.HttpServletResponse;
/*     */ import org.apache.struts.action.ActionForm;
/*     */ import org.apache.struts.action.ActionForward;
/*     */ import org.apache.struts.action.ActionMapping;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class SaveYQBJAction
/*     */   extends ActionSupport
/*     */ {
/*     */   public ActionForward saveYQBJ(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/*  28 */     HBSession sess = HBUtil.getHBSession();
/*  29 */     HBTransaction trans = null;
/*     */     try {
/*  31 */       AddRegVSDTO vsdto = new AddRegVSDTO();
/*  32 */       BeanUtil.copyFormBeanToDTO(actionForm, vsdto);
/*  33 */       trans = sess.beginTransaction();
/*     */       
/*  35 */       AddRegYQBJVS bs = new AddRegYQBJVS();
/*  36 */       Long aaz002 = bs.saveYQBJ(vsdto);
/*  37 */       AddRegReturnDTO addregdto = new AddRegReturnDTO();
/*  38 */       addregdto.setAaz002(aaz002);
/*  39 */       addregdto.setSum(bs.getSum());
/*  40 */       doSuccess(request, "ok", addregdto);
/*  41 */       trans.commit();
/*     */ 
/*     */       
/*  44 */       ShuXingAlterBS sxbs = new ShuXingAlterBS();
/*  45 */       List<Long> aac001Lst = sxbs.checkAac001(aaz002);
/*  46 */       if (aac001Lst != null && !aac001Lst.isEmpty()) {
/*  47 */         for (int i = 0; i < aac001Lst.size(); i++) {
/*  48 */           Long aac001 = aac001Lst.get(i);
/*     */           
/*  50 */           String eac151 = null;
/*  51 */           trans = sess.beginTransaction();
/*  52 */           Query query = sess.createQuery(" from Ac01 where aac001=:aac001 ");
/*  53 */           query.setLong("aac001", aac001.longValue());
/*  54 */           List<Ac01> ac01lst = query.list();
/*  55 */           if (ac01lst != null && !ac01lst.isEmpty()) {
/*  56 */             eac151 = ((Ac01)ac01lst.get(0)).getAae135();
/*     */           } else {
/*  58 */             eac151 = HBUtil.getSequence("SQ_EAC151");
/*     */           } 
/*  60 */           sxbs.alertEac151(aac001, "EAC151", eac151);
/*  61 */           trans.commit();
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
/*     */         }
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
/*     */       }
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
/* 109 */     catch (Exception e) {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 119 */       if (trans != null)
/* 120 */         trans.rollback(); 
/* 121 */       doError(request, e);
/*     */     } 
/* 123 */     return ajaxResponse(request, response);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\insuredmgmt\insurereg\SaveYQBJAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
