/*     */ package WEB.com.insigma.siis.local.module.fundcollection.planwithinback;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.sys.print.PrintManager;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.ArchivesPublicBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogDTO;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.DeferredContrApplyBS;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.FillmedYearApplyBS;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.PlanWithinBackBS;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.StaffFill;
/*     */ import com.insigma.siis.local.module.fundcollection.planwithinback.PlanWithinBackDTO;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insurereg.Ac20DTO;
/*     */ import com.insigma.siis.local.util.KeyAndValueDTO;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class PlanWithinBackVS
/*     */   extends VSSupport
/*     */ {
/*     */   private Long sno;
/*     */   
/*     */   public List<KeyAndValueDTO<Long, String>> getOrg(Long aac001) throws AppException {
/*  49 */     List<KeyAndValueDTO<Long, String>> list = (new ArchivesPublicBS()).getPersonnelInsuranceCompany(aac001);
/*  50 */     return list;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<Ac20DTO> getPersonnelInsuranceInfo(Long aac001, Long aaz001) throws AppException {
/*  61 */     List<Ac20DTO> list = (new ArchivesPublicBS()).getFillInsuranceInfo(aac001, aaz001, "1");
/*  62 */     if (list == null || list.isEmpty())
/*  63 */       throw new AppException("璇ヤ汉鍛樻病鏈夊弬淇濅俊鎭?"); 
/*  64 */     return list;
/*     */   }
/*     */   
/*     */   public String getPersondiscontinue(Long aac001) throws AppException {
/*  68 */     return (new DeferredContrApplyBS()).getPersondiscontinue(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getAab454(Long aaz001) throws AppException {
/*  78 */     return (new FillmedYearApplyBS()).getAab454(aaz001);
/*     */   }
/*     */ 
/*     */   
/*     */   public String getEab014(Long aaz001) throws AppException {
/*  83 */     return (new StaffFill()).getEab014(aaz001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object save(PlanWithinBackDTO dto) throws AppException {
/*  91 */     BusinessLogDTO logDto = new BusinessLogDTO();
/*  92 */     Long aaz308 = null;
/*     */     
/*     */     try {
/*  95 */       this.sno = BusinessLogBS.initializeBusLog("A20086", "1");
/*  96 */       dto.setAaz002(this.sno);
/*  97 */       aaz308 = BusinessLogBS.initializeBusEvent(this.sno, "AC45");
/*  98 */     } catch (Exception e) {
/*  99 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!");
/*     */     } 
/* 101 */     dto.setAaz308(aaz308);
/* 102 */     dto.setAaz002(this.sno);
/* 103 */     PlanWithinBackBS bs = new PlanWithinBackBS();
/* 104 */     bs.save(dto);
/* 105 */     AuditManager.addAudit(this.sno);
/*     */     
/* 107 */     PrintManager.addBillPrint("JX01010130", "", "aaz002 " + this.sno, true, 1);
/* 108 */     PrintManager.addBillPrint("JX01010131", "", "aaz002 " + this.sno, true, 2);
/* 109 */     PrintManager.addBillPrint("JX01010132", "", "aaz002 " + this.sno, true, 3);
/*     */     
/* 111 */     return this.sno;
/*     */   }
/*     */ 
/*     */   
/*     */   public void audit(Long businessID) throws AppException {
/* 116 */     PlanWithinBackBS bs = new PlanWithinBackBS();
/* 117 */     bs.audit(businessID);
/* 118 */     BusinessLogBS.auditBusLog(businessID, "1", "1");
/*     */   }
/*     */   
/*     */   public boolean isTreatment(Long aac001, Long eaz036, Long eaz037) throws AppException {
/* 122 */     StaffFill fill = new StaffFill();
/* 123 */     return fill.isTreatment(aac001, eaz036, eaz037);
/*     */   }
/*     */ 
/*     */   
/*     */   public void isRepeatPayment(Long aac001, String aae140, Long eaz036, Long eaz037) throws AppException {
/* 128 */     PlanWithinBackBS bs = new PlanWithinBackBS();
/* 129 */     bs.isRepeatPayment(aac001, aae140, eaz036, eaz037);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\fundcollection\planwithinback\PlanWithinBackVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
