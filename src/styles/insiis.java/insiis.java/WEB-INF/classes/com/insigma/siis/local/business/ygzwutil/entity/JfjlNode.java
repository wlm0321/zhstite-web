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
/*     */ public class JfjlNode
/*     */   implements Serializable
/*     */ {
/*     */   private String unid;
/*     */   private String projid;
/*     */   private String action;
/*     */   private String nodeName;
/*     */   private String name;
/*     */   private String sprbm;
/*     */   private String opinion;
/*     */   private String startTime;
/*     */   private String endTime;
/*     */   private String remark;
/*     */   private String belongsystem;
/*     */   private String extend;
/*     */   private String createTime;
/*     */   private String syncStatus;
/*     */   private String syncResult;
/*     */   private Long dataversion;
/*     */   
/*     */   public JfjlNode() {}
/*     */   
/*     */   public JfjlNode(String sprbm, String remark, String extend, String syncResult) {
/*  40 */     this.sprbm = sprbm;
/*  41 */     this.remark = remark;
/*  42 */     this.extend = extend;
/*  43 */     this.syncResult = syncResult;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public JfjlNode(String unid, String projid, String action, String nodeName, String name, String sprbm, String opinion, String startTime, String endTime, String remark, String belongsystem, String extend, String createTime, String syncStatus, String syncResult, Long dataversion) {
/*  52 */     this.unid = unid;
/*  53 */     this.projid = projid;
/*  54 */     this.action = action;
/*  55 */     this.nodeName = nodeName;
/*  56 */     this.name = name;
/*  57 */     this.sprbm = sprbm;
/*  58 */     this.opinion = opinion;
/*  59 */     this.startTime = startTime;
/*  60 */     this.endTime = endTime;
/*  61 */     this.remark = remark;
/*  62 */     this.belongsystem = belongsystem;
/*  63 */     this.extend = extend;
/*  64 */     this.createTime = createTime;
/*  65 */     this.syncStatus = syncStatus;
/*  66 */     this.syncResult = syncResult;
/*  67 */     this.dataversion = dataversion;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public String getUnid() {
/*  73 */     return this.unid;
/*     */   }
/*     */   
/*     */   public void setUnid(String unid) {
/*  77 */     this.unid = unid;
/*     */   }
/*     */   
/*     */   public String getProjid() {
/*  81 */     return this.projid;
/*     */   }
/*     */   
/*     */   public void setProjid(String projid) {
/*  85 */     this.projid = projid;
/*     */   }
/*     */   
/*     */   public String getAction() {
/*  89 */     return this.action;
/*     */   }
/*     */   
/*     */   public void setAction(String action) {
/*  93 */     this.action = action;
/*     */   }
/*     */   
/*     */   public String getNodeName() {
/*  97 */     return this.nodeName;
/*     */   }
/*     */   
/*     */   public void setNodeName(String nodeName) {
/* 101 */     this.nodeName = nodeName;
/*     */   }
/*     */   
/*     */   public String getName() {
/* 105 */     return this.name;
/*     */   }
/*     */   
/*     */   public void setName(String name) {
/* 109 */     this.name = name;
/*     */   }
/*     */   
/*     */   public String getSprbm() {
/* 113 */     return this.sprbm;
/*     */   }
/*     */   
/*     */   public void setSprbm(String sprbm) {
/* 117 */     this.sprbm = sprbm;
/*     */   }
/*     */   
/*     */   public String getOpinion() {
/* 121 */     return this.opinion;
/*     */   }
/*     */   
/*     */   public void setOpinion(String opinion) {
/* 125 */     this.opinion = opinion;
/*     */   }
/*     */   
/*     */   public String getStartTime() {
/* 129 */     return this.startTime;
/*     */   }
/*     */   
/*     */   public void setStartTime(String startTime) {
/* 133 */     this.startTime = startTime;
/*     */   }
/*     */   
/*     */   public String getEndTime() {
/* 137 */     return this.endTime;
/*     */   }
/*     */   
/*     */   public void setEndTime(String endTime) {
/* 141 */     this.endTime = endTime;
/*     */   }
/*     */   
/*     */   public String getRemark() {
/* 145 */     return this.remark;
/*     */   }
/*     */   
/*     */   public void setRemark(String remark) {
/* 149 */     this.remark = remark;
/*     */   }
/*     */   
/*     */   public String getBelongsystem() {
/* 153 */     return this.belongsystem;
/*     */   }
/*     */   
/*     */   public void setBelongsystem(String belongsystem) {
/* 157 */     this.belongsystem = belongsystem;
/*     */   }
/*     */   
/*     */   public String getExtend() {
/* 161 */     return this.extend;
/*     */   }
/*     */   
/*     */   public void setExtend(String extend) {
/* 165 */     this.extend = extend;
/*     */   }
/*     */   
/*     */   public String getCreateTime() {
/* 169 */     return this.createTime;
/*     */   }
/*     */   
/*     */   public void setCreateTime(String createTime) {
/* 173 */     this.createTime = createTime;
/*     */   }
/*     */   
/*     */   public String getSyncStatus() {
/* 177 */     return this.syncStatus;
/*     */   }
/*     */   
/*     */   public void setSyncStatus(String syncStatus) {
/* 181 */     this.syncStatus = syncStatus;
/*     */   }
/*     */   
/*     */   public String getSyncResult() {
/* 185 */     return this.syncResult;
/*     */   }
/*     */   
/*     */   public void setSyncResult(String syncResult) {
/* 189 */     this.syncResult = syncResult;
/*     */   }
/*     */   
/*     */   public Long getDataversion() {
/* 193 */     return this.dataversion;
/*     */   }
/*     */   
/*     */   public void setDataversion(Long dataversion) {
/* 197 */     this.dataversion = dataversion;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\ygzwutil\entity\JfjlNode.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
