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
/*     */ 
/*     */ 
/*     */ 
/*     */ public class PreTransact
/*     */   implements Serializable
/*     */ {
/*     */   private String projid;
/*     */   private Long dataversion;
/*     */   private String transactUser;
/*     */   private String transactTime;
/*     */   private String transactResult;
/*     */   private String transactDescribe;
/*     */   private String resultCode;
/*     */   private String remark;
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
/*     */   
/*     */   public PreTransact() {}
/*     */   
/*     */   public PreTransact(String projid, Long dataversion, String transactUser, String transactTime, String transactResult, String transactDescribe, String resultCode, String belongsystem, String createTime, String syncStatus) {
/*  42 */     this.projid = projid;
/*  43 */     this.dataversion = dataversion;
/*  44 */     this.transactUser = transactUser;
/*  45 */     this.transactTime = transactTime;
/*  46 */     this.transactResult = transactResult;
/*  47 */     this.transactDescribe = transactDescribe;
/*  48 */     this.resultCode = resultCode;
/*  49 */     this.belongsystem = belongsystem;
/*  50 */     this.createTime = createTime;
/*  51 */     this.syncStatus = syncStatus;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public PreTransact(String projid, Long dataversion, String transactUser, String transactTime, String transactResult, String transactDescribe, String resultCode, String remark, String belongsystem, String extend, String createTime, String syncStatus, String tzsyncStatus, String tzsyncMag, String handerDeptname, String handerDeptid, String areacode, String op) {
/*  62 */     this.projid = projid;
/*  63 */     this.dataversion = dataversion;
/*  64 */     this.transactUser = transactUser;
/*  65 */     this.transactTime = transactTime;
/*  66 */     this.transactResult = transactResult;
/*  67 */     this.transactDescribe = transactDescribe;
/*  68 */     this.resultCode = resultCode;
/*  69 */     this.remark = remark;
/*  70 */     this.belongsystem = belongsystem;
/*  71 */     this.extend = extend;
/*  72 */     this.createTime = createTime;
/*  73 */     this.syncStatus = syncStatus;
/*  74 */     this.tzsyncStatus = tzsyncStatus;
/*  75 */     this.tzsyncMag = tzsyncMag;
/*  76 */     this.handerDeptname = handerDeptname;
/*  77 */     this.handerDeptid = handerDeptid;
/*  78 */     this.areacode = areacode;
/*  79 */     this.op = op;
/*     */   }
/*     */   
/*     */   public String getProjid() {
/*  83 */     return this.projid;
/*     */   }
/*     */   
/*     */   public void setProjid(String projid) {
/*  87 */     this.projid = projid;
/*     */   }
/*     */   
/*     */   public Long getDataversion() {
/*  91 */     return this.dataversion;
/*     */   }
/*     */   
/*     */   public void setDataversion(Long dataversion) {
/*  95 */     this.dataversion = dataversion;
/*     */   }
/*     */   
/*     */   public String getTransactUser() {
/*  99 */     return this.transactUser;
/*     */   }
/*     */   
/*     */   public void setTransactUser(String transactUser) {
/* 103 */     this.transactUser = transactUser;
/*     */   }
/*     */   
/*     */   public String getTransactTime() {
/* 107 */     return this.transactTime;
/*     */   }
/*     */   
/*     */   public void setTransactTime(String transactTime) {
/* 111 */     this.transactTime = transactTime;
/*     */   }
/*     */   
/*     */   public String getTransactResult() {
/* 115 */     return this.transactResult;
/*     */   }
/*     */   
/*     */   public void setTransactResult(String transactResult) {
/* 119 */     this.transactResult = transactResult;
/*     */   }
/*     */   
/*     */   public String getTransactDescribe() {
/* 123 */     return this.transactDescribe;
/*     */   }
/*     */   
/*     */   public void setTransactDescribe(String transactDescribe) {
/* 127 */     this.transactDescribe = transactDescribe;
/*     */   }
/*     */   
/*     */   public String getResultCode() {
/* 131 */     return this.resultCode;
/*     */   }
/*     */   
/*     */   public void setResultCode(String resultCode) {
/* 135 */     this.resultCode = resultCode;
/*     */   }
/*     */   
/*     */   public String getRemark() {
/* 139 */     return this.remark;
/*     */   }
/*     */   
/*     */   public void setRemark(String remark) {
/* 143 */     this.remark = remark;
/*     */   }
/*     */   
/*     */   public String getBelongsystem() {
/* 147 */     return this.belongsystem;
/*     */   }
/*     */   
/*     */   public void setBelongsystem(String belongsystem) {
/* 151 */     this.belongsystem = belongsystem;
/*     */   }
/*     */   
/*     */   public String getExtend() {
/* 155 */     return this.extend;
/*     */   }
/*     */   
/*     */   public void setExtend(String extend) {
/* 159 */     this.extend = extend;
/*     */   }
/*     */   
/*     */   public String getCreateTime() {
/* 163 */     return this.createTime;
/*     */   }
/*     */   
/*     */   public void setCreateTime(String createTime) {
/* 167 */     this.createTime = createTime;
/*     */   }
/*     */   
/*     */   public String getSyncStatus() {
/* 171 */     return this.syncStatus;
/*     */   }
/*     */   
/*     */   public void setSyncStatus(String syncStatus) {
/* 175 */     this.syncStatus = syncStatus;
/*     */   }
/*     */   
/*     */   public String getTzsyncStatus() {
/* 179 */     return this.tzsyncStatus;
/*     */   }
/*     */   
/*     */   public void setTzsyncStatus(String tzsyncStatus) {
/* 183 */     this.tzsyncStatus = tzsyncStatus;
/*     */   }
/*     */   
/*     */   public String getTzsyncMag() {
/* 187 */     return this.tzsyncMag;
/*     */   }
/*     */   
/*     */   public void setTzsyncMag(String tzsyncMag) {
/* 191 */     this.tzsyncMag = tzsyncMag;
/*     */   }
/*     */   
/*     */   public String getHanderDeptname() {
/* 195 */     return this.handerDeptname;
/*     */   }
/*     */   
/*     */   public void setHanderDeptname(String handerDeptname) {
/* 199 */     this.handerDeptname = handerDeptname;
/*     */   }
/*     */   
/*     */   public String getHanderDeptid() {
/* 203 */     return this.handerDeptid;
/*     */   }
/*     */   
/*     */   public void setHanderDeptid(String handerDeptid) {
/* 207 */     this.handerDeptid = handerDeptid;
/*     */   }
/*     */   
/*     */   public String getAreacode() {
/* 211 */     return this.areacode;
/*     */   }
/*     */   
/*     */   public void setAreacode(String areacode) {
/* 215 */     this.areacode = areacode;
/*     */   }
/*     */   
/*     */   public String getOp() {
/* 219 */     return this.op;
/*     */   }
/*     */   
/*     */   public void setOp(String op) {
/* 223 */     this.op = op;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\ygzwutil\entity\PreTransact.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
