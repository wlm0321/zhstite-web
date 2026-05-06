/*     */ package WEB.com.insigma.siis.local.module.task.uploadtable;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.siis.local.business.task.tasktable.SuccDTO;
/*     */ import com.insigma.siis.local.business.task.tasktable.oracle_jdbc;
/*     */ import java.sql.CallableStatement;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class UploadTableVS
/*     */   extends VSSupport
/*     */ {
/*     */   public SuccDTO uploadjy(Long aaz308, String jy) throws AppException {
/*  15 */     oracle_jdbc jdbc = new oracle_jdbc();
/*  16 */     jdbc.getConnection();
/*  17 */     CallableStatement proc = null;
/*  18 */     SuccDTO sudto = new SuccDTO();
/*     */     try {
/*  20 */       if (jy.equals("8008t")) {
/*  21 */         proc = jdbc.getConn().prepareCall("{call pkg_trans.pro_8008(?,?,?)}");
/*  22 */         proc.setLong(1, aaz308.longValue());
/*  23 */         proc.registerOutParameter(2, 4);
/*  24 */         proc.registerOutParameter(3, 12);
/*  25 */         proc.execute();
/*     */         
/*  27 */         int i = proc.getInt(2);
/*  28 */         String str1 = proc.getString(3);
/*     */ 
/*     */         
/*  31 */         sudto.setRet(i);
/*  32 */         sudto.setMsg(str1);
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
/*  43 */         proc = jdbc.getConn().prepareCall("{call pkg_trans.pro_8009(?,?,?)}");
/*  44 */         proc.setLong(1, aaz308.longValue());
/*  45 */         proc.registerOutParameter(2, 4);
/*  46 */         proc.registerOutParameter(3, 12);
/*  47 */         proc.execute();
/*     */         
/*  49 */         int ret1 = proc.getInt(2);
/*  50 */         String msg1 = proc.getString(3);
/*     */ 
/*     */         
/*  53 */         sudto.setRet(ret1);
/*  54 */         sudto.setMsg(msg1);
/*     */         
/*  56 */         proc = jdbc.getConn().prepareCall("{call pkg_trans.updateupload(?,?,?,?)}");
/*  57 */         proc.setLong(1, aaz308.longValue());
/*  58 */         proc.setString(2, "7106");
/*  59 */         proc.registerOutParameter(3, 4);
/*  60 */         proc.registerOutParameter(4, 12);
/*  61 */         proc.execute();
/*     */         
/*  63 */         int ret2 = proc.getInt(3);
/*  64 */         String msg2 = proc.getString(4);
/*     */ 
/*     */         
/*  67 */         sudto.setRet(ret2);
/*  68 */         sudto.setMsg(msg2);
/*     */ 
/*     */         
/*  71 */         if (jdbc.getConn() != null) {
/*  72 */           jdbc.getConn().close();
/*     */         }
/*  74 */         if (proc != null) {
/*  75 */           proc.close();
/*  76 */           proc = null;
/*     */         } 
/*     */         
/*  79 */         return sudto;
/*     */       } 
/*     */       
/*  82 */       if (jy.equals("7103")) {
/*  83 */         proc = jdbc.getConn().prepareCall("{call pkg_trans.pro_7103(?,?,?)}");
/*  84 */       } else if (jy.equals("7105")) {
/*  85 */         proc = jdbc.getConn().prepareCall("{call pkg_trans.pro_7105(?,?,?)}");
/*  86 */       } else if (jy.equals("7204")) {
/*  87 */         proc = jdbc.getConn().prepareCall("{call pkg_trans.pro_7204(?,?,?)}");
/*  88 */       } else if (jy.equals("8006")) {
/*  89 */         proc = jdbc.getConn().prepareCall("{call pkg_trans.pro_8006(?,?,?)}");
/*     */       } 
/*  91 */       proc.setLong(1, aaz308.longValue());
/*  92 */       proc.registerOutParameter(2, 4);
/*  93 */       proc.registerOutParameter(3, 12);
/*  94 */       proc.execute();
/*     */       
/*  96 */       int ret = proc.getInt(2);
/*  97 */       String msg = proc.getString(3);
/*     */ 
/*     */       
/* 100 */       sudto.setRet(ret);
/* 101 */       sudto.setMsg(msg);
/*     */ 
/*     */       
/* 104 */       if (jdbc.getConn() != null) {
/* 105 */         jdbc.getConn().close();
/*     */       }
/* 107 */       if (proc != null) {
/* 108 */         proc.close();
/* 109 */         proc = null;
/*     */       } 
/*     */       
/* 112 */       return sudto;
/*     */     }
/* 114 */     catch (Exception e) {
/* 115 */       e.printStackTrace();
/*     */     } finally {
/*     */       
/*     */       try {
/* 119 */         if (jdbc.getConn() != null) {
/* 120 */           jdbc.getConn().close();
/*     */         }
/* 122 */         if (proc != null) {
/* 123 */           proc.close();
/* 124 */           proc = null;
/*     */         }
/*     */       
/* 127 */       } catch (Exception e) {
/* 128 */         System.out.println(e);
/*     */       } 
/*     */     } 
/* 131 */     return sudto;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\tas\\uploadtable\UploadTableVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
