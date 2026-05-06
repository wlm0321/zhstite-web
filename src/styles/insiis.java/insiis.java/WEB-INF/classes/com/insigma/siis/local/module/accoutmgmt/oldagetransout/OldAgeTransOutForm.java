/*     */ package WEB.com.insigma.siis.local.module.accoutmgmt.oldagetransout;
/*     */ 
/*     */ import org.apache.struts.action.ActionForm;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class OldAgeTransOutForm
/*     */   extends ActionForm
/*     */ {
/*     */   private Long aac001;
/*     */   private Long aaz001;
/*     */   private String eac001;
/*     */   private String aac003;
/*     */   private String eac165;
/*     */   private Long aaz159;
/*     */   private String aae140;
/*     */   private String eac071;
/*     */   private String aac077;
/*     */   private String aac076;
/*     */   private String eac073;
/*     */   private String aac080;
/*     */   private String aac078;
/*     */   private String aac013;
/*     */   private String aac079;
/*     */   private String aae160;
/*  32 */   private Double lastyearmoney = Double.valueOf(0.0D);
/*  33 */   private Double lastyearpersonmoney = Double.valueOf(0.0D);
/*  34 */   private Double lastyearaccrual = Double.valueOf(0.0D);
/*  35 */   private Double lastyearpersonaccrual = Double.valueOf(0.0D);
/*  36 */   private Double thisyearmoney = Double.valueOf(0.0D);
/*  37 */   private Double thisyearpersonmoney = Double.valueOf(0.0D);
/*  38 */   private Double lateryearmoney = Double.valueOf(0.0D);
/*  39 */   private Double lateryearpersonmoney = Double.valueOf(0.0D);
/*  40 */   private Double tcbf = Double.valueOf(0.0D);
/*  41 */   private Double zyze = Double.valueOf(0.0D);
/*  42 */   private Long aic042 = Long.valueOf(0L);
/*  43 */   private Long aic079 = Long.valueOf(0L);
/*  44 */   private Long aic001 = Long.valueOf(0L); private Long lasttime;
/*  45 */   private Long eac020 = Long.valueOf(0L);
/*     */   private String aae013;
/*     */   
/*     */   public Long getAac001() {
/*  49 */     return this.aac001;
/*     */   }
/*     */   public void setAac001(Long aac001) {
/*  52 */     this.aac001 = aac001;
/*     */   }
/*     */   public Long getAaz001() {
/*  55 */     return this.aaz001;
/*     */   }
/*     */   public void setAaz001(Long aaz001) {
/*  58 */     this.aaz001 = aaz001;
/*     */   }
/*     */   public String getEac001() {
/*  61 */     return this.eac001;
/*     */   }
/*     */   public void setEac001(String eac001) {
/*  64 */     this.eac001 = eac001;
/*     */   }
/*     */   public String getAac003() {
/*  67 */     return this.aac003;
/*     */   }
/*     */   public void setAac003(String aac003) {
/*  70 */     this.aac003 = aac003;
/*     */   }
/*     */   public String getEac165() {
/*  73 */     return this.eac165;
/*     */   }
/*     */   public void setEac165(String eac165) {
/*  76 */     this.eac165 = eac165;
/*     */   }
/*     */   public Long getAaz159() {
/*  79 */     return this.aaz159;
/*     */   }
/*     */   public void setAaz159(Long aaz159) {
/*  82 */     this.aaz159 = aaz159;
/*     */   }
/*     */   public String getAae140() {
/*  85 */     return this.aae140;
/*     */   }
/*     */   public void setAae140(String aae140) {
/*  88 */     this.aae140 = aae140;
/*     */   }
/*     */   public String getEac071() {
/*  91 */     return this.eac071;
/*     */   }
/*     */   public void setEac071(String eac071) {
/*  94 */     this.eac071 = eac071;
/*     */   }
/*     */   public String getAac077() {
/*  97 */     return this.aac077;
/*     */   }
/*     */   public void setAac077(String aac077) {
/* 100 */     this.aac077 = aac077;
/*     */   }
/*     */   public String getAac076() {
/* 103 */     return this.aac076;
/*     */   }
/*     */   public void setAac076(String aac076) {
/* 106 */     this.aac076 = aac076;
/*     */   }
/*     */   public String getEac073() {
/* 109 */     return this.eac073;
/*     */   }
/*     */   public void setEac073(String eac073) {
/* 112 */     this.eac073 = eac073;
/*     */   }
/*     */   public String getAac080() {
/* 115 */     return this.aac080;
/*     */   }
/*     */   public void setAac080(String aac080) {
/* 118 */     this.aac080 = aac080;
/*     */   }
/*     */   public String getAac078() {
/* 121 */     return this.aac078;
/*     */   }
/*     */   public void setAac078(String aac078) {
/* 124 */     this.aac078 = aac078;
/*     */   }
/*     */   public String getAac013() {
/* 127 */     return this.aac013;
/*     */   }
/*     */   public void setAac013(String aac013) {
/* 130 */     this.aac013 = aac013;
/*     */   }
/*     */   public String getAac079() {
/* 133 */     return this.aac079;
/*     */   }
/*     */   public void setAac079(String aac079) {
/* 136 */     this.aac079 = aac079;
/*     */   }
/*     */   public String getAae160() {
/* 139 */     return this.aae160;
/*     */   }
/*     */   public void setAae160(String aae160) {
/* 142 */     this.aae160 = aae160;
/*     */   }
/*     */   public Double getLastyearmoney() {
/* 145 */     return this.lastyearmoney;
/*     */   }
/*     */   public void setLastyearmoney(Double lastyearmoney) {
/* 148 */     this.lastyearmoney = lastyearmoney;
/*     */   }
/*     */   public Double getLastyearpersonmoney() {
/* 151 */     return this.lastyearpersonmoney;
/*     */   }
/*     */   public void setLastyearpersonmoney(Double lastyearpersonmoney) {
/* 154 */     this.lastyearpersonmoney = lastyearpersonmoney;
/*     */   }
/*     */   public Double getLastyearaccrual() {
/* 157 */     return this.lastyearaccrual;
/*     */   }
/*     */   public void setLastyearaccrual(Double lastyearaccrual) {
/* 160 */     this.lastyearaccrual = lastyearaccrual;
/*     */   }
/*     */   public Double getLastyearpersonaccrual() {
/* 163 */     return this.lastyearpersonaccrual;
/*     */   }
/*     */   public void setLastyearpersonaccrual(Double lastyearpersonaccrual) {
/* 166 */     this.lastyearpersonaccrual = lastyearpersonaccrual;
/*     */   }
/*     */   public Double getThisyearmoney() {
/* 169 */     return this.thisyearmoney;
/*     */   }
/*     */   public void setThisyearmoney(Double thisyearmoney) {
/* 172 */     this.thisyearmoney = thisyearmoney;
/*     */   }
/*     */   public Double getThisyearpersonmoney() {
/* 175 */     return this.thisyearpersonmoney;
/*     */   }
/*     */   public void setThisyearpersonmoney(Double thisyearpersonmoney) {
/* 178 */     this.thisyearpersonmoney = thisyearpersonmoney;
/*     */   }
/*     */   public Double getLateryearmoney() {
/* 181 */     return this.lateryearmoney;
/*     */   }
/*     */   public void setLateryearmoney(Double lateryearmoney) {
/* 184 */     this.lateryearmoney = lateryearmoney;
/*     */   }
/*     */   public Double getLateryearpersonmoney() {
/* 187 */     return this.lateryearpersonmoney;
/*     */   }
/*     */   public void setLateryearpersonmoney(Double lateryearpersonmoney) {
/* 190 */     this.lateryearpersonmoney = lateryearpersonmoney;
/*     */   }
/*     */   public Double getTcbf() {
/* 193 */     return this.tcbf;
/*     */   }
/*     */   public void setTcbf(Double tcbf) {
/* 196 */     this.tcbf = tcbf;
/*     */   }
/*     */   public Double getZyze() {
/* 199 */     return this.zyze;
/*     */   }
/*     */   public void setZyze(Double zyze) {
/* 202 */     this.zyze = zyze;
/*     */   }
/*     */   public Long getAic042() {
/* 205 */     return this.aic042;
/*     */   }
/*     */   public void setAic042(Long aic042) {
/* 208 */     this.aic042 = aic042;
/*     */   }
/*     */   public Long getAic079() {
/* 211 */     return this.aic079;
/*     */   }
/*     */   public void setAic079(Long aic079) {
/* 214 */     this.aic079 = aic079;
/*     */   }
/*     */   public Long getAic001() {
/* 217 */     return this.aic001;
/*     */   }
/*     */   public void setAic001(Long aic001) {
/* 220 */     this.aic001 = aic001;
/*     */   }
/*     */   public Long getEac020() {
/* 223 */     return this.eac020;
/*     */   }
/*     */   public void setEac020(Long eac020) {
/* 226 */     this.eac020 = eac020;
/*     */   }
/*     */   public Long getLasttime() {
/* 229 */     return this.lasttime;
/*     */   }
/*     */   public void setLasttime(Long lasttime) {
/* 232 */     this.lasttime = lasttime;
/*     */   }
/*     */   public String getAae013() {
/* 235 */     return this.aae013;
/*     */   }
/*     */   public void setAae013(String aae013) {
/* 238 */     this.aae013 = aae013;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\accoutmgmt\oldagetransout\OldAgeTransOutForm.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
