/*    */ package WEB.com.insigma.siis.local.module.accoutmgmt.balanceaccount;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.accountmanage.bs.BalanceAccountBS;
/*    */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*    */ import com.insigma.siis.local.module.accoutmgmt.balanceaccount.BalanceAccountVS;
/*    */ import java.sql.Connection;
/*    */ import java.sql.PreparedStatement;
/*    */ import java.sql.SQLException;
/*    */ import javax.servlet.http.HttpServletRequest;
/*    */ import javax.servlet.http.HttpServletResponse;
/*    */ import net.sf.json.JSONObject;
/*    */ import net.sf.json.JSONSerializer;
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
/*    */ public class BalanSaveAction
/*    */   extends ActionSupport
/*    */ {
/*    */   public ActionForward balanSave(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/* 35 */     HBSession sess = HBUtil.getHBSession();
/* 36 */     BalanceAccountBS bs = new BalanceAccountBS();
/* 37 */     Long aae002 = Long.valueOf(0L);
/*    */     try {
/* 39 */       String jsonstr = request.getParameter("_ODA_TRANSMIT_OBJECT");
/* 40 */       JSONObject jsonObject = (JSONObject)JSONSerializer.toJSON(jsonstr);
/* 41 */       Long aaz001 = new Long(jsonObject.getLong("aaz001"));
/* 42 */       aae002 = new Long(jsonObject.getLong("aae002"));
/* 43 */       String operate = jsonObject.getString("operate");
/*    */ 
/*    */       
/* 46 */       if (aaz001.longValue() == 0L) {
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
/*    */         
/* 67 */         (new BalanceAccountVS()).balanSave(aaz001, aae002, operate);
/*    */         
/* 69 */         doSuccess(request, "ok", null);
/*    */ 
/*    */         
/* 72 */         bs.TYSQL();
/* 73 */         bs.updateEa04("0", aae002);
/*    */       } else {
/* 75 */         (new BalanceAccountVS()).balanSave(aaz001, aae002, operate);
/*    */         
/* 77 */         doSuccess(request, "ok", null);
/* 78 */         bs.updateEa04("0", aae002);
/*    */ 
/*    */ 
/*    */ 
/*    */       
/*    */       }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */     
/*    */     }
/* 90 */     catch (Exception e) {
/* 91 */       bs.TYSQL();
/* 92 */       bs.updateEa04("0", aae002);
/*    */ 
/*    */ 
/*    */       
/* 96 */       doError(request, e);
/*    */     } 
/* 98 */     return ajaxResponse(request, response);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\accoutmgmt\balanceaccount\BalanSaveAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
