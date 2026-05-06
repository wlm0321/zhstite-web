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
/*     */ public class PrePhase
/*     */   implements Serializable
/*     */ {
/*     */   private String unid;
/*     */   private Long dataversion;
/*     */   private String projid;
/*     */   private String phaseName;
/*     */   private String phaseCode;
/*     */   private String handlestart;
/*     */   private String nodeName;
/*     */   private String belongsystem;
/*     */   private String createTime;
/*     */   private String syncStatus;
/*     */   private String tzsyncStatus;
/*     */   private String tzsyncMag;
/*     */   private String areacode;
/*     */   private String op;
/*     */   
/*     */   public PrePhase() {}
/*     */   
/*     */   public PrePhase(String unid, Long dataversion, String projid, String phaseName, String phaseCode, String handlestart, String nodeName, String belongsystem, String createTime, String syncStatus) {
/*  34 */     this.unid = unid;
/*  35 */     this.dataversion = dataversion;
/*  36 */     this.projid = projid;
/*  37 */     this.phaseName = phaseName;
/*  38 */     this.phaseCode = phaseCode;
/*  39 */     this.handlestart = handlestart;
/*  40 */     this.nodeName = nodeName;
/*  41 */     this.belongsystem = belongsystem;
/*  42 */     this.createTime = createTime;
/*  43 */     this.syncStatus = syncStatus;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public PrePhase(String unid, Long dataversion, String projid, String phaseName, String phaseCode, String handlestart, String nodeName, String belongsystem, String createTime, String syncStatus, String tzsyncStatus, String tzsyncMag, String areacode, String op) {
/*  51 */     this.unid = unid;
/*  52 */     this.dataversion = dataversion;
/*  53 */     this.projid = projid;
/*  54 */     this.phaseName = phaseName;
/*  55 */     this.phaseCode = phaseCode;
/*  56 */     this.handlestart = handlestart;
/*  57 */     this.nodeName = nodeName;
/*  58 */     this.belongsystem = belongsystem;
/*  59 */     this.createTime = createTime;
/*  60 */     this.syncStatus = syncStatus;
/*  61 */     this.tzsyncStatus = tzsyncStatus;
/*  62 */     this.tzsyncMag = tzsyncMag;
/*  63 */     this.areacode = areacode;
/*  64 */     this.op = op;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getUnid() {
/*  69 */     return this.unid;
/*     */   }
/*     */   
/*     */   public void setUnid(String unid) {
/*  73 */     this.unid = unid;
/*     */   }
/*     */   
/*     */   public Long getDataversion() {
/*  77 */     return this.dataversion;
/*     */   }
/*     */   
/*     */   public void setDataversion(Long dataversion) {
/*  81 */     this.dataversion = dataversion;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getProjid() {
/*  86 */     return this.projid;
/*     */   }
/*     */   
/*     */   public void setProjid(String projid) {
/*  90 */     this.projid = projid;
/*     */   }
/*     */   
/*     */   public String getPhaseName() {
/*  94 */     return this.phaseName;
/*     */   }
/*     */   
/*     */   public void setPhaseName(String phaseName) {
/*  98 */     this.phaseName = phaseName;
/*     */   }
/*     */   
/*     */   public String getPhaseCode() {
/* 102 */     return this.phaseCode;
/*     */   }
/*     */   
/*     */   public void setPhaseCode(String phaseCode) {
/* 106 */     this.phaseCode = phaseCode;
/*     */   }
/*     */   
/*     */   public String getHandlestart() {
/* 110 */     return this.handlestart;
/*     */   }
/*     */   
/*     */   public void setHandlestart(String handlestart) {
/* 114 */     this.handlestart = handlestart;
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
/*     */   public String getBelongsystem() {
/* 126 */     return this.belongsystem;
/*     */   }
/*     */   
/*     */   public void setBelongsystem(String belongsystem) {
/* 130 */     this.belongsystem = belongsystem;
/*     */   }
/*     */   
/*     */   public String getCreateTime() {
/* 134 */     return this.createTime;
/*     */   }
/*     */   
/*     */   public void setCreateTime(String createTime) {
/* 138 */     this.createTime = createTime;
/*     */   }
/*     */   
/*     */   public String getSyncStatus() {
/* 142 */     return this.syncStatus;
/*     */   }
/*     */   
/*     */   public void setSyncStatus(String syncStatus) {
/* 146 */     this.syncStatus = syncStatus;
/*     */   }
/*     */   
/*     */   public String getTzsyncStatus() {
/* 150 */     return this.tzsyncStatus;
/*     */   }
/*     */   
/*     */   public void setTzsyncStatus(String tzsyncStatus) {
/* 154 */     this.tzsyncStatus = tzsyncStatus;
/*     */   }
/*     */   
/*     */   public String getTzsyncMag() {
/* 158 */     return this.tzsyncMag;
/*     */   }
/*     */   
/*     */   public void setTzsyncMag(String tzsyncMag) {
/* 162 */     this.tzsyncMag = tzsyncMag;
/*     */   }
/*     */   
/*     */   public String getAreacode() {
/* 166 */     return this.areacode;
/*     */   }
/*     */   
/*     */   public void setAreacode(String areacode) {
/* 170 */     this.areacode = areacode;
/*     */   }
/*     */   
/*     */   public String getOp() {
/* 174 */     return this.op;
/*     */   }
/*     */   
/*     */   public void setOp(String op) {
/* 178 */     this.op = op;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\ygzwutil\entity\PrePhase.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
