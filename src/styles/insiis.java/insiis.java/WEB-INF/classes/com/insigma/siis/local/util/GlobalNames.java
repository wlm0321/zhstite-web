/*    */ package WEB.com.insigma.siis.local.util;
/*    */ 
/*    */ import com.insigma.odin.framework.util.GlobalNames;
/*    */ import com.lbs.commons.DOMUtil;
/*    */ import java.io.InputStream;
/*    */ import java.util.Hashtable;
/*    */ import org.w3c.dom.Document;
/*    */ import org.w3c.dom.Element;
/*    */ import org.w3c.dom.NodeList;
/*    */ 
/*    */ public class GlobalNames extends GlobalNames {
/* 12 */   public static String TAX_SERVER_IP = "";
/* 13 */   public static int TAX_SERVER_PORT = 0;
/*    */   
/* 15 */   public static String BANK_SERVER_IP = "";
/* 16 */   public static int BANK_SERVER_PORT_NH = 0;
/* 17 */   public static int BANK_SERVER_PORT_YC = 0;
/* 18 */   public static int BANK_SERVER_PORT_HS = 0;
/* 19 */   public static int BANK_SERVER_PORT_GH = 0;
/* 20 */   public static int BANK_SERVER_PORT_JH = 0;
/* 21 */   public static int BANK_SERVER_PORT_ZH = 0;
/* 22 */   public static int BANK_SERVER_PORT_ZHONGH = 0;
/* 23 */   public static int BANK_SERVER_PORT_JX = 0;
/*    */ 
/*    */   
/*    */   public static void readConfiguration(InputStream inputstream) {
/* 27 */     Document document = DOMUtil.loadDocumentFromInputStream(inputstream);
/* 28 */     NodeList nodelist = DOMUtil.getMultiNodes(document, "config");
/* 29 */     Hashtable<String, String> sysConfig = new Hashtable<String, String>();
/* 30 */     for (int i = 0; i < nodelist.getLength(); i++) {
/* 31 */       String name = DOMUtil.getAttributeValue((Element)nodelist.item(i), "name");
/* 32 */       String value = DOMUtil.getAttributeValue((Element)nodelist.item(i), "value");
/* 33 */       sysConfig.put(name, value);
/*    */     } 
/*    */     
/* 36 */     TAX_SERVER_IP = sysConfig.get("TAX_SERVER_IP");
/* 37 */     TAX_SERVER_PORT = Integer.parseInt(sysConfig.get("TAX_SERVER_PORT"));
/*    */     
/* 39 */     BANK_SERVER_IP = sysConfig.get("BANK_SERVER_IP");
/* 40 */     BANK_SERVER_PORT_NH = Integer.parseInt(sysConfig.get("BANK_SERVER_PORT_NH"));
/* 41 */     BANK_SERVER_PORT_YC = Integer.parseInt(sysConfig.get("BANK_SERVER_PORT_YC"));
/* 42 */     BANK_SERVER_PORT_HS = Integer.parseInt(sysConfig.get("BANK_SERVER_PORT_HS"));
/* 43 */     BANK_SERVER_PORT_GH = Integer.parseInt(sysConfig.get("BANK_SERVER_PORT_GH"));
/* 44 */     BANK_SERVER_PORT_JH = Integer.parseInt(sysConfig.get("BANK_SERVER_PORT_JH"));
/* 45 */     BANK_SERVER_PORT_ZH = Integer.parseInt(sysConfig.get("BANK_SERVER_PORT_ZH"));
/* 46 */     BANK_SERVER_PORT_ZHONGH = Integer.parseInt(sysConfig.get("BANK_SERVER_PORT_ZHONGH"));
/* 47 */     BANK_SERVER_PORT_JX = Integer.parseInt(sysConfig.get("BANK_SERVER_PORT_JX"));
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\loca\\util\GlobalNames.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
