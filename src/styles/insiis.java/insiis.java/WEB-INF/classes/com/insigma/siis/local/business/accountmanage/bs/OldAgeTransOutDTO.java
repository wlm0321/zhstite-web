/*     */ package WEB.com.insigma.siis.local.business.accountmanage.bs;
/*     */ 
/*     */ import com.insigma.siis.local.business.accountmanage.bs.OldagePayBaseParaDTO;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class OldAgeTransOutDTO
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
/*  31 */   private Double lastyearmoney = Double.valueOf(0.0D);
/*  32 */   private Double lastyearpersonmoney = Double.valueOf(0.0D);
/*  33 */   private Double lastyearaccrual = Double.valueOf(0.0D);
/*  34 */   private Double lastyearpersonaccrual = Double.valueOf(0.0D);
/*  35 */   private Double thisyearmoney = Double.valueOf(0.0D);
/*  36 */   private Double thisyearpersonmoney = Double.valueOf(0.0D);
/*  37 */   private Double lateryearmoney = Double.valueOf(0.0D);
/*  38 */   private Double lateryearpersonmoney = Double.valueOf(0.0D);
/*  39 */   private Double tcbf = Double.valueOf(0.0D);
/*  40 */   private Double zyze = Double.valueOf(0.0D);
/*  41 */   private Long aic042 = Long.valueOf(0L);
/*  42 */   private Long aic079 = Long.valueOf(0L);
/*  43 */   private Long aic001 = Long.valueOf(0L); private Long lasttime; private String aae013;
/*  44 */   private Long eac020 = Long.valueOf(0L);
/*     */   
/*     */   private List<OldagePayBaseParaDTO> list;
/*     */   
/*     */   public String getAae013() {
/*  49 */     return this.aae013;
/*     */   }
/*     */   public void setAae013(String aae013) {
/*  52 */     this.aae013 = aae013;
/*     */   }
/*     */   public Long getAac001() {
/*  55 */     return this.aac001;
/*     */   }
/*     */   public void setAac001(Long aac001) {
/*  58 */     this.aac001 = aac001;
/*     */   }
/*     */   public Long getAaz001() {
/*  61 */     return this.aaz001;
/*     */   }
/*     */   public void setAaz001(Long aaz001) {
/*  64 */     this.aaz001 = aaz001;
/*     */   }
/*     */   public String getEac001() {
/*  67 */     return this.eac001;
/*     */   }
/*     */   public void setEac001(String eac001) {
/*  70 */     this.eac001 = eac001;
/*     */   }
/*     */   public String getAac003() {
/*  73 */     return this.aac003;
/*     */   }
/*     */   public void setAac003(String aac003) {
/*  76 */     this.aac003 = aac003;
/*     */   }
/*     */   public String getEac165() {
/*  79 */     return this.eac165;
/*     */   }
/*     */   public void setEac165(String eac165) {
/*  82 */     this.eac165 = eac165;
/*     */   }
/*     */   public Long getAaz159() {
/*  85 */     return this.aaz159;
/*     */   }
/*     */   public void setAaz159(Long aaz159) {
/*  88 */     this.aaz159 = aaz159;
/*     */   }
/*     */   public String getAae140() {
/*  91 */     return this.aae140;
/*     */   }
/*     */   public void setAae140(String aae140) {
/*  94 */     this.aae140 = aae140;
/*     */   }
/*     */   public String getEac071() {
/*  97 */     return this.eac071;
/*     */   }
/*     */   public void setEac071(String eac071) {
/* 100 */     this.eac071 = eac071;
/*     */   }
/*     */   public String getAac077() {
/* 103 */     return this.aac077;
/*     */   }
/*     */   public void setAac077(String aac077) {
/* 106 */     this.aac077 = aac077;
/*     */   }
/*     */   public String getAac076() {
/* 109 */     return this.aac076;
/*     */   }
/*     */   public void setAac076(String aac076) {
/* 112 */     this.aac076 = aac076;
/*     */   }
/*     */   public String getEac073() {
/* 115 */     return this.eac073;
/*     */   }
/*     */   public void setEac073(String eac073) {
/* 118 */     this.eac073 = eac073;
/*     */   }
/*     */   public String getAac080() {
/* 121 */     return this.aac080;
/*     */   }
/*     */   public void setAac080(String aac080) {
/* 124 */     this.aac080 = aac080;
/*     */   }
/*     */   public String getAac078() {
/* 127 */     return this.aac078;
/*     */   }
/*     */   public void setAac078(String aac078) {
/* 130 */     this.aac078 = aac078;
/*     */   }
/*     */   public String getAac013() {
/* 133 */     return this.aac013;
/*     */   }
/*     */   public void setAac013(String aac013) {
/* 136 */     this.aac013 = aac013;
/*     */   }
/*     */   public String getAac079() {
/* 139 */     return this.aac079;
/*     */   }
/*     */   public void setAac079(String aac079) {
/* 142 */     this.aac079 = aac079;
/*     */   }
/*     */   public String getAae160() {
/* 145 */     return this.aae160;
/*     */   }
/*     */   public void setAae160(String aae160) {
/* 148 */     this.aae160 = aae160;
/*     */   }
/*     */   public Double getLastyearmoney() {
/* 151 */     return this.lastyearmoney;
/*     */   }
/*     */   public void setLastyearmoney(Double lastyearmoney) {
/* 154 */     this.lastyearmoney = lastyearmoney;
/*     */   }
/*     */   public Double getLastyearpersonmoney() {
/* 157 */     return this.lastyearpersonmoney;
/*     */   }
/*     */   public void setLastyearpersonmoney(Double lastyearpersonmoney) {
/* 160 */     this.lastyearpersonmoney = lastyearpersonmoney;
/*     */   }
/*     */   public Double getLastyearaccrual() {
/* 163 */     return this.lastyearaccrual;
/*     */   }
/*     */   public void setLastyearaccrual(Double lastyearaccrual) {
/* 166 */     this.lastyearaccrual = lastyearaccrual;
/*     */   }
/*     */   public Double getLastyearpersonaccrual() {
/* 169 */     return this.lastyearpersonaccrual;
/*     */   }
/*     */   public void setLastyearpersonaccrual(Double lastyearpersonaccrual) {
/* 172 */     this.lastyearpersonaccrual = lastyearpersonaccrual;
/*     */   }
/*     */   public Double getThisyearmoney() {
/* 175 */     return this.thisyearmoney;
/*     */   }
/*     */   public void setThisyearmoney(Double thisyearmoney) {
/* 178 */     this.thisyearmoney = thisyearmoney;
/*     */   }
/*     */   public Double getThisyearpersonmoney() {
/* 181 */     return this.thisyearpersonmoney;
/*     */   }
/*     */   public void setThisyearpersonmoney(Double thisyearpersonmoney) {
/* 184 */     this.thisyearpersonmoney = thisyearpersonmoney;
/*     */   }
/*     */   public Double getLateryearmoney() {
/* 187 */     return this.lateryearmoney;
/*     */   }
/*     */   public void setLateryearmoney(Double lateryearmoney) {
/* 190 */     this.lateryearmoney = lateryearmoney;
/*     */   }
/*     */   public Double getLateryearpersonmoney() {
/* 193 */     return this.lateryearpersonmoney;
/*     */   }
/*     */   public void setLateryearpersonmoney(Double lateryearpersonmoney) {
/* 196 */     this.lateryearpersonmoney = lateryearpersonmoney;
/*     */   }
/*     */   public Double getTcbf() {
/* 199 */     return this.tcbf;
/*     */   }
/*     */   public void setTcbf(Double tcbf) {
/* 202 */     this.tcbf = tcbf;
/*     */   }
/*     */   public Double getZyze() {
/* 205 */     return this.zyze;
/*     */   }
/*     */   public void setZyze(Double zyze) {
/* 208 */     this.zyze = zyze;
/*     */   }
/*     */   public Long getAic042() {
/* 211 */     return this.aic042;
/*     */   }
/*     */   public void setAic042(Long aic042) {
/* 214 */     this.aic042 = aic042;
/*     */   }
/*     */   public Long getAic079() {
/* 217 */     return this.aic079;
/*     */   }
/*     */   public void setAic079(Long aic079) {
/* 220 */     this.aic079 = aic079;
/*     */   }
/*     */   public Long getAic001() {
/* 223 */     return this.aic001;
/*     */   }
/*     */   public void setAic001(Long aic001) {
/* 226 */     this.aic001 = aic001;
/*     */   }
/*     */   public Long getEac020() {
/* 229 */     return this.eac020;
/*     */   }
/*     */   public void setEac020(Long eac020) {
/* 232 */     this.eac020 = eac020;
/*     */   }
/*     */   public Long getLasttime() {
/* 235 */     return this.lasttime;
/*     */   }
/*     */   public void setLasttime(Long lasttime) {
/* 238 */     this.lasttime = lasttime;
/*     */   }
/*     */   public List<OldagePayBaseParaDTO> getList() {
/* 241 */     return this.list;
/*     */   }
/*     */   public void setList(List<OldagePayBaseParaDTO> list) {
/* 244 */     this.list = list;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\accountmanage\bs\OldAgeTransOutDTO.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
