/*    */ package WEB.com.insigma.siis.local.module.communitymgmt.retiredeclaredeath;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.communitymgmt.bs.RetireDeclareDeathBS;
/*    */ import com.insigma.siis.local.business.communitymgmt.bs.RetireDeclareDeathDTO;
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
/*    */ public class RetireDeclareDeathVS
/*    */   extends VSSupport
/*    */ {
/*    */   public RetireDeclareDeathDTO getRetirePersonInfo(Long aac001) throws AppException {
/* 22 */     RetireDeclareDeathBS bs = new RetireDeclareDeathBS();
/* 23 */     if (!bs.checkPersonIsRetireOrNot(aac001).booleanValue()) {
/* 24 */       throw new AppException("璇ヤ汉鍛樻槸鍦ㄨ亴浜哄憳锛屼笉鏄€€浼戜汉鍛?);
/*    */     }
/* 26 */     return bs.getRetirePersonInfo(aac001);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(RetireDeclareDeathDTO dto) throws AppException {
/* 35 */     (new RetireDeclareDeathBS()).save(dto);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\communitymgmt\retiredeclaredeath\RetireDeclareDeathVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
