/*     */ package WEB.com.insigma.siis.local.business.unemployment.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.Arith;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.odin.framework.util.DateUtil;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitConfirmItemDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac72;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac73;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac73Id;
/*     */ import com.insigma.siis.local.business.common.bs.YearPolicyParaBS;
/*     */ import com.insigma.siis.local.business.unemployment.bs.CheckMeternitySubsidyDTO;
/*     */ import com.insigma.siis.local.business.unemployment.bs.MeternitySubsidyDTO;
/*     */ import com.insigma.siis.local.business.unemployment.bs.RelationDTO;
/*     */ import com.insigma.siis.local.business.unemployment.entity.Jc10;
/*     */ import com.insigma.siis.local.business.unemployment.entity.Jc20;
/*     */ import com.insigma.siis.local.business.unemployment.entity.Jca1;
/*     */ import com.insigma.siis.local.common.IEvent;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import java.util.Date;
/*     */ import java.util.List;
/*     */ import org.hibernate.Hibernate;
/*     */ import org.hibernate.Query;
/*     */ import org.hibernate.SQLQuery;
/*     */ import org.hibernate.type.Type;
/*     */ 
/*     */ public class MeternitySubsidyBS
/*     */   implements IEvent {
/*     */   private MeternitySubsidyDTO meternitySubsidyDTO;
/*     */   
/*     */   public RelationDTO getRelationDTO() {
/*  34 */     return this.relationDTO;
/*     */   }
/*     */   private List<BenefitConfirmItemDTO> ac73ItemLst; RelationDTO relationDTO;
/*     */   public void setRelationDTO(RelationDTO relationDTO) {
/*  38 */     this.relationDTO = relationDTO;
/*     */   }
/*     */   
/*     */   public List<BenefitConfirmItemDTO> getAc73ItemLst() {
/*  42 */     return this.ac73ItemLst;
/*     */   }
/*     */   
/*     */   public void setAc73ItemLst(List<BenefitConfirmItemDTO> ac73ItemLst) {
/*  46 */     this.ac73ItemLst = ac73ItemLst;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void canEnjoy(Long aac001, String amc020) throws AppException {
/*  56 */     Query query = HBUtil.getHBSession().createQuery("from Jc20 t where t.aac001=:aac001 order by aae002 desc");
/*  57 */     query.setLong("aac001", aac001.longValue());
/*  58 */     Date time = DateUtil.parseDate(amc020);
/*  59 */     if (query.list().size() > 0) {
/*  60 */       Jc20 jc20 = query.list().get(0);
/*  61 */       if (jc20.getEjc005().equals("1")) {
/*  62 */         throw new AppException("澶变笟鐧昏鏃犳晥");
/*     */       }
/*  64 */       if (time.before(jc20.getAjc090()))
/*  65 */         throw new AppException("鐢熻偛鍙戠敓鏃ユ湡鍦ㄥけ涓氭棩鏈熷墠"); 
/*  66 */       if (jc20.getEjc009() != null && !jc20.getEjc009().equals("") && 
/*  67 */         time.after(jc20.getEjc009())) {
/*  68 */         throw new AppException("鐢熻偛鍙戠敓鏃ユ湡鍦ㄥ氨涓氭椂闂村悗");
/*     */       }
/*     */     } else {
/*     */       
/*  72 */       throw new AppException("璇ヤ汉鍛樿繕鏈櫥璁?);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean checkUnemploymentReg(Long aac001, String amc020) throws AppException {
/*  82 */     HBSession sess = HBUtil.getHBSession();
/*  83 */     Long eae008 = new Long(0L);
/*     */     
/*  85 */     String queryString = "select eae008 from Ac60 where eae003 = '50' and aac001 = :aac001 ";
/*  86 */     SQLQuery query = sess.createSQLQuery(queryString);
/*  87 */     Long D_amc020 = Long.valueOf(DateUtil.getYM(amc020).intValue());
/*  88 */     query.setLong("aac001", aac001.longValue());
/*  89 */     query.addScalar("eae008", (Type)Hibernate.LONG);
/*     */ 
/*     */     
/*  92 */     if (query.list().size() == 0) {
/*  93 */       throw new AppException("姝や汉涓嶆槸澶变笟寰呴亣浜彈浜哄憳");
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  99 */     return true;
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
/*     */ 
/*     */ 
/*     */   
/*     */   public CheckMeternitySubsidyDTO calcMeternitySubsidy(Long aac001) throws AppException {
/* 114 */     CheckMeternitySubsidyDTO checkMeternitySubsidyDTO = new CheckMeternitySubsidyDTO();
/* 115 */     Double ajc151 = Double.valueOf((new YearPolicyParaBS()).getYearPolicyPara("12", (new SysCal()).getPyym()));
/* 116 */     checkMeternitySubsidyDTO.setAjc151(ajc151);
/* 117 */     checkMeternitySubsidyDTO.setEmc004(Double.valueOf(Arith.mul(ajc151.doubleValue(), 3.0D)));
/* 118 */     return checkMeternitySubsidyDTO;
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
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void load(Long aaz308) throws AppException {}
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
/*     */   
/*     */   public Object save() throws AppException {
/* 169 */     Jca1 jca1 = new Jca1();
/* 170 */     BeanUtil.propertyCopy(this.meternitySubsidyDTO, jca1);
/* 171 */     HBSession sess = HBUtil.getHBSession();
/* 172 */     sess.save(jca1);
/* 173 */     Ac72 ac72 = new Ac72();
/* 174 */     BeanUtil.propertyCopy(this.relationDTO, ac72);
/* 175 */     sess.save(ac72);
/* 176 */     for (int i = 0; i < this.ac73ItemLst.size(); i++) {
/* 177 */       Ac73 ac73 = new Ac73();
/* 178 */       Ac73Id ac73Id = new Ac73Id();
/* 179 */       ac73Id.setAaa036(((BenefitConfirmItemDTO)this.ac73ItemLst.get(i)).getAaa036());
/* 180 */       ac73Id.setAaz308(this.meternitySubsidyDTO.getAaz308());
/* 181 */       ac73.setAae019(((BenefitConfirmItemDTO)this.ac73ItemLst.get(i)).getAae019());
/* 182 */       ac73.setId(ac73Id);
/* 183 */       sess.save(ac73);
/*     */     } 
/*     */     
/* 186 */     Query query = sess.createQuery("from Jc10 a where a.aac001=:aac001");
/* 187 */     query.setLong("aac001", this.meternitySubsidyDTO.getAac001().longValue());
/* 188 */     List<Jc10> list = query.list();
/* 189 */     if (list.isEmpty()) {
/* 190 */       throw new AppException("鏈壘鍒板け涓氫汉鍛樺熀纭€妗ｆ");
/*     */     }
/* 192 */     Jc10 jc10 = list.get(0);
/* 193 */     if (this.meternitySubsidyDTO.getAae005() != null && !this.meternitySubsidyDTO.getAae005().equals("")) {
/* 194 */       jc10.setAae005(this.meternitySubsidyDTO.getAae005());
/*     */     }
/* 196 */     if (this.meternitySubsidyDTO.getAae006() != null && !this.meternitySubsidyDTO.getAae006().equals("")) {
/* 197 */       jc10.setAae006(this.meternitySubsidyDTO.getAae006());
/*     */     }
/* 199 */     sess.update(jc10);
/* 200 */     return null;
/*     */   }
/*     */ 
/*     */   
/*     */   public void audit() throws AppException {}
/*     */ 
/*     */   
/*     */   public MeternitySubsidyDTO getMeternitySubsidyDTO() {
/* 208 */     return this.meternitySubsidyDTO;
/*     */   }
/*     */   
/*     */   public void setMeternitySubsidyDTO(MeternitySubsidyDTO meternitySubsidyDTO) {
/* 212 */     this.meternitySubsidyDTO = meternitySubsidyDTO;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\busines\\unemployment\bs\MeternitySubsidyBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
