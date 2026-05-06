/*     */ package WEB.com.insigma.siis.local.module.cooperativemedicalcare.civilmedreimbursed;
/*     */ 
/*     */ import com.insigma.odin.framework.ActionFormSupport;
/*     */ import com.insigma.siis.local.module.cooperativemedicalcare.civilmedreimbursed.MedExpensesDTO;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ public class CivilMedReimbursedForm
/*     */   extends ActionFormSupport
/*     */ {
/*     */   private static final long serialVersionUID = 1L;
/*     */   private Long aac001;
/*     */   private Long hkc001;
/*     */   private String aac003;
/*     */   private String aae135;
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
/*     */   private Double expsum;
/*     */   private List<MedExpensesDTO> expData;
/*     */   private String gridexpData;
/*     */   
/*     */   public Long getAac001() {
/*  32 */     return this.aac001;
/*     */   }
/*     */   public void setAac001(Long aac001) {
/*  35 */     this.aac001 = aac001;
/*     */   }
/*     */   public Long getHkc001() {
/*  38 */     return this.hkc001;
/*     */   }
/*     */   public void setHkc001(Long hkc001) {
/*  41 */     this.hkc001 = hkc001;
/*     */   }
/*     */   public String getAac003() {
/*  44 */     return this.aac003;
/*     */   }
/*     */   public void setAac003(String aac003) {
/*  47 */     this.aac003 = aac003;
/*     */   }
/*     */   public String getAae135() {
/*  50 */     return this.aae135;
/*     */   }
/*     */   public void setAae135(String aae135) {
/*  53 */     this.aae135 = aae135;
/*     */   }
/*     */   public Long getOpseno() {
/*  56 */     return this.opseno;
/*     */   }
/*     */   public void setOpseno(Long opseno) {
/*  59 */     this.opseno = opseno;
/*     */   }
/*     */   public Long getFunctionid() {
/*  62 */     return this.functionid;
/*     */   }
/*     */   public void setFunctionid(Long functionid) {
/*  65 */     this.functionid = functionid;
/*     */   }
/*     */   public String getHkc009() {
/*  68 */     return this.hkc009;
/*     */   }
/*     */   public void setHkc009(String hkc009) {
/*  71 */     this.hkc009 = hkc009;
/*     */   }
/*     */   public String getHkc013() {
/*  74 */     return this.hkc013;
/*     */   }
/*     */   public void setHkc013(String hkc013) {
/*  77 */     this.hkc013 = hkc013;
/*     */   }
/*     */   public String getHkc010() {
/*  80 */     return this.hkc010;
/*     */   }
/*     */   public void setHkc010(String hkc010) {
/*  83 */     this.hkc010 = hkc010;
/*     */   }
/*     */   public Double getHkc014() {
/*  86 */     return this.hkc014;
/*     */   }
/*     */   public void setHkc014(Double hkc014) {
/*  89 */     this.hkc014 = hkc014;
/*     */   }
/*     */   public Double getHkc176() {
/*  92 */     return this.hkc176;
/*     */   }
/*     */   public void setHkc176(Double hkc176) {
/*  95 */     this.hkc176 = hkc176;
/*     */   }
/*     */   public String getHkc178() {
/*  98 */     return this.hkc178;
/*     */   }
/*     */   public void setHkc178(String hkc178) {
/* 101 */     this.hkc178 = hkc178;
/*     */   }
/*     */   public Double getHkc177() {
/* 104 */     return this.hkc177;
/*     */   }
/*     */   public void setHkc177(Double hkc177) {
/* 107 */     this.hkc177 = hkc177;
/*     */   }
/*     */   public Long getAke010S() {
/* 110 */     return this.ake010S;
/*     */   }
/*     */   public void setAke010S(Long ake010S) {
/* 113 */     this.ake010S = ake010S;
/*     */   }
/*     */   public Long getAke010E() {
/* 116 */     return this.ake010E;
/*     */   }
/*     */   public void setAke010E(Long ake010E) {
/* 119 */     this.ake010E = ake010E;
/*     */   }
/*     */   public Double getExpsum() {
/* 122 */     return this.expsum;
/*     */   }
/*     */   public void setExpsum(Double expsum) {
/* 125 */     this.expsum = expsum;
/*     */   }
/*     */   public List<MedExpensesDTO> getExpData() {
/* 128 */     return this.expData;
/*     */   }
/*     */   public void setExpData(List<MedExpensesDTO> expData) {
/* 131 */     this.expData = expData;
/*     */   }
/*     */   public String getGridexpData() {
/* 134 */     return this.gridexpData;
/*     */   }
/*     */   public void setGridexpData(String gridexpData) {
/* 137 */     this.gridexpData = gridexpData;
/*     */   }
/*     */   public static long getSerialVersionUID() {
/* 140 */     return 1L;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\cooperativemedicalcare\civilmedreimbursed\CivilMedReimbursedForm.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
