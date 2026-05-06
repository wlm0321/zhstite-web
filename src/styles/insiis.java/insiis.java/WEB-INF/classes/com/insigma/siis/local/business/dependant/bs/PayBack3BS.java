/*     */ package WEB.com.insigma.siis.local.business.dependant.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitConfirmItemDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac60;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac72;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac73;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac73Id;
/*     */ import com.insigma.siis.local.business.dependant.entity.Ac80;
/*     */ import com.insigma.siis.local.business.oldage.bs.BenefitOtherOncePayItemDTO;
/*     */ import com.insigma.siis.local.business.oldage.entity.Ic06;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.bs.BackInputSaveDTO;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.bs.BenefitChangedDTO;
/*     */ import com.insigma.siis.local.common.IEvent;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class PayBack3BS
/*     */   extends BSSupport
/*     */   implements IEvent
/*     */ {
/*     */   private BackInputSaveDTO saveDTO;
/*     */   private List<BenefitConfirmItemDTO> ac73ItemLst;
/*     */   private BenefitOtherOncePayItemDTO item;
/*     */   
/*     */   public BenefitOtherOncePayItemDTO getItem() {
/*  35 */     return this.item;
/*     */   }
/*     */   
/*     */   public void setItem(BenefitOtherOncePayItemDTO item) {
/*  39 */     this.item = item;
/*     */   }
/*     */   
/*     */   public BackInputSaveDTO getSaveDTO() {
/*  43 */     return this.saveDTO;
/*     */   }
/*     */   
/*     */   public void setSaveDTO(BackInputSaveDTO saveDTO) {
/*  47 */     this.saveDTO = saveDTO;
/*     */   }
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
/*  61 */     HBSession sess = HBUtil.getHBSession();
/*  62 */     Ic06 ic06 = new Ic06();
/*  63 */     CopyIgnoreProperty.copy(this.saveDTO, ic06);
/*  64 */     sess.save(ic06);
/*     */     
/*  66 */     Ac72 ac72 = new Ac72();
/*  67 */     BeanUtil.propertyCopy(this.item, ac72);
/*  68 */     sess.save(ac72);
/*     */ 
/*     */     
/*  71 */     for (int i = 0; i < this.ac73ItemLst.size(); i++) {
/*  72 */       Ac73 ac73 = new Ac73();
/*  73 */       Ac73Id ac73Id = new Ac73Id();
/*  74 */       ac73Id.setAaa036(((BenefitConfirmItemDTO)this.ac73ItemLst.get(i)).getAaa036());
/*  75 */       ac73Id.setAaz308(this.saveDTO.getAaz308());
/*  76 */       ac73.setAae019(((BenefitConfirmItemDTO)this.ac73ItemLst.get(i)).getAae019());
/*  77 */       ac73.setId(ac73Id);
/*  78 */       sess.save(ac73);
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  84 */     sess.flush();
/*  85 */     return null;
/*     */   }
/*     */   
/*     */   public List<BenefitConfirmItemDTO> getAc73ItemLst() {
/*  89 */     return this.ac73ItemLst;
/*     */   }
/*     */   
/*     */   public void setAc73ItemLst(List<BenefitConfirmItemDTO> ac73ItemLst) {
/*  93 */     this.ac73ItemLst = ac73ItemLst;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public BenefitChangedDTO loadBasicMessage(Long aac001) throws AppException {
/*  99 */     HBSession sess = HBUtil.getHBSession();
/* 100 */     String hql = "from Ac60 ac where ac.id.aac001=:aac001 and ac.id.eae003 in ('90','91','92','93') ";
/* 101 */     Query query = sess.createQuery(hql);
/* 102 */     query.setLong("aac001", aac001.longValue());
/* 103 */     List<Ac60> list = query.list();
/*     */     
/* 105 */     if (list.isEmpty()) {
/* 106 */       throw new AppException("璇ヤ汉鍛樹笉鏄ぞ浼氭晳鍔╂垨鑰呯簿绠€閫€浼戜汉鍛?");
/*     */     }
/* 108 */     if (!((Ac60)list.get(0)).getAae116().equals("0")) {
/* 109 */       throw new AppException("璇ヤ汉鍛樹笉鏄甯稿彂鏀剧姸鎬?");
/*     */     }
/*     */ 
/*     */     
/* 113 */     Ac60 ac60 = list.get(0);
/* 114 */     BenefitChangedDTO benefitChangedDTO = new BenefitChangedDTO();
/* 115 */     CopyIgnoreProperty.copy(ac60, benefitChangedDTO);
/*     */ 
/*     */ 
/*     */     
/* 119 */     String hql_1 = "from Ac20 a where a.aac001=:aac001 and a.aae140='12' ";
/* 120 */     Query query_1 = sess.createQuery(hql_1);
/* 121 */     query_1.setLong("aac001", aac001.longValue());
/* 122 */     Ac20 ac20 = (Ac20)query_1.uniqueResult();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 130 */     String hql1 = null;
/* 131 */     hql1 = "from Ac80 ic where ic.aac001=:aac001 ";
/* 132 */     Query query1 = sess.createQuery(hql1);
/* 133 */     query1.setLong("aac001", aac001.longValue());
/* 134 */     Ac80 ac80 = (Ac80)query1.uniqueResult();
/*     */     
/* 136 */     CopyIgnoreProperty.copy(ac80, benefitChangedDTO);
/*     */ 
/*     */     
/* 139 */     return benefitChangedDTO;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\dependant\bs\PayBack3BS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
