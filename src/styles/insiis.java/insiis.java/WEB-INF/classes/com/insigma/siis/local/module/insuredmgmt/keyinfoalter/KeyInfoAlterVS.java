/*     */ package WEB.com.insigma.siis.local.module.insuredmgmt.keyinfoalter;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ArchiveQueryDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.IdCardManageBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.PersonArchiveAlterEventBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.PersonInfoDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.AuditCheckTimeBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.AuditingBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogDTO;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class KeyInfoAlterVS
/*     */   extends VSSupport
/*     */ {
/*     */   private Long aaz002;
/*     */   
/*     */   public PersonInfoDTO getPersonInfo(String eac001) throws AppException {
/*  29 */     PersonPublicBS bs = new PersonPublicBS();
/*  30 */     if (!AuditingBS.checkPersonAuditIsDoneFirstOrNot(bs.getAac001(eac001)).booleanValue()) {
/*  31 */       throw new AppException("璇ヤ汉鍛樺凡缁忓仛杩囦汉鍛樺叧閿俊鎭慨鏀癸紝浣嗘湭鍋氫竴瀹★紝璇峰幓涓€瀹″鏍革紒");
/*     */     }
/*  33 */     if (!AuditingBS.checkPersonAuditingIsDoneOrNot(bs.getAac001(eac001), "ac30", "A20010").booleanValue()) {
/*  34 */       throw new AppException("璇ヤ汉鍛樺凡缁忓仛杩囦汉鍛樺叧閿俊鎭慨鏀癸紝浣嗘湭鍋氫簩瀹″鏍革紝璇峰幓浜屽瀹℃牳绐楀彛锛?);
/*     */     }
/*  36 */     return bs.getPersonInfo(eac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String checkIdCard(String idCard) throws AppException {
/*  45 */     IdCardManageBS bs = new IdCardManageBS();
/*  46 */     return bs.checkIdCard(idCard);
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
/*  57 */     PersonPublicBS bs = new PersonPublicBS();
/*  58 */     return bs.checkIdCardRepeated(idCard);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public char getSex(String idCard) throws AppException {
/*  68 */     IdCardManageBS bs = new IdCardManageBS();
/*  69 */     return bs.getSexFromIdCard(idCard);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getBirthday(String idCard) throws AppException {
/*  79 */     IdCardManageBS bs = new IdCardManageBS();
/*  80 */     return bs.getBirthdayFromIdCard(idCard);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void checkChangeOrNot(Long aac001) throws AppException {
/*  89 */     PersonPublicBS bs = new PersonPublicBS();
/*  90 */     bs.checkIdCardChangeOrNot(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ArchiveQueryDTO getPersonChangedByAac001(Long aac001) throws AppException {
/*  99 */     PersonPublicBS bs = new PersonPublicBS();
/* 100 */     return bs.getPersonInfoChangedInfo(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public String save(PersonInfoDTO dto) throws AppException {
/* 106 */     BusinessLogDTO logDto = new BusinessLogDTO();
/*     */     
/* 108 */     logDto.setAaa121("A20010");
/*     */     try {
/* 110 */       this.aaz002 = BusinessLogBS.initializeBusLog("A20010", "1");
/* 111 */     } catch (Exception e) {
/* 112 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!");
/*     */     } 
/* 114 */     PersonArchiveAlterEventBS bs = new PersonArchiveAlterEventBS();
/* 115 */     dto.setAaz002(this.aaz002);
/* 116 */     bs.setPersonInfoDTO(dto);
/* 117 */     bs.save();
/* 118 */     AuditCheckTimeBS auditbs = new AuditCheckTimeBS();
/* 119 */     String flag = auditbs.audittimesave(dto);
/* 120 */     AuditManager.addAudit(this.aaz002);
/* 121 */     return flag;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/* 130 */     AuditCheckTimeBS auditbs = new AuditCheckTimeBS();
/* 131 */     auditbs.secondaudit(aaz002);
/* 132 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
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
/* 157 */       BusinessLogBS.auditBusLog(aaz002, "1", "1");
/*     */     }
/* 159 */     catch (Exception e) {
/* 160 */       throw new AppException("瀹℃牳浜嬩欢鍑洪敊", e);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\insuredmgmt\keyinfoalter\KeyInfoAlterVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
