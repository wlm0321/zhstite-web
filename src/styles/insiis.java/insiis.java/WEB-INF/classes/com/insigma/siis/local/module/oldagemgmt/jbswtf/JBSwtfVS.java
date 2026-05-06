/*     */ package WEB.com.insigma.siis.local.module.oldagemgmt.jbswtf;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.sys.print.PrintManager;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ArchiveQueryDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.OrgArchiveregEventBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ import com.insigma.siis.local.business.oldage.bs.JBCashReturnBS;
/*     */ import com.insigma.siis.local.business.oldage.bs.JBSwtfBS;
/*     */ import com.insigma.siis.local.common.BankAccount.BankAccountDTO;
/*     */ import com.insigma.siis.local.common.BankAccount.BankAccountPublic;
/*     */ import com.insigma.siis.local.module.oldagemgmt.JBCashReturn.JBCashReturnDTO;
/*     */ import com.insigma.siis.local.util.KeyAndValueDTO;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class JBSwtfVS
/*     */   extends VSSupport
/*     */ {
/*     */   public String getInsState(Long aac001) throws AppException {
/*  30 */     JBCashReturnBS bs = new JBCashReturnBS();
/*  31 */     return bs.getInsState(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public KeyAndValueDTO<Long, String> getOrg(Long aac001) throws AppException {
/*  40 */     JBCashReturnBS bs = new JBCashReturnBS();
/*  41 */     KeyAndValueDTO<Long, String> dto = bs.getPersonnelInsuranceCompany(aac001.longValue());
/*  42 */     return dto;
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
/*     */   public ArchiveQueryDTO getCashInfo(Long aac001, Long aae041, Long aae042) throws AppException {
/*  54 */     JBSwtfBS bs = new JBSwtfBS();
/*  55 */     return bs.getCashInfo(aac001, aae041, aae042);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Long save(JBCashReturnDTO dto) throws AppException {
/*  64 */     Long aaz002 = null;
/*     */     try {
/*  66 */       aaz002 = BusinessLogBS.initializeBusLog("T20014", "2");
/*  67 */     } catch (Exception e) {
/*  68 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!");
/*     */     } 
/*  70 */     dto.setAaz002(aaz002);
/*  71 */     OrgArchiveregEventBS orgbs = new OrgArchiveregEventBS();
/*     */     try {
/*  73 */       dto.setAaz308(orgbs.getAaz308(dto.getAaz002(), "AC71"));
/*  74 */     } catch (Exception e) {
/*  75 */       throw new AppException("鐢熸垚閫€璐逛簨浠舵棩蹇椾俊鎭紝杩斿洖浜嬩欢ID鍑洪敊!", e);
/*     */     } 
/*  77 */     JBSwtfBS bs = new JBSwtfBS();
/*     */     
/*  79 */     bs.save(dto);
/*  80 */     AuditManager.addAudit(aaz002);
/*  81 */     return aaz002;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/*  89 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this, aaz002));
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
/* 103 */     BusinessLogBS.auditBusLog(aaz002, "1", "1");
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public BankAccountDTO getReciAcc(String aae136) {
/* 110 */     return BankAccountPublic.getReciAcc(aae136);
/*     */   }
/*     */   public void print(Long aaz002) throws AppException {
/* 113 */     PrintManager.addBillPrint("JX01010120", "", "aaz002 " + aaz002, true, 1);
/* 114 */     PrintManager.addBillPrint("JX01010121", "", "aaz002 " + aaz002, true, 1);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\oldagemgmt\jbswtf\JBSwtfVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
