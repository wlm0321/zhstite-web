/*     */ package WEB.com.insigma.siis.local.module.suburbiamgmt.suburbiainsurereg;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.comm.query.PageQueryData;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.IdCardManageBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonPublicDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ import com.insigma.siis.local.business.common.search.SearchDTO;
/*     */ import com.insigma.siis.local.business.landlessmgmt.bs.LandlessInsureRegBS;
/*     */ import com.insigma.siis.local.business.landlessmgmt.bs.LandlessInsureRegDTO;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.bs.SuburbiaInsureRegEventBS;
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
/*     */ public class SuburbiaInsureRegVS
/*     */   extends VSSupport
/*     */ {
/*     */   public PageQueryData searchPersonInfo(Long aaz001, int start, int limit) throws AppException {
/*  32 */     StringBuffer sb = new StringBuffer();
/*  33 */     sb.append("select ac01.aac001,ac01.eac001,ac01.aae135,ac01.aac003,ac01.aac004,ac01.aac006,ac02.aae041,ac20.aaz289 from Ac01 ac01,Ac02 ac02,Ac20 ac20");
/*     */     
/*  35 */     if (aaz001 != null) {
/*  36 */       sb.append(" where ac02.aaz159=ac20.aaz159 and ac20.aae140='12' and ac02.aac001=ac01.aac001 and aaz001=");
/*  37 */       sb.append(aaz001);
/*     */     } 
/*  39 */     sb.append(" order by ac01.eac001");
/*     */     
/*  41 */     SearchDTO searchDTO = new SearchDTO();
/*  42 */     searchDTO.setSearchText(sb.toString());
/*  43 */     searchDTO.setStart(start);
/*  44 */     searchDTO.setLimit(limit);
/*  45 */     PageQueryData data = (new LandlessInsureRegBS()).searchPersonInfo(searchDTO);
/*  46 */     return data;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Double getCollectionPara(Long aaz289) throws AppException {
/*  56 */     LandlessInsureRegBS bs = new LandlessInsureRegBS();
/*  57 */     return bs.getCollectionPara(aaz289);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public PersonPublicDTO checkIdCard(String aae135) throws AppException {
/*  67 */     PersonPublicDTO personDTO = new PersonPublicDTO();
/*  68 */     Boolean SuburbiaReg = (new SuburbiaInsureRegEventBS()).checkSuburbiaReg(aae135);
/*     */     
/*  70 */     if (!SuburbiaReg.booleanValue()) {
/*  71 */       IdCardManageBS ibs = new IdCardManageBS();
/*  72 */       aae135 = ibs.checkIdCard(aae135);
/*  73 */       PersonPublicBS pbs = new PersonPublicBS();
/*  74 */       Boolean IdCardRepeated = Boolean.valueOf(pbs.checkIdCardRepeated(aae135));
/*  75 */       if (!IdCardRepeated.booleanValue()) {
/*  76 */         personDTO.setAac001(Long.valueOf(0L));
/*  77 */         personDTO.setAae135(aae135);
/*     */       } else {
/*  79 */         personDTO = pbs.findPersonInfoByIdCard(aae135);
/*     */       } 
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  86 */     return personDTO;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean checkOldReg(Long aac001) throws AppException {
/*  96 */     return (new LandlessInsureRegBS()).checkOldReg(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String save(LandlessInsureRegDTO insregDTO) throws AppException {
/* 106 */     Long sno = BusinessLogBS.initializeBusLog("A20069", "1");
/* 107 */     SuburbiaInsureRegEventBS bs = new SuburbiaInsureRegEventBS();
/* 108 */     insregDTO.setSno(sno);
/* 109 */     bs.setInsregDTO(insregDTO);
/* 110 */     String eac001 = bs.save();
/*     */     
/* 112 */     AuditManager.addAudit(sno);
/* 113 */     return eac001;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit(Long businessID) throws AppException {
/* 120 */     BusinessLogBS.eventAudit(businessID, (IEventAudit)new Object(this));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 130 */     BusinessLogBS.auditBusLog(businessID, "1", "1");
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\suburbiamgmt\suburbiainsurereg\SuburbiaInsureRegVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
