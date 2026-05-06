/*    */ package WEB.com.insigma.siis.local.business.fundcollect.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.siis.local.business.fundcollect.bs.BANKParam;
/*    */ import com.insigma.siis.local.business.fundcollect.bs.BANKSocket;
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
/*    */ public class BANKService
/*    */ {
/*    */   public void send1101(Long linkid, String aae008, Long aae002) throws AppException {
/* 19 */     String tempLinkid = linkid.toString();
/* 20 */     int length = tempLinkid.length();
/* 21 */     for (int i = 0; i < 12 - length; i++) {
/* 22 */       tempLinkid = " " + tempLinkid;
/*    */     }
/* 24 */     String send = (new BANKParam()).get1101(tempLinkid, aae008, aae002);
/* 25 */     BANKSocket.request(String.valueOf(tempLinkid) + send, aae008);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\fundcollect\bs\BANKService.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
