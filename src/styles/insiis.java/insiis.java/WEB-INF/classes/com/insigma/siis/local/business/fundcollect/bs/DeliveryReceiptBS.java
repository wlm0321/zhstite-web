/*    */ package WEB.com.insigma.siis.local.business.fundcollect.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*    */ import com.insigma.siis.local.module.insuredmgmt.deliveryreceipt.DeliveryReceiptDto;
/*    */ import com.insigma.siis.local.util.DateUtil;
/*    */ import java.sql.Connection;
/*    */ import java.sql.PreparedStatement;
/*    */ import java.sql.SQLException;
/*    */ 
/*    */ public class DeliveryReceiptBS
/*    */   extends BSSupport {
/*    */   public void save(DeliveryReceiptDto dto) throws AppException {
/* 18 */     HBSession session = HBUtil.getHBSession();
/* 19 */     Long aaz308 = null;
/*    */     try {
/* 21 */       aaz308 = BusinessLogBS.initializeBusEvent(dto.getAaz002(), "EC02");
/* 22 */     } catch (Exception exception) {}
/*    */ 
/*    */     
/* 25 */     Connection connection = null;
/* 26 */     PreparedStatement statementinsert = null;
/* 27 */     String insertSql = "insert into Ec02 (aaz308,eca001,eab009,eca002,eca003,eca004,eca005,aae036) values (?,?,?,?,?,?,?,?)";
/* 28 */     CommonQueryBS common = new CommonQueryBS();
/*    */     try {
/* 30 */       connection = session.connection();
/* 31 */       connection.setAutoCommit(false);
/* 32 */       statementinsert = common.getPreparedStatement(connection, insertSql);
/*    */       
/* 34 */       statementinsert.setLong(1, aaz308.longValue());
/* 35 */       statementinsert.setString(2, dto.getEca001());
/* 36 */       statementinsert.setString(3, dto.getEab009());
/* 37 */       statementinsert.setString(4, dto.getEca002());
/* 38 */       statementinsert.setString(5, dto.getEca003());
/* 39 */       statementinsert.setString(6, dto.getEca004());
/* 40 */       statementinsert.setLong(7, dto.getEca005().longValue());
/* 41 */       statementinsert.setDate(8, DateUtil.getSqlDate(HBUtil.getSysdate()));
/*    */       
/* 43 */       statementinsert.addBatch();
/* 44 */       session.flush();
/* 45 */       statementinsert.executeBatch();
/* 46 */     } catch (SQLException e) {
/* 47 */       common.isColse();
/* 48 */       throw new AppException("", e);
/*    */     } finally {
/* 50 */       common.isColse();
/*    */     } 
/*    */   }
/*    */   
/*    */   public void audit(Long aaz002) throws AppException {}
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\fundcollect\bs\DeliveryReceiptBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
