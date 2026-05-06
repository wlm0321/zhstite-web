/*    */ package WEB.com.insigma.siis.local.util;
/*    */ 
/*    */ import com.insigma.siis.local.util.KeyAndValueDTO;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class ThreeParameter<keyName, valueName, typeName>
/*    */   extends KeyAndValueDTO<keyName, valueName>
/*    */ {
/*    */   typeName msg;
/*    */   
/*    */   public ThreeParameter() {}
/*    */   
/*    */   public ThreeParameter(keyName key, valueName value, typeName msg) {
/* 20 */     super(key, value);
/* 21 */     this.msg = msg;
/*    */   }
/*    */   
/*    */   public ThreeParameter(keyName key, valueName value) {
/* 25 */     super(key, value);
/*    */   }
/*    */   
/*    */   public typeName getMsg() {
/* 29 */     return this.msg;
/*    */   }
/*    */   public void setMsg(typeName msg) {
/* 32 */     this.msg = msg;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\loca\\util\ThreeParameter.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
