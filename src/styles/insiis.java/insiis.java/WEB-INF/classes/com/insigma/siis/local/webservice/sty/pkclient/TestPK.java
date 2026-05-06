/*    */ package WEB.com.insigma.siis.local.webservice.sty.pkclient;
/*    */ 
/*    */ import com.insigma.siis.local.webservice.sty.pkclient.WithHoldingBatchServer;
/*    */ import com.insigma.siis.local.webservice.sty.pkclient.WithHoldingBatchServerImplService;
/*    */ 
/*    */ public class TestPK
/*    */ {
/*    */   public static void main(String[] args) {
/*  9 */     String sendinfo = "<?xml version=\"1.0\" encoding=\"utf-8\"?>";
/* 10 */     sendinfo = String.valueOf(sendinfo) + "<ROOT> ";
/*    */ 
/*    */     
/* 13 */     sendinfo = String.valueOf(sendinfo) + "<REQUEST> ";
/* 14 */     sendinfo = String.valueOf(sendinfo) + "<PARAM NAME=\"REGICODE\">330700</PARAM>  ";
/* 15 */     sendinfo = String.valueOf(sendinfo) + "<PARAM NAME=\"CHANNELNO\">330701008</PARAM>  ";
/* 16 */     sendinfo = String.valueOf(sendinfo) + "<PARAM NAME=\"EXTBATCHNO\">33070100800000001</PARAM>  ";
/* 17 */     sendinfo = String.valueOf(sendinfo) + "<PARAM NAME=\"SENDDATE\">20170514</PARAM>  ";
/* 18 */     sendinfo = String.valueOf(sendinfo) + "<PARAM NAME=\"POSTACCOUNT\">929338093110028</PARAM>  ";
/* 19 */     sendinfo = String.valueOf(sendinfo) + "<PARAM NAME=\"TRADECODE\">01</PARAM>  ";
/* 20 */     sendinfo = String.valueOf(sendinfo) + "<PARAM NAME=\"FILENUM\">6</PARAM>  ";
/* 21 */     sendinfo = String.valueOf(sendinfo) + "<PARAM NAME=\"TOTALCOUNT\">11</PARAM>  ";
/* 22 */     sendinfo = String.valueOf(sendinfo) + "<PARAM NAME=\"TOTALMONEY\">1.1</PARAM>  ";
/* 23 */     sendinfo = String.valueOf(sendinfo) + "</REQUEST>";
/* 24 */     sendinfo = String.valueOf(sendinfo) + "<RESPONSE></RESPONSE>";
/* 25 */     sendinfo = String.valueOf(sendinfo) + "</ROOT>";
/* 26 */     System.out.println("鍙戦€佹姤鏂囷細" + sendinfo);
/* 27 */     WithHoldingBatchServerImplService service = new WithHoldingBatchServerImplService();
/*    */     
/* 29 */     WithHoldingBatchServer server = service.getWithHoldingBatchServerImplPort();
/*    */     
/* 31 */     String receiveinfo = server.getDownloadFileNotice(sendinfo);
/* 32 */     System.out.println("杩斿洖鎶ユ枃锛? + receiveinfo);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\webservice\sty\pkclient\TestPK.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
