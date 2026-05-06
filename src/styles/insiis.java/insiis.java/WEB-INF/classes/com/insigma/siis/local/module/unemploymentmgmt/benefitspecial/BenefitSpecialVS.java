/*     */ package WEB.com.insigma.siis.local.module.unemploymentmgmt.benefitspecial;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.odin.framework.util.DateUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PeopleInsuranceDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20ac25;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitConfirmItemDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitEventBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitItemDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.PersonnelCollectBS;
/*     */ import com.insigma.siis.local.business.unemployment.bs.ArchivesQueryEventBS;
/*     */ import com.insigma.siis.local.business.unemployment.bs.BenefitSpecialDTO;
/*     */ import com.insigma.siis.local.business.unemployment.bs.BenefitSpecialEventBS;
/*     */ import com.insigma.siis.local.business.unemployment.bs.RelationDTO;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class BenefitSpecialVS
/*     */   extends VSSupport
/*     */ {
/*     */   public Long retriveAac001(String ejc001) throws AppException {
/*  34 */     return (new ArchivesQueryEventBS()).retriveAac001(ejc001);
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
/*     */   public boolean checkUnemploymentReg(Long aac001) throws AppException {
/*  47 */     BenefitSpecialEventBS checkdto = new BenefitSpecialEventBS();
/*  48 */     checkdto.checkUnemploymentReg(aac001);
/*  49 */     return true;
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
/*     */   public void save(BenefitSpecialDTO benefitSpecialDTO) throws AppException {
/*  62 */     if (benefitSpecialDTO.getEac046().doubleValue() <= 0.0D) {
/*  63 */       throw new AppException("琛ュ姪閲戦杈撳叆涓嶆纭紒");
/*     */     }
/*     */     
/*  66 */     String aaa121 = "J10009";
/*  67 */     String bus_Type = "2";
/*  68 */     String aaz309 = "JCA3";
/*  69 */     BenefitSpecialEventBS bs = new BenefitSpecialEventBS();
/*  70 */     Long aaz002 = BusinessLogBS.initializeBusLog(aaa121, bus_Type);
/*  71 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, aaz309);
/*     */     
/*  73 */     PersonnelCollectBS personnelCollectBS = new PersonnelCollectBS();
/*  74 */     PeopleInsuranceDTO personelDto = personnelCollectBS.getPersonInsureInfo(benefitSpecialDTO.getAac001(), "50");
/*     */     
/*  76 */     SysCal syscal = new SysCal();
/*  77 */     benefitSpecialDTO.setAaz308(aaz308);
/*  78 */     benefitSpecialDTO.setAaz002(aaz002);
/*  79 */     benefitSpecialDTO.setAae002(new Long(DateUtil.getYM((new SysCal()).getSysdate()).intValue()));
/*  80 */     benefitSpecialDTO.setAaz001(((Ac20ac25)personelDto.getAc20List().get(0)).getAaz001());
/*  81 */     benefitSpecialDTO.setAaz159(personelDto.getAaz159());
/*     */     
/*  83 */     List<BenefitConfirmItemDTO> ac73ItemLst = new ArrayList<BenefitConfirmItemDTO>();
/*  84 */     BenefitConfirmItemDTO benefitConfirmItemDTO = new BenefitConfirmItemDTO();
/*  85 */     if (benefitSpecialDTO.getEjc014().equals("01")) {
/*  86 */       benefitConfirmItemDTO.setAaa036("500102");
/*  87 */     } else if (benefitSpecialDTO.getEjc014().equals("02")) {
/*  88 */       benefitConfirmItemDTO.setAaa036("500101");
/*  89 */     } else if (benefitSpecialDTO.getEjc014().equals("03")) {
/*  90 */       benefitConfirmItemDTO.setAaa036("500201");
/*  91 */     } else if (benefitSpecialDTO.getEjc014().equals("06")) {
/*  92 */       benefitConfirmItemDTO.setAaa036("500006");
/*     */     } else {
/*  94 */       benefitConfirmItemDTO.setAaa036("500202");
/*     */     } 
/*  96 */     benefitConfirmItemDTO.setAae019(benefitSpecialDTO.getEac046());
/*  97 */     benefitConfirmItemDTO.setAaz308(aaz308);
/*  98 */     ac73ItemLst.add(benefitConfirmItemDTO);
/*     */     
/* 100 */     RelationDTO relationDTO = new RelationDTO();
/* 101 */     BeanUtil.propertyCopy(benefitSpecialDTO, relationDTO);
/* 102 */     bs.setAc73ItemLst(ac73ItemLst);
/*     */     
/* 104 */     bs.setUnemploymentBenefitDTO(benefitSpecialDTO);
/* 105 */     bs.setRelationDTO(relationDTO);
/* 106 */     bs.save();
/*     */ 
/*     */ 
/*     */     
/* 110 */     List<OnceBenefitItemDTO> onceBenefitList = new ArrayList<OnceBenefitItemDTO>();
/* 111 */     Long aaz308_once = BusinessLogBS.initializeBusEvent(aaz002, "ACD1");
/* 112 */     OnceBenefitItemDTO onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 113 */     onceBenefitItemDTO.setAaz308(aaz308_once);
/* 114 */     if (benefitSpecialDTO.getEjc014().equals("01")) {
/* 115 */       onceBenefitItemDTO.setAaa036("500102");
/* 116 */     } else if (benefitSpecialDTO.getEjc014().equals("02")) {
/* 117 */       onceBenefitItemDTO.setAaa036("500101");
/* 118 */     } else if (benefitSpecialDTO.getEjc014().equals("03")) {
/* 119 */       onceBenefitItemDTO.setAaa036("500201");
/* 120 */     } else if (benefitSpecialDTO.getEjc014().equals("06")) {
/* 121 */       onceBenefitItemDTO.setAaa036("500006");
/*     */     } else {
/* 123 */       onceBenefitItemDTO.setAaa036("500202");
/*     */     } 
/* 125 */     onceBenefitItemDTO.setAae019(benefitSpecialDTO.getEac046());
/* 126 */     onceBenefitItemDTO.setAae041(new Long(DateUtil.getYM((new SysCal()).getSysdate()).intValue()));
/*     */     
/* 128 */     onceBenefitItemDTO.setAae042(new Long(DateUtil.getYM((new SysCal()).getSysdate()).intValue()));
/* 129 */     onceBenefitItemDTO.setEac062(Long.valueOf(1L));
/* 130 */     onceBenefitItemDTO.setEac063(benefitSpecialDTO.getEac046());
/* 131 */     onceBenefitList.add(onceBenefitItemDTO);
/*     */ 
/*     */     
/* 134 */     OnceBenefitEventBS onceBenefitEventBS = new OnceBenefitEventBS();
/* 135 */     onceBenefitEventBS.setItems(onceBenefitList);
/*     */ 
/*     */     
/* 138 */     OnceBenefitDTO onceBenefitDTO = new OnceBenefitDTO();
/* 139 */     BeanUtil.propertyCopy(benefitSpecialDTO, onceBenefitDTO);
/* 140 */     onceBenefitDTO.setAaz308(aaz308_once);
/* 141 */     onceBenefitDTO.setEae003("50");
/* 142 */     onceBenefitDTO.setEac046(benefitSpecialDTO.getEac046());
/* 143 */     onceBenefitEventBS.setOnceBenefitDTO(onceBenefitDTO);
/* 144 */     onceBenefitEventBS.save();
/*     */     
/* 146 */     AuditManager.addAudit(aaz002);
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
/* 157 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 167 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\modul\\unemploymentmgmt\benefitspecial\BenefitSpecialVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
