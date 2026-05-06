/*     */ package WEB.com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ab02;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.OrgTerminateRegDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.entity.Ab43;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessEventDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.entity.Ab01;
/*     */ import com.insigma.siis.local.common.IEvent;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import java.util.List;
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
/*     */ 
/*     */ public class OrgTerminateRegEventBS
/*     */   implements IEvent
/*     */ {
/*     */   private OrgTerminateRegDTO orgInfoDTO;
/*     */   private List<Ab43> ab43Lst;
/*     */   private Long aaz308;
/*     */   
/*     */   public Object save() throws AppException {
/*     */     Long aaz308;
/*  35 */     HBSession sess = HBUtil.getHBSession();
/*  36 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/*  37 */     eventDto.setAaz002(this.orgInfoDTO.getAaz002());
/*  38 */     eventDto.setAaz309("AB43");
/*     */     
/*     */     try {
/*  41 */       aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/*  42 */     } catch (Exception e) {
/*  43 */       throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */     } 
/*  45 */     this.orgInfoDTO.setAaz308(aaz308);
/*  46 */     Ab43 ab43 = new Ab43();
/*  47 */     ab43.setAab100("9");
/*     */     
/*  49 */     ab43.setAae035(DateUtil.strDateToNum(this.orgInfoDTO.getAae035()));
/*  50 */     ab43.setAaz001(this.orgInfoDTO.getAaz001());
/*  51 */     ab43.setAaz308(aaz308);
/*  52 */     ab43.setEab016(this.orgInfoDTO.getEab016());
/*  53 */     sess.save(ab43);
/*  54 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit() throws AppException {
/*  64 */     HBSession sess = HBUtil.getHBSession();
/*  65 */     if (this.ab43Lst.size() <= 0) {
/*  66 */       throw new AppException("鍗曚綅宸茬粡娉ㄩ攢");
/*     */     }
/*  68 */     Query queryAb02 = sess
/*  69 */       .createQuery("from Ab02 a where a.aaz001=:aaz001 and a.aab051=:aab051");
/*  70 */     queryAb02.setLong("aaz001", ((Ab43)this.ab43Lst.get(0)).getAaz001().longValue());
/*  71 */     queryAb02.setString("aab051", "1");
/*  72 */     List<?> ab02Lst = queryAb02.list();
/*  73 */     if (ab02Lst.size() > 0)
/*     */     {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*  80 */       for (int i = 0; i < ab02Lst.size(); i++) {
/*  81 */         Ab02 ab02 = (Ab02)ab02Lst.get(i);
/*     */         
/*  83 */         ab02.setAab051("3");
/*  84 */         sess.update(ab02);
/*     */       } 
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
/*  98 */     Query query = HBUtil.getHBSession().createQuery(
/*  99 */         "from Ab43 a where a.aaz308=:aaz308");
/* 100 */     query.setLong("aaz308", aaz308.longValue());
/* 101 */     this.ab43Lst = query.list();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean checkOrgIsTerminateOrNot(Long aaz001, String aab051) {
/* 111 */     HBSession sess = HBUtil.getHBSession();
/* 112 */     Query queryAb02 = sess
/* 113 */       .createQuery("from Ab02 a where a.aaz001=:aaz001 and a.aab051=:aab051");
/* 114 */     queryAb02.setLong("aaz001", aaz001.longValue());
/* 115 */     queryAb02.setString("aab051", "1");
/* 116 */     List<?> ab02Lst = queryAb02.list();
/* 117 */     if (ab02Lst.size() <= 0) {
/* 118 */       return Boolean.valueOf(true);
/*     */     }
/* 120 */     return Boolean.valueOf(false);
/*     */   }
/*     */   
/*     */   public OrgTerminateRegDTO getOrgInfoDTO() {
/* 124 */     return this.orgInfoDTO;
/*     */   }
/*     */   
/*     */   public void setOrgInfoDTO(OrgTerminateRegDTO orgInfoDTO) {
/* 128 */     this.orgInfoDTO = orgInfoDTO;
/*     */   }
/*     */   
/*     */   public List<Ab43> getAb43Lst() {
/* 132 */     return this.ab43Lst;
/*     */   }
/*     */   
/*     */   public void setAb43Lst(List<Ab43> ab43Lst) {
/* 136 */     this.ab43Lst = ab43Lst;
/*     */   }
/*     */   
/*     */   public Long getAaz308() {
/* 140 */     return this.aaz308;
/*     */   }
/*     */   
/*     */   public void setAaz308(Long aaz308) {
/* 144 */     this.aaz308 = aaz308;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getAab019(Long aaz001) throws AppException {
/* 154 */     Ab01 ab01 = (Ab01)HBUtil.getHBSession().load(Ab01.class, aaz001);
/* 155 */     return ab01.getAab019();
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\archivesmgmt\archivesmaintenance\bs\OrgTerminateRegEventBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
