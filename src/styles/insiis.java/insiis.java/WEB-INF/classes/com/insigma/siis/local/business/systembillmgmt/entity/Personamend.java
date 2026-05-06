/*     */ package WEB.com.insigma.siis.local.business.systembillmgmt.entity;
/*     */ 
/*     */ import java.io.Serializable;
/*     */ 
/*     */ public class Personamend implements Serializable {
/*     */   private static final long serialVersionUID = 1L;
/*     */   private Long moduleid;
/*     */   private String xgxz;
/*     */   private String xglx;
/*     */   private String ywks;
/*     */   private String sch;
/*     */   private String xm;
/*     */   private String sfz;
/*     */   private Long cjgzsj;
/*     */   private String xgyy;
/*     */   private String xmxgh;
/*     */   private String sfzxgh;
/*     */   private Long cjgzsjxgh;
/*     */   private String clqd;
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
/*     */   
/*     */   public Personamend() {}
/*     */   
/*     */   public Personamend(Long moduleid) {
/*  38 */     this.moduleid = moduleid;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Personamend(Long moduleid, String xgxz, String xglx, String ywks, String sch, String xm, String sfz, Long cjgzsj, String xgyy, String xmxgh, String sfzxgh, Long cjgzsjxgh, String clqd, String kstjr, Long kstjsj, String ksfzr, Long ksfzrtjsj, String dwldyj, String dwld, Long dwldtjsj, String xgsm, String mkxgr, Long mkxgrtjsj, String xxrycsyj, String xxcsr, Long xxcsrtjsj, String billflag) {
/*  47 */     this.moduleid = moduleid;
/*  48 */     this.xgxz = xgxz;
/*  49 */     this.xglx = xglx;
/*  50 */     this.ywks = ywks;
/*  51 */     this.sch = sch;
/*  52 */     this.xm = xm;
/*  53 */     this.sfz = sfz;
/*  54 */     this.cjgzsj = cjgzsj;
/*  55 */     this.xgyy = xgyy;
/*  56 */     this.xmxgh = xmxgh;
/*  57 */     this.sfzxgh = sfzxgh;
/*  58 */     this.cjgzsjxgh = cjgzsjxgh;
/*  59 */     this.clqd = clqd;
/*  60 */     this.kstjr = kstjr;
/*  61 */     this.kstjsj = kstjsj;
/*  62 */     this.ksfzr = ksfzr;
/*  63 */     this.ksfzrtjsj = ksfzrtjsj;
/*  64 */     this.dwldyj = dwldyj;
/*  65 */     this.dwld = dwld;
/*  66 */     this.dwldtjsj = dwldtjsj;
/*  67 */     this.xgsm = xgsm;
/*  68 */     this.mkxgr = mkxgr;
/*  69 */     this.mkxgrtjsj = mkxgrtjsj;
/*  70 */     this.xxrycsyj = xxrycsyj;
/*  71 */     this.xxcsr = xxcsr;
/*  72 */     this.xxcsrtjsj = xxcsrtjsj;
/*  73 */     this.billflag = billflag;
/*     */   }
/*     */ 
/*     */   
/*     */   public Long getModuleid() {
/*  78 */     return this.moduleid;
/*     */   }
/*     */   public void setModuleid(Long moduleid) {
/*  81 */     this.moduleid = moduleid;
/*     */   }
/*     */   public String getXgxz() {
/*  84 */     return this.xgxz;
/*     */   }
/*     */   public void setXgxz(String xgxz) {
/*  87 */     this.xgxz = xgxz;
/*     */   }
/*     */   public String getXglx() {
/*  90 */     return this.xglx;
/*     */   }
/*     */   public void setXglx(String xglx) {
/*  93 */     this.xglx = xglx;
/*     */   }
/*     */   public String getYwks() {
/*  96 */     return this.ywks;
/*     */   }
/*     */   public void setYwks(String ywks) {
/*  99 */     this.ywks = ywks;
/*     */   }
/*     */   public String getSch() {
/* 102 */     return this.sch;
/*     */   }
/*     */   public void setSch(String sch) {
/* 105 */     this.sch = sch;
/*     */   }
/*     */   public String getXgyy() {
/* 108 */     return this.xgyy;
/*     */   }
/*     */   public void setXgyy(String xgyy) {
/* 111 */     this.xgyy = xgyy;
/*     */   }
/*     */   public String getXmxgh() {
/* 114 */     return this.xmxgh;
/*     */   }
/*     */   public void setXmxgh(String xmxgh) {
/* 117 */     this.xmxgh = xmxgh;
/*     */   }
/*     */   public String getSfzxgh() {
/* 120 */     return this.sfzxgh;
/*     */   }
/*     */   public void setSfzxgh(String sfzxgh) {
/* 123 */     this.sfzxgh = sfzxgh;
/*     */   }
/*     */   public Long getCjgzsjxgh() {
/* 126 */     return this.cjgzsjxgh;
/*     */   }
/*     */   
/*     */   public String getKstjr() {
/* 130 */     return this.kstjr;
/*     */   }
/*     */   public void setKstjr(String kstjr) {
/* 133 */     this.kstjr = kstjr;
/*     */   }
/*     */   public Long getKstjsj() {
/* 136 */     return this.kstjsj;
/*     */   }
/*     */   public void setKstjsj(Long kstjsj) {
/* 139 */     this.kstjsj = kstjsj;
/*     */   }
/*     */   public String getKsfzr() {
/* 142 */     return this.ksfzr;
/*     */   }
/*     */   public void setKsfzr(String ksfzr) {
/* 145 */     this.ksfzr = ksfzr;
/*     */   }
/*     */   public Long getKsfzrtjsj() {
/* 148 */     return this.ksfzrtjsj;
/*     */   }
/*     */   public void setKsfzrtjsj(Long ksfzrtjsj) {
/* 151 */     this.ksfzrtjsj = ksfzrtjsj;
/*     */   }
/*     */   public String getDwldyj() {
/* 154 */     return this.dwldyj;
/*     */   }
/*     */   public void setDwldyj(String dwldyj) {
/* 157 */     this.dwldyj = dwldyj;
/*     */   }
/*     */   public String getDwld() {
/* 160 */     return this.dwld;
/*     */   }
/*     */   public void setDwld(String dwld) {
/* 163 */     this.dwld = dwld;
/*     */   }
/*     */   public Long getDwldtjsj() {
/* 166 */     return this.dwldtjsj;
/*     */   }
/*     */   public void setDwldtjsj(Long dwldtjsj) {
/* 169 */     this.dwldtjsj = dwldtjsj;
/*     */   }
/*     */   public String getXgsm() {
/* 172 */     return this.xgsm;
/*     */   }
/*     */   public void setXgsm(String xgsm) {
/* 175 */     this.xgsm = xgsm;
/*     */   }
/*     */   public String getMkxgr() {
/* 178 */     return this.mkxgr;
/*     */   }
/*     */   public void setMkxgr(String mkxgr) {
/* 181 */     this.mkxgr = mkxgr;
/*     */   }
/*     */   public Long getMkxgrtjsj() {
/* 184 */     return this.mkxgrtjsj;
/*     */   }
/*     */   public void setMkxgrtjsj(Long mkxgrtjsj) {
/* 187 */     this.mkxgrtjsj = mkxgrtjsj;
/*     */   }
/*     */   public String getXxrycsyj() {
/* 190 */     return this.xxrycsyj;
/*     */   }
/*     */   public void setXxrycsyj(String xxrycsyj) {
/* 193 */     this.xxrycsyj = xxrycsyj;
/*     */   }
/*     */   public String getXxcsr() {
/* 196 */     return this.xxcsr;
/*     */   }
/*     */   public void setXxcsr(String xxcsr) {
/* 199 */     this.xxcsr = xxcsr;
/*     */   }
/*     */   public Long getXxcsrtjsj() {
/* 202 */     return this.xxcsrtjsj;
/*     */   }
/*     */   public void setXxcsrtjsj(Long xxcsrtjsj) {
/* 205 */     this.xxcsrtjsj = xxcsrtjsj;
/*     */   }
/*     */   public String getBillflag() {
/* 208 */     return this.billflag;
/*     */   }
/*     */   public void setBillflag(String billflag) {
/* 211 */     this.billflag = billflag;
/*     */   }
/*     */   
/*     */   public String getXm() {
/* 215 */     return this.xm;
/*     */   }
/*     */   
/*     */   public void setXm(String xm) {
/* 219 */     this.xm = xm;
/*     */   }
/*     */   
/*     */   public String getSfz() {
/* 223 */     return this.sfz;
/*     */   }
/*     */   
/*     */   public void setSfz(String sfz) {
/* 227 */     this.sfz = sfz;
/*     */   }
/*     */   
/*     */   public Long getCjgzsj() {
/* 231 */     return this.cjgzsj;
/*     */   }
/*     */   
/*     */   public void setCjgzsj(Long cjgzsj) {
/* 235 */     this.cjgzsj = cjgzsj;
/*     */   }
/*     */   
/*     */   public void setCjgzsjxgh(Long cjgzsjxgh) {
/* 239 */     this.cjgzsjxgh = cjgzsjxgh;
/*     */   }
/*     */   
/*     */   public String getClqd() {
/* 243 */     return this.clqd;
/*     */   }
/*     */   
/*     */   public void setClqd(String clqd) {
/* 247 */     this.clqd = clqd;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\systembillmgmt\entity\Personamend.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
