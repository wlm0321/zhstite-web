/*     */ package WEB.com.insigma.siis.local.business.zxtxInterface;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import java.io.IOException;
/*     */ import java.sql.SQLException;
/*     */ import javax.sql.rowset.serial.SerialException;
/*     */ import net.sf.json.JSONArray;
/*     */ import net.sf.json.JSONObject;
/*     */ import org.apache.commons.httpclient.HttpClient;
/*     */ import org.apache.commons.httpclient.HttpException;
/*     */ import org.apache.commons.httpclient.HttpMethod;
/*     */ import org.apache.commons.httpclient.methods.PostMethod;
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
/*     */ public class ZxtxInterfaceBS
/*     */ {
/*     */   public static void main(String[] args) throws AppException, SerialException, SQLException {
/*  29 */     String url = "http://10.22.230.40:8080/checkBatch";
/*  30 */     JSONObject msg = new JSONObject();
/*  31 */     msg.accumulate("use", "鎵归噺鏌ヨ");
/*  32 */     msg.accumulate("serviceid", "1");
/*  33 */     msg.accumulate("servicename", "鍢夊叴绀句繚娴嬭瘯");
/*  34 */     msg.accumulate("keyword", "鍢夊叴甯傚崡婀栧尯楦垮埄璁捐浜嬪姟鎵€");
/*  35 */     msg.accumulate("creditkey", "8CHNGADTUM7426R1");
/*     */     
/*  37 */     String responseMsg = requestPost(url, msg, "5b98782552faff000bf15c282001a9090e79434e908bd6be48a25686");
/*  38 */     if ("".equals(responseMsg) || responseMsg == null) {
/*  39 */       throw new AppException("鏈敹鍒拌繑鍥炴姤鏂?");
/*     */     }
/*  41 */     System.out.println("鏂规硶鏁版嵁涓猴細" + responseMsg);
/*     */     
/*  43 */     JSONObject ojb = JSONObject.fromObject(responseMsg);
/*     */ 
/*     */     
/*  46 */     System.out.println(ojb.get("checkcode"));
/*  47 */     System.out.println(ojb.get("resultmsg"));
/*     */ 
/*     */     
/*  50 */     if (!ojb.get("checkcode").equals("error")) {
/*     */       
/*  52 */       JSONObject resultdatas = JSONObject.fromObject(ojb.get("resultdatas"));
/*  53 */       System.out.println(resultdatas.get("name"));
/*  54 */       System.out.println(resultdatas.get("uscc"));
/*  55 */       System.out.println(resultdatas.get("score"));
/*  56 */       System.out.println(resultdatas.get("rank"));
/*  57 */       System.out.println(resultdatas.get("level"));
/*  58 */       System.out.println(resultdatas.get("url"));
/*     */ 
/*     */ 
/*     */       
/*  62 */       JSONArray datasarray = resultdatas.getJSONArray("datas");
/*  63 */       for (int i = 0; i < datasarray.size(); i++) {
/*  64 */         JSONObject datas = JSONObject.fromObject(datasarray.get(i));
/*  65 */         System.out.println(datas.get("name"));
/*  66 */         System.out.println(datas.get("count"));
/*  67 */         JSONArray rowsarray = datas.getJSONArray("rows");
/*  68 */         for (int k = 0; k < rowsarray.size(); k++) {
/*  69 */           JSONObject rows = JSONObject.fromObject(rowsarray.get(i));
/*  70 */           System.out.println(rows.get("name"));
/*  71 */           System.out.println(rows.get("value"));
/*     */         } 
/*     */       } 
/*     */ 
/*     */       
/*  76 */       JSONObject advice = JSONObject.fromObject(resultdatas.get("advice"));
/*     */       
/*  78 */       System.out.println(advice.get("policyname"));
/*     */ 
/*     */       
/*  81 */       JSONArray measurearray = advice.getJSONArray("measure");
/*  82 */       for (int j = 0; j < measurearray.size(); j++) {
/*  83 */         JSONObject measure = JSONObject.fromObject(measurearray.get(j));
/*  84 */         System.out.println(measure.get("id"));
/*  85 */         System.out.println(measure.get("name"));
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static String requestPost(String url, JSONObject msg, String value) {
/*  94 */     String responseMsg = "";
/*  95 */     HttpClient httpClient = new HttpClient();
/*  96 */     httpClient.getParams().setContentCharset("UTF-8");
/*     */     
/*  98 */     PostMethod postMethod = new PostMethod(url);
/*  99 */     postMethod.addRequestHeader("Authorization", value);
/* 100 */     postMethod.addParameter("message", msg.toString());
/*     */     try {
/* 102 */       httpClient.executeMethod((HttpMethod)postMethod);
/* 103 */       responseMsg = postMethod.getResponseBodyAsString().trim();
/* 104 */     } catch (HttpException e) {
/* 105 */       e.printStackTrace();
/* 106 */     } catch (IOException e) {
/* 107 */       e.printStackTrace();
/*     */     } finally {
/* 109 */       postMethod.releaseConnection();
/*     */     } 
/*     */     
/* 112 */     return responseMsg;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\zxtxInterface\ZxtxInterfaceBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
