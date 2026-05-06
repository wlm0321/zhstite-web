/*     */ package WEB.com.insigma.siis.local.business.shujujiaohuan;
/*     */ 
/*     */ import com.jcraft.jsch.Channel;
/*     */ import com.jcraft.jsch.ChannelSftp;
/*     */ import com.jcraft.jsch.JSch;
/*     */ import com.jcraft.jsch.Session;
/*     */ import com.jcraft.jsch.SftpATTRS;
/*     */ import com.jcraft.jsch.SftpException;
/*     */ import java.io.File;
/*     */ import java.io.FileInputStream;
/*     */ import java.io.FileNotFoundException;
/*     */ import java.io.FileOutputStream;
/*     */ import java.io.IOException;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Properties;
/*     */ import java.util.Vector;
/*     */ import org.apache.log4j.Logger;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class SFTPUtils
/*     */ {
/*  29 */   private static Logger log = Logger.getLogger(com.insigma.siis.local.business.shujujiaohuan.SFTPUtils.class.getName());
/*     */   private String host;
/*     */   private String username;
/*     */   private String password;
/*  33 */   private int port = 22;
/*  34 */   private ChannelSftp sftp = null;
/*  35 */   private Session sshSession = null;
/*     */ 
/*     */   
/*     */   public SFTPUtils() {}
/*     */   
/*     */   public SFTPUtils(String host, int port, String username, String password) {
/*  41 */     this.host = host;
/*  42 */     this.username = username;
/*  43 */     this.password = password;
/*  44 */     this.port = port;
/*     */   }
/*     */   
/*     */   public SFTPUtils(String host, String username, String password) {
/*  48 */     this.host = host;
/*  49 */     this.username = username;
/*  50 */     this.password = password;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void connect() {
/*     */     try {
/*  58 */       JSch jsch = new JSch();
/*  59 */       jsch.getSession(this.username, this.host, this.port);
/*  60 */       this.sshSession = jsch.getSession(this.username, this.host, this.port);
/*  61 */       if (log.isInfoEnabled()) {
/*  62 */         log.info("Session created.");
/*     */       }
/*  64 */       this.sshSession.setPassword(this.password);
/*  65 */       Properties sshConfig = new Properties();
/*  66 */       sshConfig.put("StrictHostKeyChecking", "no");
/*  67 */       this.sshSession.setConfig(sshConfig);
/*  68 */       this.sshSession.connect();
/*  69 */       if (log.isInfoEnabled()) {
/*  70 */         log.info("Session connected.");
/*     */       }
/*  72 */       Channel channel = this.sshSession.openChannel("sftp");
/*  73 */       channel.connect();
/*  74 */       if (log.isInfoEnabled()) {
/*  75 */         log.info("Opening Channel.");
/*     */       }
/*  77 */       this.sftp = (ChannelSftp)channel;
/*  78 */       if (log.isInfoEnabled()) {
/*  79 */         log.info("Connected to " + this.host + ".");
/*     */       }
/*  81 */     } catch (Exception e) {
/*  82 */       e.printStackTrace();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void disconnect() {
/*  90 */     if (this.sftp != null && 
/*  91 */       this.sftp.isConnected()) {
/*  92 */       this.sftp.disconnect();
/*  93 */       if (log.isInfoEnabled()) {
/*  94 */         log.info("sftp is closed already");
/*     */       }
/*     */     } 
/*     */     
/*  98 */     if (this.sshSession != null && 
/*  99 */       this.sshSession.isConnected()) {
/* 100 */       this.sshSession.disconnect();
/* 101 */       if (log.isInfoEnabled()) {
/* 102 */         log.info("sshSession is closed already");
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
/*     */   
/*     */   public List<String> batchDownLoadFile(String remotePath, String localPath, String fileFormat, String fileEndFormat, boolean del) {
/* 120 */     List<String> filenames = new ArrayList<String>();
/*     */     
/*     */     try {
/* 123 */       Vector v = listFiles(remotePath);
/*     */       
/* 125 */       if (v.size() > 0) {
/* 126 */         System.out.println("鏈澶勭悊鏂囦欢涓暟涓嶄负闆?寮€濮嬩笅杞?..fileSize=" + v.size());
/* 127 */         Iterator<ChannelSftp.LsEntry> it = v.iterator();
/* 128 */         while (it.hasNext()) {
/* 129 */           ChannelSftp.LsEntry entry = it.next();
/* 130 */           String filename = entry.getFilename();
/* 131 */           SftpATTRS attrs = entry.getAttrs();
/* 132 */           if (!attrs.isDir()) {
/* 133 */             boolean flag = false;
/* 134 */             String localFileName = String.valueOf(localPath) + filename;
/* 135 */             fileFormat = (fileFormat == null) ? "" : 
/* 136 */               fileFormat.trim();
/* 137 */             fileEndFormat = (fileEndFormat == null) ? "" : 
/* 138 */               fileEndFormat.trim();
/*     */             
/* 140 */             if (fileFormat.length() > 0 && 
/* 141 */               fileEndFormat.length() > 0) {
/* 142 */               if (filename.startsWith(fileFormat) && 
/* 143 */                 filename.endsWith(fileEndFormat)) {
/* 144 */                 flag = downloadFile(remotePath, filename, 
/* 145 */                     localPath, filename);
/* 146 */                 if (flag) {
/* 147 */                   filenames.add(localFileName);
/* 148 */                   if (flag && del)
/* 149 */                     deleteSFTP(remotePath, filename); 
/*     */                 } 
/*     */               }  continue;
/*     */             } 
/* 153 */             if (fileFormat.length() > 0 && 
/* 154 */               "".equals(fileEndFormat)) {
/* 155 */               if (filename.startsWith(fileFormat)) {
/* 156 */                 flag = downloadFile(remotePath, filename, 
/* 157 */                     localPath, filename);
/* 158 */                 if (flag) {
/* 159 */                   filenames.add(localFileName);
/* 160 */                   if (flag && del)
/* 161 */                     deleteSFTP(remotePath, filename); 
/*     */                 } 
/*     */               }  continue;
/*     */             } 
/* 165 */             if (fileEndFormat.length() > 0 && 
/* 166 */               "".equals(fileFormat)) {
/* 167 */               if (filename.endsWith(fileEndFormat)) {
/* 168 */                 flag = downloadFile(remotePath, filename, 
/* 169 */                     localPath, filename);
/* 170 */                 if (flag) {
/* 171 */                   filenames.add(localFileName);
/* 172 */                   if (flag && del)
/* 173 */                     deleteSFTP(remotePath, filename); 
/*     */                 } 
/*     */               } 
/*     */               continue;
/*     */             } 
/* 178 */             flag = downloadFile(remotePath, filename, 
/* 179 */                 localPath, filename);
/* 180 */             if (flag) {
/* 181 */               filenames.add(localFileName);
/* 182 */               if (flag && del) {
/* 183 */                 deleteSFTP(remotePath, filename);
/*     */               }
/*     */             } 
/*     */           } 
/*     */         } 
/*     */       } 
/*     */       
/* 190 */       if (log.isInfoEnabled()) {
/* 191 */         log.info("download file is success:remotePath=" + remotePath + 
/* 192 */             "and localPath=" + localPath + ",file size is" + 
/* 193 */             v.size());
/*     */       }
/* 195 */     } catch (SftpException e) {
/* 196 */       e.printStackTrace();
/*     */     } 
/*     */ 
/*     */     
/* 200 */     return filenames;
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
/*     */   public boolean downloadFile(String remotePath, String remoteFileName, String localPath, String localFileName) {
/* 214 */     FileOutputStream fieloutput = null;
/*     */     
/*     */     try {
/* 217 */       File file = new File(String.valueOf(localPath) + localFileName);
/*     */       
/* 219 */       fieloutput = new FileOutputStream(file);
/* 220 */       this.sftp.get(String.valueOf(remotePath) + remoteFileName, fieloutput);
/* 221 */       if (log.isInfoEnabled()) {
/* 222 */         log.info("===DownloadFile:" + remoteFileName + 
/* 223 */             " success from sftp.");
/*     */       }
/* 225 */       return true;
/* 226 */     } catch (FileNotFoundException e) {
/* 227 */       e.printStackTrace();
/* 228 */     } catch (SftpException e) {
/* 229 */       e.printStackTrace();
/*     */     } finally {
/* 231 */       if (fieloutput != null) {
/*     */         try {
/* 233 */           fieloutput.close();
/* 234 */         } catch (IOException e) {
/* 235 */           e.printStackTrace();
/*     */         } 
/*     */       }
/*     */     } 
/* 239 */     return false;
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
/*     */   public boolean uploadFile(String remotePath, String remoteFileName, String localPath, String localFileName) {
/* 253 */     FileInputStream in = null;
/*     */     try {
/* 255 */       createDir(remotePath);
/* 256 */       File file = new File(String.valueOf(localPath) + localFileName);
/* 257 */       in = new FileInputStream(file);
/* 258 */       this.sftp.put(in, remoteFileName);
/* 259 */       return true;
/* 260 */     } catch (FileNotFoundException e) {
/* 261 */       e.printStackTrace();
/* 262 */     } catch (SftpException e) {
/* 263 */       e.printStackTrace();
/*     */     } finally {
/* 265 */       if (in != null) {
/*     */         try {
/* 267 */           in.close();
/* 268 */         } catch (IOException e) {
/* 269 */           e.printStackTrace();
/*     */         } 
/*     */       }
/*     */     } 
/* 273 */     return false;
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
/*     */   public boolean bacthUploadFile(String remotePath, String localPath, boolean del) {
/*     */     try {
/* 287 */       connect();
/* 288 */       File file = new File(localPath);
/* 289 */       File[] files = file.listFiles();
/* 290 */       for (int i = 0; i < files.length; i++) {
/* 291 */         if (files[i].isFile() && 
/* 292 */           files[i].getName().indexOf("bak") == -1 && 
/* 293 */           uploadFile(remotePath, files[i].getName(), 
/* 294 */             localPath, files[i].getName())) {
/* 295 */           if (del) {
/* 296 */             deleteFile(String.valueOf(localPath) + files[i].getName());
/*     */           }
/*     */         }
/*     */       } 
/* 300 */       if (log.isInfoEnabled()) {
/* 301 */         log.info("upload file is success:remotePath=" + remotePath + 
/* 302 */             "and localPath=" + localPath + ",file size is " + 
/* 303 */             files.length);
/*     */       }
/* 305 */       return true;
/* 306 */     } catch (Exception e) {
/* 307 */       e.printStackTrace();
/*     */     } finally {
/* 309 */       disconnect();
/*     */     } 
/* 311 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean deleteFile(String filePath) {
/* 321 */     File file = new File(filePath);
/* 322 */     if (!file.exists()) {
/* 323 */       return false;
/*     */     }
/* 325 */     if (!file.isFile()) {
/* 326 */       return false;
/*     */     }
/* 328 */     boolean rs = file.delete();
/* 329 */     if (rs && log.isInfoEnabled()) {
/* 330 */       log.info("delete file success from local.");
/*     */     }
/* 332 */     return rs;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean createDir(String createpath) {
/*     */     try {
/* 343 */       if (isDirExist(createpath)) {
/* 344 */         this.sftp.cd(createpath);
/* 345 */         return true;
/*     */       } 
/* 347 */       String[] pathArry = createpath.split("/");
/* 348 */       StringBuffer filePath = new StringBuffer("/"); byte b; int i; String[] arrayOfString1;
/* 349 */       for (i = (arrayOfString1 = pathArry).length, b = 0; b < i; ) { String path = arrayOfString1[b];
/* 350 */         if (!path.equals("")) {
/*     */ 
/*     */           
/* 353 */           filePath.append(String.valueOf(path) + "/");
/* 354 */           if (isDirExist(filePath.toString())) {
/* 355 */             this.sftp.cd(filePath.toString());
/*     */           } else {
/*     */             
/* 358 */             this.sftp.mkdir(filePath.toString());
/*     */             
/* 360 */             this.sftp.cd(filePath.toString());
/*     */           } 
/*     */         }  b++; }
/* 363 */        this.sftp.cd(createpath);
/* 364 */       return true;
/* 365 */     } catch (SftpException e) {
/* 366 */       e.printStackTrace();
/*     */       
/* 368 */       return false;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isDirExist(String directory) {
/* 378 */     boolean isDirExistFlag = false;
/*     */     try {
/* 380 */       SftpATTRS sftpATTRS = this.sftp.lstat(directory);
/* 381 */       isDirExistFlag = true;
/* 382 */       return sftpATTRS.isDir();
/* 383 */     } catch (Exception e) {
/* 384 */       if (e.getMessage().toLowerCase().equals("no such file")) {
/* 385 */         isDirExistFlag = false;
/*     */       }
/*     */       
/* 388 */       return isDirExistFlag;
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
/*     */   public void deleteSFTP(String directory, String deleteFile) {
/*     */     try {
/* 401 */       this.sftp.rm(String.valueOf(directory) + deleteFile);
/* 402 */       if (log.isInfoEnabled()) {
/* 403 */         log.info("delete file success from sftp.");
/*     */       }
/* 405 */     } catch (Exception e) {
/* 406 */       e.printStackTrace();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void mkdirs(String path) {
/* 416 */     File f = new File(path);
/* 417 */     String fs = f.getParent();
/* 418 */     f = new File(fs);
/* 419 */     if (!f.exists()) {
/* 420 */       f.mkdirs();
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
/*     */   public Vector listFiles(String directory) throws SftpException {
/* 433 */     return this.sftp.ls(directory);
/*     */   }
/*     */   
/*     */   public String getHost() {
/* 437 */     return this.host;
/*     */   }
/*     */   
/*     */   public void setHost(String host) {
/* 441 */     this.host = host;
/*     */   }
/*     */   
/*     */   public String getUsername() {
/* 445 */     return this.username;
/*     */   }
/*     */   
/*     */   public void setUsername(String username) {
/* 449 */     this.username = username;
/*     */   }
/*     */   
/*     */   public String getPassword() {
/* 453 */     return this.password;
/*     */   }
/*     */   
/*     */   public void setPassword(String password) {
/* 457 */     this.password = password;
/*     */   }
/*     */   
/*     */   public int getPort() {
/* 461 */     return this.port;
/*     */   }
/*     */   
/*     */   public void setPort(int port) {
/* 465 */     this.port = port;
/*     */   }
/*     */   
/*     */   public ChannelSftp getSftp() {
/* 469 */     return this.sftp;
/*     */   }
/*     */   
/*     */   public void setSftp(ChannelSftp sftp) {
/* 473 */     this.sftp = sftp;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\shujujiaohuan\SFTPUtils.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
