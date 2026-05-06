/*     */ package WEB.com.insigma.siis.local.module.maternitymgmt.benefitconfirm;
/*     */ 
/*     */ import com.insigma.odin.framework.ActionFormSupport;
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
/*     */ public class MaternityBenefitConfirmForm
/*     */   extends ActionFormSupport
/*     */ {
/*     */   private static final long serialVersionUID = 1L;
/*     */   private String aaz001;
/*     */   private String benefitListData;
/*     */   private String benefitList1Data;
/*     */   private String benefitList2Data;
/*     */   private String aac001;
/*     */   private String amc026;
/*     */   private String amc024;
/*     */   private String amc020;
/*     */   private String amc021;
/*     */   private String amc022;
/*     */   private String amc028;
/*     */   private String emc001;
/*     */   private String eac079;
/*     */   private String eac080;
/*     */   private String eac081;
/*     */   private String eac082;
/*     */   private String emc002;
/*     */   private String amc029;
/*     */   private String emc003;
/*     */   private String aae019;
/*     */   private String eac046;
/*     */   private String aae145;
/*     */   private String aae008;
/*     */   private String aae010;
/*     */   private String eaz049;
/*     */   private String aae009;
/*     */   private String eac014;
/*     */   private String eac015;
/*     */   private String eac016;
/*     */   private String eae021;
/*     */   private String aae133;
/*     */   private String aae136;
/*     */   private String aae013;
/*     */   private String eae055;
/*     */   private String eae056;
/*     */   private String akb020;
/*     */   private String amc027;
/*     */   private String aaz313;
/*     */   private String amc030;
/*     */   private String amc031;
/*     */   private String aae007s;
/*     */   private String aae006s;
/*     */   private String eac101s;
/*     */   private String messagecontents;
/*     */   private String sendflag;
/*     */   private String addressee;
/*     */   private String ekb020;
/*     */   
/*     */   public String getEkb020() {
/*  99 */     return this.ekb020;
/*     */   }
/*     */   
/*     */   public void setEkb020(String ekb020) {
/* 103 */     this.ekb020 = ekb020;
/*     */   }
/*     */   
/*     */   public String getAddressee() {
/* 107 */     return this.addressee;
/*     */   }
/*     */   
/*     */   public void setAddressee(String addressee) {
/* 111 */     this.addressee = addressee;
/*     */   }
/*     */   
/*     */   public String getAae007s() {
/* 115 */     return this.aae007s;
/*     */   }
/*     */   
/*     */   public void setAae007s(String aae007s) {
/* 119 */     this.aae007s = aae007s;
/*     */   }
/*     */   
/*     */   public String getAae006s() {
/* 123 */     return this.aae006s;
/*     */   }
/*     */   
/*     */   public void setAae006s(String aae006s) {
/* 127 */     this.aae006s = aae006s;
/*     */   }
/*     */   
/*     */   public String getEac101s() {
/* 131 */     return this.eac101s;
/*     */   }
/*     */   
/*     */   public void setEac101s(String eac101s) {
/* 135 */     this.eac101s = eac101s;
/*     */   }
/*     */   
/*     */   public String getMessagecontents() {
/* 139 */     return this.messagecontents;
/*     */   }
/*     */   
/*     */   public void setMessagecontents(String messagecontents) {
/* 143 */     this.messagecontents = messagecontents;
/*     */   }
/*     */   
/*     */   public String getSendflag() {
/* 147 */     return this.sendflag;
/*     */   }
/*     */   
/*     */   public void setSendflag(String sendflag) {
/* 151 */     this.sendflag = sendflag;
/*     */   }
/*     */   
/*     */   public String getAmc031() {
/* 155 */     return this.amc031;
/*     */   }
/*     */   
/*     */   public void setAmc031(String amc031) {
/* 159 */     this.amc031 = amc031;
/*     */   }
/*     */   
/*     */   public String getAaz001() {
/* 163 */     return this.aaz001;
/*     */   }
/*     */   
/*     */   public void setAaz001(String aaz001) {
/* 167 */     this.aaz001 = aaz001;
/*     */   }
/*     */   
/*     */   public String getBenefitList1Data() {
/* 171 */     return this.benefitList1Data;
/*     */   }
/*     */   
/*     */   public void setBenefitList1Data(String benefitList1Data) {
/* 175 */     this.benefitList1Data = benefitList1Data;
/*     */   }
/*     */   
/*     */   public String getBenefitList2Data() {
/* 179 */     return this.benefitList2Data;
/*     */   }
/*     */   
/*     */   public void setBenefitList2Data(String benefitList2Data) {
/* 183 */     this.benefitList2Data = benefitList2Data;
/*     */   }
/*     */   
/*     */   public String getAmc029() {
/* 187 */     return this.amc029;
/*     */   }
/*     */   
/*     */   public void setAmc029(String amc029) {
/* 191 */     this.amc029 = amc029;
/*     */   }
/*     */   
/*     */   public String getAae019() {
/* 195 */     return this.aae019;
/*     */   }
/*     */   
/*     */   public void setAae019(String aae019) {
/* 199 */     this.aae019 = aae019;
/*     */   }
/*     */   
/*     */   public String getEae055() {
/* 203 */     return this.eae055;
/*     */   }
/*     */   
/*     */   public void setEae055(String eae055) {
/* 207 */     this.eae055 = eae055;
/*     */   }
/*     */   
/*     */   public String getEae056() {
/* 211 */     return this.eae056;
/*     */   }
/*     */   
/*     */   public void setEae056(String eae056) {
/* 215 */     this.eae056 = eae056;
/*     */   }
/*     */   
/*     */   public String getBenefitListData() {
/* 219 */     return this.benefitListData;
/*     */   }
/*     */   
/*     */   public void setBenefitListData(String benefitListData) {
/* 223 */     this.benefitListData = benefitListData;
/*     */   }
/*     */   
/*     */   public String getAac001() {
/* 227 */     return this.aac001;
/*     */   }
/*     */   
/*     */   public void setAac001(String aac001) {
/* 231 */     this.aac001 = aac001;
/*     */   }
/*     */   
/*     */   public String getAmc026() {
/* 235 */     return this.amc026;
/*     */   }
/*     */   
/*     */   public void setAmc026(String amc026) {
/* 239 */     this.amc026 = amc026;
/*     */   }
/*     */   
/*     */   public String getAmc020() {
/* 243 */     return this.amc020;
/*     */   }
/*     */   
/*     */   public void setAmc020(String amc020) {
/* 247 */     this.amc020 = amc020;
/*     */   }
/*     */   
/*     */   public String getAmc021() {
/* 251 */     return this.amc021;
/*     */   }
/*     */   
/*     */   public void setAmc021(String amc021) {
/* 255 */     this.amc021 = amc021;
/*     */   }
/*     */   
/*     */   public String getAmc022() {
/* 259 */     return this.amc022;
/*     */   }
/*     */   
/*     */   public void setAmc022(String amc022) {
/* 263 */     this.amc022 = amc022;
/*     */   }
/*     */   
/*     */   public String getAmc028() {
/* 267 */     return this.amc028;
/*     */   }
/*     */   
/*     */   public void setAmc028(String amc028) {
/* 271 */     this.amc028 = amc028;
/*     */   }
/*     */   
/*     */   public String getEmc001() {
/* 275 */     return this.emc001;
/*     */   }
/*     */   
/*     */   public void setEmc001(String emc001) {
/* 279 */     this.emc001 = emc001;
/*     */   }
/*     */   
/*     */   public String getEac079() {
/* 283 */     return this.eac079;
/*     */   }
/*     */   
/*     */   public void setEac079(String eac079) {
/* 287 */     this.eac079 = eac079;
/*     */   }
/*     */   
/*     */   public String getEac080() {
/* 291 */     return this.eac080;
/*     */   }
/*     */   
/*     */   public void setEac080(String eac080) {
/* 295 */     this.eac080 = eac080;
/*     */   }
/*     */   
/*     */   public String getEac081() {
/* 299 */     return this.eac081;
/*     */   }
/*     */   
/*     */   public void setEac081(String eac081) {
/* 303 */     this.eac081 = eac081;
/*     */   }
/*     */   
/*     */   public String getEac082() {
/* 307 */     return this.eac082;
/*     */   }
/*     */   
/*     */   public void setEac082(String eac082) {
/* 311 */     this.eac082 = eac082;
/*     */   }
/*     */   
/*     */   public String getEmc002() {
/* 315 */     return this.emc002;
/*     */   }
/*     */   
/*     */   public void setEmc002(String emc002) {
/* 319 */     this.emc002 = emc002;
/*     */   }
/*     */   
/*     */   public String getEmc003() {
/* 323 */     return this.emc003;
/*     */   }
/*     */   
/*     */   public void setEmc003(String emc003) {
/* 327 */     this.emc003 = emc003;
/*     */   }
/*     */   
/*     */   public String getEac046() {
/* 331 */     return this.eac046;
/*     */   }
/*     */   
/*     */   public void setEac046(String eac046) {
/* 335 */     this.eac046 = eac046;
/*     */   }
/*     */   
/*     */   public String getAae145() {
/* 339 */     return this.aae145;
/*     */   }
/*     */   
/*     */   public void setAae145(String aae145) {
/* 343 */     this.aae145 = aae145;
/*     */   }
/*     */   
/*     */   public String getAae008() {
/* 347 */     return this.aae008;
/*     */   }
/*     */   
/*     */   public void setAae008(String aae008) {
/* 351 */     this.aae008 = aae008;
/*     */   }
/*     */   
/*     */   public String getAae010() {
/* 355 */     return this.aae010;
/*     */   }
/*     */   
/*     */   public void setAae010(String aae010) {
/* 359 */     this.aae010 = aae010;
/*     */   }
/*     */   
/*     */   public String getEac014() {
/* 363 */     return this.eac014;
/*     */   }
/*     */   
/*     */   public void setEac014(String eac014) {
/* 367 */     this.eac014 = eac014;
/*     */   }
/*     */   
/*     */   public String getEac015() {
/* 371 */     return this.eac015;
/*     */   }
/*     */   
/*     */   public void setEac015(String eac015) {
/* 375 */     this.eac015 = eac015;
/*     */   }
/*     */   
/*     */   public String getEac016() {
/* 379 */     return this.eac016;
/*     */   }
/*     */   
/*     */   public void setEac016(String eac016) {
/* 383 */     this.eac016 = eac016;
/*     */   }
/*     */   
/*     */   public String getAae013() {
/* 387 */     return this.aae013;
/*     */   }
/*     */   
/*     */   public void setAae013(String aae013) {
/* 391 */     this.aae013 = aae013;
/*     */   }
/*     */   
/*     */   public String getEae021() {
/* 395 */     return this.eae021;
/*     */   }
/*     */   
/*     */   public void setEae021(String eae021) {
/* 399 */     this.eae021 = eae021;
/*     */   }
/*     */   
/*     */   public String getAae133() {
/* 403 */     return this.aae133;
/*     */   }
/*     */   
/*     */   public void setAae133(String aae133) {
/* 407 */     this.aae133 = aae133;
/*     */   }
/*     */   
/*     */   public String getAae136() {
/* 411 */     return this.aae136;
/*     */   }
/*     */   
/*     */   public void setAae136(String aae136) {
/* 415 */     this.aae136 = aae136;
/*     */   }
/*     */   
/*     */   public String getEaz049() {
/* 419 */     return this.eaz049;
/*     */   }
/*     */   
/*     */   public void setEaz049(String eaz049) {
/* 423 */     this.eaz049 = eaz049;
/*     */   }
/*     */   
/*     */   public String getAae009() {
/* 427 */     return this.aae009;
/*     */   }
/*     */   
/*     */   public void setAae009(String aae009) {
/* 431 */     this.aae009 = aae009;
/*     */   }
/*     */   
/*     */   public String getAmc024() {
/* 435 */     return this.amc024;
/*     */   }
/*     */   
/*     */   public void setAmc024(String amc024) {
/* 439 */     this.amc024 = amc024;
/*     */   }
/*     */   
/*     */   public String getAmc027() {
/* 443 */     return this.amc027;
/*     */   }
/*     */   
/*     */   public void setAmc027(String amc027) {
/* 447 */     this.amc027 = amc027;
/*     */   }
/*     */   
/*     */   public String getAmc030() {
/* 451 */     return this.amc030;
/*     */   }
/*     */   
/*     */   public void setAmc030(String amc030) {
/* 455 */     this.amc030 = amc030;
/*     */   }
/*     */   
/*     */   public String getAaz313() {
/* 459 */     return this.aaz313;
/*     */   }
/*     */   
/*     */   public void setAaz313(String aaz313) {
/* 463 */     this.aaz313 = aaz313;
/*     */   }
/*     */   
/*     */   public static long getSerialVersionUID() {
/* 467 */     return 1L;
/*     */   }
/*     */   
/*     */   public String getAkb020() {
/* 471 */     return this.akb020;
/*     */   }
/*     */   
/*     */   public void setAkb020(String akb020) {
/* 475 */     this.akb020 = akb020;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\maternitymgmt\benefitconfirm\MaternityBenefitConfirmForm.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
