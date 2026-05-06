/*     */ package WEB.com.insigma.siis.local.business.pdfmaker;
/*     */ 
/*     */ import java.io.ByteArrayOutputStream;
/*     */ import java.io.File;
/*     */ import java.io.FileInputStream;
/*     */ import java.io.FileNotFoundException;
/*     */ import java.io.IOException;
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
/*     */ public class FileHelper
/*     */ {
/*     */   public static String getExtensionName(String filename) {
/*  24 */     if (filename != null && filename.length() > 0) {
/*  25 */       int dot = filename.lastIndexOf('.');
/*  26 */       if (dot > -1 && dot < filename.length() - 1) {
/*  27 */         return filename.substring(dot + 1);
/*     */       }
/*     */     } 
/*  30 */     return filename;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static String resolvePath(String path) {
/*  40 */     path = path.replace("\\", "/");
/*  41 */     int idxLastSlash = path.lastIndexOf("/");
/*  42 */     if (path.length() != idxLastSlash + 1) {
/*  43 */       path = String.valueOf(path) + "/";
/*     */     }
/*  45 */     return path;
/*     */   }
/*     */ 
/*     */   
/*     */   public static byte[] readFileToByteArray(String filePath) throws Exception {
/*  50 */     byte[] buffer = (byte[])null;
/*  51 */     FileInputStream fis = null;
/*  52 */     ByteArrayOutputStream bos = null;
/*     */     try {
/*  54 */       File file = new File(filePath);
/*  55 */       fis = new FileInputStream(file);
/*  56 */       bos = new ByteArrayOutputStream(1000);
/*  57 */       byte[] b = new byte[1024];
/*     */       int n;
/*  59 */       while ((n = fis.read(b)) != -1) {
/*  60 */         bos.write(b, 0, n);
/*     */       }
/*  62 */       buffer = bos.toByteArray();
/*  63 */     } catch (FileNotFoundException e) {
/*  64 */       throw new Exception("鏈壘鍒版枃浠?" + filePath);
/*  65 */     } catch (IOException e) {
/*  66 */       throw new Exception("鏂囦欢杞崲涓篵yte[]澶辫触:" + e.getMessage());
/*     */     } finally {
/*  68 */       if (fis != null) {
/*     */         try {
/*  70 */           fis.close();
/*  71 */         } catch (IOException iOException) {}
/*     */       }
/*     */       
/*  74 */       if (bos != null) {
/*     */         try {
/*  76 */           bos.close();
/*  77 */         } catch (IOException iOException) {}
/*     */       }
/*     */     } 
/*     */     
/*  81 */     return buffer;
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
/*     */   public static String getFileNameNoEx(String filename) {
/*  97 */     if (filename != null && filename.length() > 0) {
/*  98 */       int dot = filename.lastIndexOf('.');
/*  99 */       if (dot > -1 && dot < filename.length()) {
/* 100 */         return filename.substring(0, dot);
/*     */       }
/*     */     } 
/* 103 */     return filename;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static String getFileNameByUrl(String fileUrl) {
/* 109 */     if (fileUrl != null && fileUrl.length() > 0) {
/* 110 */       int dot = fileUrl.lastIndexOf('?');
/* 111 */       if (dot > -1 && dot < fileUrl.length()) {
/* 112 */         return fileUrl.substring(fileUrl.substring(0, dot)
/* 113 */             .lastIndexOf('/') + 1, dot);
/*     */       }
/*     */     } 
/* 116 */     return fileUrl;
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
/*     */   public static String resolveResourceFilePath(String resourceFilePath) throws Exception {
/*     */     try {
/* 137 */       return com.insigma.siis.local.business.pdfmaker.FileHelper.class.getResource(resourceFilePath).getPath();
/* 138 */     } catch (Exception e) {
/* 139 */       throw new Exception("鏂囦欢涓嶅瓨鍦?);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\pdfmaker\FileHelper.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
