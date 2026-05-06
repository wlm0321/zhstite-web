/*     */ package WEB.com.insigma.siis.local.business.netbank.bs;
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.siis.local.business.netbank.bs.ConfigManager;
/*     */ import com.insigma.siis.local.business.netbank.bs.RequestMessage;
/*     */ import com.insigma.siis.local.business.netbank.bs.ResponseMessage;
/*     */ import java.io.BufferedReader;
/*     */ import java.io.BufferedWriter;
/*     */ import java.io.IOException;
/*     */ import java.io.OutputStreamWriter;
/*     */ import java.net.HttpURLConnection;
/*     */ import java.net.MalformedURLException;
/*     */ import java.net.URL;
/*     */ import sun.misc.BASE64Decoder;
/*     */ 
/*     */ public class MessageHandler {
/*  16 */   private static com.insigma.siis.local.business.netbank.bs.MessageHandler instance = new com.insigma.siis.local.business.netbank.bs.MessageHandler();
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  21 */   private ConfigManager configManager = ConfigManager.getInstance();
/*     */ 
/*     */   
/*     */   public static com.insigma.siis.local.business.netbank.bs.MessageHandler getInstance() {
/*  25 */     return instance;
/*     */   }
/*     */   
/*     */   private String getNetSafeUrl() throws AppException {
/*  29 */     return "http://" + this.configManager.getNetSafeHost() + ":" + 
/*  30 */       this.configManager.getNetSafePort().toString() + 
/*  31 */       this.configManager.getNetSafeServlet();
/*     */   }
/*     */   
/*     */   private String getNetSafeSignUrl() throws AppException {
/*  35 */     return "http://" + this.configManager.getNetSafeHost() + ":" + 
/*  36 */       this.configManager.getNetSafeSignPort().toString();
/*     */   }
/*     */   
/*     */   private String getSignFromResponse(String str) throws AppException {
/*  40 */     int pos1 = str.indexOf("<sign>");
/*  41 */     int pos2 = str.indexOf("</sign>");
/*     */     
/*  43 */     if (pos1 < 0 || pos2 < 0 || pos2 <= pos1) {
/*  44 */       throw new AppException("鑾峰彇绛惧悕淇℃伅澶辫触锛?);
/*     */     }
/*  46 */     String sign = str.substring(pos1 + 6, pos2);
/*  47 */     return sign;
/*     */   }
/*     */ 
/*     */   
/*     */   public void send(RequestMessage request, ResponseMessage response) throws AppException {
/*  52 */     if (request == null) {
/*  53 */       throw new AppException("璇锋眰娑堟伅涓篘ull");
/*     */     }
/*  55 */     URL signUrl = null;
/*  56 */     URL netsafeUrl = null;
/*  57 */     String netsfeUrlStr = null;
/*  58 */     HttpURLConnection httpurlconnection = null;
/*     */ 
/*     */     
/*  61 */     StringBuffer responseSb = null;
/*  62 */     String xmlData = null;
/*     */     
/*  64 */     String line = null;
/*  65 */     BufferedReader in = null;
/*     */     try {
/*     */       String sign;
/*  68 */       if (request.getReqType() == 0 || request.getReqType() == 1) {
/*     */         
/*  70 */         xmlData = request.toXml();
/*  71 */         signUrl = new URL(getNetSafeSignUrl());
/*  72 */         httpurlconnection = (HttpURLConnection)signUrl.openConnection();
/*  73 */         httpurlconnection.setDoOutput(true);
/*  74 */         httpurlconnection.setDoInput(true);
/*     */         
/*  76 */         httpurlconnection.setRequestProperty("Content-Type", "INFOSEC_SIGN/1.0");
/*  77 */         httpurlconnection.setRequestProperty("Content-Length", (new Integer((xmlData.getBytes()).length)).toString());
/*     */ 
/*     */ 
/*     */         
/*  81 */         httpurlconnection.getOutputStream().flush();
/*     */         try {
/*  83 */           BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(httpurlconnection.getOutputStream()));
/*     */ 
/*     */ 
/*     */           
/*  87 */           bufferedWriter.write(xmlData.toString());
/*  88 */           bufferedWriter.flush();
/*  89 */           bufferedWriter.close();
/*  90 */         } catch (MalformedURLException e) {
/*  91 */           throw new AppException("缃戦摱鏀粯澶辫触:::", e);
/*  92 */         } catch (IOException e) {
/*  93 */           throw new AppException("缃戦摱鏀粯澶辫触::", e);
/*  94 */         } catch (Exception e) {
/*  95 */           if (e instanceof AppException) {
/*  96 */             throw (AppException)e;
/*     */           }
/*  98 */           throw new AppException("缃戦摱鏀粯澶辫触:", e);
/*     */         } 
/*     */ 
/*     */ 
/*     */         
/* 103 */         int i = httpurlconnection.getResponseCode();
/* 104 */         if (i != 200) {
/* 105 */           throw new AppException("閿欒浠ｇ爜:" + i + ",鑾峰彇绛惧悕鏁版嵁鏃跺嚭閿?);
/*     */         }
/* 107 */         in = new BufferedReader(new InputStreamReader(httpurlconnection.getInputStream()));
/*     */         
/* 109 */         responseSb = new StringBuffer();
/* 110 */         while ((line = in.readLine()) != null) {
/* 111 */           responseSb.append(line);
/*     */         }
/* 113 */         in.close();
/* 114 */         httpurlconnection.getInputStream().close();
/* 115 */         httpurlconnection.disconnect();
/*     */ 
/*     */ 
/*     */         
/* 119 */         sign = getSignFromResponse(responseSb.toString());
/*     */       } else {
/*     */         
/* 122 */         sign = request.toXml();
/*     */       } 
/*     */       
/* 125 */       netsfeUrlStr = String.valueOf(getNetSafeUrl()) + "?userID=" + this.configManager.getCpId() + 
/* 126 */         "&PackageID=" + request.getPackageId() + 
/* 127 */         "&SendTime=" + MiscUtil.getCurrentTimeStr("now");
/*     */ 
/*     */ 
/*     */       
/* 131 */       String postdata = null;
/*     */       
/* 133 */       if (request.getReqType() == 1) {
/* 134 */         postdata = "Version=0.0.0.1&TransCode=PAYPER&BankCode=102&GroupCIS=120890000582986&ID=" + this.configManager.getCpId() + 
/* 135 */           "&PackageID=" + request.getPackageId() + "&Cert=&reqData=" + sign;
/* 136 */       } else if (request.getReqType() == 0) {
/* 137 */         postdata = "Version=0.0.0.1&TransCode=PAYENT&BankCode=102&GroupCIS=120890000582986&ID=" + this.configManager.getCpId() + 
/* 138 */           "&PackageID=" + request.getPackageId() + "&Cert=&reqData=" + sign;
/* 139 */       } else if (request.getReqType() == 3) {
/* 140 */         postdata = "Version=0.0.0.1&TransCode=QPAYPER&BankCode=102&GroupCIS=120890000582986&ID=" + this.configManager.getCpId() + 
/* 141 */           "&PackageID=" + request.getPackageId() + "&Cert=&reqData=" + sign;
/* 142 */       } else if (request.getReqType() == 2) {
/* 143 */         postdata = "Version=0.0.0.1&TransCode=QPAYENT&BankCode=102&GroupCIS=120890000582986&ID=" + this.configManager.getCpId() + 
/* 144 */           "&PackageID=" + request.getPackageId() + "&Cert=&reqData=" + sign;
/*     */       } 
/*     */ 
/*     */ 
/*     */       
/* 149 */       netsafeUrl = new URL(netsfeUrlStr);
/* 150 */       httpurlconnection = (HttpURLConnection)netsafeUrl.openConnection();
/* 151 */       httpurlconnection.setDoOutput(true);
/* 152 */       httpurlconnection.setDoInput(true);
/* 153 */       httpurlconnection.setRequestMethod("POST");
/* 154 */       BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(httpurlconnection.getOutputStream()));
/* 155 */       writer.write(postdata);
/* 156 */       writer.flush();
/* 157 */       writer.close();
/*     */ 
/*     */ 
/*     */       
/* 161 */       int retcode = httpurlconnection.getResponseCode();
/*     */       
/* 163 */       if (retcode != 200) {
/* 164 */         throw new AppException("閿欒浠ｇ爜:" + retcode + ",鍙戦€佹暟鎹椂鍑洪敊");
/*     */       }
/* 166 */       in = new BufferedReader(new InputStreamReader(httpurlconnection.getInputStream()));
/* 167 */       line = null;
/* 168 */       responseSb = new StringBuffer();
/* 169 */       while ((line = in.readLine()) != null) {
/* 170 */         responseSb.append(line);
/*     */       }
/* 172 */       in.close();
/* 173 */       httpurlconnection.getInputStream().close();
/* 174 */       httpurlconnection.disconnect();
/*     */       
/* 176 */       response.setPackageId(request.getPackageId());
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 184 */       response.setXml(getstrFromBASE64(responseSb.toString()));
/*     */ 
/*     */ 
/*     */       
/* 188 */       if (request.getReqType() == 0 || request.getReqType() == 1) {
/* 189 */         response.fromXmlByPay();
/*     */       } else {
/* 191 */         response.fromXmlByQuery();
/*     */       
/*     */       }
/*     */     
/*     */     }
/* 196 */     catch (MalformedURLException e) {
/* 197 */       throw new AppException("缃戦摱鏀粯澶辫触", e);
/* 198 */     } catch (IOException e) {
/* 199 */       throw new AppException("缃戦摱鏀粯澶辫触", e);
/* 200 */     } catch (Exception e) {
/* 201 */       if (e instanceof AppException) {
/* 202 */         throw (AppException)e;
/*     */       }
/* 204 */       throw new AppException("缃戦摱鏀粯澶辫触", e);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static String getstrFromBASE64(String s) {
/* 215 */     if (s == null)
/* 216 */       return null; 
/* 217 */     BASE64Decoder decoder = new BASE64Decoder();
/*     */     try {
/* 219 */       byte[] b = decoder.decodeBuffer(s);
/* 220 */       return new String(b);
/* 221 */     } catch (Exception e) {
/* 222 */       return null;
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\netbank\bs\MessageHandler.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
