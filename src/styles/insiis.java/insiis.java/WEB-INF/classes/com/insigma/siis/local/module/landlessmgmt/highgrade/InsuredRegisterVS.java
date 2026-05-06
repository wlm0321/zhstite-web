/*    */ package WEB.com.insigma.siis.local.module.landlessmgmt.highgrade;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogDTO;
/*    */ import com.insigma.siis.local.business.landlessmgmt.bs.InsuredRegisterBS;
/*    */ import com.insigma.siis.local.business.landlessmgmt.bs.InsuredRegisterDTO;
/*    */ import com.insigma.siis.local.module.landlessmgmt.highgrade.ReportPrintDto;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class InsuredRegisterVS
/*    */   extends VSSupport
/*    */ {
/* 18 */   InsuredRegisterBS bs = new InsuredRegisterBS();
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public InsuredRegisterDTO getUnitHighGrade(Long aaz001) throws AppException {
/* 27 */     return this.bs.findUnitsHighGrade(aaz001);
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
/*    */   public InsuredRegisterDTO getOffsetMoney(Long aac001, Long aaz001, Long aic020) throws AppException {
/* 40 */     return this.bs.getOffsetMoney(aac001, aaz001, aic020);
/*    */   }
/*    */ 
/*    */   
/*    */   public ReportPrintDto save(InsuredRegisterDTO dto) throws AppException {
/* 45 */     BusinessLogDTO logDto = new BusinessLogDTO();
/* 46 */     logDto.setAaa121(dto.getAaa121());
/* 47 */     Long aaz002 = null;
/*    */     try {
/* 49 */       aaz002 = BusinessLogBS.initializeBusLog(dto.getAaa121(), "1");
/* 50 */     } catch (Exception e) {
/* 51 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!", e);
/*    */     } 
/* 53 */     dto.setAaz002(aaz002);
/*    */     
/* 55 */     ReportPrintDto printDto = this.bs.save(dto);
/*    */ 
/*    */     
/* 58 */     AuditManager.addAudit(aaz002);
/*    */ 
/*    */     
/* 61 */     return printDto;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void audit(Long aaz002) throws AppException {
/* 69 */     BusinessLogBS.auditBusLog(aaz002, "1", "1");
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\landlessmgmt\highgrade\InsuredRegisterVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
