/*     */ package WEB.com.insigma.siis.local.business.shujujiaohuan;
/*     */ 
/*     */ import com.insigma.odin.framework.ActionSupport;
/*     */ import java.io.File;
/*     */ import java.io.IOException;
/*     */ import java.lang.reflect.Field;
/*     */ import java.util.List;
/*     */ import javax.xml.parsers.DocumentBuilder;
/*     */ import javax.xml.parsers.DocumentBuilderFactory;
/*     */ import javax.xml.parsers.ParserConfigurationException;
/*     */ import javax.xml.transform.Transformer;
/*     */ import javax.xml.transform.TransformerFactory;
/*     */ import javax.xml.transform.dom.DOMSource;
/*     */ import javax.xml.transform.stream.StreamResult;
/*     */ import org.w3c.dom.CDATASection;
/*     */ import org.w3c.dom.DOMException;
/*     */ import org.w3c.dom.Document;
/*     */ import org.w3c.dom.Element;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ShujujiaohuanBS<E, T>
/*     */   extends ActionSupport
/*     */ {
/*     */   public Boolean ping(E lie, List<T> lit, String path) throws IOException, ParserConfigurationException {
/* 109 */     DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
/* 110 */     DocumentBuilder builder = factory.newDocumentBuilder();
/*     */     
/* 112 */     Document doc = builder.newDocument();
/*     */     
/* 114 */     Class<?> c = lie.getClass();
/* 115 */     Element e = doc.createElement("DATA");
/* 116 */     Element root = doc.createElement(c.getSimpleName());
/* 117 */     Field[] fs = c.getDeclaredFields();
/*     */     
/* 119 */     for (int j = 0; j < fs.length; j++) {
/* 120 */       Field field = fs[j];
/* 121 */       field.setAccessible(true);
/*     */       
/* 123 */       Element name = doc.createElement(field.getName());
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*     */       try {
/* 129 */         if (field.get(lie) == null || field.get(lie).equals("null")) {
/*     */           
/* 131 */           CDATASection cdata = doc.createCDATASection("");
/* 132 */           name.appendChild(cdata);
/*     */         } else {
/*     */           
/* 135 */           CDATASection cdata = doc.createCDATASection(field.get(lie).toString());
/* 136 */           name.appendChild(cdata);
/*     */         } 
/* 138 */       } catch (IllegalArgumentException e1) {
/*     */         
/* 140 */         e1.printStackTrace();
/* 141 */       } catch (DOMException e1) {
/*     */         
/* 143 */         e1.printStackTrace();
/* 144 */       } catch (IllegalAccessException e1) {
/*     */         
/* 146 */         e1.printStackTrace();
/*     */       } 
/* 148 */       root.appendChild(name);
/*     */     } 
/* 150 */     e.appendChild(root);
/*     */ 
/*     */     
/* 153 */     for (int i = 0; i < lit.size(); i++) {
/* 154 */       Class<?> c1 = lit.get(i).getClass();
/* 155 */       Field[] fs1 = c1.getDeclaredFields();
/*     */       
/* 157 */       Element root1 = doc.createElement(c1.getSimpleName());
/* 158 */       for (int k = 0; k < fs1.length; k++) {
/* 159 */         Field field = fs1[k];
/* 160 */         field.setAccessible(true);
/* 161 */         Element name = doc.createElement(field.getName());
/*     */         try {
/* 163 */           if (field.get(lit.get(i)) == null || field.get(lit.get(i)).equals("null")) {
/*     */             
/* 165 */             CDATASection cdata = doc.createCDATASection(" ");
/* 166 */             name.appendChild(cdata);
/*     */           } else {
/*     */             
/* 169 */             CDATASection cdata = doc.createCDATASection(field.get(lit.get(i)).toString());
/* 170 */             name.appendChild(cdata);
/*     */           } 
/* 172 */         } catch (IllegalArgumentException e1) {
/*     */           
/* 174 */           e1.printStackTrace();
/* 175 */         } catch (DOMException e1) {
/*     */           
/* 177 */           e1.printStackTrace();
/* 178 */         } catch (IllegalAccessException e1) {
/*     */           
/* 180 */           e1.printStackTrace();
/*     */         } 
/* 182 */         root1.appendChild(name);
/*     */       } 
/* 184 */       e.appendChild(root1);
/*     */     } 
/* 186 */     doc.appendChild(e);
/*     */     
/* 188 */     boolean a = doc2XmlFile(doc, path);
/* 189 */     return Boolean.valueOf(a);
/*     */   }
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
/*     */   public boolean doc2XmlFile(Document document, String filename) {
/* 203 */     boolean flag = true;
/*     */     try {
/* 205 */       TransformerFactory tFactory = TransformerFactory.newInstance();
/* 206 */       Transformer transformer = tFactory.newTransformer();
/*     */       
/* 208 */       transformer.setOutputProperty("encoding", "GBK");
/* 209 */       DOMSource source = new DOMSource(document);
/* 210 */       StreamResult result = new StreamResult(new File(filename));
/* 211 */       transformer.transform(source, result);
/* 212 */     } catch (Exception ex) {
/* 213 */       flag = false;
/* 214 */       ex.printStackTrace();
/*     */     } 
/* 216 */     return flag;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\shujujiaohuan\ShujujiaohuanBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
