/*     */ package WEB.com.insigma.siis.local.business.fundcollect.entity;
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
/*     */ public class Db03
/*     */   implements Serializable
/*     */ {
/*     */   private Long id;
/*     */   private String sbbm;
/*     */   private String zgsbbm;
/*     */   private String jjbm;
/*     */   private String jjxlbm;
/*     */   private String qsny;
/*     */   private String jsny;
/*     */   private Double gzjs;
/*     */   private Double yzje;
/*     */   private Double jfbl;
/*     */   private String sjlx;
/*     */   private String zzjgdm;
/*     */   private String ywlsh;
/*     */   private String ywlshOld;
/*     */   private String yzrs;
/*     */   private String sbcsyzsyf;
/*     */   private Long time;
/*     */   private Long prseno;
/*     */   private String flag;
/*     */   
/*     */   public Db03() {}
/*     */   
/*     */   public Db03(Long id, Long prseno, String flag) {
/*  39 */     this.id = id;
/*  40 */     this.prseno = prseno;
/*  41 */     this.flag = flag;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Db03(Long id, String sbbm, String zgsbbm, String jjbm, String jjxlbm, String qsny, String jsny, Double gzjs, Double yzje, Double jfbl, String sjlx, String zzjgdm, String ywlsh, String ywlshOld, String yzrs, String sbcsyzsyf, Long time, Long prseno, String flag) {
/*  50 */     this.id = id;
/*  51 */     this.sbbm = sbbm;
/*  52 */     this.zgsbbm = zgsbbm;
/*  53 */     this.jjbm = jjbm;
/*  54 */     this.jjxlbm = jjxlbm;
/*  55 */     this.qsny = qsny;
/*  56 */     this.jsny = jsny;
/*  57 */     this.gzjs = gzjs;
/*  58 */     this.yzje = yzje;
/*  59 */     this.jfbl = jfbl;
/*  60 */     this.sjlx = sjlx;
/*  61 */     this.zzjgdm = zzjgdm;
/*  62 */     this.ywlsh = ywlsh;
/*  63 */     this.ywlshOld = ywlshOld;
/*  64 */     this.yzrs = yzrs;
/*  65 */     this.sbcsyzsyf = sbcsyzsyf;
/*  66 */     this.time = time;
/*  67 */     this.prseno = prseno;
/*  68 */     this.flag = flag;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Long getId() {
/*  74 */     return this.id;
/*     */   }
/*     */   
/*     */   public void setId(Long id) {
/*  78 */     this.id = id;
/*     */   }
/*     */   
/*     */   public String getSbbm() {
/*  82 */     return this.sbbm;
/*     */   }
/*     */   
/*     */   public void setSbbm(String sbbm) {
/*  86 */     this.sbbm = sbbm;
/*     */   }
/*     */   
/*     */   public String getZgsbbm() {
/*  90 */     return this.zgsbbm;
/*     */   }
/*     */   
/*     */   public void setZgsbbm(String zgsbbm) {
/*  94 */     this.zgsbbm = zgsbbm;
/*     */   }
/*     */   
/*     */   public String getJjbm() {
/*  98 */     return this.jjbm;
/*     */   }
/*     */   
/*     */   public void setJjbm(String jjbm) {
/* 102 */     this.jjbm = jjbm;
/*     */   }
/*     */   
/*     */   public String getJjxlbm() {
/* 106 */     return this.jjxlbm;
/*     */   }
/*     */   
/*     */   public void setJjxlbm(String jjxlbm) {
/* 110 */     this.jjxlbm = jjxlbm;
/*     */   }
/*     */   
/*     */   public String getQsny() {
/* 114 */     return this.qsny;
/*     */   }
/*     */   
/*     */   public void setQsny(String qsny) {
/* 118 */     this.qsny = qsny;
/*     */   }
/*     */   
/*     */   public String getJsny() {
/* 122 */     return this.jsny;
/*     */   }
/*     */   
/*     */   public void setJsny(String jsny) {
/* 126 */     this.jsny = jsny;
/*     */   }
/*     */   
/*     */   public Double getGzjs() {
/* 130 */     return this.gzjs;
/*     */   }
/*     */   
/*     */   public void setGzjs(Double gzjs) {
/* 134 */     this.gzjs = gzjs;
/*     */   }
/*     */   
/*     */   public Double getYzje() {
/* 138 */     return this.yzje;
/*     */   }
/*     */   
/*     */   public void setYzje(Double yzje) {
/* 142 */     this.yzje = yzje;
/*     */   }
/*     */   
/*     */   public Double getJfbl() {
/* 146 */     return this.jfbl;
/*     */   }
/*     */   
/*     */   public void setJfbl(Double jfbl) {
/* 150 */     this.jfbl = jfbl;
/*     */   }
/*     */   
/*     */   public String getSjlx() {
/* 154 */     return this.sjlx;
/*     */   }
/*     */   
/*     */   public void setSjlx(String sjlx) {
/* 158 */     this.sjlx = sjlx;
/*     */   }
/*     */   
/*     */   public String getZzjgdm() {
/* 162 */     return this.zzjgdm;
/*     */   }
/*     */   
/*     */   public void setZzjgdm(String zzjgdm) {
/* 166 */     this.zzjgdm = zzjgdm;
/*     */   }
/*     */   
/*     */   public String getYwlsh() {
/* 170 */     return this.ywlsh;
/*     */   }
/*     */   
/*     */   public void setYwlsh(String ywlsh) {
/* 174 */     this.ywlsh = ywlsh;
/*     */   }
/*     */   
/*     */   public String getYwlshOld() {
/* 178 */     return this.ywlshOld;
/*     */   }
/*     */   
/*     */   public void setYwlshOld(String ywlshOld) {
/* 182 */     this.ywlshOld = ywlshOld;
/*     */   }
/*     */   
/*     */   public String getYzrs() {
/* 186 */     return this.yzrs;
/*     */   }
/*     */   
/*     */   public void setYzrs(String yzrs) {
/* 190 */     this.yzrs = yzrs;
/*     */   }
/*     */   
/*     */   public String getSbcsyzsyf() {
/* 194 */     return this.sbcsyzsyf;
/*     */   }
/*     */   
/*     */   public void setSbcsyzsyf(String sbcsyzsyf) {
/* 198 */     this.sbcsyzsyf = sbcsyzsyf;
/*     */   }
/*     */   
/*     */   public Long getTime() {
/* 202 */     return this.time;
/*     */   }
/*     */   
/*     */   public void setTime(Long time) {
/* 206 */     this.time = time;
/*     */   }
/*     */   
/*     */   public Long getPrseno() {
/* 210 */     return this.prseno;
/*     */   }
/*     */   
/*     */   public void setPrseno(Long prseno) {
/* 214 */     this.prseno = prseno;
/*     */   }
/*     */   
/*     */   public String getFlag() {
/* 218 */     return this.flag;
/*     */   }
/*     */   
/*     */   public void setFlag(String flag) {
/* 222 */     this.flag = flag;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\fundcollect\entity\Db03.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
