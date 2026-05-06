/*     */ package WEB.com.insigma.siis.local.business.landlessmgmt.bs;
/*     */ 
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.UnitsInsureDTO;
/*     */ import java.io.Serializable;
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
/*     */ public class InsuredRegisterDTO
/*     */   implements Serializable
/*     */ {
/*     */   private static final long serialVersionUID = 1L;
/*     */   private List<UnitsInsureDTO> insureItems;
/*     */   private Long aic020;
/*     */   private Double totalMoney;
/*     */   private Double offsetMoney;
/*     */   private Double payMoney;
/*     */   private Double balanceMoney;
/*     */   private String aac050;
/*     */   private String aae160;
/*     */   private Long aae035;
/*     */   private String aab301;
/*     */   private String eab009;
/*     */   private String eab030;
/*     */   private String eac068;
/*     */   private String eac101;
/*     */   private String aae006;
/*     */   private String eac066;
/*     */   private String aac013;
/*     */   private String eac148;
/*     */   private Long aac001;
/*     */   private Long aaz001num;
/*     */   private String aaa121;
/*     */   private Long aaz002;
/*     */   private Long aaz289;
/*     */   private String eac001;
/*     */   private String aae135;
/*     */   private String insureItemsJson;
/*     */   
/*     */   public String getInsureItemsJson() {
/*  57 */     return this.insureItemsJson;
/*     */   }
/*     */   public void setInsureItemsJson(String insureItemsJson) {
/*  60 */     this.insureItemsJson = insureItemsJson;
/*     */   }
/*     */   public String getAae135() {
/*  63 */     return this.aae135;
/*     */   }
/*     */   public void setAae135(String aae135) {
/*  66 */     this.aae135 = aae135;
/*     */   }
/*     */   public String getEac001() {
/*  69 */     return this.eac001;
/*     */   }
/*     */   public void setEac001(String eac001) {
/*  72 */     this.eac001 = eac001;
/*     */   }
/*     */   
/*     */   public Long getAaz289() {
/*  76 */     return this.aaz289;
/*     */   }
/*     */   
/*     */   public void setAaz289(Long aaz289) {
/*  80 */     this.aaz289 = aaz289;
/*     */   }
/*     */   
/*     */   public Long getAaz002() {
/*  84 */     return this.aaz002;
/*     */   }
/*     */   
/*     */   public void setAaz002(Long aaz002) {
/*  88 */     this.aaz002 = aaz002;
/*     */   }
/*     */   
/*     */   public String getAaa121() {
/*  92 */     return this.aaa121;
/*     */   }
/*     */   
/*     */   public void setAaa121(String aaa121) {
/*  96 */     this.aaa121 = aaa121;
/*     */   }
/*     */   
/*     */   public String getAac050() {
/* 100 */     return this.aac050;
/*     */   }
/*     */   
/*     */   public void setAac050(String aac050) {
/* 104 */     this.aac050 = aac050;
/*     */   }
/*     */   
/*     */   public String getAae160() {
/* 108 */     return this.aae160;
/*     */   }
/*     */   
/*     */   public void setAae160(String aae160) {
/* 112 */     this.aae160 = aae160;
/*     */   }
/*     */   
/*     */   public Long getAae035() {
/* 116 */     return this.aae035;
/*     */   }
/*     */   
/*     */   public void setAae035(Long aae035) {
/* 120 */     this.aae035 = aae035;
/*     */   }
/*     */   
/*     */   public String getAab301() {
/* 124 */     return this.aab301;
/*     */   }
/*     */   
/*     */   public void setAab301(String aab301) {
/* 128 */     this.aab301 = aab301;
/*     */   }
/*     */   
/*     */   public String getEab009() {
/* 132 */     return this.eab009;
/*     */   }
/*     */   
/*     */   public void setEab009(String eab009) {
/* 136 */     this.eab009 = eab009;
/*     */   }
/*     */   
/*     */   public String getEab030() {
/* 140 */     return this.eab030;
/*     */   }
/*     */   
/*     */   public void setEab030(String eab030) {
/* 144 */     this.eab030 = eab030;
/*     */   }
/*     */   
/*     */   public String getEac068() {
/* 148 */     return this.eac068;
/*     */   }
/*     */   
/*     */   public void setEac068(String eac068) {
/* 152 */     this.eac068 = eac068;
/*     */   }
/*     */   
/*     */   public String getEac101() {
/* 156 */     return this.eac101;
/*     */   }
/*     */   
/*     */   public void setEac101(String eac101) {
/* 160 */     this.eac101 = eac101;
/*     */   }
/*     */   
/*     */   public String getAae006() {
/* 164 */     return this.aae006;
/*     */   }
/*     */   
/*     */   public void setAae006(String aae006) {
/* 168 */     this.aae006 = aae006;
/*     */   }
/*     */   
/*     */   public String getEac066() {
/* 172 */     return this.eac066;
/*     */   }
/*     */   
/*     */   public void setEac066(String eac066) {
/* 176 */     this.eac066 = eac066;
/*     */   }
/*     */   
/*     */   public String getAac013() {
/* 180 */     return this.aac013;
/*     */   }
/*     */   
/*     */   public void setAac013(String aac013) {
/* 184 */     this.aac013 = aac013;
/*     */   }
/*     */   
/*     */   public String getEac148() {
/* 188 */     return this.eac148;
/*     */   }
/*     */   
/*     */   public void setEac148(String eac148) {
/* 192 */     this.eac148 = eac148;
/*     */   }
/*     */   
/*     */   public Long getAac001() {
/* 196 */     return this.aac001;
/*     */   }
/*     */   
/*     */   public void setAac001(Long aac001) {
/* 200 */     this.aac001 = aac001;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Long getAaz001num() {
/* 206 */     return this.aaz001num;
/*     */   }
/*     */   public void setAaz001num(Long aaz001num) {
/* 209 */     this.aaz001num = aaz001num;
/*     */   }
/*     */   public Double getBalanceMoney() {
/* 212 */     return this.balanceMoney;
/*     */   }
/*     */   
/*     */   public void setBalanceMoney(Double balanceMoney) {
/* 216 */     this.balanceMoney = balanceMoney;
/*     */   }
/*     */   
/*     */   public Double getTotalMoney() {
/* 220 */     return this.totalMoney;
/*     */   }
/*     */   
/*     */   public void setTotalMoney(Double totalMoney) {
/* 224 */     this.totalMoney = totalMoney;
/*     */   }
/*     */   
/*     */   public Double getOffsetMoney() {
/* 228 */     return this.offsetMoney;
/*     */   }
/*     */   
/*     */   public void setOffsetMoney(Double offsetMoney) {
/* 232 */     this.offsetMoney = offsetMoney;
/*     */   }
/*     */   
/*     */   public Double getPayMoney() {
/* 236 */     return this.payMoney;
/*     */   }
/*     */   
/*     */   public void setPayMoney(Double payMoney) {
/* 240 */     this.payMoney = payMoney;
/*     */   }
/*     */   
/*     */   public Long getAic020() {
/* 244 */     return this.aic020;
/*     */   }
/*     */   
/*     */   public void setAic020(Long aic020) {
/* 248 */     this.aic020 = aic020;
/*     */   }
/*     */   
/*     */   public List<UnitsInsureDTO> getInsureItems() {
/* 252 */     return this.insureItems;
/*     */   }
/*     */   
/*     */   public void setInsureItems(List<UnitsInsureDTO> insureItems) {
/* 256 */     this.insureItems = insureItems;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\landlessmgmt\bs\InsuredRegisterDTO.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
