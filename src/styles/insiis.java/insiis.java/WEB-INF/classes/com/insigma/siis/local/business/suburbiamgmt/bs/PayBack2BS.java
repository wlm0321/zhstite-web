/*     */ package WEB.com.insigma.siis.local.business.suburbiamgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.Arith;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac02;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitConfirmItemDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac60;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac72;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac73;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac73Id;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac82;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Acd8;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.business.oldage.bs.BenefitOtherOncePayItemDTO;
/*     */ import com.insigma.siis.local.business.oldage.entity.Ic06;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.bs.BackInputSaveDTO;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.bs.BenefitChangedDTO;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.entity.Ac67;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.entity.Icn2;
/*     */ import com.insigma.siis.local.business.zerobalance.FinanceTradeInterface;
/*     */ import com.insigma.siis.local.common.IEvent;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Vector;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ public class PayBack2BS extends BSSupport implements IEvent {
/*     */   private BackInputSaveDTO saveDTO;
/*     */   private List<BenefitConfirmItemDTO> ac73ItemLst;
/*     */   private BenefitOtherOncePayItemDTO item;
/*     */   
/*     */   public BenefitOtherOncePayItemDTO getItem() {
/*  41 */     return this.item;
/*     */   }
/*     */   
/*     */   public void setItem(BenefitOtherOncePayItemDTO item) {
/*  45 */     this.item = item;
/*     */   }
/*     */   
/*     */   public BackInputSaveDTO getSaveDTO() {
/*  49 */     return this.saveDTO;
/*     */   }
/*     */   
/*     */   public void setSaveDTO(BackInputSaveDTO saveDTO) {
/*  53 */     this.saveDTO = saveDTO;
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
/*  67 */     HBSession sess = HBUtil.getHBSession();
/*  68 */     Ic06 ic06 = new Ic06();
/*  69 */     CopyIgnoreProperty.copy(this.saveDTO, ic06);
/*  70 */     sess.save(ic06);
/*     */     
/*  72 */     Ac72 ac72 = new Ac72();
/*  73 */     BeanUtil.propertyCopy(this.item, ac72);
/*  74 */     sess.save(ac72);
/*     */ 
/*     */     
/*  77 */     for (int i = 0; i < this.ac73ItemLst.size(); i++) {
/*  78 */       Ac73 ac73 = new Ac73();
/*  79 */       Ac73Id ac73Id = new Ac73Id();
/*  80 */       ac73Id.setAaa036(((BenefitConfirmItemDTO)this.ac73ItemLst.get(i)).getAaa036());
/*  81 */       ac73Id.setAaz308(this.saveDTO.getAaz308());
/*  82 */       ac73.setAae019(((BenefitConfirmItemDTO)this.ac73ItemLst.get(i)).getAae019());
/*  83 */       ac73.setId(ac73Id);
/*  84 */       sess.save(ac73);
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  90 */     sess.flush();
/*  91 */     return null;
/*     */   }
/*     */   
/*     */   public List<BenefitConfirmItemDTO> getAc73ItemLst() {
/*  95 */     return this.ac73ItemLst;
/*     */   }
/*     */   
/*     */   public void setAc73ItemLst(List<BenefitConfirmItemDTO> ac73ItemLst) {
/*  99 */     this.ac73ItemLst = ac73ItemLst;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public BenefitChangedDTO loadBasicMessage(Long aac001) throws AppException {
/* 105 */     HBSession sess = HBUtil.getHBSession();
/* 106 */     String hql = "from Ac60 ac where ac.id.aac001=:aac001 and ac.id.eae003=:eae003";
/* 107 */     Query query = sess.createQuery(hql);
/* 108 */     query.setLong("aac001", aac001.longValue());
/* 109 */     query.setString("eae003", "12");
/* 110 */     List<Ac60> list = query.list();
/*     */     
/* 112 */     if (list.isEmpty()) {
/* 113 */       throw new AppException("璇ヤ汉鍛樹笉鏄煄涔″眳姘戝吇鑰侀€€浼戜汉鍛?");
/*     */     }
/* 115 */     Ac60 ac60 = list.get(0);
/* 116 */     BenefitChangedDTO benefitChangedDTO = new BenefitChangedDTO();
/* 117 */     CopyIgnoreProperty.copy(ac60, benefitChangedDTO);
/*     */ 
/*     */ 
/*     */     
/* 121 */     String hql_1 = "from Ac20 a where a.aac001=:aac001 and a.aae140='12' ";
/* 122 */     Query query_1 = sess.createQuery(hql_1);
/* 123 */     query_1.setLong("aac001", aac001.longValue());
/* 124 */     Ac20 ac20 = (Ac20)query_1.uniqueResult();
/* 125 */     if (ac20 != null) {
/* 126 */       CopyIgnoreProperty.copy(ac20, benefitChangedDTO);
/* 127 */       benefitChangedDTO.setAac013(ac20.getAac013());
/*     */     } 
/*     */ 
/*     */     
/* 131 */     String hql_Ac02 = "from Ac02 a where a.aac001=:aac001 and a.aae140='12' ";
/* 132 */     Query query_Ac02 = sess.createQuery(hql_Ac02);
/* 133 */     query_Ac02.setLong("aac001", aac001.longValue());
/* 134 */     Ac02 ac02 = (Ac02)query_Ac02.uniqueResult();
/* 135 */     if (ac02 != null && 
/* 136 */       !ac02.getEac070().equals("2")) {
/* 137 */       throw new AppException("璇ヤ汉鍛樹笉鏄€€浼戠姸鎬?");
/*     */     }
/*     */ 
/*     */ 
/*     */     
/* 142 */     String hql3 = "from Ac67 a where a.aac001=:aac001 and a.eae003='12' ";
/* 143 */     Query query3 = sess.createQuery(hql3);
/* 144 */     query3.setLong("aac001", aac001.longValue());
/* 145 */     Ac67 ac67 = (Ac67)query3.uniqueResult();
/* 146 */     if (ac67 != null) {
/* 147 */       benefitChangedDTO.setCc(ac67.getAae019());
/*     */     }
/*     */     
/* 150 */     String hql1 = null;
/* 151 */     hql1 = "from Icn2 ic where ic.id.aac001=:aac001 ";
/* 152 */     Query query1 = sess.createQuery(hql1);
/* 153 */     query1.setLong("aac001", aac001.longValue());
/* 154 */     Icn2 icn2 = (Icn2)query1.uniqueResult();
/*     */     
/* 156 */     CopyIgnoreProperty.copy(icn2, benefitChangedDTO);
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 161 */     SysCal sysCal = new SysCal();
/* 162 */     Query queryac82 = HBUtil.getHBSession().createQuery("from Ac82 a where a.aac001=:aac001 and a.aae002=:aae002 and a.eae003='12' and  a.aae145='11' and eae014='1' ");
/* 163 */     queryac82.setLong("aac001", aac001.longValue());
/* 164 */     queryac82.setLong("aae002", sysCal.getPyym().longValue());
/*     */     
/* 166 */     if (queryac82.list().isEmpty()) {
/* 167 */       benefitChangedDTO.setFlag1(new Long(1L));
/*     */     } else {
/* 169 */       benefitChangedDTO.setFlag1(new Long(0L));
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 174 */     return benefitChangedDTO;
/*     */   }
/*     */   
/*     */   public BenefitChangedDTO count(Long aac001, String enc010) throws AppException {
/* 178 */     BenefitChangedDTO dto = new BenefitChangedDTO();
/* 179 */     HBSession sess = HBUtil.getHBSession();
/* 180 */     Double eic006 = Double.valueOf(0.0D);
/* 181 */     Double eac046 = Double.valueOf(0.0D);
/* 182 */     Double eic005 = Double.valueOf(0.0D);
/* 183 */     CommonQueryBS query_ic02 = new CommonQueryBS();
/* 184 */     query_ic02.setConnection(sess.connection());
/* 185 */     query_ic02.setQuerySQL("select sum(decode(t.aaa036,'120002',t.aae019,'120003',t.aae019,'122507',t.aae019,'122508',t.aae019,0)) eic005 ,sum(t.aae019)  eac046 from AC83 t,ac82 a,aa17 b  where  t.eaz047=a.eaz047 and t.eac064>=201109  and  t.aaa036=b.aaa036  and b.eae003='12'  and a.eae003='12' and a.aac001=" + aac001);
/* 186 */     Vector<?> vector_ic02 = query_ic02.query();
/* 187 */     Iterator<?> iterator_ic02 = vector_ic02.iterator();
/* 188 */     if (iterator_ic02.hasNext()) {
/* 189 */       HashMap obj = (HashMap)iterator_ic02.next();
/* 190 */       CopyIgnoreProperty.copyHashMap(obj, dto);
/*     */     } 
/*     */     
/* 193 */     if (enc010.equals("1")) {
/* 194 */       dto.setEic005(Double.valueOf(0.0D));
/* 195 */       dto.setEic006(dto.getEac046());
/* 196 */     } else if (enc010.equals("0")) {
/* 197 */       dto.setEic006(Double.valueOf(Arith.round(Arith.sub(dto.getEac046().doubleValue(), dto.getEic005().doubleValue()), 2)));
/*     */     } else {
/* 199 */       throw new AppException("璇ヤ汉鍛樿韩浠芥湁閿?");
/*     */     } 
/* 201 */     return dto;
/*     */   }
/*     */ 
/*     */   
/*     */   public void send(Long aaz308) throws AppException {
/* 206 */     FinanceTradeInterface bs = new FinanceTradeInterface();
/* 207 */     Long ead001 = null;
/* 208 */     HBSession sess = HBUtil.getHBSession();
/*     */ 
/*     */     
/* 211 */     String hql_Ac82 = "from Ac82 a where a.aaz308=:aaz308";
/* 212 */     Query query_Ac82 = sess.createQuery(hql_Ac82);
/* 213 */     query_Ac82.setLong("aaz308", aaz308.longValue());
/* 214 */     Ac82 ac82 = (Ac82)query_Ac82.uniqueResult();
/* 215 */     if (ac82 != null) {
/* 216 */       String hql_Acd8 = "from Acd8 a where a.eaz070=:eaz070";
/* 217 */       Query query_Acd8 = sess.createQuery(hql_Acd8);
/* 218 */       query_Acd8.setLong("eaz070", ac82.getEaz070().longValue());
/* 219 */       Acd8 acd8 = (Acd8)query_Acd8.uniqueResult();
/* 220 */       if (acd8 != null && 
/* 221 */         acd8.getEad001() != null)
/* 222 */         bs.income(acd8.getEad001(), "1"); 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\suburbiamgmt\bs\PayBack2BS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
