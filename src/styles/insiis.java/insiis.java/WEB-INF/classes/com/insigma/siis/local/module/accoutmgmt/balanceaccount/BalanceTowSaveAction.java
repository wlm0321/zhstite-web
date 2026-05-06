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
/*    */ import com.insigma.siis.local.module.accoutmgmt.balanceaccount.BalanceAccountVS;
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
/*    */ public class BalanceTowSaveAction
/*    */   extends ActionSupport
/*    */ {
/*    */   public ActionForward balanceTowSave(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/* 34 */     HBSession sess = HBUtil.getHBSession();
/* 35 */     HBTransaction trans = null;
/* 36 */     BalanceAccountBS bs = new BalanceAccountBS();
/* 37 */     Long aae002 = Long.valueOf(0L);
/*    */     
/*    */     try {
/* 40 */       BalanceAccountDTO dto = new BalanceAccountDTO();
/* 41 */       BeanUtil.copyFormBeanToDTO(actionForm, dto);
/* 42 */       aae002 = Long.valueOf(dto.getAae002());
/* 43 */       if (dto.getAaz001_1().longValue() == 0L) {
/*    */         
/* 45 */         Connection connection = null;
/* 46 */         PreparedStatement statementinsert = null;
/* 47 */         String insertSql = "Alter Table ac43 Disable All triggers";
/* 48 */         CommonQueryBS common = new CommonQueryBS();
/*    */         try {
/* 50 */           connection = sess.connection();
/* 51 */           connection.setAutoCommit(false);
/* 52 */           statementinsert = common.getPreparedStatement(connection, insertSql);
/* 53 */           statementinsert.addBatch();
/* 54 */           sess.flush();
/* 55 */           statementinsert.executeBatch();
/* 56 */         } catch (SQLException e) {
/* 57 */           common.isColse();
/* 58 */           throw new AppException("", e);
/*    */         } finally {
/* 60 */           common.isColse();
/*    */         } 
/*    */         
/* 63 */         bs.updateEa04("1", aae002);
/* 64 */         trans = sess.beginTransaction();
/* 65 */         (new BalanceAccountVS()).balanceTowSave(dto);
/* 66 */         doSuccess(request, "ok", null);
/* 67 */         trans.commit();
/*    */ 
/*    */         
/* 70 */         bs.TYSQL();
/* 71 */         bs.updateEa04("0", aae002);
/*    */       } else {
/* 73 */         trans = sess.beginTransaction();
/* 74 */         (new BalanceAccountVS()).balanceTowSave(dto);
/* 75 */         doSuccess(request, "ok", null);
/* 76 */         trans.commit();
/*    */ 
/*    */       
/*    */       }
/*    */ 
/*    */     
/*    */     }
/* 83 */     catch (Exception e) {
/*    */ 
/*    */       
/* 86 */       bs.TYSQL();
/* 87 */       bs.updateEa04("0", aae002);
/*    */       
/* 89 */       if (trans != null)
/* 90 */         trans.rollback(); 
/* 91 */       doError(request, e);
/*    */     } 
/* 93 */     return ajaxResponse(request, response);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\accoutmgmt\balanceaccount\BalanceTowSaveAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
