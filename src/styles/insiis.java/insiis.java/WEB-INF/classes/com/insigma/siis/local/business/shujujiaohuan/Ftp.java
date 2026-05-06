/*     */ package WEB.com.insigma.siis.local.business.shujujiaohuan;
/*     */ 
/*     */ import java.io.DataInputStream;
/*     */ import java.io.File;
/*     */ import java.io.FileInputStream;
/*     */ import java.io.FileOutputStream;
/*     */ import java.io.IOException;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import sun.net.TelnetInputStream;
/*     */ import sun.net.TelnetOutputStream;
/*     */ import sun.net.ftp.FtpClient;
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
/*     */ public class Ftp
/*     */ {
/*     */   private String localfilename;
/*     */   private String remotefilename;
/*     */   private FtpClient ftpClient;
/*     */   
/*     */   public void connectServer(String ip, int port, String user, String password, String path) {
/*     */     try {
/*  53 */       this.ftpClient = new FtpClient();
/*  54 */       this.ftpClient.openServer(ip, port);
/*     */ 
/*     */ 
/*     */       
/*  58 */       this.ftpClient.login(user, password);
/*     */       
/*  60 */       this.ftpClient.binary();
/*  61 */       System.out.println("login success!");
/*  62 */       if (path.length() != 0)
/*     */       {
/*  64 */         this.ftpClient.cd(path);
/*     */       }
/*  66 */       this.ftpClient.binary();
/*  67 */     } catch (IOException ex) {
/*  68 */       ex.printStackTrace();
/*  69 */       throw new RuntimeException(ex);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void closeConnect() {
/*     */     try {
/*  79 */       this.ftpClient.closeServer();
/*  80 */       System.out.println("disconnect success");
/*  81 */     } catch (IOException ex) {
/*  82 */       System.out.println("not disconnect");
/*  83 */       ex.printStackTrace();
/*  84 */       throw new RuntimeException(ex);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void upload(String localFile, String remoteFile) {
/*  95 */     this.localfilename = localFile;
/*  96 */     this.remotefilename = remoteFile;
/*  97 */     TelnetOutputStream os = null;
/*  98 */     FileInputStream is = null;
/*     */     
/*     */     try {
/* 101 */       os = this.ftpClient.put(this.remotefilename);
/*     */       
/* 103 */       File file_in = new File(this.localfilename);
/* 104 */       is = new FileInputStream(file_in);
/*     */       
/* 106 */       byte[] bytes = new byte[1024];
/*     */       int c;
/* 108 */       while ((c = is.read(bytes)) != -1) {
/* 109 */         os.write(bytes, 0, c);
/*     */       }
/* 111 */       System.out.println("upload success");
/* 112 */     } catch (IOException ex) {
/* 113 */       System.out.println("not upload");
/* 114 */       ex.printStackTrace();
/* 115 */       throw new RuntimeException(ex);
/*     */     } finally {
/*     */       try {
/* 118 */         if (is != null) {
/* 119 */           is.close();
/*     */         }
/* 121 */       } catch (IOException e) {
/* 122 */         e.printStackTrace();
/*     */       } finally {
/*     */         try {
/* 125 */           if (os != null) {
/* 126 */             os.close();
/*     */           }
/* 128 */         } catch (IOException e) {
/* 129 */           e.printStackTrace();
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   public List download(String path) throws IOException {
/* 136 */     List<String> list = new ArrayList();
/* 137 */     DataInputStream dis = new DataInputStream(this.ftpClient.nameList(path));
/* 138 */     String filename = "";
/* 139 */     while ((filename = dis.readLine()) != null)
/*     */     {
/* 141 */       list.add(filename);
/*     */     }
/* 143 */     return list;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void download(String remoteFile, String localFile) {
/* 153 */     TelnetInputStream is = null;
/* 154 */     FileOutputStream os = null;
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
/*     */     try {
/* 170 */       is = this.ftpClient.get(remoteFile);
/* 171 */       File file_in = new File(localFile);
/* 172 */       os = new FileOutputStream(file_in);
/* 173 */       byte[] bytes = new byte[1024];
/*     */       int c;
/* 175 */       while ((c = is.read(bytes)) != -1) {
/* 176 */         os.write(bytes, 0, c);
/*     */       }
/*     */       
/* 179 */       System.out.println("download success");
/* 180 */     } catch (IOException ex) {
/* 181 */       System.out.println("not download");
/* 182 */       ex.printStackTrace();
/* 183 */       throw new RuntimeException(ex);
/*     */     } finally {
/*     */       try {
/* 186 */         if (is != null) {
/* 187 */           is.close();
/*     */         }
/* 189 */       } catch (IOException e) {
/* 190 */         e.printStackTrace();
/*     */       } finally {
/*     */         try {
/* 193 */           if (os != null) {
/* 194 */             os.close();
/*     */           }
/* 196 */         } catch (IOException e) {
/* 197 */           e.printStackTrace();
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void main(String[] args) throws IOException {
/* 204 */     com.insigma.siis.local.business.shujujiaohuan.Ftp fu = new com.insigma.siis.local.business.shujujiaohuan.Ftp();
/* 205 */     fu.connectServer("10.82.21.34", 22, "weblogic", "weblogic", "/home/weblogic/ftp");
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\shujujiaohuan\Ftp.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
