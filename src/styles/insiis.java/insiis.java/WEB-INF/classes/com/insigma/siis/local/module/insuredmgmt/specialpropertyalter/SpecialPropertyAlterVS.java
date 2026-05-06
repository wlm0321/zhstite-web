/*     */ package WEB.com.insigma.siis.local.module.insuredmgmt.specialpropertyalter;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.IdCardManageBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonnelShuXingDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ShuXingAlterBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.SpecialPropertyAlterBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ import com.insigma.siis.local.module.insuredmgmt.specialpropertyalter.SpecialPropertyAlterDTO;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class SpecialPropertyAlterVS
/*     */   extends VSSupport
/*     */ {
/*     */   public String checkIdCard(String idCard) throws AppException {
/*  28 */     IdCardManageBS bs = new IdCardManageBS();
/*  29 */     return bs.checkIdCard(idCard);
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
/*  40 */     PersonPublicBS bs = new PersonPublicBS();
/*  41 */     return bs.checkIdCardRepeated(idCard);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public char getSex(String idCard) throws AppException {
/*  51 */     IdCardManageBS bs = new IdCardManageBS();
/*  52 */     return bs.getSexFromIdCard(idCard);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getBirthday(String idCard) throws AppException {
/*  62 */     IdCardManageBS bs = new IdCardManageBS();
/*  63 */     return bs.getBirthdayFromIdCard(idCard);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public PersonnelShuXingDTO getPersonnelShuXing(Long aac001) throws AppException {
/*  72 */     ShuXingAlterBS bs = new ShuXingAlterBS();
/*  73 */     return bs.getPersonnelShuXing(aac001);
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
/*     */   public void save(SpecialPropertyAlterDTO vsdto) throws AppException {
/*  85 */     SpecialPropertyAlterDTO dto = new SpecialPropertyAlterDTO();
/*  86 */     CopyIgnoreProperty.copy(vsdto, dto);
/*     */     
/*  88 */     Long aaz002 = null;
/*     */     try {
/*  90 */       aaz002 = BusinessLogBS.initializeBusLog("A20055", "1");
/*  91 */     } catch (Exception e) {
/*  92 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!");
/*     */     } 
/*  94 */     SpecialPropertyAlterBS bs = new SpecialPropertyAlterBS();
/*  95 */     dto.setAaz002(aaz002);
/*     */     
/*  97 */     bs.setSpecialPropertyAlterDTO(dto);
/*  98 */     bs.save(dto);
/*  99 */     AuditManager.addAudit(aaz002);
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
/* 112 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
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
/* 134 */     BusinessLogBS.auditBusLog(aaz002, "1", "1");
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\insuredmgmt\specialpropertyalter\SpecialPropertyAlterVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
