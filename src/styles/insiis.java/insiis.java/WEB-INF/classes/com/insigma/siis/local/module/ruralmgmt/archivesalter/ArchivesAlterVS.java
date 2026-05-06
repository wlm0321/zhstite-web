/*     */ package WEB.com.insigma.siis.local.module.ruralmgmt.archivesalter;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.ArchivesAlterDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.ArchivesAlterDetailDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac60;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ import com.insigma.siis.local.business.injury.bs.ArchivesAlterBS;
/*     */ import com.insigma.siis.local.business.injury.bs.CompanyInfoDTO;
/*     */ import com.insigma.siis.local.business.ruralmgmt.bs.ArchivesAlteredDTO;
/*     */ import com.insigma.siis.local.business.ruralmgmt.bs.RuralArchivesAlterBS;
/*     */ import com.insigma.siis.local.module.ruralmgmt.archivesalter.ArchivesAlterFormDTO;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import java.util.ArrayList;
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
/*     */ public class ArchivesAlterVS
/*     */   extends VSSupport
/*     */ {
/*     */   public CompanyInfoDTO findCompanyCode(Long aaz001) throws AppException {
/*  40 */     CompanyInfoDTO companyInfoDTO = new CompanyInfoDTO();
/*  41 */     companyInfoDTO.setAaz001(aaz001);
/*     */     
/*  43 */     ArchivesAlterBS archivesAlterBS = new ArchivesAlterBS();
/*  44 */     return archivesAlterBS.findCompanyCode(companyInfoDTO);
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
/*     */   public ArchivesAlteredDTO loadBasicMessage(Long aac001) throws AppException {
/*  57 */     RuralArchivesAlterBS archivesAlterBS = new RuralArchivesAlterBS();
/*  58 */     return archivesAlterBS.loadBasicMessage(aac001);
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
/*     */   public void save(ArchivesAlterFormDTO archivesAlterFormDTO) throws AppException {
/*  72 */     Long aaz002 = BusinessLogBS.initializeBusLog("T30005", "2");
/*     */     
/*  74 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "AC60");
/*     */ 
/*     */     
/*  77 */     SysCal syscal = new SysCal();
/*     */ 
/*     */     
/*  80 */     RuralArchivesAlterBS archivesAlterBS = new RuralArchivesAlterBS();
/*     */ 
/*     */     
/*  83 */     List<ArchivesAlterDetailDTO> items = new ArrayList<ArchivesAlterDetailDTO>();
/*  84 */     List<ArchivesAlterDetailDTO> list = null;
/*     */ 
/*     */     
/*  87 */     Ac60 ac60_old = (Ac60)archivesAlterBS.loadEntity(archivesAlterFormDTO.getAac001(), "Ac60");
/*  88 */     Ac60 ac60_new = new Ac60();
/*  89 */     BeanUtil.propertyCopy(ac60_old, ac60_new);
/*  90 */     BeanUtil.propertyCopy(archivesAlterFormDTO, ac60_new);
/*     */     
/*  92 */     list = ArchivesAlterBS.propertyCompare(ac60_old, ac60_new, "AC60");
/*  93 */     items.addAll(list);
/*     */ 
/*     */     
/*  96 */     if (items.isEmpty()) {
/*  97 */       throw new AppException("娌℃湁淇敼锛屼笉闇€瑕佷繚瀛橈紒");
/*     */     }
/*     */     
/* 100 */     for (ArchivesAlterDetailDTO dto : items) {
/* 101 */       dto.setAaz308(aaz308);
/*     */     }
/*     */     
/* 104 */     ArchivesAlterDTO archivesAlterDTO = new ArchivesAlterDTO();
/* 105 */     archivesAlterDTO.setAaz308(aaz308);
/* 106 */     archivesAlterDTO.setAaz002(aaz002);
/* 107 */     archivesAlterDTO.setAae002(syscal.getPjym());
/* 108 */     archivesAlterDTO.setAac001(archivesAlterFormDTO.getAac001());
/* 109 */     archivesAlterDTO.setAaz159(archivesAlterFormDTO.getAaz159());
/*     */     
/* 111 */     archivesAlterBS.setArchivesAlterDTO(archivesAlterDTO);
/* 112 */     archivesAlterBS.setItems(items);
/* 113 */     archivesAlterBS.save();
/*     */     
/* 115 */     AuditManager.addAudit(aaz002);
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
/*     */   public void audit(Long aaz002) throws AppException {
/* 128 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 136 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\ruralmgmt\archivesalter\ArchivesAlterVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
