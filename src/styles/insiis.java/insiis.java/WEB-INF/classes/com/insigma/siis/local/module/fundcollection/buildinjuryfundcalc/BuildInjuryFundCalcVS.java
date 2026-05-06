/*     */ package WEB.com.insigma.siis.local.module.fundcollection.buildinjuryfundcalc;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.sys.print.PrintManager;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.OrgInfoPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.OrgInsureInfoDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.BuildInjuryBS;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.BuildInjuryDTO;
/*     */ import com.insigma.siis.local.util.SysCal;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class BuildInjuryFundCalcVS
/*     */   extends VSSupport
/*     */ {
/*     */   public List<OrgInsureInfoDTO> getAb02Info(Long aaz001) throws AppException {
/*  49 */     BuildInjuryBS bs = new BuildInjuryBS();
/*  50 */     return bs.getOrgInsureaae140(aaz001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Double buildInjuryCalc(Long aaz289, Double aae019) throws AppException {
/*  62 */     OrgInfoPublicBS bs = new OrgInfoPublicBS();
/*  63 */     return bs.buildInjuryCalc(aaz289, aae019);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Long save(BuildInjuryDTO dto) throws AppException {
/*  74 */     Long aaz002 = BusinessLogBS.initializeBusLog("A10022", "1");
/*     */     
/*  76 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "AB06");
/*  77 */     SysCal syscal = new SysCal();
/*  78 */     Long aae002 = Long.valueOf(syscal.getOpym().longValue() + syscal.getColMode());
/*  79 */     dto.setAaz308(aaz308);
/*  80 */     dto.setAaz002(aaz002);
/*  81 */     dto.setAae002(aae002);
/*  82 */     BuildInjuryBS bs = new BuildInjuryBS();
/*  83 */     bs.save(dto);
/*     */     
/*  85 */     AuditManager.addAudit(aaz002);
/*  86 */     PrintManager.addBillPrint("yw01010030", "", " sno " + aaz002, true, 1);
/*  87 */     return aaz002;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/*  94 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 104 */     PrintManager.addBillPrint("YW01010027", "", " aaz002 " + aaz002, true, 1);
/*     */ 
/*     */ 
/*     */     
/* 108 */     BusinessLogBS.auditBusLog(aaz002, "1", "1");
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\fundcollection\buildinjuryfundcalc\BuildInjuryFundCalcVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
