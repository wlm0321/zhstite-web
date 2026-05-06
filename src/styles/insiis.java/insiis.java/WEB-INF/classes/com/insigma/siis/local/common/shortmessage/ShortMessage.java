/*    */ package WEB.com.insigma.siis.local.common.shortmessage;
/*    */ 
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.benefitpay.entity.Sb_sm_smdf;
/*    */ import java.sql.Connection;
/*    */ import java.sql.Date;
/*    */ import java.sql.DriverManager;
/*    */ import java.sql.PreparedStatement;
/*    */ import java.util.Date;
/*    */ import java.util.List;
/*    */ import org.hibernate.Query;
/*    */ 
/*    */ public class ShortMessage {
/*    */   public void getInfoToDX() {
/* 16 */     Connection conn = null;
/* 17 */     PreparedStatement stmt = null;
/* 18 */     System.err.println("鐭俊鍙戦€佸紑濮?);
/*    */     
/*    */     try {
/* 21 */       String dbdriver = "net.sourceforge.jtds.jdbc.Driver";
/* 22 */       String connstr3 = "jdbc:jtds:sqlserver://10.82.2.109:2127;DatabaseName=OpenMas";
/* 23 */       String username3 = "openmas3";
/* 24 */       String password3 = "1qaz@WSX@3";
/* 25 */       Class.forName(dbdriver);
/* 26 */       conn = DriverManager.getConnection(connstr3, username3, password3);
/* 27 */       conn.setAutoCommit(false);
/*    */     
/*    */     }
/* 30 */     catch (Exception e) {
/*    */       
/* 32 */       System.err.println(e.getMessage());
/*    */     } 
/* 34 */     String sb = " INSERT INTO COM_SmsSent_3 ( MessageID,MessageContent,  ExtendCode, DestinationAddress, SendType, SendTime, IsWapPush, WapUrl, CreateTime)VALUES (?,?,?,?,?,?,?,?,?) ";
/*    */     
/*    */     try {
/* 37 */       conn.setAutoCommit(false);
/* 38 */       stmt = conn.prepareStatement(sb);
/*    */       
/* 40 */       HBSession sess = HBUtil.getHBSession();
/* 41 */       HBSession session = HBUtil.getHBSession();
/* 42 */       Query query_SB_SM_SMDF = sess.createQuery(" from Sb_sm_smdf where bj='0'");
/* 43 */       List<Sb_sm_smdf> lists = query_SB_SM_SMDF.list();
/* 44 */       if (lists.size() > 0) {
/* 45 */         for (int i = 0; i < lists.size(); i++) {
/* 46 */           Date utilDate = HBUtil.getSysdate();
/* 47 */           Date sqlDate = new Date(utilDate.getTime());
/*    */           
/* 49 */           stmt.setString(1, ((Sb_sm_smdf)lists.get(i)).getMessageid());
/* 50 */           stmt.setString(2, ((Sb_sm_smdf)lists.get(i)).getMessagecontent());
/* 51 */           stmt.setString(3, "");
/* 52 */           stmt.setString(4, ((Sb_sm_smdf)lists.get(i)).getDestinationaddress());
/* 53 */           stmt.setInt(5, 0);
/* 54 */           stmt.setDate(6, sqlDate);
/* 55 */           stmt.setInt(7, 0);
/* 56 */           stmt.setDate(8, (Date)null);
/* 57 */           stmt.setDate(9, sqlDate);
/* 58 */           stmt.executeUpdate();
/* 59 */           conn.commit();
/*    */           
/* 61 */           ((Sb_sm_smdf)lists.get(i)).setBj("1");
/* 62 */           ((Sb_sm_smdf)lists.get(i)).setCreatetime(HBUtil.getSysdate());
/* 63 */           ((Sb_sm_smdf)lists.get(i)).setSendtime(HBUtil.getSysdate());
/* 64 */           sess.update(lists.get(i));
/* 65 */           sess.flush();
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */         
/*    */         }
/*    */ 
/*    */ 
/*    */ 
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
/*    */     
/*    */     }
/* 88 */     catch (Exception e) {
/* 89 */       e.printStackTrace();
/*    */     } finally {
/*    */       
/*    */       try {
/* 93 */         stmt.close();
/*    */       }
/* 95 */       catch (Exception e) {
/* 96 */         e.printStackTrace();
/*    */       } 
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\common\shortmessage\ShortMessage.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
