/*     */ package WEB.com.insigma.siis.local.business.landtransmgmt.bs;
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
/*     */ import com.insigma.siis.local.business.landtransmgmt.bs.LandtransOrgInfoDTO;
/*     */ import com.insigma.siis.local.common.IEvent;
/*     */ import com.insigma.siis.local.util.CopyEventBean;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class LandtransOrgInsureRegBS
/*     */   implements IEvent
/*     */ {
/*     */   private LandtransOrgInfoDTO orgDto;
/*     */   private List<Ae53> ae53Lst;
/*     */   
/*     */   public Object save() throws AppException {
/*     */     Long aaz308;
/*     */     List<Ae53> eventLst;
/*  32 */     HBSession sess = HBUtil.getHBSession();
/*  33 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/*  34 */     eventDto.setAaz002(this.orgDto.getAaz002());
/*  35 */     eventDto.setAaz309("AE17");
/*     */ 
/*     */     
/*     */     try {
/*  39 */       aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/*  40 */     } catch (Exception e) {
/*  41 */       throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */     } 
/*  43 */     this.orgDto.setAaz308(aaz308);
/*     */     
/*     */     try {
/*  46 */       eventLst = CopyEventBean.basicCopyToEvent(this.orgDto, 
/*  47 */           this.orgDto.getAaz308(), "SQ_LOGINID", this.orgDto.getAaz001().toString());
/*  48 */     } catch (Exception e) {
/*  49 */       throw new AppException("妯悜鍊兼斁鍏ヤ簨浠剁旱琛ㄥ嚭閿?", e);
/*     */     } 
/*     */     
/*  52 */     Ae17 ae17 = new Ae17();
/*  53 */     ae17.setAaz308(aaz308);
/*  54 */     ae17.setEaf001("1");
/*  55 */     HBUtil.getHBSession().save(ae17);
/*  56 */     for (int k = 0; k < eventLst.size(); k++) {
/*  57 */       Ae53 ae53 = eventLst.get(k);
/*  58 */       sess.save(ae53);
/*     */     } 
/*  60 */     return null;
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
/*  72 */     Query query_ae53 = HBUtil.getHBSession().createQuery(
/*  73 */         "from Ae53 a where a.aaz308=:aaz308");
/*  74 */     query_ae53.setLong("aaz308", aaz308.longValue());
/*  75 */     this.ae53Lst = query_ae53.list();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit() throws AppException {
/*  86 */     Ab01 ab01 = new Ab01();
/*  87 */     Ae10 ae10 = new Ae10();
/*     */     
/*  89 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/*  91 */     for (int i = 0; i < this.ae53Lst.size(); i++) {
/*  92 */       CopyEventBean.eventCopyToBasicFinally(ab01, (
/*  93 */           (Ae53)this.ae53Lst.get(i)).getAaz312(), ((Ae53)this.ae53Lst.get(i)).getAaz313());
/*  94 */       CopyEventBean.eventCopyToBasicFinally(ae10, (
/*  95 */           (Ae53)this.ae53Lst.get(i)).getAaz312(), ((Ae53)this.ae53Lst.get(i)).getAaz313());
/*     */     } 
/*  97 */     sess.save(ab01);
/*  98 */     sess.save(ae10);
/*     */     
/* 100 */     for (int j = 0; j < this.ae53Lst.size(); j++) {
/* 101 */       if (((Ae53)this.ae53Lst.get(j)).getAaz312().equalsIgnoreCase("EAB009")) {
/* 102 */         Ab03 ab03 = new Ab03();
/* 103 */         ab03.setAaz001(ab01.getAaz001());
/* 104 */         ab03.setAaz312("EAB009");
/* 105 */         ab03.setAaz313(((Ae53)this.ae53Lst.get(j)).getAaz313());
/* 106 */         ab03.setEab017(Long.valueOf(HBUtil.getSequence("SQ_EAB017")));
/* 107 */         sess.save(ab03);
/*     */       } 
/* 109 */       if (((Ae53)this.ae53Lst.get(j)).getAaz312().equalsIgnoreCase("EAZ114")) {
/* 110 */         Ab03 ab03 = new Ab03();
/* 111 */         ab03.setAaz001(ab01.getAaz001());
/* 112 */         ab03.setAaz312("EAZ114");
/* 113 */         ab03.setAaz313(((Ae53)this.ae53Lst.get(j)).getAaz313());
/* 114 */         ab03.setEab017(Long.valueOf(HBUtil.getSequence("SQ_EAB017")));
/* 115 */         sess.save(ab03);
/*     */       } 
/*     */     } 
/*     */     
/* 119 */     Ab02 ab02 = new Ab02();
/* 120 */     ab02.setAaz001(ab01.getAaz001());
/* 121 */     ab02.setAae140("13");
/* 122 */     ab02.setAab033("3");
/* 123 */     ab02.setAab050(DateUtil.sysDateToNum());
/*     */     
/* 125 */     ab02.setAab051("1");
/* 126 */     ab02.setAaz289(Long.valueOf(1501L));
/* 127 */     ab02.setAaz040(Long.valueOf(HBUtil.getSequence("SQ_AAZ040")));
/* 128 */     sess.save(ab02);
/*     */   }
/*     */   
/*     */   public LandtransOrgInfoDTO getOrgDto() {
/* 132 */     return this.orgDto;
/*     */   }
/*     */   
/*     */   public void setOrgDto(LandtransOrgInfoDTO orgDto) {
/* 136 */     this.orgDto = orgDto;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\landtransmgmt\bs\LandtransOrgInsureRegBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
