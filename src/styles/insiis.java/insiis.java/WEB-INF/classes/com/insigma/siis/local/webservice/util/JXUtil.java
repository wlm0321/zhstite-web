/*    */ package WEB.com.insigma.siis.local.webservice.util;
/*    */ 
/*    */ import com.insigma.siis.local.webservice.util.XmlUtil;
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
/*    */ public class JXUtil
/*    */ {
/*    */   public static final String APPLICATION_JSON = "application/json";
/*    */   public static final String APPLICATION_XML = "application/xml";
/*    */   
/*    */   public static Object jxInParse(String inType, String in, Class targetClass) throws Exception {
/* 25 */     return XmlUtil.Xml2Object(in, targetClass);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static Object jxOutPackage(String outType, Object outObject) throws Exception {
/* 37 */     return XmlUtil.Object2Xml(outObject);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\webservic\\util\JXUtil.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
