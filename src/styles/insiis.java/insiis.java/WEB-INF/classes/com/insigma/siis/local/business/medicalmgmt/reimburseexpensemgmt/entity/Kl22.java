/*     */ package WEB.com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.entity;
/*     */ 
/*     */ import java.io.Serializable;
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
/*     */ public class Kl22
/*     */   implements Serializable
/*     */ {
/*     */   private Long mxbm;
/*     */   private Long zyjsh;
/*     */   private Long jsxh;
/*     */   private String ybmlid;
/*     */   private String ybmlmc;
/*     */   private String mllb;
/*     */   private String fpgl;
/*     */   private String zffl;
/*     */   private String jx;
/*     */   private String gg;
/*     */   private String dw;
/*     */   private Double dj;
/*     */   private Double ts;
/*     */   private Double sl;
/*     */   private Double je;
/*     */   private Double zfbl;
/*     */   private Double zfje;
/*     */   private Long rq;
/*     */   private String bz;
/*     */   private Long yzxh;
/*     */   
/*     */   public Kl22() {}
/*     */   
/*     */   public Kl22(Long mxbm, Long zyjsh, Long jsxh, String ybmlid, String ybmlmc, String mllb, String fpgl, Double dj, Double sl, Double zfbl, Double zfje, Long rq, Long yzxh) {
/*  42 */     this.mxbm = mxbm;
/*  43 */     this.zyjsh = zyjsh;
/*  44 */     this.jsxh = jsxh;
/*  45 */     this.ybmlid = ybmlid;
/*  46 */     this.ybmlmc = ybmlmc;
/*  47 */     this.mllb = mllb;
/*  48 */     this.fpgl = fpgl;
/*  49 */     this.dj = dj;
/*  50 */     this.sl = sl;
/*  51 */     this.zfbl = zfbl;
/*  52 */     this.zfje = zfje;
/*  53 */     this.rq = rq;
/*  54 */     this.yzxh = yzxh;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Kl22(Long mxbm, Long zyjsh, Long jsxh, String ybmlid, String ybmlmc, String mllb, String fpgl, String zffl, String jx, String gg, String dw, Double dj, Double ts, Double sl, Double je, Double zfbl, Double zfje, Long rq, String bz, Long yzxh) {
/*  62 */     this.mxbm = mxbm;
/*  63 */     this.zyjsh = zyjsh;
/*  64 */     this.jsxh = jsxh;
/*  65 */     this.ybmlid = ybmlid;
/*  66 */     this.ybmlmc = ybmlmc;
/*  67 */     this.mllb = mllb;
/*  68 */     this.fpgl = fpgl;
/*  69 */     this.zffl = zffl;
/*  70 */     this.jx = jx;
/*  71 */     this.gg = gg;
/*  72 */     this.dw = dw;
/*  73 */     this.dj = dj;
/*  74 */     this.ts = ts;
/*  75 */     this.sl = sl;
/*  76 */     this.je = je;
/*  77 */     this.zfbl = zfbl;
/*  78 */     this.zfje = zfje;
/*  79 */     this.rq = rq;
/*  80 */     this.bz = bz;
/*  81 */     this.yzxh = yzxh;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Long getMxbm() {
/*  87 */     return this.mxbm;
/*     */   }
/*     */   
/*     */   public void setMxbm(Long mxbm) {
/*  91 */     this.mxbm = mxbm;
/*     */   }
/*     */   
/*     */   public Long getZyjsh() {
/*  95 */     return this.zyjsh;
/*     */   }
/*     */   
/*     */   public void setZyjsh(Long zyjsh) {
/*  99 */     this.zyjsh = zyjsh;
/*     */   }
/*     */   
/*     */   public Long getJsxh() {
/* 103 */     return this.jsxh;
/*     */   }
/*     */   
/*     */   public void setJsxh(Long jsxh) {
/* 107 */     this.jsxh = jsxh;
/*     */   }
/*     */   
/*     */   public String getYbmlid() {
/* 111 */     return this.ybmlid;
/*     */   }
/*     */   
/*     */   public void setYbmlid(String ybmlid) {
/* 115 */     this.ybmlid = ybmlid;
/*     */   }
/*     */   
/*     */   public String getYbmlmc() {
/* 119 */     return this.ybmlmc;
/*     */   }
/*     */   
/*     */   public void setYbmlmc(String ybmlmc) {
/* 123 */     this.ybmlmc = ybmlmc;
/*     */   }
/*     */   
/*     */   public String getMllb() {
/* 127 */     return this.mllb;
/*     */   }
/*     */   
/*     */   public void setMllb(String mllb) {
/* 131 */     this.mllb = mllb;
/*     */   }
/*     */   
/*     */   public String getFpgl() {
/* 135 */     return this.fpgl;
/*     */   }
/*     */   
/*     */   public void setFpgl(String fpgl) {
/* 139 */     this.fpgl = fpgl;
/*     */   }
/*     */   
/*     */   public String getZffl() {
/* 143 */     return this.zffl;
/*     */   }
/*     */   
/*     */   public void setZffl(String zffl) {
/* 147 */     this.zffl = zffl;
/*     */   }
/*     */   
/*     */   public String getJx() {
/* 151 */     return this.jx;
/*     */   }
/*     */   
/*     */   public void setJx(String jx) {
/* 155 */     this.jx = jx;
/*     */   }
/*     */   
/*     */   public String getGg() {
/* 159 */     return this.gg;
/*     */   }
/*     */   
/*     */   public void setGg(String gg) {
/* 163 */     this.gg = gg;
/*     */   }
/*     */   
/*     */   public String getDw() {
/* 167 */     return this.dw;
/*     */   }
/*     */   
/*     */   public void setDw(String dw) {
/* 171 */     this.dw = dw;
/*     */   }
/*     */   
/*     */   public Double getDj() {
/* 175 */     return this.dj;
/*     */   }
/*     */   
/*     */   public void setDj(Double dj) {
/* 179 */     this.dj = dj;
/*     */   }
/*     */   
/*     */   public Double getTs() {
/* 183 */     return this.ts;
/*     */   }
/*     */   
/*     */   public void setTs(Double ts) {
/* 187 */     this.ts = ts;
/*     */   }
/*     */   
/*     */   public Double getSl() {
/* 191 */     return this.sl;
/*     */   }
/*     */   
/*     */   public void setSl(Double sl) {
/* 195 */     this.sl = sl;
/*     */   }
/*     */   
/*     */   public Double getJe() {
/* 199 */     return this.je;
/*     */   }
/*     */   
/*     */   public void setJe(Double je) {
/* 203 */     this.je = je;
/*     */   }
/*     */   
/*     */   public Double getZfbl() {
/* 207 */     return this.zfbl;
/*     */   }
/*     */   
/*     */   public void setZfbl(Double zfbl) {
/* 211 */     this.zfbl = zfbl;
/*     */   }
/*     */   
/*     */   public Double getZfje() {
/* 215 */     return this.zfje;
/*     */   }
/*     */   
/*     */   public void setZfje(Double zfje) {
/* 219 */     this.zfje = zfje;
/*     */   }
/*     */   
/*     */   public Long getRq() {
/* 223 */     return this.rq;
/*     */   }
/*     */   
/*     */   public void setRq(Long rq) {
/* 227 */     this.rq = rq;
/*     */   }
/*     */   
/*     */   public String getBz() {
/* 231 */     return this.bz;
/*     */   }
/*     */   
/*     */   public void setBz(String bz) {
/* 235 */     this.bz = bz;
/*     */   }
/*     */   
/*     */   public Long getYzxh() {
/* 239 */     return this.yzxh;
/*     */   }
/*     */   
/*     */   public void setYzxh(Long yzxh) {
/* 243 */     this.yzxh = yzxh;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\reimburseexpensemgmt\entity\Kl22.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
