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
/*     */ public class JfjlFormFile
/*     */   implements Serializable
/*     */ {
/*     */   private String unid;
/*     */   private String projid;
/*     */   private String belongto;
/*     */   private String type;
/*     */   private String name;
/*     */   private String filepath;
/*     */   private String content;
/*     */   private String remark;
/*     */   private String belongsystem;
/*     */   private String extend;
/*     */   private String createTime;
/*     */   private String syncStatus;
/*     */   private String syncResult;
/*     */   private Long dataversion;
/*     */   
/*     */   public JfjlFormFile() {}
/*     */   
/*     */   public JfjlFormFile(String content, String remark, String extend, String syncResult) {
/*  34 */     this.content = content;
/*  35 */     this.remark = remark;
/*  36 */     this.extend = extend;
/*  37 */     this.syncResult = syncResult;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public JfjlFormFile(String unid, String projid, String belongto, String type, String name, String filepath, String content, String remark, String belongsystem, String extend, String createTime, String syncStatus, String syncResult, Long dataversion) {
/*  46 */     this.unid = unid;
/*  47 */     this.projid = projid;
/*  48 */     this.belongto = belongto;
/*  49 */     this.type = type;
/*  50 */     this.name = name;
/*  51 */     this.filepath = filepath;
/*  52 */     this.content = content;
/*  53 */     this.remark = remark;
/*  54 */     this.belongsystem = belongsystem;
/*  55 */     this.extend = extend;
/*  56 */     this.createTime = createTime;
/*  57 */     this.syncStatus = syncStatus;
/*  58 */     this.syncResult = syncResult;
/*  59 */     this.dataversion = dataversion;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public String getUnid() {
/*  65 */     return this.unid;
/*     */   }
/*     */   
/*     */   public void setUnid(String unid) {
/*  69 */     this.unid = unid;
/*     */   }
/*     */   
/*     */   public String getProjid() {
/*  73 */     return this.projid;
/*     */   }
/*     */   
/*     */   public void setProjid(String projid) {
/*  77 */     this.projid = projid;
/*     */   }
/*     */   
/*     */   public String getBelongto() {
/*  81 */     return this.belongto;
/*     */   }
/*     */   
/*     */   public void setBelongto(String belongto) {
/*  85 */     this.belongto = belongto;
/*     */   }
/*     */   
/*     */   public String getType() {
/*  89 */     return this.type;
/*     */   }
/*     */   
/*     */   public void setType(String type) {
/*  93 */     this.type = type;
/*     */   }
/*     */   
/*     */   public String getName() {
/*  97 */     return this.name;
/*     */   }
/*     */   
/*     */   public void setName(String name) {
/* 101 */     this.name = name;
/*     */   }
/*     */   
/*     */   public String getFilepath() {
/* 105 */     return this.filepath;
/*     */   }
/*     */   
/*     */   public void setFilepath(String filepath) {
/* 109 */     this.filepath = filepath;
/*     */   }
/*     */   
/*     */   public String getContent() {
/* 113 */     return this.content;
/*     */   }
/*     */   
/*     */   public void setContent(String content) {
/* 117 */     this.content = content;
/*     */   }
/*     */   
/*     */   public String getRemark() {
/* 121 */     return this.remark;
/*     */   }
/*     */   
/*     */   public void setRemark(String remark) {
/* 125 */     this.remark = remark;
/*     */   }
/*     */   
/*     */   public String getBelongsystem() {
/* 129 */     return this.belongsystem;
/*     */   }
/*     */   
/*     */   public void setBelongsystem(String belongsystem) {
/* 133 */     this.belongsystem = belongsystem;
/*     */   }
/*     */   
/*     */   public String getExtend() {
/* 137 */     return this.extend;
/*     */   }
/*     */   
/*     */   public void setExtend(String extend) {
/* 141 */     this.extend = extend;
/*     */   }
/*     */   
/*     */   public String getCreateTime() {
/* 145 */     return this.createTime;
/*     */   }
/*     */   
/*     */   public void setCreateTime(String createTime) {
/* 149 */     this.createTime = createTime;
/*     */   }
/*     */   
/*     */   public String getSyncStatus() {
/* 153 */     return this.syncStatus;
/*     */   }
/*     */   
/*     */   public void setSyncStatus(String syncStatus) {
/* 157 */     this.syncStatus = syncStatus;
/*     */   }
/*     */   
/*     */   public String getSyncResult() {
/* 161 */     return this.syncResult;
/*     */   }
/*     */   
/*     */   public void setSyncResult(String syncResult) {
/* 165 */     this.syncResult = syncResult;
/*     */   }
/*     */   
/*     */   public Long getDataversion() {
/* 169 */     return this.dataversion;
/*     */   }
/*     */   
/*     */   public void setDataversion(Long dataversion) {
/* 173 */     this.dataversion = dataversion;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\ygzwutil\entity\JfjlFormFile.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
