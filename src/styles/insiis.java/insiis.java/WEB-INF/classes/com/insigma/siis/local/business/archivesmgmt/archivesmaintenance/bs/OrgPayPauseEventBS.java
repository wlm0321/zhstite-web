/*     */ package WEB.com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ab02;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.OrgInsureInfoDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.entity.Ab65;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessEventDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.common.IEvent;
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
/*     */ public class OrgPayPauseEventBS
/*     */   implements IEvent
/*     */ {
/*     */   private OrgInsureInfoDTO orgInsureInfoDTO;
/*     */   private List<Ab65> ab65Lst;
/*     */   private Long aaz308;
/*     */   
/*     */   public void audit() throws AppException {
/*  31 */     Ab02 ab02 = new Ab02();
/*  32 */     HBSession sess = HBUtil.getHBSession();
/*  33 */     for (int i = 0; i < this.ab65Lst.size(); i++) {
/*  34 */       Ab65 ab65 = this.ab65Lst.get(i);
/*  35 */       Query query = sess.createQuery("from Ab02 a where a.aaz001=:aaz001 and a.aae140=:aae140");
/*  36 */       query.setLong("aaz001", ab65.getAaz001().longValue());
/*  37 */       query.setString("aae140", ab65.getAae140());
/*  38 */       List<Ab02> ab02Lst = query.list();
/*  39 */       ab02Lst.size();
/*     */       
/*  41 */       for (int j = 0; j < ab02Lst.size(); j++) {
/*  42 */         ab02 = ab02Lst.get(j);
/*  43 */         if (ab02.getAab051().equalsIgnoreCase("1")) {
/*  44 */           ab02.setAaz001(ab65.getAaz001());
/*  45 */           ab02.setAae140(ab65.getAae140());
/*  46 */           ab02.setAab051("2");
/*  47 */           sess.update(ab02);
/*     */         } else {
/*  49 */           ab02.setAaz001(ab65.getAaz001());
/*  50 */           ab02.setAae140(ab65.getAae140());
/*  51 */           ab02.setAab051("1");
/*  52 */           sess.update(ab02);
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void load(Long aaz308) throws AppException {
/*  64 */     Query query_ab65 = HBUtil.getHBSession().createQuery(
/*  65 */         "from Ab65 a where a.aaz308=:aaz308");
/*  66 */     query_ab65.setLong("aaz308", aaz308.longValue());
/*  67 */     this.ab65Lst = query_ab65.list();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Object save() throws AppException {
/*     */     Long aaz308;
/*  74 */     HBSession sess = HBUtil.getHBSession();
/*  75 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/*  76 */     eventDto.setAaz002(this.orgInsureInfoDTO.getAaz002());
/*  77 */     eventDto.setAaz309("AB65");
/*     */     
/*     */     try {
/*  80 */       aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/*  81 */     } catch (Exception e) {
/*  82 */       throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!");
/*     */     } 
/*     */     
/*  85 */     this.orgInsureInfoDTO.setAaz308(aaz308);
/*  86 */     Ab65 ab65 = new Ab65();
/*  87 */     ab65.setAae140(this.orgInsureInfoDTO.getAae140());
/*  88 */     ab65.setAaz001(this.orgInsureInfoDTO.getAaz001());
/*  89 */     ab65.setAaz308(aaz308);
/*  90 */     ab65.setEac107("1");
/*  91 */     sess.save(ab65);
/*  92 */     return null;
/*     */   }
/*     */   public OrgInsureInfoDTO getOrgInsureInfoDTO() {
/*  95 */     return this.orgInsureInfoDTO;
/*     */   }
/*     */   public void setOrgInsureInfoDTO(OrgInsureInfoDTO orgInsureInfoDTO) {
/*  98 */     this.orgInsureInfoDTO = orgInsureInfoDTO;
/*     */   }
/*     */   public Long getAaz308() {
/* 101 */     return this.aaz308;
/*     */   }
/*     */   public void setAaz308(Long aaz308) {
/* 104 */     this.aaz308 = aaz308;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\archivesmgmt\archivesmaintenance\bs\OrgPayPauseEventBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
