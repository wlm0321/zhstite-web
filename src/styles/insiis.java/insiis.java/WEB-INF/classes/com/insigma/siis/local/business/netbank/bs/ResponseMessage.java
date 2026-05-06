/*    */ package WEB.com.insigma.siis.local.business.netbank.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ 
/*    */ 
/*    */ public class ResponseMessage
/*    */ {
/*    */   private String packageId;
/*    */   private String xml;
/*    */   
/*    */   public String getXml() {
/* 12 */     return this.xml;
/*    */   }
/*    */   
/*    */   public void setXml(String xml) {
/* 16 */     this.xml = xml;
/*    */   }
/*    */   
/*    */   public String getPackageId() {
/* 20 */     return this.packageId;
/*    */   }
/*    */   
/*    */   public void setPackageId(String packageId) {
/* 24 */     this.packageId = packageId;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void fromXmlByPay() throws AppException {
/* 31 */     String retCode = getSignFromResponse(this.xml, "RetCode");
/* 32 */     if (retCode == null) {
/* 33 */       throw new AppException("杩斿洖淇℃伅涓棤<RetCode>鏍囩");
/*    */     }
/* 35 */     if (!retCode.trim().equals("0") && !retCode.trim().equals("")) {
/* 36 */       String RetMsg = getSignFromResponse(this.xml, "RetMsg");
/* 37 */       throw new AppException("缃戦摱鏀粯鍑洪敊!\n" + RetMsg);
/*    */     } 
/* 39 */     String Result = getSignFromResponse(this.xml, "Result");
/* 40 */     if (Result != null && (
/* 41 */       Result.equals("6") || Result.equals("8") || Result.equals("11"))) {
/* 42 */       String iRetMsg = getSignFromResponse(this.xml, "iRetMsg");
/* 43 */       throw new AppException("缃戦摱鏀粯鍑洪敊!\n" + iRetMsg);
/*    */     } 
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void fromXmlByQuery() throws AppException {
/* 52 */     String retCode = getSignFromResponse(this.xml, "RetCode");
/* 53 */     if (retCode == null) {
/* 54 */       throw new AppException("杩斿洖淇℃伅涓棤<RetCode>鏍囩");
/*    */     }
/* 56 */     if (!retCode.trim().equals("0") && !retCode.trim().equals("")) {
/* 57 */       String RetMsg = getSignFromResponse(this.xml, "RetMsg");
/* 58 */       throw new AppException("缃戦摱鑱旀満鏌ヨ鍑洪敊!\n" + RetMsg);
/*    */     } 
/*    */   }
/*    */   
/*    */   public String getSignFromResponse(String str, String sign) throws AppException {
/*    */     String temp;
/* 64 */     int pos1 = str.indexOf("<" + sign + ">");
/* 65 */     int pos2 = str.indexOf("</" + sign + ">");
/*    */ 
/*    */ 
/*    */     
/* 69 */     if (pos1 < 0 || pos2 < 0 || pos2 <= pos1) {
/*    */       
/* 71 */       temp = null;
/*    */     } else {
/* 73 */       temp = str.substring(pos1 + sign.length() + 2, pos2);
/*    */     } 
/*    */     
/* 76 */     return temp;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\netbank\bs\ResponseMessage.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
