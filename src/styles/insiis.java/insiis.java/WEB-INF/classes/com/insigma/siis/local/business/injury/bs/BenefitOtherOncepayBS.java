/*     */ package WEB.com.insigma.siis.local.business.injury.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac02;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac72;
/*     */ import com.insigma.siis.local.business.common.entity.Ab01;
/*     */ import com.insigma.siis.local.business.injury.bs.BenefitOtherOncePayDTO;
/*     */ import com.insigma.siis.local.business.injury.bs.BenefitOtherOncePayItemDTO;
/*     */ import com.insigma.siis.local.business.injury.bs.BenefitOtherOncePaySaveDTO;
/*     */ import com.insigma.siis.local.business.injury.entity.Lc31;
/*     */ import com.insigma.siis.local.business.oldage.entity.Ic06;
/*     */ import com.insigma.siis.local.common.IEvent;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class BenefitOtherOncepayBS
/*     */   extends BSSupport
/*     */   implements IEvent
/*     */ {
/*     */   private BenefitOtherOncePaySaveDTO saveDTO;
/*     */   private BenefitOtherOncePayItemDTO item;
/*     */   
/*     */   public BenefitOtherOncePaySaveDTO getSaveDTO() {
/*  31 */     return this.saveDTO;
/*     */   }
/*     */   
/*     */   public void setSaveDTO(BenefitOtherOncePaySaveDTO saveDTO) {
/*  35 */     this.saveDTO = saveDTO;
/*     */   }
/*     */   
/*     */   public BenefitOtherOncePayItemDTO getItem() {
/*  39 */     return this.item;
/*     */   }
/*     */   
/*     */   public void setItem(BenefitOtherOncePayItemDTO item) {
/*  43 */     this.item = item;
/*     */   }
/*     */   
/*     */   public BenefitOtherOncePayDTO loadBasicMessage(Long aac001) throws AppException {
/*  47 */     BenefitOtherOncePayDTO dto = new BenefitOtherOncePayDTO();
/*  48 */     HBSession session = HBUtil.getHBSession();
/*     */     
/*  50 */     dto.setEae003("30");
/*  51 */     String hql = "from Lc31 a where a.aac001=:aac001 order by aaz308 desc";
/*  52 */     Query query = session.createQuery(hql);
/*  53 */     query.setLong("aac001", aac001.longValue());
/*  54 */     Lc31 lc31 = query.list().get(0);
/*     */     
/*  56 */     if (lc31 == null) {
/*  57 */       throw new AppException("璇ヤ汉鍛樺湪宸ヤ激璁ゅ畾淇℃伅鏈壘鍒帮紒");
/*     */     }
/*     */     
/*  60 */     dto.setAaz001(lc31.getAaz001());
/*  61 */     hql = "from Ac20 a where a.aac001=:aac001 and a.aaz001=:aaz001 order by aaz308 desc";
/*  62 */     query = session.createQuery(hql);
/*  63 */     query.setLong("aac001", aac001.longValue());
/*  64 */     query.setLong("aaz001", lc31.getAaz001().longValue());
/*     */     
/*  66 */     if (query.list().size() > 0) {
/*  67 */       Ac20 Ac20 = query.list().get(0);
/*  68 */       dto.setAaz159(Ac20.getAaz159());
/*     */     } else {
/*  70 */       hql = "from Ac02 a where a.aac001=:aac001 order by aaz308 desc";
/*  71 */       query = session.createQuery(hql);
/*  72 */       query.setLong("aac001", aac001.longValue());
/*  73 */       Ac02 ac02 = query.list().get(0);
/*  74 */       dto.setAaz159(ac02.getAaz159());
/*     */     } 
/*     */     
/*  77 */     Ab01 ab01 = (Ab01)session.load(Ab01.class, dto.getAaz001());
/*  78 */     dto.setAab001(ab01.getAab001());
/*     */ 
/*     */     
/*  81 */     return dto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit() throws AppException {}
/*     */ 
/*     */ 
/*     */   
/*     */   public void load(Long aaz308) throws AppException {}
/*     */ 
/*     */ 
/*     */   
/*     */   public Object save() throws AppException {
/*  96 */     HBSession sess = HBUtil.getHBSession();
/*  97 */     Ic06 ic06 = new Ic06();
/*  98 */     CopyIgnoreProperty.copy(this.saveDTO, ic06);
/*  99 */     sess.save(ic06);
/*     */     
/* 101 */     Ac72 ac72 = new Ac72();
/* 102 */     BeanUtil.propertyCopy(this.item, ac72);
/* 103 */     sess.save(ac72);
/*     */     
/* 105 */     sess.flush();
/* 106 */     return null;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\injury\bs\BenefitOtherOncepayBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
