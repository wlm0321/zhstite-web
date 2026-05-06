/*     */ package WEB.com.insigma.siis.local.business.zerobalance;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ 
/*     */ public class ResponseMessage {
/*     */   private String xml;
/*     */   
/*     */   public String getXml() {
/*   9 */     return this.xml;
/*     */   }
/*     */   
/*     */   public void setXml(String xml) {
/*  13 */     this.xml = xml;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String fromXmlByPay() throws AppException {
/*  20 */     String ResultInfos = "";
/*  21 */     String retCode = getSignFromResponse(this.xml, "ResultCode");
/*  22 */     if (retCode == null) {
/*  23 */       throw new AppException("杩斿洖淇℃伅涓棤<ResultCode>鏍囩");
/*     */     }
/*  25 */     if (retCode.trim().equals("2")) {
/*  26 */       String ResultInfo = getSignFromResponse(this.xml, "ResultInfo");
/*     */       
/*  28 */       throw new AppException("浼犻€掕储鏀挎帴鍙ｅ嚭閿?\n" + ResultInfo);
/*     */     } 
/*  30 */     ResultInfos = getSignFromResponse(this.xml, "VouNo");
/*     */ 
/*     */     
/*  33 */     return ResultInfos;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public String fromXmlByPayr() throws AppException {
/*  39 */     String ResultInfos = "";
/*  40 */     String retCode = getSignFromResponse(this.xml, "ResultCode");
/*  41 */     if (retCode == null) {
/*  42 */       throw new AppException("杩斿洖淇℃伅涓棤<ResultCode>鏍囩");
/*     */     }
/*  44 */     if (retCode.trim().equals("2")) {
/*  45 */       String ResultInfo = getSignFromResponse(this.xml, "ResultInfo");
/*  46 */       throw new AppException("浼犺緭璐㈡斂鎺ュ彛鍑洪敊!\n" + ResultInfo);
/*     */     } 
/*  48 */     ResultInfos = getSignFromResponse(this.xml, "TransNo");
/*     */ 
/*     */     
/*  51 */     return ResultInfos;
/*     */   }
/*     */   
/*     */   public void fromXmlByPays() throws AppException {
/*  55 */     String retCode = getSignFromResponse(this.xml, "ResultCode");
/*  56 */     if (retCode == null) {
/*  57 */       throw new AppException("杩斿洖淇℃伅涓棤<ResultCode>鏍囩");
/*     */     }
/*  59 */     if (retCode.trim().equals("2")) {
/*  60 */       String ResultInfo = getSignFromResponse(this.xml, "ResultInfo");
/*  61 */       throw new AppException("鏀粯鍑洪敊!\n" + ResultInfo);
/*     */     } 
/*     */   }
/*     */   
/*     */   public String getSignFromResponse(String str, String sign) throws AppException {
/*     */     String temp;
/*  67 */     int pos1 = str.indexOf("<" + sign + ">");
/*  68 */     int pos2 = str.indexOf("</" + sign + ">");
/*     */ 
/*     */ 
/*     */     
/*  72 */     if (pos1 < 0 || pos2 < 0 || pos2 <= pos1) {
/*     */       
/*  74 */       temp = null;
/*     */     } else {
/*  76 */       temp = str.substring(pos1 + sign.length() + 2, pos2);
/*     */     } 
/*     */     
/*  79 */     return temp;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String fromXmlByPayr_JubaoBatch() throws AppException {
/*  87 */     String ResultInfos = "";
/*  88 */     String retCode = getSignFromResponse(this.xml, "ResultCode");
/*  89 */     if (retCode == null) {
/*     */       
/*  91 */       ResultInfos = "澶辫触";
/*     */     }
/*  93 */     else if (retCode.trim().equals("2")) {
/*     */ 
/*     */       
/*  96 */       ResultInfos = "澶辫触";
/*     */     } else {
/*  98 */       ResultInfos = getSignFromResponse(this.xml, "TransNo");
/*     */     } 
/*     */     
/* 101 */     return ResultInfos;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\zerobalance\ResponseMessage.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
