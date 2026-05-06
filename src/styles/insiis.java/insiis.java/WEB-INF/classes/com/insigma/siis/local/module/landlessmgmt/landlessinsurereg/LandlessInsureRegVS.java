/*     */ package WEB.com.insigma.siis.local.module.landlessmgmt.landlessinsurereg;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.comm.query.PageQueryData;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.IdCardManageBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonPublicDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessEventDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ import com.insigma.siis.local.business.common.search.SearchDTO;
/*     */ import com.insigma.siis.local.business.landlessmgmt.bs.LandlessInsureRegBS;
/*     */ import com.insigma.siis.local.business.landlessmgmt.bs.LandlessInsureRegDTO;
/*     */ import com.insigma.siis.local.business.landlessmgmt.bs.LandlessInsureRegEventBS;
/*     */ 
/*     */ public class LandlessInsureRegVS extends VSSupport {
/*     */   public PageQueryData searchPersonInfo(Long aaz001, int start, int limit) throws AppException {
/*  20 */     StringBuffer sb = new StringBuffer();
/*  21 */     sb.append("select ac01.aac001,ac01.eac001,ac01.aae135,ac01.aac003,ac01.aac004,ac01.aac006,ac02.aae041,ac20.aaz289 from Ac01 ac01,Ac02 ac02,Ac20 ac20");
/*     */     
/*  23 */     if (aaz001 != null) {
/*  24 */       sb.append(" where ac02.aaz159=ac20.aaz159 and ac20.aae140='13' and ac02.aac001=ac01.aac001 and aaz001=");
/*  25 */       sb.append(aaz001);
/*     */     } 
/*  27 */     sb.append(" order by ac01.eac001");
/*     */     
/*  29 */     SearchDTO searchDTO = new SearchDTO();
/*  30 */     searchDTO.setSearchText(sb.toString());
/*  31 */     searchDTO.setStart(start);
/*  32 */     searchDTO.setLimit(limit);
/*  33 */     PageQueryData data = (new LandlessInsureRegBS()).searchPersonInfo(searchDTO);
/*  34 */     return data;
/*     */   }
/*     */   
/*     */   public Double getCollectionPara(Long aaz289) throws AppException {
/*  38 */     LandlessInsureRegBS bs = new LandlessInsureRegBS();
/*  39 */     return bs.getCollectionPara(aaz289);
/*     */   }
/*     */   
/*     */   public PersonPublicDTO checkIdCard(String aae135) throws AppException {
/*  43 */     PersonPublicDTO personDTO = new PersonPublicDTO();
/*  44 */     Boolean LandlessReg = (new LandlessInsureRegBS()).checkLandlessReg(aae135);
/*     */     
/*  46 */     if (!LandlessReg.booleanValue()) {
/*  47 */       IdCardManageBS ibs = new IdCardManageBS();
/*  48 */       aae135 = ibs.checkIdCard(aae135);
/*  49 */       PersonPublicBS pbs = new PersonPublicBS();
/*  50 */       Boolean IdCardRepeated = Boolean.valueOf(pbs.checkIdCardRepeated(aae135));
/*  51 */       if (!IdCardRepeated.booleanValue()) {
/*  52 */         personDTO.setAac001(Long.valueOf(0L));
/*  53 */         personDTO.setAae135(aae135);
/*     */       } else {
/*  55 */         personDTO = pbs.findPersonInfoByIdCard(aae135);
/*     */       
/*     */       }
/*     */ 
/*     */     
/*     */     }
/*     */     else {
/*     */       
/*  63 */       throw new AppException("璇ヤ汉鍛樺凡鐢宠鍙備繚琚緛鍦板吇鑰侊紒");
/*     */     } 
/*  65 */     return personDTO;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean checkOldReg(Long aac001) throws AppException {
/*  75 */     return (new LandlessInsureRegBS()).checkOldReg(aac001);
/*     */   }
/*     */   
/*     */   public String save(LandlessInsureRegDTO insregDTO) throws AppException {
/*  79 */     Long sno = BusinessLogBS.initializeBusLog("A20067", "1");
/*  80 */     LandlessInsureRegEventBS bs = new LandlessInsureRegEventBS();
/*  81 */     insregDTO.setSno(sno);
/*  82 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/*  83 */     eventDto.setAaz002(insregDTO.getSno());
/*  84 */     eventDto.setAaz309("ACT1");
/*  85 */     Long aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/*  86 */     insregDTO.setAaz308(aaz308);
/*  87 */     bs.setInsregDTO(insregDTO);
/*  88 */     String eac001 = bs.save();
/*     */     
/*  90 */     AuditManager.addAudit(sno);
/*  91 */     return eac001;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit(Long businessID) throws AppException {
/*  98 */     BusinessLogBS.eventAudit(businessID, (IEventAudit)new Object(this));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 108 */     BusinessLogBS.auditBusLog(businessID, "1", "1");
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\landlessmgmt\landlessinsurereg\LandlessInsureRegVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
