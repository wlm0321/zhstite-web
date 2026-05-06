/*     */ package WEB.com.insigma.siis.local.module.civilmedical.civilmedclaimsaudit;
/*     */ 
/*     */ import com.insigma.odin.framework.ActionFormSupport;
/*     */ import com.insigma.siis.local.module.cooperativemedicalcare.civilmedreimbursed.MedExpensesDTO;
/*     */ import java.util.List;
/*     */ 
/*     */ public class CivilMedClaimsAuditForm
/*     */   extends ActionFormSupport
/*     */ {
/*     */   private Long aac001;
/*     */   private Long hkc001;
/*     */   private String hkc050;
/*     */   private String hkc051;
/*     */   private Long aaz002;
/*     */   private String hkc037;
/*     */   private String hkc052;
/*     */   private String hkc053;
/*     */   private String hkc075;
/*     */   private String hkc076;
/*     */   private Double hkc077;
/*     */   private String hkc078;
/*     */   private String hkc079;
/*     */   private String aac003;
/*     */   private String aae135;
/*     */   private String hkc142;
/*     */   private String hkc303;
/*     */   private String aaz308;
/*     */   private String flag;
/*     */   private String hkc052_q;
/*     */   private Double hkc054;
/*     */   private String hkc078_q;
/*     */   private String hkc079_q;
/*     */   private String eab009;
/*     */   private String eab030;
/*     */   private String aae013;
/*     */   private String eac061;
/*     */   private Long opseno;
/*     */   private Long functionid;
/*     */   private String hkc009;
/*     */   private String hkc013;
/*     */   private String hkc010;
/*     */   private Double hkc014;
/*     */   private Double hkc176;
/*     */   private String hkc178;
/*     */   private Double hkc177;
/*     */   private Long ake010S;
/*     */   private Long ake010E;
/*     */   private Long bxzq_S;
/*     */   private Long bxzq_E;
/*     */   private Double expsum;
/*     */   private List<MedExpensesDTO> expData;
/*     */   private String gridexpData;
/*     */   private String bxzqflag;
/*     */   private String bxzq;
/*     */   private String hkc200;
/*     */   private String aae008;
/*     */   private String aae010;
/*     */   private String hkc301;
/*     */   
/*     */   public Long getAac001() {
/*  61 */     return this.aac001;
/*     */   }
/*     */   public void setAac001(Long aac001) {
/*  64 */     this.aac001 = aac001;
/*     */   }
/*     */   public Long getHkc001() {
/*  67 */     return this.hkc001;
/*     */   }
/*     */   public void setHkc001(Long hkc001) {
/*  70 */     this.hkc001 = hkc001;
/*     */   }
/*     */   public String getHkc050() {
/*  73 */     return this.hkc050;
/*     */   }
/*     */   public void setHkc050(String hkc050) {
/*  76 */     this.hkc050 = hkc050;
/*     */   }
/*     */   public String getHkc051() {
/*  79 */     return this.hkc051;
/*     */   }
/*     */   public void setHkc051(String hkc051) {
/*  82 */     this.hkc051 = hkc051;
/*     */   }
/*     */   public Long getAaz002() {
/*  85 */     return this.aaz002;
/*     */   }
/*     */   public void setAaz002(Long aaz002) {
/*  88 */     this.aaz002 = aaz002;
/*     */   }
/*     */   public String getHkc037() {
/*  91 */     return this.hkc037;
/*     */   }
/*     */   public void setHkc037(String hkc037) {
/*  94 */     this.hkc037 = hkc037;
/*     */   }
/*     */   public String getHkc052() {
/*  97 */     return this.hkc052;
/*     */   }
/*     */   public void setHkc052(String hkc052) {
/* 100 */     this.hkc052 = hkc052;
/*     */   }
/*     */   public String getHkc053() {
/* 103 */     return this.hkc053;
/*     */   }
/*     */   public void setHkc053(String hkc053) {
/* 106 */     this.hkc053 = hkc053;
/*     */   }
/*     */   public String getHkc075() {
/* 109 */     return this.hkc075;
/*     */   }
/*     */   public void setHkc075(String hkc075) {
/* 112 */     this.hkc075 = hkc075;
/*     */   }
/*     */   public String getHkc076() {
/* 115 */     return this.hkc076;
/*     */   }
/*     */   public void setHkc076(String hkc076) {
/* 118 */     this.hkc076 = hkc076;
/*     */   }
/*     */   public Double getHkc077() {
/* 121 */     return this.hkc077;
/*     */   }
/*     */   public void setHkc077(Double hkc077) {
/* 124 */     this.hkc077 = hkc077;
/*     */   }
/*     */   public String getHkc078() {
/* 127 */     return this.hkc078;
/*     */   }
/*     */   public void setHkc078(String hkc078) {
/* 130 */     this.hkc078 = hkc078;
/*     */   }
/*     */   public String getHkc079() {
/* 133 */     return this.hkc079;
/*     */   }
/*     */   public void setHkc079(String hkc079) {
/* 136 */     this.hkc079 = hkc079;
/*     */   }
/*     */   public String getAac003() {
/* 139 */     return this.aac003;
/*     */   }
/*     */   public void setAac003(String aac003) {
/* 142 */     this.aac003 = aac003;
/*     */   }
/*     */   public String getAae135() {
/* 145 */     return this.aae135;
/*     */   }
/*     */   public void setAae135(String aae135) {
/* 148 */     this.aae135 = aae135;
/*     */   }
/*     */   public String getHkc142() {
/* 151 */     return this.hkc142;
/*     */   }
/*     */   public void setHkc142(String hkc142) {
/* 154 */     this.hkc142 = hkc142;
/*     */   }
/*     */   public String getHkc303() {
/* 157 */     return this.hkc303;
/*     */   }
/*     */   public void setHkc303(String hkc303) {
/* 160 */     this.hkc303 = hkc303;
/*     */   }
/*     */   public String getAaz308() {
/* 163 */     return this.aaz308;
/*     */   }
/*     */   public void setAaz308(String aaz308) {
/* 166 */     this.aaz308 = aaz308;
/*     */   }
/*     */   public String getFlag() {
/* 169 */     return this.flag;
/*     */   }
/*     */   public void setFlag(String flag) {
/* 172 */     this.flag = flag;
/*     */   }
/*     */   public String getHkc052_q() {
/* 175 */     return this.hkc052_q;
/*     */   }
/*     */   public void setHkc052_q(String hkc052_q) {
/* 178 */     this.hkc052_q = hkc052_q;
/*     */   }
/*     */   public Double getHkc054() {
/* 181 */     return this.hkc054;
/*     */   }
/*     */   public void setHkc054(Double hkc054) {
/* 184 */     this.hkc054 = hkc054;
/*     */   }
/*     */   public String getHkc078_q() {
/* 187 */     return this.hkc078_q;
/*     */   }
/*     */   public void setHkc078_q(String hkc078_q) {
/* 190 */     this.hkc078_q = hkc078_q;
/*     */   }
/*     */   public String getHkc079_q() {
/* 193 */     return this.hkc079_q;
/*     */   }
/*     */   public void setHkc079_q(String hkc079_q) {
/* 196 */     this.hkc079_q = hkc079_q;
/*     */   }
/*     */   public String getEab009() {
/* 199 */     return this.eab009;
/*     */   }
/*     */   public void setEab009(String eab009) {
/* 202 */     this.eab009 = eab009;
/*     */   }
/*     */   public String getEab030() {
/* 205 */     return this.eab030;
/*     */   }
/*     */   public void setEab030(String eab030) {
/* 208 */     this.eab030 = eab030;
/*     */   }
/*     */   public String getAae013() {
/* 211 */     return this.aae013;
/*     */   }
/*     */   public void setAae013(String aae013) {
/* 214 */     this.aae013 = aae013;
/*     */   }
/*     */   public String getEac061() {
/* 217 */     return this.eac061;
/*     */   }
/*     */   public void setEac061(String eac061) {
/* 220 */     this.eac061 = eac061;
/*     */   }
/*     */   public Long getOpseno() {
/* 223 */     return this.opseno;
/*     */   }
/*     */   public void setOpseno(Long opseno) {
/* 226 */     this.opseno = opseno;
/*     */   }
/*     */   public Long getFunctionid() {
/* 229 */     return this.functionid;
/*     */   }
/*     */   public void setFunctionid(Long functionid) {
/* 232 */     this.functionid = functionid;
/*     */   }
/*     */   public String getHkc009() {
/* 235 */     return this.hkc009;
/*     */   }
/*     */   public void setHkc009(String hkc009) {
/* 238 */     this.hkc009 = hkc009;
/*     */   }
/*     */   public String getHkc013() {
/* 241 */     return this.hkc013;
/*     */   }
/*     */   public void setHkc013(String hkc013) {
/* 244 */     this.hkc013 = hkc013;
/*     */   }
/*     */   public String getHkc010() {
/* 247 */     return this.hkc010;
/*     */   }
/*     */   public void setHkc010(String hkc010) {
/* 250 */     this.hkc010 = hkc010;
/*     */   }
/*     */   public Double getHkc014() {
/* 253 */     return this.hkc014;
/*     */   }
/*     */   public void setHkc014(Double hkc014) {
/* 256 */     this.hkc014 = hkc014;
/*     */   }
/*     */   public Double getHkc176() {
/* 259 */     return this.hkc176;
/*     */   }
/*     */   public void setHkc176(Double hkc176) {
/* 262 */     this.hkc176 = hkc176;
/*     */   }
/*     */   public String getHkc178() {
/* 265 */     return this.hkc178;
/*     */   }
/*     */   public void setHkc178(String hkc178) {
/* 268 */     this.hkc178 = hkc178;
/*     */   }
/*     */   public Double getHkc177() {
/* 271 */     return this.hkc177;
/*     */   }
/*     */   public void setHkc177(Double hkc177) {
/* 274 */     this.hkc177 = hkc177;
/*     */   }
/*     */   public Long getAke010S() {
/* 277 */     return this.ake010S;
/*     */   }
/*     */   public void setAke010S(Long ake010S) {
/* 280 */     this.ake010S = ake010S;
/*     */   }
/*     */   public Long getAke010E() {
/* 283 */     return this.ake010E;
/*     */   }
/*     */   public void setAke010E(Long ake010E) {
/* 286 */     this.ake010E = ake010E;
/*     */   }
/*     */   public Double getExpsum() {
/* 289 */     return this.expsum;
/*     */   }
/*     */   public void setExpsum(Double expsum) {
/* 292 */     this.expsum = expsum;
/*     */   }
/*     */   public List<MedExpensesDTO> getExpData() {
/* 295 */     return this.expData;
/*     */   }
/*     */   public void setExpData(List<MedExpensesDTO> expData) {
/* 298 */     this.expData = expData;
/*     */   }
/*     */   public String getGridexpData() {
/* 301 */     return this.gridexpData;
/*     */   }
/*     */   public void setGridexpData(String gridexpData) {
/* 304 */     this.gridexpData = gridexpData;
/*     */   }
/*     */   public String getBxzqflag() {
/* 307 */     return this.bxzqflag;
/*     */   }
/*     */   public void setBxzqflag(String bxzqflag) {
/* 310 */     this.bxzqflag = bxzqflag;
/*     */   }
/*     */   public String getBxzq() {
/* 313 */     return this.bxzq;
/*     */   }
/*     */   public void setBxzq(String bxzq) {
/* 316 */     this.bxzq = bxzq;
/*     */   }
/*     */   public Long getBxzq_S() {
/* 319 */     return this.bxzq_S;
/*     */   }
/*     */   public void setBxzq_S(Long bxzq_S) {
/* 322 */     this.bxzq_S = bxzq_S;
/*     */   }
/*     */   public Long getBxzq_E() {
/* 325 */     return this.bxzq_E;
/*     */   }
/*     */   public void setBxzq_E(Long bxzq_E) {
/* 328 */     this.bxzq_E = bxzq_E;
/*     */   }
/*     */   public String getHkc200() {
/* 331 */     return this.hkc200;
/*     */   }
/*     */   public void setHkc200(String hkc200) {
/* 334 */     this.hkc200 = hkc200;
/*     */   }
/*     */   public String getAae008() {
/* 337 */     return this.aae008;
/*     */   }
/*     */   public void setAae008(String aae008) {
/* 340 */     this.aae008 = aae008;
/*     */   }
/*     */   public String getAae010() {
/* 343 */     return this.aae010;
/*     */   }
/*     */   public void setAae010(String aae010) {
/* 346 */     this.aae010 = aae010;
/*     */   }
/*     */   public String getHkc301() {
/* 349 */     return this.hkc301;
/*     */   }
/*     */   public void setHkc301(String hkc301) {
/* 352 */     this.hkc301 = hkc301;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\civilmedical\civilmedclaimsaudit\CivilMedClaimsAuditForm.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
