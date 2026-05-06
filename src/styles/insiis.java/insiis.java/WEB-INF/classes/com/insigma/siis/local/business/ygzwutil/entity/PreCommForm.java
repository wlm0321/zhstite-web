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
/*     */ public class PreCommForm
/*     */   implements Serializable
/*     */ {
/*     */   private String unid;
/*     */   private Long dataversion;
/*     */   private String projid;
/*     */   private String formName;
/*     */   private String formUnid;
/*     */   private Long formSort;
/*     */   private String useUnid;
/*     */   private String useType;
/*     */   private String itemValues;
/*     */   private String remark;
/*     */   private String belongsystem;
/*     */   private String areacode;
/*     */   private String extend;
/*     */   private String createTime;
/*     */   private String syncStatus;
/*     */   private String tzsyncStatus;
/*     */   private String tzsyncMag;
/*     */   
/*     */   public PreCommForm() {}
/*     */   
/*     */   public PreCommForm(String unid, Long dataversion, String projid, String formName, Long formSort, String useUnid, String useType, String itemValues, String belongsystem, String createTime, String syncStatus) {
/*  40 */     this.unid = unid;
/*  41 */     this.dataversion = dataversion;
/*  42 */     this.projid = projid;
/*  43 */     this.formName = formName;
/*  44 */     this.formSort = formSort;
/*  45 */     this.useUnid = useUnid;
/*  46 */     this.useType = useType;
/*  47 */     this.itemValues = itemValues;
/*  48 */     this.belongsystem = belongsystem;
/*  49 */     this.createTime = createTime;
/*  50 */     this.syncStatus = syncStatus;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public PreCommForm(String unid, Long dataversion, String projid, String formName, String formUnid, Long formSort, String useUnid, String useType, String itemValues, String remark, String belongsystem, String areacode, String extend, String createTime, String syncStatus, String tzsyncStatus, String tzsyncMag) {
/*  59 */     this.unid = unid;
/*  60 */     this.dataversion = dataversion;
/*  61 */     this.projid = projid;
/*  62 */     this.formName = formName;
/*  63 */     this.formUnid = formUnid;
/*  64 */     this.formSort = formSort;
/*  65 */     this.useUnid = useUnid;
/*  66 */     this.useType = useType;
/*  67 */     this.itemValues = itemValues;
/*  68 */     this.remark = remark;
/*  69 */     this.belongsystem = belongsystem;
/*  70 */     this.areacode = areacode;
/*  71 */     this.extend = extend;
/*  72 */     this.createTime = createTime;
/*  73 */     this.syncStatus = syncStatus;
/*  74 */     this.tzsyncStatus = tzsyncStatus;
/*  75 */     this.tzsyncMag = tzsyncMag;
/*     */   }
/*     */   
/*     */   public String getUnid() {
/*  79 */     return this.unid;
/*     */   }
/*     */   
/*     */   public void setUnid(String unid) {
/*  83 */     this.unid = unid;
/*     */   }
/*     */   
/*     */   public Long getDataversion() {
/*  87 */     return this.dataversion;
/*     */   }
/*     */   
/*     */   public void setDataversion(Long dataversion) {
/*  91 */     this.dataversion = dataversion;
/*     */   }
/*     */   
/*     */   public String getProjid() {
/*  95 */     return this.projid;
/*     */   }
/*     */   
/*     */   public void setProjid(String projid) {
/*  99 */     this.projid = projid;
/*     */   }
/*     */   
/*     */   public String getFormName() {
/* 103 */     return this.formName;
/*     */   }
/*     */   
/*     */   public void setFormName(String formName) {
/* 107 */     this.formName = formName;
/*     */   }
/*     */   
/*     */   public String getFormUnid() {
/* 111 */     return this.formUnid;
/*     */   }
/*     */   
/*     */   public void setFormUnid(String formUnid) {
/* 115 */     this.formUnid = formUnid;
/*     */   }
/*     */   
/*     */   public Long getFormSort() {
/* 119 */     return this.formSort;
/*     */   }
/*     */   
/*     */   public void setFormSort(Long formSort) {
/* 123 */     this.formSort = formSort;
/*     */   }
/*     */   
/*     */   public String getUseUnid() {
/* 127 */     return this.useUnid;
/*     */   }
/*     */   
/*     */   public void setUseUnid(String useUnid) {
/* 131 */     this.useUnid = useUnid;
/*     */   }
/*     */   
/*     */   public String getUseType() {
/* 135 */     return this.useType;
/*     */   }
/*     */   
/*     */   public void setUseType(String useType) {
/* 139 */     this.useType = useType;
/*     */   }
/*     */   
/*     */   public String getItemValues() {
/* 143 */     return this.itemValues;
/*     */   }
/*     */   
/*     */   public void setItemValues(String itemValues) {
/* 147 */     this.itemValues = itemValues;
/*     */   }
/*     */   
/*     */   public String getRemark() {
/* 151 */     return this.remark;
/*     */   }
/*     */   
/*     */   public void setRemark(String remark) {
/* 155 */     this.remark = remark;
/*     */   }
/*     */   
/*     */   public String getBelongsystem() {
/* 159 */     return this.belongsystem;
/*     */   }
/*     */   
/*     */   public void setBelongsystem(String belongsystem) {
/* 163 */     this.belongsystem = belongsystem;
/*     */   }
/*     */   
/*     */   public String getAreacode() {
/* 167 */     return this.areacode;
/*     */   }
/*     */   
/*     */   public void setAreacode(String areacode) {
/* 171 */     this.areacode = areacode;
/*     */   }
/*     */   
/*     */   public String getExtend() {
/* 175 */     return this.extend;
/*     */   }
/*     */   
/*     */   public void setExtend(String extend) {
/* 179 */     this.extend = extend;
/*     */   }
/*     */   
/*     */   public String getCreateTime() {
/* 183 */     return this.createTime;
/*     */   }
/*     */   
/*     */   public void setCreateTime(String createTime) {
/* 187 */     this.createTime = createTime;
/*     */   }
/*     */   
/*     */   public String getSyncStatus() {
/* 191 */     return this.syncStatus;
/*     */   }
/*     */   
/*     */   public void setSyncStatus(String syncStatus) {
/* 195 */     this.syncStatus = syncStatus;
/*     */   }
/*     */   
/*     */   public String getTzsyncStatus() {
/* 199 */     return this.tzsyncStatus;
/*     */   }
/*     */   
/*     */   public void setTzsyncStatus(String tzsyncStatus) {
/* 203 */     this.tzsyncStatus = tzsyncStatus;
/*     */   }
/*     */   
/*     */   public String getTzsyncMag() {
/* 207 */     return this.tzsyncMag;
/*     */   }
/*     */   
/*     */   public void setTzsyncMag(String tzsyncMag) {
/* 211 */     this.tzsyncMag = tzsyncMag;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\ygzwutil\entity\PreCommForm.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
