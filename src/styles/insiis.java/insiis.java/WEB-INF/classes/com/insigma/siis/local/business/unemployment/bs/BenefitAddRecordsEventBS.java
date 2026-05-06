/*     */ package WEB.com.insigma.siis.local.business.unemployment.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.common.entity.Ab01;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.PersonnelCollectBS;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Ac43;
/*     */ import com.insigma.siis.local.business.unemployment.bs.BenefitAddRecordsDTO;
/*     */ import com.insigma.siis.local.business.unemployment.entity.Jc23;
/*     */ import com.insigma.siis.local.business.unemployment.entity.Jc24;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class BenefitAddRecordsEventBS
/*     */   extends BSSupport
/*     */ {
/*     */   List<BenefitAddRecordsDTO> ac43Lst;
/*     */   private Jc23 jc23;
/*     */   private List<Jc24> jc24Lst;
/*     */   
/*     */   public List<BenefitAddRecordsDTO> getAc43Lst() {
/*  26 */     return this.ac43Lst;
/*     */   }
/*     */   public void setAc43Lst(List<BenefitAddRecordsDTO> ac43Lst) {
/*  29 */     this.ac43Lst = ac43Lst;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String retrivePersonInfo(Long aaz001) {
/*  37 */     if (aaz001 == null)
/*  38 */       aaz001 = Long.valueOf(0L); 
/*  39 */     if (aaz001.longValue() != 0L) {
/*  40 */       Ab01 ab01 = (Ab01)HBUtil.getHBSession().load(Ab01.class, aaz001);
/*  41 */       return ab01.getAab001();
/*  42 */     }  return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void save() throws AppException {
/*  50 */     HBSession sess = HBUtil.getHBSession();
/*  51 */     BenefitAddRecordsDTO benefitAddRecordsDTO = this.ac43Lst.get(0);
/*  52 */     Jc23 jc23 = new Jc23();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  62 */     sess.save(jc23);
/*  63 */     for (int i = 0; i < this.ac43Lst.size(); i++) {
/*  64 */       Jc24 jc24 = new Jc24();
/*  65 */       Long ejc012 = Long.valueOf(HBUtil.getSequence("SQ_EJC012"));
/*  66 */       jc24.setEjc012(ejc012);
/*     */       
/*  68 */       jc24.setAae041(((BenefitAddRecordsDTO)this.ac43Lst.get(i)).getAae003());
/*  69 */       jc24.setAae042(((BenefitAddRecordsDTO)this.ac43Lst.get(i)).getAae002());
/*  70 */       jc24.setEac003(((BenefitAddRecordsDTO)this.ac43Lst.get(i)).getEac003());
/*  71 */       sess.save(jc24);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void load(Long aaz308) throws AppException {
/*  77 */     HBSession sess = HBUtil.getHBSession();
/*  78 */     this.jc23 = new Jc23();
/*  79 */     this.jc23 = (Jc23)sess.load(Jc23.class, aaz308);
/*  80 */     this.jc24Lst = new ArrayList<Jc24>();
/*  81 */     this.jc24Lst = sess.createQuery("from Jc24 a where a.aaz308=:aaz308").setLong("aaz308", aaz308.longValue()).list();
/*     */   }
/*     */   
/*     */   public void audit() throws AppException {
/*  85 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/*  87 */     PersonnelCollectBS personnelCollectBS = new PersonnelCollectBS();
/*     */ 
/*     */ 
/*     */     
/*  91 */     for (int i = 0; i < this.jc24Lst.size(); i++) {
/*  92 */       Ac43 ac43 = new Ac43();
/*     */ 
/*     */ 
/*     */       
/*  96 */       Long aaz223 = Long.valueOf(HBUtil.getSequence("SQ_AAZ223"));
/*  97 */       ac43.setAaz223(aaz223);
/*  98 */       ac43.setAaa115("9");
/*  99 */       ac43.setAab033("0");
/* 100 */       ac43.setAae140("50");
/* 101 */       ac43.setEac002("0");
/* 102 */       ac43.setAae003(((Jc24)this.jc24Lst.get(i)).getAae041());
/* 103 */       ac43.setAae002(((Jc24)this.jc24Lst.get(i)).getAae042());
/* 104 */       ac43.setEac003(((Jc24)this.jc24Lst.get(i)).getEac003());
/* 105 */       ac43.setAic020(Double.valueOf(0.0D));
/* 106 */       ac43.setAae020(Double.valueOf(0.0D));
/* 107 */       ac43.setAae021(Double.valueOf(0.0D));
/* 108 */       ac43.setAae022(Double.valueOf(0.0D));
/* 109 */       ac43.setAae023(Double.valueOf(0.0D));
/* 110 */       ac43.setAae024(Double.valueOf(0.0D));
/* 111 */       ac43.setAae025(Double.valueOf(0.0D));
/* 112 */       ac43.setAae026(Double.valueOf(0.0D));
/* 113 */       ac43.setAae027(Double.valueOf(0.0D));
/* 114 */       ac43.setAae028(Double.valueOf(0.0D));
/* 115 */       ac43.setAae029(Double.valueOf(0.0D));
/* 116 */       ac43.setAae058(Double.valueOf(0.0D));
/*     */       
/* 118 */       ac43.setAaz157(Long.valueOf(0L));
/* 119 */       ac43.setAaz289(Long.valueOf(0L));
/* 120 */       ac43.setAaz308(Long.valueOf(0L));
/* 121 */       ac43.setAae078("1");
/* 122 */       ac43.setEaz058(Long.valueOf(0L));
/* 123 */       ac43.setEaz035(Long.valueOf(0L));
/* 124 */       sess.save(ac43);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\busines\\unemployment\bs\BenefitAddRecordsEventBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
