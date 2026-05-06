/*     */ package WEB.com.insigma.siis.local.business.suburbiamgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitConfirmItemDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac60;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac72;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac73;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac73Id;
/*     */ import com.insigma.siis.local.business.dependant.entity.Ac80;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalorganizationmgmt.entity.Kc54;
/*     */ import com.insigma.siis.local.business.oldage.bs.BenefitOtherOncePayItemDTO;
/*     */ import com.insigma.siis.local.business.oldage.entity.Ic06;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.bs.BackInputSaveDTO;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.bs.BenefitChangedDTO;
/*     */ import com.insigma.siis.local.common.IEvent;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ public class PayBack3BS
/*     */   extends BSSupport implements IEvent {
/*     */   private BackInputSaveDTO saveDTO;
/*     */   
/*     */   public BenefitOtherOncePayItemDTO getItem() {
/*  31 */     return this.item;
/*     */   }
/*     */   private List<BenefitConfirmItemDTO> ac73ItemLst; private BenefitOtherOncePayItemDTO item;
/*     */   public void setItem(BenefitOtherOncePayItemDTO item) {
/*  35 */     this.item = item;
/*     */   }
/*     */   
/*     */   public BackInputSaveDTO getSaveDTO() {
/*  39 */     return this.saveDTO;
/*     */   }
/*     */   
/*     */   public void setSaveDTO(BackInputSaveDTO saveDTO) {
/*  43 */     this.saveDTO = saveDTO;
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
/*  57 */     HBSession sess = HBUtil.getHBSession();
/*  58 */     Ic06 ic06 = new Ic06();
/*  59 */     CopyIgnoreProperty.copy(this.saveDTO, ic06);
/*  60 */     sess.save(ic06);
/*     */     
/*  62 */     Ac72 ac72 = new Ac72();
/*  63 */     BeanUtil.propertyCopy(this.item, ac72);
/*  64 */     sess.save(ac72);
/*     */ 
/*     */     
/*  67 */     for (int i = 0; i < this.ac73ItemLst.size(); i++) {
/*  68 */       Ac73 ac73 = new Ac73();
/*  69 */       Ac73Id ac73Id = new Ac73Id();
/*  70 */       ac73Id.setAaa036(((BenefitConfirmItemDTO)this.ac73ItemLst.get(i)).getAaa036());
/*  71 */       ac73Id.setAaz308(this.saveDTO.getAaz308());
/*  72 */       ac73.setAae019(((BenefitConfirmItemDTO)this.ac73ItemLst.get(i)).getAae019());
/*  73 */       ac73.setId(ac73Id);
/*  74 */       sess.save(ac73);
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  80 */     sess.flush();
/*  81 */     return null;
/*     */   }
/*     */   
/*     */   public List<BenefitConfirmItemDTO> getAc73ItemLst() {
/*  85 */     return this.ac73ItemLst;
/*     */   }
/*     */   
/*     */   public void setAc73ItemLst(List<BenefitConfirmItemDTO> ac73ItemLst) {
/*  89 */     this.ac73ItemLst = ac73ItemLst;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public BenefitChangedDTO loadBasicMessage(Long aac001) throws AppException {
/*  96 */     HBSession sess = HBUtil.getHBSession();
/*  97 */     String hql = "from Ac60 ac where ac.id.aac001=:aac001 and ac.id.eae003 in ('90','91','92','93') ";
/*  98 */     Query query = sess.createQuery(hql);
/*  99 */     query.setLong("aac001", aac001.longValue());
/* 100 */     List<Ac60> list = query.list();
/*     */     
/* 102 */     if (list.isEmpty()) {
/* 103 */       throw new AppException("璇ヤ汉鍛樹笉鏄ぞ浼氭晳鍔╂垨鑰呯簿绠€閫€浼戜汉鍛?");
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 110 */     Ac60 ac60 = list.get(0);
/* 111 */     BenefitChangedDTO benefitChangedDTO = new BenefitChangedDTO();
/* 112 */     CopyIgnoreProperty.copy(ac60, benefitChangedDTO);
/*     */     
/* 114 */     benefitChangedDTO.setEae003(ac60.getId().getEae003());
/* 115 */     benefitChangedDTO.setAac001(ac60.getId().getAac001());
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public OnceBenefitDTO getReciAcc(String aae136) {
/* 149 */     OnceBenefitDTO dto = new OnceBenefitDTO();
/* 150 */     HBSession sess = HBUtil.getHBSession();
/* 151 */     List<Kc54> list_kc54 = sess.createQuery("select a from Kc54 a,Ac01 b where a.aac001=b.aac001 and a.eaz050='1' and a.aae100='1' and b.aae135=:aae136 order by a.eke100 desc")
/* 152 */       .setString("aae136", aae136).list();
/* 153 */     if (list_kc54.size() > 0) {
/*     */       
/* 155 */       dto.setAae008(((Kc54)list_kc54.get(0)).getAae008());
/* 156 */       dto.setAae009(((Kc54)list_kc54.get(0)).getAae009());
/* 157 */       dto.setAae010(((Kc54)list_kc54.get(0)).getAae010());
/*     */     } 
/* 159 */     return dto;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\suburbiamgmt\bs\PayBack3BS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
