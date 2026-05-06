/*     */ package WEB.com.insigma.siis.local.webservice.util;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.feishuijiekou.entity.Czdz01;
/*     */ import com.insigma.siis.local.business.feishuijiekou.entity.Czdz02;
/*     */ import com.insigma.siis.local.business.feishuijiekou.entity.Czdz03;
/*     */ import com.insigma.siis.local.webservice.dto.duizhang.APP_PAYDTO;
/*     */ import com.insigma.siis.local.webservice.dto.duizhang.DetailDTO;
/*     */ import com.insigma.siis.local.webservice.dto.duizhang.PAY_INFODTO;
/*     */ import com.insigma.siis.local.webservice.dto.duizhang.ProjectDTO;
/*     */ import com.insigma.siis.local.webservice.dto.duizhang.RootResponseDTO;
/*     */ import com.insigma.siis.local.webservice.util.FileUtil;
/*     */ import com.insigma.siis.local.webservice.util.JXUtil;
/*     */ import java.io.BufferedReader;
/*     */ import java.io.DataInputStream;
/*     */ import java.io.File;
/*     */ import java.io.FileInputStream;
/*     */ import java.io.FileOutputStream;
/*     */ import java.io.IOException;
/*     */ import java.io.InputStreamReader;
/*     */ import java.io.Reader;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import sun.net.TelnetInputStream;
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
/*     */ public class FTPUtil
/*     */ {
/*     */   private FtpClient ftpClient;
/*     */   
/*     */   public void connectServer(String ip, int port, String user, String password, String path) {
/*     */     try {
/*  51 */       this.ftpClient = new FtpClient();
/*  52 */       this.ftpClient.openServer(ip, port);
/*     */ 
/*     */ 
/*     */       
/*  56 */       this.ftpClient.login(user, password);
/*     */       
/*  58 */       this.ftpClient.binary();
/*  59 */       System.out.println("login success!");
/*  60 */       if (path.length() != 0)
/*     */       {
/*  62 */         this.ftpClient.cd(path);
/*     */       }
/*  64 */       this.ftpClient.binary();
/*  65 */     } catch (IOException ex) {
/*  66 */       ex.printStackTrace();
/*  67 */       throw new RuntimeException(ex);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void closeConnect() {
/*     */     try {
/*  77 */       this.ftpClient.closeServer();
/*  78 */       System.out.println("disconnect success");
/*  79 */     } catch (IOException ex) {
/*  80 */       System.out.println("not disconnect");
/*  81 */       ex.printStackTrace();
/*  82 */       throw new RuntimeException(ex);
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
/*     */   public String getFtpFilePath(String batchno, String funName) {
/*  94 */     String ftpPath = "";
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
/* 108 */     ftpPath = "330400/";
/* 109 */     return ftpPath;
/*     */   }
/*     */   
/*     */   public List<String> getFtpFileList(String ftpPath) throws AppException {
/* 113 */     List<String> list = new ArrayList();
/* 114 */     String truePath = "/" + ftpPath;
/*     */     try {
/* 116 */       DataInputStream dis = new DataInputStream(this.ftpClient.nameList(truePath));
/* 117 */       String filename = "";
/* 118 */       while ((filename = dis.readLine()) != null)
/*     */       {
/* 120 */         list.add(filename);
/*     */       }
/* 122 */     } catch (Exception e) {
/* 123 */       throw new AppException("鑾峰彇FTP鏂囦欢鐩綍鍑洪敊锛?);
/*     */     } 
/* 125 */     return list;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void download(String remoteFile, String localFile) {
/* 134 */     TelnetInputStream is = null;
/* 135 */     FileOutputStream os = null;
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
/* 151 */       is = this.ftpClient.get("/" + remoteFile);
/* 152 */       File file_in = new File(localFile);
/* 153 */       os = new FileOutputStream(file_in);
/* 154 */       byte[] bytes = new byte[1024];
/*     */       int c;
/* 156 */       while ((c = is.read(bytes)) != -1) {
/* 157 */         os.write(bytes, 0, c);
/*     */       }
/*     */       
/* 160 */       System.out.println("download success");
/* 161 */     } catch (IOException ex) {
/* 162 */       System.out.println("not download");
/* 163 */       ex.printStackTrace();
/* 164 */       throw new RuntimeException(ex);
/*     */     } finally {
/*     */       try {
/* 167 */         if (is != null) {
/* 168 */           is.close();
/*     */         }
/* 170 */       } catch (IOException e) {
/* 171 */         e.printStackTrace();
/*     */       } finally {
/*     */         try {
/* 174 */           if (os != null) {
/* 175 */             os.close();
/*     */           }
/* 177 */         } catch (IOException e) {
/* 178 */           e.printStackTrace();
/*     */         } 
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
/*     */   public boolean doReceiveFtpFiles(String tradeid, String aae002a, String aae002b, String senddate, String funName) throws AppException {
/* 195 */     String localPath = FileUtil.getBasePath();
/*     */     
/* 197 */     String ftpPath = getFtpFilePath(senddate, funName);
/*     */     
/* 199 */     com.insigma.siis.local.webservice.util.FTPUtil ft = new com.insigma.siis.local.webservice.util.FTPUtil();
/* 200 */     ft.connectServer("59.202.26.2", 
/* 201 */         21, 
/* 202 */         "jxshebao", 
/* 203 */         "jxshebao@jxshebao", 
/* 204 */         ftpPath);
/*     */     
/* 206 */     System.out.println("localPath::" + localPath);
/* 207 */     System.out.println("ftpPath::" + ftpPath);
/*     */     
/* 209 */     List<String> fileList = ft.getFtpFileList(ftpPath);
/* 210 */     ft.closeConnect();
/* 211 */     if (fileList.size() <= 0) {
/* 212 */       throw new AppException("璇ユ棩鏈熸湭鐢熸垚瀵硅处鏂囦欢锛?);
/*     */     }
/*     */ 
/*     */     
/* 216 */     for (int i = 0; i < fileList.size(); i++) {
/*     */ 
/*     */       
/* 219 */       String[] details = ((String)fileList.get(i)).toString().split(".xml");
/* 220 */       String rqdate = details[0].substring(17, details[0].toString().length() - 4);
/* 221 */       if (Long.parseLong(rqdate) >= Long.parseLong(aae002a) && Long.parseLong(rqdate) <= Long.parseLong(aae002b)) {
/* 222 */         String receiveinfo = "";
/* 223 */         String ftpFile = String.valueOf(ftpPath) + (String)fileList.get(i);
/* 224 */         String localFile = String.valueOf(localPath) + (String)fileList.get(i);
/* 225 */         ft.connectServer("59.202.26.2", 
/* 226 */             21, 
/* 227 */             "jxshebao", 
/* 228 */             "jxshebao@jxshebao", 
/* 229 */             ftpPath);
/* 230 */         ft.download(ftpFile, localFile);
/*     */         
/* 232 */         String[] codes = (String[])null;
/* 233 */         StringBuffer temp = new StringBuffer();
/* 234 */         FileInputStream inFile = null;
/* 235 */         FileInputStream inFilebuff = null;
/*     */         try {
/* 237 */           inFile = new FileInputStream(localFile);
/* 238 */           Reader rd = new InputStreamReader(inFile, "GBK");
/* 239 */           int c = 0;
/* 240 */           while ((c = rd.read()) != -1) {
/* 241 */             temp.append((char)c);
/*     */           }
/* 243 */           rd.close();
/* 244 */           inFile.close();
/*     */ 
/*     */           
/* 247 */           inFilebuff = new FileInputStream(localFile);
/* 248 */           BufferedReader br = new BufferedReader(new InputStreamReader(inFilebuff, "GBK"));
/*     */           
/* 250 */           String info = null;
/* 251 */           while ((info = br.readLine()) != null) {
/* 252 */             receiveinfo = String.valueOf(receiveinfo) + info + "\n";
/*     */           }
/* 254 */           br.close();
/* 255 */           inFilebuff.close();
/*     */ 
/*     */ 
/*     */           
/* 259 */           FileUtil.deleteFile(localFile);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/*     */         }
/* 267 */         catch (IOException e) {
/*     */           
/* 269 */           throw new AppException("璇诲彇涓嬭浇鐨勬枃浠跺け璐ワ紒");
/*     */         } 
/*     */         
/* 272 */         HBSession sess = HBUtil.getHBSession();
/*     */         
/* 274 */         List<Czdz01> dz01List = sess.createQuery("from Czdz01").list();
/* 275 */         for (int d = 0; d < dz01List.size(); d++) {
/* 276 */           Czdz01 dz01 = dz01List.get(d);
/* 277 */           sess.delete(dz01);
/*     */         } 
/* 279 */         List<Czdz02> dz02List = sess.createQuery("from Czdz02").list();
/* 280 */         for (int j = 0; j < dz02List.size(); j++) {
/* 281 */           Czdz02 dz02 = dz02List.get(j);
/* 282 */           sess.delete(dz02);
/*     */         } 
/* 284 */         List<Czdz03> dz03List = sess.createQuery("from Czdz03").list();
/* 285 */         for (int k = 0; k < dz03List.size(); k++) {
/* 286 */           Czdz03 dz03 = dz03List.get(k);
/* 287 */           sess.delete(dz03);
/*     */         } 
/* 289 */         sess.flush();
/*     */ 
/*     */ 
/*     */         
/*     */         try {
/* 294 */           RootResponseDTO root = (RootResponseDTO)JXUtil.jxInParse(
/* 295 */               "application/xml", receiveinfo, RootResponseDTO.class);
/*     */ 
/*     */           
/* 298 */           Czdz01 dz01 = new Czdz01();
/* 299 */           dz01.setTransid(Long.valueOf(Long.parseLong(tradeid)));
/* 300 */           dz01.setChanelno(root.getCHANNELNO().toString());
/* 301 */           dz01.setRegicode(root.getREGICODE().toString());
/* 302 */           dz01.setChanelno(root.getCHANNELNO().toString());
/* 303 */           dz01.setTradedate(root.getTRADEDATE().toString());
/* 304 */           dz01.setTotalmoney(Double.valueOf(Double.parseDouble(root.getTOTALMONEY().toString())));
/* 305 */           dz01.setTotalcount(Double.valueOf(Double.parseDouble(root.getTOTALCOUNT().toString())));
/* 306 */           dz01.setTotalpage(root.getTOTALPAGE().toString());
/* 307 */           dz01.setCurrentpage(root.getCURRENTPAGE().toString());
/* 308 */           dz01.setAae036(HBUtil.getSysdate());
/* 309 */           sess.save(dz01);
/*     */           
/* 311 */           if (root.getDETAIL() != null) {
/* 312 */             for (int m = 0; m < root.getDETAIL().size(); m++) {
/* 313 */               DetailDTO detaildto = root.getDETAIL().get(m);
/* 314 */               Czdz02 dz02 = new Czdz02();
/* 315 */               APP_PAYDTO apppaydto = detaildto.getAPP_PAY().get(0);
/* 316 */               PAY_INFODTO payinfodto = detaildto.getPAY_INFO().get(0);
/*     */               
/* 318 */               Long apppayid = Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_APPPAYID")));
/* 319 */               dz02.setApppayid(apppayid);
/* 320 */               dz02.setTransid(Long.valueOf(Long.parseLong(tradeid)));
/* 321 */               dz02.setRegicode(apppaydto.getREGICODE());
/* 322 */               dz02.setNoticeno(apppaydto.getNOTICENO());
/* 323 */               dz02.setPaylistno(apppaydto.getPAYLISTNO());
/* 324 */               dz02.setChannelno(apppaydto.getCHANNELNO());
/* 325 */               dz02.setOriginalnoticeno(apppaydto.getORIGINALNOTICENO());
/* 326 */               dz02.setNoticedis(apppaydto.getNOTICEDIS());
/* 327 */               dz02.setPayer(apppaydto.getPAYER());
/* 328 */               dz02.setPayersfz(apppaydto.getPAYERSFZ());
/* 329 */               dz02.setMakedate(Long.valueOf(Long.parseLong(apppaydto.getMAKEDATE())));
/* 330 */               dz02.setMaketime(Long.valueOf(Long.parseLong(apppaydto.getMAKETIME())));
/* 331 */               dz02.setTotalmoney(Double.valueOf(Double.parseDouble(apppaydto.getTOTALMONEY())));
/* 332 */               dz02.setYwcode(apppaydto.getYWCODE());
/* 333 */               dz02.setEntercode(apppaydto.getENTERCODE());
/* 334 */               dz02.setEntername(apppaydto.getENTERNAME());
/* 335 */               dz02.setIstruename(apppaydto.getISTRUENAME());
/* 336 */               dz02.setExpiredpaydate(Long.valueOf(Long.parseLong(apppaydto.getEXPIREDPAYDATE())));
/* 337 */               dz02.setExpiredpaytime(Long.valueOf(Long.parseLong(apppaydto.getEXPIREDPAYTIME())));
/* 338 */               dz02.setIscountoverdue(apppaydto.getISCOUNTOVERDUE());
/* 339 */               dz02.setPrintinfo(apppaydto.getPRINTINFO());
/* 340 */               dz02.setFj1(apppaydto.getFJ1());
/* 341 */               dz02.setFjcontent1(apppaydto.getFJCONTENT1());
/* 342 */               dz02.setFj2(apppaydto.getFJ2());
/* 343 */               dz02.setFjcontent2(apppaydto.getFJCONTENT2());
/* 344 */               dz02.setFj3(apppaydto.getFJ3());
/* 345 */               dz02.setFjcontent3(apppaydto.getFJCONTENT3());
/* 346 */               dz02.setFj4(apppaydto.getFJ4());
/* 347 */               dz02.setFjcontent4(apppaydto.getFJCONTENT4());
/* 348 */               dz02.setFj5(apppaydto.getFJ5());
/* 349 */               dz02.setFjcontent5(apppaydto.getFJCONTENT5());
/* 350 */               dz02.setCertificateno(payinfodto.getCERTIFICATENO());
/* 351 */               dz02.setPayno(payinfodto.getPAYNO());
/* 352 */               dz02.setCheckcode(payinfodto.getCHECKCODE());
/* 353 */               dz02.setTradecode(payinfodto.getTRADECODE());
/* 354 */               dz02.setTradename(payinfodto.getTRADENAME());
/* 355 */               dz02.setWaycode(payinfodto.getWAYCODE());
/* 356 */               dz02.setWayname(payinfodto.getWAYNAME());
/* 357 */               dz02.setTradeno(payinfodto.getTRADENO());
/* 358 */               dz02.setTradedate(payinfodto.getTRADEDATE());
/* 359 */               dz02.setPaymoney(Double.valueOf(Double.parseDouble(payinfodto.getPAYMONEY())));
/* 360 */               dz02.setPaydate(payinfodto.getPAYDATE());
/* 361 */               dz02.setPaytime(payinfodto.getPAYTIME());
/* 362 */               sess.save(dz02);
/*     */               
/* 364 */               if (apppaydto.getPROJECT() != null) {
/* 365 */                 for (int n = 0; n < apppaydto.getPROJECT().size(); n++) {
/* 366 */                   Czdz03 dz03 = new Czdz03();
/* 367 */                   ProjectDTO projectdto = apppaydto.getPROJECT().get(n);
/* 368 */                   dz03.setApppayid(apppayid);
/* 369 */                   dz03.setChitcode(projectdto.getCHITCODE());
/* 370 */                   dz03.setChitname(projectdto.getCHITNAME());
/* 371 */                   dz03.setMetricunit(projectdto.getMETRICUNIT());
/* 372 */                   dz03.setChcount(projectdto.getCHCOUNT());
/* 373 */                   dz03.setChargestandard(projectdto.getCHARGESTANDARD());
/* 374 */                   dz03.setChmoney(Double.valueOf(Double.parseDouble(projectdto.getCHMONEY())));
/* 375 */                   dz03.setIsexistsoverdue(projectdto.getISEXISTSOVERDUE());
/* 376 */                   dz03.setMaxpayment(projectdto.getMAXPAYMENT());
/* 377 */                   dz03.setPaymentradio(projectdto.getPAYMENTRADIO());
/* 378 */                   dz03.setStartcalcdate(projectdto.getSTARTCALCDATE());
/* 379 */                   dz03.setBelongchitcode(projectdto.getBELONGCHITCODE());
/* 380 */                   dz03.setBelongchitname(projectdto.getBELONGCHITNAME());
/* 381 */                   Long projectid = Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_PROJECTID")));
/* 382 */                   dz03.setProjectid(projectid);
/* 383 */                   sess.save(dz03);
/*     */                 } 
/*     */               }
/*     */             } 
/*     */           }
/*     */ 
/*     */           
/* 390 */           sess.flush();
/*     */         }
/* 392 */         catch (Exception e) {
/*     */           
/* 394 */           e.printStackTrace();
/*     */         } 
/*     */       } 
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
/*     */ 
/*     */       
/* 463 */       ft.closeConnect();
/*     */     } 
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
/* 549 */     return true;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\webservic\\util\FTPUtil.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
