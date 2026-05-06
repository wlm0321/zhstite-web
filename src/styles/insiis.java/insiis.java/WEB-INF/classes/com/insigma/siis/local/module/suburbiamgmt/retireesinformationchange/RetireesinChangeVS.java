/*     */ package WEB.com.insigma.siis.local.module.suburbiamgmt.retireesinformationchange;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.OrgInfoPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.SaveOrgInsDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.ArchivesAlterDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.ArchivesAlterDetailDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac60;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.bs.RetireesinChangeBS;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.bs.RetireesinChangeDTO;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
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
/*     */ public class RetireesinChangeVS
/*     */   extends VSSupport
/*     */ {
/*     */   public RetireesinChangeDTO loadBasicMessage(Long aac001) throws AppException {
/*  39 */     HBSession sess = HBUtil.getHBSession();
/*  40 */     String hql = "from Ac60 ac where ac.id.aac001=:aac001 and ac.id.eae003=:eae003";
/*  41 */     Query query = sess.createQuery(hql);
/*  42 */     query.setLong("aac001", aac001.longValue());
/*  43 */     query.setString("eae003", "12");
/*  44 */     List<Ac60> list = query.list();
/*     */     
/*  46 */     if (list.isEmpty()) {
/*  47 */       throw new AppException("璇ヤ汉鍛樹笉鏄煄涔″眳姘戝吇鑰侀€€浼戜汉鍛?涓嶈兘鍔炵悊鎭㈠!");
/*     */     }
/*     */     
/*  50 */     Ac60 ac60 = list.get(0);
/*     */ 
/*     */     
/*  53 */     if (!ac60.getAae116().equals("1")) {
/*  54 */       throw new AppException("寰呴亣鍙戞斁鐘舵€佷笉鏄殏鍋滃彂鏀撅紒");
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  63 */     RetireesinChangeDTO changeDTO = new RetireesinChangeDTO();
/*  64 */     changeDTO.setAaz001(ac60.getAaz001());
/*  65 */     changeDTO.setEae007(ac60.getEae007());
/*  66 */     changeDTO.setEae008(ac60.getEae008());
/*  67 */     changeDTO.setAae005(ac60.getAae005());
/*  68 */     changeDTO.setAae006(ac60.getAae006());
/*  69 */     changeDTO.setAae007(ac60.getAae007());
/*  70 */     OrgInfoPublicBS orgInfoPublicBS = new OrgInfoPublicBS();
/*  71 */     SaveOrgInsDTO orgInfoPublicDTO = orgInfoPublicBS.getInfoByAaz001(ac60.getAaz001());
/*  72 */     changeDTO.setAab001(orgInfoPublicDTO.getAab001());
/*  73 */     changeDTO.setAab004(orgInfoPublicDTO.getAab004());
/*  74 */     changeDTO.setAaz159(ac60.getAaz159());
/*  75 */     return changeDTO;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void save(RetireesinChangeDTO retireesinChangeDTO) throws AppException {
/*  81 */     Long aaz002 = BusinessLogBS.initializeBusLog("T20006", "2");
/*     */     
/*  83 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "ACD3");
/*  84 */     retireesinChangeDTO.setAaz308(aaz308);
/*  85 */     Long aae002 = (new SysCal()).getPyym();
/*  86 */     ArchivesAlterDTO newArchivesAlterDTO = new ArchivesAlterDTO();
/*  87 */     newArchivesAlterDTO.setAaz002(aaz002);
/*  88 */     newArchivesAlterDTO.setAaz308(aaz308);
/*  89 */     newArchivesAlterDTO.setAae002(aae002);
/*  90 */     newArchivesAlterDTO.setEic021(retireesinChangeDTO.getEic021());
/*  91 */     newArchivesAlterDTO.setAac001(retireesinChangeDTO.getAac001());
/*  92 */     newArchivesAlterDTO.setAaz159(retireesinChangeDTO.getAaz159());
/*  93 */     RetireesinChangeBS changeBS = new RetireesinChangeBS();
/*  94 */     changeBS.setArchivesAlterDTO(newArchivesAlterDTO);
/*  95 */     List<ArchivesAlterDetailDTO> ac60Items = changeBS.compare(retireesinChangeDTO);
/*  96 */     if (ac60Items.isEmpty()) {
/*  97 */       throw new AppException("浜哄憳淇℃伅鏃犱慨鏀癸紒");
/*     */     }
/*  99 */     changeBS.setItems(ac60Items);
/* 100 */     changeBS.save();
/* 101 */     AuditManager.addAudit(aaz002);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/* 110 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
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
/* 123 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\suburbiamgmt\retireesinformationchange\RetireesinChangeVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
