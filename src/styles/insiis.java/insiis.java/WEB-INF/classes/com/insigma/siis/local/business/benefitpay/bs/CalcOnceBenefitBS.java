/*     */ package WEB.com.insigma.siis.local.business.benefitpay.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.Arith;
/*     */ import com.insigma.odin.framework.util.DateUtil;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitPayDetailDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Aa17;
/*     */ import com.insigma.siis.local.business.common.bs.YearPolicyParaBS;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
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
/*     */ public class CalcOnceBenefitBS
/*     */ {
/*     */   Long aac001;
/*     */   String aaa036;
/*     */   Double aae019;
/*     */   Long aae041;
/*     */   Long aae042;
/*     */   Long eac062;
/*     */   Double eac063;
/*  36 */   List<BenefitPayDetailDTO> detailList = new ArrayList<BenefitPayDetailDTO>();
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   boolean checkTermYM = true;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   boolean ignoreOnceItemCompare = false;
/*     */ 
/*     */ 
/*     */   
/*     */   boolean ignoreBenefitItem = true;
/*     */ 
/*     */ 
/*     */   
/*     */   boolean ignorelandbfje = true;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public CalcOnceBenefitBS() {}
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public CalcOnceBenefitBS(Long aac001, String aaa036, Double aae019, Long aae041, Long aae042) {
/*  65 */     this.aac001 = aac001;
/*  66 */     this.aaa036 = aaa036;
/*  67 */     this.aae019 = aae019;
/*  68 */     this.aae041 = aae041;
/*  69 */     this.aae042 = aae042;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void calc() throws AppException {
/*  77 */     HBSession sess = HBUtil.getHBSession();
/*  78 */     SysCal syscal = new SysCal();
/*  79 */     int eym = 0;
/*  80 */     if (this.aae042 != null) {
/*  81 */       eym = this.aae042.intValue();
/*  82 */       if (this.ignoreBenefitItem) {
/*  83 */         if (this.checkTermYM && 
/*  84 */           this.aae042.intValue() > syscal.getPjym().intValue()) {
/*  85 */           eym = syscal.getPjym().intValue();
/*     */         }
/*     */       } else {
/*     */         
/*  89 */         Aa17 aa17_t = (Aa17)sess.load(Aa17.class, this.aaa036);
/*  90 */         if (this.checkTermYM && aa17_t.getEae004().equals("0") && 
/*  91 */           this.aae042.intValue() > syscal.getPjym().intValue()) {
/*  92 */           eym = syscal.getPjym().intValue();
/*     */         }
/*     */       } 
/*     */     } else {
/*     */       
/*  97 */       eym = syscal.getPjym().intValue();
/*     */     } 
/*  99 */     int ym = this.aae041.intValue();
/* 100 */     int leac062 = 0;
/* 101 */     double leac063 = 0.0D;
/* 102 */     this.detailList.clear();
/* 103 */     while (ym <= eym) {
/* 104 */       Double old = null;
/* 105 */       Aa17 aa17 = (Aa17)sess.load(Aa17.class, this.aaa036);
/* 106 */       if (this.ignoreOnceItemCompare && aa17.getEae004().equals("1")) {
/* 107 */         old = new Double(0.0D);
/*     */       } else {
/* 109 */         String sql = "select nvl(sum(b.aae019),0) from Ac82 a,Ac83 b where a.eaz047=b.eaz047 and a.aac001=" + this.aac001 + " and b.aaa036='" + this.aaa036 + "' and b.eac064=" + ym;
/* 110 */         Iterator<Double> it = sess.createQuery(sql).list().iterator();
/* 111 */         if (it.hasNext()) {
/* 112 */           old = it.next();
/*     */         }
/*     */       } 
/*     */       
/* 116 */       Double newAae019 = Double.valueOf(0.0D);
/*     */       
/* 118 */       if (!this.ignorelandbfje && (this.aaa036.equals("131010") || this.aaa036.equals("139806"))) {
/* 119 */         if (this.aaa036.equals("131010")) {
/* 120 */           YearPolicyParaBS yearBS = new YearPolicyParaBS();
/* 121 */           double jece = Arith.sub(yearBS.getYearPolicyPara("73", new Long(syscal.getPyym().intValue())), (
/* 122 */               new YearPolicyParaBS()).getYearPolicyPara("73", new Long(ym)));
/* 123 */           newAae019 = new Double(Arith.sub(Arith.sub(this.aae019.doubleValue(), old.doubleValue()), jece));
/*     */         } 
/* 125 */         if (this.aaa036.equals("139806")) {
/* 126 */           YearPolicyParaBS yearBS = new YearPolicyParaBS();
/* 127 */           double jece = Arith.sub(yearBS.getYearPolicyPara("81", new Long(syscal.getPyym().intValue())), (
/* 128 */               new YearPolicyParaBS()).getYearPolicyPara("81", new Long(ym)));
/* 129 */           newAae019 = new Double(Arith.sub(Arith.sub(this.aae019.doubleValue(), old.doubleValue()), jece));
/*     */         } 
/*     */       } else {
/*     */         
/* 133 */         newAae019 = new Double(Arith.sub(this.aae019.doubleValue(), old.doubleValue()));
/*     */       } 
/*     */       
/* 136 */       if (newAae019.doubleValue() != 0.0D) {
/* 137 */         BenefitPayDetailDTO dto = new BenefitPayDetailDTO();
/* 138 */         dto.setAaa036(this.aaa036);
/* 139 */         dto.setEac064(new Long(ym));
/* 140 */         dto.setAae019(newAae019);
/* 141 */         this.detailList.add(dto);
/* 142 */         leac062++;
/* 143 */         leac063 = Arith.add(leac063, newAae019.doubleValue());
/*     */       } 
/* 145 */       ym = DateUtil.addMonths(ym, 1);
/*     */     } 
/* 147 */     this.eac062 = new Long(leac062);
/* 148 */     this.eac063 = new Double(leac063);
/*     */   }
/*     */   
/*     */   public Long getAac001() {
/* 152 */     return this.aac001;
/*     */   }
/*     */   
/*     */   public void setAac001(Long aac001) {
/* 156 */     this.aac001 = aac001;
/*     */   }
/*     */   
/*     */   public String getAaa036() {
/* 160 */     return this.aaa036;
/*     */   }
/*     */   
/*     */   public void setAaa036(String aaa036) {
/* 164 */     this.aaa036 = aaa036;
/*     */   }
/*     */   
/*     */   public Double getAae019() {
/* 168 */     return this.aae019;
/*     */   }
/*     */   
/*     */   public void setAae019(Double aae019) {
/* 172 */     this.aae019 = aae019;
/*     */   }
/*     */   
/*     */   public Long getAae041() {
/* 176 */     return this.aae041;
/*     */   }
/*     */   
/*     */   public void setAae041(Long aae041) {
/* 180 */     this.aae041 = aae041;
/*     */   }
/*     */   
/*     */   public Long getAae042() {
/* 184 */     return this.aae042;
/*     */   }
/*     */   
/*     */   public void setAae042(Long aae042) {
/* 188 */     this.aae042 = aae042;
/*     */   }
/*     */   
/*     */   public Long getEac062() {
/* 192 */     return this.eac062;
/*     */   }
/*     */   
/*     */   public void setEac062(Long eac062) {
/* 196 */     this.eac062 = eac062;
/*     */   }
/*     */   
/*     */   public Double getEac063() {
/* 200 */     return this.eac063;
/*     */   }
/*     */   
/*     */   public void setEac063(Double eac063) {
/* 204 */     this.eac063 = eac063;
/*     */   }
/*     */   
/*     */   public List getDetailList() {
/* 208 */     return this.detailList;
/*     */   }
/*     */   
/*     */   public void setDetailList(List<BenefitPayDetailDTO> detailList) {
/* 212 */     this.detailList = detailList;
/*     */   }
/*     */   
/*     */   public boolean isCheckTermYM() {
/* 216 */     return this.checkTermYM;
/*     */   }
/*     */   
/*     */   public void setCheckTermYM(boolean checkTermYM) {
/* 220 */     this.checkTermYM = checkTermYM;
/*     */   }
/*     */   
/*     */   public boolean isIgnoreOnceItemCompare() {
/* 224 */     return this.ignoreOnceItemCompare;
/*     */   }
/*     */   
/*     */   public void setIgnoreOnceItemCompare(boolean ignoreOnceItemCompare) {
/* 228 */     this.ignoreOnceItemCompare = ignoreOnceItemCompare;
/*     */   }
/*     */   
/*     */   public boolean isIgnoreBenefitItem() {
/* 232 */     return this.ignoreBenefitItem;
/*     */   }
/*     */   
/*     */   public void setIgnoreBenefitItem(boolean ignoreBenefitItem) {
/* 236 */     this.ignoreBenefitItem = ignoreBenefitItem;
/*     */   }
/*     */   
/*     */   public boolean isIgnorelandbfje() {
/* 240 */     return this.ignorelandbfje;
/*     */   }
/*     */   
/*     */   public void setIgnorelandbfje(boolean ignorelandbfje) {
/* 244 */     this.ignorelandbfje = ignorelandbfje;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\benefitpay\bs\CalcOnceBenefitBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
