/*     */ package WEB.com.insigma.siis.local.business.ygzwutil.entity;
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
/*     */ public class JfjlAccept
/*     */   implements Serializable
/*     */ {
/*     */   private String projid;
/*     */   private String acceptMan;
/*     */   private String acceptTime;
/*     */   private String promisevalue;
/*     */   private String promisetype;
/*     */   private String promiseEtime;
/*     */   private String belongsystem;
/*     */   private String extend;
/*     */   private String createTime;
/*     */   private String syncStatus;
/*     */   private String syncResult;
/*     */   private Long dataversion;
/*     */   
/*     */   public JfjlAccept() {}
/*     */   
/*     */   public JfjlAccept(String extend, String syncResult) {
/*  33 */     this.extend = extend;
/*  34 */     this.syncResult = syncResult;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public JfjlAccept(String projid, String acceptMan, String acceptTime, String promisevalue, String promisetype, String promiseEtime, String belongsystem, String extend, String createTime, String syncStatus, String syncResult, Long dataversion) {
/*  43 */     this.projid = projid;
/*  44 */     this.acceptMan = acceptMan;
/*  45 */     this.acceptTime = acceptTime;
/*  46 */     this.promisevalue = promisevalue;
/*  47 */     this.promisetype = promisetype;
/*  48 */     this.promiseEtime = promiseEtime;
/*  49 */     this.belongsystem = belongsystem;
/*  50 */     this.extend = extend;
/*  51 */     this.createTime = createTime;
/*  52 */     this.syncStatus = syncStatus;
/*  53 */     this.syncResult = syncResult;
/*  54 */     this.dataversion = dataversion;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public String getProjid() {
/*  60 */     return this.projid;
/*     */   }
/*     */   
/*     */   public void setProjid(String projid) {
/*  64 */     this.projid = projid;
/*     */   }
/*     */   
/*     */   public String getAcceptMan() {
/*  68 */     return this.acceptMan;
/*     */   }
/*     */   
/*     */   public void setAcceptMan(String acceptMan) {
/*  72 */     this.acceptMan = acceptMan;
/*     */   }
/*     */   
/*     */   public String getAcceptTime() {
/*  76 */     return this.acceptTime;
/*     */   }
/*     */   
/*     */   public void setAcceptTime(String acceptTime) {
/*  80 */     this.acceptTime = acceptTime;
/*     */   }
/*     */   
/*     */   public String getPromisevalue() {
/*  84 */     return this.promisevalue;
/*     */   }
/*     */   
/*     */   public void setPromisevalue(String promisevalue) {
/*  88 */     this.promisevalue = promisevalue;
/*     */   }
/*     */   
/*     */   public String getPromisetype() {
/*  92 */     return this.promisetype;
/*     */   }
/*     */   
/*     */   public void setPromisetype(String promisetype) {
/*  96 */     this.promisetype = promisetype;
/*     */   }
/*     */   
/*     */   public String getPromiseEtime() {
/* 100 */     return this.promiseEtime;
/*     */   }
/*     */   
/*     */   public void setPromiseEtime(String promiseEtime) {
/* 104 */     this.promiseEtime = promiseEtime;
/*     */   }
/*     */   
/*     */   public String getBelongsystem() {
/* 108 */     return this.belongsystem;
/*     */   }
/*     */   
/*     */   public void setBelongsystem(String belongsystem) {
/* 112 */     this.belongsystem = belongsystem;
/*     */   }
/*     */   
/*     */   public String getExtend() {
/* 116 */     return this.extend;
/*     */   }
/*     */   
/*     */   public void setExtend(String extend) {
/* 120 */     this.extend = extend;
/*     */   }
/*     */   
/*     */   public String getCreateTime() {
/* 124 */     return this.createTime;
/*     */   }
/*     */   
/*     */   public void setCreateTime(String createTime) {
/* 128 */     this.createTime = createTime;
/*     */   }
/*     */   
/*     */   public String getSyncStatus() {
/* 132 */     return this.syncStatus;
/*     */   }
/*     */   
/*     */   public void setSyncStatus(String syncStatus) {
/* 136 */     this.syncStatus = syncStatus;
/*     */   }
/*     */   
/*     */   public String getSyncResult() {
/* 140 */     return this.syncResult;
/*     */   }
/*     */   
/*     */   public void setSyncResult(String syncResult) {
/* 144 */     this.syncResult = syncResult;
/*     */   }
/*     */   
/*     */   public Long getDataversion() {
/* 148 */     return this.dataversion;
/*     */   }
/*     */   
/*     */   public void setDataversion(Long dataversion) {
/* 152 */     this.dataversion = dataversion;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\ygzwutil\entity\JfjlAccept.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
