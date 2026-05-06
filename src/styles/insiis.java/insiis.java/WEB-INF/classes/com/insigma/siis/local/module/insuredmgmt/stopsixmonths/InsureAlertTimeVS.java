/*    */ package WEB.com.insigma.siis.local.module.insuredmgmt.stopsixmonths;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.accountmanage.bs.InsureAlertTimeEventBS;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.UnitsPublicBS;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogDTO;
/*    */ import com.insigma.siis.local.module.insuredmgmt.stopsixmonths.InsureAlertTimeDTO;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class InsureAlertTimeVS
/*    */   extends VSSupport
/*    */ {
/*    */   public InsureAlertTimeDTO findAc02Info(Long aac001) throws AppException {
/* 20 */     UnitsPublicBS bs = new UnitsPublicBS();
/* 21 */     return bs.findAc02Info(aac001);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public Long save(InsureAlertTimeDTO svdto) throws AppException {
/* 29 */     BusinessLogDTO logDto = new BusinessLogDTO();
/* 30 */     logDto.setAaa121("A90108");
/* 31 */     Long aaz002 = null;
/*    */     try {
/* 33 */       aaz002 = BusinessLogBS.initializeBusLog("A90108", "1");
/* 34 */     } catch (Exception e) {
/* 35 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!", e);
/*    */     } 
/* 37 */     svdto.setAaz002(aaz002);
/* 38 */     InsureAlertTimeEventBS bs = new InsureAlertTimeEventBS();
/* 39 */     bs.save(svdto);
/* 40 */     return aaz002;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\insuredmgmt\stopsixmonths\InsureAlertTimeVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
