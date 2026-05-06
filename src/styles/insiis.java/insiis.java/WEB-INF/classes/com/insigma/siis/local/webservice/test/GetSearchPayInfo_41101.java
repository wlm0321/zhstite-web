/*    */ package WEB.com.insigma.siis.local.webservice.test;
/*    */ 
/*    */ import com.insigma.siis.local.webservice.CZCollectionTradeService;
/*    */ 
/*    */ 
/*    */ public class GetSearchPayInfo_41101
/*    */ {
/*    */   public static void main(String[] args) throws Exception {
/*  9 */     String sendxml = "";
/* 10 */     sendxml = String.valueOf(sendxml) + "<?xml version=\"1.0\" encoding=\"utf-8\" ?>";
/* 11 */     sendxml = String.valueOf(sendxml) + "<ROOT>";
/* 12 */     sendxml = String.valueOf(sendxml) + "\t<REQUEST>";
/* 13 */     sendxml = String.valueOf(sendxml) + "\t\t<PARAM NAME=\"NOTICENO\">010002</PARAM>";
/* 14 */     sendxml = String.valueOf(sendxml) + "\t\t<PARAM NAME=\"CHANNELNO\">441</PARAM>";
/* 15 */     sendxml = String.valueOf(sendxml) + "\t\t<PARAM NAME=\"ORIGINALNOTICENO\">23</PARAM>";
/* 16 */     sendxml = String.valueOf(sendxml) + "\t\t<PARAM NAME=\"YWCODE\">414</PARAM>";
/* 17 */     sendxml = String.valueOf(sendxml) + "     </REQUEST>";
/* 18 */     sendxml = String.valueOf(sendxml) + " \t <RESPONSE>";
/* 19 */     sendxml = String.valueOf(sendxml) + "\t </RESPONSE>";
/* 20 */     sendxml = String.valueOf(sendxml) + "</ROOT>";
/*    */     
/* 22 */     CZCollectionTradeService tradeservice = new CZCollectionTradeService();
/* 23 */     tradeservice.GetSearchPay_Info(sendxml);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\webservice\test\GetSearchPayInfo_41101.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
