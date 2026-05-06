/*     */ package WEB.com.insigma.siis.local.business.civilcheckmgmt.flowinfo;
/*     */ 
/*     */ import java.io.BufferedReader;
/*     */ import java.io.File;
/*     */ import java.io.FileInputStream;
/*     */ import java.io.FileOutputStream;
/*     */ import java.io.IOException;
/*     */ import java.io.InputStreamReader;
/*     */ import java.io.PrintWriter;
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
/*     */ public class CreateTxt
/*     */ {
/*     */   private static String filenameTemp;
/*     */   
/*     */   public boolean creatTxtFile(String name) throws IOException {
/*  31 */     boolean flag = false;
/*  32 */     filenameTemp = String.valueOf(name) + ".txt";
/*  33 */     File filename = new File(filenameTemp);
/*  34 */     if (!filename.exists()) {
/*  35 */       filename.createNewFile();
/*  36 */       flag = true;
/*     */     } 
/*  38 */     return flag;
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
/*     */   public boolean writeTxtFile(String newStr) throws IOException {
/*  50 */     boolean flag = false;
/*  51 */     String filein = String.valueOf(newStr) + "\r\n";
/*  52 */     String temp = "";
/*     */     
/*  54 */     FileInputStream fis = null;
/*  55 */     InputStreamReader isr = null;
/*  56 */     BufferedReader br = null;
/*     */     
/*  58 */     FileOutputStream fos = null;
/*  59 */     PrintWriter pw = null;
/*     */     
/*     */     try {
/*  62 */       File file = new File(filenameTemp);
/*     */       
/*  64 */       fis = new FileInputStream(file);
/*  65 */       isr = new InputStreamReader(fis);
/*  66 */       br = new BufferedReader(isr);
/*  67 */       StringBuffer buf = new StringBuffer();
/*     */ 
/*     */       
/*  70 */       for (int j = 1; (temp = br.readLine()) != null; j++) {
/*  71 */         buf = buf.append(temp);
/*     */ 
/*     */         
/*  74 */         buf = buf.append(System.getProperty("line.separator"));
/*     */       } 
/*  76 */       buf.append(filein);
/*     */       
/*  78 */       fos = new FileOutputStream(file);
/*  79 */       pw = new PrintWriter(fos);
/*  80 */       pw.write(buf.toString().toCharArray());
/*  81 */       pw.flush();
/*  82 */       flag = true;
/*  83 */     } catch (IOException e1) {
/*  84 */       throw e1;
/*     */     } finally {
/*  86 */       if (pw != null) {
/*  87 */         pw.close();
/*     */       }
/*  89 */       if (fos != null) {
/*  90 */         fos.close();
/*     */       }
/*  92 */       if (br != null) {
/*  93 */         br.close();
/*     */       }
/*  95 */       if (isr != null) {
/*  96 */         isr.close();
/*     */       }
/*  98 */       if (fis != null) {
/*  99 */         fis.close();
/*     */       }
/*     */     } 
/* 102 */     return flag;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\civilcheckmgmt\flowinfo\CreateTxt.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
