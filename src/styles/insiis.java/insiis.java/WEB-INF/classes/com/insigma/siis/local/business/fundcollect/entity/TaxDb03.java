/*     */ package WEB.com.insigma.siis.local.business.fundcollect.entity;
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
/*     */ public class TaxDb03
/*     */   implements Serializable
/*     */ {
/*     */   private Long id;
/*     */   private String sbbm;
/*     */   private String zgsbbm;
/*     */   private String jjbm;
/*     */   private String jjxlbm;
/*     */   private String ssnf;
/*     */   private String ssyf;
/*     */   private Double gzjs;
/*     */   private Double yzje;
/*     */   private Double jfbl;
/*     */   private String sjlx;
/*     */   private String zzjgdm;
/*     */   private String ywlsh;
/*     */   private String ywlshOld;
/*     */   private String yzrs;
/*     */   private String sbcsyzsyf;
/*     */   private Date time;
/*     */   private String flag;
/*     */   private String dsbm;
/*     */   private Date fsrq;
/*     */   private Long linkid;
/*     */   private String errmsg;
/*     */   private Long templsh;
/*     */   private Date hxrq;
/*     */   
/*     */   public String getDsbm() {
/*  41 */     return this.dsbm;
/*     */   }
/*     */   
/*     */   public void setDsbm(String dsbm) {
/*  45 */     this.dsbm = dsbm;
/*     */   }
/*     */   
/*     */   public Date getFsrq() {
/*  49 */     return this.fsrq;
/*     */   }
/*     */   
/*     */   public void setFsrq(Date fsrq) {
/*  53 */     this.fsrq = fsrq;
/*     */   }
/*     */   
/*     */   public Long getLinkid() {
/*  57 */     return this.linkid;
/*     */   }
/*     */   
/*     */   public void setLinkid(Long linkid) {
/*  61 */     this.linkid = linkid;
/*     */   }
/*     */   
/*     */   public String getErrmsg() {
/*  65 */     return this.errmsg;
/*     */   }
/*     */   
/*     */   public void setErrmsg(String errmsg) {
/*  69 */     this.errmsg = errmsg;
/*     */   }
/*     */   
/*     */   public Date getHxrq() {
/*  73 */     return this.hxrq;
/*     */   }
/*     */   
/*     */   public void setHxrq(Date hxrq) {
/*  77 */     this.hxrq = hxrq;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public TaxDb03() {}
/*     */ 
/*     */   
/*     */   public TaxDb03(Long id, String flag) {
/*  86 */     this.id = id;
/*  87 */     this.flag = flag;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public TaxDb03(Long id, String sbbm, String zgsbbm, String jjbm, String jjxlbm, String ssnf, String ssyf, Double gzjs, Double yzje, Double jfbl, String sjlx, String zzjgdm, String ywlsh, String ywlshOld, String yzrs, String sbcsyzsyf, Date time, String flag, String dsbm, Date fsrq, Long linkid, String errmsg, Long templsh, Date hxrq) {
/*  97 */     this.id = id;
/*  98 */     this.sbbm = sbbm;
/*  99 */     this.zgsbbm = zgsbbm;
/* 100 */     this.jjbm = jjbm;
/* 101 */     this.jjxlbm = jjxlbm;
/* 102 */     this.ssnf = ssnf;
/* 103 */     this.ssyf = ssyf;
/* 104 */     this.gzjs = gzjs;
/* 105 */     this.yzje = yzje;
/* 106 */     this.jfbl = jfbl;
/* 107 */     this.sjlx = sjlx;
/* 108 */     this.zzjgdm = zzjgdm;
/* 109 */     this.ywlsh = ywlsh;
/* 110 */     this.ywlshOld = ywlshOld;
/* 111 */     this.yzrs = yzrs;
/* 112 */     this.sbcsyzsyf = sbcsyzsyf;
/* 113 */     this.time = time;
/* 114 */     this.flag = flag;
/* 115 */     this.dsbm = dsbm;
/* 116 */     this.fsrq = fsrq;
/* 117 */     this.linkid = linkid;
/* 118 */     this.errmsg = errmsg;
/* 119 */     this.templsh = templsh;
/* 120 */     this.hxrq = hxrq;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Long getId() {
/* 126 */     return this.id;
/*     */   }
/*     */   
/*     */   public void setId(Long id) {
/* 130 */     this.id = id;
/*     */   }
/*     */   
/*     */   public String getSbbm() {
/* 134 */     return this.sbbm;
/*     */   }
/*     */   
/*     */   public void setSbbm(String sbbm) {
/* 138 */     this.sbbm = sbbm;
/*     */   }
/*     */   
/*     */   public String getZgsbbm() {
/* 142 */     return this.zgsbbm;
/*     */   }
/*     */   
/*     */   public void setZgsbbm(String zgsbbm) {
/* 146 */     this.zgsbbm = zgsbbm;
/*     */   }
/*     */   
/*     */   public String getJjbm() {
/* 150 */     return this.jjbm;
/*     */   }
/*     */   
/*     */   public void setJjbm(String jjbm) {
/* 154 */     this.jjbm = jjbm;
/*     */   }
/*     */   
/*     */   public String getJjxlbm() {
/* 158 */     return this.jjxlbm;
/*     */   }
/*     */   
/*     */   public void setJjxlbm(String jjxlbm) {
/* 162 */     this.jjxlbm = jjxlbm;
/*     */   }
/*     */   
/*     */   public String getSsnf() {
/* 166 */     return this.ssnf;
/*     */   }
/*     */   
/*     */   public void setSsnf(String ssnf) {
/* 170 */     this.ssnf = ssnf;
/*     */   }
/*     */   
/*     */   public String getSsyf() {
/* 174 */     return this.ssyf;
/*     */   }
/*     */   
/*     */   public void setSsyf(String ssyf) {
/* 178 */     this.ssyf = ssyf;
/*     */   }
/*     */   
/*     */   public Double getGzjs() {
/* 182 */     return this.gzjs;
/*     */   }
/*     */   
/*     */   public void setGzjs(Double gzjs) {
/* 186 */     this.gzjs = gzjs;
/*     */   }
/*     */   
/*     */   public Double getYzje() {
/* 190 */     return this.yzje;
/*     */   }
/*     */   
/*     */   public void setYzje(Double yzje) {
/* 194 */     this.yzje = yzje;
/*     */   }
/*     */   
/*     */   public Double getJfbl() {
/* 198 */     return this.jfbl;
/*     */   }
/*     */   
/*     */   public void setJfbl(Double jfbl) {
/* 202 */     this.jfbl = jfbl;
/*     */   }
/*     */   
/*     */   public String getSjlx() {
/* 206 */     return this.sjlx;
/*     */   }
/*     */   
/*     */   public void setSjlx(String sjlx) {
/* 210 */     this.sjlx = sjlx;
/*     */   }
/*     */   
/*     */   public String getZzjgdm() {
/* 214 */     return this.zzjgdm;
/*     */   }
/*     */   
/*     */   public void setZzjgdm(String zzjgdm) {
/* 218 */     this.zzjgdm = zzjgdm;
/*     */   }
/*     */   
/*     */   public String getYwlsh() {
/* 222 */     return this.ywlsh;
/*     */   }
/*     */   
/*     */   public void setYwlsh(String ywlsh) {
/* 226 */     this.ywlsh = ywlsh;
/*     */   }
/*     */   
/*     */   public String getYwlshOld() {
/* 230 */     return this.ywlshOld;
/*     */   }
/*     */   
/*     */   public void setYwlshOld(String ywlshOld) {
/* 234 */     this.ywlshOld = ywlshOld;
/*     */   }
/*     */   
/*     */   public String getYzrs() {
/* 238 */     return this.yzrs;
/*     */   }
/*     */   
/*     */   public void setYzrs(String yzrs) {
/* 242 */     this.yzrs = yzrs;
/*     */   }
/*     */   
/*     */   public String getSbcsyzsyf() {
/* 246 */     return this.sbcsyzsyf;
/*     */   }
/*     */   
/*     */   public void setSbcsyzsyf(String sbcsyzsyf) {
/* 250 */     this.sbcsyzsyf = sbcsyzsyf;
/*     */   }
/*     */   
/*     */   public Date getTime() {
/* 254 */     return this.time;
/*     */   }
/*     */   
/*     */   public void setTime(Date time) {
/* 258 */     this.time = time;
/*     */   }
/*     */   
/*     */   public String getFlag() {
/* 262 */     return this.flag;
/*     */   }
/*     */   
/*     */   public void setFlag(String flag) {
/* 266 */     this.flag = flag;
/*     */   }
/*     */   
/*     */   public Long getTemplsh() {
/* 270 */     return this.templsh;
/*     */   }
/*     */   
/*     */   public void setTemplsh(Long templsh) {
/* 274 */     this.templsh = templsh;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\fundcollect\entity\TaxDb03.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
