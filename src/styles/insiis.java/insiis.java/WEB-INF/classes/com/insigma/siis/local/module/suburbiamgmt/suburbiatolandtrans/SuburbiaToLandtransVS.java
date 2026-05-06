/*     */ package WEB.com.insigma.siis.local.module.suburbiamgmt.suburbiatolandtrans;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonnelInsuranceBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonnelInsuranceDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.bs.SuburbiaToLandtransBS;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.bs.SuburbiaToLandtransDTO;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.bs.SuburbiaToLandtransSaveDTO;
/*     */ import com.insigma.siis.local.module.suburbiamgmt.suburbiatolandtrans.SuburbiaToLandtransFormDTO;
/*     */ import com.insigma.siis.local.util.SysCal;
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
/*     */ public class SuburbiaToLandtransVS
/*     */   extends VSSupport
/*     */ {
/*     */   public SuburbiaToLandtransDTO loadBasicMessage(Long aac001) throws AppException {
/*  33 */     return (new SuburbiaToLandtransBS()).loadBasicMessage(aac001);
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
/*     */   public SuburbiaToLandtransDTO calculateBenefit(Long aac001, Long aaz159, Long eac061) throws AppException {
/*  48 */     PersonnelInsuranceDTO personelDto = (new PersonnelInsuranceBS())
/*  49 */       .getPersonnelInsuranceOne(aac001.longValue(), "12");
/*     */     
/*  51 */     SuburbiaToLandtransDTO suburbiaToLandtransDTO = new SuburbiaToLandtransDTO();
/*  52 */     suburbiaToLandtransDTO.setAac001(aac001);
/*  53 */     suburbiaToLandtransDTO.setAaz159(aaz159);
/*  54 */     suburbiaToLandtransDTO.setEac061(eac061);
/*  55 */     suburbiaToLandtransDTO.setEac070(personelDto.getEac070());
/*     */     
/*  57 */     SuburbiaToLandtransBS suburbiaToLandtransBS = new SuburbiaToLandtransBS();
/*  58 */     return suburbiaToLandtransBS.calculateBenefit(suburbiaToLandtransDTO);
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
/*     */   public Long save(SuburbiaToLandtransFormDTO suburbiaToLandtransFormDTO) throws AppException {
/*  73 */     Long aaz002 = BusinessLogBS.initializeBusLog("T20007", "2");
/*     */     
/*  75 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "ACD9");
/*     */ 
/*     */     
/*  78 */     SysCal syscal = new SysCal();
/*     */ 
/*     */     
/*  81 */     SuburbiaToLandtransSaveDTO saveDTO = new SuburbiaToLandtransSaveDTO();
/*  82 */     BeanUtil.propertyCopy(suburbiaToLandtransFormDTO, saveDTO);
/*  83 */     saveDTO.setAaz308(aaz308);
/*  84 */     saveDTO.setAaz002(aaz002);
/*  85 */     saveDTO.setAae002(syscal.getPjym());
/*  86 */     saveDTO.setEac059("6004");
/*     */     
/*  88 */     SuburbiaToLandtransBS suburbiaToLandtransBS = new SuburbiaToLandtransBS();
/*  89 */     suburbiaToLandtransBS.setSuburbiaToLandtransSaveDTO(saveDTO);
/*  90 */     suburbiaToLandtransBS.save();
/*     */     
/*  92 */     AuditManager.addAudit(aaz002);
/*     */     
/*  94 */     return aaz002;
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
/*     */   public void audit(Long aaz002) throws AppException {
/* 106 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 114 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\suburbiamgmt\suburbiatolandtrans\SuburbiaToLandtransVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
