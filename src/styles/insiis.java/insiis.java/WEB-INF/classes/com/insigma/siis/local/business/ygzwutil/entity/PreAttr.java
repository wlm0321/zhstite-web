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
/*     */ public class PreAttr
/*     */   implements Serializable
/*     */ {
/*     */   private String unid;
/*     */   private Long dataversion;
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
/*     */   private String entity;
/*     */   private String filename;
/*     */   private String createTime;
/*     */   private String syncStatus;
/*     */   private String tzsyncStatus;
/*     */   private String tzsyncMag;
/*     */   private String areacode;
/*     */   private String op;
/*     */   
/*     */   public PreAttr() {}
/*     */   
/*     */   public PreAttr(String unid, Long dataversion, String projid, String attrname, String attrid, String taketype, String istake, String taketime, String belongsystem, String createTime, String syncStatus) {
/*  43 */     this.unid = unid;
/*  44 */     this.dataversion = dataversion;
/*  45 */     this.projid = projid;
/*  46 */     this.attrname = attrname;
/*  47 */     this.attrid = attrid;
/*  48 */     this.taketype = taketype;
/*  49 */     this.istake = istake;
/*  50 */     this.taketime = taketime;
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
/*     */   public PreAttr(String unid, Long dataversion, String projid, String attrname, String attrid, String sortid, String taketype, String istake, String amount, String taketime, String memo, String belongsystem, String extend, String entity, String filename, String createTime, String syncStatus, String tzsyncStatus, String tzsyncMag, String areacode, String op) {
/*  63 */     this.unid = unid;
/*  64 */     this.dataversion = dataversion;
/*  65 */     this.projid = projid;
/*  66 */     this.attrname = attrname;
/*  67 */     this.attrid = attrid;
/*  68 */     this.sortid = sortid;
/*  69 */     this.taketype = taketype;
/*  70 */     this.istake = istake;
/*  71 */     this.amount = amount;
/*  72 */     this.taketime = taketime;
/*  73 */     this.memo = memo;
/*  74 */     this.belongsystem = belongsystem;
/*  75 */     this.extend = extend;
/*  76 */     this.entity = entity;
/*  77 */     this.filename = filename;
/*  78 */     this.createTime = createTime;
/*  79 */     this.syncStatus = syncStatus;
/*  80 */     this.tzsyncStatus = tzsyncStatus;
/*  81 */     this.tzsyncMag = tzsyncMag;
/*  82 */     this.areacode = areacode;
/*  83 */     this.op = op;
/*     */   }
/*     */   
/*     */   public String getUnid() {
/*  87 */     return this.unid;
/*     */   }
/*     */   
/*     */   public void setUnid(String unid) {
/*  91 */     this.unid = unid;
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
/*     */   public String getProjid() {
/* 103 */     return this.projid;
/*     */   }
/*     */   
/*     */   public void setProjid(String projid) {
/* 107 */     this.projid = projid;
/*     */   }
/*     */   
/*     */   public String getAttrname() {
/* 111 */     return this.attrname;
/*     */   }
/*     */   
/*     */   public void setAttrname(String attrname) {
/* 115 */     this.attrname = attrname;
/*     */   }
/*     */   
/*     */   public String getAttrid() {
/* 119 */     return this.attrid;
/*     */   }
/*     */   
/*     */   public void setAttrid(String attrid) {
/* 123 */     this.attrid = attrid;
/*     */   }
/*     */   
/*     */   public String getSortid() {
/* 127 */     return this.sortid;
/*     */   }
/*     */   
/*     */   public void setSortid(String sortid) {
/* 131 */     this.sortid = sortid;
/*     */   }
/*     */   
/*     */   public String getTaketype() {
/* 135 */     return this.taketype;
/*     */   }
/*     */   
/*     */   public void setTaketype(String taketype) {
/* 139 */     this.taketype = taketype;
/*     */   }
/*     */   
/*     */   public String getIstake() {
/* 143 */     return this.istake;
/*     */   }
/*     */   
/*     */   public void setIstake(String istake) {
/* 147 */     this.istake = istake;
/*     */   }
/*     */   
/*     */   public String getAmount() {
/* 151 */     return this.amount;
/*     */   }
/*     */   
/*     */   public void setAmount(String amount) {
/* 155 */     this.amount = amount;
/*     */   }
/*     */   
/*     */   public String getTaketime() {
/* 159 */     return this.taketime;
/*     */   }
/*     */   
/*     */   public void setTaketime(String taketime) {
/* 163 */     this.taketime = taketime;
/*     */   }
/*     */   
/*     */   public String getMemo() {
/* 167 */     return this.memo;
/*     */   }
/*     */   
/*     */   public void setMemo(String memo) {
/* 171 */     this.memo = memo;
/*     */   }
/*     */   
/*     */   public String getBelongsystem() {
/* 175 */     return this.belongsystem;
/*     */   }
/*     */   
/*     */   public void setBelongsystem(String belongsystem) {
/* 179 */     this.belongsystem = belongsystem;
/*     */   }
/*     */   
/*     */   public String getExtend() {
/* 183 */     return this.extend;
/*     */   }
/*     */   
/*     */   public void setExtend(String extend) {
/* 187 */     this.extend = extend;
/*     */   }
/*     */   
/*     */   public String getEntity() {
/* 191 */     return this.entity;
/*     */   }
/*     */   
/*     */   public void setEntity(String entity) {
/* 195 */     this.entity = entity;
/*     */   }
/*     */   
/*     */   public String getFilename() {
/* 199 */     return this.filename;
/*     */   }
/*     */   
/*     */   public void setFilename(String filename) {
/* 203 */     this.filename = filename;
/*     */   }
/*     */   
/*     */   public String getCreateTime() {
/* 207 */     return this.createTime;
/*     */   }
/*     */   
/*     */   public void setCreateTime(String createTime) {
/* 211 */     this.createTime = createTime;
/*     */   }
/*     */   
/*     */   public String getSyncStatus() {
/* 215 */     return this.syncStatus;
/*     */   }
/*     */   
/*     */   public void setSyncStatus(String syncStatus) {
/* 219 */     this.syncStatus = syncStatus;
/*     */   }
/*     */   
/*     */   public String getTzsyncStatus() {
/* 223 */     return this.tzsyncStatus;
/*     */   }
/*     */   
/*     */   public void setTzsyncStatus(String tzsyncStatus) {
/* 227 */     this.tzsyncStatus = tzsyncStatus;
/*     */   }
/*     */   
/*     */   public String getTzsyncMag() {
/* 231 */     return this.tzsyncMag;
/*     */   }
/*     */   
/*     */   public void setTzsyncMag(String tzsyncMag) {
/* 235 */     this.tzsyncMag = tzsyncMag;
/*     */   }
/*     */   
/*     */   public String getAreacode() {
/* 239 */     return this.areacode;
/*     */   }
/*     */   
/*     */   public void setAreacode(String areacode) {
/* 243 */     this.areacode = areacode;
/*     */   }
/*     */   
/*     */   public String getOp() {
/* 247 */     return this.op;
/*     */   }
/*     */   
/*     */   public void setOp(String op) {
/* 251 */     this.op = op;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\ygzwutil\entity\PreAttr.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
