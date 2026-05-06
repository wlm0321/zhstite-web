/*     */ package WEB.com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.OrgArchiveRegisterCardAlterDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.OrgArchiveRegisterCardDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ab58;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ab59;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ab62;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.FindOrgInfoRtnDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessEventDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.entity.Ab01;
/*     */ import com.insigma.siis.local.business.common.entity.Ae10;
/*     */ import com.insigma.siis.local.common.IEvent;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class OrgArchiveRegisterCardAlterEventBS
/*     */   implements IEvent
/*     */ {
/*     */   private OrgArchiveRegisterCardAlterDTO orgArchiveRegisterCardAlterDTO;
/*     */   private OrgArchiveRegisterCardDTO orgArchiveRegisterCardDTO;
/*     */   private Ab62 ab62;
/*     */   private Ab59 ab59;
/*     */   
/*     */   public void audit() throws AppException {
/*  38 */     HBSession sess = HBUtil.getHBSession();
/*  39 */     Query query = sess.createQuery("from Ab58 a where a.aaz306=:aaz306");
/*  40 */     query.setLong("aaz306", this.ab62.getAaz306().longValue());
/*  41 */     Ab58 ab58 = (Ab58)query.uniqueResult();
/*  42 */     if (ab58 != null) {
/*  43 */       ab58.setAab452("2");
/*  44 */       sess.update(ab58);
/*     */     } 
/*     */     
/*  47 */     Ab58 ab58_new = new Ab58();
/*  48 */     if (this.ab59 != null) {
/*  49 */       CopyIgnoreProperty.copy(this.ab59, ab58_new);
/*  50 */       ab58_new.setAab452("1");
/*  51 */       ab58_new.setAab036(DateUtil.sysDateToNum());
/*  52 */       sess.save(ab58_new);
/*     */     } 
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
/*     */   public void load(Long aaz308) throws AppException {
/*  65 */     Query query = HBUtil.getHBSession().createQuery(
/*  66 */         "from Ab62 a where a.aaz308=:aaz308");
/*  67 */     query.setLong("aaz308", aaz308.longValue());
/*  68 */     this.ab62 = (Ab62)query.uniqueResult();
/*     */     
/*  70 */     Query query_ab59 = HBUtil.getHBSession().createQuery(
/*  71 */         "from Ab59 a where a.aaz308=:aaz308");
/*  72 */     query_ab59.setLong("aaz308", aaz308.longValue());
/*  73 */     this.ab59 = (Ab59)query_ab59.uniqueResult();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object save() throws AppException {
/*     */     Long aaz308;
/*  83 */     HBSession sess = HBUtil.getHBSession();
/*  84 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/*  85 */     eventDto.setAaz002(this.orgArchiveRegisterCardAlterDTO.getAaz002());
/*  86 */     eventDto.setAaz309("AB62");
/*     */ 
/*     */     
/*     */     try {
/*  90 */       aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/*  91 */     } catch (Exception e) {
/*  92 */       throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */     } 
/*  94 */     Ab62 ab62 = new Ab62();
/*  95 */     CopyIgnoreProperty.copy(this.orgArchiveRegisterCardAlterDTO, ab62);
/*  96 */     ab62.setAaz308(aaz308);
/*  97 */     ab62.setEaz032("1");
/*  98 */     sess.save(ab62);
/*     */     
/* 100 */     Ab59 ab59 = new Ab59();
/* 101 */     CopyIgnoreProperty.copy(this.orgArchiveRegisterCardDTO, ab59);
/* 102 */     Long aaz306 = Long.valueOf(HBUtil.getSequence("SQ_AAZ306"));
/* 103 */     ab59.setAaz308(aaz308);
/*     */     
/* 105 */     sess.save(ab59);
/* 106 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean checkOrgArchiveAlter(FindOrgInfoRtnDTO dto) throws AppException {
/* 116 */     HBSession sess = HBUtil.getHBSession();
/* 117 */     Ab01 ab01 = (Ab01)sess.load(Ab01.class, dto.getAaz001());
/* 118 */     Ae10 ae10 = (Ae10)sess.load(Ae10.class, dto.getAaz001());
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
/* 137 */     return Boolean.valueOf(false);
/*     */   }
/*     */   
/*     */   public OrgArchiveRegisterCardAlterDTO getOrgArchiveRegisterCardAlterDTO() {
/* 141 */     return this.orgArchiveRegisterCardAlterDTO;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setOrgArchiveRegisterCardAlterDTO(OrgArchiveRegisterCardAlterDTO orgArchiveRegisterCardAlterDTO) {
/* 146 */     this.orgArchiveRegisterCardAlterDTO = orgArchiveRegisterCardAlterDTO;
/*     */   }
/*     */   
/*     */   public OrgArchiveRegisterCardDTO getOrgArchiveRegisterCardDTO() {
/* 150 */     return this.orgArchiveRegisterCardDTO;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setOrgArchiveRegisterCardDTO(OrgArchiveRegisterCardDTO orgArchiveRegisterCardDTO) {
/* 155 */     this.orgArchiveRegisterCardDTO = orgArchiveRegisterCardDTO;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\archivesmgmt\archivesbuild\bs\OrgArchiveRegisterCardAlterEventBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
