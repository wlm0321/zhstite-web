/*     */ package WEB.com.insigma.siis.local.module.insuredmgmt.personkeyinfochange;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ArchiveQueryDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.IdCardManageBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.PersonArchiveAlterEventBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.PersonInfoDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogDTO;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class PersonKeyInfoChangeVS
/*     */   extends VSSupport
/*     */ {
/*     */   private Long aaz002;
/*     */   
/*     */   public PersonInfoDTO getPersonInfo(String eac001) throws AppException {
/*  25 */     PersonPublicBS bs = new PersonPublicBS();
/*  26 */     return bs.getPersonInfo(eac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String checkIdCard(String idCard) throws AppException {
/*  35 */     IdCardManageBS bs = new IdCardManageBS();
/*  36 */     return bs.checkIdCard(idCard);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean checkIdCardRepeated(String idCard) throws AppException {
/*  47 */     PersonPublicBS bs = new PersonPublicBS();
/*  48 */     return bs.checkIdCardRepeated(idCard);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public char getSex(String idCard) throws AppException {
/*  58 */     IdCardManageBS bs = new IdCardManageBS();
/*  59 */     return bs.getSexFromIdCard(idCard);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getBirthday(String idCard) throws AppException {
/*  69 */     IdCardManageBS bs = new IdCardManageBS();
/*  70 */     return bs.getBirthdayFromIdCard(idCard);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void checkChangeOrNot(Long aac001) throws AppException {
/*  79 */     PersonPublicBS bs = new PersonPublicBS();
/*  80 */     bs.checkIdCardChangeOrNot(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ArchiveQueryDTO getPersonChangedByAac001(Long aac001) throws AppException {
/*  89 */     PersonPublicBS bs = new PersonPublicBS();
/*  90 */     return bs.getPersonInfoChangedInfo(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void save(PersonInfoDTO dto) throws AppException {
/*  96 */     BusinessLogDTO logDto = new BusinessLogDTO();
/*     */     
/*  98 */     logDto.setAaa121("A20010");
/*     */     try {
/* 100 */       this.aaz002 = BusinessLogBS.initializeBusLog("A20010", "1");
/* 101 */     } catch (Exception e) {
/* 102 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!");
/*     */     } 
/* 104 */     PersonArchiveAlterEventBS bs = new PersonArchiveAlterEventBS();
/* 105 */     dto.setAaz002(this.aaz002);
/* 106 */     bs.setPersonInfoDTO(dto);
/* 107 */     bs.save();
/* 108 */     AuditManager.addAudit(this.aaz002);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/* 118 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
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
/* 143 */       BusinessLogBS.auditBusLog(aaz002, "1", "1");
/*     */     }
/* 145 */     catch (Exception e) {
/* 146 */       throw new AppException("瀹℃牳浜嬩欢鍑洪敊", e);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\insuredmgmt\personkeyinfochange\PersonKeyInfoChangeVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
