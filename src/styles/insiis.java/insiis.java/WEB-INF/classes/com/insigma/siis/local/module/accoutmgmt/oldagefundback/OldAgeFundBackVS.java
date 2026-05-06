/*    */ package WEB.com.insigma.siis.local.module.accoutmgmt.oldagefundback;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.odin.framework.sys.print.PrintManager;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ArchiveQueryDTO;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.OrgArchiveregEventBS;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*    */ import com.insigma.siis.local.business.fundcollect.bs.FundBackBS;
/*    */ import com.insigma.siis.local.module.fundcollection.fundback.FundBackDTO;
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
/*    */ public class OldAgeFundBackVS
/*    */   extends VSSupport
/*    */ {
/*    */   public ArchiveQueryDTO getAc43Info(Long aac001, Long aae041, Long aae042, String ezd001, Long aaz001, String aae140) throws AppException {
/* 28 */     FundBackBS bs = new FundBackBS();
/* 29 */     return bs.getAc43Info(aac001, aae041, aae042, ezd001, aaz001, aae140);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public Long save(FundBackDTO dto) throws AppException {
/* 38 */     Long aaz002 = null;
/*    */     try {
/* 40 */       aaz002 = BusinessLogBS.initializeBusLog("A21022", "1");
/* 41 */     } catch (Exception e) {
/* 42 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!");
/*    */     } 
/* 44 */     dto.setAaz002(aaz002);
/* 45 */     OrgArchiveregEventBS orgbs = new OrgArchiveregEventBS();
/*    */     try {
/* 47 */       dto.setAaz308(orgbs.getAaz308(dto.getAaz002(), "AC13"));
/* 48 */     } catch (Exception e) {
/* 49 */       throw new AppException("鐢熸垚閫€璐逛簨浠舵棩蹇椾俊鎭紝杩斿洖浜嬩欢ID鍑洪敊!", e);
/*    */     } 
/* 51 */     FundBackBS bs = new FundBackBS();
/*    */     
/* 53 */     bs.save(dto);
/* 54 */     AuditManager.addAudit(aaz002);
/*    */     
/* 56 */     PrintManager.addBillPrint("JX11040601", "", "aaz002 " + aaz002, true, 1);
/* 57 */     PrintManager.addBillPrint("JX11040602", "", "aaz002 " + aaz002, true, 2);
/* 58 */     PrintManager.addBillPrint("JX11040603", "", "aaz002 " + aaz002, true, 3);
/*    */ 
/*    */     
/* 61 */     return aaz002;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void audit(Long businessID) throws AppException {
/* 68 */     BusinessLogBS.eventAudit(businessID, (IEventAudit)new Object(this));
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
/* 81 */     PrintManager.addBillPrint("JX11040601", "", "aaz002 " + businessID, true, 1);
/* 82 */     PrintManager.addBillPrint("JX11040602", "", "aaz002 " + businessID, true, 2);
/* 83 */     PrintManager.addBillPrint("JX11040603", "", "aaz002 " + businessID, true, 3);
/* 84 */     BusinessLogBS.auditBusLog(businessID, "1", "1");
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\accoutmgmt\oldagefundback\OldAgeFundBackVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
