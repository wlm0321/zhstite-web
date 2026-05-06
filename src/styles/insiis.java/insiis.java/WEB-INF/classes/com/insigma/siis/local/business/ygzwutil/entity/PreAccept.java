/*     */ package WEB.com.insigma.siis.local.business.ygzwutil.entity;
/*     */ 
/*     */ import java.io.Serializable;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class PreAccept
/*     */   implements Serializable
/*     */ {
/*     */   private String projid;
/*     */   private Long dataversion;
/*     */   private String acceptMan;
/*     */   private String acceptTime;
/*     */   private String promisevalue;
/*     */   private String promisetype;
/*     */   private String promiseEtime;
/*     */   private String belongsystem;
/*     */   private String extend;
/*     */   private String createTime;
/*     */   private String syncStatus;
/*     */   private String tzsyncStatus;
/*     */   private String tzsyncMag;
/*     */   private String handerDeptname;
/*     */   private String handerDeptid;
/*     */   private String areacode;
/*     */   private String op;
/*     */   private String isManubrium;
/*     */   private String serviceDeptid;
/*     */   private String busMode;
/*     */   private String busModeDesc;
/*     */   private String busType;
/*     */   
/*     */   public PreAccept() {}
/*     */   
/*     */   public PreAccept(String projid, Long dataversion, String acceptMan, String acceptTime, String promisevalue, String promisetype, String promiseEtime, String belongsystem, String createTime, String syncStatus, String busType) {
/*  39 */     this.projid = projid;
/*  40 */     this.dataversion = dataversion;
/*  41 */     this.acceptMan = acceptMan;
/*  42 */     this.acceptTime = acceptTime;
/*  43 */     this.promisevalue = promisevalue;
/*  44 */     this.promisetype = promisetype;
/*  45 */     this.promiseEtime = promiseEtime;
/*  46 */     this.belongsystem = belongsystem;
/*  47 */     this.createTime = createTime;
/*  48 */     this.syncStatus = syncStatus;
/*  49 */     this.busType = busType;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public PreAccept(String projid, Long dataversion, String acceptMan, String acceptTime, String promisevalue, String promisetype, String promiseEtime, String belongsystem, String extend, String createTime, String syncStatus, String tzsyncStatus, String tzsyncMag, String handerDeptname, String handerDeptid, String areacode, String op, String isManubrium, String serviceDeptid, String busMode, String busModeDesc, String busType) {
/*  60 */     this.projid = projid;
/*  61 */     this.dataversion = dataversion;
/*  62 */     this.acceptMan = acceptMan;
/*  63 */     this.acceptTime = acceptTime;
/*  64 */     this.promisevalue = promisevalue;
/*  65 */     this.promisetype = promisetype;
/*  66 */     this.promiseEtime = promiseEtime;
/*  67 */     this.belongsystem = belongsystem;
/*  68 */     this.extend = extend;
/*  69 */     this.createTime = createTime;
/*  70 */     this.syncStatus = syncStatus;
/*  71 */     this.tzsyncStatus = tzsyncStatus;
/*  72 */     this.tzsyncMag = tzsyncMag;
/*  73 */     this.handerDeptname = handerDeptname;
/*  74 */     this.handerDeptid = handerDeptid;
/*  75 */     this.areacode = areacode;
/*  76 */     this.op = op;
/*  77 */     this.isManubrium = isManubrium;
/*  78 */     this.serviceDeptid = serviceDeptid;
/*  79 */     this.busMode = busMode;
/*  80 */     this.busModeDesc = busModeDesc;
/*  81 */     this.busType = busType;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public String getProjid() {
/*  87 */     return this.projid;
/*     */   }
/*     */   
/*     */   public void setProjid(String projid) {
/*  91 */     this.projid = projid;
/*     */   }
/*     */   
/*     */   public Long getDataversion() {
/*  95 */     return this.dataversion;
/*     */   }
/*     */   
/*     */   public void setDataversion(Long dataversion) {
/*  99 */     this.dataversion = dataversion;
/*     */   }
/*     */   
/*     */   public String getAcceptMan() {
/* 103 */     return this.acceptMan;
/*     */   }
/*     */   
/*     */   public void setAcceptMan(String acceptMan) {
/* 107 */     this.acceptMan = acceptMan;
/*     */   }
/*     */   
/*     */   public String getAcceptTime() {
/* 111 */     return this.acceptTime;
/*     */   }
/*     */   
/*     */   public void setAcceptTime(String acceptTime) {
/* 115 */     this.acceptTime = acceptTime;
/*     */   }
/*     */   
/*     */   public String getPromisevalue() {
/* 119 */     return this.promisevalue;
/*     */   }
/*     */   
/*     */   public void setPromisevalue(String promisevalue) {
/* 123 */     this.promisevalue = promisevalue;
/*     */   }
/*     */   
/*     */   public String getPromisetype() {
/* 127 */     return this.promisetype;
/*     */   }
/*     */   
/*     */   public void setPromisetype(String promisetype) {
/* 131 */     this.promisetype = promisetype;
/*     */   }
/*     */   
/*     */   public String getPromiseEtime() {
/* 135 */     return this.promiseEtime;
/*     */   }
/*     */   
/*     */   public void setPromiseEtime(String promiseEtime) {
/* 139 */     this.promiseEtime = promiseEtime;
/*     */   }
/*     */   
/*     */   public String getBelongsystem() {
/* 143 */     return this.belongsystem;
/*     */   }
/*     */   
/*     */   public void setBelongsystem(String belongsystem) {
/* 147 */     this.belongsystem = belongsystem;
/*     */   }
/*     */   
/*     */   public String getExtend() {
/* 151 */     return this.extend;
/*     */   }
/*     */   
/*     */   public void setExtend(String extend) {
/* 155 */     this.extend = extend;
/*     */   }
/*     */   
/*     */   public String getCreateTime() {
/* 159 */     return this.createTime;
/*     */   }
/*     */   
/*     */   public void setCreateTime(String createTime) {
/* 163 */     this.createTime = createTime;
/*     */   }
/*     */   
/*     */   public String getSyncStatus() {
/* 167 */     return this.syncStatus;
/*     */   }
/*     */   
/*     */   public void setSyncStatus(String syncStatus) {
/* 171 */     this.syncStatus = syncStatus;
/*     */   }
/*     */   
/*     */   public String getTzsyncStatus() {
/* 175 */     return this.tzsyncStatus;
/*     */   }
/*     */   
/*     */   public void setTzsyncStatus(String tzsyncStatus) {
/* 179 */     this.tzsyncStatus = tzsyncStatus;
/*     */   }
/*     */   
/*     */   public String getTzsyncMag() {
/* 183 */     return this.tzsyncMag;
/*     */   }
/*     */   
/*     */   public void setTzsyncMag(String tzsyncMag) {
/* 187 */     this.tzsyncMag = tzsyncMag;
/*     */   }
/*     */   
/*     */   public String getHanderDeptname() {
/* 191 */     return this.handerDeptname;
/*     */   }
/*     */   
/*     */   public void setHanderDeptname(String handerDeptname) {
/* 195 */     this.handerDeptname = handerDeptname;
/*     */   }
/*     */   
/*     */   public String getHanderDeptid() {
/* 199 */     return this.handerDeptid;
/*     */   }
/*     */   
/*     */   public void setHanderDeptid(String handerDeptid) {
/* 203 */     this.handerDeptid = handerDeptid;
/*     */   }
/*     */   
/*     */   public String getAreacode() {
/* 207 */     return this.areacode;
/*     */   }
/*     */   
/*     */   public void setAreacode(String areacode) {
/* 211 */     this.areacode = areacode;
/*     */   }
/*     */   
/*     */   public String getOp() {
/* 215 */     return this.op;
/*     */   }
/*     */   
/*     */   public void setOp(String op) {
/* 219 */     this.op = op;
/*     */   }
/*     */   
/*     */   public String getIsManubrium() {
/* 223 */     return this.isManubrium;
/*     */   }
/*     */   
/*     */   public void setIsManubrium(String isManubrium) {
/* 227 */     this.isManubrium = isManubrium;
/*     */   }
/*     */   
/*     */   public String getServiceDeptid() {
/* 231 */     return this.serviceDeptid;
/*     */   }
/*     */   
/*     */   public void setServiceDeptid(String serviceDeptid) {
/* 235 */     this.serviceDeptid = serviceDeptid;
/*     */   }
/*     */   
/*     */   public String getBusMode() {
/* 239 */     return this.busMode;
/*     */   }
/*     */   
/*     */   public void setBusMode(String busMode) {
/* 243 */     this.busMode = busMode;
/*     */   }
/*     */   
/*     */   public String getBusModeDesc() {
/* 247 */     return this.busModeDesc;
/*     */   }
/*     */   
/*     */   public void setBusModeDesc(String busModeDesc) {
/* 251 */     this.busModeDesc = busModeDesc;
/*     */   }
/*     */   
/*     */   public String getBusType() {
/* 255 */     return this.busType;
/*     */   }
/*     */   
/*     */   public void setBusType(String busType) {
/* 259 */     this.busType = busType;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\ygzwutil\entity\PreAccept.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
