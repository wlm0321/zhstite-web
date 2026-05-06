/*    */ package WEB.com.insigma.siis.local.module.fundcollection.landpaymenttwo;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.fundcollect.bs.landpaymenttwoBS;
/*    */ import com.insigma.siis.local.module.fundcollection.landpaymenttwo.landpaymenttwoDto;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class landpaymenttwoVS
/*    */   extends VSSupport
/*    */ {
/*    */   public Long load(Long aac001) throws AppException {
/* 20 */     landpaymenttwoBS bs = new landpaymenttwoBS();
/* 21 */     return bs.load(aac001);
/*    */   }
/*    */   
/*    */   public Long save(landpaymenttwoDto dto) throws AppException {
/* 25 */     Long aaz002 = null;
/*    */     try {
/* 27 */       aaz002 = BusinessLogBS.initializeBusLog("A21099", "2");
/* 28 */     } catch (Exception exception) {}
/*    */ 
/*    */     
/* 31 */     landpaymenttwoBS bs = new landpaymenttwoBS();
/* 32 */     bs.save(dto);
/* 33 */     AuditManager.addAudit(aaz002);
/* 34 */     return aaz002;
/*    */   }
/*    */   
/*    */   public void audit(Long businessID) throws AppException {}
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\fundcollection\landpaymenttwo\landpaymenttwoVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
