/*     */ package WEB.com.insigma.siis.local.util;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import java.io.IOException;
/*     */ import java.io.UnsupportedEncodingException;
/*     */ import java.util.Iterator;
/*     */ import java.util.Map;
/*     */ import java.util.Set;
/*     */ import org.apache.commons.httpclient.DefaultHttpMethodRetryHandler;
/*     */ import org.apache.commons.httpclient.Header;
/*     */ import org.apache.commons.httpclient.HttpClient;
/*     */ import org.apache.commons.httpclient.HttpException;
/*     */ import org.apache.commons.httpclient.HttpMethod;
/*     */ import org.apache.commons.httpclient.NameValuePair;
/*     */ import org.apache.commons.httpclient.methods.DeleteMethod;
/*     */ import org.apache.commons.httpclient.methods.GetMethod;
/*     */ import org.apache.commons.httpclient.methods.PostMethod;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class HttpConnection
/*     */ {
/*  24 */   private HttpClient _$2 = new HttpClient();
/*     */   
/*     */   private byte[] _$1;
/*     */ 
/*     */   
/*     */   public String getResponseText(String paramString) throws UnsupportedEncodingException {
/*  30 */     return new String(this._$1, paramString);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void doGet(String paramString) throws AppException {
/*  36 */     GetMethod localGetMethod = new GetMethod(paramString);
/*  37 */     localGetMethod.setDoAuthentication(true);
/*  38 */     localGetMethod.getParams().setParameter("http.method.retry-handler", new DefaultHttpMethodRetryHandler());
/*     */     
/*     */     try {
/*  41 */       int i = this._$2.executeMethod((HttpMethod)localGetMethod);
/*  42 */       if (i != 200)
/*  43 */         throw new AppException(localGetMethod.getStatusLine().toString()); 
/*  44 */       this._$1 = localGetMethod.getResponseBody();
/*     */     }
/*  46 */     catch (HttpException localHttpException) {
/*     */       
/*  48 */       System.out.println("Please check your provided http address!");
/*  49 */       throw new AppException("鍙戠敓鑷村懡鐨勫紓甯革紝鍙兘鏄崗璁笉瀵规垨鑰呰繑鍥炵殑鍐呭鏈夐棶棰?, localHttpException);
/*     */     }
/*  51 */     catch (IOException localIOException) {
/*     */       
/*  53 */       localIOException.printStackTrace();
/*  54 */       System.out.println("鍙戠敓缃戠粶寮傚父");
/*  55 */       throw new AppException("鍙戠敓缃戠粶寮傚父", localIOException);
/*     */     }
/*     */     finally {
/*     */       
/*  59 */       localGetMethod.releaseConnection();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void doPost(String paramString1, Map<String, String> paramMap, String paramString2) throws AppException, IOException {
/*  66 */     this._$2.getParams().setContentCharset(paramString2);
/*  67 */     PostMethod localPostMethod = new PostMethod(paramString1);
/*  68 */     Set<String> localSet = paramMap.keySet();
/*  69 */     NameValuePair[] arrayOfNameValuePair = new NameValuePair[localSet.size()];
/*  70 */     int i = 0;
/*  71 */     Iterator<String> localIterator = localSet.iterator();
/*     */     
/*  73 */     while (localIterator.hasNext()) {
/*     */       
/*  75 */       Object localObject = localIterator.next();
/*  76 */       arrayOfNameValuePair[i] = new NameValuePair((String)localObject, paramMap.get(localObject));
/*  77 */       i++;
/*     */     } 
/*  79 */     localPostMethod.setRequestBody(arrayOfNameValuePair);
/*  80 */     int j = this._$2.executeMethod((HttpMethod)localPostMethod);
/*  81 */     if (j != 200) {
/*     */       
/*  83 */       System.err.println("Method failed: " + localPostMethod.getStatusLine());
/*  84 */       throw new AppException(localPostMethod.getStatusLine().toString());
/*     */     } 
/*  86 */     this._$1 = localPostMethod.getResponseBody();
/*  87 */     if (j == 301 || j == 302) {
/*     */       
/*  89 */       Object localObject = localPostMethod.getResponseHeader("location");
/*  90 */       String str = null;
/*  91 */       if (localObject != null) {
/*     */         
/*  93 */         str = ((Header)localObject).getValue();
/*  94 */         System.out.println("The page was redirected to:" + str);
/*     */       }
/*     */       else {
/*     */         
/*  98 */         System.err.println("Location field value is null.");
/*     */       } 
/*     */       return;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void doDelete(String paramString) throws AppException {
/* 107 */     DeleteMethod localDeleteMethod = new DeleteMethod(paramString);
/* 108 */     localDeleteMethod.getParams().setParameter("http.method.retry-handler", new DefaultHttpMethodRetryHandler());
/*     */     
/*     */     try {
/* 111 */       int i = this._$2.executeMethod((HttpMethod)localDeleteMethod);
/* 112 */       if (i != 200) {
/*     */         
/* 114 */         System.err.println("Method failed: " + localDeleteMethod.getStatusLine());
/* 115 */         throw new AppException(localDeleteMethod.getStatusLine().toString());
/*     */       } 
/* 117 */       byte[] arrayOfByte = localDeleteMethod.getResponseBody();
/* 118 */       System.out.println(new String(arrayOfByte, "UTF-8"));
/*     */     }
/* 120 */     catch (HttpException localHttpException) {
/*     */       
/* 122 */       System.out.println("Please check your provided http address!");
/* 123 */       throw new AppException("鍙戠敓鑷村懡鐨勫紓甯革紝鍙兘鏄崗璁笉瀵规垨鑰呰繑鍥炵殑鍐呭鏈夐棶棰?, localHttpException);
/*     */     }
/* 125 */     catch (IOException localIOException) {
/*     */       
/* 127 */       localIOException.printStackTrace();
/* 128 */       System.out.println("鍙戠敓缃戠粶寮傚父");
/* 129 */       throw new AppException("鍙戠敓缃戠粶寮傚父", localIOException);
/*     */     }
/*     */     finally {
/*     */       
/* 133 */       localDeleteMethod.releaseConnection();
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\loca\\util\HttpConnection.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
