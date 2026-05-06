/*     */ package WEB.com.insigma.siis.local.business.ygzwutil.entity;
/*     */ 
/*     */ import java.io.Serializable;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class JfjlJdxx
/*     */   implements Serializable
/*     */ {
/*     */   private String projid;
/*     */   private String bmbh;
/*     */   private String bmmc;
/*     */   private String clrxm;
/*     */   private String clrbm;
/*     */   private String jdyj;
/*     */   private String jdflyj;
/*     */   private String bjsj;
/*     */   private String bjjg;
/*     */   private String bljgms;
/*     */   private String zfthyy;
/*     */   private String jfxs;
/*     */   private String sqnrms;
/*     */   private Double gdblsx;
/*     */   private String datastate;
/*     */   private String belongsystem;
/*     */   private String extend;
/*     */   private String createTime;
/*     */   private String syncStatus;
/*     */   private String syncResult;
/*     */   private Long dataversion;
/*     */   
/*     */   public JfjlJdxx() {}
/*     */   
/*     */   public JfjlJdxx(String bmbh, String clrbm, String jdflyj, String bljgms, String zfthyy, Double gdblsx, String extend, String syncResult) {
/*  38 */     this.bmbh = bmbh;
/*  39 */     this.clrbm = clrbm;
/*  40 */     this.jdflyj = jdflyj;
/*  41 */     this.bljgms = bljgms;
/*  42 */     this.zfthyy = zfthyy;
/*  43 */     this.gdblsx = gdblsx;
/*  44 */     this.extend = extend;
/*  45 */     this.syncResult = syncResult;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public JfjlJdxx(String projid, String bmbh, String bmmc, String clrxm, String clrbm, String jdyj, String jdflyj, String bjsj, String bjjg, String bljgms, String zfthyy, String jfxs, String sqnrms, Double gdblsx, String datastate, String belongsystem, String extend, String createTime, String syncStatus, String syncResult, Long dataversion) {
/*  55 */     this.projid = projid;
/*  56 */     this.bmbh = bmbh;
/*  57 */     this.bmmc = bmmc;
/*  58 */     this.clrxm = clrxm;
/*  59 */     this.clrbm = clrbm;
/*  60 */     this.jdyj = jdyj;
/*  61 */     this.jdflyj = jdflyj;
/*  62 */     this.bjsj = bjsj;
/*  63 */     this.bjjg = bjjg;
/*  64 */     this.bljgms = bljgms;
/*  65 */     this.zfthyy = zfthyy;
/*  66 */     this.jfxs = jfxs;
/*  67 */     this.sqnrms = sqnrms;
/*  68 */     this.gdblsx = gdblsx;
/*  69 */     this.datastate = datastate;
/*  70 */     this.belongsystem = belongsystem;
/*  71 */     this.extend = extend;
/*  72 */     this.createTime = createTime;
/*  73 */     this.syncStatus = syncStatus;
/*  74 */     this.syncResult = syncResult;
/*  75 */     this.dataversion = dataversion;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public String getProjid() {
/*  81 */     return this.projid;
/*     */   }
/*     */   
/*     */   public void setProjid(String projid) {
/*  85 */     this.projid = projid;
/*     */   }
/*     */   
/*     */   public String getBmbh() {
/*  89 */     return this.bmbh;
/*     */   }
/*     */   
/*     */   public void setBmbh(String bmbh) {
/*  93 */     this.bmbh = bmbh;
/*     */   }
/*     */   
/*     */   public String getBmmc() {
/*  97 */     return this.bmmc;
/*     */   }
/*     */   
/*     */   public void setBmmc(String bmmc) {
/* 101 */     this.bmmc = bmmc;
/*     */   }
/*     */   
/*     */   public String getClrxm() {
/* 105 */     return this.clrxm;
/*     */   }
/*     */   
/*     */   public void setClrxm(String clrxm) {
/* 109 */     this.clrxm = clrxm;
/*     */   }
/*     */   
/*     */   public String getClrbm() {
/* 113 */     return this.clrbm;
/*     */   }
/*     */   
/*     */   public void setClrbm(String clrbm) {
/* 117 */     this.clrbm = clrbm;
/*     */   }
/*     */   
/*     */   public String getJdyj() {
/* 121 */     return this.jdyj;
/*     */   }
/*     */   
/*     */   public void setJdyj(String jdyj) {
/* 125 */     this.jdyj = jdyj;
/*     */   }
/*     */   
/*     */   public String getJdflyj() {
/* 129 */     return this.jdflyj;
/*     */   }
/*     */   
/*     */   public void setJdflyj(String jdflyj) {
/* 133 */     this.jdflyj = jdflyj;
/*     */   }
/*     */   
/*     */   public String getBjsj() {
/* 137 */     return this.bjsj;
/*     */   }
/*     */   
/*     */   public void setBjsj(String bjsj) {
/* 141 */     this.bjsj = bjsj;
/*     */   }
/*     */   
/*     */   public String getBjjg() {
/* 145 */     return this.bjjg;
/*     */   }
/*     */   
/*     */   public void setBjjg(String bjjg) {
/* 149 */     this.bjjg = bjjg;
/*     */   }
/*     */   
/*     */   public String getBljgms() {
/* 153 */     return this.bljgms;
/*     */   }
/*     */   
/*     */   public void setBljgms(String bljgms) {
/* 157 */     this.bljgms = bljgms;
/*     */   }
/*     */   
/*     */   public String getZfthyy() {
/* 161 */     return this.zfthyy;
/*     */   }
/*     */   
/*     */   public void setZfthyy(String zfthyy) {
/* 165 */     this.zfthyy = zfthyy;
/*     */   }
/*     */   
/*     */   public String getJfxs() {
/* 169 */     return this.jfxs;
/*     */   }
/*     */   
/*     */   public void setJfxs(String jfxs) {
/* 173 */     this.jfxs = jfxs;
/*     */   }
/*     */   
/*     */   public String getSqnrms() {
/* 177 */     return this.sqnrms;
/*     */   }
/*     */   
/*     */   public void setSqnrms(String sqnrms) {
/* 181 */     this.sqnrms = sqnrms;
/*     */   }
/*     */   
/*     */   public Double getGdblsx() {
/* 185 */     return this.gdblsx;
/*     */   }
/*     */   
/*     */   public void setGdblsx(Double gdblsx) {
/* 189 */     this.gdblsx = gdblsx;
/*     */   }
/*     */   
/*     */   public String getDatastate() {
/* 193 */     return this.datastate;
/*     */   }
/*     */   
/*     */   public void setDatastate(String datastate) {
/* 197 */     this.datastate = datastate;
/*     */   }
/*     */   
/*     */   public String getBelongsystem() {
/* 201 */     return this.belongsystem;
/*     */   }
/*     */   
/*     */   public void setBelongsystem(String belongsystem) {
/* 205 */     this.belongsystem = belongsystem;
/*     */   }
/*     */   
/*     */   public String getExtend() {
/* 209 */     return this.extend;
/*     */   }
/*     */   
/*     */   public void setExtend(String extend) {
/* 213 */     this.extend = extend;
/*     */   }
/*     */   
/*     */   public String getCreateTime() {
/* 217 */     return this.createTime;
/*     */   }
/*     */   
/*     */   public void setCreateTime(String createTime) {
/* 221 */     this.createTime = createTime;
/*     */   }
/*     */   
/*     */   public String getSyncStatus() {
/* 225 */     return this.syncStatus;
/*     */   }
/*     */   
/*     */   public void setSyncStatus(String syncStatus) {
/* 229 */     this.syncStatus = syncStatus;
/*     */   }
/*     */   
/*     */   public String getSyncResult() {
/* 233 */     return this.syncResult;
/*     */   }
/*     */   
/*     */   public void setSyncResult(String syncResult) {
/* 237 */     this.syncResult = syncResult;
/*     */   }
/*     */   
/*     */   public Long getDataversion() {
/* 241 */     return this.dataversion;
/*     */   }
/*     */   
/*     */   public void setDataversion(Long dataversion) {
/* 245 */     this.dataversion = dataversion;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\ygzwutil\entity\JfjlJdxx.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
