/*     */ package WEB.com.insigma.siis.local.business.finance.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.business.finance.bs.FundTransInRegEventBS;
/*     */ import com.insigma.siis.local.business.finance.bs.FundTransinAlterDTO;
/*     */ import com.insigma.siis.local.business.finance.entity.Ad54;
/*     */ import com.insigma.siis.local.business.finance.entity.Ad55;
/*     */ import com.insigma.siis.local.business.finance.entity.Ad61;
/*     */ import com.insigma.siis.local.business.finance.entity.Ad62;
/*     */ import com.insigma.siis.local.business.finance.entity.Ad91;
/*     */ import com.insigma.siis.local.common.IEvent;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ public class MedFundTransInRegEventBS
/*     */   implements IEvent
/*     */ {
/*     */   private FundTransinAlterDTO fundTransinInfoDto;
/*     */   private Long aaz308;
/*     */   private List<FundTransinAlterDTO> fundTransInfoList;
/*     */   private Ad61 ad61;
/*     */   private List<Ad62> ad62List;
/*     */   
/*     */   public Object save() throws AppException {
/*  29 */     HBSession session = HBUtil.getHBSession();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  38 */     Ad61 ad61 = new Ad61();
/*  39 */     ad61.setAaa121("D10031");
/*  40 */     ad61.setAae013(Long.valueOf(0L));
/*  41 */     CopyIgnoreProperty.copy(this.fundTransinInfoDto, ad61);
/*  42 */     ad61.setAaz308(this.aaz308);
/*  43 */     session.save(ad61);
/*  44 */     for (int i = 0; i < this.fundTransInfoList.size(); i++) {
/*  45 */       Ad62 ad62 = new Ad62();
/*  46 */       CopyIgnoreProperty.copy(this.fundTransInfoList.get(i), ad62);
/*  47 */       ad62.setEad137(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_EAD137"))));
/*  48 */       ad62.setAaz308(this.aaz308);
/*  49 */       ad62.setEad164("0");
/*  50 */       session.save(ad62);
/*     */     } 
/*     */     
/*  53 */     return null;
/*     */   }
/*     */   
/*     */   public void audit() throws AppException {
/*  57 */     HBSession session = HBUtil.getHBSession();
/*  58 */     Ad54 ad54 = new Ad54();
/*  59 */     CopyIgnoreProperty.copy(this.ad61, ad54);
/*  60 */     session.save(ad54);
/*  61 */     for (int i = 0; i < this.ad62List.size(); i++) {
/*  62 */       Ad55 ad55add = new Ad55();
/*  63 */       CopyIgnoreProperty.copy(this.ad62List.get(i), ad55add);
/*  64 */       HBUtil.getHBSession().save(ad55add);
/*  65 */       Query ac01query = session.createQuery("from Ac01 a where a.aae135='" + ((Ad62)this.ad62List.get(i)).getAae135() + "'");
/*  66 */       List<Ac01> ac01list = ac01query.list();
/*  67 */       if (ac01list.size() > 0) {
/*  68 */         Query ad91query = session.createQuery("from Ad91 a where a.aac001=" + ((Ac01)ac01list.get(0)).getAac001() + " and a.ead164='0' and a.aae140='20' and a.aaz308 =( select max(b.aaz308) from Ad91 b where b.aac001=" + ((Ac01)ac01list.get(0)).getAac001() + ")");
/*  69 */         List<Ad91> ad91list = ad91query.list();
/*  70 */         if (ad91list.size() > 0) {
/*  71 */           Ad91 ad91 = new Ad91();
/*  72 */           ad91 = ad91list.get(0);
/*  73 */           ad91.setEad164("1");
/*  74 */           session.update(ad91);
/*     */         } 
/*     */       } 
/*     */     } 
/*  78 */     FundTransInRegEventBS fbs = new FundTransInRegEventBS();
/*  79 */     fbs.audit(this.ad61.getAaz308().longValue());
/*     */   }
/*     */   
/*     */   public void load(Long aaz308) throws AppException {
/*  83 */     HBSession session = HBUtil.getHBSession();
/*  84 */     Query ad61_Query = session.createQuery("from Ad61 a where a.aaz308=:aaz308");
/*  85 */     ad61_Query.setLong("aaz308", aaz308.longValue());
/*  86 */     List<Ad61> ad61List = ad61_Query.list();
/*  87 */     this.ad61 = ad61List.get(0);
/*  88 */     Query ad62_Query = session.createQuery("from Ad62 a where a.aaz308=:aaz308");
/*  89 */     ad62_Query.setLong("aaz308", aaz308.longValue());
/*  90 */     this.ad62List = ad62_Query.list();
/*     */   }
/*     */   public FundTransinAlterDTO getFundTransinInfoDto() {
/*  93 */     return this.fundTransinInfoDto;
/*     */   }
/*     */   public void setFundTransinInfoDto(FundTransinAlterDTO fundTransinInfoDto) {
/*  96 */     this.fundTransinInfoDto = fundTransinInfoDto;
/*     */   }
/*     */   public Long getAaz308() {
/*  99 */     return this.aaz308;
/*     */   }
/*     */   public void setAaz308(Long aaz308) {
/* 102 */     this.aaz308 = aaz308;
/*     */   }
/*     */   
/*     */   public List<FundTransinAlterDTO> getFundTransInfoList() {
/* 106 */     return this.fundTransInfoList;
/*     */   }
/*     */   public void setFundTransInfoList(List<FundTransinAlterDTO> fundTransInfoList) {
/* 109 */     this.fundTransInfoList = fundTransInfoList;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\finance\bs\MedFundTransInRegEventBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
