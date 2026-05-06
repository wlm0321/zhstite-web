/*     */ package WEB.com.insigma.siis.local.module.oldagemgmt.medicalretirebenefit;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonnelInsuranceBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonnelInsuranceDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ import com.insigma.siis.local.business.common.search.CorpInfoDTO;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.PersonnelCollectBS;
/*     */ import com.insigma.siis.local.business.medicalmgmt.common.bs.MedicalCommonBS;
/*     */ import com.insigma.siis.local.business.oldage.bs.MedicalRetireBenefitBS;
/*     */ import com.insigma.siis.local.business.oldage.bs.MedicalRetireBenefitDTO;
/*     */ import com.insigma.siis.local.module.oldagemgmt.medicalretirebenefit.MedicalRetireBenefitFormDTO;
/*     */ import com.insigma.siis.local.util.CopyEventBeanExtends;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import java.util.Date;
/*     */ import java.util.HashMap;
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
/*     */ public class MedicalRetireBenefitVS
/*     */   extends VSSupport
/*     */ {
/*     */   public MedicalRetireBenefitDTO basicVerify(Long aac001) throws Exception {
/*  49 */     MedicalRetireBenefitDTO dto = new MedicalRetireBenefitDTO();
/*     */     
/*  51 */     PersonnelInsuranceBS personnelInsuranceBS = new PersonnelInsuranceBS();
/*  52 */     PersonnelInsuranceDTO personnelInsuranceDTO = (new PersonnelInsuranceBS()).getPersonnelInsuranceOne(aac001.longValue(), "20");
/*     */ 
/*     */     
/*  55 */     if (!personnelInsuranceDTO.getAac008().equals("1")) {
/*  56 */       throw new AppException("璇ヤ汉鍛樻病鏈夊弬鍔犲尰鐤椾繚闄╋紒");
/*     */     }
/*     */     
/*  59 */     dto.setAaz001(personnelInsuranceDTO.getAaz001());
/*     */     
/*  61 */     MedicalRetireBenefitBS medicalRetireBenefitBS = new MedicalRetireBenefitBS();
/*     */     
/*  63 */     CorpInfoDTO corpInfoDTO = medicalRetireBenefitBS.getCorpInfoByCode(dto.getAaz001());
/*  64 */     dto.setAab004(corpInfoDTO.getAab004());
/*  65 */     dto.setAab001(corpInfoDTO.getAab001());
/*     */ 
/*     */ 
/*     */     
/*  69 */     String eac070 = personnelInsuranceDTO.getEac070();
/*  70 */     if (eac070.equals("0"))
/*  71 */       throw new AppException("璇ヤ汉鍛樿繕鏈姙鐞嗗尰淇濋€€浼戝噺鍛樹笟鍔★紒"); 
/*  72 */     if (eac070.equals("2"))
/*  73 */       throw new AppException("璇ヤ汉鍛樺尰淇濆凡缁忛€€浼?涓嶈兘鍦ㄥ姙鐞嗘涓氬姟锛?); 
/*  74 */     if (eac070.equals("4")) {
/*  75 */       throw new AppException("璇ヤ汉鍛樺尰淇濆凡缁忛€€鑱?涓嶈兘鍦ㄥ姙鐞嗘涓氬姟锛?);
/*     */     }
/*     */ 
/*     */     
/*  79 */     String str = personnelInsuranceBS.get_EndowmentInsurance(aac001);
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
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     try {
/* 108 */       Date date = new Date();
/* 109 */       HashMap hp = MedicalCommonBS.getQualification1(aac001, date);
/* 110 */       hp.get(Integer.valueOf(3));
/*     */ 
/*     */       
/* 113 */       dto.setEkc009((String)hp.get(Integer.valueOf(3)));
/* 114 */     } catch (Exception exception) {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 122 */     dto.setEkc002(Long.valueOf(((Long)(new PersonnelCollectBS()).getPersonPaymentMonthTongss(personnelInsuranceDTO.getAaz159(), "1", "20").getKey()).longValue() + ((Long)(new PersonnelCollectBS()).getPersonPaymentMonthTongss(personnelInsuranceDTO.getAaz159(), "1", "20").getValue()).longValue()));
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 127 */     Date retireDate = HBUtil.getSysdate();
/* 128 */     dto.setAic162(HBUtil.getSysdate());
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
/* 140 */     dto.setEae007(DateUtil.sysDateToNum());
/* 141 */     dto.setAaz289(personnelInsuranceDTO.getAaz289().toString());
/*     */     
/* 143 */     dto.setEkc008(medicalRetireBenefitBS.calculateBenefit(aac001));
/* 144 */     dto.setAaz159(personnelInsuranceDTO.getAaz159());
/* 145 */     dto.setFlag(personnelInsuranceDTO.getFlag());
/* 146 */     return dto;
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
/*     */   
/*     */   public void save(MedicalRetireBenefitFormDTO medicalRetireBenefitFormDTO) throws AppException {
/* 161 */     Long aaz002 = BusinessLogBS.initializeBusLog("I10011", "2");
/*     */     
/* 163 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "ICA1");
/*     */ 
/*     */     
/* 166 */     PersonnelInsuranceDTO personelDto = (new PersonnelInsuranceBS())
/* 167 */       .getPersonnelInsuranceOne(medicalRetireBenefitFormDTO.getAac001().longValue(), "20");
/*     */ 
/*     */     
/* 170 */     SysCal syscal = new SysCal();
/*     */     
/* 172 */     MedicalRetireBenefitDTO dto = new MedicalRetireBenefitDTO();
/*     */     
/* 174 */     dto.setAaz002(aaz002);
/* 175 */     dto.setAaz308(aaz308);
/* 176 */     dto.setAae002(syscal.getPjym());
/*     */     
/* 178 */     CopyEventBeanExtends.copy(medicalRetireBenefitFormDTO, dto);
/* 179 */     dto.setAkc021("0");
/* 180 */     dto.setAaz001(medicalRetireBenefitFormDTO.getAaz001());
/* 181 */     dto.setAaz159(personelDto.getAaz159());
/* 182 */     dto.setAic162(DateUtil.parseDate(medicalRetireBenefitFormDTO.getAic162s()));
/*     */     
/* 184 */     MedicalRetireBenefitBS medicalRetireBenefitBS = new MedicalRetireBenefitBS();
/* 185 */     medicalRetireBenefitBS.setMedicalRetireBenefitDTO(dto);
/* 186 */     medicalRetireBenefitBS.save();
/* 187 */     medicalRetireBenefitBS.saveToLong(dto);
/* 188 */     AuditManager.addAudit(aaz002);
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
/* 201 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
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
/* 222 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\oldagemgmt\medicalretirebenefit\MedicalRetireBenefitVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
