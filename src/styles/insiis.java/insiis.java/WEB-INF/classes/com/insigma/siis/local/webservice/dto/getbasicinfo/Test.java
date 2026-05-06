/*    */ package WEB.com.insigma.siis.local.webservice.dto.getbasicinfo;
/*    */ 
/*    */ import com.insigma.siis.local.webservice.CZCollectionTradeService;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class Test
/*    */ {
/*    */   public static void main(String[] args) throws Exception {
/* 12 */     String sendinfo = "";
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
/* 28 */     sendinfo = String.valueOf(sendinfo) + "<?xml version=\"1.0\" encoding=\"utf-8\" ?>";
/* 29 */     sendinfo = String.valueOf(sendinfo) + "<ROOT>";
/* 30 */     sendinfo = String.valueOf(sendinfo) + "\t<REQUEST>";
/* 31 */     sendinfo = String.valueOf(sendinfo) + "\t\t<PARAM NAME=\"CHANNELNO\">010002</PARAM>";
/* 32 */     sendinfo = String.valueOf(sendinfo) + "\t\t<PARAM NAME=\"CHECKCODE\">441</PARAM>";
/* 33 */     sendinfo = String.valueOf(sendinfo) + "     </REQUEST>";
/* 34 */     sendinfo = String.valueOf(sendinfo) + "\t<RESPONSE/>";
/* 35 */     sendinfo = String.valueOf(sendinfo) + "</ROOT>";
/*    */ 
/*    */     
/* 38 */     CZCollectionTradeService czse = new CZCollectionTradeService();
/* 39 */     czse.Get_Basic_Info(sendinfo);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\webservice\dto\getbasicinfo\Test.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
