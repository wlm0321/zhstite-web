/*    */ package WEB.com.insigma.siis.local.module.Qmcb.util;
/*    */ 
/*    */ import java.io.BufferedInputStream;
/*    */ import java.io.FileInputStream;
/*    */ 
/*    */ public class CreateGrid
/*    */ {
/*    */   public static void main(String[] args) throws Exception {
/*  9 */     read("D:/111.txt");
/*    */   }
/*    */   
/*    */   public static void read(String path) throws Exception {
/* 13 */     BufferedInputStream bis = new BufferedInputStream(new FileInputStream(path));
/* 14 */     String ss1 = "";
/* 15 */     byte[] b = new byte[1024];
/* 16 */     int len = 0;
/* 17 */     while ((len = bis.read(b)) != -1) {
/* 18 */       String str = new String(b, 0, len);
/* 19 */       ss1 = String.valueOf(ss1) + str;
/*    */     } 
/* 21 */     String res = "\t<odin:gridWithPagingTool  property='grid1'  height='450' width='799' pageSize='500'autoFill='false' url='/common/pageQueryAction.do?method=query'>\n\t\t<odin:gridJsonDataModel root='data' totalProperty='totalCount'>\n\t\t\t<odin:gridDataCol name='check' />";
/*    */ 
/*    */ 
/*    */     
/* 25 */     String[] ss = ss1.split("\n"); int i;
/* 26 */     for (i = 0; i < ss.length; i++) {
/* 27 */       String[] ss2 = ss[i].split("\t");
/* 28 */       if (i == ss.length - 1) {
/* 29 */         res = String.valueOf(res) + "\t\t\t<odin:gridDataCol name='" + ss2[0] + "' isLast='true'  />\n";
/*    */       } else {
/* 31 */         res = String.valueOf(res) + "\t\t\t<odin:gridDataCol name='" + ss2[0] + "' />\n";
/*    */       } 
/*    */     } 
/* 34 */     res = String.valueOf(res) + "\t\t</odin:gridJsonDataModel>\n\t\t<odin:gridColumnModel>\n\t\t\t<odin:gridRowNumColumn />\n";
/* 35 */     res = String.valueOf(res) + "\t\t\t<odin:gridColumn  header='selectall' gridName='grid1' dataIndex='check' editor='checkbox' edited='true'/>\n";
/* 36 */     for (i = 0; i < ss.length; i++) {
/* 37 */       String[] ss2 = ss[i].split("\t");
/* 38 */       if (i == ss.length - 1)
/* 39 */       { if (ss2.length == 5)
/* 40 */         { res = String.valueOf(res) + "\t\t\t<odin:gridColumn header='" + ss2[4].replaceAll("\r", "") + "' dataIndex='" + ss2[0] + "' width='80' editor='text' edited='true' isLast='true'  />\n"; }
/* 41 */         else { res = String.valueOf(res) + "\t\t\t<odin:gridColumn header='' dataIndex='" + ss2[0] + "' width='80' editor='text' edited='true' isLast='true'  />\n"; }
/*    */          }
/* 43 */       else if (ss2.length == 5)
/* 44 */       { res = String.valueOf(res) + "\t\t\t<odin:gridColumn header='" + ss2[4].replaceAll("\r", "") + "' dataIndex='" + ss2[0] + "' width='80' editor='text' edited='true'  />\n"; }
/* 45 */       else { res = String.valueOf(res) + "\t\t\t<odin:gridColumn header='' dataIndex='" + ss2[0] + "' width='80' editor='text' edited='true' />\n"; }
/*    */     
/*    */     } 
/* 48 */     res = String.valueOf(res) + "\t\t</odin:gridColumnModel>\n\t\t<odin:gridJsonData>\n{ 'totalCount':0, 'data':[] }\n\t</odin:gridJsonData>";
/* 49 */     System.out.println(res);
/*    */   }
/*    */   public void read2(String path) throws Exception {
/* 52 */     BufferedInputStream bis = new BufferedInputStream(new FileInputStream(path));
/* 53 */     String ss1 = "";
/* 54 */     byte[] b = new byte[1024];
/* 55 */     int len = 0;
/* 56 */     while ((len = bis.read(b)) != -1) {
/* 57 */       String str = new String(b, 0, len);
/* 58 */       ss1 = String.valueOf(ss1) + str;
/*    */     } 
/* 60 */     String ss3 = ss1.replaceAll(System.getProperty("line.separator"), "");
/* 61 */     String[] ss = ss3.split(",  ");
/* 62 */     for (int i = 0; i < ss.length; i++) {
/*    */       
/* 64 */       String[] ss2 = ss[i].split(" ");
/* 65 */       String[] ss4 = new String[ss2.length];
/* 66 */       for (int j = 0; j < ss2.length; j++) {
/* 67 */         ss4[j] = ss2[j];
/*    */       }
/* 69 */       String[] ss5 = ss4[1].split("\\(");
/* 70 */       String aa = "<property name=\"" + ss4[0] + "\" type=\"java.lang.";
/* 71 */       if (ss5[0].matches("NUMBER"))
/* 72 */       { if (ss5.length > 1)
/* 73 */         { if ((ss5[1].split(",")).length > 1)
/* 74 */           { aa = String.valueOf(aa) + "Double\">\n<column name=\"" + ss4[0]; }
/* 75 */           else { aa = String.valueOf(aa) + "Long\">\n<column name=\"" + ss4[0] + "\" length=\"" + ss5[1].split("\\)")[0]; }  }
/* 76 */         else { aa = String.valueOf(aa) + "Long\">\n<column name=\"" + ss4[0]; }
/*    */          }
/* 78 */       else if (ss5[0].matches("DATE"))
/* 79 */       { aa = String.valueOf(aa) + "DATE\">\n<column name=\"" + ss4[0]; }
/* 80 */       else if (ss5.length > 1)
/* 81 */       { aa = String.valueOf(aa) + "String\">\n<column name=\"" + ss4[0] + "\" length=\"" + ss5[1].split("\\)")[0]; }
/* 82 */       else { aa = String.valueOf(aa) + "String\">\n<column name=\"" + ss4[0]; }
/* 83 */        if (ss4[ss4.length - 1].matches("null"))
/* 84 */       { aa = String.valueOf(aa) + "\" not-null=\"true\" />\n</property>"; }
/* 85 */       else { aa = String.valueOf(aa) + "\"/>\n</property>"; }
/* 86 */        System.out.println(aa);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\Qmc\\util\CreateGrid.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
