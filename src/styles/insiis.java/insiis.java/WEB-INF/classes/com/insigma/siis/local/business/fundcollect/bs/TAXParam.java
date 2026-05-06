/*    */ package WEB.com.insigma.siis.local.business.fundcollect.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class TAXParam
/*    */ {
/*    */   public String get4205(String tempLinkid, String flag) throws AppException {
/* 13 */     StringBuffer buff = new StringBuffer();
/* 14 */     buff.append("|4205~|~00~|~000000000000000000~|~0000000000~|~                              ~|~");
/* 15 */     buff.append("330400~|~~|~~|~~|~~|~" + tempLinkid + "~|~~|~~|~~|~~|~" + flag + "~|~");
/* 16 */     int count = 512 - buff.length();
/* 17 */     for (int i = 0; i < count; i++) {
/* 18 */       buff.append(" ");
/*    */     }
/*    */     
/* 21 */     return buff.toString();
/*    */   }
/*    */   
/*    */   public Long getLinkid() throws AppException {
/* 25 */     return Long.valueOf(HBUtil.getSequence("SEQ_LINKID").toString());
/*    */   }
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
/*    */   public String get4211(String linkid, String dsqybm, String aae030, String aae031) throws AppException {
/* 68 */     StringBuffer buff = new StringBuffer();
/* 69 */     buff.append("|4211~|~00~|~000000000000000000~|~0000000000~|~                              ~|~");
/* 70 */     buff.append("330400003~|~AL~|~" + dsqybm + "~|~~|~~|~~|~" + aae030 + "~|~" + aae031 + "~|~");
/* 71 */     int count = 512 - buff.length();
/* 72 */     for (int i = 0; i < count; i++) {
/* 73 */       buff.append(" ");
/*    */     }
/*    */     
/* 76 */     return buff.toString();
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\fundcollect\bs\TAXParam.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
