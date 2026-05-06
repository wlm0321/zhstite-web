/*     */ package WEB.com.insigma.siis.local.module.xianshangylzy.ybzrupload;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.siis.local.business.task.tasktable.SuccDTO;
/*     */ import com.insigma.siis.local.business.task.tasktable.oracle_jdbc;
/*     */ import java.sql.CallableStatement;
/*     */ 
/*     */ 
/*     */ public class UploadTableVS
/*     */   extends VSSupport
/*     */ {
/*     */   public SuccDTO uploadjy(Long aaz308, String jy) throws AppException {
/*  14 */     oracle_jdbc jdbc = new oracle_jdbc();
/*  15 */     jdbc.getConnection();
/*  16 */     CallableStatement proc = null;
/*  17 */     SuccDTO sudto = new SuccDTO();
/*     */     try {
/*  19 */       if (jy.equals("8008t")) {
/*  20 */         proc = jdbc.getConn().prepareCall("{call pkg_trans.pro_8008(?,?,?)}");
/*  21 */         proc.setLong(1, aaz308.longValue());
/*  22 */         proc.registerOutParameter(2, 4);
/*  23 */         proc.registerOutParameter(3, 12);
/*  24 */         proc.execute();
/*     */         
/*  26 */         int i = proc.getInt(2);
/*  27 */         String str1 = proc.getString(3);
/*     */ 
/*     */         
/*  30 */         sudto.setRet(i);
/*  31 */         sudto.setMsg(str1);
/*     */ 
/*     */         
/*  34 */         if (jdbc.getConn() != null) {
/*  35 */           jdbc.getConn().close();
/*     */         }
/*  37 */         if (proc != null) {
/*  38 */           proc.close();
/*  39 */           proc = null;
/*     */         } 
/*     */         
/*  42 */         proc = jdbc.getConn().prepareCall("{call pkg_trans.pro_8009(?,?,?)}");
/*  43 */         proc.setLong(1, aaz308.longValue());
/*  44 */         proc.registerOutParameter(2, 4);
/*  45 */         proc.registerOutParameter(3, 12);
/*  46 */         proc.execute();
/*     */         
/*  48 */         int ret1 = proc.getInt(2);
/*  49 */         String msg1 = proc.getString(3);
/*     */ 
/*     */         
/*  52 */         sudto.setRet(ret1);
/*  53 */         sudto.setMsg(msg1);
/*     */ 
/*     */         
/*  56 */         if (jdbc.getConn() != null) {
/*  57 */           jdbc.getConn().close();
/*     */         }
/*  59 */         if (proc != null) {
/*  60 */           proc.close();
/*  61 */           proc = null;
/*     */         } 
/*     */         
/*  64 */         return sudto;
/*     */       } 
/*     */       
/*  67 */       if (jy.equals("7103")) {
/*  68 */         proc = jdbc.getConn().prepareCall("{call pkg_trans.pro_7103(?,?,?)}");
/*  69 */       } else if (jy.equals("7105")) {
/*  70 */         proc = jdbc.getConn().prepareCall("{call pkg_trans.pro_7105(?,?,?)}");
/*  71 */       } else if (jy.equals("7204")) {
/*  72 */         proc = jdbc.getConn().prepareCall("{call pkg_trans.pro_7204(?,?,?)}");
/*  73 */       } else if (jy.equals("8006")) {
/*  74 */         proc = jdbc.getConn().prepareCall("{call pkg_trans.pro_8006(?,?,?)}");
/*     */       } 
/*  76 */       proc.setLong(1, aaz308.longValue());
/*  77 */       proc.registerOutParameter(2, 4);
/*  78 */       proc.registerOutParameter(3, 12);
/*  79 */       proc.execute();
/*     */       
/*  81 */       int ret = proc.getInt(2);
/*  82 */       String msg = proc.getString(3);
/*     */ 
/*     */       
/*  85 */       sudto.setRet(ret);
/*  86 */       sudto.setMsg(msg);
/*     */ 
/*     */       
/*  89 */       if (jdbc.getConn() != null) {
/*  90 */         jdbc.getConn().close();
/*     */       }
/*  92 */       if (proc != null) {
/*  93 */         proc.close();
/*  94 */         proc = null;
/*     */       } 
/*     */       
/*  97 */       return sudto;
/*     */     }
/*  99 */     catch (Exception e) {
/* 100 */       e.printStackTrace();
/*     */     } finally {
/*     */       
/*     */       try {
/* 104 */         if (jdbc.getConn() != null) {
/* 105 */           jdbc.getConn().close();
/*     */         }
/* 107 */         if (proc != null) {
/* 108 */           proc.close();
/* 109 */           proc = null;
/*     */         }
/*     */       
/* 112 */       } catch (Exception e) {
/* 113 */         System.out.println(e);
/*     */       } 
/*     */     } 
/* 116 */     return sudto;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\xianshangylzy\ybzrupload\UploadTableVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
