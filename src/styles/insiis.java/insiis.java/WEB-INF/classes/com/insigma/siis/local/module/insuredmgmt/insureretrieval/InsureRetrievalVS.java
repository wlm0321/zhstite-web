/*     */ package WEB.com.insigma.siis.local.module.insuredmgmt.insureretrieval;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.sys.print.PrintManager;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonnelShuXingDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ShuXingAlterBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac02;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogDTO;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insureretrieval.InsureRetrievalDTO;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insureretrieval.InsureRetrievalEventBS;
/*     */ import java.util.List;
/*     */ 
/*     */ public class InsureRetrievalVS
/*     */   extends VSSupport
/*     */ {
/*     */   public boolean checkAac001(Long aac001) throws AppException {
/*  21 */     ShuXingAlterBS bs = new ShuXingAlterBS();
/*  22 */     List<Ac02> ac02Lst = bs.checkInsureInfotwo(aac001, "12");
/*  23 */     if (ac02Lst != null && !ac02Lst.isEmpty()) {
/*  24 */       return false;
/*     */     }
/*  26 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public PersonnelShuXingDTO getPersonnelShuXing(Long aac001) throws AppException {
/*  37 */     ShuXingAlterBS bs = new ShuXingAlterBS();
/*  38 */     return bs.getPersonnelShuXing(aac001);
/*     */   }
/*     */   
/*     */   public boolean checkInsure(Long aac001) throws AppException {
/*  42 */     ShuXingAlterBS bs = new ShuXingAlterBS();
/*  43 */     List<Ac02> ac02Lst = bs.checkInsureInfotwo(aac001, "10");
/*  44 */     if (ac02Lst != null && !ac02Lst.isEmpty()) {
/*  45 */       return false;
/*     */     }
/*  47 */     return true;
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
/*     */ 
/*     */ 
/*     */   
/*     */   public Long save(InsureRetrievalDTO dto) throws AppException {
/*  62 */     BusinessLogDTO logDto = new BusinessLogDTO();
/*  63 */     logDto.setAaa121(dto.getAaa121());
/*  64 */     Long aaz002 = null;
/*     */     try {
/*  66 */       aaz002 = BusinessLogBS.initializeBusLog(dto.getAaa121(), "1");
/*  67 */     } catch (Exception e) {
/*  68 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!", e);
/*     */     } 
/*  70 */     InsureRetrievalEventBS bs = new InsureRetrievalEventBS();
/*  71 */     dto.setAaz002(aaz002);
/*  72 */     dto.setAac001(dto.getAac001_1());
/*  73 */     bs.save(dto);
/*  74 */     AuditManager.addAudit(aaz002);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  80 */     PrintManager.addBillPrint("JX01019091", "", "sno " + aaz002, true, 1);
/*     */     
/*  82 */     PrintManager.addBillPrint("JX01019093", "", "sno " + aaz002, true, 1);
/*  83 */     PrintManager.addBillPrint("JX01019094", "", "sno " + aaz002, true, 1);
/*  84 */     return aaz002;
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
/*     */ 
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/*  98 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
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
/*     */     try {
/* 116 */       BusinessLogBS.auditBusLog(aaz002, "1", "1");
/* 117 */     } catch (Exception e) {
/* 118 */       throw new AppException("瀹℃牳浜嬩欢鍑洪敊", e);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\insuredmgmt\insureretrieval\InsureRetrievalVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
