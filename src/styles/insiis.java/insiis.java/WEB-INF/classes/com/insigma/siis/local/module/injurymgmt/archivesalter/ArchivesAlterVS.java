/*     */ package WEB.com.insigma.siis.local.module.injurymgmt.archivesalter;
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
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.business.injury.bs.ArchivesAlterBS;
/*     */ import com.insigma.siis.local.business.injury.bs.ArchivesAlterEventDTO;
/*     */ import com.insigma.siis.local.business.injury.bs.CompanyInfoDTO;
/*     */ import com.insigma.siis.local.business.injury.entity.Lc01;
/*     */ import com.insigma.siis.local.module.injurymgmt.archivesalter.ArchivesAlterFormDTO;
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
/*     */ public class ArchivesAlterVS
/*     */   extends VSSupport
/*     */ {
/*     */   public CompanyInfoDTO findCompanyCode(Long aaz001) throws AppException {
/*  35 */     CompanyInfoDTO companyInfoDTO = new CompanyInfoDTO();
/*  36 */     companyInfoDTO.setAaz001(aaz001);
/*     */     
/*  38 */     ArchivesAlterBS archivesAlterBS = new ArchivesAlterBS();
/*  39 */     return archivesAlterBS.findCompanyCode(companyInfoDTO);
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
/*     */   public ArchivesAlterEventDTO loadBasicMessage(Long aac001) throws AppException {
/*  53 */     ArchivesAlterBS archivesAlterBS = new ArchivesAlterBS();
/*  54 */     return archivesAlterBS.loadBasicMessage(aac001);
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
/*  68 */     Long aaz002 = BusinessLogBS.initializeBusLog("L10001", "2");
/*     */     
/*  70 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "AC60");
/*     */ 
/*     */     
/*  73 */     SysCal syscal = new SysCal();
/*     */ 
/*     */     
/*  76 */     ArchivesAlterBS archivesAlterBS = new ArchivesAlterBS();
/*     */ 
/*     */     
/*  79 */     List<ArchivesAlterDetailDTO> items = new ArrayList<ArchivesAlterDetailDTO>();
/*  80 */     List<ArchivesAlterDetailDTO> list = null;
/*     */ 
/*     */     
/*  83 */     Ac60 ac60_old = (Ac60)archivesAlterBS.loadEntity(archivesAlterFormDTO.getAac001(), "Ac60");
/*  84 */     Ac60 ac60_new = new Ac60();
/*  85 */     BeanUtil.propertyCopy(ac60_old, ac60_new);
/*  86 */     BeanUtil.propertyCopy(archivesAlterFormDTO, ac60_new);
/*     */     
/*  88 */     list = ArchivesAlterBS.propertyCompare(ac60_old, ac60_new, "AC60");
/*  89 */     items.addAll(list);
/*     */ 
/*     */     
/*  92 */     Lc01 lc01_old = (Lc01)archivesAlterBS.loadEntity(archivesAlterFormDTO.getAac001(), "Lc01");
/*  93 */     Lc01 lc01_new = new Lc01();
/*  94 */     BeanUtil.propertyCopy(lc01_old, lc01_new);
/*  95 */     BeanUtil.propertyCopy(archivesAlterFormDTO, lc01_new);
/*     */     
/*  97 */     lc01_new.setAaz001(lc01_old.getAaz001());
/*     */ 
/*     */     
/* 100 */     list = ArchivesAlterBS.propertyCompare(lc01_old, lc01_new, "LC01");
/* 101 */     items.addAll(list);
/*     */ 
/*     */     
/* 104 */     Ac01 ac01_old = (Ac01)archivesAlterBS.loadEntity(archivesAlterFormDTO.getAac001(), "Ac01");
/* 105 */     Ac01 ac01_new = new Ac01();
/* 106 */     BeanUtil.propertyCopy(ac01_old, ac01_new);
/* 107 */     BeanUtil.propertyCopy(archivesAlterFormDTO, ac01_new);
/* 108 */     ac01_new.setAae005(archivesAlterFormDTO.getAae005_1());
/*     */     
/* 110 */     list = ArchivesAlterBS.propertyCompare(ac01_old, ac01_new, "AC01");
/* 111 */     items.addAll(list);
/*     */     
/* 113 */     if (items.isEmpty()) {
/* 114 */       throw new AppException("娌℃湁淇敼锛屼笉闇€瑕佷繚瀛橈紒");
/*     */     }
/*     */     
/* 117 */     for (ArchivesAlterDetailDTO dto : items) {
/* 118 */       dto.setAaz308(aaz308);
/*     */     }
/*     */     
/* 121 */     ArchivesAlterDTO archivesAlterDTO = new ArchivesAlterDTO();
/* 122 */     archivesAlterDTO.setAaz308(aaz308);
/* 123 */     archivesAlterDTO.setAaz002(aaz002);
/* 124 */     archivesAlterDTO.setAae002(syscal.getPjym());
/* 125 */     archivesAlterDTO.setAac001(archivesAlterFormDTO.getAac001());
/* 126 */     archivesAlterDTO.setAaz159(archivesAlterFormDTO.getAaz159());
/*     */     
/* 128 */     archivesAlterBS.setArchivesAlterDTO(archivesAlterDTO);
/* 129 */     archivesAlterBS.setItems(items);
/* 130 */     archivesAlterBS.save();
/*     */     
/* 132 */     AuditManager.addAudit(aaz002);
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
/*     */   public void audit(Long aaz002) throws AppException {
/* 144 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 152 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\injurymgmt\archivesalter\ArchivesAlterVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
