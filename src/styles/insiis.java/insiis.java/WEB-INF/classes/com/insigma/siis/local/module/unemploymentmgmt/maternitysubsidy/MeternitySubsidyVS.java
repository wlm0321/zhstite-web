/*     */ package WEB.com.insigma.siis.local.module.unemploymentmgmt.maternitysubsidy;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.sys.print.PrintManager;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.odin.framework.util.DateUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonnelInsuranceBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonnelInsuranceDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitConfirmItemDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitEventBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitItemDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ import com.insigma.siis.local.business.unemployment.bs.CheckMeternitySubsidyDTO;
/*     */ import com.insigma.siis.local.business.unemployment.bs.MeternitySubsidyBS;
/*     */ import com.insigma.siis.local.business.unemployment.bs.MeternitySubsidyDTO;
/*     */ import com.insigma.siis.local.business.unemployment.bs.RelationDTO;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import org.hibernate.SQLQuery;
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
/*     */ public class MeternitySubsidyVS
/*     */   extends VSSupport
/*     */ {
/*     */   public void canEnjoy(Long aac001, String amc020) throws AppException {
/*  42 */     (new MeternitySubsidyBS()).canEnjoy(aac001, amc020);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public CheckMeternitySubsidyDTO calcMeternitySubsidy(Long aac001, String amc020) throws AppException {
/*  49 */     MeternitySubsidyBS bs = new MeternitySubsidyBS();
/*     */     
/*  51 */     if (!bs.checkUnemploymentReg(aac001, amc020)) {
/*  52 */       throw new AppException("璇ヤ汉鍛樻病鏈夊け涓氬緟閬囩櫥璁拌褰曪紒");
/*     */     }
/*  54 */     return bs.calcMeternitySubsidy(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean calcLastEjc001(Long aac001) throws AppException {
/*  63 */     HBSession sess = HBUtil.getHBSession();
/*  64 */     String query = "select aac001 from jca1 where aac001 = :aac001";
/*  65 */     SQLQuery queryLastEjc001 = sess.createSQLQuery(query);
/*  66 */     queryLastEjc001.setLong("aac001", aac001.longValue());
/*  67 */     List<?> list2 = queryLastEjc001.list();
/*  68 */     if (list2.size() != 0) {
/*  69 */       return false;
/*     */     }
/*  71 */     return true;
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
/*     */   public Long save(MeternitySubsidyDTO meternitySubsidyDTO) throws AppException {
/*  83 */     String aaa121 = "J10006";
/*  84 */     String bus_Type = "2";
/*  85 */     String aaz309 = "JC22";
/*  86 */     MeternitySubsidyBS bs = new MeternitySubsidyBS();
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  91 */     Long aaz002 = BusinessLogBS.initializeBusLog(aaa121, bus_Type);
/*  92 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, aaz309);
/*  93 */     PersonnelInsuranceDTO personelDto = (new PersonnelInsuranceBS())
/*  94 */       .getPersonnelInsuranceOne(meternitySubsidyDTO.getAac001().longValue(), "50");
/*  95 */     SysCal syscal = new SysCal();
/*  96 */     meternitySubsidyDTO.setAaz308(aaz308);
/*  97 */     meternitySubsidyDTO.setAaz002(aaz002);
/*     */     
/*  99 */     meternitySubsidyDTO.setAae002(Long.valueOf(syscal.getOpym().longValue()));
/* 100 */     meternitySubsidyDTO.setAaz001(personelDto.getAaz001());
/*     */     
/* 102 */     meternitySubsidyDTO.setAaz159(personelDto.getAaz159());
/* 103 */     List<BenefitConfirmItemDTO> ac73ItemLst = new ArrayList<BenefitConfirmItemDTO>();
/* 104 */     BenefitConfirmItemDTO benefitConfirmItemDTO = new BenefitConfirmItemDTO();
/* 105 */     benefitConfirmItemDTO.setAaa036("500201");
/* 106 */     benefitConfirmItemDTO.setAae019(meternitySubsidyDTO.getEmc004());
/* 107 */     benefitConfirmItemDTO.setAaz308(aaz308);
/* 108 */     ac73ItemLst.add(benefitConfirmItemDTO);
/* 109 */     RelationDTO relationDTO = new RelationDTO();
/* 110 */     BeanUtil.propertyCopy(meternitySubsidyDTO, relationDTO);
/* 111 */     bs.setMeternitySubsidyDTO(meternitySubsidyDTO);
/* 112 */     bs.setAc73ItemLst(ac73ItemLst);
/* 113 */     bs.setRelationDTO(relationDTO);
/* 114 */     bs.save();
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 119 */     List<OnceBenefitItemDTO> onceBenefitList = new ArrayList<OnceBenefitItemDTO>();
/* 120 */     Long aaz308_once = BusinessLogBS.initializeBusEvent(aaz002, "ACD1");
/* 121 */     OnceBenefitItemDTO onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 122 */     onceBenefitItemDTO.setAaz308(aaz308_once);
/*     */     
/* 124 */     onceBenefitItemDTO.setAaa036("500201");
/* 125 */     onceBenefitItemDTO.setAae019(meternitySubsidyDTO.getEmc004());
/*     */     
/* 127 */     Integer amc020 = DateUtil.getYM(meternitySubsidyDTO.getAmc020());
/* 128 */     onceBenefitItemDTO.setAae041(Long.valueOf(amc020.longValue()));
/*     */     
/* 130 */     onceBenefitItemDTO.setAae042(Long.valueOf(amc020.longValue()));
/*     */     
/* 132 */     onceBenefitItemDTO.setEac062(Long.valueOf(1L));
/* 133 */     onceBenefitItemDTO.setEac063(meternitySubsidyDTO.getEmc004());
/* 134 */     onceBenefitList.add(onceBenefitItemDTO);
/*     */ 
/*     */ 
/*     */     
/* 138 */     OnceBenefitEventBS onceBenefitEventBS = new OnceBenefitEventBS();
/* 139 */     onceBenefitEventBS.setItems(onceBenefitList);
/*     */ 
/*     */     
/* 142 */     OnceBenefitDTO onceBenefitDTO = new OnceBenefitDTO();
/* 143 */     BeanUtil.propertyCopy(meternitySubsidyDTO, onceBenefitDTO);
/* 144 */     onceBenefitDTO.setAaz308(aaz308_once);
/* 145 */     onceBenefitDTO.setEae003("50");
/* 146 */     onceBenefitDTO.setEac046(meternitySubsidyDTO.getEmc004());
/* 147 */     onceBenefitEventBS.setOnceBenefitDTO(onceBenefitDTO);
/* 148 */     onceBenefitEventBS.save();
/*     */ 
/*     */     
/* 151 */     AuditManager.addAudit(aaz002);
/* 152 */     PrintManager.addBillPrint("YW02010006", "", "YWRZID " + aaz002, true, 1);
/* 153 */     return aaz002;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/* 163 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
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
/* 179 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\modul\\unemploymentmgmt\maternitysubsidy\MeternitySubsidyVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
