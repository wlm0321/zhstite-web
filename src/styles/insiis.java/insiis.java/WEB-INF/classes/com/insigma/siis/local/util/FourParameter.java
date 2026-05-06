/*    */ package WEB.com.insigma.siis.local.util;
/*    */ 
/*    */ import com.insigma.siis.local.util.ThreeParameter;
/*    */ 
/*    */ public class FourParameter<keyName, valueName, threeName, typeName>
/*    */   extends ThreeParameter<keyName, valueName, typeName> {
/*    */   public threeName getTongzhang() {
/*  8 */     return this.tongzhang;
/*    */   }
/*    */   private threeName tongzhang;
/*    */   public void setTongzhang(threeName tongzhang) {
/* 12 */     this.tongzhang = tongzhang;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public FourParameter() {}
/*    */ 
/*    */   
/*    */   public FourParameter(keyName key, valueName value, threeName tongzhang, typeName msg) {
/* 21 */     super(key, value, msg);
/* 22 */     this.tongzhang = tongzhang;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\loca\\util\FourParameter.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
