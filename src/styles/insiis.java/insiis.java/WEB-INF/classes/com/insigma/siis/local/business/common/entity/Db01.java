/*     */ package WEB.com.insigma.siis.local.business.common.entity;
/*     */ 
/*     */ import java.io.Serializable;
/*     */ import java.util.Date;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class Db01
/*     */   implements Serializable
/*     */ {
/*     */   private static final long serialVersionUID = 1L;
/*     */   private Long id;
/*     */   private String dsqybm;
/*     */   private String zgsbbm;
/*     */   private String jjbm;
/*     */   private String qymc;
/*     */   private String qydz;
/*     */   private String zzjgdm;
/*     */   private String frxm;
/*     */   private String frsfzh;
/*     */   private String frlxdh;
/*     */   private String jjxz;
/*     */   private String hy;
/*     */   private String khyh;
/*     */   private String yhzh;
/*     */   private String lxdh;
/*     */   private String lxr;
/*     */   private String yb;
/*     */   private String flag;
/*     */   private String jd;
/*     */   private Date jssj;
/*     */   
/*     */   public Db01() {}
/*     */   
/*     */   public Db01(Long id, String flag) {
/*  42 */     this.id = id;
/*  43 */     this.flag = flag;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Db01(Long id, String dsqybm, String zgsbbm, String jjbm, String qymc, String qydz, String zzjgdm, String frxm, String frsfzh, String frlxdh, String jjxz, String hy, String khyh, String yhzh, String lxdh, String lxr, String yb, String flag, String jd, Date jssj) {
/*  52 */     this.id = id;
/*  53 */     this.dsqybm = dsqybm;
/*  54 */     this.zgsbbm = zgsbbm;
/*  55 */     this.jjbm = jjbm;
/*  56 */     this.qymc = qymc;
/*  57 */     this.qydz = qydz;
/*  58 */     this.zzjgdm = zzjgdm;
/*  59 */     this.frxm = frxm;
/*  60 */     this.frsfzh = frsfzh;
/*  61 */     this.frlxdh = frlxdh;
/*  62 */     this.jjxz = jjxz;
/*  63 */     this.hy = hy;
/*  64 */     this.khyh = khyh;
/*  65 */     this.yhzh = yhzh;
/*  66 */     this.lxdh = lxdh;
/*  67 */     this.lxr = lxr;
/*  68 */     this.yb = yb;
/*  69 */     this.flag = flag;
/*  70 */     this.jd = jd;
/*  71 */     this.jssj = jssj;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Long getId() {
/*  77 */     return this.id;
/*     */   }
/*     */   
/*     */   public void setId(Long id) {
/*  81 */     this.id = id;
/*     */   }
/*     */   
/*     */   public String getDsqybm() {
/*  85 */     return this.dsqybm;
/*     */   }
/*     */   
/*     */   public void setDsqybm(String dsqybm) {
/*  89 */     this.dsqybm = dsqybm;
/*     */   }
/*     */   
/*     */   public String getZgsbbm() {
/*  93 */     return this.zgsbbm;
/*     */   }
/*     */   
/*     */   public void setZgsbbm(String zgsbbm) {
/*  97 */     this.zgsbbm = zgsbbm;
/*     */   }
/*     */   
/*     */   public String getJjbm() {
/* 101 */     return this.jjbm;
/*     */   }
/*     */   
/*     */   public void setJjbm(String jjbm) {
/* 105 */     this.jjbm = jjbm;
/*     */   }
/*     */   
/*     */   public String getQymc() {
/* 109 */     return this.qymc;
/*     */   }
/*     */   
/*     */   public void setQymc(String qymc) {
/* 113 */     this.qymc = qymc;
/*     */   }
/*     */   
/*     */   public String getQydz() {
/* 117 */     return this.qydz;
/*     */   }
/*     */   
/*     */   public void setQydz(String qydz) {
/* 121 */     this.qydz = qydz;
/*     */   }
/*     */   
/*     */   public String getZzjgdm() {
/* 125 */     return this.zzjgdm;
/*     */   }
/*     */   
/*     */   public void setZzjgdm(String zzjgdm) {
/* 129 */     this.zzjgdm = zzjgdm;
/*     */   }
/*     */   
/*     */   public String getFrxm() {
/* 133 */     return this.frxm;
/*     */   }
/*     */   
/*     */   public void setFrxm(String frxm) {
/* 137 */     this.frxm = frxm;
/*     */   }
/*     */   
/*     */   public String getFrsfzh() {
/* 141 */     return this.frsfzh;
/*     */   }
/*     */   
/*     */   public void setFrsfzh(String frsfzh) {
/* 145 */     this.frsfzh = frsfzh;
/*     */   }
/*     */   
/*     */   public String getFrlxdh() {
/* 149 */     return this.frlxdh;
/*     */   }
/*     */   
/*     */   public void setFrlxdh(String frlxdh) {
/* 153 */     this.frlxdh = frlxdh;
/*     */   }
/*     */   
/*     */   public String getJjxz() {
/* 157 */     return this.jjxz;
/*     */   }
/*     */   
/*     */   public void setJjxz(String jjxz) {
/* 161 */     this.jjxz = jjxz;
/*     */   }
/*     */   
/*     */   public String getHy() {
/* 165 */     return this.hy;
/*     */   }
/*     */   
/*     */   public void setHy(String hy) {
/* 169 */     this.hy = hy;
/*     */   }
/*     */   
/*     */   public String getKhyh() {
/* 173 */     return this.khyh;
/*     */   }
/*     */   
/*     */   public void setKhyh(String khyh) {
/* 177 */     this.khyh = khyh;
/*     */   }
/*     */   
/*     */   public String getYhzh() {
/* 181 */     return this.yhzh;
/*     */   }
/*     */   
/*     */   public void setYhzh(String yhzh) {
/* 185 */     this.yhzh = yhzh;
/*     */   }
/*     */   
/*     */   public String getLxdh() {
/* 189 */     return this.lxdh;
/*     */   }
/*     */   
/*     */   public void setLxdh(String lxdh) {
/* 193 */     this.lxdh = lxdh;
/*     */   }
/*     */   
/*     */   public String getLxr() {
/* 197 */     return this.lxr;
/*     */   }
/*     */   
/*     */   public void setLxr(String lxr) {
/* 201 */     this.lxr = lxr;
/*     */   }
/*     */   
/*     */   public String getYb() {
/* 205 */     return this.yb;
/*     */   }
/*     */   
/*     */   public void setYb(String yb) {
/* 209 */     this.yb = yb;
/*     */   }
/*     */   
/*     */   public String getFlag() {
/* 213 */     return this.flag;
/*     */   }
/*     */   
/*     */   public void setFlag(String flag) {
/* 217 */     this.flag = flag;
/*     */   }
/*     */   
/*     */   public String getJd() {
/* 221 */     return this.jd;
/*     */   }
/*     */   
/*     */   public void setJd(String jd) {
/* 225 */     this.jd = jd;
/*     */   }
/*     */   
/*     */   public Date getJssj() {
/* 229 */     return this.jssj;
/*     */   }
/*     */   
/*     */   public void setJssj(Date jssj) {
/* 233 */     this.jssj = jssj;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\common\entity\Db01.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
