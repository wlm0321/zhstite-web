/*    */ package WEB.com.insigma.siis.local.business.civilcheckmgmt.flowinfo;
/*    */ 
/*    */ import java.io.File;
/*    */ import javax.xml.parsers.DocumentBuilder;
/*    */ import javax.xml.parsers.DocumentBuilderFactory;
/*    */ import org.w3c.dom.Document;
/*    */ import org.w3c.dom.Element;
/*    */ import org.w3c.dom.NamedNodeMap;
/*    */ import org.w3c.dom.Node;
/*    */ import org.w3c.dom.NodeList;
/*    */ 
/*    */ 
/*    */ public class Xmltest
/*    */ {
/*    */   public static void main(String[] args) throws Exception {
/* 16 */     DocumentBuilder db = DocumentBuilderFactory.newInstance().newDocumentBuilder();
/* 17 */     Document document = db.parse(new File("D:\\1-hd_xc-330402-201707-1-170705110506/330402121821.xml"));
/*    */ 
/*    */     
/* 20 */     System.out.println("*****涓嬮潰閬嶅巻XML鍏冪礌*****");
/* 21 */     Element root = document.getDocumentElement();
/* 22 */     String rootName = root.getNodeName();
/* 23 */     System.out.println("XML鏂囦欢鏍硅妭鐐圭殑鍚嶅瓧锛? + rootName);
/* 24 */     NodeList list = root.getElementsByTagName("mz_file_body");
/*    */ 
/*    */     
/* 27 */     showElem(list);
/*    */   }
/*    */   
/*    */   public static void showElem(NodeList nl) {
/* 31 */     for (int i = 0; i < nl.getLength(); i++) {
/* 32 */       Node n = nl.item(i);
/* 33 */       if (n.hasChildNodes()) {
/*    */         
/* 35 */         NamedNodeMap attributes = n.getAttributes();
/*    */         
/* 37 */         for (int j = 0; j < attributes.getLength(); j++) {
/*    */           
/* 39 */           Node attribute = attributes.item(j);
/*    */           
/* 41 */           String attributeName = attribute.getNodeName();
/* 42 */           System.out.println("灞炴€у悕:" + attributeName);
/*    */           
/* 44 */           String attributeValue = attribute.getNodeValue();
/* 45 */           System.out.println("灞炴€у€?" + attributeValue);
/*    */         } 
/*    */       } 
/*    */ 
/*    */ 
/*    */       
/* 51 */       NodeList childList = n.getChildNodes();
/* 52 */       for (int x = 0; x < childList.getLength(); x++) {
/*    */         
/* 54 */         Node childNode = childList.item(x);
/*    */         
/* 56 */         if (childNode instanceof Element) {
/*    */ 
/*    */           
/* 59 */           String childNodeName = childNode.getNodeName();
/* 60 */           System.out.println("瀛愯妭鐐瑰悕:" + childNodeName);
/*    */ 
/*    */           
/* 63 */           String childNodeValue = childNode.getTextContent();
/*    */           
/* 65 */           System.out.println("瀛愯妭鐐瑰€?" + childNodeValue);
/*    */         } 
/*    */       } 
/* 68 */       showElem(n.getChildNodes());
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\civilcheckmgmt\flowinfo\Xmltest.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
