/*     */ package WEB.com.insigma.siis.local.module.oldagemgmt.ArchivesAlterEnterprise;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.ArchivesAlterDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.ArchivesAlterDetailDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ import com.insigma.siis.local.business.oldage.bs.OldAgeArchivesAlterDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.OldAgeArchivesAlterEventBS;
/*     */ import com.insigma.siis.local.business.oldage.bs.OldAgeArchivesAlterEventEnterpriseBS;
/*     */ import com.insigma.siis.local.module.oldagemgmt.ArchivesAlterEnterprise.OldAgeArchivesAlterEnterpriseFormDTO;
/*     */ import com.insigma.siis.local.util.CopyEventBeanExtends;
/*     */ import com.insigma.siis.local.util.DateUtil;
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
/*     */ public class ArchivesAlterEnterpriseVS
/*     */   extends VSSupport
/*     */ {
/*     */   public void searchaae010(String aae010, Long aac001) throws AppException {
/*  33 */     OldAgeArchivesAlterEventBS bs = new OldAgeArchivesAlterEventBS();
/*  34 */     bs.searchaae010(aae010, aac001);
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
/*     */   public OldAgeArchivesAlterDTO retrieveOldAgeArchive(Long aac001) throws AppException {
/*  47 */     return (new OldAgeArchivesAlterEventEnterpriseBS())
/*  48 */       .retrieveOldAgeArchive(aac001);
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
/*     */   public void save(OldAgeArchivesAlterEnterpriseFormDTO oldAgeArchivesAlterFormDTO) throws AppException {
/*  61 */     OldAgeArchivesAlterDTO oldAgeArchivesAlterDTO = new OldAgeArchivesAlterDTO();
/*  62 */     CopyEventBeanExtends.copy(oldAgeArchivesAlterFormDTO, 
/*  63 */         oldAgeArchivesAlterDTO);
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  68 */     if (oldAgeArchivesAlterFormDTO.getAaa152() == null || "".equals(oldAgeArchivesAlterFormDTO.getAaa152())) {
/*  69 */       oldAgeArchivesAlterDTO.setAaa152("00");
/*     */     } else {
/*  71 */       oldAgeArchivesAlterDTO.setAaa152(oldAgeArchivesAlterFormDTO.getAaa152());
/*     */     } 
/*  73 */     oldAgeArchivesAlterDTO.setAac022(new Long(0L));
/*  74 */     oldAgeArchivesAlterDTO.setAae203(new Long(0L));
/*     */     
/*  76 */     oldAgeArchivesAlterDTO.setAac019("00");
/*  77 */     oldAgeArchivesAlterDTO.setEac065(new Long(0L));
/*  78 */     oldAgeArchivesAlterDTO.setAae204(new Long(0L));
/*     */     
/*  80 */     oldAgeArchivesAlterDTO.setAic162(
/*  81 */         DateUtil.parseDate(oldAgeArchivesAlterFormDTO.getAic162()));
/*     */     
/*  83 */     if (oldAgeArchivesAlterDTO.getAac054s() != null && 
/*     */       
/*  85 */       !oldAgeArchivesAlterDTO.getAac054s().trim().equalsIgnoreCase("")) {
/*  86 */       oldAgeArchivesAlterDTO.setAac054(
/*  87 */           DateUtil.parseDate(oldAgeArchivesAlterDTO.getAac054s()));
/*     */     }
/*     */     
/*  90 */     ArchivesAlterDTO newArchivesAlterDTO = new ArchivesAlterDTO();
/*     */     
/*  92 */     Long aaz002 = BusinessLogBS.initializeBusLog("I10010", "2");
/*  93 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "ACD3");
/*     */     
/*  95 */     Long aae002 = (new SysCal()).getPyym();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 101 */     newArchivesAlterDTO.setAaz002(aaz002);
/* 102 */     newArchivesAlterDTO.setAaz308(aaz308);
/* 103 */     newArchivesAlterDTO.setAae002(aae002);
/* 104 */     newArchivesAlterDTO.setEic021(oldAgeArchivesAlterDTO.getEic021());
/* 105 */     newArchivesAlterDTO.setAac001(oldAgeArchivesAlterDTO.getAac001());
/*     */     
/* 107 */     OldAgeArchivesAlterEventEnterpriseBS oldAgeArchivesAlterEventBS = new OldAgeArchivesAlterEventEnterpriseBS();
/* 108 */     oldAgeArchivesAlterDTO.setAaz308(aaz308);
/* 109 */     oldAgeArchivesAlterDTO.setAac054(
/* 110 */         DateUtil.parseDate(oldAgeArchivesAlterDTO.getAac054s()));
/* 111 */     oldAgeArchivesAlterEventBS
/* 112 */       .setOldAgeArchivesAlterDTO(oldAgeArchivesAlterDTO);
/* 113 */     newArchivesAlterDTO.setAaz159(
/* 114 */         oldAgeArchivesAlterEventBS.retriveAaz159());
/*     */     
/* 116 */     oldAgeArchivesAlterEventBS.setArchivesAlterDTO(newArchivesAlterDTO);
/*     */     
/* 118 */     List<ArchivesAlterDetailDTO> ac60Items = oldAgeArchivesAlterEventBS
/* 119 */       .compare();
/*     */     
/* 121 */     if (ac60Items.isEmpty()) {
/* 122 */       throw new AppException("浜哄憳淇℃伅鏃犱慨鏀癸紒");
/*     */     }
/* 124 */     oldAgeArchivesAlterEventBS.setItems(ac60Items);
/* 125 */     oldAgeArchivesAlterEventBS.save();
/*     */     
/* 127 */     AuditManager.addAudit(aaz002);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/* 138 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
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
/* 152 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\oldagemgmt\ArchivesAlterEnterprise\ArchivesAlterEnterpriseVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
