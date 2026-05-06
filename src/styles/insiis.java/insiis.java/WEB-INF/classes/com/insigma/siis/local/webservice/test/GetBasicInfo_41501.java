/*    */ package WEB.com.insigma.siis.local.webservice.test;
/*    */ 
/*    */ import com.insigma.siis.local.webservice.CZCollectionTradeService;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class GetBasicInfo_41501
/*    */ {
/*    */   public static void main(String[] args) throws Exception {
/* 11 */     String sendxml = "";
/* 12 */     sendxml = String.valueOf(sendxml) + "<?xml version=\"1.0\" encoding=\"utf-8\" ?>";
/* 13 */     sendxml = String.valueOf(sendxml) + "<ROOT>";
/* 14 */     sendxml = String.valueOf(sendxml) + "\t<REQUEST>";
/* 15 */     sendxml = String.valueOf(sendxml) + "\t\t<PARAM NAME=\"CHANNELNO\">330001147</PARAM>";
/* 16 */     sendxml = String.valueOf(sendxml) + "\t\t<PARAM NAME=\"CHECKCODE\"></PARAM>";
/* 17 */     sendxml = String.valueOf(sendxml) + "     </REQUEST>";
/* 18 */     sendxml = String.valueOf(sendxml) + "\t<RESPONSE/>";
/* 19 */     sendxml = String.valueOf(sendxml) + "</ROOT>";
/*    */ 
/*    */     
/* 22 */     CZCollectionTradeService tradeservice = new CZCollectionTradeService();
/* 23 */     tradeservice.Get_Basic_Info(sendxml);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\webservice\test\GetBasicInfo_41501.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
