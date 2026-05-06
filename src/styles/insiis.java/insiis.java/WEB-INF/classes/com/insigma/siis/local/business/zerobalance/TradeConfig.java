/*    */ package WEB.com.insigma.siis.local.business.zerobalance;
/*    */ 
/*    */ import com.insigma.odin.framework.util.GlobalNames;
/*    */ import java.util.HashMap;
/*    */ import java.util.Map;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class TradeConfig
/*    */ {
/*    */   private String url;
/*    */   private String IP;
/*    */   private int port;
/* 32 */   private Map<String, Object> otherCfg = new HashMap<String, Object>();
/*    */   
/*    */   public TradeConfig() {
/* 35 */     String value = (String)GlobalNames.sysConfig.get("TRADE_URL");
/* 36 */     if (value != null) {
/* 37 */       this.url = value;
/*    */     }
/* 39 */     value = (String)GlobalNames.sysConfig.get("TRADE_IP");
/* 40 */     if (value != null) {
/* 41 */       this.IP = value;
/*    */     }
/* 43 */     value = (String)GlobalNames.sysConfig.get("TRADE_PORT");
/* 44 */     if (value != null) {
/* 45 */       this.port = Integer.parseInt(value);
/*    */     }
/*    */   }
/*    */   
/*    */   public String getUrl() {
/* 50 */     return this.url;
/*    */   }
/*    */   
/*    */   public void setUrl(String url) {
/* 54 */     this.url = url;
/*    */   }
/*    */   
/*    */   public String getIP() {
/* 58 */     return this.IP;
/*    */   }
/*    */   
/*    */   public void setIP(String ip) {
/* 62 */     this.IP = ip;
/*    */   }
/*    */   
/*    */   public int getPort() {
/* 66 */     return this.port;
/*    */   }
/*    */   
/*    */   public void setPort(int port) {
/* 70 */     this.port = port;
/*    */   }
/*    */   
/*    */   public Map<String, Object> getOtherCfg() {
/* 74 */     return this.otherCfg;
/*    */   }
/*    */   
/*    */   public void putOtherParamCfg(String paramName, Object paramValue) {
/* 78 */     this.otherCfg.put(paramName, paramValue);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\zerobalance\TradeConfig.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
