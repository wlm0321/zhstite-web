/*    */ package WEB.com.insigma.siis.local.module.insuredmgmt.insureregverify;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBTransaction;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.odin.framework.util.BeanUtil;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ShuXingAlterBS;
/*    */ import com.insigma.siis.local.business.common.entity.Ac01;
/*    */ import com.insigma.siis.local.module.insuredmgmt.insurereg.AddRegVSDTO;
/*    */ import com.insigma.siis.local.module.insuredmgmt.insureregverify.AddRegTownVS;
/*    */ import java.util.List;
/*    */ import javax.servlet.http.HttpServletRequest;
/*    */ import javax.servlet.http.HttpServletResponse;
/*    */ import org.apache.struts.action.ActionForm;
/*    */ import org.apache.struts.action.ActionForward;
/*    */ import org.apache.struts.action.ActionMapping;
/*    */ import org.hibernate.Query;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class SaveAction
/*    */   extends ActionSupport
/*    */ {
/*    */   public ActionForward save(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/* 41 */     HBSession sess = HBUtil.getHBSession();
/* 42 */     HBTransaction trans = null;
/*    */     try {
/* 44 */       AddRegVSDTO vsdto = new AddRegVSDTO();
/* 45 */       BeanUtil.copyFormBeanToDTO(actionForm, vsdto);
/* 46 */       trans = sess.beginTransaction();
/* 47 */       AddRegTownVS bs = new AddRegTownVS();
/* 48 */       Long aaz002 = bs.save(vsdto);
/* 49 */       doSuccess(request, "ok", bs.getSum());
/* 50 */       trans.commit();
/*    */       
/* 52 */       ShuXingAlterBS sxbs = new ShuXingAlterBS();
/* 53 */       List<Long> aac001Lst = sxbs.checkAac001(aaz002);
/* 54 */       if (aac001Lst != null && !aac001Lst.isEmpty()) {
/* 55 */         for (int i = 0; i < aac001Lst.size(); i++) {
/* 56 */           Long aac001 = aac001Lst.get(i);
/*    */           
/* 58 */           String eac151 = null;
/* 59 */           trans = sess.beginTransaction();
/* 60 */           Query query = sess.createQuery(" from Ac01 where aac001=:aac001 ");
/* 61 */           query.setLong("aac001", aac001.longValue());
/* 62 */           List<Ac01> ac01lst = query.list();
/* 63 */           if (ac01lst != null && !ac01lst.isEmpty()) {
/* 64 */             eac151 = ((Ac01)ac01lst.get(0)).getAae135();
/*    */           } else {
/* 66 */             eac151 = HBUtil.getSequence("SQ_EAC151");
/*    */           } 
/* 68 */           sxbs.alertEac151(aac001, "EAC151", eac151);
/* 69 */           trans.commit();
/*    */ 
/*    */ 
/*    */         
/*    */         }
/*    */ 
/*    */ 
/*    */       
/*    */       }
/*    */ 
/*    */     
/*    */     }
/* 81 */     catch (Exception e) {
/* 82 */       if (trans != null) {
/*    */         try {
/* 84 */           trans.rollback();
/* 85 */         } catch (Exception ex) {
/* 86 */           trans = null;
/*    */         } 
/*    */       }
/*    */       
/* 90 */       doError(request, e);
/*    */     } 
/* 92 */     return ajaxResponse(request, response);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\insuredmgmt\insureregverify\SaveAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
