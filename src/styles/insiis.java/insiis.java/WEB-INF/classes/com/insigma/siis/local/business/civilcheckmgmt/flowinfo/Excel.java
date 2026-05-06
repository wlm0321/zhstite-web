/*    */ package WEB.com.insigma.siis.local.business.civilcheckmgmt.flowinfo;
/*    */ 
/*    */ import com.insigma.siis.local.business.civilcheckmgmt.flowinfo.ExcelDTO;
/*    */ import java.io.File;
/*    */ import java.util.List;
/*    */ import jxl.Workbook;
/*    */ import jxl.format.Alignment;
/*    */ import jxl.format.Border;
/*    */ import jxl.format.BorderLineStyle;
/*    */ import jxl.format.CellFormat;
/*    */ import jxl.format.Colour;
/*    */ import jxl.format.VerticalAlignment;
/*    */ import jxl.write.Label;
/*    */ import jxl.write.WritableCell;
/*    */ import jxl.write.WritableCellFormat;
/*    */ import jxl.write.WritableFont;
/*    */ import jxl.write.WritableSheet;
/*    */ import jxl.write.WritableWorkbook;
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
/*    */ public class Excel
/*    */ {
/*    */   public Boolean Excel(String pch, int hs, List<ExcelDTO> list, String path) throws Exception {
/* 37 */     WritableWorkbook book = Workbook.createWorkbook(new File(path));
/* 38 */     WritableSheet sheet = book.createSheet("鍢夊叴姘戞斂", 1);
/* 39 */     sheet.setRowView(0, 600);
/* 40 */     sheet.setRowView(1, 600);
/* 41 */     sheet.setRowView(2, 1200);
/* 42 */     sheet.setRowView(3, 500);
/* 43 */     sheet.setRowView(4, 400);
/* 44 */     sheet.setColumnView(0, 30);
/* 45 */     sheet.setColumnView(1, 30);
/* 46 */     sheet.setColumnView(2, 30);
/* 47 */     sheet.setColumnView(3, 30);
/* 48 */     sheet.setColumnView(4, 30);
/* 49 */     sheet.mergeCells(0, 0, 4, 0);
/* 50 */     WritableFont wfont = new WritableFont(WritableFont.createFont("瀹嬩綋"), 22, WritableFont.BOLD);
/* 51 */     WritableCellFormat font = new WritableCellFormat(wfont);
/* 52 */     font.setAlignment(Alignment.CENTRE);
/* 53 */     font.setWrap(true);
/* 54 */     sheet.addCell((WritableCell)new Label(0, 0, "娴欐睙鐪佺ぞ浼氭晳鍔╁搴粡娴庣姸鍐垫瘮瀵瑰崗鏌ョ敵璇疯〃", (CellFormat)font));
/* 55 */     sheet.mergeCells(0, 1, 4, 1);
/* 56 */     wfont = new WritableFont(WritableFont.createFont("瀹嬩綋"), 20);
/* 57 */     font = new WritableCellFormat(wfont);
/* 58 */     font.setAlignment(Alignment.LEFT);
/* 59 */     font.setWrap(true);
/* 60 */     sheet.addCell((WritableCell)new Label(0, 1, "鐪佷綆鏀跺叆瀹跺涵鏍稿涓績锛?, (CellFormat)font));
/* 61 */     sheet.mergeCells(0, 2, 4, 2);
/* 62 */     wfont = new WritableFont(WritableFont.createFont("瀹嬩綋"), 14);
/* 63 */     font = new WritableCellFormat(wfont);
/* 64 */     font.setVerticalAlignment(VerticalAlignment.CENTRE);
/* 65 */     font.setWrap(true);
/* 66 */     sheet.addCell((WritableCell)new Label(0, 2, "    鍥犲叾浠栫ぞ浼氭晳鍔╂牳瀵归渶瑕侊紝闇€鏍稿鍗忔煡瀵硅薄" + hs + "鎴? + list.size() + "浜虹殑閾惰瀛樻淇℃伅銆傛娆℃牳瀵瑰瓨娆炬爣鍑嗭細鍐滀笟" + (((ExcelDTO)list.get(0)).getHkc182().doubleValue() * 48.0D) + "鍏冿紝闈炲啘涓? + (((ExcelDTO)list.get(0)).getHkc183().doubleValue() * 48.0D) + "鍏冦€傛湰娆℃牳瀵规壒娆′负锛? + pch + "銆?, (CellFormat)font));
/* 67 */     sheet.mergeCells(0, 3, 4, 3);
/* 68 */     wfont = new WritableFont(WritableFont.createFont("瀹嬩綋"), 14);
/* 69 */     font = new WritableCellFormat(wfont);
/* 70 */     font.setAlignment(Alignment.LEFT);
/* 71 */     font.setWrap(true);
/* 72 */     sheet.addCell((WritableCell)new Label(0, 3, "鎵归噺琛ㄥ涓嬶細", (CellFormat)font));
/* 73 */     wfont = new WritableFont(WritableFont.createFont("瀹嬩綋"), 11);
/* 74 */     font = new WritableCellFormat(wfont);
/* 75 */     font.setAlignment(Alignment.LEFT);
/* 76 */     font.setWrap(true);
/* 77 */     font.setBorder(Border.ALL, BorderLineStyle.THIN, Colour.BLACK);
/* 78 */     sheet.addCell((WritableCell)new Label(0, 4, "鎴蜂富濮撳悕", (CellFormat)font));
/* 79 */     sheet.addCell((WritableCell)new Label(1, 4, "涓庢埛涓诲叧绯?, (CellFormat)font));
/* 80 */     sheet.addCell((WritableCell)new Label(2, 4, "鎴愬憳濮撳悕", (CellFormat)font));
/* 81 */     sheet.addCell((WritableCell)new Label(3, 4, "韬唤璇佸彿鐮?, (CellFormat)font));
/* 82 */     sheet.addCell((WritableCell)new Label(4, 4, "鎴峰彛鎬ц川", (CellFormat)font));
/* 83 */     for (int i = 0; i < list.size(); i++) {
/* 84 */       sheet.addCell((WritableCell)new Label(0, 5 + i, ((ExcelDTO)list.get(i)).getAac003_1(), (CellFormat)font));
/* 85 */       sheet.addCell((WritableCell)new Label(1, 5 + i, ((ExcelDTO)list.get(i)).getHkc072(), (CellFormat)font));
/* 86 */       sheet.addCell((WritableCell)new Label(2, 5 + i, ((ExcelDTO)list.get(i)).getAac003(), (CellFormat)font));
/* 87 */       sheet.addCell((WritableCell)new Label(3, 5 + i, ((ExcelDTO)list.get(i)).getAae135(), (CellFormat)font));
/* 88 */       sheet.addCell((WritableCell)new Label(4, 5 + i, ((ExcelDTO)list.get(i)).getHkc073(), (CellFormat)font));
/*    */     } 
/* 90 */     book.write();
/* 91 */     book.close();
/* 92 */     return Boolean.valueOf(true);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\civilcheckmgmt\flowinfo\Excel.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
