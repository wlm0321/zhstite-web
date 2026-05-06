/*    */ package WEB.com.insigma.siis.local.business.shujujiaohuan;
/*    */ 
/*    */ import java.io.File;
/*    */ import java.io.FileInputStream;
/*    */ import java.io.FileOutputStream;
/*    */ import java.util.zip.ZipEntry;
/*    */ import java.util.zip.ZipOutputStream;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class CompressBook1
/*    */ {
/* 15 */   static byte[] buffer = new byte[2048];
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public Boolean yasuo(String a, String b) throws Exception {
/* 32 */     File inputDir = new File(a);
/*    */     
/* 34 */     FileOutputStream fos = new FileOutputStream(b);
/*    */     
/* 36 */     ZipOutputStream zos = new ZipOutputStream(fos);
/*    */     
/* 38 */     zip(inputDir.listFiles(), "", zos);
/*    */     
/* 40 */     zos.close();
/* 41 */     return Boolean.valueOf(true);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void zip(File[] files, String baseFolder, ZipOutputStream zos) throws Exception {
/* 47 */     FileInputStream fis = null;
/*    */     
/* 49 */     ZipEntry entry = null;
/*    */     
/* 51 */     int count = 0; byte b; int i; File[] arrayOfFile;
/* 52 */     for (i = (arrayOfFile = files).length, b = 0; b < i; ) { File file = arrayOfFile[b];
/* 53 */       if (file.isDirectory()) {
/*    */         
/* 55 */         zip(file.listFiles(), String.valueOf(file.getName()) + File.separator, zos);
/*    */       } else {
/*    */         
/* 58 */         entry = new ZipEntry(String.valueOf(baseFolder) + file.getName());
/*    */         
/* 60 */         zos.putNextEntry(entry);
/* 61 */         fis = new FileInputStream(file);
/*    */         
/* 63 */         while ((count = fis.read(buffer, 0, buffer.length)) != -1)
/*    */         {
/* 65 */           zos.write(buffer, 0, count);
/*    */         }
/*    */       } 
/*    */       b++; }
/*    */   
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\shujujiaohuan\CompressBook1.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
