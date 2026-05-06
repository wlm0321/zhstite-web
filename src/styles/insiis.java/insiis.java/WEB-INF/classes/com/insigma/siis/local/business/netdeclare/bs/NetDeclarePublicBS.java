/*     */ package WEB.com.insigma.siis.local.business.netdeclare.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.oplog.OpLogManager;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.sql.Connection;
/*     */ import java.sql.PreparedStatement;
/*     */ import java.sql.SQLException;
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
/*     */ public class NetDeclarePublicBS
/*     */   extends BSSupport
/*     */ {
/*     */   public void updateNet_ae10(Long cae001, String cae006) throws AppException {
/*  28 */     HBSession sess = HBUtil.getHBSession();
/*  29 */     PreparedStatement pstmt = null;
/*  30 */     Connection conn = sess.connection();
/*  31 */     String sql = "update net_ae10@SB_NET_LINK a set a.cae006=" + cae006 + " where a.cae001=" + cae001;
/*     */     try {
/*  33 */       pstmt = conn.prepareStatement(sql);
/*  34 */       pstmt.executeUpdate();
/*  35 */     } catch (SQLException e) {
/*  36 */       throw new AppException(e.getMessage());
/*     */     } 
/*  38 */     sess.flush();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void saveNet_ae11(Long cae001, String cae006, String cae009) throws AppException {
/*  49 */     HBSession sess = HBUtil.getHBSession();
/*  50 */     PreparedStatement pstmt = null;
/*  51 */     Connection conn = sess.connection();
/*  52 */     String cae008 = DateUtil.dateToString(HBUtil.getSysdate(), "yyyy-MM-dd HH:mm:ss");
/*     */     
/*  54 */     String name = SysUtil.getCacheCurrentUser().getUser().getUsername();
/*  55 */     if (cae009 == null) {
/*  56 */       cae009 = "";
/*     */     }
/*  58 */     String sql = "insert into net_ae11@SB_NET_LINK (cae001,cae006,cae007,cae008,cae009) values(" + cae001 + ",'" + cae006 + "','" + name + "',to_date('" + cae008 + "','yyyy-MM-dd HH24:mi:ss'),'" + cae009 + "')";
/*     */     try {
/*  60 */       pstmt = conn.prepareStatement(sql);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*  70 */       pstmt.execute();
/*  71 */     } catch (SQLException e) {
/*  72 */       throw new AppException(e.getMessage());
/*     */     } 
/*  74 */     sess.flush();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void updateNet_ae02(Long cae001, String cae006) throws AppException {
/*  85 */     HBSession sess = HBUtil.getHBSession();
/*  86 */     PreparedStatement pstmt = null;
/*  87 */     Connection conn = sess.connection();
/*  88 */     String cae007 = SysUtil.getCacheCurrentUser().getUser().getUsername();
/*  89 */     Long cae100 = Long.valueOf(OpLogManager.getOpseno());
/*     */ 
/*     */ 
/*     */     
/*  93 */     String sql = "update net_ae02@SB_NET_LINK a set a.cae006=?,a.cae007=?,a.cae100=? where a.cae001=? and cae016='2'";
/*     */     try {
/*  95 */       pstmt = conn.prepareStatement(sql);
/*  96 */       pstmt.setString(1, cae006);
/*  97 */       pstmt.setString(2, cae007);
/*  98 */       pstmt.setLong(3, cae100.longValue());
/*  99 */       pstmt.setLong(4, cae001.longValue());
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 109 */       pstmt.executeUpdate();
/* 110 */     } catch (SQLException e) {
/* 111 */       throw new AppException(e.getMessage());
/*     */     } 
/* 113 */     sess.flush();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void updateNet_ae02(Long cae001, String cae006, String aae011, Long opseno) throws AppException {
/* 123 */     HBSession sess = HBUtil.getHBSession();
/* 124 */     PreparedStatement pstmt = null;
/* 125 */     Connection conn = sess.connection();
/* 126 */     String cae007 = aae011;
/* 127 */     Long cae100 = opseno;
/*     */ 
/*     */ 
/*     */     
/* 131 */     String sql = "update net_ae02@SB_NET_LINK a set a.cae006=?,a.cae007=?,a.cae100=? where a.cae001=? and cae016='2'";
/*     */     try {
/* 133 */       pstmt = conn.prepareStatement(sql);
/* 134 */       pstmt.setString(1, cae006);
/* 135 */       pstmt.setString(2, cae007);
/* 136 */       pstmt.setLong(3, cae100.longValue());
/* 137 */       pstmt.setLong(4, cae001.longValue());
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 147 */       pstmt.executeUpdate();
/* 148 */     } catch (SQLException e) {
/* 149 */       throw new AppException(e.getMessage());
/*     */     } 
/* 151 */     sess.flush();
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\netdeclare\bs\NetDeclarePublicBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
