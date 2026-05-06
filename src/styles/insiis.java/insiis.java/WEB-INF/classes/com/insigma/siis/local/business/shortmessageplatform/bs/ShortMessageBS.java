/*     */ package WEB.com.insigma.siis.local.business.shortmessageplatform.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.shortmessageplatform.bs.ShortMessageDTO;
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
/*     */ public class ShortMessageBS
/*     */   extends BSSupport
/*     */ {
/*     */   public void saveSmdf(ShortMessageDTO dto) throws AppException {
/*  29 */     HBSession session = HBUtil.getHBSession();
/*  30 */     CallableStatement proc = null;
/*     */     
/*     */     try {
/*  33 */       proc = session
/*  34 */         .connection()
/*  35 */         .prepareCall(
/*  36 */           "{ call SBP_SHORTMESSAGE.p_sendpolicy(?,?,?,?,?) }");
/*  37 */       proc.setString(1, dto.getSourceaddr());
/*  38 */       proc.setString(2, dto.getAae005());
/*  39 */       proc.setString(3, dto.getContent());
/*  40 */       proc.setString(4, dto.getSbtype());
/*  41 */       proc.setLong(5, dto.getAac001().longValue());
/*  42 */       proc.execute();
/*  43 */       session.flush();
/*  44 */     } catch (SQLException e) {
/*  45 */       throw new AppException("淇濆瓨鐭俊寰呭彂琛ㄥけ璐?, e);
/*     */     } finally {
/*     */       try {
/*  48 */         if (proc != null)
/*  49 */           proc.close(); 
/*  50 */       } catch (SQLException ex) {
/*  51 */         throw new AppException("", ex);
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
/*     */   
/*     */   public void saveSmdf1(ShortMessageDTO dto) throws AppException {
/*  64 */     HBSession session = HBUtil.getHBSession();
/*  65 */     CallableStatement proc = null;
/*     */ 
/*     */     
/*     */     try {
/*  69 */       proc = session
/*  70 */         .connection()
/*  71 */         .prepareCall(
/*  72 */           "{ call SBP_SHORTMESSAGE.p_sendpolicy(?,?,?,?,?) }");
/*  73 */       proc.setString(1, dto.getSourceaddr());
/*  74 */       proc.setString(2, dto.getAae005());
/*  75 */       proc.setString(3, dto.getContent());
/*  76 */       proc.setString(4, dto.getSbtype());
/*  77 */       proc.setLong(5, dto.getAac001().longValue());
/*     */       
/*  79 */       proc.execute();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*  85 */       session.flush();
/*  86 */     } catch (SQLException e) {
/*  87 */       throw new AppException("淇濆瓨鐭俊寰呭彂琛ㄥけ璐?, e);
/*     */     } finally {
/*     */       try {
/*  90 */         if (proc != null)
/*  91 */           proc.close(); 
/*  92 */       } catch (SQLException ex) {
/*  93 */         throw new AppException("", ex);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void saveSmcyc(String sbtype, String sbname, Long sbid, Long sbcyc) throws AppException {
/* 103 */     HBSession session = HBUtil.getHBSession();
/* 104 */     CallableStatement proc = null;
/*     */     
/*     */     try {
/* 107 */       proc = session
/* 108 */         .connection()
/* 109 */         .prepareCall(
/* 110 */           "{ call SBP_SHORTMESSAGE.p_sendImmediately(?,?,?,?) }");
/* 111 */       proc.setString(1, sbtype);
/* 112 */       proc.setString(2, sbname);
/* 113 */       proc.setLong(3, sbid.longValue());
/* 114 */       proc.setLong(4, sbcyc.longValue());
/*     */ 
/*     */       
/* 117 */       proc.execute();
/*     */ 
/*     */       
/* 120 */       session.flush();
/* 121 */     } catch (SQLException e) {
/* 122 */       throw new AppException("鍙戦€佺煭淇″け璐ワ紒", e);
/*     */     } finally {
/*     */       try {
/* 125 */         if (proc != null)
/* 126 */           proc.close(); 
/* 127 */       } catch (SQLException ex) {
/* 128 */         throw new AppException("", ex);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public String phoneNumber(String number) {
/* 136 */     String str = "1";
/*     */     try {
/* 138 */       if (number.length() == 0) {
/* 139 */         str = "鎵嬫満鍙风爜涓嶈兘涓虹┖锛?;
/* 140 */         return str;
/*     */       } 
/*     */       
/* 143 */       if (number.length() != 11) {
/* 144 */         str = "鎵嬫満鍙风爜浣嶆暟姝ｇ‘锛?;
/* 145 */         return str;
/*     */       } 
/*     */       
/* 148 */       Long.parseLong(number);
/* 149 */     } catch (NumberFormatException e) {
/* 150 */       str = "鎵嬫満鍙风爜涓惈闈炴硶瀛楃锛?;
/* 151 */       return str;
/*     */     } 
/*     */ 
/*     */     
/* 155 */     return str;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\shortmessageplatform\bs\ShortMessageBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
