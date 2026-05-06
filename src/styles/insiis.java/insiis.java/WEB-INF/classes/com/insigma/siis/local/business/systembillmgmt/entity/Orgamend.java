/*     */ package WEB.com.insigma.siis.local.business.systembillmgmt.entity;
/*     */ 
/*     */ import java.io.Serializable;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class Orgamend
/*     */   implements Serializable
/*     */ {
/*     */   private static final long serialVersionUID = 1L;
/*     */   private Long moduleid;
/*     */   private String xgxz;
/*     */   private String xglx;
/*     */   private String ywks;
/*     */   private String dwbm;
/*     */   private String dwmc;
/*     */   private String xgyy;
/*     */   private String kstjr;
/*     */   private Long kstjsj;
/*     */   private String ksfzr;
/*     */   private Long ksfzrtjsj;
/*     */   private String dwldyj;
/*     */   private String dwld;
/*     */   private Long dwldtjsj;
/*     */   private String xgsm;
/*     */   private String mkxgr;
/*     */   private Long mkxgrtjsj;
/*     */   private String xxrycsyj;
/*     */   private String xxcsr;
/*     */   private Long xxcsrtjsj;
/*     */   private String billflag;
/*     */   private String clqd;
/*     */   
/*     */   public String getClqd() {
/*  37 */     return this.clqd;
/*     */   }
/*     */   
/*     */   public void setClqd(String clqd) {
/*  41 */     this.clqd = clqd;
/*     */   }
/*     */   
/*     */   public static long getSerialVersionUID() {
/*  45 */     return 1L;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Orgamend() {}
/*     */ 
/*     */   
/*     */   public Orgamend(Long moduleid) {
/*  54 */     this.moduleid = moduleid;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Orgamend(Long moduleid, String xgxz, String xglx, String ywks, String dwbm, String xgyy, String kstjr, Long kstjsj, String ksfzr, Long ksfzrtjsj, String dwldyj, String dwld, Long dwldtjsj, String xgsm, String mkxgr, Long mkxgrtjsj, String xxrycsyj, String xxcsr, Long xxcsrtjsj, String billflag) {
/*  63 */     this.moduleid = moduleid;
/*  64 */     this.xgxz = xgxz;
/*  65 */     this.xglx = xglx;
/*  66 */     this.ywks = ywks;
/*  67 */     this.dwbm = dwbm;
/*  68 */     this.xgyy = xgyy;
/*  69 */     this.kstjr = kstjr;
/*  70 */     this.kstjsj = kstjsj;
/*  71 */     this.ksfzr = ksfzr;
/*  72 */     this.ksfzrtjsj = ksfzrtjsj;
/*  73 */     this.dwldyj = dwldyj;
/*  74 */     this.dwld = dwld;
/*  75 */     this.dwldtjsj = dwldtjsj;
/*  76 */     this.xgsm = xgsm;
/*  77 */     this.mkxgr = mkxgr;
/*  78 */     this.mkxgrtjsj = mkxgrtjsj;
/*  79 */     this.xxrycsyj = xxrycsyj;
/*  80 */     this.xxcsr = xxcsr;
/*  81 */     this.xxcsrtjsj = xxcsrtjsj;
/*  82 */     this.billflag = billflag;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Long getModuleid() {
/*  88 */     return this.moduleid;
/*     */   }
/*     */   
/*     */   public void setModuleid(Long moduleid) {
/*  92 */     this.moduleid = moduleid;
/*     */   }
/*     */   
/*     */   public String getXgxz() {
/*  96 */     return this.xgxz;
/*     */   }
/*     */   
/*     */   public void setXgxz(String xgxz) {
/* 100 */     this.xgxz = xgxz;
/*     */   }
/*     */   
/*     */   public String getXglx() {
/* 104 */     return this.xglx;
/*     */   }
/*     */   
/*     */   public void setXglx(String xglx) {
/* 108 */     this.xglx = xglx;
/*     */   }
/*     */   
/*     */   public String getYwks() {
/* 112 */     return this.ywks;
/*     */   }
/*     */   
/*     */   public void setYwks(String ywks) {
/* 116 */     this.ywks = ywks;
/*     */   }
/*     */   
/*     */   public String getDwbm() {
/* 120 */     return this.dwbm;
/*     */   }
/*     */   
/*     */   public void setDwbm(String dwbm) {
/* 124 */     this.dwbm = dwbm;
/*     */   }
/*     */   
/*     */   public String getXgyy() {
/* 128 */     return this.xgyy;
/*     */   }
/*     */   
/*     */   public void setXgyy(String xgyy) {
/* 132 */     this.xgyy = xgyy;
/*     */   }
/*     */   
/*     */   public String getKstjr() {
/* 136 */     return this.kstjr;
/*     */   }
/*     */   
/*     */   public void setKstjr(String kstjr) {
/* 140 */     this.kstjr = kstjr;
/*     */   }
/*     */   
/*     */   public Long getKstjsj() {
/* 144 */     return this.kstjsj;
/*     */   }
/*     */   
/*     */   public void setKstjsj(Long kstjsj) {
/* 148 */     this.kstjsj = kstjsj;
/*     */   }
/*     */   
/*     */   public String getKsfzr() {
/* 152 */     return this.ksfzr;
/*     */   }
/*     */   
/*     */   public void setKsfzr(String ksfzr) {
/* 156 */     this.ksfzr = ksfzr;
/*     */   }
/*     */   
/*     */   public Long getKsfzrtjsj() {
/* 160 */     return this.ksfzrtjsj;
/*     */   }
/*     */   
/*     */   public void setKsfzrtjsj(Long ksfzrtjsj) {
/* 164 */     this.ksfzrtjsj = ksfzrtjsj;
/*     */   }
/*     */   
/*     */   public String getDwldyj() {
/* 168 */     return this.dwldyj;
/*     */   }
/*     */   
/*     */   public void setDwldyj(String dwldyj) {
/* 172 */     this.dwldyj = dwldyj;
/*     */   }
/*     */   
/*     */   public String getDwld() {
/* 176 */     return this.dwld;
/*     */   }
/*     */   
/*     */   public void setDwld(String dwld) {
/* 180 */     this.dwld = dwld;
/*     */   }
/*     */   
/*     */   public Long getDwldtjsj() {
/* 184 */     return this.dwldtjsj;
/*     */   }
/*     */   
/*     */   public void setDwldtjsj(Long dwldtjsj) {
/* 188 */     this.dwldtjsj = dwldtjsj;
/*     */   }
/*     */   
/*     */   public String getXgsm() {
/* 192 */     return this.xgsm;
/*     */   }
/*     */   
/*     */   public void setXgsm(String xgsm) {
/* 196 */     this.xgsm = xgsm;
/*     */   }
/*     */   
/*     */   public String getMkxgr() {
/* 200 */     return this.mkxgr;
/*     */   }
/*     */   
/*     */   public void setMkxgr(String mkxgr) {
/* 204 */     this.mkxgr = mkxgr;
/*     */   }
/*     */   
/*     */   public Long getMkxgrtjsj() {
/* 208 */     return this.mkxgrtjsj;
/*     */   }
/*     */   
/*     */   public void setMkxgrtjsj(Long mkxgrtjsj) {
/* 212 */     this.mkxgrtjsj = mkxgrtjsj;
/*     */   }
/*     */   
/*     */   public String getXxrycsyj() {
/* 216 */     return this.xxrycsyj;
/*     */   }
/*     */   
/*     */   public void setXxrycsyj(String xxrycsyj) {
/* 220 */     this.xxrycsyj = xxrycsyj;
/*     */   }
/*     */   
/*     */   public String getXxcsr() {
/* 224 */     return this.xxcsr;
/*     */   }
/*     */   
/*     */   public void setXxcsr(String xxcsr) {
/* 228 */     this.xxcsr = xxcsr;
/*     */   }
/*     */   
/*     */   public Long getXxcsrtjsj() {
/* 232 */     return this.xxcsrtjsj;
/*     */   }
/*     */   
/*     */   public void setXxcsrtjsj(Long xxcsrtjsj) {
/* 236 */     this.xxcsrtjsj = xxcsrtjsj;
/*     */   }
/*     */   
/*     */   public String getBillflag() {
/* 240 */     return this.billflag;
/*     */   }
/*     */   
/*     */   public void setBillflag(String billflag) {
/* 244 */     this.billflag = billflag;
/*     */   }
/*     */   
/*     */   public String getDwmc() {
/* 248 */     return this.dwmc;
/*     */   }
/*     */   
/*     */   public void setDwmc(String dwmc) {
/* 252 */     this.dwmc = dwmc;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\systembillmgmt\entity\Orgamend.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
