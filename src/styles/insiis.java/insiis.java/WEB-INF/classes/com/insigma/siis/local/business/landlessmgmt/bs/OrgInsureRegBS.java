/*     */ package WEB.com.insigma.siis.local.business.landlessmgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ab02;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ab03;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ae17;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ae53;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessEventDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.entity.Ab01;
/*     */ import com.insigma.siis.local.business.common.entity.Ae10;
/*     */ import com.insigma.siis.local.business.landlessmgmt.bs.OrgInfoDTO;
/*     */ import com.insigma.siis.local.common.IEvent;
/*     */ import com.insigma.siis.local.util.CopyEventBean;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ 
/*     */ public class OrgInsureRegBS
/*     */   implements IEvent
/*     */ {
/*     */   private OrgInfoDTO orgDto;
/*     */   private List<Ae53> ae53Lst;
/*     */   
/*     */   public Object save() throws AppException {
/*     */     Long aaz308;
/*     */     List<Ae53> eventLst;
/*  31 */     HBSession sess = HBUtil.getHBSession();
/*  32 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/*  33 */     eventDto.setAaz002(this.orgDto.getAaz002());
/*  34 */     eventDto.setAaz309("AE17");
/*     */ 
/*     */     
/*     */     try {
/*  38 */       aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/*  39 */     } catch (Exception e) {
/*  40 */       throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */     } 
/*  42 */     this.orgDto.setAaz308(aaz308);
/*     */     
/*     */     try {
/*  45 */       eventLst = CopyEventBean.basicCopyToEvent(this.orgDto, this.orgDto.getAaz308(), "SQ_LOGINID", this.orgDto.getAaz001().toString());
/*  46 */     } catch (Exception e) {
/*  47 */       throw new AppException("妯悜鍊兼斁鍏ヤ簨浠剁旱琛ㄥ嚭閿?", e);
/*     */     } 
/*     */     
/*  50 */     Ae17 ae17 = new Ae17();
/*  51 */     ae17.setAaz308(aaz308);
/*  52 */     ae17.setEaf001("1");
/*  53 */     HBUtil.getHBSession().save(ae17);
/*  54 */     for (int k = 0; k < eventLst.size(); k++) {
/*  55 */       Ae53 ae53 = eventLst.get(k);
/*  56 */       sess.save(ae53);
/*     */     } 
/*  58 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void load(Long aaz308) throws AppException {
/*  68 */     Query query_ae53 = HBUtil.getHBSession().createQuery(
/*  69 */         "from Ae53 a where a.aaz308=:aaz308");
/*  70 */     query_ae53.setLong("aaz308", aaz308.longValue());
/*  71 */     this.ae53Lst = query_ae53.list();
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
/*     */   public void audit() throws AppException {
/*  83 */     Ab01 ab01 = new Ab01();
/*  84 */     Ae10 ae10 = new Ae10();
/*     */     
/*  86 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/*  88 */     for (int i = 0; i < this.ae53Lst.size(); i++) {
/*  89 */       CopyEventBean.eventCopyToBasicFinally(ab01, ((Ae53)this.ae53Lst.get(i)).getAaz312(), ((Ae53)this.ae53Lst.get(i)).getAaz313());
/*  90 */       CopyEventBean.eventCopyToBasicFinally(ae10, ((Ae53)this.ae53Lst.get(i)).getAaz312(), ((Ae53)this.ae53Lst.get(i)).getAaz313());
/*     */     } 
/*  92 */     sess.save(ab01);
/*  93 */     sess.save(ae10);
/*     */     
/*  95 */     for (int j = 0; j < this.ae53Lst.size(); j++) {
/*  96 */       if (((Ae53)this.ae53Lst.get(j)).getAaz312().equalsIgnoreCase("EAB009")) {
/*  97 */         Ab03 ab03 = new Ab03();
/*  98 */         ab03.setAaz001(ab01.getAaz001());
/*  99 */         ab03.setAaz312("EAB009");
/* 100 */         ab03.setAaz313(((Ae53)this.ae53Lst.get(j)).getAaz313());
/* 101 */         ab03.setEab017(Long.valueOf(HBUtil.getSequence("SQ_EAB017")));
/* 102 */         sess.save(ab03);
/*     */       } 
/* 104 */       if (((Ae53)this.ae53Lst.get(j)).getAaz312().equalsIgnoreCase("EAZ100")) {
/* 105 */         Ab03 ab03 = new Ab03();
/* 106 */         ab03.setAaz001(ab01.getAaz001());
/* 107 */         ab03.setAaz312("EAZ100");
/* 108 */         ab03.setAaz313(((Ae53)this.ae53Lst.get(j)).getAaz313());
/* 109 */         ab03.setEab017(Long.valueOf(HBUtil.getSequence("SQ_EAB017")));
/* 110 */         sess.save(ab03);
/*     */       } 
/*     */     } 
/*     */     
/* 114 */     Ab02 ab02 = new Ab02();
/* 115 */     ab02.setAaz001(ab01.getAaz001());
/* 116 */     ab02.setAae140("13");
/* 117 */     ab02.setAab033("3");
/* 118 */     ab02.setAab050(DateUtil.sysDateToNum());
/*     */     
/* 120 */     ab02.setAab051("1");
/* 121 */     ab02.setAaz289(Long.valueOf(1302L));
/* 122 */     ab02.setAaz040(Long.valueOf(HBUtil.getSequence("SQ_AAZ040")));
/* 123 */     sess.save(ab02);
/*     */   }
/*     */   public OrgInfoDTO getOrgDto() {
/* 126 */     return this.orgDto;
/*     */   }
/*     */   
/*     */   public void setOrgDto(OrgInfoDTO orgDto) {
/* 130 */     this.orgDto = orgDto;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\landlessmgmt\bs\OrgInsureRegBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
