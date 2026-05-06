/*     */ package WEB.com.insigma.siis.local.business.fundcollect.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Ac43;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.sql.CallableStatement;
/*     */ import java.sql.Connection;
/*     */ import java.util.ArrayList;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Vector;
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
/*     */ 
/*     */ public class ArrearsrePayAbleBS
/*     */ {
/*     */   public List<Ac43> findPayable(Long aac001, String aae140, String eaz036, String eaz037) throws AppException {
/*  35 */     StringBuffer sql = new StringBuffer();
/*  36 */     sql.append("select * from Ac43 a where a.aae078='0' and a.aac001=" + aac001);
/*  37 */     if (!aae140.equals("") && aae140 != null) {
/*  38 */       sql.append(" and a.aae140='" + aae140 + "'");
/*     */     }
/*  40 */     if (!eaz036.equals("") && eaz036 != null && Long.valueOf(eaz036).longValue() != 0L) {
/*  41 */       sql.append(" and a.aae003>=" + eaz036);
/*     */     }
/*  43 */     if (!eaz037.equals("") && eaz037 != null && Long.valueOf(eaz037).longValue() != 0L) {
/*  44 */       sql.append(" and a.aae003<=" + eaz037);
/*     */     }
/*  46 */     HBSession sess = HBUtil.getHBSession();
/*  47 */     CommonQueryBS query = new CommonQueryBS();
/*  48 */     query.setConnection(sess.connection());
/*  49 */     System.out.println(sql.toString());
/*  50 */     query.setQuerySQL(sql.toString());
/*  51 */     Vector<?> vector = query.query();
/*  52 */     Iterator<?> iterator = vector.iterator();
/*  53 */     List<Ac43> ac43List = new ArrayList<Ac43>();
/*  54 */     if (iterator.hasNext()) {
/*  55 */       while (iterator.hasNext()) {
/*  56 */         HashMap tmp = (HashMap)iterator.next();
/*  57 */         Ac43 dto = new Ac43();
/*  58 */         CopyIgnoreProperty.copyHashMap(tmp, dto);
/*  59 */         ac43List.add(dto);
/*     */       } 
/*  61 */       return ac43List;
/*     */     } 
/*  63 */     return null;
/*     */   }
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void createEaz058(Long aac001, Long eaz035) throws AppException {
/* 111 */     HBSession session = HBUtil.getHBSession();
/* 112 */     Connection conn = HBUtil.getHBSession().connection();
/*     */     try {
/* 114 */       session.flush();
/* 115 */       CallableStatement proc = conn.prepareCall("{ call SBP_FUNDCOLLECT. p_Balancebill_Olddata(?,?,?,?,?,?,?) }");
/* 116 */       proc.setLong(1, eaz035.longValue());
/* 117 */       proc.setString(2, "A20031");
/* 118 */       proc.setLong(3, aac001.longValue());
/* 119 */       proc.setLong(4, DateUtil.sysDateToNum().longValue() / 100L);
/* 120 */       proc.setString(5, SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 121 */       proc.registerOutParameter(6, 4);
/* 122 */       proc.registerOutParameter(7, 12);
/* 123 */       proc.execute();
/* 124 */       Integer retcode = Integer.valueOf(proc.getInt(6));
/* 125 */       String errmsg = proc.getString(7);
/* 126 */       if (retcode.intValue() != 0) {
/* 127 */         throw new AppException(errmsg);
/*     */       }
/* 129 */     } catch (Exception e) {
/* 130 */       if (e instanceof AppException) {
/* 131 */         throw (AppException)e;
/*     */       }
/* 133 */       throw new AppException("鐢熸垚缁撶畻鍗旾D澶辫触", e);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void ratify(Long eaz035) throws AppException {
/* 141 */     HBSession session = HBUtil.getHBSession();
/* 142 */     Connection conn = HBUtil.getHBSession().connection();
/*     */     try {
/* 144 */       session.flush();
/* 145 */       CallableStatement proc = conn.prepareCall("{ call SBP_FUNDCOLLECT.p_Patifycollect_Peson(?,?,?,?) }");
/* 146 */       proc.setLong(1, eaz035.longValue());
/* 147 */       proc.setString(2, SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 148 */       proc.registerOutParameter(3, 4);
/* 149 */       proc.registerOutParameter(4, 12);
/* 150 */       proc.execute();
/* 151 */       Integer retcode = Integer.valueOf(proc.getInt(3));
/* 152 */       String errmsg = proc.getString(4);
/* 153 */       if (retcode.intValue() != 0) {
/* 154 */         throw new AppException(errmsg);
/*     */       }
/* 156 */     } catch (Exception e) {
/* 157 */       if (e instanceof AppException) {
/* 158 */         throw (AppException)e;
/*     */       }
/* 160 */       throw new AppException("鏍稿畾澶辫触", e);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void pullAcc(Long eaz035) throws AppException {
/* 168 */     HBSession session = HBUtil.getHBSession();
/* 169 */     Connection conn = HBUtil.getHBSession().connection();
/*     */     try {
/* 171 */       session.flush();
/* 172 */       CallableStatement proc = conn.prepareCall("{ call SBP_FUNDCOLLECT.p_Schzmx(?,?,?) }");
/* 173 */       proc.setLong(1, eaz035.longValue());
/* 174 */       proc.registerOutParameter(2, 4);
/* 175 */       proc.registerOutParameter(3, 12);
/* 176 */       proc.execute();
/* 177 */       Integer retcode = Integer.valueOf(proc.getInt(2));
/* 178 */       String errmsg = proc.getString(3);
/* 179 */       if (retcode.intValue() != 0) {
/* 180 */         throw new AppException(errmsg);
/*     */       }
/* 182 */     } catch (Exception e) {
/* 183 */       if (e instanceof AppException) {
/* 184 */         throw (AppException)e;
/*     */       }
/* 186 */       throw new AppException("鍒掑笎澶辫触", e);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\fundcollect\bs\ArrearsrePayAbleBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
