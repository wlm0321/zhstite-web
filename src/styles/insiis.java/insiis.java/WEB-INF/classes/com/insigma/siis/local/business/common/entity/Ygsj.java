/*     */ package WEB.com.insigma.siis.local.business.common.entity;
/*     */ 
/*     */ import java.io.Serializable;
/*     */ import java.util.Date;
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
/*     */ public class Ygsj
/*     */   implements Serializable
/*     */ {
/*     */   private static final long serialVersionUID = 1L;
/*     */   private Long yg001;
/*     */   private Long aac001;
/*     */   private Long aaz001;
/*     */   private String aaa121;
/*     */   private String functionid;
/*     */   private String syncstatus;
/*     */   private String systemid;
/*     */   private String fromdata;
/*     */   private String eae024;
/*     */   private String dataversion;
/*     */   private String blhj;
/*     */   private String phasecode;
/*     */   private String infotype;
/*     */   private Date time;
/*     */   private String projid;
/*     */   private String flag;
/*     */   private Date fstime;
/*     */   private String msg;
/*     */   
/*     */   public Date getFstime() {
/*  39 */     return this.fstime;
/*     */   }
/*     */   
/*     */   public void setFstime(Date fstime) {
/*  43 */     this.fstime = fstime;
/*     */   }
/*     */   
/*     */   public String getMsg() {
/*  47 */     return this.msg;
/*     */   }
/*     */   
/*     */   public void setMsg(String msg) {
/*  51 */     this.msg = msg;
/*     */   }
/*     */   
/*     */   public String getFlag() {
/*  55 */     return this.flag;
/*     */   }
/*     */   
/*     */   public void setFlag(String flag) {
/*  59 */     this.flag = flag;
/*     */   }
/*     */   
/*     */   public String getProjid() {
/*  63 */     return this.projid;
/*     */   }
/*     */   
/*     */   public void setProjid(String projid) {
/*  67 */     this.projid = projid;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Ygsj() {}
/*     */ 
/*     */   
/*     */   public Ygsj(Long yg001) {
/*  76 */     this.yg001 = yg001;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Ygsj(Long yg001, Long aac001, Long aaz001, String aaa121, String functionid, String syncstatus, String systemid, String fromdata, String eae024, String dataversion, String blhj, String phasecode, String infotype, Date time, String projid) {
/*  84 */     this.yg001 = yg001;
/*  85 */     this.aac001 = aac001;
/*  86 */     this.aaz001 = aaz001;
/*  87 */     this.aaa121 = aaa121;
/*  88 */     this.functionid = functionid;
/*  89 */     this.syncstatus = syncstatus;
/*  90 */     this.systemid = systemid;
/*  91 */     this.fromdata = fromdata;
/*  92 */     this.eae024 = eae024;
/*  93 */     this.dataversion = dataversion;
/*  94 */     this.blhj = blhj;
/*  95 */     this.phasecode = phasecode;
/*  96 */     this.infotype = infotype;
/*  97 */     this.time = time;
/*  98 */     this.projid = projid;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Long getYg001() {
/* 104 */     return this.yg001;
/*     */   }
/*     */   
/*     */   public void setYg001(Long yg001) {
/* 108 */     this.yg001 = yg001;
/*     */   }
/*     */   
/*     */   public Long getAac001() {
/* 112 */     return this.aac001;
/*     */   }
/*     */   
/*     */   public void setAac001(Long aac001) {
/* 116 */     this.aac001 = aac001;
/*     */   }
/*     */   
/*     */   public Long getAaz001() {
/* 120 */     return this.aaz001;
/*     */   }
/*     */   
/*     */   public void setAaz001(Long aaz001) {
/* 124 */     this.aaz001 = aaz001;
/*     */   }
/*     */   
/*     */   public String getAaa121() {
/* 128 */     return this.aaa121;
/*     */   }
/*     */   
/*     */   public void setAaa121(String aaa121) {
/* 132 */     this.aaa121 = aaa121;
/*     */   }
/*     */   
/*     */   public String getFunctionid() {
/* 136 */     return this.functionid;
/*     */   }
/*     */   
/*     */   public void setFunctionid(String functionid) {
/* 140 */     this.functionid = functionid;
/*     */   }
/*     */   
/*     */   public String getSyncstatus() {
/* 144 */     return this.syncstatus;
/*     */   }
/*     */   
/*     */   public void setSyncstatus(String syncstatus) {
/* 148 */     this.syncstatus = syncstatus;
/*     */   }
/*     */   
/*     */   public String getSystemid() {
/* 152 */     return this.systemid;
/*     */   }
/*     */   
/*     */   public void setSystemid(String systemid) {
/* 156 */     this.systemid = systemid;
/*     */   }
/*     */   
/*     */   public String getFromdata() {
/* 160 */     return this.fromdata;
/*     */   }
/*     */   
/*     */   public void setFromdata(String fromdata) {
/* 164 */     this.fromdata = fromdata;
/*     */   }
/*     */   
/*     */   public String getEae024() {
/* 168 */     return this.eae024;
/*     */   }
/*     */   
/*     */   public void setEae024(String eae024) {
/* 172 */     this.eae024 = eae024;
/*     */   }
/*     */   
/*     */   public String getDataversion() {
/* 176 */     return this.dataversion;
/*     */   }
/*     */   
/*     */   public void setDataversion(String dataversion) {
/* 180 */     this.dataversion = dataversion;
/*     */   }
/*     */   
/*     */   public String getBlhj() {
/* 184 */     return this.blhj;
/*     */   }
/*     */   
/*     */   public void setBlhj(String blhj) {
/* 188 */     this.blhj = blhj;
/*     */   }
/*     */   
/*     */   public String getPhasecode() {
/* 192 */     return this.phasecode;
/*     */   }
/*     */   
/*     */   public void setPhasecode(String phasecode) {
/* 196 */     this.phasecode = phasecode;
/*     */   }
/*     */   
/*     */   public String getInfotype() {
/* 200 */     return this.infotype;
/*     */   }
/*     */   
/*     */   public void setInfotype(String infotype) {
/* 204 */     this.infotype = infotype;
/*     */   }
/*     */   
/*     */   public Date getTime() {
/* 208 */     return this.time;
/*     */   }
/*     */   
/*     */   public void setTime(Date time) {
/* 212 */     this.time = time;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\common\entity\Ygsj.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
