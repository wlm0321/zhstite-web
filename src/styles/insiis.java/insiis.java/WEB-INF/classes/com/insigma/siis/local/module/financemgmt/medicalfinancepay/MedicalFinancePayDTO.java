/*     */ package WEB.com.insigma.siis.local.module.financemgmt.medicalfinancepay;
/*     */ 
/*     */ import com.insigma.siis.local.business.finance.bs.Ad11DTO;
/*     */ import java.io.Serializable;
/*     */ import java.util.Date;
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
/*     */ public class MedicalFinancePayDTO
/*     */   implements Serializable
/*     */ {
/*     */   private String ead001s;
/*     */   private String aaa121_s;
/*     */   private Long ead014;
/*     */   private Date ead131;
/*     */   private String ead040;
/*     */   private String aae008;
/*     */   private String aae009;
/*     */   private String aae010;
/*     */   private String sum;
/*     */   private String eaz052;
/*     */   private String eaz052s;
/*     */   private boolean flag;
/*     */   private boolean status;
/*     */   private String aaa121;
/*     */   private List<Long> ead001_s;
/*     */   private List<Ad11DTO> list;
/*     */   private String aae013;
/*     */   private String aae036s;
/*     */   private Long aac001s;
/*     */   private boolean aae117s;
/*     */   private String aac003;
/*     */   private String biaoji;
/*     */   private Long ead050;
/*     */   
/*     */   public Long getEad050() {
/* 118 */     return this.ead050;
/*     */   }
/*     */   
/*     */   public void setEad050(Long ead050) {
/* 122 */     this.ead050 = ead050;
/*     */   }
/*     */   
/*     */   public String getBiaoji() {
/* 126 */     return this.biaoji;
/*     */   }
/*     */   
/*     */   public void setBiaoji(String biaoji) {
/* 130 */     this.biaoji = biaoji;
/*     */   }
/*     */   
/*     */   public String getAac003() {
/* 134 */     return this.aac003;
/*     */   }
/*     */   
/*     */   public void setAac003(String aac003) {
/* 138 */     this.aac003 = aac003;
/*     */   }
/*     */   
/*     */   public boolean getAae117s() {
/* 142 */     return this.aae117s;
/*     */   }
/*     */   
/*     */   public void setAae117s(boolean aae117s) {
/* 146 */     this.aae117s = aae117s;
/*     */   }
/*     */   
/*     */   public String getAae013() {
/* 150 */     return this.aae013;
/*     */   }
/*     */   
/*     */   public void setAae013(String aae013) {
/* 154 */     this.aae013 = aae013;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getAae009() {
/* 161 */     return this.aae009;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getAae010() {
/* 168 */     return this.aae010;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getAae008() {
/* 175 */     return this.aae008;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Long getEad014() {
/* 183 */     return this.ead014;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getEad040() {
/* 190 */     return this.ead040;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Date getEad131() {
/* 197 */     return this.ead131;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getEaz052() {
/* 204 */     return this.eaz052;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<Ad11DTO> getList() {
/* 211 */     return this.list;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean getFlag() {
/* 218 */     return this.flag;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean getStatus() {
/* 225 */     return this.status;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setAae009(String newVal) {
/* 234 */     this.aae009 = newVal;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setAae010(String newVal) {
/* 243 */     this.aae010 = newVal;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setAae008(String newVal) {
/* 252 */     this.aae008 = newVal;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setEad014(Long newVal) {
/* 263 */     this.ead014 = newVal;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setEad040(String newVal) {
/* 272 */     this.ead040 = newVal;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setEad131(Date newVal) {
/* 281 */     this.ead131 = newVal;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setEaz052(String newVal) {
/* 290 */     this.eaz052 = newVal;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setFlag(boolean newVal) {
/* 299 */     this.flag = newVal;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setList(List<Ad11DTO> newVal) {
/* 308 */     this.list = newVal;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setStatus(boolean newVal) {
/* 317 */     this.status = newVal;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<Long> getEad001_s() {
/* 324 */     return this.ead001_s;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setEad001_s(List<Long> newVal) {
/* 333 */     this.ead001_s = newVal;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getAaa121() {
/* 340 */     return this.aaa121;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setAaa121(String newVal) {
/* 349 */     this.aaa121 = newVal;
/*     */   }
/*     */   
/*     */   public String getAaa121_s() {
/* 353 */     return this.aaa121_s;
/*     */   }
/*     */   
/*     */   public void setAaa121_s(String aaa121_s) {
/* 357 */     this.aaa121_s = aaa121_s;
/*     */   }
/*     */   
/*     */   public String getSum() {
/* 361 */     return this.sum;
/*     */   }
/*     */   
/*     */   public void setSum(String sum) {
/* 365 */     this.sum = sum;
/*     */   }
/*     */   
/*     */   public String getAae036s() {
/* 369 */     return this.aae036s;
/*     */   }
/*     */   
/*     */   public void setAae036s(String aae036s) {
/* 373 */     this.aae036s = aae036s;
/*     */   }
/*     */   
/*     */   public String getEaz052s() {
/* 377 */     return this.eaz052s;
/*     */   }
/*     */   
/*     */   public void setEaz052s(String eaz052s) {
/* 381 */     this.eaz052s = eaz052s;
/*     */   }
/*     */   
/*     */   public String getEad001s() {
/* 385 */     return this.ead001s;
/*     */   }
/*     */   
/*     */   public void setEad001s(String ead001s) {
/* 389 */     this.ead001s = ead001s;
/*     */   }
/*     */   
/*     */   public Long getAac001s() {
/* 393 */     return this.aac001s;
/*     */   }
/*     */   
/*     */   public void setAac001s(Long aac001s) {
/* 397 */     this.aac001s = aac001s;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\financemgmt\medicalfinancepay\MedicalFinancePayDTO.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
