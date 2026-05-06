/*    */ package WEB.com.insigma.siis.local.module.fundcollection.fundback;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.UnitsPublicBS;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.module.fundcollection.fundback.BalancereturnBS;
/*    */ import com.insigma.siis.local.module.fundcollection.fundback.balancereDTO;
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
/*    */ public class BalancereturenVS
/*    */   extends VSSupport
/*    */ {
/*    */   public Double findAc38Mx(Long aac001) throws AppException {
/* 23 */     UnitsPublicBS payBs = new UnitsPublicBS();
/* 24 */     return Double.valueOf(payBs.findAc38Mx(aac001));
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public Long blsave(balancereDTO dto) throws AppException {
/* 33 */     Long aaz002 = null;
/*    */     try {
/* 35 */       aaz002 = BusinessLogBS.initializeBusLog("A10103", "1");
/* 36 */     } catch (Exception e) {
/* 37 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!");
/*    */     } 
/*    */ 
/*    */     
/* 41 */     dto.setAaz002(aaz002);
/* 42 */     BalancereturnBS bs = new BalancereturnBS();
/* 43 */     bs.save(dto);
/*    */ 
/*    */     
/* 46 */     return aaz002;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\fundcollection\fundback\BalancereturenVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
