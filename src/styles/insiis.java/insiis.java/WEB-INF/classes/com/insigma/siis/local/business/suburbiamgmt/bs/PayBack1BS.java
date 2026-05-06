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
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac60;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac72;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac73;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac73Id;
/*     */ import com.insigma.siis.local.business.oldage.bs.BenefitOtherOncePayItemDTO;
/*     */ import com.insigma.siis.local.business.oldage.entity.Ic06;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.bs.BackInputSaveDTO;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.bs.BenefitChangedDTO;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.entity.Ac67;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.entity.Icn2;
/*     */ import com.insigma.siis.local.common.IEvent;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ public class PayBack1BS
/*     */   extends BSSupport implements IEvent {
/*     */   private BackInputSaveDTO saveDTO;
/*     */   
/*     */   public BenefitOtherOncePayItemDTO getItem() {
/*  32 */     return this.item;
/*     */   }
/*     */   private List<BenefitConfirmItemDTO> ac73ItemLst; private BenefitOtherOncePayItemDTO item;
/*     */   public void setItem(BenefitOtherOncePayItemDTO item) {
/*  36 */     this.item = item;
/*     */   }
/*     */   
/*     */   public BackInputSaveDTO getSaveDTO() {
/*  40 */     return this.saveDTO;
/*     */   }
/*     */   
/*     */   public void setSaveDTO(BackInputSaveDTO saveDTO) {
/*  44 */     this.saveDTO = saveDTO;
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
/*  58 */     HBSession sess = HBUtil.getHBSession();
/*  59 */     Ic06 ic06 = new Ic06();
/*  60 */     CopyIgnoreProperty.copy(this.saveDTO, ic06);
/*  61 */     sess.save(ic06);
/*     */     
/*  63 */     Ac72 ac72 = new Ac72();
/*  64 */     BeanUtil.propertyCopy(this.item, ac72);
/*  65 */     sess.save(ac72);
/*     */ 
/*     */     
/*  68 */     for (int i = 0; i < this.ac73ItemLst.size(); i++) {
/*  69 */       Ac73 ac73 = new Ac73();
/*  70 */       Ac73Id ac73Id = new Ac73Id();
/*  71 */       ac73Id.setAaa036(((BenefitConfirmItemDTO)this.ac73ItemLst.get(i)).getAaa036());
/*  72 */       ac73Id.setAaz308(this.saveDTO.getAaz308());
/*  73 */       ac73.setAae019(((BenefitConfirmItemDTO)this.ac73ItemLst.get(i)).getAae019());
/*  74 */       ac73.setId(ac73Id);
/*  75 */       sess.save(ac73);
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  81 */     sess.flush();
/*  82 */     return null;
/*     */   }
/*     */   
/*     */   public List<BenefitConfirmItemDTO> getAc73ItemLst() {
/*  86 */     return this.ac73ItemLst;
/*     */   }
/*     */   
/*     */   public void setAc73ItemLst(List<BenefitConfirmItemDTO> ac73ItemLst) {
/*  90 */     this.ac73ItemLst = ac73ItemLst;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public BenefitChangedDTO loadBasicMessage(Long aac001) throws AppException {
/*  96 */     HBSession sess = HBUtil.getHBSession();
/*  97 */     String hql = "from Ac60 ac where ac.id.aac001=:aac001 and ac.id.eae003=:eae003";
/*  98 */     Query query = sess.createQuery(hql);
/*  99 */     query.setLong("aac001", aac001.longValue());
/* 100 */     query.setString("eae003", "12");
/* 101 */     List<Ac60> list = query.list();
/*     */     
/* 103 */     if (list.isEmpty()) {
/* 104 */       throw new AppException("璇ヤ汉鍛樹笉鏄煄涔″眳姘戝吇鑰侀€€浼戜汉鍛?");
/*     */     }
/* 106 */     Ac60 ac60 = list.get(0);
/* 107 */     BenefitChangedDTO benefitChangedDTO = new BenefitChangedDTO();
/* 108 */     CopyIgnoreProperty.copy(ac60, benefitChangedDTO);
/*     */ 
/*     */ 
/*     */     
/* 112 */     String hql_1 = "from Ac20 a where a.aac001=:aac001 and a.aae140='12' ";
/* 113 */     Query query_1 = sess.createQuery(hql_1);
/* 114 */     query_1.setLong("aac001", aac001.longValue());
/* 115 */     Ac20 ac20 = (Ac20)query_1.uniqueResult();
/* 116 */     if (ac20 != null) {
/* 117 */       CopyIgnoreProperty.copy(ac20, benefitChangedDTO);
/* 118 */       benefitChangedDTO.setAac013(ac20.getAac013());
/*     */     } 
/*     */ 
/*     */     
/* 122 */     String hql_Ac02 = "from Ac02 a where a.aac001=:aac001 and a.aae140='12' ";
/* 123 */     Query query_Ac02 = sess.createQuery(hql_Ac02);
/* 124 */     query_Ac02.setLong("aac001", aac001.longValue());
/* 125 */     Ac02 ac02 = (Ac02)query_Ac02.uniqueResult();
/* 126 */     if (ac02 != null && 
/* 127 */       !ac02.getEac070().equals("2")) {
/* 128 */       throw new AppException("璇ヤ汉鍛樹笉鏄€€浼戠姸鎬?");
/*     */     }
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
/* 141 */     String hql3 = "from Ac67 a where a.aac001=:aac001 and a.eae003='12' ";
/* 142 */     Query query3 = sess.createQuery(hql3);
/* 143 */     query3.setLong("aac001", aac001.longValue());
/* 144 */     Ac67 ac67 = (Ac67)query3.uniqueResult();
/* 145 */     if (ac67 != null) {
/* 146 */       benefitChangedDTO.setCc(ac67.getAae019());
/*     */     }
/*     */     
/* 149 */     String hql1 = null;
/* 150 */     hql1 = "from Icn2 ic where ic.id.aac001=:aac001 ";
/* 151 */     Query query1 = sess.createQuery(hql1);
/* 152 */     query1.setLong("aac001", aac001.longValue());
/* 153 */     Icn2 icn2 = (Icn2)query1.uniqueResult();
/*     */     
/* 155 */     CopyIgnoreProperty.copy(icn2, benefitChangedDTO);
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 160 */     SysCal sysCal = new SysCal();
/* 161 */     Query queryac82 = HBUtil.getHBSession().createQuery("from Ac82 a where a.aac001=:aac001 and a.aae002=:aae002 and a.eae003='12' and  a.aae145='11' and eae014='1' ");
/* 162 */     queryac82.setLong("aac001", aac001.longValue());
/* 163 */     queryac82.setLong("aae002", sysCal.getPyym().longValue());
/*     */     
/* 165 */     if (queryac82.list().isEmpty()) {
/* 166 */       benefitChangedDTO.setFlag1(new Long(1L));
/*     */     } else {
/* 168 */       benefitChangedDTO.setFlag1(new Long(0L));
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 173 */     return benefitChangedDTO;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\suburbiamgmt\bs\PayBack1BS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
