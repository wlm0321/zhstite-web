/*     */ package WEB.com.insigma.siis.local.business.systembillmgmt.entity;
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
/*     */ public class Moduleamend
/*     */   implements Serializable
/*     */ {
/*     */   private static final long serialVersionUID = 1L;
/*     */   private Long moduleid;
/*     */   private String mkmc;
/*     */   private String ywks;
/*     */   private String lxdh;
/*     */   private String wtms;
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
/*     */   private String kscsyj;
/*     */   private String kscsr;
/*     */   private Long kscsrtjsj;
/*     */   private String billflag;
/*     */   
/*     */   public Moduleamend() {}
/*     */   
/*     */   public Moduleamend(Long moduleid) {
/*  42 */     this.moduleid = moduleid;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Moduleamend(Long moduleid, String mkmc, String ywks, String lxdh, String wtms, String kstjr, Long kstjsj, String ksfzr, Long ksfzrtjsj, String dwldyj, String dwld, Long dwldtjsj, String xgsm, String mkxgr, Long mkxgrtjsj, String xxrycsyj, String xxcsr, Long xxcsrtjsj, String kscsyj, String kscsr, Long kscsrtjsj, String billflag) {
/*  52 */     this.moduleid = moduleid;
/*  53 */     this.mkmc = mkmc;
/*  54 */     this.ywks = ywks;
/*  55 */     this.lxdh = lxdh;
/*  56 */     this.wtms = wtms;
/*  57 */     this.kstjr = kstjr;
/*  58 */     this.kstjsj = kstjsj;
/*  59 */     this.ksfzr = ksfzr;
/*  60 */     this.ksfzrtjsj = ksfzrtjsj;
/*  61 */     this.dwldyj = dwldyj;
/*  62 */     this.dwld = dwld;
/*  63 */     this.dwldtjsj = dwldtjsj;
/*  64 */     this.xgsm = xgsm;
/*  65 */     this.mkxgr = mkxgr;
/*  66 */     this.mkxgrtjsj = mkxgrtjsj;
/*  67 */     this.xxrycsyj = xxrycsyj;
/*  68 */     this.xxcsr = xxcsr;
/*  69 */     this.xxcsrtjsj = xxcsrtjsj;
/*  70 */     this.kscsyj = kscsyj;
/*  71 */     this.kscsr = kscsr;
/*  72 */     this.kscsrtjsj = kscsrtjsj;
/*  73 */     this.billflag = billflag;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Long getModuleid() {
/*  79 */     return this.moduleid;
/*     */   }
/*     */   
/*     */   public void setModuleid(Long moduleid) {
/*  83 */     this.moduleid = moduleid;
/*     */   }
/*     */   
/*     */   public String getMkmc() {
/*  87 */     return this.mkmc;
/*     */   }
/*     */   
/*     */   public void setMkmc(String mkmc) {
/*  91 */     this.mkmc = mkmc;
/*     */   }
/*     */   
/*     */   public String getYwks() {
/*  95 */     return this.ywks;
/*     */   }
/*     */   
/*     */   public void setYwks(String ywks) {
/*  99 */     this.ywks = ywks;
/*     */   }
/*     */   
/*     */   public String getLxdh() {
/* 103 */     return this.lxdh;
/*     */   }
/*     */   
/*     */   public void setLxdh(String lxdh) {
/* 107 */     this.lxdh = lxdh;
/*     */   }
/*     */   
/*     */   public String getWtms() {
/* 111 */     return this.wtms;
/*     */   }
/*     */   
/*     */   public void setWtms(String wtms) {
/* 115 */     this.wtms = wtms;
/*     */   }
/*     */   
/*     */   public String getKstjr() {
/* 119 */     return this.kstjr;
/*     */   }
/*     */   
/*     */   public void setKstjr(String kstjr) {
/* 123 */     this.kstjr = kstjr;
/*     */   }
/*     */   
/*     */   public Long getKstjsj() {
/* 127 */     return this.kstjsj;
/*     */   }
/*     */   
/*     */   public void setKstjsj(Long kstjsj) {
/* 131 */     this.kstjsj = kstjsj;
/*     */   }
/*     */   
/*     */   public String getKsfzr() {
/* 135 */     return this.ksfzr;
/*     */   }
/*     */   
/*     */   public void setKsfzr(String ksfzr) {
/* 139 */     this.ksfzr = ksfzr;
/*     */   }
/*     */   
/*     */   public Long getKsfzrtjsj() {
/* 143 */     return this.ksfzrtjsj;
/*     */   }
/*     */   
/*     */   public void setKsfzrtjsj(Long ksfzrtjsj) {
/* 147 */     this.ksfzrtjsj = ksfzrtjsj;
/*     */   }
/*     */   
/*     */   public String getDwldyj() {
/* 151 */     return this.dwldyj;
/*     */   }
/*     */   
/*     */   public void setDwldyj(String dwldyj) {
/* 155 */     this.dwldyj = dwldyj;
/*     */   }
/*     */   
/*     */   public String getDwld() {
/* 159 */     return this.dwld;
/*     */   }
/*     */   
/*     */   public void setDwld(String dwld) {
/* 163 */     this.dwld = dwld;
/*     */   }
/*     */   
/*     */   public Long getDwldtjsj() {
/* 167 */     return this.dwldtjsj;
/*     */   }
/*     */   
/*     */   public void setDwldtjsj(Long dwldtjsj) {
/* 171 */     this.dwldtjsj = dwldtjsj;
/*     */   }
/*     */   
/*     */   public String getXgsm() {
/* 175 */     return this.xgsm;
/*     */   }
/*     */   
/*     */   public void setXgsm(String xgsm) {
/* 179 */     this.xgsm = xgsm;
/*     */   }
/*     */   
/*     */   public String getMkxgr() {
/* 183 */     return this.mkxgr;
/*     */   }
/*     */   
/*     */   public void setMkxgr(String mkxgr) {
/* 187 */     this.mkxgr = mkxgr;
/*     */   }
/*     */   
/*     */   public Long getMkxgrtjsj() {
/* 191 */     return this.mkxgrtjsj;
/*     */   }
/*     */   
/*     */   public void setMkxgrtjsj(Long mkxgrtjsj) {
/* 195 */     this.mkxgrtjsj = mkxgrtjsj;
/*     */   }
/*     */   
/*     */   public String getXxrycsyj() {
/* 199 */     return this.xxrycsyj;
/*     */   }
/*     */   
/*     */   public void setXxrycsyj(String xxrycsyj) {
/* 203 */     this.xxrycsyj = xxrycsyj;
/*     */   }
/*     */   
/*     */   public String getXxcsr() {
/* 207 */     return this.xxcsr;
/*     */   }
/*     */   
/*     */   public void setXxcsr(String xxcsr) {
/* 211 */     this.xxcsr = xxcsr;
/*     */   }
/*     */   
/*     */   public Long getXxcsrtjsj() {
/* 215 */     return this.xxcsrtjsj;
/*     */   }
/*     */   
/*     */   public void setXxcsrtjsj(Long xxcsrtjsj) {
/* 219 */     this.xxcsrtjsj = xxcsrtjsj;
/*     */   }
/*     */   
/*     */   public String getKscsyj() {
/* 223 */     return this.kscsyj;
/*     */   }
/*     */   
/*     */   public void setKscsyj(String kscsyj) {
/* 227 */     this.kscsyj = kscsyj;
/*     */   }
/*     */   
/*     */   public String getKscsr() {
/* 231 */     return this.kscsr;
/*     */   }
/*     */   
/*     */   public void setKscsr(String kscsr) {
/* 235 */     this.kscsr = kscsr;
/*     */   }
/*     */   
/*     */   public Long getKscsrtjsj() {
/* 239 */     return this.kscsrtjsj;
/*     */   }
/*     */   
/*     */   public void setKscsrtjsj(Long kscsrtjsj) {
/* 243 */     this.kscsrtjsj = kscsrtjsj;
/*     */   }
/*     */   
/*     */   public String getBillflag() {
/* 247 */     return this.billflag;
/*     */   }
/*     */   
/*     */   public void setBillflag(String billflag) {
/* 251 */     this.billflag = billflag;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\systembillmgmt\entity\Moduleamend.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
