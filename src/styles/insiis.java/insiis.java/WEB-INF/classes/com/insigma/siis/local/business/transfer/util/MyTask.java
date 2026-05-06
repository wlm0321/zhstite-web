/*    */ package WEB.com.insigma.siis.local.business.transfer.util;
/*    */ 
/*    */ import com.insigma.siis.local.business.transfer.util.MainJiaoyi;
/*    */ import java.util.concurrent.Callable;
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
/*    */ class MyTask
/*    */   implements Callable<String>
/*    */ {
/*    */   private String baowen;
/*    */   
/*    */   public String getBaowen() {
/* 43 */     return this.baowen;
/*    */   }
/*    */   public void setBaowen(String baowen) {
/* 46 */     this.baowen = baowen;
/*    */   }
/*    */   
/*    */   public String call() throws Exception {
/* 50 */     MainJiaoyi mjy = new MainJiaoyi();
/*    */     
/* 52 */     return mjy.serv(this.baowen);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\transfe\\util\MyTask.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
