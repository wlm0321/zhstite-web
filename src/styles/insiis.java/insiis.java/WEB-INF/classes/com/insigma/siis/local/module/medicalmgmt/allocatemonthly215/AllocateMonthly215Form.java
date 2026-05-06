/*     */ package WEB.com.insigma.siis.local.module.medicalmgmt.allocatemonthly215;
/*     */ 
/*     */ import com.insigma.odin.framework.ActionFormSupport;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class AllocateMonthly215Form
/*     */   extends ActionFormSupport
/*     */ {
/*     */   private static final long serialVersionUID = 7033800160625104769L;
/*     */   private String check;
/*     */   private String aka018;
/*     */   private String aka078;
/*     */   private String akb020;
/*     */   private String aae044;
/*     */   private String akb022;
/*     */   private String aaz107;
/*     */   private String aae030;
/*     */   private String aae031;
/*     */   private String eke074;
/*     */   private String akb082;
/*     */   private String akb065;
/*     */   private String ekb006;
/*     */   private String akb068;
/*     */   private String ekb012;
/*     */   private String ekb013;
/*     */   private String tcylfy;
/*     */   private String ekb001;
/*     */   private String ekb002;
/*     */   private String ekb005;
/*     */   private String ekb004;
/*     */   private String ekb003;
/*     */   private String ekb014;
/*     */   private String ekb015;
/*     */   private String akb094;
/*     */   private String akb069;
/*     */   private String eae020;
/*     */   private String eke108;
/*     */   private String aka028;
/*     */   private String grid1Data;
/*     */   private String flag;
/*     */   private String type;
/*     */   
/*     */   public String getType() {
/*  47 */     return this.type;
/*     */   }
/*     */   public void setType(String type) {
/*  50 */     this.type = type;
/*     */   }
/*     */   public String getEke108() {
/*  53 */     return this.eke108;
/*     */   }
/*     */   public void setEke108(String eke108) {
/*  56 */     this.eke108 = eke108;
/*     */   }
/*     */   public String getFlag() {
/*  59 */     return this.flag;
/*     */   }
/*     */   public void setFlag(String flag) {
/*  62 */     this.flag = flag;
/*     */   }
/*     */   public String getGrid1Data() {
/*  65 */     return this.grid1Data;
/*     */   }
/*     */   public void setGrid1Data(String grid1Data) {
/*  68 */     this.grid1Data = grid1Data;
/*     */   }
/*     */   public String getCheck() {
/*  71 */     return this.check;
/*     */   }
/*     */   public void setCheck(String check) {
/*  74 */     this.check = check;
/*     */   }
/*     */   public String getAka018() {
/*  77 */     return this.aka018;
/*     */   }
/*     */   public void setAka018(String aka018) {
/*  80 */     this.aka018 = aka018;
/*     */   }
/*     */   public String getAkb020() {
/*  83 */     return this.akb020;
/*     */   }
/*     */   public void setAkb020(String akb020) {
/*  86 */     this.akb020 = akb020;
/*     */   }
/*     */   public String getAae044() {
/*  89 */     return this.aae044;
/*     */   }
/*     */   public void setAae044(String aae044) {
/*  92 */     this.aae044 = aae044;
/*     */   }
/*     */   public String getAaz107() {
/*  95 */     return this.aaz107;
/*     */   }
/*     */   public void setAaz107(String aaz107) {
/*  98 */     this.aaz107 = aaz107;
/*     */   }
/*     */   public String getAae030() {
/* 101 */     return this.aae030;
/*     */   }
/*     */   public void setAae030(String aae030) {
/* 104 */     this.aae030 = aae030;
/*     */   }
/*     */   public String getAae031() {
/* 107 */     return this.aae031;
/*     */   }
/*     */   public void setAae031(String aae031) {
/* 110 */     this.aae031 = aae031;
/*     */   }
/*     */   public String getEke074() {
/* 113 */     return this.eke074;
/*     */   }
/*     */   public void setEke074(String eke074) {
/* 116 */     this.eke074 = eke074;
/*     */   }
/*     */   public String getAkb082() {
/* 119 */     return this.akb082;
/*     */   }
/*     */   public void setAkb082(String akb082) {
/* 122 */     this.akb082 = akb082;
/*     */   }
/*     */   public String getAkb065() {
/* 125 */     return this.akb065;
/*     */   }
/*     */   public void setAkb065(String akb065) {
/* 128 */     this.akb065 = akb065;
/*     */   }
/*     */   public String getEkb006() {
/* 131 */     return this.ekb006;
/*     */   }
/*     */   public void setEkb006(String ekb006) {
/* 134 */     this.ekb006 = ekb006;
/*     */   }
/*     */   public String getAkb068() {
/* 137 */     return this.akb068;
/*     */   }
/*     */   public void setAkb068(String akb068) {
/* 140 */     this.akb068 = akb068;
/*     */   }
/*     */   public String getEkb012() {
/* 143 */     return this.ekb012;
/*     */   }
/*     */   public void setEkb012(String ekb012) {
/* 146 */     this.ekb012 = ekb012;
/*     */   }
/*     */   public String getEkb013() {
/* 149 */     return this.ekb013;
/*     */   }
/*     */   public void setEkb013(String ekb013) {
/* 152 */     this.ekb013 = ekb013;
/*     */   }
/*     */   public String getTcylfy() {
/* 155 */     return this.tcylfy;
/*     */   }
/*     */   public void setTcylfy(String tcylfy) {
/* 158 */     this.tcylfy = tcylfy;
/*     */   }
/*     */   public String getEkb001() {
/* 161 */     return this.ekb001;
/*     */   }
/*     */   public void setEkb001(String ekb001) {
/* 164 */     this.ekb001 = ekb001;
/*     */   }
/*     */   public String getEkb002() {
/* 167 */     return this.ekb002;
/*     */   }
/*     */   public void setEkb002(String ekb002) {
/* 170 */     this.ekb002 = ekb002;
/*     */   }
/*     */   public String getEkb005() {
/* 173 */     return this.ekb005;
/*     */   }
/*     */   public void setEkb005(String ekb005) {
/* 176 */     this.ekb005 = ekb005;
/*     */   }
/*     */   public String getEkb004() {
/* 179 */     return this.ekb004;
/*     */   }
/*     */   public void setEkb004(String ekb004) {
/* 182 */     this.ekb004 = ekb004;
/*     */   }
/*     */   public String getEkb003() {
/* 185 */     return this.ekb003;
/*     */   }
/*     */   public void setEkb003(String ekb003) {
/* 188 */     this.ekb003 = ekb003;
/*     */   }
/*     */   public String getEkb014() {
/* 191 */     return this.ekb014;
/*     */   }
/*     */   public void setEkb014(String ekb014) {
/* 194 */     this.ekb014 = ekb014;
/*     */   }
/*     */   public String getEkb015() {
/* 197 */     return this.ekb015;
/*     */   }
/*     */   public void setEkb015(String ekb015) {
/* 200 */     this.ekb015 = ekb015;
/*     */   }
/*     */   public String getAkb094() {
/* 203 */     return this.akb094;
/*     */   }
/*     */   public void setAkb094(String akb094) {
/* 206 */     this.akb094 = akb094;
/*     */   }
/*     */   public String getAkb069() {
/* 209 */     return this.akb069;
/*     */   }
/*     */   public void setAkb069(String akb069) {
/* 212 */     this.akb069 = akb069;
/*     */   }
/*     */   public String getAka078() {
/* 215 */     return this.aka078;
/*     */   }
/*     */   public void setAka078(String aka078) {
/* 218 */     this.aka078 = aka078;
/*     */   }
/*     */   public String getEae020() {
/* 221 */     return this.eae020;
/*     */   }
/*     */   public void setEae020(String eae020) {
/* 224 */     this.eae020 = eae020;
/*     */   }
/*     */   public String getAka028() {
/* 227 */     return this.aka028;
/*     */   }
/*     */   public void setAka028(String aka028) {
/* 230 */     this.aka028 = aka028;
/*     */   }
/*     */   public String getAkb022() {
/* 233 */     return this.akb022;
/*     */   }
/*     */   public void setAkb022(String akb022) {
/* 236 */     this.akb022 = akb022;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\allocatemonthly215\AllocateMonthly215Form.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
