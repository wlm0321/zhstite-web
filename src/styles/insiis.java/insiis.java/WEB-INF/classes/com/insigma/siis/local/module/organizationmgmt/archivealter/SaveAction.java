/*    */ package WEB.com.insigma.siis.local.module.organizationmgmt.archivealter;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBTransaction;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.odin.framework.util.BeanUtil;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.FindOrgInfoRtnDTO;
/*    */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*    */ import com.insigma.siis.local.common.Tax.TaxService;
/*    */ import com.insigma.siis.local.module.organizationmgmt.archivealter.TestVS;
/*    */ import java.util.HashMap;
/*    */ import java.util.Iterator;
/*    */ import java.util.Vector;
/*    */ import javax.servlet.http.HttpServletRequest;
/*    */ import javax.servlet.http.HttpServletResponse;
/*    */ import org.apache.struts.action.ActionForm;
/*    */ import org.apache.struts.action.ActionForward;
/*    */ import org.apache.struts.action.ActionMapping;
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
/* 43 */     int i = 0;
/*    */     
/*    */     try {
/* 46 */       FindOrgInfoRtnDTO dto = new FindOrgInfoRtnDTO();
/* 47 */       BeanUtil.copyFormBeanToDTO(actionForm, dto);
/* 48 */       HBSession session = HBUtil.getHBSession();
/* 49 */       CommonQueryBS query = new CommonQueryBS();
/* 50 */       StringBuffer buffer = new StringBuffer();
/* 51 */       buffer.append("select a.aaz001 from ab01 a where a.aab030 in (select distinct eac151 from gg )");
/* 52 */       query.setConnection(session.connection());
/* 53 */       query.setQuerySQL(buffer.toString());
/* 54 */       Vector<?> vector = query.query();
/* 55 */       Iterator<?> iterator = vector.iterator();
/* 56 */       if (iterator.hasNext()) {
/* 57 */         while (iterator.hasNext()) {
/* 58 */           i++;
/* 59 */           trans = sess.beginTransaction();
/* 60 */           HashMap tmp = (HashMap)iterator.next();
/* 61 */           Long aaz001 = Long.valueOf(tmp.get("aaz001").toString());
/* 62 */           dto.setAaz001(aaz001);
/* 63 */           String s = (new TestVS()).save(dto);
/* 64 */           trans.commit();
/* 65 */           TaxService tax = new TaxService();
/* 66 */           String x = tax.request(s);
/* 67 */           System.out.println("绗? + i + "鏉? + x);
/*    */ 
/*    */         
/*    */         }
/*    */ 
/*    */ 
/*    */       
/*    */       }
/*    */     
/*    */     }
/* 77 */     catch (Exception e) {
/* 78 */       if (trans != null)
/* 79 */         trans.rollback(); 
/* 80 */       doError(request, e);
/*    */     } 
/* 82 */     return ajaxResponse(request, response);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\organizationmgmt\archivealter\SaveAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
