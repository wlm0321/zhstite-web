/*     */ package WEB.com.insigma.siis.local.module.cooperativemedicalcare.shuihaochaxun;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.module.cooperativemedicalcare.shuihaochaxun.shuihaochaxunForm;
/*     */ import java.sql.CallableStatement;
/*     */ import java.sql.Connection;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class shuihaochaxunVS
/*     */   extends VSSupport
/*     */ {
/*     */   public List<shuihaochaxunForm> getAab069(String aab030) throws AppException {
/*  24 */     tb(aab030, null, null);
/*  25 */     String sql = "select a.aab030,b.AAB069 from JGB_SV_AB01 a,JGB_SV_AE10 b where a.aab001=b.aaz001 and a.aab030=?";
/*  26 */     HBSession sess = HBUtil.getHBSession();
/*  27 */     List<shuihaochaxunForm> quert = sess.createSQLQuery(sql).setString(0, aab030).list();
/*     */     
/*  29 */     return quert;
/*     */   }
/*     */ 
/*     */   
/*     */   public void tb(String aab030, String aab999, String aae135) throws AppException {
/*  34 */     HBSession session = HBUtil.getHBSession();
/*  35 */     Connection connection = session.connection();
/*  36 */     CallableStatement proc = null;
/*  37 */     String msg = "";
/*  38 */     Integer ret = Integer.valueOf(0);
/*     */     try {
/*  40 */       proc = connection.prepareCall("{ call p_jgbtb(?,?,?,?,?) }");
/*  41 */       proc.setString(1, aab030);
/*  42 */       proc.setString(2, aab999);
/*  43 */       proc.setString(3, aae135);
/*  44 */       proc.registerOutParameter(4, 4);
/*  45 */       proc.registerOutParameter(5, 12);
/*  46 */       proc.execute();
/*  47 */       ret = Integer.valueOf(proc.getInt(4));
/*  48 */       msg = proc.getString(5);
/*     */     }
/*  50 */     catch (Exception e) {
/*  51 */       throw new AppException(msg, e);
/*     */     } finally {
/*     */       
/*     */       try {
/*  55 */         if (proc != null) {
/*  56 */           proc.close();
/*  57 */           proc = null;
/*     */         }
/*     */       
/*  60 */       } catch (Exception e) {
/*  61 */         System.out.println(e);
/*     */       } 
/*     */     } 
/*  64 */     if (ret.intValue() < 0) {
/*  65 */       throw new AppException(msg);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void save(shuihaochaxunForm form) throws AppException {
/*  72 */     HBSession session = HBUtil.getHBSession();
/*  73 */     Connection connection = session.connection();
/*  74 */     CallableStatement proc = null;
/*  75 */     String msg = "";
/*  76 */     Integer ret = Integer.valueOf(0);
/*     */     try {
/*  78 */       proc = connection.prepareCall("{ call Sbp_Jgb_Interface_jx.p_SaveMain(?,?,?,?,?,?) }");
/*  79 */       proc.setString(1, form.getAab030());
/*  80 */       proc.setString(2, (String)null);
/*  81 */       proc.setString(3, (String)null);
/*  82 */       proc.setString(4, "1");
/*  83 */       proc.registerOutParameter(5, 4);
/*  84 */       proc.registerOutParameter(6, 12);
/*  85 */       proc.execute();
/*  86 */       ret = Integer.valueOf(proc.getInt(5));
/*  87 */       msg = proc.getString(6);
/*     */     }
/*  89 */     catch (Exception e) {
/*  90 */       throw new AppException(msg, e);
/*     */     } finally {
/*     */       
/*     */       try {
/*  94 */         if (proc != null) {
/*  95 */           proc.close();
/*  96 */           proc = null;
/*     */         }
/*     */       
/*  99 */       } catch (Exception e) {
/* 100 */         System.out.println(e);
/*     */       } 
/*     */     } 
/* 103 */     if (ret.intValue() < 0)
/* 104 */       throw new AppException(msg); 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\cooperativemedicalcare\shuihaochaxun\shuihaochaxunVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
