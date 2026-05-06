/*     */ package WEB.com.insigma.siis.local.webservice.util;
/*     */ 
/*     */ import java.io.ByteArrayOutputStream;
/*     */ import java.io.StringReader;
/*     */ import javax.xml.bind.JAXBContext;
/*     */ import javax.xml.bind.JAXBException;
/*     */ import javax.xml.bind.Marshaller;
/*     */ import javax.xml.bind.Unmarshaller;
/*     */ import org.apache.log4j.Logger;
/*     */ import org.xml.sax.InputSource;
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
/*     */ public class XmlUtil
/*     */ {
/*     */   private static final String DEFAULT_XOENCODING = "utf-8";
/*     */   private static final String DEFAULT_OXENCODING = "utf-8";
/*  30 */   private static final Logger log = Logger.getLogger(com.insigma.siis.local.webservice.util.XmlUtil.class);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Object Xml2Object(String xml, Class targetClass) throws Exception {
/*     */     try {
/*  41 */       JAXBContext context = JAXBContext.newInstance(new Class[] { targetClass });
/*  42 */       InputSource is = new InputSource();
/*  43 */       is.setEncoding("utf-8");
/*  44 */       StringReader xmlStr = new StringReader(xml);
/*  45 */       is.setCharacterStream(xmlStr);
/*  46 */       Unmarshaller unmarshaller = context.createUnmarshaller();
/*  47 */       Object object = unmarshaller.unmarshal(is);
/*  48 */       return object;
/*  49 */     } catch (JAXBException e) {
/*  50 */       log.error("Xml杞崲Object澶辫触", e);
/*  51 */       throw new Exception(e);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static String Object2Xml(Object object) throws Exception {
/*  62 */     ByteArrayOutputStream baos = null;
/*     */     try {
/*  64 */       JAXBContext context = JAXBContext.newInstance(new Class[] { object.getClass() });
/*  65 */       Marshaller marshal = context.createMarshaller();
/*  66 */       marshal.setProperty("jaxb.formatted.output", Boolean.valueOf(false));
/*  67 */       marshal.setProperty("jaxb.encoding", "utf-8");
/*  68 */       marshal.setProperty("jaxb.fragment", Boolean.valueOf(false));
/*  69 */       baos = new ByteArrayOutputStream();
/*  70 */       marshal.marshal(object, baos);
/*  71 */       return new String(baos.toByteArray(), "utf-8");
/*  72 */     } catch (JAXBException e) {
/*  73 */       log.error("Object杞崲Xml澶辫触", e);
/*  74 */       throw new Exception(e);
/*     */     } finally {
/*  76 */       if (baos != null) {
/*     */         try {
/*  78 */           baos.close();
/*  79 */         } catch (Exception exception) {}
/*     */       }
/*     */     } 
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
/*     */   public static String Object2Xml(Object object, boolean format) throws Exception {
/*  94 */     ByteArrayOutputStream baos = null;
/*     */     try {
/*  96 */       JAXBContext context = JAXBContext.newInstance(new Class[] { object.getClass() });
/*  97 */       Marshaller marshal = context.createMarshaller();
/*  98 */       marshal.setProperty("jaxb.formatted.output", Boolean.valueOf(format));
/*  99 */       marshal.setProperty("jaxb.encoding", "utf-8");
/* 100 */       marshal.setProperty("jaxb.fragment", Boolean.valueOf(false));
/* 101 */       baos = new ByteArrayOutputStream();
/* 102 */       marshal.marshal(object, baos);
/* 103 */       return baos.toString();
/* 104 */     } catch (JAXBException e) {
/* 105 */       log.error("Object杞崲Xml澶辫触", e);
/* 106 */       throw new Exception(e);
/*     */     } finally {
/* 108 */       if (baos != null) {
/*     */         try {
/* 110 */           baos.close();
/* 111 */         } catch (Exception exception) {}
/*     */       }
/*     */     } 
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
/*     */   public static String Object2Xml(Object object, boolean format, String xmlEncoding) throws Exception {
/* 127 */     ByteArrayOutputStream baos = null;
/*     */     try {
/* 129 */       JAXBContext context = JAXBContext.newInstance(new Class[] { object.getClass() });
/* 130 */       Marshaller marshal = context.createMarshaller();
/* 131 */       marshal.setProperty("jaxb.formatted.output", Boolean.valueOf(format));
/* 132 */       marshal.setProperty("jaxb.encoding", (xmlEncoding != null && !"".equals(xmlEncoding)) ? xmlEncoding : "utf-8");
/* 133 */       baos = new ByteArrayOutputStream();
/* 134 */       marshal.marshal(object, baos);
/* 135 */       return baos.toString();
/* 136 */     } catch (JAXBException e) {
/* 137 */       log.error("Object杞崲Xml澶辫触", e);
/* 138 */       throw new Exception(e);
/*     */     } finally {
/* 140 */       if (baos != null)
/*     */         try {
/* 142 */           baos.close();
/* 143 */         } catch (Exception exception) {} 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\webservic\\util\XmlUtil.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
