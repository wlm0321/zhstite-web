/*     */ package WEB.com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ab02;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.OrgInsureInfoDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.entity.Ab32;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.entity.Ab34;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessEventDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.entity.Ab01;
/*     */ import com.insigma.siis.local.common.IEvent;
/*     */ import com.insigma.siis.local.util.CopyEventBean;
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
/*     */ 
/*     */ public class OrgInsureAlterEventBS
/*     */   implements IEvent
/*     */ {
/*     */   private OrgInsureInfoDTO orgInsureInfoDTO;
/*     */   private List<Ab34> ab34Lst;
/*     */   private List<Ab32> ab32Lst;
/*     */   private Long aaz308;
/*     */   
/*     */   public void audit() throws AppException {
/*  37 */     Ab02 ab02 = new Ab02();
/*  38 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/*  40 */     for (int i = 0; i < this.ab32Lst.size(); i++) {
/*  41 */       Ab32 ab32 = this.ab32Lst.get(i);
/*  42 */       if (ab32.getAae160().equalsIgnoreCase("331")) {
/*  43 */         Query query = sess.createQuery("from Ab02 a where a.aaz040=:aaz040");
/*  44 */         query.setLong("aaz040", ((Ab32)this.ab32Lst.get(0)).getAaz040().longValue());
/*  45 */         List<Ab02> ab02Lst = query.list();
/*  46 */         if (ab02Lst.size() <= 0) {
/*  47 */           throw new AppException("鍗曚綅鍙備繚鍏崇郴涓嶅瓨鍦?);
/*     */         }
/*  49 */         ab02 = ab02Lst.get(0);
/*  50 */         ab02.setAab051("3");
/*  51 */         sess.update(ab02Lst.get(0));
/*     */       } 
/*  53 */       if (ab32.getAae160().equalsIgnoreCase("332")) {
/*     */         
/*  55 */         for (int j = 0; j < this.ab34Lst.size(); j++) {
/*     */ 
/*     */           
/*     */           try {
/*  59 */             CopyEventBean.eventCopyToBasicFinally(ab02, ((Ab34)this.ab34Lst.get(j)).getAae122(), ((Ab34)this.ab34Lst.get(j)).getAae124());
/*  60 */           } catch (Exception e) {
/*  61 */             throw new AppException("浜嬩欢琛ㄤ繚瀛樺埌鍗曚綅琛ㄥ嚭閿?");
/*     */           } 
/*     */         } 
/*     */         
/*  65 */         Query query = sess.createQuery("from Ab02 a where a.aaz040=:aaz040");
/*  66 */         query.setLong("aaz040", ((Ab32)this.ab32Lst.get(0)).getAaz040().longValue());
/*  67 */         List<Ab02> ab02Lst = query.list();
/*  68 */         if (ab02Lst.size() <= 0) {
/*  69 */           throw new AppException("鍗曚綅鍙備繚鍏崇郴涓嶅瓨鍦?);
/*     */         }
/*  71 */         CopyEventBean.copy(ab02, ab02Lst.get(0));
/*  72 */         sess.update(ab02Lst.get(0));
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
/*     */   public void load(Long aaz308) throws AppException {
/*  84 */     Query query_ab32 = HBUtil.getHBSession().createQuery(
/*  85 */         "from Ab32 a where a.aaz308=:aaz308");
/*  86 */     query_ab32.setLong("aaz308", aaz308.longValue());
/*  87 */     this.ab32Lst = query_ab32.list();
/*  88 */     Query query = HBUtil.getHBSession().createQuery(
/*  89 */         "from Ab34 a where a.aaz308=:aaz308");
/*  90 */     query.setLong("aaz308", aaz308.longValue());
/*  91 */     this.ab34Lst = query.list();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object save() throws AppException {
/*     */     Long aaz308;
/* 101 */     List<Ab34> eventAb02Lst = null;
/* 102 */     HBSession sess = HBUtil.getHBSession();
/* 103 */     Query queryAb01 = sess
/* 104 */       .createQuery("from Ab01 a where a.eab001=:eab001");
/*     */     
/* 106 */     List<Ab01> ab01List = queryAb01.list();
/* 107 */     if (ab01List.size() <= 0) {
/* 108 */       throw new AppException("鍗曚綅涓嶅瓨鍦?);
/*     */     }
/* 110 */     Query queryAb02 = sess
/* 111 */       .createQuery("from Ab02 a where a.aaz001=:aaz001 and a.aab051=:aab051 and a.aae140=:aae140");
/* 112 */     queryAb02.setLong("aaz001", ((Ab01)ab01List.get(0)).getAaz001().longValue());
/* 113 */     queryAb02.setString("aab051", "1");
/* 114 */     queryAb02.setString("aae140", this.orgInsureInfoDTO.getAae140());
/* 115 */     List<Ab02> ab02List = queryAb02.list();
/* 116 */     if (ab02List.size() <= 0) {
/* 117 */       throw new AppException("璇ュ崟浣嶄粠鏈弬淇濊繃");
/*     */     }
/*     */ 
/*     */     
/* 121 */     Ab02 ab02 = ab02List.get(0);
/* 122 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/* 123 */     eventDto.setAaz002(this.orgInsureInfoDTO.getAaz002());
/* 124 */     eventDto.setAaz309("AB32");
/*     */ 
/*     */     
/*     */     try {
/* 128 */       aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/* 129 */     } catch (Exception e) {
/* 130 */       throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!");
/*     */     } 
/*     */     
/* 133 */     this.orgInsureInfoDTO.setAaz308(aaz308);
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
/* 165 */     return null;
/*     */   }
/*     */   
/*     */   public List<Ab34> getAb34Lst() {
/* 169 */     return this.ab34Lst;
/*     */   }
/*     */   
/*     */   public void setAb34Lst(List<Ab34> ab34Lst) {
/* 173 */     this.ab34Lst = ab34Lst;
/*     */   }
/*     */   
/*     */   public Long getAaz308() {
/* 177 */     return this.aaz308;
/*     */   }
/*     */   
/*     */   public void setAaz308(Long aaz308) {
/* 181 */     this.aaz308 = aaz308;
/*     */   }
/*     */   
/*     */   public OrgInsureInfoDTO getOrgInsureInfoDTO() {
/* 185 */     return this.orgInsureInfoDTO;
/*     */   }
/*     */   
/*     */   public void setOrgInsureInfoDTO(OrgInsureInfoDTO dto) {
/* 189 */     this.orgInsureInfoDTO = dto;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\archivesmgmt\archivesmaintenance\bs\OrgInsureAlterEventBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
