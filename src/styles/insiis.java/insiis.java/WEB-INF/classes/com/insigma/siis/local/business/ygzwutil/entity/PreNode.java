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
/*     */ public class PreNode
/*     */   implements Serializable
/*     */ {
/*     */   private String unid;
/*     */   private Long dataversion;
/*     */   private String projid;
/*     */   private String action;
/*     */   private String nodeName;
/*     */   private String name;
/*     */   private String opinion;
/*     */   private String startTime;
/*     */   private String endTime;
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
/*     */   public PreNode() {}
/*     */   
/*     */   public PreNode(String unid, Long dataversion, String projid, String action, String nodeName, String name, String opinion, String startTime, String endTime, String belongsystem, String createTime, String syncStatus) {
/*  42 */     this.unid = unid;
/*  43 */     this.dataversion = dataversion;
/*  44 */     this.projid = projid;
/*  45 */     this.action = action;
/*  46 */     this.nodeName = nodeName;
/*  47 */     this.name = name;
/*  48 */     this.opinion = opinion;
/*  49 */     this.startTime = startTime;
/*  50 */     this.endTime = endTime;
/*  51 */     this.belongsystem = belongsystem;
/*  52 */     this.createTime = createTime;
/*  53 */     this.syncStatus = syncStatus;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public PreNode(String unid, Long dataversion, String projid, String action, String nodeName, String name, String opinion, String startTime, String endTime, String remark, String belongsystem, String extend, String createTime, String syncStatus, String tzsyncStatus, String tzsyncMag, String handerDeptname, String handerDeptid, String areacode, String op) {
/*  63 */     this.unid = unid;
/*  64 */     this.dataversion = dataversion;
/*  65 */     this.projid = projid;
/*  66 */     this.action = action;
/*  67 */     this.nodeName = nodeName;
/*  68 */     this.name = name;
/*  69 */     this.opinion = opinion;
/*  70 */     this.startTime = startTime;
/*  71 */     this.endTime = endTime;
/*  72 */     this.remark = remark;
/*  73 */     this.belongsystem = belongsystem;
/*  74 */     this.extend = extend;
/*  75 */     this.createTime = createTime;
/*  76 */     this.syncStatus = syncStatus;
/*  77 */     this.tzsyncStatus = tzsyncStatus;
/*  78 */     this.tzsyncMag = tzsyncMag;
/*  79 */     this.handerDeptname = handerDeptname;
/*  80 */     this.handerDeptid = handerDeptid;
/*  81 */     this.areacode = areacode;
/*  82 */     this.op = op;
/*     */   }
/*     */   
/*     */   public String getUnid() {
/*  86 */     return this.unid;
/*     */   }
/*     */   
/*     */   public void setUnid(String unid) {
/*  90 */     this.unid = unid;
/*     */   }
/*     */   
/*     */   public Long getDataversion() {
/*  94 */     return this.dataversion;
/*     */   }
/*     */   
/*     */   public void setDataversion(Long dataversion) {
/*  98 */     this.dataversion = dataversion;
/*     */   }
/*     */   
/*     */   public String getProjid() {
/* 102 */     return this.projid;
/*     */   }
/*     */   
/*     */   public void setProjid(String projid) {
/* 106 */     this.projid = projid;
/*     */   }
/*     */   
/*     */   public String getAction() {
/* 110 */     return this.action;
/*     */   }
/*     */   
/*     */   public void setAction(String action) {
/* 114 */     this.action = action;
/*     */   }
/*     */   
/*     */   public String getNodeName() {
/* 118 */     return this.nodeName;
/*     */   }
/*     */   
/*     */   public void setNodeName(String nodeName) {
/* 122 */     this.nodeName = nodeName;
/*     */   }
/*     */   
/*     */   public String getName() {
/* 126 */     return this.name;
/*     */   }
/*     */   
/*     */   public void setName(String name) {
/* 130 */     this.name = name;
/*     */   }
/*     */   
/*     */   public String getOpinion() {
/* 134 */     return this.opinion;
/*     */   }
/*     */   
/*     */   public void setOpinion(String opinion) {
/* 138 */     this.opinion = opinion;
/*     */   }
/*     */   
/*     */   public String getStartTime() {
/* 142 */     return this.startTime;
/*     */   }
/*     */   
/*     */   public void setStartTime(String startTime) {
/* 146 */     this.startTime = startTime;
/*     */   }
/*     */   
/*     */   public String getEndTime() {
/* 150 */     return this.endTime;
/*     */   }
/*     */   
/*     */   public void setEndTime(String endTime) {
/* 154 */     this.endTime = endTime;
/*     */   }
/*     */   
/*     */   public String getRemark() {
/* 158 */     return this.remark;
/*     */   }
/*     */   
/*     */   public void setRemark(String remark) {
/* 162 */     this.remark = remark;
/*     */   }
/*     */   
/*     */   public String getBelongsystem() {
/* 166 */     return this.belongsystem;
/*     */   }
/*     */   
/*     */   public void setBelongsystem(String belongsystem) {
/* 170 */     this.belongsystem = belongsystem;
/*     */   }
/*     */   
/*     */   public String getExtend() {
/* 174 */     return this.extend;
/*     */   }
/*     */   
/*     */   public void setExtend(String extend) {
/* 178 */     this.extend = extend;
/*     */   }
/*     */   
/*     */   public String getCreateTime() {
/* 182 */     return this.createTime;
/*     */   }
/*     */   
/*     */   public void setCreateTime(String createTime) {
/* 186 */     this.createTime = createTime;
/*     */   }
/*     */   
/*     */   public String getSyncStatus() {
/* 190 */     return this.syncStatus;
/*     */   }
/*     */   
/*     */   public void setSyncStatus(String syncStatus) {
/* 194 */     this.syncStatus = syncStatus;
/*     */   }
/*     */   
/*     */   public String getTzsyncStatus() {
/* 198 */     return this.tzsyncStatus;
/*     */   }
/*     */   
/*     */   public void setTzsyncStatus(String tzsyncStatus) {
/* 202 */     this.tzsyncStatus = tzsyncStatus;
/*     */   }
/*     */   
/*     */   public String getTzsyncMag() {
/* 206 */     return this.tzsyncMag;
/*     */   }
/*     */   
/*     */   public void setTzsyncMag(String tzsyncMag) {
/* 210 */     this.tzsyncMag = tzsyncMag;
/*     */   }
/*     */   
/*     */   public String getHanderDeptname() {
/* 214 */     return this.handerDeptname;
/*     */   }
/*     */   
/*     */   public void setHanderDeptname(String handerDeptname) {
/* 218 */     this.handerDeptname = handerDeptname;
/*     */   }
/*     */   
/*     */   public String getHanderDeptid() {
/* 222 */     return this.handerDeptid;
/*     */   }
/*     */   
/*     */   public void setHanderDeptid(String handerDeptid) {
/* 226 */     this.handerDeptid = handerDeptid;
/*     */   }
/*     */   
/*     */   public String getAreacode() {
/* 230 */     return this.areacode;
/*     */   }
/*     */   
/*     */   public void setAreacode(String areacode) {
/* 234 */     this.areacode = areacode;
/*     */   }
/*     */   
/*     */   public String getOp() {
/* 238 */     return this.op;
/*     */   }
/*     */   
/*     */   public void setOp(String op) {
/* 242 */     this.op = op;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\ygzwutil\entity\PreNode.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
