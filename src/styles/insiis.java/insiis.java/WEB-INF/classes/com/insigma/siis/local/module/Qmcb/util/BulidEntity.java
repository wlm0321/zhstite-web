/*    */ package WEB.com.insigma.siis.local.module.Qmcb.util;
/*    */ 
/*    */ import java.io.BufferedInputStream;
/*    */ import java.io.FileInputStream;
/*    */ 
/*    */ public class BulidEntity {
/*    */   public void read(String path) throws Exception {
/*  8 */     BufferedInputStream bis = new BufferedInputStream(new FileInputStream(path));
/*  9 */     String ss1 = "";
/* 10 */     byte[] b = new byte[1024];
/* 11 */     int len = 0;
/* 12 */     while ((len = bis.read(b)) != -1) {
/* 13 */       String str = new String(b, 0, len);
/* 14 */       ss1 = String.valueOf(ss1) + str;
/*    */     } 
/* 16 */     String ss3 = ss1.replaceAll(System.getProperty("line.separator"), "");
/* 17 */     String[] ss = ss3.split(",  ");
/* 18 */     for (int i = 0; i < ss.length; i++) {
/*    */       
/* 20 */       String[] ss2 = ss[i].split(" ");
/* 21 */       String[] ss4 = new String[ss2.length];
/* 22 */       for (int j = 0; j < ss2.length; j++) {
/* 23 */         ss4[j] = ss2[j];
/*    */       }
/* 25 */       String[] ss5 = ss4[1].split("\\(");
/* 26 */       if (ss5[0].matches("NUMBER"))
/* 27 */       { if (ss5.length > 1)
/* 28 */         { if ((ss5[1].split(",")).length > 1)
/* 29 */           { System.out.println("private Double " + ss4[0]); }
/* 30 */           else { System.out.println("private Long " + ss4[0]); }  }
/* 31 */         else { System.out.println("private Long " + ss4[0]); }
/*    */          }
/* 33 */       else if (ss4[1].equals("DATE"))
/* 34 */       { System.out.println("private Date " + ss4[0]); }
/* 35 */       else { System.out.println("private String " + ss4[0]); }
/*    */     
/*    */     } 
/*    */   }
/*    */   public void read2(String path) throws Exception {
/* 40 */     BufferedInputStream bis = new BufferedInputStream(new FileInputStream(path));
/* 41 */     String ss1 = "";
/* 42 */     byte[] b = new byte[1024];
/* 43 */     int len = 0;
/* 44 */     while ((len = bis.read(b)) != -1) {
/* 45 */       String str = new String(b, 0, len);
/* 46 */       ss1 = String.valueOf(ss1) + str;
/*    */     } 
/* 48 */     String ss3 = ss1.replaceAll(System.getProperty("line.separator"), "");
/* 49 */     String[] ss = ss3.split(",  ");
/* 50 */     for (int i = 0; i < ss.length; i++) {
/*    */       
/* 52 */       String[] ss2 = ss[i].split(" ");
/* 53 */       String[] ss4 = new String[ss2.length];
/* 54 */       for (int j = 0; j < ss2.length; j++) {
/* 55 */         ss4[j] = ss2[j];
/*    */       }
/* 57 */       String[] ss5 = ss4[1].split("\\(");
/* 58 */       String aa = "<property name=\"" + ss4[0] + "\" type=\"java.lang.";
/* 59 */       if (ss5[0].matches("NUMBER"))
/* 60 */       { if (ss5.length > 1)
/* 61 */         { if ((ss5[1].split(",")).length > 1)
/* 62 */           { aa = String.valueOf(aa) + "Double\">\n<column name=\"" + ss4[0]; }
/* 63 */           else { aa = String.valueOf(aa) + "Long\">\n<column name=\"" + ss4[0] + "\" length=\"" + ss5[1].split("\\)")[0]; }  }
/* 64 */         else { aa = String.valueOf(aa) + "Long\">\n<column name=\"" + ss4[0]; }
/*    */          }
/* 66 */       else if (ss5[0].matches("DATE"))
/* 67 */       { aa = String.valueOf(aa) + "DATE\">\n<column name=\"" + ss4[0]; }
/* 68 */       else if (ss5.length > 1)
/* 69 */       { aa = String.valueOf(aa) + "String\">\n<column name=\"" + ss4[0] + "\" length=\"" + ss5[1].split("\\)")[0]; }
/* 70 */       else { aa = String.valueOf(aa) + "String\">\n<column name=\"" + ss4[0]; }
/* 71 */        if (ss4[ss4.length - 1].matches("null"))
/* 72 */       { aa = String.valueOf(aa) + "\" not-null=\"true\" />\n</property>"; }
/* 73 */       else { aa = String.valueOf(aa) + "\"/>\n</property>"; }
/* 74 */        System.out.println(aa);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\Qmc\\util\BulidEntity.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
