/*     */ package WEB.com.insigma.siis.local.business.archivesmgmt.cardmgmt.entity;
/*     */ 
/*     */ import java.io.Serializable;
/*     */ import java.sql.Blob;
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
/*     */ public class Ac97
/*     */   implements Serializable
/*     */ {
/*     */   private String eac051;
/*     */   private String aae135;
/*     */   private String aac003;
/*     */   private String aac004;
/*     */   private String eac001;
/*     */   private String eac113;
/*     */   private String eac114;
/*     */   private Blob aac157;
/*     */   private String eab001;
/*     */   private String aab004;
/*     */   private String aae011;
/*     */   private Date aae036;
/*     */   private String eac109;
/*     */   private String eac052;
/*     */   private String eac115;
/*     */   private String eac116;
/*     */   private String aae013;
/*     */   
/*     */   public Ac97(String eac051, String aae135, String aac003, String aac004, String eac001, String eac113, String eac114, Blob aac157, String eab001, String aab004, String aae011, Date aae036, String eac109, String eac052, String eac115, String eac116, String aae013) {
/*  66 */     this.eac051 = eac051;
/*  67 */     this.aae135 = aae135;
/*  68 */     this.aac003 = aac003;
/*  69 */     this.aac004 = aac004;
/*  70 */     this.eac001 = eac001;
/*  71 */     this.eac113 = eac113;
/*  72 */     this.eac114 = eac114;
/*  73 */     this.aac157 = aac157;
/*  74 */     this.eab001 = eab001;
/*  75 */     this.aab004 = aab004;
/*  76 */     this.aae011 = aae011;
/*  77 */     this.aae036 = aae036;
/*  78 */     this.eac109 = eac109;
/*  79 */     this.eac052 = eac052;
/*  80 */     this.eac115 = eac115;
/*  81 */     this.eac116 = eac116;
/*  82 */     this.aae013 = aae013;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Ac97() {}
/*     */ 
/*     */   
/*     */   public Ac97(String eac051) {
/*  91 */     this.eac051 = eac051;
/*     */   }
/*     */   
/*     */   public String getEac051() {
/*  95 */     return this.eac051;
/*     */   }
/*     */   
/*     */   public void setEac051(String eac051) {
/*  99 */     this.eac051 = eac051;
/*     */   }
/*     */   
/*     */   public String getAae135() {
/* 103 */     return this.aae135;
/*     */   }
/*     */   
/*     */   public void setAae135(String aae135) {
/* 107 */     this.aae135 = aae135;
/*     */   }
/*     */   
/*     */   public String getAac003() {
/* 111 */     return this.aac003;
/*     */   }
/*     */   
/*     */   public void setAac003(String aac003) {
/* 115 */     this.aac003 = aac003;
/*     */   }
/*     */   
/*     */   public String getAac004() {
/* 119 */     return this.aac004;
/*     */   }
/*     */   
/*     */   public void setAac004(String aac004) {
/* 123 */     this.aac004 = aac004;
/*     */   }
/*     */   
/*     */   public String getEac001() {
/* 127 */     return this.eac001;
/*     */   }
/*     */   
/*     */   public void setEac001(String eac001) {
/* 131 */     this.eac001 = eac001;
/*     */   }
/*     */   
/*     */   public String getEac113() {
/* 135 */     return this.eac113;
/*     */   }
/*     */   
/*     */   public void setEac113(String eac113) {
/* 139 */     this.eac113 = eac113;
/*     */   }
/*     */   
/*     */   public String getEac114() {
/* 143 */     return this.eac114;
/*     */   }
/*     */   
/*     */   public void setEac114(String eac114) {
/* 147 */     this.eac114 = eac114;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Blob getAac157() {
/* 153 */     return this.aac157;
/*     */   }
/*     */   
/*     */   public void setAac157(Blob aac157) {
/* 157 */     this.aac157 = aac157;
/*     */   }
/*     */   
/*     */   public String getEab001() {
/* 161 */     return this.eab001;
/*     */   }
/*     */   
/*     */   public void setEab001(String eab001) {
/* 165 */     this.eab001 = eab001;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getAae011() {
/* 170 */     return this.aae011;
/*     */   }
/*     */   
/*     */   public void setAae011(String aae011) {
/* 174 */     this.aae011 = aae011;
/*     */   }
/*     */   
/*     */   public Date getAae036() {
/* 178 */     return this.aae036;
/*     */   }
/*     */   
/*     */   public void setAae036(Date aae036) {
/* 182 */     this.aae036 = aae036;
/*     */   }
/*     */   
/*     */   public String getEac109() {
/* 186 */     return this.eac109;
/*     */   }
/*     */   
/*     */   public void setEac109(String eac109) {
/* 190 */     this.eac109 = eac109;
/*     */   }
/*     */   
/*     */   public String getEac052() {
/* 194 */     return this.eac052;
/*     */   }
/*     */   
/*     */   public void setEac052(String eac052) {
/* 198 */     this.eac052 = eac052;
/*     */   }
/*     */   
/*     */   public String getEac115() {
/* 202 */     return this.eac115;
/*     */   }
/*     */   
/*     */   public void setEac115(String eac115) {
/* 206 */     this.eac115 = eac115;
/*     */   }
/*     */   
/*     */   public String getEac116() {
/* 210 */     return this.eac116;
/*     */   }
/*     */   
/*     */   public void setEac116(String eac116) {
/* 214 */     this.eac116 = eac116;
/*     */   }
/*     */   
/*     */   public String getAae013() {
/* 218 */     return this.aae013;
/*     */   }
/*     */   
/*     */   public void setAae013(String aae013) {
/* 222 */     this.aae013 = aae013;
/*     */   }
/*     */   
/*     */   public String getAab004() {
/* 226 */     return this.aab004;
/*     */   }
/*     */   
/*     */   public void setAab004(String aab004) {
/* 230 */     this.aab004 = aab004;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\archivesmgmt\cardmgmt\entity\Ac97.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
