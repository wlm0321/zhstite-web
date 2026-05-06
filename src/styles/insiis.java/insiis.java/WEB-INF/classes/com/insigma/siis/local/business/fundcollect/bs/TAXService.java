/*     */ package WEB.com.insigma.siis.local.business.fundcollect.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.TAXParam;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.TAXSocket;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class TAXService
/*     */ {
/*     */   public void sTAX4205_single(Long linkid) throws AppException {
/*  38 */     String tempLinkid = linkid.toString();
/*  39 */     int length = tempLinkid.length();
/*  40 */     for (int i = 0; i < 12 - length; i++) {
/*  41 */       tempLinkid = "0" + tempLinkid;
/*     */     }
/*  43 */     String send = (new TAXParam()).get4205(tempLinkid, "single");
/*  44 */     TAXSocket.request(String.valueOf(tempLinkid) + send);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void sTAX4211(Long linkid, String dsqybm, Long aae030, Long aae031) throws AppException {
/* 130 */     String tempLinkid = linkid.toString();
/* 131 */     int length = tempLinkid.length();
/* 132 */     for (int i = 0; i < 12 - length; i++) {
/* 133 */       tempLinkid = "0" + tempLinkid;
/*     */     }
/* 135 */     String send = (new TAXParam()).get4211(tempLinkid, dsqybm, aae030.toString(), aae031.toString());
/* 136 */     TAXSocket.request(String.valueOf(tempLinkid) + send);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\fundcollect\bs\TAXService.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
