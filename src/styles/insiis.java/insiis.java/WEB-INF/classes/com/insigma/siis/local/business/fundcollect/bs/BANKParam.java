/*    */ package WEB.com.insigma.siis.local.business.fundcollect.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ 
/*    */ 
/*    */ public class BANKParam
/*    */ {
/*    */   public Long getLinkid() throws AppException {
/* 10 */     return Long.valueOf(HBUtil.getSequence("SEQ_LINKID").toString());
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public String get1101(String linkid, String aae008, Long aae002) throws AppException {
/* 16 */     StringBuffer buff = new StringBuffer();
/* 17 */     buff.append("|1101~|~00~|~000000000000000000~|~0000000000~|~                              ~|~");
/* 18 */     buff.append(String.valueOf(aae008) + "~|~" + aae002 + "~|~0~|~~|~~|~");
/* 19 */     int count = 512 - buff.length();
/* 20 */     for (int i = 0; i < count; i++) {
/* 21 */       buff.append(" ");
/*    */     }
/*    */ 
/*    */     
/* 25 */     return buff.toString();
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\fundcollect\bs\BANKParam.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
