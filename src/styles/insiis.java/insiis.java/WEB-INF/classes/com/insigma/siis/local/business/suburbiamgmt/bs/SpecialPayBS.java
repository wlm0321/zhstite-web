/*     */ package WEB.com.insigma.siis.local.business.suburbiamgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac02;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitConfirmItemDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac72;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac73;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac73Id;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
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
/*     */ public class SpecialPayBS
/*     */   extends BSSupport
/*     */   implements IEvent
/*     */ {
/*     */   private BackInputSaveDTO saveDTO;
/*     */   private List<BenefitConfirmItemDTO> ac73ItemLst;
/*     */   private BenefitOtherOncePayItemDTO item;
/*     */   
/*     */   public BenefitOtherOncePayItemDTO getItem() {
/*  34 */     return this.item;
/*     */   }
/*     */   
/*     */   public void setItem(BenefitOtherOncePayItemDTO item) {
/*  38 */     this.item = item;
/*     */   }
/*     */   
/*     */   public BackInputSaveDTO getSaveDTO() {
/*  42 */     return this.saveDTO;
/*     */   }
/*     */   
/*     */   public void setSaveDTO(BackInputSaveDTO saveDTO) {
/*  46 */     this.saveDTO = saveDTO;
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
/*  60 */     HBSession sess = HBUtil.getHBSession();
/*  61 */     Ic06 ic06 = new Ic06();
/*  62 */     CopyIgnoreProperty.copy(this.saveDTO, ic06);
/*  63 */     sess.save(ic06);
/*     */     
/*  65 */     Ac72 ac72 = new Ac72();
/*  66 */     BeanUtil.propertyCopy(this.item, ac72);
/*  67 */     sess.save(ac72);
/*     */ 
/*     */     
/*  70 */     for (int i = 0; i < this.ac73ItemLst.size(); i++) {
/*  71 */       Ac73 ac73 = new Ac73();
/*  72 */       Ac73Id ac73Id = new Ac73Id();
/*  73 */       ac73Id.setAaa036(((BenefitConfirmItemDTO)this.ac73ItemLst.get(i)).getAaa036());
/*  74 */       ac73Id.setAaz308(this.saveDTO.getAaz308());
/*  75 */       ac73.setAae019(((BenefitConfirmItemDTO)this.ac73ItemLst.get(i)).getAae019());
/*  76 */       ac73.setId(ac73Id);
/*  77 */       sess.save(ac73);
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  83 */     sess.flush();
/*  84 */     return null;
/*     */   }
/*     */   
/*     */   public List<BenefitConfirmItemDTO> getAc73ItemLst() {
/*  88 */     return this.ac73ItemLst;
/*     */   }
/*     */   
/*     */   public void setAc73ItemLst(List<BenefitConfirmItemDTO> ac73ItemLst) {
/*  92 */     this.ac73ItemLst = ac73ItemLst;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public BenefitChangedDTO loadBasicMessage(Long aac001) throws AppException {
/*  98 */     HBSession sess = HBUtil.getHBSession();
/*  99 */     String hql = "from Ac02 ac where ac.aac001=:aac001 and ac.aae140=:aae140 ";
/* 100 */     Query query = sess.createQuery(hql);
/* 101 */     query.setLong("aac001", aac001.longValue());
/* 102 */     query.setString("aae140", "12");
/* 103 */     List<Ac02> list = query.list();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 113 */     BenefitChangedDTO benefitChangedDTO = new BenefitChangedDTO();
/*     */     
/* 115 */     if (!list.isEmpty()) {
/* 116 */       Ac02 ac02 = list.get(0);
/* 117 */       CopyIgnoreProperty.copy(ac02, benefitChangedDTO);
/* 118 */       String hql_1 = "from Ac20 a where a.aac001=:aac001 and a.aae140='12' ";
/* 119 */       Query query_1 = sess.createQuery(hql_1);
/* 120 */       query_1.setLong("aac001", aac001.longValue());
/* 121 */       Ac20 ac20 = (Ac20)query_1.uniqueResult();
/* 122 */       if (ac20 != null) {
/* 123 */         CopyIgnoreProperty.copy(ac20, benefitChangedDTO);
/* 124 */         benefitChangedDTO.setAac013(ac20.getAac013());
/*     */       } 
/* 126 */       String hql1 = null;
/* 127 */       hql1 = "from Ac01 ac where ac.aac001=:aac001 ";
/* 128 */       Query query1 = sess.createQuery(hql1);
/* 129 */       query1.setLong("aac001", aac001.longValue());
/* 130 */       Ac01 ac01 = (Ac01)query1.uniqueResult();
/*     */       
/* 132 */       CopyIgnoreProperty.copy(ac01, benefitChangedDTO);
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 142 */     return benefitChangedDTO;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\suburbiamgmt\bs\SpecialPayBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
