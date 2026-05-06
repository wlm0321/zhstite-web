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
/*     */ public class JfjlCommForm
/*     */   implements Serializable
/*     */ {
/*     */   private String unid;
/*     */   private String projid;
/*     */   private String formName;
/*     */   private String formUnid;
/*     */   private Long formSort;
/*     */   private String useUnid;
/*     */   private String useType;
/*     */   private String itemValues;
/*     */   private String remark;
/*     */   private String belongsystem;
/*     */   private String extend;
/*     */   private String createTime;
/*     */   private String syncStatus;
/*     */   private String syncResult;
/*     */   private Long dataversion;
/*     */   
/*     */   public JfjlCommForm() {}
/*     */   
/*     */   public JfjlCommForm(String formUnid, String remark, String extend, String syncResult) {
/*  39 */     this.formUnid = formUnid;
/*  40 */     this.remark = remark;
/*  41 */     this.extend = extend;
/*  42 */     this.syncResult = syncResult;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public JfjlCommForm(String unid, String projid, String formName, String formUnid, Long formSort, String useUnid, String useType, String itemValues, String remark, String belongsystem, String extend, String createTime, String syncStatus, String syncResult, Long dataversion) {
/*  51 */     this.unid = unid;
/*  52 */     this.projid = projid;
/*  53 */     this.formName = formName;
/*  54 */     this.formUnid = formUnid;
/*  55 */     this.formSort = formSort;
/*  56 */     this.useUnid = useUnid;
/*  57 */     this.useType = useType;
/*  58 */     this.itemValues = itemValues;
/*  59 */     this.remark = remark;
/*  60 */     this.belongsystem = belongsystem;
/*  61 */     this.extend = extend;
/*  62 */     this.createTime = createTime;
/*  63 */     this.syncStatus = syncStatus;
/*  64 */     this.syncResult = syncResult;
/*  65 */     this.dataversion = dataversion;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public String getUnid() {
/*  71 */     return this.unid;
/*     */   }
/*     */   
/*     */   public void setUnid(String unid) {
/*  75 */     this.unid = unid;
/*     */   }
/*     */   
/*     */   public String getProjid() {
/*  79 */     return this.projid;
/*     */   }
/*     */   
/*     */   public void setProjid(String projid) {
/*  83 */     this.projid = projid;
/*     */   }
/*     */   
/*     */   public String getFormName() {
/*  87 */     return this.formName;
/*     */   }
/*     */   
/*     */   public void setFormName(String formName) {
/*  91 */     this.formName = formName;
/*     */   }
/*     */   
/*     */   public String getFormUnid() {
/*  95 */     return this.formUnid;
/*     */   }
/*     */   
/*     */   public void setFormUnid(String formUnid) {
/*  99 */     this.formUnid = formUnid;
/*     */   }
/*     */   
/*     */   public Long getFormSort() {
/* 103 */     return this.formSort;
/*     */   }
/*     */   
/*     */   public void setFormSort(Long formSort) {
/* 107 */     this.formSort = formSort;
/*     */   }
/*     */   
/*     */   public String getUseUnid() {
/* 111 */     return this.useUnid;
/*     */   }
/*     */   
/*     */   public void setUseUnid(String useUnid) {
/* 115 */     this.useUnid = useUnid;
/*     */   }
/*     */   
/*     */   public String getUseType() {
/* 119 */     return this.useType;
/*     */   }
/*     */   
/*     */   public void setUseType(String useType) {
/* 123 */     this.useType = useType;
/*     */   }
/*     */   
/*     */   public String getItemValues() {
/* 127 */     return this.itemValues;
/*     */   }
/*     */   
/*     */   public void setItemValues(String itemValues) {
/* 131 */     this.itemValues = itemValues;
/*     */   }
/*     */   
/*     */   public String getRemark() {
/* 135 */     return this.remark;
/*     */   }
/*     */   
/*     */   public void setRemark(String remark) {
/* 139 */     this.remark = remark;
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
/*     */   public String getSyncResult() {
/* 175 */     return this.syncResult;
/*     */   }
/*     */   
/*     */   public void setSyncResult(String syncResult) {
/* 179 */     this.syncResult = syncResult;
/*     */   }
/*     */   
/*     */   public Long getDataversion() {
/* 183 */     return this.dataversion;
/*     */   }
/*     */   
/*     */   public void setDataversion(Long dataversion) {
/* 187 */     this.dataversion = dataversion;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\ygzwutil\entity\JfjlCommForm.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
