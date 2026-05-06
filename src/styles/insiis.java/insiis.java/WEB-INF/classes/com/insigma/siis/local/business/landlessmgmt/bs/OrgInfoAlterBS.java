/*     */ package WEB.com.insigma.siis.local.business.landlessmgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.entity.Ae18;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.entity.Ae19;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessEventDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.entity.Ae10;
/*     */ import com.insigma.siis.local.business.landlessmgmt.bs.OrgInfoDTO;
/*     */ import com.insigma.siis.local.common.IEvent;
/*     */ import com.insigma.siis.local.util.CopyEventBean;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ 
/*     */ public class OrgInfoAlterBS
/*     */   implements IEvent
/*     */ {
/*     */   private OrgInfoDTO orgDto;
/*     */   private List<Ae19> ae19Lst;
/*     */   private Long aaz308;
/*     */   
/*     */   public List<Ae19> getAe19Lst() {
/*  28 */     return this.ae19Lst;
/*     */   }
/*     */   public void setAe19Lst(List<Ae19> ae19Lst) {
/*  31 */     this.ae19Lst = ae19Lst;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Object save() throws AppException {
/*     */     Long aaz308;
/*  38 */     HBSession sess = HBUtil.getHBSession();
/*  39 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/*  40 */     eventDto.setAaz002(this.orgDto.getAaz002());
/*  41 */     eventDto.setAaz309("AE18");
/*     */     
/*     */     try {
/*  44 */       aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/*  45 */     } catch (Exception e) {
/*  46 */       throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!");
/*     */     } 
/*  48 */     Query ae10Query = sess.createQuery("from Ae10 a where a.aaz001=" + this.orgDto.getAaz001());
/*  49 */     List<Ae10> ae10List = ae10Query.list();
/*  50 */     if (ae10List.size() <= 0) {
/*  51 */       throw new AppException("璇ュ崟浣嶆棤鑱旂郴浜轰俊鎭?);
/*     */     }
/*  53 */     Ae10 ae10 = ae10List.get(0);
/*  54 */     Ae19 ae19 = new Ae19();
/*  55 */     List<Ae19> ae10Lst = new ArrayList<Ae19>();
/*  56 */     if (this.orgDto.getAae004() != null && 
/*  57 */       !this.orgDto.getAae004().equalsIgnoreCase(ae10.getAae004())) {
/*  58 */       ae19 = new Ae19();
/*  59 */       ae19.setAaz308(aaz308);
/*  60 */       ae19.setAae121("鑱旂郴浜?);
/*  61 */       ae19.setAae122("AAE004");
/*  62 */       ae19.setAae123(ae10.getAae004());
/*  63 */       ae19.setAae124(this.orgDto.getAae004());
/*  64 */       ae19.setAaz019(Long.valueOf(HBUtil.getSequence("SQ_AAZ019")));
/*  65 */       ae19.setEae001("AE10");
/*  66 */       ae10Lst.add(ae19);
/*     */     } 
/*  68 */     if (this.orgDto.getAae005() != null && 
/*  69 */       !this.orgDto.getAae005().equalsIgnoreCase(ae10.getAae005())) {
/*  70 */       ae19 = new Ae19();
/*  71 */       ae19.setAaz308(aaz308);
/*  72 */       ae19.setAae121("鑱旂郴鏂瑰紡");
/*  73 */       ae19.setAae122("AAE005");
/*  74 */       ae19.setAae123(ae10.getAae005());
/*  75 */       ae19.setAae124(this.orgDto.getAae005());
/*  76 */       ae19.setAaz019(Long.valueOf(HBUtil.getSequence("SQ_AAZ019")));
/*  77 */       ae19.setEae001("AE10");
/*  78 */       ae10Lst.add(ae19);
/*     */     } 
/*  80 */     if (ae10Lst.size() > 0) {
/*  81 */       for (int i = 0; i < ae10Lst.size(); i++) {
/*  82 */         Ae19 ae19new = new Ae19();
/*  83 */         ae19new = ae10Lst.get(i);
/*  84 */         sess.save(ae19new);
/*     */       } 
/*     */       
/*  87 */       Ae18 ae18 = new Ae18();
/*  88 */       ae18.setAaz308(aaz308);
/*  89 */       ae18.setAaa058("2");
/*  90 */       ae18.setAaz001(this.orgDto.getAaz001());
/*  91 */       ae18.setAae035(DateUtil.sysDateToNum());
/*  92 */       sess.save(ae18);
/*     */     } 
/*     */     
/*  95 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void load(Long aaz308) throws AppException {
/* 102 */     Query query = HBUtil.getHBSession().createQuery(
/* 103 */         "from Ae19 a where a.aaz308=:aaz308");
/* 104 */     query.setLong("aaz308", aaz308.longValue());
/* 105 */     this.ae19Lst = query.list();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit() throws AppException {
/* 112 */     Ae10 ae10 = new Ae10();
/* 113 */     HBSession sess = HBUtil.getHBSession();
/* 114 */     for (int i = 0; i < this.ae19Lst.size(); i++) {
/* 115 */       CopyEventBean.eventCopyToBasicFinally(ae10, (
/* 116 */           (Ae19)this.ae19Lst.get(i)).getAae122(), (
/* 117 */           (Ae19)this.ae19Lst.get(i)).getAae124());
/*     */     }
/* 119 */     Query query = sess.createQuery("from Ae18 a where a.aaz308=:aaz308");
/* 120 */     query.setLong("aaz308", getAaz308().longValue());
/* 121 */     List<?> ae18Lst = query.list();
/* 122 */     List<Ae10> ae10Lst = null;
/* 123 */     if (ae18Lst.size() > 0) {
/* 124 */       Query query_ae10 = sess
/* 125 */         .createQuery("from Ae10 a where a.aaz001=:aaz001");
/* 126 */       query_ae10.setLong("aaz001", ((Ae18)ae18Lst.get(0)).getAaz001().longValue());
/* 127 */       ae10Lst = query_ae10.list();
/*     */     } 
/* 129 */     CopyEventBean.copy(ae10, ae10Lst.get(0));
/* 130 */     sess.update(ae10Lst.get(0));
/*     */   }
/*     */   
/*     */   public OrgInfoDTO getOrgDto() {
/* 134 */     return this.orgDto;
/*     */   }
/*     */   public void setOrgDto(OrgInfoDTO orgDto) {
/* 137 */     this.orgDto = orgDto;
/*     */   }
/*     */   public Long getAaz308() {
/* 140 */     return this.aaz308;
/*     */   }
/*     */   public void setAaz308(Long aaz308) {
/* 143 */     this.aaz308 = aaz308;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\landlessmgmt\bs\OrgInfoAlterBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
