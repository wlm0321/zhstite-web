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
/*     */ 
/*     */ public class JfjlSqxx
/*     */   implements Serializable
/*     */ {
/*     */   private String projid;
/*     */   private String projpwd;
/*     */   private String servicecode;
/*     */   private Long serviceversion;
/*     */   private String servicename;
/*     */   private String projectname;
/*     */   private String applyname;
/*     */   private String applyCardtype;
/*     */   private String applyCardnumber;
/*     */   private String contactman;
/*     */   private String contactmanCardtype;
/*     */   private String contactmanCardnumber;
/*     */   private String telphone;
/*     */   private String postcode;
/*     */   private String address;
/*     */   private String legalman;
/*     */   private String deptid;
/*     */   private String deptname;
/*     */   private String ssOrgcode;
/*     */   private String receiveUseid;
/*     */   private String receiveName;
/*     */   private String applyfrom;
/*     */   private String receivetime;
/*     */   private String areacode;
/*     */   private String applyReason;
/*     */   private String type;
/*     */   private String applyDesc;
/*     */   private Double applyAmount;
/*     */   private String amountUnit;
/*     */   private String datastate;
/*     */   private String belongsystem;
/*     */   private String extend;
/*     */   private String createTime;
/*     */   private String syncStatus;
/*     */   private String syncResult;
/*     */   private Long dataversion;
/*     */   
/*     */   public JfjlSqxx() {}
/*     */   
/*     */   public JfjlSqxx(String applyCardtype, String applyCardnumber, String contactmanCardtype, String contactmanCardnumber, String postcode, String address, String legalman, String receiveUseid, String type, String applyDesc, Double applyAmount, String amountUnit, String extend, String syncResult) {
/*  61 */     this.applyCardtype = applyCardtype;
/*  62 */     this.applyCardnumber = applyCardnumber;
/*  63 */     this.contactmanCardtype = contactmanCardtype;
/*  64 */     this.contactmanCardnumber = contactmanCardnumber;
/*  65 */     this.postcode = postcode;
/*  66 */     this.address = address;
/*  67 */     this.legalman = legalman;
/*  68 */     this.receiveUseid = receiveUseid;
/*  69 */     this.type = type;
/*  70 */     this.applyDesc = applyDesc;
/*  71 */     this.applyAmount = applyAmount;
/*  72 */     this.amountUnit = amountUnit;
/*  73 */     this.extend = extend;
/*  74 */     this.syncResult = syncResult;
/*     */   }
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
/*     */   public JfjlSqxx(String projid, String projpwd, String servicecode, Long serviceversion, String servicename, String projectname, String applyname, String applyCardtype, String applyCardnumber, String contactman, String contactmanCardtype, String contactmanCardnumber, String telphone, String postcode, String address, String legalman, String deptid, String deptname, String ssOrgcode, String receiveUseid, String receiveName, String applyfrom, String receivetime, String areacode, String applyReason, String type, String applyDesc, Double applyAmount, String amountUnit, String datastate, String belongsystem, String extend, String createTime, String syncStatus, String syncResult, Long dataversion) {
/*  90 */     this.projid = projid;
/*  91 */     this.projpwd = projpwd;
/*  92 */     this.servicecode = servicecode;
/*  93 */     this.serviceversion = serviceversion;
/*  94 */     this.servicename = servicename;
/*  95 */     this.projectname = projectname;
/*  96 */     this.applyname = applyname;
/*  97 */     this.applyCardtype = applyCardtype;
/*  98 */     this.applyCardnumber = applyCardnumber;
/*  99 */     this.contactman = contactman;
/* 100 */     this.contactmanCardtype = contactmanCardtype;
/* 101 */     this.contactmanCardnumber = contactmanCardnumber;
/* 102 */     this.telphone = telphone;
/* 103 */     this.postcode = postcode;
/* 104 */     this.address = address;
/* 105 */     this.legalman = legalman;
/* 106 */     this.deptid = deptid;
/* 107 */     this.deptname = deptname;
/* 108 */     this.ssOrgcode = ssOrgcode;
/* 109 */     this.receiveUseid = receiveUseid;
/* 110 */     this.receiveName = receiveName;
/* 111 */     this.applyfrom = applyfrom;
/* 112 */     this.receivetime = receivetime;
/* 113 */     this.areacode = areacode;
/* 114 */     this.applyReason = applyReason;
/* 115 */     this.type = type;
/* 116 */     this.applyDesc = applyDesc;
/* 117 */     this.applyAmount = applyAmount;
/* 118 */     this.amountUnit = amountUnit;
/* 119 */     this.datastate = datastate;
/* 120 */     this.belongsystem = belongsystem;
/* 121 */     this.extend = extend;
/* 122 */     this.createTime = createTime;
/* 123 */     this.syncStatus = syncStatus;
/* 124 */     this.syncResult = syncResult;
/* 125 */     this.dataversion = dataversion;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getProjid() {
/* 130 */     return this.projid;
/*     */   }
/*     */   
/*     */   public void setProjid(String projid) {
/* 134 */     this.projid = projid;
/*     */   }
/*     */   
/*     */   public String getProjpwd() {
/* 138 */     return this.projpwd;
/*     */   }
/*     */   
/*     */   public void setProjpwd(String projpwd) {
/* 142 */     this.projpwd = projpwd;
/*     */   }
/*     */   
/*     */   public String getServicecode() {
/* 146 */     return this.servicecode;
/*     */   }
/*     */   
/*     */   public void setServicecode(String servicecode) {
/* 150 */     this.servicecode = servicecode;
/*     */   }
/*     */   
/*     */   public Long getServiceversion() {
/* 154 */     return this.serviceversion;
/*     */   }
/*     */   
/*     */   public void setServiceversion(Long serviceversion) {
/* 158 */     this.serviceversion = serviceversion;
/*     */   }
/*     */   
/*     */   public String getServicename() {
/* 162 */     return this.servicename;
/*     */   }
/*     */   
/*     */   public void setServicename(String servicename) {
/* 166 */     this.servicename = servicename;
/*     */   }
/*     */   
/*     */   public String getProjectname() {
/* 170 */     return this.projectname;
/*     */   }
/*     */   
/*     */   public void setProjectname(String projectname) {
/* 174 */     this.projectname = projectname;
/*     */   }
/*     */   
/*     */   public String getApplyname() {
/* 178 */     return this.applyname;
/*     */   }
/*     */   
/*     */   public void setApplyname(String applyname) {
/* 182 */     this.applyname = applyname;
/*     */   }
/*     */   
/*     */   public String getApplyCardtype() {
/* 186 */     return this.applyCardtype;
/*     */   }
/*     */   
/*     */   public void setApplyCardtype(String applyCardtype) {
/* 190 */     this.applyCardtype = applyCardtype;
/*     */   }
/*     */   
/*     */   public String getApplyCardnumber() {
/* 194 */     return this.applyCardnumber;
/*     */   }
/*     */   
/*     */   public void setApplyCardnumber(String applyCardnumber) {
/* 198 */     this.applyCardnumber = applyCardnumber;
/*     */   }
/*     */   
/*     */   public String getContactman() {
/* 202 */     return this.contactman;
/*     */   }
/*     */   
/*     */   public void setContactman(String contactman) {
/* 206 */     this.contactman = contactman;
/*     */   }
/*     */   
/*     */   public String getContactmanCardtype() {
/* 210 */     return this.contactmanCardtype;
/*     */   }
/*     */   
/*     */   public void setContactmanCardtype(String contactmanCardtype) {
/* 214 */     this.contactmanCardtype = contactmanCardtype;
/*     */   }
/*     */   
/*     */   public String getContactmanCardnumber() {
/* 218 */     return this.contactmanCardnumber;
/*     */   }
/*     */   
/*     */   public void setContactmanCardnumber(String contactmanCardnumber) {
/* 222 */     this.contactmanCardnumber = contactmanCardnumber;
/*     */   }
/*     */   
/*     */   public String getTelphone() {
/* 226 */     return this.telphone;
/*     */   }
/*     */   
/*     */   public void setTelphone(String telphone) {
/* 230 */     this.telphone = telphone;
/*     */   }
/*     */   
/*     */   public String getPostcode() {
/* 234 */     return this.postcode;
/*     */   }
/*     */   
/*     */   public void setPostcode(String postcode) {
/* 238 */     this.postcode = postcode;
/*     */   }
/*     */   
/*     */   public String getAddress() {
/* 242 */     return this.address;
/*     */   }
/*     */   
/*     */   public void setAddress(String address) {
/* 246 */     this.address = address;
/*     */   }
/*     */   
/*     */   public String getLegalman() {
/* 250 */     return this.legalman;
/*     */   }
/*     */   
/*     */   public void setLegalman(String legalman) {
/* 254 */     this.legalman = legalman;
/*     */   }
/*     */   
/*     */   public String getDeptid() {
/* 258 */     return this.deptid;
/*     */   }
/*     */   
/*     */   public void setDeptid(String deptid) {
/* 262 */     this.deptid = deptid;
/*     */   }
/*     */   
/*     */   public String getDeptname() {
/* 266 */     return this.deptname;
/*     */   }
/*     */   
/*     */   public void setDeptname(String deptname) {
/* 270 */     this.deptname = deptname;
/*     */   }
/*     */   
/*     */   public String getSsOrgcode() {
/* 274 */     return this.ssOrgcode;
/*     */   }
/*     */   
/*     */   public void setSsOrgcode(String ssOrgcode) {
/* 278 */     this.ssOrgcode = ssOrgcode;
/*     */   }
/*     */   
/*     */   public String getReceiveUseid() {
/* 282 */     return this.receiveUseid;
/*     */   }
/*     */   
/*     */   public void setReceiveUseid(String receiveUseid) {
/* 286 */     this.receiveUseid = receiveUseid;
/*     */   }
/*     */   
/*     */   public String getReceiveName() {
/* 290 */     return this.receiveName;
/*     */   }
/*     */   
/*     */   public void setReceiveName(String receiveName) {
/* 294 */     this.receiveName = receiveName;
/*     */   }
/*     */   
/*     */   public String getApplyfrom() {
/* 298 */     return this.applyfrom;
/*     */   }
/*     */   
/*     */   public void setApplyfrom(String applyfrom) {
/* 302 */     this.applyfrom = applyfrom;
/*     */   }
/*     */   
/*     */   public String getReceivetime() {
/* 306 */     return this.receivetime;
/*     */   }
/*     */   
/*     */   public void setReceivetime(String receivetime) {
/* 310 */     this.receivetime = receivetime;
/*     */   }
/*     */   
/*     */   public String getAreacode() {
/* 314 */     return this.areacode;
/*     */   }
/*     */   
/*     */   public void setAreacode(String areacode) {
/* 318 */     this.areacode = areacode;
/*     */   }
/*     */   
/*     */   public String getApplyReason() {
/* 322 */     return this.applyReason;
/*     */   }
/*     */   
/*     */   public void setApplyReason(String applyReason) {
/* 326 */     this.applyReason = applyReason;
/*     */   }
/*     */   
/*     */   public String getType() {
/* 330 */     return this.type;
/*     */   }
/*     */   
/*     */   public void setType(String type) {
/* 334 */     this.type = type;
/*     */   }
/*     */   
/*     */   public String getApplyDesc() {
/* 338 */     return this.applyDesc;
/*     */   }
/*     */   
/*     */   public void setApplyDesc(String applyDesc) {
/* 342 */     this.applyDesc = applyDesc;
/*     */   }
/*     */   
/*     */   public Double getApplyAmount() {
/* 346 */     return this.applyAmount;
/*     */   }
/*     */   
/*     */   public void setApplyAmount(Double applyAmount) {
/* 350 */     this.applyAmount = applyAmount;
/*     */   }
/*     */   
/*     */   public String getAmountUnit() {
/* 354 */     return this.amountUnit;
/*     */   }
/*     */   
/*     */   public void setAmountUnit(String amountUnit) {
/* 358 */     this.amountUnit = amountUnit;
/*     */   }
/*     */   
/*     */   public String getDatastate() {
/* 362 */     return this.datastate;
/*     */   }
/*     */   
/*     */   public void setDatastate(String datastate) {
/* 366 */     this.datastate = datastate;
/*     */   }
/*     */   
/*     */   public String getBelongsystem() {
/* 370 */     return this.belongsystem;
/*     */   }
/*     */   
/*     */   public void setBelongsystem(String belongsystem) {
/* 374 */     this.belongsystem = belongsystem;
/*     */   }
/*     */   
/*     */   public String getExtend() {
/* 378 */     return this.extend;
/*     */   }
/*     */   
/*     */   public void setExtend(String extend) {
/* 382 */     this.extend = extend;
/*     */   }
/*     */   
/*     */   public String getCreateTime() {
/* 386 */     return this.createTime;
/*     */   }
/*     */   
/*     */   public void setCreateTime(String createTime) {
/* 390 */     this.createTime = createTime;
/*     */   }
/*     */   
/*     */   public String getSyncStatus() {
/* 394 */     return this.syncStatus;
/*     */   }
/*     */   
/*     */   public void setSyncStatus(String syncStatus) {
/* 398 */     this.syncStatus = syncStatus;
/*     */   }
/*     */   
/*     */   public String getSyncResult() {
/* 402 */     return this.syncResult;
/*     */   }
/*     */   
/*     */   public void setSyncResult(String syncResult) {
/* 406 */     this.syncResult = syncResult;
/*     */   }
/*     */   
/*     */   public Long getDataversion() {
/* 410 */     return this.dataversion;
/*     */   }
/*     */   
/*     */   public void setDataversion(Long dataversion) {
/* 414 */     this.dataversion = dataversion;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\ygzwutil\entity\JfjlSqxx.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
