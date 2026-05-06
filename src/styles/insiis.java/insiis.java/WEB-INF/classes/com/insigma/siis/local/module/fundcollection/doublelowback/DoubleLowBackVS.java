/*    */ package WEB.com.insigma.siis.local.module.fundcollection.doublelowback;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.odin.framework.sys.print.PrintManager;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.OrgArchiveregEventBS;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.fundcollect.bs.DoubleLowBackBS;
/*    */ import com.insigma.siis.local.module.fundcollection.doublelowback.DoubleLowBackDTO;
/*    */ import com.insigma.siis.local.module.fundcollection.doublelowback.QueryDTO;
/*    */ 
/*    */ 
/*    */ public class DoubleLowBackVS
/*    */   extends VSSupport
/*    */ {
/*    */   public int check(Long aac001) throws AppException {
/* 18 */     DoubleLowBackBS bs = new DoubleLowBackBS();
/* 19 */     return bs.check(aac001);
/*    */   }
/*    */   
/*    */   public QueryDTO getAb10Info(Long aac001, Long aae041, Long aae042, String ezd001, Long aaz001, String aae140) throws AppException {
/* 23 */     DoubleLowBackBS bs = new DoubleLowBackBS();
/* 24 */     return bs.getAb10Info(aac001, aae041, aae042, ezd001, aaz001, aae140);
/*    */   }
/*    */   
/*    */   public QueryDTO getAc43Info(Long eaz035) throws AppException {
/* 28 */     DoubleLowBackBS bs = new DoubleLowBackBS();
/* 29 */     return bs.getAc43Info(eaz035);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public Long save(DoubleLowBackDTO dto) throws AppException {
/* 36 */     Long aaz002 = null;
/*    */     try {
/* 38 */       aaz002 = BusinessLogBS.initializeBusLog("A20022", "1");
/* 39 */     } catch (Exception e) {
/* 40 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!");
/*    */     } 
/* 42 */     dto.setAaz002(aaz002);
/* 43 */     OrgArchiveregEventBS orgbs = new OrgArchiveregEventBS();
/*    */     try {
/* 45 */       dto.setAaz308(orgbs.getAaz308(dto.getAaz002(), "AC13"));
/* 46 */     } catch (Exception e) {
/* 47 */       throw new AppException("鐢熸垚閫€璐逛簨浠舵棩蹇椾俊鎭紝杩斿洖浜嬩欢ID鍑洪敊!", e);
/*    */     } 
/*    */ 
/*    */     
/* 51 */     DoubleLowBackBS bs = new DoubleLowBackBS();
/* 52 */     bs.save(dto);
/* 53 */     AuditManager.addAudit(aaz002);
/*    */     
/* 55 */     PrintManager.addBillPrint("JX01010085", "", "aaz002 " + aaz002, true, 1);
/* 56 */     PrintManager.addBillPrint("JX01010086", "", "aaz002 " + aaz002, true, 2);
/* 57 */     PrintManager.addBillPrint("JX01010087", "", "aaz002 " + aaz002, true, 3);
/* 58 */     return aaz002;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void audit(Long aaz002) throws AppException {
/* 65 */     DoubleLowBackBS bs = new DoubleLowBackBS();
/* 66 */     bs.audit(aaz002);
/* 67 */     BusinessLogBS.auditBusLog(aaz002, "1", "1");
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\fundcollection\doublelowback\DoubleLowBackVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
