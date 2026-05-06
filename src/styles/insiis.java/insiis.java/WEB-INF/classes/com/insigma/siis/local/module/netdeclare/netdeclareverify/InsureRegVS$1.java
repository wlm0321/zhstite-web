/*     */ package WEB.com.insigma.siis.local.module.netdeclare.netdeclareverify;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ArchiveregDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.InsureDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonCollectionRelationEventBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonInsuRegEventBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonnelInsuranceBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.IEventInsureSave;
/*     */ import com.insigma.siis.local.module.netdeclare.netdeclareverify.InsureRegVS;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ final class null
/*     */   implements IEventInsureSave<ArchiveregDTO>
/*     */ {
/*     */   public InsureDTO eventInsureSave(InsureDTO dto, ArchiveregDTO entity) throws AppException {
/*  87 */     Long aaz159 = personBs.getAaz159(Long.valueOf(entity.getAac001()), dto.getAae140());
/*  88 */     Long aaz157 = personBs.getAaz157(Long.valueOf(entity.getAac001()), dto.getAae140());
/*  89 */     if (aaz159 != null) {
/*  90 */       entity.setAaz159(aaz159.toString());
/*     */     }
/*  92 */     List<ArchiveregDTO.ArchiveInsurePara> pLst = personInsureBs.getPersonnelInsuranceInfo(Long.valueOf(entity.getAac001()), "1", "3", dto.getAae140());
/*  93 */     if (pLst.size() == 0) {
/*  94 */       pLst = personInsureBs.getPersonnelInsuranceInfo(Long.valueOf(entity.getAac001()), "4", "3", dto.getAae140());
/*     */     }
/*  96 */     entity.setAae200("0");
/*  97 */     if (pLst.size() > 0) {
/*  98 */       ArchiveregDTO.ArchiveInsurePara p = pLst.get(0);
/*  99 */       entity.setAac013(p.getAac013());
/* 100 */       if (p.getAae200() != null && !p.getAae200().toString().equalsIgnoreCase("")) {
/* 101 */         entity.setAae200(p.getAae200().toString());
/*     */       }
/*     */     } 
/* 104 */     entity.setAaz157(aaz157.toString());
/* 105 */     insuBs.setInsureDto(dto);
/* 106 */     insuBs.setArchiveregDto(entity);
/* 107 */     relationBs.setArchiveregDto(entity);
/* 108 */     relationBs.setAb02Dto(dto);
/* 109 */     insuBs.setEventFlag("1");
/* 110 */     insuBs.save();
/* 111 */     relationBs.save();
/* 112 */     return dto;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\netdeclare\netdeclareverify\InsureRegVS$1.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
