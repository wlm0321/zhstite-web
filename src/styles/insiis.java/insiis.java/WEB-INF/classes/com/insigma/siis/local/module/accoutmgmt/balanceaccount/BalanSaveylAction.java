/*     */ package WEB.com.insigma.siis.local.module.accoutmgmt.balanceaccount;
/*     */ 
/*     */ import com.insigma.odin.framework.ActionSupport;
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.accountmanage.bs.BalanceAccountBS;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.module.accoutmgmt.balanceaccount.BalanceAccountylVS;
/*     */ import java.sql.Connection;
/*     */ import java.sql.PreparedStatement;
/*     */ import java.sql.SQLException;
/*     */ import javax.servlet.http.HttpServletRequest;
/*     */ import javax.servlet.http.HttpServletResponse;
/*     */ import net.sf.json.JSONObject;
/*     */ import net.sf.json.JSONSerializer;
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
/*     */ public class BalanSaveylAction
/*     */   extends ActionSupport
/*     */ {
/*     */   public ActionForward balanSaveyl(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/*  37 */     HBSession sess = HBUtil.getHBSession();
/*  38 */     BalanceAccountBS bs = new BalanceAccountBS();
/*  39 */     Long aae002 = Long.valueOf(0L);
/*     */     try {
/*  41 */       String jsonstr = request.getParameter("_ODA_TRANSMIT_OBJECT");
/*  42 */       JSONObject jsonObject = (JSONObject)JSONSerializer.toJSON(jsonstr);
/*  43 */       Long aaz001 = new Long(jsonObject.getLong("aaz001"));
/*  44 */       aae002 = new Long(jsonObject.getLong("aae002"));
/*  45 */       String operate = jsonObject.getString("operate");
/*     */ 
/*     */       
/*  48 */       if (aaz001.longValue() == 0L) {
/*  49 */         Connection connection = null;
/*  50 */         PreparedStatement statementinsert = null;
/*  51 */         String insertSql = "Alter Table ac43 Disable All triggers";
/*  52 */         CommonQueryBS common = new CommonQueryBS();
/*     */         try {
/*  54 */           connection = sess.connection();
/*  55 */           connection.setAutoCommit(false);
/*  56 */           statementinsert = common.getPreparedStatement(connection, insertSql);
/*  57 */           statementinsert.addBatch();
/*  58 */           sess.flush();
/*  59 */           statementinsert.executeBatch();
/*  60 */         } catch (SQLException e) {
/*  61 */           common.isColse();
/*  62 */           throw new AppException("", e);
/*     */         } finally {
/*  64 */           common.isColse();
/*     */         } 
/*     */         
/*  67 */         bs.updateEa04("1", aae002);
/*     */         
/*  69 */         (new BalanceAccountylVS()).balanSaveyl(aaz001, aae002, operate);
/*     */         
/*  71 */         doSuccess(request, "ok", null);
/*     */ 
/*     */         
/*  74 */         bs.TYSQL();
/*  75 */         bs.updateEa04("0", aae002);
/*     */       } else {
/*  77 */         (new BalanceAccountylVS()).balanSaveyl(aaz001, aae002, operate);
/*     */         
/*  79 */         doSuccess(request, "ok", null);
/*  80 */         bs.updateEa04("0", aae002);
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
/*     */     }
/*  92 */     catch (Exception e) {
/*  93 */       bs.TYSQL();
/*  94 */       bs.updateEa04("0", aae002);
/*     */ 
/*     */ 
/*     */       
/*  98 */       doError(request, e);
/*     */     } 
/* 100 */     return ajaxResponse(request, response);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\accoutmgmt\balanceaccount\BalanSaveylAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
