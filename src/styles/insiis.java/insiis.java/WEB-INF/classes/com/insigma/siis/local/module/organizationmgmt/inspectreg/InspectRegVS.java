/*     */ package WEB.com.insigma.siis.local.module.organizationmgmt.inspectreg;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.InspectRegBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.InspectRegDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.InspectRegEventBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.OrgInfoPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.SaveOrgInsDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Ab10;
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
/*     */ public class InspectRegVS
/*     */   extends VSSupport
/*     */ {
/*     */   public SaveOrgInsDTO findOrgInfo(Long aaz001) throws AppException {
/*  35 */     OrgInfoPublicBS bs = new OrgInfoPublicBS();
/*  36 */     return bs.getInfoByAaz001(aaz001);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public InspectRegDTO getAb58Info(Long aaz001) throws AppException {
/*  42 */     InspectRegBS bs = new InspectRegBS();
/*  43 */     return bs.getAb58Info(aaz001);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void save(InspectRegDTO inspDto) throws AppException {
/*     */     Long aaz002;
/*     */     try {
/*  51 */       aaz002 = BusinessLogBS.initializeBusLog("A10030", "1");
/*     */     }
/*  53 */     catch (Exception e) {
/*  54 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!");
/*     */     } 
/*  56 */     InspectRegEventBS inspbs = new InspectRegEventBS();
/*  57 */     InspectRegDTO dto = new InspectRegDTO();
/*  58 */     dto.setAaz002(aaz002);
/*  59 */     dto.setAaz306(inspDto.getAaz306());
/*  60 */     dto.setAae001(Long.valueOf(inspDto.getAae001().toString().substring(0, 4)));
/*  61 */     dto.setAab341(inspDto.getAab341());
/*  62 */     dto.setAae013(inspDto.getAae013());
/*  63 */     inspbs.setInspectRegDTO(dto);
/*  64 */     inspbs.save();
/*  65 */     AuditManager.addAudit(aaz002);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/*  74 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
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
/*     */     try {
/*  99 */       BusinessLogBS.auditBusLog(aaz002, "1", "1");
/*     */     }
/* 101 */     catch (Exception e) {
/* 102 */       throw new AppException("瀹℃牳浜嬩欢鍑洪敊", e);
/*     */     } 
/*     */   }
/*     */   
/*     */   public List<Ab10> getNoAccount(Long aaz001) throws AppException {
/* 107 */     OrgInfoPublicBS bs = new OrgInfoPublicBS();
/* 108 */     return bs.getNoAccount(aaz001);
/*     */   }
/*     */   public SaveOrgInsDTO getAaz306ByAaz001(Long aaz001) throws AppException {
/* 111 */     OrgInfoPublicBS bs = new OrgInfoPublicBS();
/* 112 */     return bs.getAaz306ByAaz001(aaz001);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\organizationmgmt\inspectreg\InspectRegVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
