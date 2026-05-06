/*     */ package WEB.com.insigma.siis.local.business.fundcollect.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.util.Arith;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.Aa51DTO;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.Ac45DTO;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.SubsequentCollectionCalculateIntFace;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Ac45;
/*     */ import com.insigma.siis.local.util.CopyEventBeanExtends;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import java.util.ArrayList;
/*     */ import java.util.HashSet;
/*     */ import java.util.List;
/*     */ import java.util.Set;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class StaffSubsequentCollectionBS
/*     */   implements SubsequentCollectionCalculateIntFace
/*     */ {
/*     */   public Set<String> getNoSubsequentCollectionInsurance() throws AppException {
/*  29 */     Set<String> set = new HashSet<String>();
/*     */ 
/*     */ 
/*     */     
/*  33 */     return set;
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
/*     */   public Long checkBegin(Long aae041, Long aae042, String aae140) throws AppException {
/*  45 */     Long opym = (new SysCal()).getOpym();
/*  46 */     if (opym.longValue() < aae041.longValue())
/*  47 */       throw new AppException("寮€濮嬫椂闂村繀椤诲皬浜庡綋鍓嶄笟鍔℃湡锛佸紑濮嬫椂闂达細" + aae041 + " 褰撳墠涓氬姟鏈熶负锛? + opym); 
/*  48 */     if (opym.longValue() < aae042.longValue())
/*  49 */       throw new AppException("缁撴潫鏃堕棿蹇呴』灏忎簬褰撳墠涓氬姟鏈燂紒寮€濮嬫椂闂达細" + aae042 + " 褰撳墠涓氬姟鏈熶负锛? + opym); 
/*  50 */     return aae041;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<Ac45> PersonCollectPattern(Ac45 ac45) throws AppException {
/*  60 */     List<Ac45> list = new ArrayList<Ac45>();
/*  61 */     double aae020 = Arith.div(ac45.getAae020().doubleValue(), ac45.getEac003().longValue(), 2);
/*  62 */     double aae021 = Arith.div(ac45.getAae021().doubleValue(), ac45.getEac003().longValue(), 2);
/*  63 */     double aae022 = Arith.div(ac45.getAae022().doubleValue(), ac45.getEac003().longValue(), 2);
/*  64 */     double aae023 = Arith.div(ac45.getAae023().doubleValue(), ac45.getEac003().longValue(), 2);
/*  65 */     double aae024 = Arith.div(ac45.getAae024().doubleValue(), ac45.getEac003().longValue(), 2);
/*  66 */     double aae025 = Arith.div(ac45.getAae025().doubleValue(), ac45.getEac003().longValue(), 2);
/*  67 */     double aae026 = Arith.div(ac45.getAae026().doubleValue(), ac45.getEac003().longValue(), 2);
/*  68 */     double aae027 = Arith.div(ac45.getAae027().doubleValue(), ac45.getEac003().longValue(), 2);
/*  69 */     double aae028 = Arith.div(ac45.getAae028().doubleValue(), ac45.getEac003().longValue(), 2);
/*  70 */     double aae029 = Arith.div(ac45.getAae029().doubleValue(), ac45.getEac003().longValue(), 2);
/*  71 */     double aic020 = Arith.div(ac45.getAic020().doubleValue(), ac45.getEac003().longValue(), 2);
/*  72 */     double eaa048 = Arith.div(ac45.getEaa048().doubleValue(), ac45.getEac003().longValue(), 2);
/*  73 */     for (int i = ac45.getEaz036().intValue(); i <= ac45.getEaz037().intValue(); i = DateUtil.addMonths(i, 1)) {
/*  74 */       Ac45 ac45temp = new Ac45();
/*  75 */       CopyEventBeanExtends.copy(ac45, ac45temp);
/*  76 */       ac45temp.setEac003(Long.valueOf(1L));
/*  77 */       ac45temp.setAae020(Double.valueOf(aae020));
/*  78 */       ac45temp.setAae021(Double.valueOf(aae021));
/*  79 */       ac45temp.setAae022(Double.valueOf(aae022));
/*  80 */       ac45temp.setAae023(Double.valueOf(aae023));
/*  81 */       ac45temp.setAae024(Double.valueOf(aae024));
/*  82 */       ac45temp.setAae025(Double.valueOf(aae025));
/*  83 */       ac45temp.setAae026(Double.valueOf(aae026));
/*  84 */       ac45temp.setAae027(Double.valueOf(aae027));
/*  85 */       ac45temp.setAae028(Double.valueOf(aae028));
/*  86 */       ac45temp.setAae029(Double.valueOf(aae029));
/*  87 */       ac45temp.setAic020(Double.valueOf(aic020));
/*  88 */       ac45temp.setEaa048(Double.valueOf(eaa048));
/*  89 */       ac45temp.setEaz036(Long.valueOf(i));
/*  90 */       ac45temp.setEaz037(Long.valueOf(i));
/*  91 */       list.add(ac45temp);
/*     */     } 
/*  93 */     return list;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void calculate(Ac45DTO ac45dto, Aa51DTO aa51dto, Long eac003) throws AppException {
/* 103 */     ac45dto.setAaz314(aa51dto.getAaz314());
/* 104 */     ac45dto.setEaz036(aa51dto.getEaz036());
/* 105 */     ac45dto.setEaz037(aa51dto.getEaz037());
/* 106 */     eac003 = pattern(ac45dto.getEaz036(), ac45dto.getEaz037(), eac003);
/* 107 */     ac45dto.setEac003(eac003);
/* 108 */     double aae020 = Arith.round(Arith.mul(Arith.add(Arith.mul(aa51dto.getEaa006(), aa51dto.getAaa042()), aa51dto.getEaa010()), eac003.doubleValue()), 2);
/* 109 */     ac45dto.setAae020(Double.valueOf(aae020));
/* 110 */     double aae021 = Arith.round(Arith.mul(Arith.add(Arith.mul(aa51dto.getEaa006(), aa51dto.getAaa043()), aa51dto.getEaa043()), eac003.doubleValue()), 2);
/* 111 */     ac45dto.setAae021(Double.valueOf(aae021));
/* 112 */     if (Arith.mul(aa51dto.getEaa006(), aa51dto.getAaa041()) == 174.195D) {
/*     */       
/* 114 */       double aae022 = Arith.round(Arith.mul(Arith.add(174.2D, aa51dto.getEaa007()), eac003.doubleValue()), 2);
/* 115 */       ac45dto.setAae022(Double.valueOf(aae022));
/* 116 */     } else if (Arith.mul(aa51dto.getEaa006(), aa51dto.getAaa041()) == 182.875D) {
/*     */       
/* 118 */       double aae022 = Arith.round(Arith.mul(Arith.add(182.88D, aa51dto.getEaa007()), eac003.doubleValue()), 2);
/* 119 */       ac45dto.setAae022(Double.valueOf(aae022));
/* 120 */     } else if (Arith.mul(aa51dto.getEaa006(), aa51dto.getAaa041()) == 109.725D) {
/*     */       
/* 122 */       double aae022 = Arith.round(Arith.mul(Arith.add(109.73D, aa51dto.getEaa007()), eac003.doubleValue()), 2);
/* 123 */       ac45dto.setAae022(Double.valueOf(aae022));
/* 124 */     } else if (Arith.mul(aa51dto.getEaa006(), aa51dto.getAaa041()) == 125.856D) {
/*     */       
/* 126 */       double aae022 = Arith.round(Arith.mul(Arith.add(125.86D, aa51dto.getEaa007()), eac003.doubleValue()), 2);
/* 127 */       ac45dto.setAae022(Double.valueOf(aae022));
/* 128 */     } else if (Arith.mul(aa51dto.getEaa006(), aa51dto.getAaa041()) == 135.792D) {
/*     */       
/* 130 */       double aae022 = Arith.round(Arith.mul(Arith.add(135.8D, aa51dto.getEaa007()), eac003.doubleValue()), 2);
/* 131 */       ac45dto.setAae022(Double.valueOf(aae022));
/*     */     } else {
/* 133 */       double aae022 = Arith.round(Arith.mul(Arith.add(Arith.mul(aa51dto.getEaa006(), aa51dto.getAaa041()), aa51dto.getEaa007()), eac003.doubleValue()), 2);
/* 134 */       ac45dto.setAae022(Double.valueOf(aae022));
/*     */     } 
/*     */     
/* 137 */     double aae023 = Arith.round(Arith.mul(Arith.add(Arith.mul(aa51dto.getEaa006(), aa51dto.getAaa045()), aa51dto.getEaa042()), eac003.doubleValue()), 2);
/* 138 */     ac45dto.setAae023(Double.valueOf(aae023));
/* 139 */     double aae024 = Arith.round(Arith.mul(Arith.add(Arith.mul(aa51dto.getEaa006(), aa51dto.getAaa046()), aa51dto.getEaa013()), eac003.doubleValue()), 2);
/* 140 */     ac45dto.setAae024(Double.valueOf(aae024));
/* 141 */     double aae025 = Arith.round(Arith.mul(Arith.add(Arith.mul(aa51dto.getEaa006(), aa51dto.getAaa047()), aa51dto.getEaa044()), eac003.doubleValue()), 2);
/* 142 */     ac45dto.setAae025(Double.valueOf(aae025));
/* 143 */     double aae026 = Arith.round(Arith.mul(Arith.add(Arith.mul(aa51dto.getEaa006(), aa51dto.getAaa048()), aa51dto.getEaa014()), eac003.doubleValue()), 2);
/* 144 */     ac45dto.setAae026(Double.valueOf(aae026));
/* 145 */     double aae027 = Arith.round(Arith.mul(Arith.add(Arith.mul(aa51dto.getEaa006(), aa51dto.getAaa049()), aa51dto.getEaa045()), eac003.doubleValue()), 2);
/* 146 */     ac45dto.setAae027(Double.valueOf(aae027));
/* 147 */     double aae028 = Arith.round(Arith.mul(Arith.add(Arith.mul(aa51dto.getEaa006(), aa51dto.getAaa050()), aa51dto.getEaa040()), eac003.doubleValue()), 2);
/* 148 */     ac45dto.setAae028(Double.valueOf(aae028));
/* 149 */     double aae029 = Arith.round(Arith.mul(Arith.add(Arith.mul(aa51dto.getEaa006(), aa51dto.getAaa051()), aa51dto.getEaa046()), eac003.doubleValue()), 2);
/* 150 */     ac45dto.setAae029(Double.valueOf(aae029));
/* 151 */     ac45dto.setAic020(Double.valueOf(aa51dto.getEaa006() * eac003.doubleValue()));
/* 152 */     ac45dto.setEaa048(Double.valueOf(aa51dto.getEaa006() * eac003.doubleValue()));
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
/*     */   public Long pattern(Long aae041, Long aae042, Long eac003) throws AppException {
/* 165 */     if (aae041.longValue() > aae042.longValue())
/* 166 */       throw new AppException("寮€濮嬪勾鏈堜笉鑳藉ぇ浜庣粨鏉熸椂闂达紒"); 
/* 167 */     eac003 = Long.valueOf((DateUtil.monthsBetween(aae041.intValue(), aae042.intValue()) + 1));
/* 168 */     if (eac003.intValue() < 1)
/* 169 */       throw new AppException("缂磋垂鏈堟暟蹇呴』澶ч浂锛佺即璐规湀鏁帮細" + eac003); 
/* 170 */     return eac003;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\fundcollect\bs\StaffSubsequentCollectionBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
