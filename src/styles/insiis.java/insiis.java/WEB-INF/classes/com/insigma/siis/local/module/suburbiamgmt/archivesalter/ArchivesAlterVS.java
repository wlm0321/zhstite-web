/*     */ package WEB.com.insigma.siis.local.module.suburbiamgmt.archivesalter;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.odin.framework.util.DateUtil;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.ArchivesAlterDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.ArchivesAlterDetailDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac60;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ import com.insigma.siis.local.business.injury.bs.CompanyInfoDTO;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.bs.ArchivesAlterBS;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.bs.ArchivesAlterEventDTO;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.entity.Icn2;
/*     */ import com.insigma.siis.local.module.suburbiamgmt.archivesalter.ArchivesAlterFormDTO;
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
/*  41 */     CompanyInfoDTO companyInfoDTO = new CompanyInfoDTO();
/*  42 */     companyInfoDTO.setAaz001(aaz001);
/*     */     
/*  44 */     ArchivesAlterBS archivesAlterBS = new ArchivesAlterBS();
/*  45 */     return archivesAlterBS.findCompanyCode(companyInfoDTO);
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
/*     */   public ArchivesAlterEventDTO loadBasicMessage(Long aac001) throws AppException {
/*  58 */     ArchivesAlterBS archivesAlterBS = new ArchivesAlterBS();
/*  59 */     return archivesAlterBS.loadBasicMessage(aac001);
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
/*  73 */     Long aaz002 = BusinessLogBS.initializeBusLog("T20006", "2");
/*     */     
/*  75 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "AC60");
/*     */ 
/*     */     
/*  78 */     SysCal syscal = new SysCal();
/*     */ 
/*     */     
/*  81 */     ArchivesAlterBS archivesAlterBS = new ArchivesAlterBS();
/*     */ 
/*     */     
/*  84 */     List<ArchivesAlterDetailDTO> items = new ArrayList<ArchivesAlterDetailDTO>();
/*  85 */     List<ArchivesAlterDetailDTO> list = null;
/*     */ 
/*     */     
/*  88 */     Ac60 ac60_old = (Ac60)archivesAlterBS.loadEntity(archivesAlterFormDTO.getAac001(), "Ac60");
/*  89 */     Ac60 ac60_new = new Ac60();
/*  90 */     BeanUtil.propertyCopy(ac60_old, ac60_new);
/*  91 */     BeanUtil.propertyCopy(archivesAlterFormDTO, ac60_new);
/*     */     
/*  93 */     list = ArchivesAlterBS.propertyCompare(ac60_old, ac60_new, "AC60");
/*  94 */     items.addAll(list);
/*     */ 
/*     */     
/*  97 */     Icn2 icn2_old = (Icn2)archivesAlterBS.loadEntity(archivesAlterFormDTO.getAac001(), "Icn2");
/*  98 */     Icn2 icn2_new = new Icn2();
/*  99 */     BeanUtil.propertyCopy(icn2_old, icn2_new);
/* 100 */     BeanUtil.propertyCopy(archivesAlterFormDTO, icn2_new);
/* 101 */     icn2_new.setAic162(DateUtil.parseDate(archivesAlterFormDTO.getAic162s()));
/*     */ 
/*     */     
/* 104 */     list = ArchivesAlterBS.propertyCompare(icn2_old, icn2_new, "Icn2");
/* 105 */     items.addAll(list);
/*     */     
/* 107 */     if (items.isEmpty()) {
/* 108 */       throw new AppException("娌℃湁淇敼锛屼笉闇€瑕佷繚瀛橈紒");
/*     */     }
/*     */     
/* 111 */     for (ArchivesAlterDetailDTO dto : items) {
/* 112 */       dto.setAaz308(aaz308);
/*     */     }
/*     */     
/* 115 */     ArchivesAlterDTO archivesAlterDTO = new ArchivesAlterDTO();
/* 116 */     archivesAlterDTO.setAaz308(aaz308);
/* 117 */     archivesAlterDTO.setAaz002(aaz002);
/* 118 */     archivesAlterDTO.setAae002(syscal.getPjym());
/* 119 */     archivesAlterDTO.setAac001(archivesAlterFormDTO.getAac001());
/* 120 */     archivesAlterDTO.setAaz159(archivesAlterFormDTO.getAaz159());
/*     */     
/* 122 */     archivesAlterBS.setArchivesAlterDTO(archivesAlterDTO);
/* 123 */     archivesAlterBS.setItems(items);
/* 124 */     archivesAlterBS.save();
/*     */     
/* 126 */     AuditManager.addAudit(aaz002);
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
/* 139 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 147 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\suburbiamgmt\archivesalter\ArchivesAlterVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
