/*     */ package WEB.com.insigma.siis.local.module.landtransmgmt.archivesalter;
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
/*     */ import com.insigma.siis.local.business.landtransmgmt.bs.ArchivesAlterBS;
/*     */ import com.insigma.siis.local.business.landtransmgmt.bs.ArchivesAlterEventDTO;
/*     */ import com.insigma.siis.local.business.oldage.entity.Ic10;
/*     */ import com.insigma.siis.local.module.landtransmgmt.archivesalter.LandtransArchivesAlterFormDTO;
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
/*     */ public class ArchivesAlterVS
/*     */   extends VSSupport
/*     */ {
/*     */   public CompanyInfoDTO findCompanyCode(Long aaz001) throws AppException {
/*  39 */     CompanyInfoDTO companyInfoDTO = new CompanyInfoDTO();
/*  40 */     companyInfoDTO.setAaz001(aaz001);
/*     */     
/*  42 */     ArchivesAlterBS archivesAlterBS = new ArchivesAlterBS();
/*  43 */     return archivesAlterBS.findCompanyCode(companyInfoDTO);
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
/*  56 */     ArchivesAlterBS archivesAlterBS = new ArchivesAlterBS();
/*  57 */     return archivesAlterBS.loadBasicMessage(aac001);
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
/*     */   public void save(LandtransArchivesAlterFormDTO archivesAlterFormDTO) throws AppException {
/*  71 */     Long aaz002 = BusinessLogBS.initializeBusLog("T40006", "2");
/*     */     
/*  73 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "AC60");
/*     */ 
/*     */     
/*  76 */     SysCal syscal = new SysCal();
/*     */ 
/*     */     
/*  79 */     ArchivesAlterBS archivesAlterBS = new ArchivesAlterBS();
/*     */ 
/*     */     
/*  82 */     List<ArchivesAlterDetailDTO> items = new ArrayList<ArchivesAlterDetailDTO>();
/*  83 */     List<ArchivesAlterDetailDTO> list = null;
/*     */ 
/*     */     
/*  86 */     Ac60 ac60_old = (Ac60)archivesAlterBS.loadEntity(archivesAlterFormDTO.getAac001(), "Ac60");
/*  87 */     Ac60 ac60_new = new Ac60();
/*  88 */     BeanUtil.propertyCopy(ac60_old, ac60_new);
/*  89 */     BeanUtil.propertyCopy(archivesAlterFormDTO, ac60_new);
/*     */     
/*  91 */     list = ArchivesAlterBS.propertyCompare(ac60_old, ac60_new, "AC60");
/*  92 */     items.addAll(list);
/*     */ 
/*     */     
/*  95 */     Ic10 ic10_old = (Ic10)archivesAlterBS.loadEntity(archivesAlterFormDTO.getAac001(), "Ic10");
/*  96 */     Ic10 ic10_new = new Ic10();
/*  97 */     BeanUtil.propertyCopy(ic10_old, ic10_new);
/*  98 */     BeanUtil.propertyCopy(archivesAlterFormDTO, ic10_new);
/*  99 */     ic10_new.setAic162(DateUtil.parseDate(archivesAlterFormDTO.getAic162s()));
/*     */ 
/*     */     
/* 102 */     list = ArchivesAlterBS.propertyCompare(ic10_old, ic10_new, "IC10");
/* 103 */     items.addAll(list);
/*     */     
/* 105 */     if (items.isEmpty()) {
/* 106 */       throw new AppException("娌℃湁淇敼锛屼笉闇€瑕佷繚瀛橈紒");
/*     */     }
/*     */     
/* 109 */     for (ArchivesAlterDetailDTO dto : items) {
/* 110 */       dto.setAaz308(aaz308);
/*     */     }
/*     */     
/* 113 */     ArchivesAlterDTO archivesAlterDTO = new ArchivesAlterDTO();
/* 114 */     archivesAlterDTO.setAaz308(aaz308);
/* 115 */     archivesAlterDTO.setAaz002(aaz002);
/* 116 */     archivesAlterDTO.setAae002(syscal.getPjym());
/* 117 */     archivesAlterDTO.setAac001(archivesAlterFormDTO.getAac001());
/* 118 */     archivesAlterDTO.setAaz159(archivesAlterFormDTO.getAaz159());
/*     */     
/* 120 */     archivesAlterBS.setArchivesAlterDTO(archivesAlterDTO);
/* 121 */     archivesAlterBS.setItems(items);
/* 122 */     archivesAlterBS.save();
/*     */     
/* 124 */     AuditManager.addAudit(aaz002);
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
/* 137 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 145 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\landtransmgmt\archivesalter\ArchivesAlterVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
