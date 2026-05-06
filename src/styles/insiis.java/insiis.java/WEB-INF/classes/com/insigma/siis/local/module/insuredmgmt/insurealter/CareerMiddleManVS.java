/*    */ package WEB.com.insigma.siis.local.module.insuredmgmt.insurealter;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.AlertRetireDTO;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.CareerMiddleManBS;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.UnitsPublicBS;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogDTO;
/*    */ 
/*    */ public class CareerMiddleManVS
/*    */   extends VSSupport {
/*    */   public boolean checkCareerMiddleMan(Long aac001) throws AppException {
/* 15 */     UnitsPublicBS bs = new UnitsPublicBS();
/* 16 */     return bs.checkCareerMiddleMan(aac001);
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
/*    */   public Long save(AlertRetireDTO savedto) throws AppException {
/* 30 */     BusinessLogDTO logDto = new BusinessLogDTO();
/* 31 */     logDto.setAaa121("A90110");
/* 32 */     Long aaz002 = null;
/*    */     try {
/* 34 */       aaz002 = BusinessLogBS.initializeBusLog("A90110", "1");
/* 35 */     } catch (Exception e) {
/* 36 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!", e);
/*    */     } 
/* 38 */     savedto.setAaz002(aaz002);
/* 39 */     CareerMiddleManBS bs = new CareerMiddleManBS();
/* 40 */     bs.save(savedto);
/* 41 */     AuditManager.addAudit(aaz002);
/* 42 */     return aaz002;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\insuredmgmt\insurealter\CareerMiddleManVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
