/*    */ package WEB.com.insigma.siis.local.module.accoutmgmt.balanceaccount;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBTransaction;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.odin.framework.util.BeanUtil;
/*    */ import com.insigma.siis.local.business.accountmanage.bs.BalanceAccountBS;
/*    */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*    */ import com.insigma.siis.local.module.accoutmgmt.balanceaccount.BalanceAccountDTO;
/*    */ import com.insigma.siis.local.module.accoutmgmt.balanceaccount.BalanceAccountylVS;
/*    */ import java.sql.Connection;
/*    */ import java.sql.PreparedStatement;
/*    */ import java.sql.SQLException;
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
/*    */ public class BalanceTowSaveylAction
/*    */   extends ActionSupport
/*    */ {
/*    */   public ActionForward balanceTowSaveyl(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/* 36 */     HBSession sess = HBUtil.getHBSession();
/* 37 */     HBTransaction trans = null;
/* 38 */     BalanceAccountBS bs = new BalanceAccountBS();
/* 39 */     Long aae002 = Long.valueOf(0L);
/*    */     
/*    */     try {
/* 42 */       BalanceAccountDTO dto = new BalanceAccountDTO();
/* 43 */       BeanUtil.copyFormBeanToDTO(actionForm, dto);
/* 44 */       aae002 = Long.valueOf(dto.getAae002());
/* 45 */       if (dto.getAaz001_1().longValue() == 0L) {
/*    */         
/* 47 */         Connection connection = null;
/* 48 */         PreparedStatement statementinsert = null;
/* 49 */         String insertSql = "Alter Table ac43 Disable All triggers";
/* 50 */         CommonQueryBS common = new CommonQueryBS();
/*    */         try {
/* 52 */           connection = sess.connection();
/* 53 */           connection.setAutoCommit(false);
/* 54 */           statementinsert = common.getPreparedStatement(connection, insertSql);
/* 55 */           statementinsert.addBatch();
/* 56 */           sess.flush();
/* 57 */           statementinsert.executeBatch();
/* 58 */         } catch (SQLException e) {
/* 59 */           common.isColse();
/* 60 */           throw new AppException("", e);
/*    */         } finally {
/* 62 */           common.isColse();
/*    */         } 
/*    */         
/* 65 */         bs.updateEa04("1", aae002);
/* 66 */         trans = sess.beginTransaction();
/* 67 */         (new BalanceAccountylVS()).balanceTowSaveyl(dto);
/* 68 */         doSuccess(request, "ok", null);
/* 69 */         trans.commit();
/*    */ 
/*    */         
/* 72 */         bs.TYSQL();
/* 73 */         bs.updateEa04("0", aae002);
/*    */       } else {
/* 75 */         trans = sess.beginTransaction();
/* 76 */         (new BalanceAccountylVS()).balanceTowSaveyl(dto);
/* 77 */         doSuccess(request, "ok", null);
/* 78 */         trans.commit();
/*    */ 
/*    */       
/*    */       }
/*    */ 
/*    */     
/*    */     }
/* 85 */     catch (Exception e) {
/*    */ 
/*    */       
/* 88 */       bs.TYSQL();
/* 89 */       bs.updateEa04("0", aae002);
/*    */       
/* 91 */       if (trans != null)
/* 92 */         trans.rollback(); 
/* 93 */       doError(request, e);
/*    */     } 
/* 95 */     return ajaxResponse(request, response);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\accoutmgmt\balanceaccount\BalanceTowSaveylAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
