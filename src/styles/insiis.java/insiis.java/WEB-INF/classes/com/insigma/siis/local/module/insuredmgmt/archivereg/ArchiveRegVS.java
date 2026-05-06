/*     */ package WEB.com.insigma.siis.local.module.insuredmgmt.archivereg;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.sys.oplog.OpLogManager;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.IdCardManageBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonArchiveregEventBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonPublicDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.PersonInfoDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ import com.insigma.siis.local.business.ruralmedmgmt.bs.PoliceDataMaintainBS;
/*     */ import com.insigma.siis.local.business.ruralmedmgmt.bs.RuralMedInsureDTO;
/*     */ import com.insigma.siis.local.common.qmcb.QmcbService;
/*     */ import com.insigma.siis.local.module.insuredmgmt.archivereg.ArchiveRegVSDTO;
/*     */ import com.insigma.siis.local.util.KeyAndValueDTO;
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
/*     */ public class ArchiveRegVS
/*     */   extends VSSupport
/*     */ {
/*     */   private Long aaz002;
/*     */   private Long aaz308;
/*     */   
/*     */   public PersonPublicDTO getArchiveInfoFromZyk(String aae135) throws AppException {
/*  40 */     PersonPublicBS bs = new PersonPublicBS();
/*  41 */     return bs.getArchiveInfoFromZyk(aae135);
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
/*     */   public RuralMedInsureDTO getPersonInfoByAae135(String aae135) throws AppException {
/*  55 */     PoliceDataMaintainBS bs = new PoliceDataMaintainBS();
/*  56 */     return bs.getPoliceData("", aae135, "").get(0);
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
/*     */   public String checkIdCard(String idCard) throws AppException {
/*  68 */     IdCardManageBS bs = new IdCardManageBS();
/*  69 */     return bs.checkIdCard(idCard);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public PersonInfoDTO getPerInfo_Qmcb(String aae135) throws AppException {
/*  80 */     return (new PersonPublicBS()).getPerInfo_Qmcb(aae135);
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
/*     */   public boolean checkIdCardRepeated(String idCard) throws AppException {
/*  92 */     PersonPublicBS bs = new PersonPublicBS();
/*  93 */     return bs.checkIdCardRepeated(idCard);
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
/*     */   public char getSex(String idCard) throws AppException {
/* 105 */     IdCardManageBS bs = new IdCardManageBS();
/* 106 */     return bs.getSexFromIdCard(idCard);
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
/*     */   public char getProvisionalPersonnel(String aac004, String aac009, String aac006_str) throws AppException {
/* 121 */     PersonPublicBS bs = new PersonPublicBS();
/* 122 */     return bs.getProvisionalPersonnel(aac004, aac009, aac006_str);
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
/*     */   public List<KeyAndValueDTO> getPersonBasePropertyInfo(String idCard) throws AppException {
/* 135 */     PersonPublicBS bs = new PersonPublicBS();
/* 136 */     return bs.getPersonBasePropertyInfo(idCard);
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
/*     */   public String getBirthday(String idCard) throws AppException {
/* 148 */     IdCardManageBS bs = new IdCardManageBS();
/* 149 */     return bs.getBirthdayFromIdCard(idCard);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public PersonPublicDTO getEac001(Long aac001) throws AppException {
/* 159 */     PersonPublicBS bs = new PersonPublicBS();
/* 160 */     return bs.findPersonInfo(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String createEac001() throws AppException {
/* 169 */     PersonPublicBS bs = new PersonPublicBS();
/* 170 */     return bs.createEac001();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Long createAac001() throws AppException {
/* 179 */     PersonPublicBS bs = new PersonPublicBS();
/* 180 */     return bs.createAac001();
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
/*     */   public Object save(ArchiveRegVSDTO vsdto) throws AppException {
/*     */     try {
/* 193 */       this.aaz002 = BusinessLogBS.initializeBusLog("A20001", "1");
/* 194 */       this.aaz308 = BusinessLogBS.initializeBusEvent(this.aaz002, "AC17");
/* 195 */     } catch (Exception e) {
/* 196 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!");
/*     */     } 
/* 198 */     vsdto.setAaz308(this.aaz308);
/* 199 */     PersonArchiveregEventBS bs = new PersonArchiveregEventBS();
/* 200 */     bs.setArchiveregSaveDTO(vsdto);
/* 201 */     bs.save();
/* 202 */     AuditManager.addAudit(this.aaz002);
/* 203 */     bs.getAc17().setPrseno(Long.valueOf(OpLogManager.getOpseno()));
/* 204 */     return bs.getAc17();
/*     */   }
/*     */ 
/*     */   
/*     */   public void audit(Long businessID) throws AppException {
/* 209 */     BusinessLogBS.eventAudit(businessID, (IEventAudit)new Object(this));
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
/* 224 */     BusinessLogBS.auditBusLog(businessID, "1", "1");
/* 225 */     (new QmcbService()).qmcb_send(Long.valueOf(OpLogManager.getOpseno()));
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\insuredmgmt\archivereg\ArchiveRegVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
