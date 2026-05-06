/*     */ package WEB.com.insigma.siis.local.business.civilcheckmgmt.flowinfo;
/*     */ 
/*     */ import java.io.BufferedReader;
/*     */ import java.io.IOException;
/*     */ import java.io.InputStream;
/*     */ import java.io.InputStreamReader;
/*     */ import java.net.SocketException;
/*     */ import java.text.ParseException;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import org.apache.commons.net.ftp.FTPClient;
/*     */ import org.apache.commons.net.ftp.FTPFile;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class FtpUtils
/*     */ {
/*     */   private FTPClient ftpClient;
/*     */   private String fileName;
/*     */   private String strencoding;
/*  24 */   private String ip = "172.17.13.140";
/*  25 */   private String userName = "330411";
/*  26 */   private String userPwd = "1";
/*  27 */   private int port = 5607;
/*  28 */   private String path = "/send/";
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public FtpUtils() {
/*  34 */     reSet();
/*     */   }
/*     */ 
/*     */   
/*     */   public void reSet() {
/*  39 */     this.fileName = "1-dsr_hc_ck-330411-201707-1-170714085614.TXT";
/*  40 */     this.strencoding = "GBK";
/*  41 */     connectServer(this.ip, this.port, this.userName, this.userPwd, this.path);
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
/*     */   public void connectServer(String ip, int port, String userName, String userPwd, String path) {
/*  54 */     this.ftpClient = new FTPClient();
/*     */     
/*     */     try {
/*  57 */       this.ftpClient.connect(ip, port);
/*     */       
/*  59 */       this.ftpClient.login(userName, userPwd);
/*  60 */       if (path != null && path.length() > 0)
/*     */       {
/*  62 */         this.ftpClient.changeWorkingDirectory(path);
/*     */       }
/*  64 */     } catch (SocketException e) {
/*  65 */       e.printStackTrace();
/*  66 */     } catch (IOException e) {
/*  67 */       e.printStackTrace();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void closeServer() {
/*  75 */     if (this.ftpClient.isConnected()) {
/*     */       try {
/*  77 */         this.ftpClient.logout();
/*  78 */         this.ftpClient.disconnect();
/*  79 */       } catch (IOException e) {
/*  80 */         e.printStackTrace();
/*     */       } 
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<String> getFileList(String path) {
/*  91 */     List<String> fileLists = new ArrayList<String>();
/*     */     
/*  93 */     FTPFile[] ftpFiles = (FTPFile[])null;
/*     */     try {
/*  95 */       this.ftpClient.enterLocalPassiveMode();
/*  96 */       ftpFiles = this.ftpClient.listFiles(path);
/*  97 */     } catch (IOException e) {
/*  98 */       e.printStackTrace();
/*     */     } 
/* 100 */     for (int i = 0; ftpFiles != null && i < ftpFiles.length; i++) {
/* 101 */       FTPFile file = ftpFiles[i];
/* 102 */       if (file.isFile()) {
/* 103 */         fileLists.add(file.getName());
/*     */       }
/*     */     } 
/* 106 */     return fileLists;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String readFile() throws ParseException {
/* 116 */     InputStream ins = null;
/* 117 */     StringBuilder builder = null;
/*     */ 
/*     */     
/*     */     try {
/* 121 */       ins = this.ftpClient.retrieveFileStream(this.fileName);
/* 122 */       BufferedReader reader = new BufferedReader(new InputStreamReader(ins, this.strencoding));
/*     */       
/* 124 */       builder = new StringBuilder(150); String line;
/* 125 */       while ((line = reader.readLine()) != null) {
/* 126 */         System.out.println(line);
/* 127 */         builder.append(line);
/*     */       } 
/* 129 */       reader.close();
/* 130 */       if (ins != null) {
/* 131 */         ins.close();
/*     */       }
/*     */       
/* 134 */       this.ftpClient.getReply();
/* 135 */     } catch (IOException e) {
/* 136 */       e.printStackTrace();
/*     */     } 
/* 138 */     return builder.toString();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void deleteFile(String fileName) {
/*     */     try {
/* 146 */       this.ftpClient.deleteFile(fileName);
/* 147 */     } catch (IOException e) {
/* 148 */       e.printStackTrace();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void main(String[] args) throws ParseException {
/* 157 */     com.insigma.siis.local.business.civilcheckmgmt.flowinfo.FtpUtils ftp = new com.insigma.siis.local.business.civilcheckmgmt.flowinfo.FtpUtils();
/* 158 */     List<String> str = ftp.getFileList("/send/");
/* 159 */     System.out.println(str);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\civilcheckmgmt\flowinfo\FtpUtils.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
