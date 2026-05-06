/*     */ package WEB.com.insigma.siis.local.business.civilcheckmgmt.flowinfo;
/*     */ 
/*     */ import com.insigma.siis.local.business.civilcheckmgmt.flowinfo.Yhio;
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
/*     */ 
/*     */ public class Yhtoxml<E, T>
/*     */ {
/*     */   public Boolean loadXml(E lie, E lia, List<T> lit, E lib, String[] arr, String path) throws IOException {
/*  24 */     boolean flag = true;
/*  25 */     Document document = DocumentHelper.createDocument();
/*  26 */     document.setXMLEncoding("gbk");
/*  27 */     Element root = document.addElement("request");
/*  28 */     Class<?> c = lie.getClass();
/*  29 */     Element pic_extra = root.addElement("hd_ztqk");
/*  30 */     Field[] fs = c.getDeclaredFields();
/*  31 */     for (int j = 0; j < fs.length; j++) {
/*  32 */       Field field = fs[j];
/*  33 */       field.setAccessible(true);
/*     */       try {
/*  35 */         if (field.get(lie) == null || field.get(lie).equals("null")) {
/*  36 */           pic_extra.addElement(field.getName()).addText("<![CDATA[]]>");
/*     */         } else {
/*  38 */           pic_extra.addElement(field.getName()).addText("<![CDATA[" + field.get(lie) + "]]>");
/*     */         } 
/*  40 */       } catch (IllegalArgumentException e) {
/*  41 */         e.printStackTrace();
/*  42 */       } catch (IllegalAccessException e) {
/*  43 */         e.printStackTrace();
/*     */       } 
/*     */     } 
/*     */     
/*  47 */     Class<?> c1 = lia.getClass();
/*  48 */     Element pic_extra1 = root.addElement("hd_jtxx");
/*  49 */     Field[] fs1 = c1.getDeclaredFields();
/*  50 */     for (int k = 0; k < fs1.length; k++) {
/*  51 */       Field field = fs1[k];
/*  52 */       field.setAccessible(true);
/*     */       try {
/*  54 */         if (field.get(lia) == null || field.get(lia).equals("null")) {
/*  55 */           pic_extra1.addElement(field.getName()).addText("<![CDATA[]]>");
/*     */         } else {
/*  57 */           pic_extra1.addElement(field.getName()).addText("<![CDATA[" + field.get(lia) + "]]>");
/*     */         } 
/*  59 */       } catch (IllegalArgumentException e) {
/*  60 */         e.printStackTrace();
/*  61 */       } catch (IllegalAccessException e) {
/*  62 */         e.printStackTrace();
/*     */       } 
/*     */     } 
/*     */     
/*  66 */     for (int i = 0; i < lit.size(); i++) {
/*  67 */       Class<?> c2 = lit.get(i).getClass();
/*  68 */       Field[] fs2 = c2.getDeclaredFields();
/*  69 */       Element pic_extra2 = root.addElement("hd_person");
/*  70 */       for (int i1 = 0; i1 < fs2.length; i1++) {
/*  71 */         Field field = fs2[i1];
/*  72 */         field.setAccessible(true);
/*     */         try {
/*  74 */           if (field.get(lit.get(i)) == null || field.get(lit.get(i)).equals("null")) {
/*  75 */             pic_extra2.addElement(field.getName()).addText("<![CDATA[]]>");
/*     */           } else {
/*  77 */             pic_extra2.addElement(field.getName()).addText("<![CDATA[" + field.get(lit.get(i)) + "]]>");
/*     */           } 
/*  79 */         } catch (IllegalArgumentException e) {
/*  80 */           e.printStackTrace();
/*  81 */         } catch (IllegalAccessException e) {
/*  82 */           e.printStackTrace();
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/*  87 */     Class<?> c3 = lib.getClass();
/*  88 */     Element pic_extra3 = root.addElement("mz_file");
/*  89 */     Field[] fs3 = c3.getDeclaredFields();
/*  90 */     for (int n = 0; n < fs3.length; n++) {
/*  91 */       Field field = fs3[n];
/*  92 */       field.setAccessible(true);
/*     */       try {
/*  94 */         if (field.get(lib) == null || field.get(lib).equals("null")) {
/*  95 */           pic_extra3.addElement(field.getName()).addText("<![CDATA[]]>");
/*     */         } else {
/*  97 */           pic_extra3.addElement(field.getName()).addText("<![CDATA[" + field.get(lib) + "]]>");
/*     */         } 
/*  99 */       } catch (IllegalArgumentException e) {
/* 100 */         e.printStackTrace();
/* 101 */       } catch (IllegalAccessException e) {
/* 102 */         e.printStackTrace();
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 107 */     for (int m = 0; m < arr.length; m++) {
/* 108 */       Element pic_extra4 = root.addElement("mz_file_body");
/* 109 */       pic_extra4.addElement("file_path").addText(arr[m]);
/* 110 */       Yhio io = new Yhio();
/* 111 */       String lj = "/home/weblogic/ftp" + arr[m].substring(17);
/*     */       
/* 113 */       String str1 = io.readFile(lj);
/* 114 */       pic_extra4.addElement("file_context").addText(str1.replace("\n", ""));
/*     */     } 
/*     */     
/* 117 */     String xml3 = formatXml(document, "gbk", false);
/* 118 */     PrintWriter pw = null;
/*     */     try {
/* 120 */       pw = new PrintWriter(path);
/* 121 */       pw.write(xml3);
/* 122 */     } catch (FileNotFoundException e) {
/* 123 */       e.printStackTrace();
/*     */     } finally {
/* 125 */       pw.close();
/*     */     } 
/* 127 */     return Boolean.valueOf(flag);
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
/* 139 */     OutputFormat format = OutputFormat.createPrettyPrint();
/* 140 */     format.setEncoding(charset);
/* 141 */     StringWriter sw = new StringWriter();
/* 142 */     XMLWriter xw = new XMLWriter(sw, format);
/* 143 */     xw.setEscapeText(istrans);
/*     */     try {
/* 145 */       xw.write(document);
/* 146 */       xw.flush();
/* 147 */       xw.close();
/* 148 */     } catch (IOException e) {
/* 149 */       System.out.println("鏍煎紡鍖朮ML鏂囨。鍙戠敓寮傚父锛岃妫€鏌ワ紒");
/* 150 */       e.printStackTrace();
/*     */     } 
/* 152 */     return sw.toString();
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\civilcheckmgmt\flowinfo\Yhtoxml.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
