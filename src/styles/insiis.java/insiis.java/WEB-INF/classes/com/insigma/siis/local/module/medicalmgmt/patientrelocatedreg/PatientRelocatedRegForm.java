/*     */ package WEB.com.insigma.siis.local.module.medicalmgmt.patientrelocatedreg;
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
/*     */ public class PatientRelocatedRegForm
/*     */   extends ActionFormSupport
/*     */ {
/*     */   private static final long serialVersionUID = -2098437271806002250L;
/*     */   private String aae140;
/*     */   private String akc030;
/*     */   private String aaa170;
/*     */   private String akb040;
/*     */   private String aae007;
/*     */   private String aae004;
/*     */   private String aae159;
/*     */   private String flag;
/*     */   private String grid1Data;
/*     */   private String auditFlag;
/*     */   private String aka083;
/*     */   private String aae006;
/*     */   private String aae005;
/*     */   private String aae030;
/*     */   private String aae031;
/*     */   private String aae013;
/*     */   private String akb021_1;
/*     */   private String akb021_2;
/*     */   private String akb021_3;
/*     */   private String akb021_4;
/*     */   private String aka1011;
/*     */   private String aka1012;
/*     */   private String aka1013;
/*     */   private String aka1014;
/*     */   private String akb0201;
/*     */   private String akb0202;
/*     */   private String akb0203;
/*     */   private String akb0204;
/*     */   private String aac001;
/*     */   private String aaz071;
/*     */   private String aaz267;
/*     */   private String ake004_1;
/*     */   private String ake005_1;
/*     */   private String ake004_2;
/*     */   private String ake005_2;
/*     */   private String ake004_3;
/*     */   private String ake005_3;
/*     */   private String flaglbf;
/*     */   private String eac101;
/*     */   private String aae0142;
/*     */   private String aae044;
/*     */   private Long aaz286;
/*     */   private String projid;
/*     */   
/*     */   public String getProjid() {
/* 118 */     return this.projid;
/*     */   }
/*     */   public void setProjid(String projid) {
/* 121 */     this.projid = projid;
/*     */   }
/*     */   public String getAae044() {
/* 124 */     return this.aae044;
/*     */   }
/*     */   public void setAae044(String aae044) {
/* 127 */     this.aae044 = aae044;
/*     */   }
/*     */   public Long getAaz286() {
/* 130 */     return this.aaz286;
/*     */   }
/*     */   public void setAaz286(Long aaz286) {
/* 133 */     this.aaz286 = aaz286;
/*     */   }
/*     */   
/*     */   public String getEac101() {
/* 137 */     return this.eac101;
/*     */   }
/*     */   
/*     */   public void setEac101(String eac101) {
/* 141 */     this.eac101 = eac101;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public String getAae0142() {
/* 147 */     return this.aae0142;
/*     */   }
/*     */   
/*     */   public void setAae0142(String aae0142) {
/* 151 */     this.aae0142 = aae0142;
/*     */   }
/*     */   
/*     */   public String getFlaglbf() {
/* 155 */     return this.flaglbf;
/*     */   }
/*     */   
/*     */   public void setFlaglbf(String flaglbf) {
/* 159 */     this.flaglbf = flaglbf;
/*     */   }
/*     */   
/*     */   public String getAke004_1() {
/* 163 */     return this.ake004_1;
/*     */   }
/*     */   
/*     */   public void setAke004_1(String ake004_1) {
/* 167 */     this.ake004_1 = ake004_1;
/*     */   }
/*     */   
/*     */   public String getAke005_1() {
/* 171 */     return this.ake005_1;
/*     */   }
/*     */   
/*     */   public void setAke005_1(String ake005_1) {
/* 175 */     this.ake005_1 = ake005_1;
/*     */   }
/*     */   
/*     */   public String getAke004_2() {
/* 179 */     return this.ake004_2;
/*     */   }
/*     */   
/*     */   public void setAke004_2(String ake004_2) {
/* 183 */     this.ake004_2 = ake004_2;
/*     */   }
/*     */   
/*     */   public String getAke005_2() {
/* 187 */     return this.ake005_2;
/*     */   }
/*     */   
/*     */   public void setAke005_2(String ake005_2) {
/* 191 */     this.ake005_2 = ake005_2;
/*     */   }
/*     */   
/*     */   public String getAke004_3() {
/* 195 */     return this.ake004_3;
/*     */   }
/*     */   
/*     */   public void setAke004_3(String ake004_3) {
/* 199 */     this.ake004_3 = ake004_3;
/*     */   }
/*     */   
/*     */   public String getAke005_3() {
/* 203 */     return this.ake005_3;
/*     */   }
/*     */   
/*     */   public void setAke005_3(String ake005_3) {
/* 207 */     this.ake005_3 = ake005_3;
/*     */   }
/*     */   
/*     */   public String getAae140() {
/* 211 */     return this.aae140;
/*     */   }
/*     */   
/*     */   public void setAae140(String aae140) {
/* 215 */     this.aae140 = aae140;
/*     */   }
/*     */   
/*     */   public String getAkc030() {
/* 219 */     return this.akc030;
/*     */   }
/*     */   
/*     */   public void setAkc030(String akc030) {
/* 223 */     this.akc030 = akc030;
/*     */   }
/*     */   
/*     */   public String getAaa170() {
/* 227 */     return this.aaa170;
/*     */   }
/*     */   
/*     */   public void setAaa170(String aaa170) {
/* 231 */     this.aaa170 = aaa170;
/*     */   }
/*     */   
/*     */   public String getAkb040() {
/* 235 */     return this.akb040;
/*     */   }
/*     */   
/*     */   public void setAkb040(String akb040) {
/* 239 */     this.akb040 = akb040;
/*     */   }
/*     */   
/*     */   public String getAae007() {
/* 243 */     return this.aae007;
/*     */   }
/*     */   
/*     */   public void setAae007(String aae007) {
/* 247 */     this.aae007 = aae007;
/*     */   }
/*     */   
/*     */   public String getAae004() {
/* 251 */     return this.aae004;
/*     */   }
/*     */   
/*     */   public void setAae004(String aae004) {
/* 255 */     this.aae004 = aae004;
/*     */   }
/*     */   
/*     */   public String getAae159() {
/* 259 */     return this.aae159;
/*     */   }
/*     */   
/*     */   public void setAae159(String aae159) {
/* 263 */     this.aae159 = aae159;
/*     */   }
/*     */   
/*     */   public String getFlag() {
/* 267 */     return this.flag;
/*     */   }
/*     */   
/*     */   public void setFlag(String flag) {
/* 271 */     this.flag = flag;
/*     */   }
/*     */   
/*     */   public String getAae006() {
/* 275 */     return this.aae006;
/*     */   }
/*     */   
/*     */   public void setAae006(String aae006) {
/* 279 */     this.aae006 = aae006;
/*     */   }
/*     */   
/*     */   public String getAae005() {
/* 283 */     return this.aae005;
/*     */   }
/*     */   
/*     */   public void setAae005(String aae005) {
/* 287 */     this.aae005 = aae005;
/*     */   }
/*     */   
/*     */   public String getAae030() {
/* 291 */     return this.aae030;
/*     */   }
/*     */   
/*     */   public void setAae030(String aae030) {
/* 295 */     this.aae030 = aae030;
/*     */   }
/*     */   
/*     */   public String getAae031() {
/* 299 */     return this.aae031;
/*     */   }
/*     */   
/*     */   public void setAae031(String aae031) {
/* 303 */     this.aae031 = aae031;
/*     */   }
/*     */   
/*     */   public String getAae013() {
/* 307 */     return this.aae013;
/*     */   }
/*     */   
/*     */   public void setAae013(String aae013) {
/* 311 */     this.aae013 = aae013;
/*     */   }
/*     */   
/*     */   public String getAkb021_1() {
/* 315 */     return this.akb021_1;
/*     */   }
/*     */   
/*     */   public void setAkb021_1(String akb021_1) {
/* 319 */     this.akb021_1 = akb021_1;
/*     */   }
/*     */   
/*     */   public String getAkb021_2() {
/* 323 */     return this.akb021_2;
/*     */   }
/*     */   
/*     */   public void setAkb021_2(String akb021_2) {
/* 327 */     this.akb021_2 = akb021_2;
/*     */   }
/*     */   
/*     */   public String getAkb021_3() {
/* 331 */     return this.akb021_3;
/*     */   }
/*     */   
/*     */   public void setAkb021_3(String akb021_3) {
/* 335 */     this.akb021_3 = akb021_3;
/*     */   }
/*     */   
/*     */   public String getAkb021_4() {
/* 339 */     return this.akb021_4;
/*     */   }
/*     */   
/*     */   public void setAkb021_4(String akb021_4) {
/* 343 */     this.akb021_4 = akb021_4;
/*     */   }
/*     */   
/*     */   public String getAkb0201() {
/* 347 */     return this.akb0201;
/*     */   }
/*     */   
/*     */   public void setAkb0201(String akb0201) {
/* 351 */     this.akb0201 = akb0201;
/*     */   }
/*     */   
/*     */   public String getAkb0202() {
/* 355 */     return this.akb0202;
/*     */   }
/*     */   
/*     */   public void setAkb0202(String akb0202) {
/* 359 */     this.akb0202 = akb0202;
/*     */   }
/*     */   
/*     */   public String getAkb0203() {
/* 363 */     return this.akb0203;
/*     */   }
/*     */   
/*     */   public void setAkb0203(String akb0203) {
/* 367 */     this.akb0203 = akb0203;
/*     */   }
/*     */   
/*     */   public String getAkb0204() {
/* 371 */     return this.akb0204;
/*     */   }
/*     */   
/*     */   public void setAkb0204(String akb0204) {
/* 375 */     this.akb0204 = akb0204;
/*     */   }
/*     */   
/*     */   public String getAac001() {
/* 379 */     return this.aac001;
/*     */   }
/*     */   
/*     */   public void setAac001(String aac001) {
/* 383 */     this.aac001 = aac001;
/*     */   }
/*     */   
/*     */   public String getAaz071() {
/* 387 */     return this.aaz071;
/*     */   }
/*     */   
/*     */   public void setAaz071(String aaz071) {
/* 391 */     this.aaz071 = aaz071;
/*     */   }
/*     */   
/*     */   public String getAaz267() {
/* 395 */     return this.aaz267;
/*     */   }
/*     */   
/*     */   public void setAaz267(String aaz267) {
/* 399 */     this.aaz267 = aaz267;
/*     */   }
/*     */   
/*     */   public static long getSerialVersionUID() {
/* 403 */     return -2098437271806002250L;
/*     */   }
/*     */   
/*     */   public String getAka1011() {
/* 407 */     return this.aka1011;
/*     */   }
/*     */   
/*     */   public void setAka1011(String aka1011) {
/* 411 */     this.aka1011 = aka1011;
/*     */   }
/*     */   
/*     */   public String getAka1012() {
/* 415 */     return this.aka1012;
/*     */   }
/*     */   
/*     */   public void setAka1012(String aka1012) {
/* 419 */     this.aka1012 = aka1012;
/*     */   }
/*     */   
/*     */   public String getAka1014() {
/* 423 */     return this.aka1014;
/*     */   }
/*     */   
/*     */   public void setAka1014(String aka1014) {
/* 427 */     this.aka1014 = aka1014;
/*     */   }
/*     */   
/*     */   public String getAka1013() {
/* 431 */     return this.aka1013;
/*     */   }
/*     */   
/*     */   public void setAka1013(String aka1013) {
/* 435 */     this.aka1013 = aka1013;
/*     */   }
/*     */   
/*     */   public String getAka083() {
/* 439 */     return this.aka083;
/*     */   }
/*     */   
/*     */   public void setAka083(String aka083) {
/* 443 */     this.aka083 = aka083;
/*     */   }
/*     */   
/*     */   public String getGrid1Data() {
/* 447 */     return this.grid1Data;
/*     */   }
/*     */   
/*     */   public void setGrid1Data(String grid1Data) {
/* 451 */     this.grid1Data = grid1Data;
/*     */   }
/*     */   
/*     */   public String getAuditFlag() {
/* 455 */     return this.auditFlag;
/*     */   }
/*     */   
/*     */   public void setAuditFlag(String auditFlag) {
/* 459 */     this.auditFlag = auditFlag;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\patientrelocatedreg\PatientRelocatedRegForm.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
