/*    */ package WEB.com.insigma.siis.local.module.maternitymgmt.healthly;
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
/*    */ import com.insigma.siis.local.business.maternity.bs.CompanyInfoDTO;
/*    */ import com.insigma.siis.local.business.maternity.bs.HealthlyBS;
/*    */ import com.insigma.siis.local.business.maternity.bs.HealthlyDTO;
/*    */ import com.insigma.siis.local.module.maternitymgmt.healthly.HealthlyFormDTO;
/*    */ import com.insigma.siis.local.util.SysCal;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class HealthlyVS
/*    */   extends VSSupport
/*    */ {
/*    */   public CompanyInfoDTO checkJoinInsurance(Long aac001) throws AppException {
/* 29 */     PersonnelCollectBS personnelCollectBS = new PersonnelCollectBS();
/* 30 */     PeopleInsuranceDTO personelDto = personnelCollectBS.getPersonInsureInfoByStatus(aac001, "40");
/*    */     
/* 32 */     CompanyInfoDTO companyInfoDTO = new CompanyInfoDTO();
/* 33 */     companyInfoDTO.setAaz001(((Ac20ac25)personelDto.getAc20List().get(0)).getAaz001());
/* 34 */     companyInfoDTO.setAaz159(personelDto.getAaz159());
/* 35 */     return (new HealthlyBS()).findCompanyCode(companyInfoDTO);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public Long save(HealthlyFormDTO healthlyFormDTO) throws AppException {
/* 42 */     Long aaz002 = BusinessLogBS.initializeBusLog("M10004", "2");
/* 43 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "MC04");
/*    */     
/* 45 */     SysCal syscal = new SysCal();
/*    */     
/* 47 */     HealthlyBS healthlyBS = new HealthlyBS();
/* 48 */     HealthlyDTO healthlyDTO = new HealthlyDTO();
/* 49 */     BeanUtil.propertyCopy(healthlyFormDTO, healthlyDTO);
/* 50 */     healthlyDTO.setAaz002(aaz002);
/* 51 */     healthlyDTO.setAaz308(aaz308);
/* 52 */     healthlyDTO.setAae002(syscal.getPyym());
/* 53 */     healthlyBS.setHdto(healthlyDTO);
/* 54 */     healthlyBS.save();
/* 55 */     AuditManager.addAudit(aaz002);
/* 56 */     return aaz002;
/*    */   }
/*    */   
/*    */   public void audit(Long aaz002) throws AppException {
/* 60 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 83 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\maternitymgmt\healthly\HealthlyVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
