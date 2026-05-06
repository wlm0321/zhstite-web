/*    */ package WEB.com.insigma.siis.local.module.injurymgmt.rehabilitationout;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.odin.framework.util.BeanUtil;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PeopleInsuranceDTO;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20ac25;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*    */ import com.insigma.siis.local.business.fundcollect.bs.PersonnelCollectBS;
/*    */ import com.insigma.siis.local.business.injury.bs.CompanyInfoDTO;
/*    */ import com.insigma.siis.local.business.injury.bs.InjuryRehabilitationOutBS;
/*    */ import com.insigma.siis.local.business.injury.bs.InjuryRehabilitionOutDTO;
/*    */ import com.insigma.siis.local.module.injurymgmt.rehabilitationout.InjuryRehabilitionOutFormDTO;
/*    */ import com.insigma.siis.local.util.SysCal;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class InjuryRehabilitationOutVS
/*    */   extends VSSupport
/*    */ {
/*    */   public CompanyInfoDTO checkJoinInsurance(String aac001) throws AppException {
/* 28 */     Long injury_aac001 = Long.valueOf(Long.parseLong(aac001));
/*    */ 
/*    */ 
/*    */     
/* 32 */     PeopleInsuranceDTO dto = new PeopleInsuranceDTO();
/* 33 */     PersonnelCollectBS personnelCollectBS = new PersonnelCollectBS();
/* 34 */     dto = personnelCollectBS.getPersonInsureInfo(injury_aac001, "30");
/* 35 */     if (dto.getAaz159() == null) {
/* 36 */       throw new AppException("璇ヤ汉鍛樻病鏈夊弬鍔犲伐浼や繚闄╋紒");
/*    */     }
/*    */ 
/*    */     
/* 40 */     CompanyInfoDTO companyInfoDTO = new CompanyInfoDTO();
/* 41 */     companyInfoDTO.setAaz001(((Ac20ac25)dto.getAc20List().get(0)).getAaz001());
/* 42 */     companyInfoDTO.setAaz159(dto.getAaz159());
/* 43 */     InjuryRehabilitationOutBS injuryRehabilitationOutBS = new InjuryRehabilitationOutBS();
/* 44 */     return injuryRehabilitationOutBS.findCompanyCode(companyInfoDTO);
/*    */   }
/*    */ 
/*    */   
/*    */   public Long save(InjuryRehabilitionOutFormDTO injuryFormDTO) throws AppException {
/* 49 */     Long aaz002 = BusinessLogBS.initializeBusLog("L10024", "2");
/* 50 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "LC15");
/*    */     
/* 52 */     SysCal syscal = new SysCal();
/*    */     
/* 54 */     InjuryRehabilitationOutBS injuryBS = new InjuryRehabilitationOutBS();
/* 55 */     InjuryRehabilitionOutDTO injuryDTO = new InjuryRehabilitionOutDTO();
/* 56 */     BeanUtil.propertyCopy(injuryFormDTO, injuryDTO);
/*    */ 
/*    */     
/* 59 */     injuryDTO.setAaz002(aaz002);
/* 60 */     injuryDTO.setAaz308(aaz308);
/* 61 */     injuryDTO.setAae002(syscal.getPyym());
/* 62 */     injuryBS.setInjuryDTO(injuryDTO);
/* 63 */     injuryBS.save();
/* 64 */     AuditManager.addAudit(aaz002);
/* 65 */     return aaz002;
/*    */   }
/*    */   
/*    */   public void audit(Long aaz002) throws AppException {
/* 69 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 79 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\injurymgmt\rehabilitationout\InjuryRehabilitationOutVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
