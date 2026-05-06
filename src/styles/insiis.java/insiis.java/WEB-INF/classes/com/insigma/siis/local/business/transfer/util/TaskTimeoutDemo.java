/*    */ package WEB.com.insigma.siis.local.business.transfer.util;
/*    */ 
/*    */ import com.insigma.siis.local.business.transfer.util.MyTask;
/*    */ import java.util.concurrent.Callable;
/*    */ import java.util.concurrent.ExecutionException;
/*    */ import java.util.concurrent.ExecutorService;
/*    */ import java.util.concurrent.Executors;
/*    */ import java.util.concurrent.Future;
/*    */ import java.util.concurrent.TimeUnit;
/*    */ import java.util.concurrent.TimeoutException;
/*    */ 
/*    */ public class TaskTimeoutDemo {
/*    */   public String jiaoyi(int time, String baowen) {
/* 14 */     ExecutorService exec = Executors.newCachedThreadPool();
/* 15 */     String result = testTask(exec, time, baowen);
/* 16 */     exec.shutdown();
/* 17 */     return result;
/*    */   }
/*    */   public String testTask(ExecutorService exec, int time, String baowen) {
/* 20 */     MyTask task = new MyTask();
/* 21 */     task.setBaowen(baowen);
/* 22 */     Future<String> future = exec.submit((Callable<String>)task);
/* 23 */     String taskReult = null;
/*    */     
/*    */     try {
/* 26 */       taskReult = future.get(time, TimeUnit.SECONDS);
/*    */     }
/* 28 */     catch (InterruptedException e) {
/* 29 */       taskReult = "涓荤嚎绋嬪湪绛夊緟璁＄畻缁撴灉鏃惰涓柇";
/* 30 */     } catch (ExecutionException e) {
/*    */       
/* 32 */       taskReult = "涓荤嚎绋嬬瓑寰呰绠楃粨鏋滐紝浣嗚绠楁姏鍑哄紓甯?;
/* 33 */     } catch (TimeoutException e) {
/*    */       
/* 35 */       taskReult = "涓荤嚎绋嬬瓑寰呰绠楃粨鏋滆秴鏃讹紝鍥犳涓柇浠诲姟绾跨▼";
/*    */     } 
/* 37 */     return taskReult;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\transfe\\util\TaskTimeoutDemo.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
