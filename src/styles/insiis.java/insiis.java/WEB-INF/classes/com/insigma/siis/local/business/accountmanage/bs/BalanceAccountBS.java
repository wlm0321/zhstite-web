/*     */ package WEB.com.insigma.siis.local.business.accountmanage.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.DateUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.ArchivesCommonBS;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.business.common.entity.Ea04;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Aa61;
/*     */ import com.insigma.siis.local.module.accoutmgmt.balanceaccount.BalanceAccountDTO;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.sql.CallableStatement;
/*     */ import java.sql.Connection;
/*     */ import java.sql.PreparedStatement;
/*     */ import java.sql.SQLException;
/*     */ import java.util.HashMap;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class BalanceAccountBS
/*     */   extends BSSupport
/*     */ {
/*     */   public boolean fingByAaz(Long aaz001) throws AppException {
/*  29 */     SysCal syscal = new SysCal();
/*  30 */     Long aae002 = Long.valueOf(DateUtil.addMonths(syscal.getOpym().intValue(), 1));
/*  31 */     String sql = "select a.aac001,a.aae140,a.aae030 from v_ac20 a, ae02 b, aa50 c Where a.aaz308 = c.aaz308  And b.aaz002 = c.aaz002 And b.aae002 =" + 
/*  32 */       aae002 + " And a.aaz001=" + aaz001;
/*  33 */     List<HashMap> hmLst = ArchivesCommonBS.getQueryInfoByManulSQL(sql);
/*  34 */     if (hmLst != null && !hmLst.isEmpty()) {
/*  35 */       throw new AppException("璇ュ崟浣嶅湪涓嬩釜涓氬姟鏈熷凡鏈夋搷浣滀笉鑳藉仛閲嶆柊缁撶畻");
/*     */     }
/*  37 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void huituei(BalanceAccountDTO dto) throws AppException {
/*  44 */     HBSession session = HBUtil.getHBSession();
/*  45 */     Long aaz001 = Long.valueOf(dto.getAaz001_1().longValue());
/*  46 */     Long aae002 = Long.valueOf(dto.getAae002());
/*     */     try {
/*  48 */       CallableStatement proc = session.connection().prepareCall(
/*  49 */           "{call SBP_FUNDCOLLECT.p_Monthback(?,?,?,?)}");
/*  50 */       proc.setLong(1, aaz001.longValue());
/*  51 */       proc.setLong(2, aae002.longValue());
/*  52 */       proc.registerOutParameter(3, 4);
/*  53 */       proc.registerOutParameter(4, 12);
/*  54 */       proc.execute();
/*  55 */       int return_ret = proc.getInt(3);
/*  56 */       String return_msg = proc.getString(4);
/*  57 */       proc.close();
/*  58 */       if (return_ret == -1) {
/*  59 */         throw new AppException(return_msg);
/*     */       }
/*  61 */     } catch (Exception e) {
/*  62 */       throw new AppException("璋冪敤鏈堢粨绠楀洖閫€瀛樺偍杩囩▼寮傚父", e);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void huitueiyl(BalanceAccountDTO dto) throws AppException {
/*  70 */     HBSession session = HBUtil.getHBSession();
/*  71 */     Long aaz001 = Long.valueOf(dto.getAaz001_1().longValue());
/*  72 */     Long aae002 = Long.valueOf(dto.getAae002());
/*     */     try {
/*  74 */       CallableStatement proc = session.connection().prepareCall(
/*  75 */           "{call SBP_FUNDCOLLECT.p_monthbackyl(?,?,?,?)}");
/*  76 */       proc.setLong(1, aaz001.longValue());
/*  77 */       proc.setLong(2, aae002.longValue());
/*  78 */       proc.registerOutParameter(3, 4);
/*  79 */       proc.registerOutParameter(4, 12);
/*  80 */       proc.execute();
/*  81 */       int return_ret = proc.getInt(3);
/*  82 */       String return_msg = proc.getString(4);
/*  83 */       proc.close();
/*  84 */       if (return_ret == -1) {
/*  85 */         throw new AppException(return_msg);
/*     */       }
/*  87 */     } catch (Exception e) {
/*  88 */       throw new AppException("璋冪敤鏈堢粨绠楀洖閫€瀛樺偍杩囩▼寮傚父", e);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void save(Long aaz001, Long aae002, String operate) throws AppException {
/*  97 */     HBSession session = HBUtil.getHBSession();
/*  98 */     String aae011 = SysUtil.getCacheCurrentUser().getUser().getUsername();
/*  99 */     if (operate.equalsIgnoreCase("1")) {
/*     */       
/*     */       try {
/* 102 */         CallableStatement proc = session.connection().prepareCall(
/* 103 */             "{call SBP_FUNDCOLLECT.p_Monthlycollectionall(?,?,?,?,?,?)}");
/* 104 */         proc.setLong(1, aaz001.longValue());
/* 105 */         proc.setLong(2, aae002.longValue());
/* 106 */         proc.setString(3, "A10020");
/* 107 */         proc.setString(4, aae011);
/* 108 */         proc.registerOutParameter(5, 4);
/* 109 */         proc.registerOutParameter(6, 12);
/* 110 */         proc.execute();
/* 111 */         int return_ret = proc.getInt(5);
/* 112 */         String return_msg = proc.getString(6);
/* 113 */         proc.close();
/* 114 */         if (return_ret == -1) {
/* 115 */           throw new AppException(return_msg);
/*     */         }
/* 117 */       } catch (Exception e) {
/* 118 */         throw new AppException("璋冪敤鏈堢粨绠楀瓨鍌ㄨ繃绋嬪紓甯?, e);
/*     */       } 
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void saveyl(Long aaz001, Long aae002, String operate) throws AppException {
/* 127 */     HBSession session = HBUtil.getHBSession();
/* 128 */     String aae011 = SysUtil.getCacheCurrentUser().getUser().getUsername();
/* 129 */     if (operate.equalsIgnoreCase("1")) {
/*     */       
/*     */       try {
/* 132 */         CallableStatement proc = session.connection().prepareCall(
/* 133 */             "{call SBP_FUNDCOLLECT.p_monthlycollectionallyl(?,?,?,?,?,?)}");
/* 134 */         proc.setLong(1, aaz001.longValue());
/* 135 */         proc.setLong(2, aae002.longValue());
/* 136 */         proc.setString(3, "A10020");
/* 137 */         proc.setString(4, aae011);
/* 138 */         proc.registerOutParameter(5, 4);
/* 139 */         proc.registerOutParameter(6, 12);
/* 140 */         proc.execute();
/* 141 */         int return_ret = proc.getInt(5);
/* 142 */         String return_msg = proc.getString(6);
/* 143 */         proc.close();
/* 144 */         if (return_ret == -1) {
/* 145 */           throw new AppException(return_msg);
/*     */         }
/* 147 */       } catch (Exception e) {
/* 148 */         throw new AppException("璋冪敤鏈堢粨绠楀瓨鍌ㄨ繃绋嬪紓甯?, e);
/*     */       } 
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void TYSQL() throws AppException {
/* 156 */     HBSession sess = HBUtil.getHBSession();
/* 157 */     Connection connection = null;
/* 158 */     PreparedStatement statementinsert = null;
/* 159 */     String insertSql = "Alter Table ac43 enable All triggers";
/* 160 */     CommonQueryBS common = new CommonQueryBS();
/*     */     try {
/* 162 */       connection = sess.connection();
/* 163 */       connection.setAutoCommit(false);
/* 164 */       statementinsert = common.getPreparedStatement(connection, insertSql);
/* 165 */       statementinsert.addBatch();
/* 166 */       sess.flush();
/* 167 */       statementinsert.executeBatch();
/* 168 */     } catch (SQLException e) {
/* 169 */       common.isColse();
/* 170 */       throw new AppException("", e);
/*     */     } finally {
/* 172 */       common.isColse();
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void updateEa04(String flag, Long aae002) throws AppException {
/* 178 */     HBSession sess = HBUtil.getHBSession();
/* 179 */     Query query = sess.createQuery("from Ea04 where aae002=:aae002");
/* 180 */     query.setLong("aae002", aae002.longValue());
/* 181 */     List<Ea04> ea04Lst = query.list();
/* 182 */     if (ea04Lst != null && !ea04Lst.isEmpty()) {
/* 183 */       Ea04 ea04 = ea04Lst.get(0);
/* 184 */       ea04.setFlag(flag);
/* 185 */       sess.update(ea04);
/* 186 */       sess.flush();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean checkJieSuan(Long aae002) throws AppException {
/* 193 */     HBSession sess = HBUtil.getHBSession();
/* 194 */     Query query = sess.createQuery("from Aa61 where aae002=:aae002 and  eaz082='1'  and eaa030='2'");
/* 195 */     query.setLong("aae002", aae002.longValue());
/* 196 */     List<Aa61> aa61Lst = query.list();
/* 197 */     if (aa61Lst != null && !aa61Lst.isEmpty()) {
/* 198 */       return true;
/*     */     }
/* 200 */     throw new AppException("缁撶畻鏈垚鍔?);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void checkSeng(Long aae002) throws AppException {
/* 207 */     HBSession session = HBUtil.getHBSession();
/* 208 */     String aae011 = SysUtil.getCacheCurrentUser().getUser().getUsername();
/*     */ 
/*     */     
/*     */     try {
/* 212 */       CallableStatement proc = session.connection().prepareCall(
/* 213 */           "{call SBP_FUNDCOLLECT.p_Monthlycollectionpatify(?,?,?,?,?)}");
/* 214 */       proc.setLong(1, aae002.longValue());
/* 215 */       proc.setString(2, aae011);
/* 216 */       proc.setString(3, "1");
/* 217 */       proc.registerOutParameter(4, 4);
/* 218 */       proc.registerOutParameter(5, 12);
/* 219 */       proc.execute();
/* 220 */       int return_ret = proc.getInt(4);
/* 221 */       String return_msg = proc.getString(5);
/* 222 */       proc.close();
/* 223 */       if (return_ret == -1) {
/* 224 */         throw new AppException(return_msg);
/*     */       }
/* 226 */     } catch (Exception e) {
/* 227 */       throw new AppException("璋冪敤鍙戦€佽储鍔″瓨鍌ㄨ繃绋嬪紓甯?, e);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\accountmanage\bs\BalanceAccountBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
