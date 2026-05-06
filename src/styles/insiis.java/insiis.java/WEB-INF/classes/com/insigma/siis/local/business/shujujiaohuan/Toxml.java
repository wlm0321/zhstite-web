/*     */ package WEB.com.insigma.siis.local.business.shujujiaohuan;
/*     */ 
/*     */ import java.io.File;
/*     */ import java.io.FileNotFoundException;
/*     */ import java.io.IOException;
/*     */ import java.io.PrintWriter;
/*     */ import java.io.StringWriter;
/*     */ import java.lang.reflect.Field;
/*     */ import java.util.List;
/*     */ import org.dom4j.Document;
/*     */ import org.dom4j.DocumentHelper;
/*     */ import org.dom4j.Element;
/*     */ import org.dom4j.io.OutputFormat;
/*     */ import org.dom4j.io.XMLWriter;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class Toxml<E, T>
/*     */ {
/*     */   public Boolean loadXml(E lie, List<T> lit, String path) {
/*  23 */     boolean flag = true;
/*  24 */     Document document = DocumentHelper.createDocument();
/*  25 */     document.setXMLEncoding("gbk");
/*  26 */     Element root = document.addElement("DATA");
/*  27 */     Class<?> c = lie.getClass();
/*  28 */     Element pic_extra = root.addElement("sr_main_da");
/*  29 */     Field[] fs = c.getDeclaredFields();
/*  30 */     for (int j = 0; j < fs.length; j++) {
/*  31 */       Field field = fs[j];
/*  32 */       field.setAccessible(true);
/*     */       try {
/*  34 */         if (field.get(lie) == null || field.get(lie).equals("null")) {
/*  35 */           pic_extra.addElement(field.getName()).addText("<![CDATA[]]>");
/*     */         } else {
/*  37 */           pic_extra.addElement(field.getName()).addText("<![CDATA[" + field.get(lie) + "]]>");
/*     */         } 
/*  39 */       } catch (IllegalArgumentException e) {
/*  40 */         e.printStackTrace();
/*  41 */       } catch (IllegalAccessException e) {
/*  42 */         e.printStackTrace();
/*     */       } 
/*     */     } 
/*     */     
/*  46 */     for (int i = 0; i < lit.size(); i++) {
/*  47 */       Class<?> c1 = lit.get(i).getClass();
/*  48 */       Field[] fs1 = c1.getDeclaredFields();
/*  49 */       Element pic_extra1 = root.addElement("sr_detail_da");
/*  50 */       for (int k = 0; k < fs1.length; k++) {
/*  51 */         Field field = fs1[k];
/*  52 */         field.setAccessible(true);
/*     */         try {
/*  54 */           if (field.get(lit.get(i)) == null || field.get(lit.get(i)).equals("null")) {
/*  55 */             pic_extra1.addElement(field.getName()).addText("<![CDATA[]]>");
/*     */           } else {
/*  57 */             pic_extra1.addElement(field.getName()).addText("<![CDATA[" + field.get(lit.get(i)) + "]]>");
/*     */           } 
/*  59 */         } catch (IllegalArgumentException e) {
/*  60 */           e.printStackTrace();
/*  61 */         } catch (IllegalAccessException e) {
/*  62 */           e.printStackTrace();
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/*  67 */     String xml3 = formatXml(document, "gbk", false);
/*  68 */     PrintWriter pw = null;
/*     */     try {
/*  70 */       pw = new PrintWriter(new File(path));
/*  71 */       pw.write(xml3);
/*  72 */     } catch (FileNotFoundException e) {
/*  73 */       e.printStackTrace();
/*     */     } finally {
/*  75 */       pw.close();
/*     */     } 
/*  77 */     return Boolean.valueOf(flag);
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
/*     */   public String formatXml(Document document, String charset, boolean istrans) {
/*  89 */     OutputFormat format = OutputFormat.createPrettyPrint();
/*  90 */     format.setEncoding(charset);
/*  91 */     StringWriter sw = new StringWriter();
/*  92 */     XMLWriter xw = new XMLWriter(sw, format);
/*  93 */     xw.setEscapeText(istrans);
/*     */     try {
/*  95 */       xw.write(document);
/*  96 */       xw.flush();
/*  97 */       xw.close();
/*  98 */     } catch (IOException e) {
/*  99 */       System.out.println("鏍煎紡鍖朮ML鏂囨。鍙戠敓寮傚父锛岃妫€鏌ワ紒");
/* 100 */       e.printStackTrace();
/*     */     } 
/* 102 */     return sw.toString();
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\shujujiaohuan\Toxml.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
