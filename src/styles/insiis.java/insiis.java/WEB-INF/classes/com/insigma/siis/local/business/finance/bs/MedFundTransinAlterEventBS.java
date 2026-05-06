/*     */ package WEB.com.insigma.siis.local.business.finance.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessEventDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.finance.bs.FundTransinAlterDTO;
/*     */ import com.insigma.siis.local.business.finance.entity.Ad54;
/*     */ import com.insigma.siis.local.business.finance.entity.Ad55;
/*     */ import com.insigma.siis.local.business.finance.entity.Ad61;
/*     */ import com.insigma.siis.local.business.finance.entity.Ad62;
/*     */ import com.insigma.siis.local.common.IEvent;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ public class MedFundTransinAlterEventBS
/*     */   implements IEvent {
/*     */   private FundTransinAlterDTO fundTransinInfoDto;
/*     */   private Long aaz308;
/*     */   private List<FundTransinAlterDTO> fundTransInfoList;
/*     */   private Ad61 ad61;
/*     */   private List<Ad62> ad62List;
/*     */   
/*     */   public Object save() throws AppException {
/*  27 */     HBSession session = HBUtil.getHBSession();
/*  28 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/*  29 */     eventDto.setAaz002(this.fundTransinInfoDto.getAaz002());
/*  30 */     eventDto.setAaz309("AD61");
/*     */     try {
/*  32 */       this.aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/*  33 */     } catch (Exception e) {
/*  34 */       throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!!");
/*     */     } 
/*  36 */     Ad61 ad61 = new Ad61();
/*  37 */     ad61.setAaa121("D10031");
/*  38 */     ad61.setAae013(this.fundTransinInfoDto.getAaz308());
/*  39 */     CopyIgnoreProperty.copy(this.fundTransinInfoDto, ad61);
/*  40 */     ad61.setAaz308(this.aaz308);
/*  41 */     session.save(ad61);
/*  42 */     for (int i = 0; i < this.fundTransInfoList.size(); i++) {
/*  43 */       Ad62 ad62 = new Ad62();
/*  44 */       CopyIgnoreProperty.copy(this.fundTransInfoList.get(i), ad62);
/*  45 */       ad62.setEad137(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_EAD137"))));
/*  46 */       ad62.setAae013(((FundTransinAlterDTO)this.fundTransInfoList.get(i)).getEad137());
/*  47 */       session.save(ad62);
/*     */     } 
/*     */     
/*  50 */     return null;
/*     */   }
/*     */   
/*     */   public void audit() throws AppException {
/*  54 */     HBSession session = HBUtil.getHBSession();
/*  55 */     Query ad54Query = session.createQuery("from Ad54 a where a.aaz308=:aaz308");
/*  56 */     ad54Query.setLong("aaz308", this.ad61.getAae013().longValue());
/*  57 */     List<Ad54> ad54List = ad54Query.list();
/*  58 */     Ad54 ad54 = new Ad54();
/*  59 */     if (ad54List.size() > 0) {
/*  60 */       ad54 = ad54List.get(0);
/*  61 */       ad54.setEad041(this.ad61.getEad041());
/*  62 */       session.update(ad54);
/*     */     } 
/*  64 */     for (int i = 0; i < this.ad62List.size(); i++) {
/*  65 */       if (((Ad62)this.ad62List.get(i)).getAae013() != null && ((Ad62)this.ad62List.get(i)).getAae013().longValue() == 0L) {
/*  66 */         Ad55 ad55add = new Ad55();
/*  67 */         ad55add.setEad137(Long.valueOf(HBUtil.getSequence("SQ_EAD137")));
/*  68 */         ad55add.setAaz308(((Ad62)this.ad62List.get(i)).getAaz308());
/*  69 */         ad55add.setAaa157(((Ad62)this.ad62List.get(i)).getAaa157());
/*  70 */         ad55add.setAac003(((Ad62)this.ad62List.get(i)).getAac003());
/*  71 */         ad55add.setAae135(((Ad62)this.ad62List.get(i)).getAae135());
/*  72 */         ad55add.setEad041(Double.valueOf(((Ad62)this.ad62List.get(i)).getEad041()));
/*  73 */         ad55add.setEad164("0");
/*  74 */         HBUtil.getHBSession().save(ad55add);
/*     */       }
/*  76 */       else if (((Ad62)this.ad62List.get(i)).getAae013() != null) {
/*  77 */         Query ad55_Query = session.createQuery("from Ad55 a where a.ead137=:ead137");
/*  78 */         ad55_Query.setLong("ead137", ((Ad62)this.ad62List.get(i)).getAae013().longValue());
/*  79 */         List<Ad55> ad55List = ad55_Query.list();
/*  80 */         if (ad55List.size() > 0) {
/*  81 */           Ad55 ad55update = new Ad55();
/*  82 */           ad55update = ad55List.get(0);
/*  83 */           ad55update.setAaa157(((Ad62)this.ad62List.get(i)).getAaa157());
/*  84 */           ad55update.setAac003(((Ad62)this.ad62List.get(i)).getAac003());
/*  85 */           ad55update.setAae135(((Ad62)this.ad62List.get(i)).getAae135());
/*  86 */           ad55update.setEad041(Double.valueOf(((Ad62)this.ad62List.get(i)).getEad041()));
/*  87 */           ad55update.setEad164(((Ad62)this.ad62List.get(i)).getEad164());
/*  88 */           session.update(ad55update);
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void load(Long aaz308) throws AppException {
/*  97 */     HBSession session = HBUtil.getHBSession();
/*  98 */     Query ad61_Query = session.createQuery("from Ad61 a where a.aaz308=:aaz308");
/*  99 */     ad61_Query.setLong("aaz308", aaz308.longValue());
/* 100 */     List<Ad61> ad61List = ad61_Query.list();
/* 101 */     this.ad61 = ad61List.get(0);
/* 102 */     Query ad62_Query = session.createQuery("from Ad62 a where a.aaz308=:aaz308");
/* 103 */     ad62_Query.setLong("aaz308", this.ad61.getAae013().longValue());
/* 104 */     this.ad62List = ad62_Query.list();
/*     */   }
/*     */   public FundTransinAlterDTO getFundTransinInfoDto() {
/* 107 */     return this.fundTransinInfoDto;
/*     */   }
/*     */   public void setFundTransinInfoDto(FundTransinAlterDTO fundTransinInfoDto) {
/* 110 */     this.fundTransinInfoDto = fundTransinInfoDto;
/*     */   }
/*     */   public Long getAaz308() {
/* 113 */     return this.aaz308;
/*     */   }
/*     */   public void setAaz308(Long aaz308) {
/* 116 */     this.aaz308 = aaz308;
/*     */   }
/*     */   
/*     */   public List<FundTransinAlterDTO> getFundTransInfoList() {
/* 120 */     return this.fundTransInfoList;
/*     */   }
/*     */   public void setFundTransInfoList(List<FundTransinAlterDTO> fundTransInfoList) {
/* 123 */     this.fundTransInfoList = fundTransInfoList;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\finance\bs\MedFundTransinAlterEventBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
