/*     */ package WEB.com.insigma.siis.local.business.fundcollect.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import java.sql.CallableStatement;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class BalanceBillBS
/*     */   extends BSSupport
/*     */ {
/*     */   public void creatBalanceBill(Long eaz035, String aaa121, Long aae002, String aae011, String eaz133) throws AppException {
/*  31 */     HBSession session = HBUtil.getHBSession();
/*  32 */     session.flush();
/*  33 */     CallableStatement proc = null;
/*  34 */     String msg = "";
/*     */     try {
/*  36 */       proc = session
/*  37 */         .connection()
/*  38 */         .prepareCall(
/*  39 */           "{ call SBP_FUNDCOLLECT.p_Balancebill(?,?,?,?,?,?,?)}");
/*  40 */       proc.setLong(1, eaz035.longValue());
/*  41 */       proc.setString(2, aaa121);
/*  42 */       proc.setLong(3, aae002.longValue());
/*  43 */       proc.setString(4, aae011);
/*  44 */       proc.setString(5, eaz133);
/*  45 */       proc.registerOutParameter(6, 4);
/*  46 */       proc.registerOutParameter(7, 12);
/*  47 */       proc.execute();
/*  48 */       Integer ret = Integer.valueOf(proc.getInt(6));
/*  49 */       msg = proc.getString(7);
/*  50 */       if (ret.intValue() == -1) {
/*  51 */         throw new AppException(msg);
/*     */       }
/*  53 */       session.flush();
/*  54 */     } catch (Exception e) {
/*  55 */       throw new AppException(msg, e);
/*     */     } finally {
/*     */       try {
/*  58 */         if (proc != null)
/*  59 */           proc.close(); 
/*  60 */       } catch (SQLException ex) {
/*  61 */         throw new AppException("", ex);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void atifycollectPeson(Long eaz035, String eaz133, String aae011) throws AppException {
/*  73 */     HBSession session = HBUtil.getHBSession();
/*  74 */     CallableStatement proc = null;
/*     */     try {
/*  76 */       proc = session
/*  77 */         .connection()
/*  78 */         .prepareCall(
/*  79 */           "{ call sbp_fundcollect.p_patifycollect_peson(?,?,?,?,?) }");
/*     */       
/*  81 */       proc.setLong(1, eaz035.longValue());
/*  82 */       proc.setString(2, eaz133);
/*  83 */       proc.setString(3, aae011);
/*  84 */       proc.registerOutParameter(4, 4);
/*  85 */       proc.registerOutParameter(5, 12);
/*  86 */       proc.execute();
/*  87 */       Integer ret = Integer.valueOf(proc.getInt(4));
/*  88 */       String msg = proc.getString(5);
/*  89 */       if (ret.intValue() == -1) {
/*  90 */         throw new AppException(msg);
/*     */       }
/*  92 */       session.flush();
/*  93 */     } catch (SQLException e) {
/*  94 */       throw new AppException("涓汉缂磋垂鏍稿畾澶辫触", e);
/*     */     } finally {
/*     */       try {
/*  97 */         if (proc != null)
/*  98 */           proc.close(); 
/*  99 */       } catch (SQLException ex) {
/* 100 */         throw new AppException("", ex);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\fundcollect\bs\BalanceBillBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
