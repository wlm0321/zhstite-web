/*     */ package WEB.com.insigma.siis.local.module.unemploymentmgmt.unemploymentregalter;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.odin.framework.util.DateUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PeopleInsuranceDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.ArchivesAlterDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.ArchivesAlterDetailDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitChangeDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.PersonnelCollectBS;
/*     */ import com.insigma.siis.local.business.unemployment.bs.ArchivesQueryEventBS;
/*     */ import com.insigma.siis.local.business.unemployment.bs.RemainOncePayEventBS;
/*     */ import com.insigma.siis.local.business.unemployment.bs.UnemploymentRegAlterDTO;
/*     */ import com.insigma.siis.local.business.unemployment.bs.UnemploymentRegAlterEventBS;
/*     */ import com.insigma.siis.local.business.unemployment.bs.UnemploymentRegDTO;
/*     */ import com.insigma.siis.local.business.unemployment.bs.UnemploymentRegEventBS;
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
/*     */ 
/*     */ public class UnemploymentRegAlterVS
/*     */   extends VSSupport
/*     */ {
/*     */   public Long retriveAac001(String ejc001) throws AppException {
/*  39 */     return (new ArchivesQueryEventBS()).retriveAac001(ejc001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public UnemploymentRegDTO retrieveArchive(Long aac001) throws AppException {
/*  50 */     return (new UnemploymentRegAlterEventBS()).retrieveArchive(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean checkEjc001(String ejc001) {
/*  58 */     return (new UnemploymentRegAlterEventBS()).checkEjc001(ejc001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean checkEnjoy(Long aac001) throws AppException {
/*  67 */     return (new UnemploymentRegAlterEventBS()).checkEnjoy(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getEjc001(String ejc004) throws AppException {
/*  76 */     UnemploymentRegEventBS regBS = new UnemploymentRegEventBS();
/*  77 */     return regBS.getEjc001(ejc004, "0");
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void save(UnemploymentRegAlterDTO unemploymentRegAlterDTO) throws AppException {
/*  84 */     ArchivesAlterDTO newArchivesAlterDTO = new ArchivesAlterDTO();
/*  85 */     Long aaz002 = BusinessLogBS.initializeBusLog("J10013", "2");
/*  86 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "ACD3");
/*  87 */     Long aae002 = new Long(DateUtil.getYM((new SysCal()).getSysdate()).intValue());
/*  88 */     unemploymentRegAlterDTO.setAaz308(aaz308);
/*  89 */     UnemploymentRegAlterEventBS unemploymentRegAlterEventBS = new UnemploymentRegAlterEventBS();
/*  90 */     unemploymentRegAlterEventBS.setUnemploymentRegAlterDTO(unemploymentRegAlterDTO);
/*  91 */     List<ArchivesAlterDetailDTO> jc20Items = unemploymentRegAlterEventBS.compare();
/*  92 */     BeanUtil.propertyCopy(unemploymentRegAlterDTO, newArchivesAlterDTO);
/*  93 */     newArchivesAlterDTO.setAaz002(aaz002);
/*  94 */     newArchivesAlterDTO.setAaz308(aaz308);
/*  95 */     newArchivesAlterDTO.setAae002(aae002);
/*     */ 
/*     */     
/*  98 */     PersonnelCollectBS personnelCollectBS = new PersonnelCollectBS();
/*  99 */     PeopleInsuranceDTO personelDto = personnelCollectBS.getPersonInsureInfo(unemploymentRegAlterDTO.getAac001(), "50");
/*     */     
/* 101 */     newArchivesAlterDTO.setAaz159(personelDto.getAaz159());
/* 102 */     Long aaz001 = personelDto.getAaz001();
/*     */     
/* 104 */     unemploymentRegAlterEventBS.setArchivesAlterDTO(newArchivesAlterDTO);
/* 105 */     unemploymentRegAlterEventBS.setItems(jc20Items);
/* 106 */     if (unemploymentRegAlterDTO.getEnjoy() != null && unemploymentRegAlterDTO.getEnjoy().equals("1") && (
/* 107 */       new RemainOncePayEventBS()).checkAae116(unemploymentRegAlterDTO.getAac001()).booleanValue()) {
/* 108 */       BenefitChangeDTO benefitChangeDTO = new BenefitChangeDTO();
/* 109 */       BeanUtil.propertyCopy(newArchivesAlterDTO, benefitChangeDTO);
/* 110 */       Long aaz308_acd7 = BusinessLogBS.initializeBusEvent(aaz002, "ACD7");
/* 111 */       benefitChangeDTO.setAaz308(aaz308_acd7);
/* 112 */       benefitChangeDTO.setAaz001(aaz001);
/* 113 */       benefitChangeDTO.setEae003("50");
/* 114 */       benefitChangeDTO.setEac059("4003");
/* 115 */       benefitChangeDTO.setEac060("400290");
/* 116 */       benefitChangeDTO.setEac061(new Long(DateUtil.getYM((new SysCal()).getSysdate()).intValue()));
/* 117 */       unemploymentRegAlterEventBS.setBenefitChangeDTO(benefitChangeDTO);
/*     */     } 
/*     */     
/* 120 */     unemploymentRegAlterEventBS.save();
/* 121 */     AuditManager.addAudit(aaz002);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/* 129 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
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
/* 146 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\modul\\unemploymentmgm\\unemploymentregalter\UnemploymentRegAlterVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
