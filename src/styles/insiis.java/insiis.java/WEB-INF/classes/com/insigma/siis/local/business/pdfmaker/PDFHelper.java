/*    */ package WEB.com.insigma.siis.local.business.pdfmaker;
/*    */ 
/*    */ import com.itextpdf.text.pdf.AcroFields;
/*    */ import com.itextpdf.text.pdf.BaseFont;
/*    */ import com.itextpdf.text.pdf.PdfReader;
/*    */ import com.itextpdf.text.pdf.PdfStamper;
/*    */ import java.io.FileOutputStream;
/*    */ import java.util.HashMap;
/*    */ import java.util.Map;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class PDFHelper
/*    */ {
/*    */   public static void pdfExport(String templateFile, String targetFile, Map<String, String> fieldMap) throws Exception {
/* 17 */     PdfReader reader = null;
/* 18 */     PdfStamper stamp = null;
/*    */     
/*    */     try {
/* 21 */       reader = new PdfReader(templateFile);
/*    */ 
/*    */       
/* 24 */       stamp = new PdfStamper(reader, new FileOutputStream(targetFile));
/*    */ 
/*    */ 
/*    */ 
/*    */       
/* 29 */       BaseFont bf = BaseFont.createFont("STSong-Light", "UniGB-UCS2-H", false);
/*    */ 
/*    */ 
/*    */       
/* 33 */       AcroFields form = stamp.getAcroFields();
/* 34 */       form.addSubstitutionFont(bf);
/*    */ 
/*    */       
/* 37 */       for (String key : fieldMap.keySet()) {
/* 38 */         form.setField(key, fieldMap.get(key));
/*    */       }
/*    */       
/* 41 */       stamp.setFormFlattening(true);
/*    */     
/*    */     }
/* 44 */     catch (Exception e) {
/* 45 */       e.printStackTrace();
/* 46 */       throw new Exception("杞寲PDF澶辫触", e);
/*    */     } finally {
/* 48 */       if (stamp != null) {
/*    */         try {
/* 50 */           stamp.close();
/* 51 */         } catch (Exception exception) {}
/*    */       }
/* 53 */       if (reader != null) {
/*    */         try {
/* 55 */           reader.close();
/* 56 */         } catch (Exception exception) {}
/*    */       }
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public static void main(String[] args) throws Exception {
/* 63 */     Map<String, String> map = new HashMap<String, String>();
/* 64 */     map.put("fill_3", "鍢夊叴甯傜涓€鍖婚櫌鍢夊叴甯傜涓€鍖婚櫌鍢夊叴甯傜涓€鍖婚櫌");
/* 65 */     map.put("fill_4", "330400100001");
/* 66 */     map.put("fill_5", "涓夌骇鐢茬瓑");
/* 67 */     map.put("nd", "2019");
/* 68 */     map.put("toggle_1", "On");
/* 69 */     map.put("aae135", "33262219710602052X");
/* 70 */     String templatePath = "D:/YBJSQD_template.pdf";
/* 71 */     String pdfOutPath = "D:/111.pdf";
/* 72 */     pdfExport(templatePath, pdfOutPath, map);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\pdfmaker\PDFHelper.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
