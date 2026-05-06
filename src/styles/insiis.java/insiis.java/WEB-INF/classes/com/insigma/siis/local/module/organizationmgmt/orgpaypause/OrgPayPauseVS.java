/*     */ package WEB.com.insigma.siis.local.module.organizationmgmt.orgpaypause;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.sys.SysfunctionManager;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.sys.oplog.OpLogManager;
/*     */ import com.insigma.odin.framework.sysmanager.comm.entity.Sysfunction;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.OrgInsureInfoDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.OrgTerminateRegEventBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class OrgPayPauseVS
/*     */   extends VSSupport
/*     */ {
/*     */   public void save(OrgInsureInfoDTO insdto) throws AppException {
/*     */     Long aaz002;
/*     */     try {
/*  56 */       aaz002 = BusinessLogBS.initializeBusLog("A10040", "1");
/*  57 */     } catch (Exception e) {
/*  58 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!");
/*     */     } 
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
/*  82 */     AuditManager.addAudit(aaz002);
/*     */     
/*  84 */     String aab019 = (new OrgTerminateRegEventBS()).getAab019(insdto.getAaz001());
/*     */     
/*  86 */     if (aab019.equals("90") || aab019.equals("91")) {
/*  87 */       Sysfunction sysfun = SysfunctionManager.getModuleSysfunction();
/*  88 */       if (!sysfun.getAuflag().equals("1")) {
/*  89 */         AuditManager.audit(sysfun.getFunctionid(), new Long(OpLogManager.getOpseno()));
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/* 100 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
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
/*     */     try {
/* 123 */       BusinessLogBS.auditBusLog(aaz002, "1", "1");
/* 124 */     } catch (Exception e) {
/* 125 */       throw new AppException("瀹℃牳浜嬩欢鍑洪敊", e);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\organizationmgmt\orgpaypause\OrgPayPauseVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
