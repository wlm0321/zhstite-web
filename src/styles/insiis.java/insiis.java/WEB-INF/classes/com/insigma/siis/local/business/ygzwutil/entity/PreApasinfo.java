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
/*     */ 
/*     */ 
/*     */ public class PreApasinfo
/*     */   implements Serializable
/*     */ {
/*     */   private String projid;
/*     */   private Long dataversion;
/*     */   private String projpwd;
/*     */   private String servicecode;
/*     */   private Long serviceversion;
/*     */   private String servicename;
/*     */   private String projectname;
/*     */   private String infotype;
/*     */   private String relBusId;
/*     */   private String isMulti;
/*     */   private String multiId;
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
/*     */   private String receiveUseid;
/*     */   private String receiveName;
/*     */   private String applyfrom;
/*     */   private String approveType;
/*     */   private String applyPropertiy;
/*     */   private String receivetime;
/*     */   private String belongto;
/*     */   private String areacode;
/*     */   private String datastate;
/*     */   private String belongsystem;
/*     */   private String extend;
/*     */   private String createTime;
/*     */   private String syncStatus;
/*     */   private String ssOrgcode;
/*     */   private String tzsyncStatus;
/*     */   private String tzsyncMag;
/*     */   private String isManubrium;
/*     */   private String serviceDeptid;
/*     */   private String busMode;
/*     */   private String busModeDesc;
/*     */   private String busType;
/*     */   private String op;
/*     */   
/*     */   public PreApasinfo() {}
/*     */   
/*     */   public PreApasinfo(String projid, Long dataversion, String projpwd, String servicecode, Long serviceversion, String servicename, String projectname, String infotype, String isMulti, String applyname, String contactman, String telphone, String deptid, String deptname, String receiveName, String applyfrom, String approveType, String applyPropertiy, String receivetime, String areacode, String datastate, String belongsystem, String createTime, String syncStatus) {
/*  72 */     this.projid = projid;
/*  73 */     this.dataversion = dataversion;
/*  74 */     this.projpwd = projpwd;
/*  75 */     this.servicecode = servicecode;
/*  76 */     this.serviceversion = serviceversion;
/*  77 */     this.servicename = servicename;
/*  78 */     this.projectname = projectname;
/*  79 */     this.infotype = infotype;
/*  80 */     this.isMulti = isMulti;
/*  81 */     this.applyname = applyname;
/*  82 */     this.contactman = contactman;
/*  83 */     this.telphone = telphone;
/*  84 */     this.deptid = deptid;
/*  85 */     this.deptname = deptname;
/*  86 */     this.receiveName = receiveName;
/*  87 */     this.applyfrom = applyfrom;
/*  88 */     this.approveType = approveType;
/*  89 */     this.applyPropertiy = applyPropertiy;
/*  90 */     this.receivetime = receivetime;
/*  91 */     this.areacode = areacode;
/*  92 */     this.datastate = datastate;
/*  93 */     this.belongsystem = belongsystem;
/*  94 */     this.createTime = createTime;
/*  95 */     this.syncStatus = syncStatus;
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
/*     */ 
/*     */   
/*     */   public PreApasinfo(String projid, Long dataversion, String projpwd, String servicecode, Long serviceversion, String servicename, String projectname, String infotype, String relBusId, String isMulti, String multiId, String applyname, String applyCardtype, String applyCardnumber, String contactman, String contactmanCardtype, String contactmanCardnumber, String telphone, String postcode, String address, String legalman, String deptid, String deptname, String receiveUseid, String receiveName, String applyfrom, String approveType, String applyPropertiy, String receivetime, String belongto, String areacode, String datastate, String belongsystem, String extend, String createTime, String syncStatus, String ssOrgcode, String tzsyncStatus, String tzsyncMag, String isManubrium, String serviceDeptid, String busMode, String busModeDesc, String busType, String op) {
/* 113 */     this.projid = projid;
/* 114 */     this.dataversion = dataversion;
/* 115 */     this.projpwd = projpwd;
/* 116 */     this.servicecode = servicecode;
/* 117 */     this.serviceversion = serviceversion;
/* 118 */     this.servicename = servicename;
/* 119 */     this.projectname = projectname;
/* 120 */     this.infotype = infotype;
/* 121 */     this.relBusId = relBusId;
/* 122 */     this.isMulti = isMulti;
/* 123 */     this.multiId = multiId;
/* 124 */     this.applyname = applyname;
/* 125 */     this.applyCardtype = applyCardtype;
/* 126 */     this.applyCardnumber = applyCardnumber;
/* 127 */     this.contactman = contactman;
/* 128 */     this.contactmanCardtype = contactmanCardtype;
/* 129 */     this.contactmanCardnumber = contactmanCardnumber;
/* 130 */     this.telphone = telphone;
/* 131 */     this.postcode = postcode;
/* 132 */     this.address = address;
/* 133 */     this.legalman = legalman;
/* 134 */     this.deptid = deptid;
/* 135 */     this.deptname = deptname;
/* 136 */     this.receiveUseid = receiveUseid;
/* 137 */     this.receiveName = receiveName;
/* 138 */     this.applyfrom = applyfrom;
/* 139 */     this.approveType = approveType;
/* 140 */     this.applyPropertiy = applyPropertiy;
/* 141 */     this.receivetime = receivetime;
/* 142 */     this.belongto = belongto;
/* 143 */     this.areacode = areacode;
/* 144 */     this.datastate = datastate;
/* 145 */     this.belongsystem = belongsystem;
/* 146 */     this.extend = extend;
/* 147 */     this.createTime = createTime;
/* 148 */     this.syncStatus = syncStatus;
/* 149 */     this.ssOrgcode = ssOrgcode;
/* 150 */     this.tzsyncStatus = tzsyncStatus;
/* 151 */     this.tzsyncMag = tzsyncMag;
/* 152 */     this.isManubrium = isManubrium;
/* 153 */     this.serviceDeptid = serviceDeptid;
/* 154 */     this.busMode = busMode;
/* 155 */     this.busModeDesc = busModeDesc;
/* 156 */     this.busType = busType;
/* 157 */     this.op = op;
/*     */   }
/*     */   
/*     */   public String getProjid() {
/* 161 */     return this.projid;
/*     */   }
/*     */   
/*     */   public void setProjid(String projid) {
/* 165 */     this.projid = projid;
/*     */   }
/*     */   
/*     */   public Long getDataversion() {
/* 169 */     return this.dataversion;
/*     */   }
/*     */   
/*     */   public void setDataversion(Long dataversion) {
/* 173 */     this.dataversion = dataversion;
/*     */   }
/*     */   
/*     */   public String getProjpwd() {
/* 177 */     return this.projpwd;
/*     */   }
/*     */   
/*     */   public void setProjpwd(String projpwd) {
/* 181 */     this.projpwd = projpwd;
/*     */   }
/*     */   
/*     */   public String getServicecode() {
/* 185 */     return this.servicecode;
/*     */   }
/*     */   
/*     */   public void setServicecode(String servicecode) {
/* 189 */     this.servicecode = servicecode;
/*     */   }
/*     */   
/*     */   public Long getServiceversion() {
/* 193 */     return this.serviceversion;
/*     */   }
/*     */   
/*     */   public void setServiceversion(Long serviceversion) {
/* 197 */     this.serviceversion = serviceversion;
/*     */   }
/*     */   
/*     */   public String getServicename() {
/* 201 */     return this.servicename;
/*     */   }
/*     */   
/*     */   public void setServicename(String servicename) {
/* 205 */     this.servicename = servicename;
/*     */   }
/*     */   
/*     */   public String getProjectname() {
/* 209 */     return this.projectname;
/*     */   }
/*     */   
/*     */   public void setProjectname(String projectname) {
/* 213 */     this.projectname = projectname;
/*     */   }
/*     */   
/*     */   public String getInfotype() {
/* 217 */     return this.infotype;
/*     */   }
/*     */   
/*     */   public void setInfotype(String infotype) {
/* 221 */     this.infotype = infotype;
/*     */   }
/*     */   
/*     */   public String getRelBusId() {
/* 225 */     return this.relBusId;
/*     */   }
/*     */   
/*     */   public void setRelBusId(String relBusId) {
/* 229 */     this.relBusId = relBusId;
/*     */   }
/*     */   
/*     */   public String getIsMulti() {
/* 233 */     return this.isMulti;
/*     */   }
/*     */   
/*     */   public void setIsMulti(String isMulti) {
/* 237 */     this.isMulti = isMulti;
/*     */   }
/*     */   
/*     */   public String getMultiId() {
/* 241 */     return this.multiId;
/*     */   }
/*     */   
/*     */   public void setMultiId(String multiId) {
/* 245 */     this.multiId = multiId;
/*     */   }
/*     */   
/*     */   public String getApplyname() {
/* 249 */     return this.applyname;
/*     */   }
/*     */   
/*     */   public void setApplyname(String applyname) {
/* 253 */     this.applyname = applyname;
/*     */   }
/*     */   
/*     */   public String getApplyCardtype() {
/* 257 */     return this.applyCardtype;
/*     */   }
/*     */   
/*     */   public void setApplyCardtype(String applyCardtype) {
/* 261 */     this.applyCardtype = applyCardtype;
/*     */   }
/*     */   
/*     */   public String getApplyCardnumber() {
/* 265 */     return this.applyCardnumber;
/*     */   }
/*     */   
/*     */   public void setApplyCardnumber(String applyCardnumber) {
/* 269 */     this.applyCardnumber = applyCardnumber;
/*     */   }
/*     */   
/*     */   public String getContactman() {
/* 273 */     return this.contactman;
/*     */   }
/*     */   
/*     */   public void setContactman(String contactman) {
/* 277 */     this.contactman = contactman;
/*     */   }
/*     */   
/*     */   public String getContactmanCardtype() {
/* 281 */     return this.contactmanCardtype;
/*     */   }
/*     */   
/*     */   public void setContactmanCardtype(String contactmanCardtype) {
/* 285 */     this.contactmanCardtype = contactmanCardtype;
/*     */   }
/*     */   
/*     */   public String getContactmanCardnumber() {
/* 289 */     return this.contactmanCardnumber;
/*     */   }
/*     */   
/*     */   public void setContactmanCardnumber(String contactmanCardnumber) {
/* 293 */     this.contactmanCardnumber = contactmanCardnumber;
/*     */   }
/*     */   
/*     */   public String getTelphone() {
/* 297 */     return this.telphone;
/*     */   }
/*     */   
/*     */   public void setTelphone(String telphone) {
/* 301 */     this.telphone = telphone;
/*     */   }
/*     */   
/*     */   public String getPostcode() {
/* 305 */     return this.postcode;
/*     */   }
/*     */   
/*     */   public void setPostcode(String postcode) {
/* 309 */     this.postcode = postcode;
/*     */   }
/*     */   
/*     */   public String getAddress() {
/* 313 */     return this.address;
/*     */   }
/*     */   
/*     */   public void setAddress(String address) {
/* 317 */     this.address = address;
/*     */   }
/*     */   
/*     */   public String getLegalman() {
/* 321 */     return this.legalman;
/*     */   }
/*     */   
/*     */   public void setLegalman(String legalman) {
/* 325 */     this.legalman = legalman;
/*     */   }
/*     */   
/*     */   public String getDeptid() {
/* 329 */     return this.deptid;
/*     */   }
/*     */   
/*     */   public void setDeptid(String deptid) {
/* 333 */     this.deptid = deptid;
/*     */   }
/*     */   
/*     */   public String getDeptname() {
/* 337 */     return this.deptname;
/*     */   }
/*     */   
/*     */   public void setDeptname(String deptname) {
/* 341 */     this.deptname = deptname;
/*     */   }
/*     */   
/*     */   public String getReceiveUseid() {
/* 345 */     return this.receiveUseid;
/*     */   }
/*     */   
/*     */   public void setReceiveUseid(String receiveUseid) {
/* 349 */     this.receiveUseid = receiveUseid;
/*     */   }
/*     */   
/*     */   public String getReceiveName() {
/* 353 */     return this.receiveName;
/*     */   }
/*     */   
/*     */   public void setReceiveName(String receiveName) {
/* 357 */     this.receiveName = receiveName;
/*     */   }
/*     */   
/*     */   public String getApplyfrom() {
/* 361 */     return this.applyfrom;
/*     */   }
/*     */   
/*     */   public void setApplyfrom(String applyfrom) {
/* 365 */     this.applyfrom = applyfrom;
/*     */   }
/*     */   
/*     */   public String getApproveType() {
/* 369 */     return this.approveType;
/*     */   }
/*     */   
/*     */   public void setApproveType(String approveType) {
/* 373 */     this.approveType = approveType;
/*     */   }
/*     */   
/*     */   public String getApplyPropertiy() {
/* 377 */     return this.applyPropertiy;
/*     */   }
/*     */   
/*     */   public void setApplyPropertiy(String applyPropertiy) {
/* 381 */     this.applyPropertiy = applyPropertiy;
/*     */   }
/*     */   
/*     */   public String getReceivetime() {
/* 385 */     return this.receivetime;
/*     */   }
/*     */   
/*     */   public void setReceivetime(String receivetime) {
/* 389 */     this.receivetime = receivetime;
/*     */   }
/*     */   
/*     */   public String getBelongto() {
/* 393 */     return this.belongto;
/*     */   }
/*     */   
/*     */   public void setBelongto(String belongto) {
/* 397 */     this.belongto = belongto;
/*     */   }
/*     */   
/*     */   public String getAreacode() {
/* 401 */     return this.areacode;
/*     */   }
/*     */   
/*     */   public void setAreacode(String areacode) {
/* 405 */     this.areacode = areacode;
/*     */   }
/*     */   
/*     */   public String getDatastate() {
/* 409 */     return this.datastate;
/*     */   }
/*     */   
/*     */   public void setDatastate(String datastate) {
/* 413 */     this.datastate = datastate;
/*     */   }
/*     */   
/*     */   public String getBelongsystem() {
/* 417 */     return this.belongsystem;
/*     */   }
/*     */   
/*     */   public void setBelongsystem(String belongsystem) {
/* 421 */     this.belongsystem = belongsystem;
/*     */   }
/*     */   
/*     */   public String getExtend() {
/* 425 */     return this.extend;
/*     */   }
/*     */   
/*     */   public void setExtend(String extend) {
/* 429 */     this.extend = extend;
/*     */   }
/*     */   
/*     */   public String getCreateTime() {
/* 433 */     return this.createTime;
/*     */   }
/*     */   
/*     */   public void setCreateTime(String createTime) {
/* 437 */     this.createTime = createTime;
/*     */   }
/*     */   
/*     */   public String getSyncStatus() {
/* 441 */     return this.syncStatus;
/*     */   }
/*     */   
/*     */   public void setSyncStatus(String syncStatus) {
/* 445 */     this.syncStatus = syncStatus;
/*     */   }
/*     */   
/*     */   public String getSsOrgcode() {
/* 449 */     return this.ssOrgcode;
/*     */   }
/*     */   
/*     */   public void setSsOrgcode(String ssOrgcode) {
/* 453 */     this.ssOrgcode = ssOrgcode;
/*     */   }
/*     */   
/*     */   public String getTzsyncStatus() {
/* 457 */     return this.tzsyncStatus;
/*     */   }
/*     */   
/*     */   public void setTzsyncStatus(String tzsyncStatus) {
/* 461 */     this.tzsyncStatus = tzsyncStatus;
/*     */   }
/*     */   
/*     */   public String getTzsyncMag() {
/* 465 */     return this.tzsyncMag;
/*     */   }
/*     */   
/*     */   public void setTzsyncMag(String tzsyncMag) {
/* 469 */     this.tzsyncMag = tzsyncMag;
/*     */   }
/*     */   
/*     */   public String getIsManubrium() {
/* 473 */     return this.isManubrium;
/*     */   }
/*     */   
/*     */   public void setIsManubrium(String isManubrium) {
/* 477 */     this.isManubrium = isManubrium;
/*     */   }
/*     */   
/*     */   public String getServiceDeptid() {
/* 481 */     return this.serviceDeptid;
/*     */   }
/*     */   
/*     */   public void setServiceDeptid(String serviceDeptid) {
/* 485 */     this.serviceDeptid = serviceDeptid;
/*     */   }
/*     */   
/*     */   public String getBusMode() {
/* 489 */     return this.busMode;
/*     */   }
/*     */   
/*     */   public void setBusMode(String busMode) {
/* 493 */     this.busMode = busMode;
/*     */   }
/*     */   
/*     */   public String getBusModeDesc() {
/* 497 */     return this.busModeDesc;
/*     */   }
/*     */   
/*     */   public void setBusModeDesc(String busModeDesc) {
/* 501 */     this.busModeDesc = busModeDesc;
/*     */   }
/*     */   
/*     */   public String getBusType() {
/* 505 */     return this.busType;
/*     */   }
/*     */   
/*     */   public void setBusType(String busType) {
/* 509 */     this.busType = busType;
/*     */   }
/*     */   
/*     */   public String getOp() {
/* 513 */     return this.op;
/*     */   }
/*     */   
/*     */   public void setOp(String op) {
/* 517 */     this.op = op;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\ygzwutil\entity\PreApasinfo.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
