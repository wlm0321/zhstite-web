/*     */ package WEB.com.insigma.siis.local.business.ocrinterface;
/*     */ 
/*     */ import com.alibaba.fastjson.JSONObject;
/*     */ import java.io.IOException;
/*     */ import java.io.UnsupportedEncodingException;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import org.apache.http.HttpEntity;
/*     */ import org.apache.http.NameValuePair;
/*     */ import org.apache.http.client.ClientProtocolException;
/*     */ import org.apache.http.client.entity.UrlEncodedFormEntity;
/*     */ import org.apache.http.client.methods.CloseableHttpResponse;
/*     */ import org.apache.http.client.methods.HttpPost;
/*     */ import org.apache.http.client.methods.HttpUriRequest;
/*     */ import org.apache.http.entity.StringEntity;
/*     */ import org.apache.http.impl.client.CloseableHttpClient;
/*     */ import org.apache.http.impl.client.HttpClients;
/*     */ import org.apache.http.message.BasicNameValuePair;
/*     */ import org.apache.http.util.EntityUtils;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class HttpUtil
/*     */ {
/*     */   public String postMap(String url, Map<String, String> headerMap, Map<String, String> contentMap) {
/*  29 */     String result = null;
/*  30 */     CloseableHttpClient httpClient = HttpClients.createDefault();
/*  31 */     HttpPost post = new HttpPost(url);
/*  32 */     List<NameValuePair> content = new ArrayList<NameValuePair>();
/*  33 */     Iterator<Map.Entry<String, String>> iterator = contentMap.entrySet().iterator();
/*  34 */     while (iterator.hasNext()) {
/*  35 */       Map.Entry<String, String> elem = iterator.next();
/*  36 */       content.add(new BasicNameValuePair(elem.getKey(), elem.getValue()));
/*     */     } 
/*  38 */     CloseableHttpResponse response = null;
/*     */     try {
/*  40 */       Iterator<Map.Entry<String, String>> headerIterator = headerMap.entrySet().iterator();
/*  41 */       while (headerIterator.hasNext()) {
/*  42 */         Map.Entry<String, String> elem = headerIterator.next();
/*  43 */         post.addHeader(elem.getKey(), elem.getValue());
/*     */       } 
/*  45 */       if (content.size() > 0) {
/*  46 */         UrlEncodedFormEntity entity = new UrlEncodedFormEntity(content, "UTF-8");
/*  47 */         post.setEntity((HttpEntity)entity);
/*     */       } 
/*     */       
/*  50 */       response = httpClient.execute((HttpUriRequest)post);
/*  51 */       if (response != null && response.getStatusLine().getStatusCode() == 200) {
/*     */         
/*  53 */         HttpEntity entity = response.getEntity();
/*  54 */         result = EntityUtils.toString(entity);
/*     */       } 
/*  56 */       return result;
/*  57 */     } catch (UnsupportedEncodingException e) {
/*  58 */       e.printStackTrace();
/*  59 */     } catch (ClientProtocolException e) {
/*  60 */       e.printStackTrace();
/*  61 */     } catch (IOException e) {
/*  62 */       e.printStackTrace();
/*     */     } finally {
/*     */       try {
/*  65 */         httpClient.close();
/*  66 */         if (response != null)
/*     */         {
/*  68 */           response.close();
/*     */         }
/*  70 */       } catch (IOException e) {
/*  71 */         e.printStackTrace();
/*     */       } 
/*     */     } 
/*  74 */     return null;
/*     */   }
/*     */   
/*     */   public String postJson(String url, String sign, String appkey, JSONObject paramJson) {
/*  78 */     String result = null;
/*  79 */     CloseableHttpClient httpClient = HttpClients.createDefault();
/*  80 */     HttpPost post = new HttpPost(url);
/*  81 */     post.setHeader("Content-Type", "application/json");
/*  82 */     post.setHeader("sign", sign);
/*  83 */     post.setHeader("appKey", appkey);
/*  84 */     CloseableHttpResponse response = null;
/*     */     
/*     */     try {
/*  87 */       StringEntity entity = new StringEntity(paramJson.toString());
/*  88 */       post.setEntity((HttpEntity)entity);
/*  89 */       response = httpClient.execute((HttpUriRequest)post);
/*  90 */       if (response != null && response.getStatusLine().getStatusCode() == 200) {
/*     */         
/*  92 */         HttpEntity entity_res = response.getEntity();
/*  93 */         result = EntityUtils.toString(entity_res);
/*     */       } 
/*  95 */       return result;
/*  96 */     } catch (UnsupportedEncodingException e) {
/*  97 */       e.printStackTrace();
/*  98 */     } catch (ClientProtocolException e) {
/*  99 */       e.printStackTrace();
/* 100 */     } catch (IOException e) {
/* 101 */       e.printStackTrace();
/*     */     } finally {
/*     */       try {
/* 104 */         httpClient.close();
/* 105 */         if (response != null)
/*     */         {
/* 107 */           response.close();
/*     */         }
/* 109 */       } catch (IOException e) {
/* 110 */         e.printStackTrace();
/*     */       } 
/*     */     } 
/* 113 */     return null;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\ocrinterface\HttpUtil.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
