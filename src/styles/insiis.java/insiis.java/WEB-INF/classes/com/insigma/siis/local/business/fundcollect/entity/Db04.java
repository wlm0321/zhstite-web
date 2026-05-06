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
/*     */ public class Db04
/*     */   implements Serializable
/*     */ {
/*     */   private Long id;
/*     */   private Long ywlsh;
/*     */   private String zgsbbm;
/*     */   private String dsqybm;
/*     */   private String jjbm;
/*     */   private String jjxlbm;
/*     */   private String qsny;
/*     */   private String jsny;
/*     */   private Double yzje;
/*     */   private String lx;
/*     */   private String jzrq;
/*     */   private String jsbj;
/*     */   private String swdjzh;
/*     */   private String flag;
/*     */   private Long prseno;
/*     */   private String aae013;
/*     */   
/*     */   public Db04() {}
/*     */   
/*     */   public Db04(Long id, String flag, Long prseno) {
/*  35 */     this.id = id;
/*  36 */     this.flag = flag;
/*  37 */     this.prseno = prseno;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Db04(Long id, Long ywlsh, String zgsbbm, String dsqybm, String jjbm, String jjxlbm, String qsny, String jsny, Double yzje, String lx, String jzrq, String jsbj, String swdjzh, String flag, Long prseno, String aae013) {
/*  45 */     this.id = id;
/*  46 */     this.ywlsh = ywlsh;
/*  47 */     this.zgsbbm = zgsbbm;
/*  48 */     this.dsqybm = dsqybm;
/*  49 */     this.jjbm = jjbm;
/*  50 */     this.jjxlbm = jjxlbm;
/*  51 */     this.qsny = qsny;
/*  52 */     this.jsny = jsny;
/*  53 */     this.yzje = yzje;
/*  54 */     this.lx = lx;
/*  55 */     this.jzrq = jzrq;
/*  56 */     this.jsbj = jsbj;
/*  57 */     this.swdjzh = swdjzh;
/*  58 */     this.flag = flag;
/*  59 */     this.prseno = prseno;
/*  60 */     this.aae013 = aae013;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Long getId() {
/*  66 */     return this.id;
/*     */   }
/*     */   
/*     */   public void setId(Long id) {
/*  70 */     this.id = id;
/*     */   }
/*     */   
/*     */   public Long getYwlsh() {
/*  74 */     return this.ywlsh;
/*     */   }
/*     */   
/*     */   public void setYwlsh(Long ywlsh) {
/*  78 */     this.ywlsh = ywlsh;
/*     */   }
/*     */   
/*     */   public String getZgsbbm() {
/*  82 */     return this.zgsbbm;
/*     */   }
/*     */   
/*     */   public void setZgsbbm(String zgsbbm) {
/*  86 */     this.zgsbbm = zgsbbm;
/*     */   }
/*     */   
/*     */   public String getDsqybm() {
/*  90 */     return this.dsqybm;
/*     */   }
/*     */   
/*     */   public void setDsqybm(String dsqybm) {
/*  94 */     this.dsqybm = dsqybm;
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
/*     */   public Double getYzje() {
/* 130 */     return this.yzje;
/*     */   }
/*     */   
/*     */   public void setYzje(Double yzje) {
/* 134 */     this.yzje = yzje;
/*     */   }
/*     */   
/*     */   public String getLx() {
/* 138 */     return this.lx;
/*     */   }
/*     */   
/*     */   public void setLx(String lx) {
/* 142 */     this.lx = lx;
/*     */   }
/*     */   
/*     */   public String getJzrq() {
/* 146 */     return this.jzrq;
/*     */   }
/*     */   
/*     */   public void setJzrq(String jzrq) {
/* 150 */     this.jzrq = jzrq;
/*     */   }
/*     */   
/*     */   public String getJsbj() {
/* 154 */     return this.jsbj;
/*     */   }
/*     */   
/*     */   public void setJsbj(String jsbj) {
/* 158 */     this.jsbj = jsbj;
/*     */   }
/*     */   
/*     */   public String getSwdjzh() {
/* 162 */     return this.swdjzh;
/*     */   }
/*     */   
/*     */   public void setSwdjzh(String swdjzh) {
/* 166 */     this.swdjzh = swdjzh;
/*     */   }
/*     */   
/*     */   public String getFlag() {
/* 170 */     return this.flag;
/*     */   }
/*     */   
/*     */   public void setFlag(String flag) {
/* 174 */     this.flag = flag;
/*     */   }
/*     */   
/*     */   public Long getPrseno() {
/* 178 */     return this.prseno;
/*     */   }
/*     */   
/*     */   public void setPrseno(Long prseno) {
/* 182 */     this.prseno = prseno;
/*     */   }
/*     */   
/*     */   public String getAae013() {
/* 186 */     return this.aae013;
/*     */   }
/*     */   
/*     */   public void setAae013(String aae013) {
/* 190 */     this.aae013 = aae013;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\fundcollect\entity\Db04.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
