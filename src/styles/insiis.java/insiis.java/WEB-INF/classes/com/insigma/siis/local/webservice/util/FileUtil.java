/*     */ package WEB.com.insigma.siis.local.webservice.util;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import java.io.File;
/*     */ import java.io.FileWriter;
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
/*     */ 
/*     */ 
/*     */ public class FileUtil
/*     */ {
/*     */   public static String getBasePath() {
/*  25 */     String path = "";
/*  26 */     if (System.getProperty("os.name").toUpperCase().indexOf("WINDOWS") != -1) {
/*     */ 
/*     */       
/*  29 */       File fdir = new File(File.separator);
/*  30 */       String strFile = "CZINTERFACE";
/*  31 */       File f = new File(fdir, strFile);
/*  32 */       if (!f.exists()) {
/*  33 */         f.mkdir();
/*     */       }
/*     */       
/*  36 */       path = "D:" + File.separator + File.separator + "CZINTERFACE" + File.separator;
/*     */     }
/*     */     else {
/*     */       
/*  40 */       File f = new File(String.valueOf(com.insigma.siis.local.webservice.util.FileUtil.class.getResource("/").getPath()) + 
/*  41 */           "/CZINTERFACE");
/*  42 */       if (!f.exists()) {
/*  43 */         f.mkdir();
/*     */       }
/*  45 */       path = String.valueOf(com.insigma.siis.local.webservice.util.FileUtil.class.getResource("/").getPath()) + "/CZINTERFACE/";
/*     */     } 
/*  47 */     return path;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static boolean createFile(String destFileName) throws AppException {
/*  57 */     File file = new File(destFileName);
/*  58 */     if (file.exists()) {
/*  59 */       throw new AppException("鍒涘缓鍗曚釜鏂囦欢" + destFileName + "澶辫触锛岀洰鏍囨枃浠跺凡瀛樺湪锛?);
/*     */     }
/*  61 */     if (destFileName.endsWith(File.separator)) {
/*  62 */       throw new AppException("鍒涘缓鍗曚釜鏂囦欢" + destFileName + "澶辫触锛岀洰鏍囨枃浠朵笉鑳戒负鐩綍锛?);
/*     */     }
/*     */     
/*  65 */     if (!file.getParentFile().exists())
/*     */     {
/*  67 */       if (!file.getParentFile().mkdirs()) {
/*  68 */         throw new AppException("鍒涘缓鐩爣鏂囦欢鎵€鍦ㄧ洰褰曞け璐ワ紒");
/*     */       }
/*     */     }
/*     */     
/*     */     try {
/*  73 */       if (!file.createNewFile()) {
/*  74 */         throw new AppException("鍒涘缓鍗曚釜鏂囦欢" + destFileName + "澶辫触锛?);
/*     */       }
/*  76 */     } catch (IOException e) {
/*  77 */       throw new AppException("鍒涘缓鍗曚釜鏂囦欢" + destFileName + "澶辫触锛? + 
/*  78 */           e.getMessage());
/*     */     } 
/*  80 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static boolean deleteFile(String destFileName) throws AppException {
/*  91 */     File file = new File(destFileName.toString());
/*  92 */     if (!file.exists()) {
/*  93 */       return true;
/*     */     }
/*     */     try {
/*  96 */       if (!file.delete()) {
/*  97 */         return true;
/*     */       }
/*  99 */     } catch (Exception e) {
/* 100 */       return true;
/*     */     } 
/* 102 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static boolean createDir(String destDirName) throws AppException {
/* 112 */     File dir = new File(destDirName);
/* 113 */     if (dir.exists()) {
/* 114 */       throw new AppException("鍒涘缓鐩綍" + destDirName + "澶辫触锛岀洰鏍囩洰褰曞凡缁忓瓨鍦紒");
/*     */     }
/*     */     
/* 117 */     if (!destDirName.endsWith(File.separator)) {
/* 118 */       destDirName = String.valueOf(destDirName) + File.separator;
/*     */     }
/*     */     
/* 121 */     if (!dir.mkdirs()) {
/* 122 */       throw new AppException("鍒涘缓鐩綍" + destDirName + "澶辫触锛?);
/*     */     }
/* 124 */     return true;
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
/*     */   public static void deleteFolder(String folderPath) throws AppException {
/* 137 */     File dir = new File(folderPath);
/* 138 */     String[] tempList = dir.list();
/* 139 */     if (tempList.length > 0) {
/* 140 */       throw new AppException("鐩綍涓皻鏈夋枃浠讹紝璇峰厛鍒犻櫎锛?);
/*     */     }
/*     */     try {
/* 143 */       if (!dir.delete()) {
/* 144 */         throw new AppException("鍒犻櫎鏂囦欢澶? + folderPath + "澶辫触锛?);
/*     */       }
/* 146 */     } catch (Exception e) {
/* 147 */       throw new AppException("鍒犻櫎鏂囦欢澶规搷浣滃嚭閿欙紒");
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
/*     */   public static void delAllFile(String path) throws AppException {
/* 159 */     File dir = new File(path);
/* 160 */     if (!dir.exists()) {
/* 161 */       throw new AppException("鐩綍" + path + "涓嶅瓨鍦紒");
/*     */     }
/* 163 */     if (!dir.isDirectory()) {
/* 164 */       throw new AppException("浼犲叆" + path + "涓嶆槸鐩綍锛?);
/*     */     }
/* 166 */     String[] tempList = dir.list();
/* 167 */     File temp = null;
/* 168 */     for (int i = 0; i < tempList.length; i++) {
/* 169 */       if (path.endsWith(File.separator)) {
/* 170 */         temp = new File(String.valueOf(path) + tempList[i]);
/*     */       } else {
/* 172 */         temp = new File(String.valueOf(path) + File.separator + tempList[i]);
/*     */       } 
/* 174 */       if (temp.isFile() && 
/* 175 */         !temp.delete()) {
/* 176 */         throw new AppException("鍒犻櫎鏂囦欢" + temp.getPath() + "澶辫触锛?);
/*     */       }
/*     */       
/* 179 */       if (temp.isDirectory()) {
/* 180 */         delAllFile(String.valueOf(path) + File.separator + tempList[i]);
/* 181 */         deleteFolder(String.valueOf(path) + File.separator + tempList[i]);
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
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void contentToTxt(String filePath, String content) throws AppException {
/*     */     try {
/* 199 */       File file = new File(filePath);
/* 200 */       FileWriter writer = new FileWriter(file, true);
/*     */       
/* 202 */       writer.write(String.valueOf(content) + System.getProperty("line.separator"));
/* 203 */       writer.close();
/* 204 */     } catch (Exception e) {
/* 205 */       throw new AppException("杩藉姞鍐欏叆鏂囦欢鍙戠敓寮傚父锛?);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void main(String[] args) throws AppException, IOException {
/* 214 */     String dirName = "D:/ftp/temp";
/*     */ 
/*     */     
/* 217 */     String fileName = String.valueOf(dirName) + "/tempFile.txt";
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\webservic\\util\FileUtil.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
