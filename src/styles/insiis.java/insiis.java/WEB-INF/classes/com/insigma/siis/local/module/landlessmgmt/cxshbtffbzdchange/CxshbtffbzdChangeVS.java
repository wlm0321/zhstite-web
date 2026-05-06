/*    */ package WEB.com.insigma.siis.local.module.landlessmgmt.cxshbtffbzdchange;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogDTO;
/*    */ import com.insigma.siis.local.business.landlessmgmt.bs.CxshbtffbzdChangeBS;
/*    */ import com.insigma.siis.local.business.landlessmgmt.bs.CxshbtffbzdChangeDTO;
/*    */ import com.insigma.siis.local.module.suburbiamgmt.newbenefitconfirm.BenefitConfirmPrintDTO;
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
/*    */ public class CxshbtffbzdChangeVS
/*    */   extends VSSupport
/*    */ {
/*    */   private Long aaz002;
/*    */   
/*    */   public CxshbtffbzdChangeDTO getPersonJbInfo(Long aac001) throws AppException {
/* 31 */     CxshbtffbzdChangeBS bs = new CxshbtffbzdChangeBS();
/* 32 */     CxshbtffbzdChangeDTO dto = new CxshbtffbzdChangeDTO();
/* 33 */     dto = bs.getPersonInfo(aac001);
/* 34 */     return dto;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public BenefitConfirmPrintDTO save(CxshbtffbzdChangeDTO dto) throws Exception {
/* 41 */     BusinessLogDTO logDto = new BusinessLogDTO();
/* 42 */     BenefitConfirmPrintDTO bcpdto = new BenefitConfirmPrintDTO();
/* 43 */     logDto.setAaa121("A20993");
/*    */     try {
/* 45 */       this.aaz002 = BusinessLogBS.initializeBusLog("A20993", "1");
/* 46 */     } catch (Exception e) {
/* 47 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!");
/*    */     } 
/* 49 */     dto.setAaz002(this.aaz002);
/* 50 */     CxshbtffbzdChangeBS bs = new CxshbtffbzdChangeBS();
/* 51 */     dto.setAaz002(this.aaz002);
/* 52 */     bs.save(dto);
/* 53 */     AuditManager.addAudit(this.aaz002);
/* 54 */     return bcpdto;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void audit(Long aaz002) throws AppException {
/*    */     try {
/* 64 */       BusinessLogBS.auditBusLog(aaz002, "1", "1");
/* 65 */     } catch (Exception e) {
/* 66 */       throw new AppException("瀹℃牳浜嬩欢鍑洪敊", e);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\landlessmgmt\cxshbtffbzdchange\CxshbtffbzdChangeVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
