/*    */ package WEB.com.insigma.siis.local.business.civilcheckmgmt.flowinfo;
/*    */ 
/*    */ import com.insigma.siis.local.business.shujujiaohuan.SFTPUtils;
/*    */ import java.io.FileInputStream;
/*    */ import java.io.IOException;
/*    */ import java.io.InputStream;
/*    */ import sun.misc.BASE64Encoder;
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
/*    */ public class Yhio
/*    */ {
/*    */   public String readFile(String imgFile) throws IOException {
/* 36 */     InputStream in = null;
/* 37 */     byte[] data = (byte[])null;
/*    */ 
/*    */ 
/*    */ 
/*    */     
/*    */     try {
/* 43 */       String localfile = imgFile;
/* 44 */       String remotefile = "/bea/MZ" + localfile.substring(localfile.length() - 22);
/* 45 */       SFTPUtils sftp = new SFTPUtils();
/*    */ 
/*    */       
/* 48 */       sftp = new SFTPUtils("10.82.21.34", "weblogic", "weblogic");
/* 49 */       sftp.connect();
/*    */       
/* 51 */       sftp.downloadFile(imgFile.substring(0, 35), imgFile.substring(35), remotefile.substring(0, 8), remotefile.substring(8));
/*    */       
/* 53 */       in = new FileInputStream(remotefile);
/* 54 */       data = new byte[in.available()];
/* 55 */       in.read(data);
/* 56 */       in.close();
/*    */     }
/* 58 */     catch (IOException e) {
/*    */       
/* 60 */       e.printStackTrace();
/*    */     } 
/*    */     
/* 63 */     BASE64Encoder encoder = new BASE64Encoder();
/* 64 */     return encoder.encode(data);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\civilcheckmgmt\flowinfo\Yhio.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
