/*     */ package WEB.com.insigma.siis.local.business.archivesmgmt.cardmgmt.entity;
/*     */ 
/*     */ import java.io.Serializable;
/*     */ import java.util.Date;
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
/*     */ public class Acc1
/*     */   implements Serializable
/*     */ {
/*     */   private Long eaz115;
/*     */   private String eaz118;
/*     */   private Long eac109;
/*     */   private Long aac001;
/*     */   private String eac051;
/*     */   private String eab001;
/*     */   private String aae044;
/*     */   private String eac113;
/*     */   private String eac114;
/*     */   private String aae011;
/*     */   private Date aae036;
/*     */   private String eac052;
/*     */   private String eac115;
/*     */   private String eac116;
/*     */   private String aae013;
/*     */   private String aae135;
/*     */   private String aac003;
/*     */   private String aac004;
/*     */   
/*     */   public Acc1(Long eaz115, String eaz118, Long eac109, Long aac001, String eac051, String eab001, String aae044, String eac113, String eac114, String aae011, Date aae036, String eac052, String eac115, String eac116, String aae013, String aae135, String aac003, String aac004) {
/*  68 */     this.eaz115 = eaz115;
/*  69 */     this.eaz118 = eaz118;
/*  70 */     this.eac109 = eac109;
/*  71 */     this.aac001 = aac001;
/*  72 */     this.eac051 = eac051;
/*  73 */     this.eab001 = eab001;
/*  74 */     this.aae044 = aae044;
/*  75 */     this.eac113 = eac113;
/*  76 */     this.eac114 = eac114;
/*  77 */     this.aae011 = aae011;
/*  78 */     this.aae036 = aae036;
/*  79 */     this.eac052 = eac052;
/*  80 */     this.eac115 = eac115;
/*  81 */     this.eac116 = eac116;
/*  82 */     this.aae013 = aae013;
/*  83 */     this.aae135 = aae135;
/*  84 */     this.aac003 = aac003;
/*  85 */     this.aac004 = aac004;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Acc1() {}
/*     */ 
/*     */   
/*     */   public Acc1(Long eaz115, Long aac001, String eac051, String eab001) {
/*  94 */     this.eaz115 = eaz115;
/*  95 */     this.aac001 = aac001;
/*  96 */     this.eac051 = eac051;
/*  97 */     this.eab001 = eab001;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Long getEaz115() {
/* 103 */     return this.eaz115;
/*     */   }
/*     */   
/*     */   public void setEaz115(Long eaz115) {
/* 107 */     this.eaz115 = eaz115;
/*     */   }
/*     */   
/*     */   public String getEaz118() {
/* 111 */     return this.eaz118;
/*     */   }
/*     */   
/*     */   public void setEaz118(String eaz118) {
/* 115 */     this.eaz118 = eaz118;
/*     */   }
/*     */   
/*     */   public Long getEac109() {
/* 119 */     return this.eac109;
/*     */   }
/*     */   
/*     */   public void setEac109(Long eac109) {
/* 123 */     this.eac109 = eac109;
/*     */   }
/*     */   
/*     */   public Long getAac001() {
/* 127 */     return this.aac001;
/*     */   }
/*     */   
/*     */   public void setAac001(Long aac001) {
/* 131 */     this.aac001 = aac001;
/*     */   }
/*     */   
/*     */   public String getEac051() {
/* 135 */     return this.eac051;
/*     */   }
/*     */   
/*     */   public void setEac051(String eac051) {
/* 139 */     this.eac051 = eac051;
/*     */   }
/*     */   
/*     */   public String getEab001() {
/* 143 */     return this.eab001;
/*     */   }
/*     */   
/*     */   public void setEab001(String eab001) {
/* 147 */     this.eab001 = eab001;
/*     */   }
/*     */   
/*     */   public String getAab004() {
/* 151 */     return this.aae044;
/*     */   }
/*     */   
/*     */   public void setAab004(String aab004) {
/* 155 */     this.aae044 = aab004;
/*     */   }
/*     */   
/*     */   public String getEac113() {
/* 159 */     return this.eac113;
/*     */   }
/*     */   
/*     */   public void setEac113(String eac113) {
/* 163 */     this.eac113 = eac113;
/*     */   }
/*     */   
/*     */   public String getEac114() {
/* 167 */     return this.eac114;
/*     */   }
/*     */   
/*     */   public void setEac114(String eac114) {
/* 171 */     this.eac114 = eac114;
/*     */   }
/*     */   
/*     */   public String getAae011() {
/* 175 */     return this.aae011;
/*     */   }
/*     */   
/*     */   public void setAae011(String aae011) {
/* 179 */     this.aae011 = aae011;
/*     */   }
/*     */   
/*     */   public Date getAae036() {
/* 183 */     return this.aae036;
/*     */   }
/*     */   
/*     */   public void setAae036(Date aae036) {
/* 187 */     this.aae036 = aae036;
/*     */   }
/*     */   
/*     */   public String getEac052() {
/* 191 */     return this.eac052;
/*     */   }
/*     */   
/*     */   public void setEac052(String eac052) {
/* 195 */     this.eac052 = eac052;
/*     */   }
/*     */   
/*     */   public String getEac115() {
/* 199 */     return this.eac115;
/*     */   }
/*     */   
/*     */   public void setEac115(String eac115) {
/* 203 */     this.eac115 = eac115;
/*     */   }
/*     */   
/*     */   public String getEac116() {
/* 207 */     return this.eac116;
/*     */   }
/*     */   
/*     */   public void setEac116(String eac116) {
/* 211 */     this.eac116 = eac116;
/*     */   }
/*     */   
/*     */   public String getAae013() {
/* 215 */     return this.aae013;
/*     */   }
/*     */   
/*     */   public void setAae013(String aae013) {
/* 219 */     this.aae013 = aae013;
/*     */   }
/*     */   
/*     */   public String getAae135() {
/* 223 */     return this.aae135;
/*     */   }
/*     */   
/*     */   public void setAae135(String aae135) {
/* 227 */     this.aae135 = aae135;
/*     */   }
/*     */   
/*     */   public String getAac003() {
/* 231 */     return this.aac003;
/*     */   }
/*     */   
/*     */   public void setAac003(String aac003) {
/* 235 */     this.aac003 = aac003;
/*     */   }
/*     */   
/*     */   public String getAac004() {
/* 239 */     return this.aac004;
/*     */   }
/*     */   
/*     */   public void setAac004(String aac004) {
/* 243 */     this.aac004 = aac004;
/*     */   }
/*     */   
/*     */   public String getAae044() {
/* 247 */     return this.aae044;
/*     */   }
/*     */   
/*     */   public void setAae044(String aae044) {
/* 251 */     this.aae044 = aae044;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\archivesmgmt\cardmgmt\entity\Acc1.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
