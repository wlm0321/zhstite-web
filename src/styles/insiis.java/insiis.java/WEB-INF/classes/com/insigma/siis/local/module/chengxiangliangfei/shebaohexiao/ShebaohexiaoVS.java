/*    */ package WEB.com.insigma.siis.local.module.chengxiangliangfei.shebaohexiao;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.ShebaohexiaoBS;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.module.chengxiangliangfei.shebaohexiao.HX6205DTO;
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
/*    */ public class ShebaohexiaoVS
/*    */   extends VSSupport
/*    */ {
/*    */   public Long save(HX6205DTO dto) throws AppException {
/* 32 */     Long aaz002 = BusinessLogBS.initializeBusLog("A20184", "2");
/* 33 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "TX6212");
/* 34 */     ShebaohexiaoBS bs = new ShebaohexiaoBS();
/* 35 */     bs.save(dto);
/* 36 */     return aaz002;
/*    */   }
/*    */   
/*    */   public void audit(Long aaz002) throws AppException {}
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\chengxiangliangfei\shebaohexiao\ShebaohexiaoVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
