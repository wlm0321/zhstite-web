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
/*     */ public class JfjlAttr
/*     */   implements Serializable
/*     */ {
/*     */   private String unid;
/*     */   private String projid;
/*     */   private String attrname;
/*     */   private String attrid;
/*     */   private String sortid;
/*     */   private String taketype;
/*     */   private String istake;
/*     */   private String amount;
/*     */   private String taketime;
/*     */   private String memo;
/*     */   private String belongsystem;
/*     */   private String extend;
/*     */   private String createTime;
/*     */   private String entity;
/*     */   private String filename;
/*     */   private String syncStatus;
/*     */   private String syncResult;
/*     */   private Long dataversion;
/*     */   
/*     */   public JfjlAttr() {}
/*     */   
/*     */   public JfjlAttr(String sortid, String amount, String memo, String extend, String entity, String filename, String syncResult) {
/*  42 */     this.sortid = sortid;
/*  43 */     this.amount = amount;
/*  44 */     this.memo = memo;
/*  45 */     this.extend = extend;
/*  46 */     this.entity = entity;
/*  47 */     this.filename = filename;
/*  48 */     this.syncResult = syncResult;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public JfjlAttr(String unid, String projid, String attrname, String attrid, String sortid, String taketype, String istake, String amount, String taketime, String memo, String belongsystem, String extend, String createTime, String entity, String filename, String syncStatus, String syncResult, Long dataversion) {
/*  57 */     this.unid = unid;
/*  58 */     this.projid = projid;
/*  59 */     this.attrname = attrname;
/*  60 */     this.attrid = attrid;
/*  61 */     this.sortid = sortid;
/*  62 */     this.taketype = taketype;
/*  63 */     this.istake = istake;
/*  64 */     this.amount = amount;
/*  65 */     this.taketime = taketime;
/*  66 */     this.memo = memo;
/*  67 */     this.belongsystem = belongsystem;
/*  68 */     this.extend = extend;
/*  69 */     this.createTime = createTime;
/*  70 */     this.entity = entity;
/*  71 */     this.filename = filename;
/*  72 */     this.syncStatus = syncStatus;
/*  73 */     this.syncResult = syncResult;
/*  74 */     this.dataversion = dataversion;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public String getUnid() {
/*  80 */     return this.unid;
/*     */   }
/*     */   
/*     */   public void setUnid(String unid) {
/*  84 */     this.unid = unid;
/*     */   }
/*     */   
/*     */   public String getProjid() {
/*  88 */     return this.projid;
/*     */   }
/*     */   
/*     */   public void setProjid(String projid) {
/*  92 */     this.projid = projid;
/*     */   }
/*     */   
/*     */   public String getAttrname() {
/*  96 */     return this.attrname;
/*     */   }
/*     */   
/*     */   public void setAttrname(String attrname) {
/* 100 */     this.attrname = attrname;
/*     */   }
/*     */   
/*     */   public String getAttrid() {
/* 104 */     return this.attrid;
/*     */   }
/*     */   
/*     */   public void setAttrid(String attrid) {
/* 108 */     this.attrid = attrid;
/*     */   }
/*     */   
/*     */   public String getSortid() {
/* 112 */     return this.sortid;
/*     */   }
/*     */   
/*     */   public void setSortid(String sortid) {
/* 116 */     this.sortid = sortid;
/*     */   }
/*     */   
/*     */   public String getTaketype() {
/* 120 */     return this.taketype;
/*     */   }
/*     */   
/*     */   public void setTaketype(String taketype) {
/* 124 */     this.taketype = taketype;
/*     */   }
/*     */   
/*     */   public String getIstake() {
/* 128 */     return this.istake;
/*     */   }
/*     */   
/*     */   public void setIstake(String istake) {
/* 132 */     this.istake = istake;
/*     */   }
/*     */   
/*     */   public String getAmount() {
/* 136 */     return this.amount;
/*     */   }
/*     */   
/*     */   public void setAmount(String amount) {
/* 140 */     this.amount = amount;
/*     */   }
/*     */   
/*     */   public String getTaketime() {
/* 144 */     return this.taketime;
/*     */   }
/*     */   
/*     */   public void setTaketime(String taketime) {
/* 148 */     this.taketime = taketime;
/*     */   }
/*     */   
/*     */   public String getMemo() {
/* 152 */     return this.memo;
/*     */   }
/*     */   
/*     */   public void setMemo(String memo) {
/* 156 */     this.memo = memo;
/*     */   }
/*     */   
/*     */   public String getBelongsystem() {
/* 160 */     return this.belongsystem;
/*     */   }
/*     */   
/*     */   public void setBelongsystem(String belongsystem) {
/* 164 */     this.belongsystem = belongsystem;
/*     */   }
/*     */   
/*     */   public String getExtend() {
/* 168 */     return this.extend;
/*     */   }
/*     */   
/*     */   public void setExtend(String extend) {
/* 172 */     this.extend = extend;
/*     */   }
/*     */   
/*     */   public String getCreateTime() {
/* 176 */     return this.createTime;
/*     */   }
/*     */   
/*     */   public void setCreateTime(String createTime) {
/* 180 */     this.createTime = createTime;
/*     */   }
/*     */   
/*     */   public String getEntity() {
/* 184 */     return this.entity;
/*     */   }
/*     */   
/*     */   public void setEntity(String entity) {
/* 188 */     this.entity = entity;
/*     */   }
/*     */   
/*     */   public String getFilename() {
/* 192 */     return this.filename;
/*     */   }
/*     */   
/*     */   public void setFilename(String filename) {
/* 196 */     this.filename = filename;
/*     */   }
/*     */   
/*     */   public String getSyncStatus() {
/* 200 */     return this.syncStatus;
/*     */   }
/*     */   
/*     */   public void setSyncStatus(String syncStatus) {
/* 204 */     this.syncStatus = syncStatus;
/*     */   }
/*     */   
/*     */   public String getSyncResult() {
/* 208 */     return this.syncResult;
/*     */   }
/*     */   
/*     */   public void setSyncResult(String syncResult) {
/* 212 */     this.syncResult = syncResult;
/*     */   }
/*     */   
/*     */   public Long getDataversion() {
/* 216 */     return this.dataversion;
/*     */   }
/*     */   
/*     */   public void setDataversion(Long dataversion) {
/* 220 */     this.dataversion = dataversion;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\ygzwutil\entity\JfjlAttr.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
