/*     */ package WEB.com.insigma.siis.local.business.ygzwutil.bs;
/*     */ 
/*     */ import com.insigma.siis.local.business.ygzwutil.entity.PreAccept;
/*     */ import com.insigma.siis.local.business.ygzwutil.entity.PreApasinfo;
/*     */ import com.insigma.siis.local.business.ygzwutil.entity.PreAttr;
/*     */ import com.insigma.siis.local.business.ygzwutil.entity.PreCommForm;
/*     */ import com.insigma.siis.local.business.ygzwutil.entity.PreNode;
/*     */ import com.insigma.siis.local.business.ygzwutil.entity.PrePhase;
/*     */ import com.insigma.siis.local.business.ygzwutil.entity.PreTake;
/*     */ import com.insigma.siis.local.business.ygzwutil.entity.PreTransact;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class YgzwDTO
/*     */ {
/*     */   private String projid;
/*     */   private String uid;
/*     */   private String aaa121;
/*     */   private String aac001;
/*     */   private String aaz001;
/*     */   private Long ywlsh;
/*     */   private String qlsxmc;
/*     */   private String ywbdmc;
/*     */   private String blhj;
/*     */   private String qlsxbm;
/*     */   private String systemid;
/*     */   private String phaseCode;
/*     */   private String syncStatus;
/*     */   private String clid;
/*     */   private String clsqmc;
/*     */   private String ayg002;
/*     */   private String ayg004;
/*     */   private String functionid;
/*     */   private String fromdata;
/*     */   private String eae024;
/*     */   private String ayg006;
/*     */   private String ssorgcode;
/*     */   private String dataversion;
/*     */   private String infotype;
/*     */   private String flagsx;
/*     */   private String unid;
/*     */   private String extend;
/*     */   private PrePhase prephase;
/*     */   private PreApasinfo preApasinfo;
/*     */   private PreAccept preaccept;
/*     */   private PreAttr preattr;
/*     */   private PreCommForm precommform;
/*     */   private PreNode prenode;
/*     */   private PreTransact pretransact;
/*     */   private String ayg008;
/*     */   private PreTake pretake;
/*     */   private String yg001;
/*     */   
/*     */   public String getYg001() {
/*  55 */     return this.yg001;
/*     */   }
/*     */   public void setYg001(String yg001) {
/*  58 */     this.yg001 = yg001;
/*     */   }
/*     */   public PreNode getPrenode() {
/*  61 */     return this.prenode;
/*     */   }
/*     */   public void setPrenode(PreNode prenode) {
/*  64 */     this.prenode = prenode;
/*     */   }
/*     */   public PreCommForm getPrecommform() {
/*  67 */     return this.precommform;
/*     */   }
/*     */   public void setPrecommform(PreCommForm precommform) {
/*  70 */     this.precommform = precommform;
/*     */   }
/*     */   public PreApasinfo getPreApasinfo() {
/*  73 */     return this.preApasinfo;
/*     */   }
/*     */   public void setPreApasinfo(PreApasinfo preApasinfo) {
/*  76 */     this.preApasinfo = preApasinfo;
/*     */   }
/*     */   public String getUnid() {
/*  79 */     return this.unid;
/*     */   }
/*     */   public void setUnid(String unid) {
/*  82 */     this.unid = unid;
/*     */   }
/*     */   public String getAyg006() {
/*  85 */     return this.ayg006;
/*     */   }
/*     */   public void setAyg006(String ayg006) {
/*  88 */     this.ayg006 = ayg006;
/*     */   }
/*     */   public String getAyg002() {
/*  91 */     return this.ayg002;
/*     */   }
/*     */   public void setAyg002(String ayg002) {
/*  94 */     this.ayg002 = ayg002;
/*     */   }
/*     */   public String getFunctionid() {
/*  97 */     return this.functionid;
/*     */   }
/*     */   public void setFunctionid(String functionid) {
/* 100 */     this.functionid = functionid;
/*     */   }
/*     */   public String getFromdata() {
/* 103 */     return this.fromdata;
/*     */   }
/*     */   public void setFromdata(String fromdata) {
/* 106 */     this.fromdata = fromdata;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public String getClid() {
/* 112 */     return this.clid;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setClid(String clid) {
/* 118 */     this.clid = clid;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public String getClsqmc() {
/* 124 */     return this.clsqmc;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setClsqmc(String clsqmc) {
/* 130 */     this.clsqmc = clsqmc;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public String getSyncStatus() {
/* 136 */     return this.syncStatus;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setSyncStatus(String syncStatus) {
/* 142 */     this.syncStatus = syncStatus;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public String getSystemid() {
/* 148 */     return this.systemid;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setSystemid(String systemid) {
/* 154 */     this.systemid = systemid;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public String getPhaseCode() {
/* 160 */     return this.phaseCode;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setPhaseCode(String phaseCode) {
/* 166 */     this.phaseCode = phaseCode;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public String getProjid() {
/* 172 */     return this.projid;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setProjid(String projid) {
/* 178 */     this.projid = projid;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public String getAaa121() {
/* 184 */     return this.aaa121;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setAaa121(String aaa121) {
/* 190 */     this.aaa121 = aaa121;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public String getAac001() {
/* 196 */     return this.aac001;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setAac001(String aac001) {
/* 202 */     this.aac001 = aac001;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Long getYwlsh() {
/* 208 */     return this.ywlsh;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setYwlsh(Long ywlsh) {
/* 214 */     this.ywlsh = ywlsh;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public String getQlsxmc() {
/* 220 */     return this.qlsxmc;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setQlsxmc(String qlsxmc) {
/* 226 */     this.qlsxmc = qlsxmc;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public String getYwbdmc() {
/* 232 */     return this.ywbdmc;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setYwbdmc(String ywbdmc) {
/* 238 */     this.ywbdmc = ywbdmc;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public String getBlhj() {
/* 244 */     return this.blhj;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setBlhj(String blhj) {
/* 250 */     this.blhj = blhj;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public String getQlsxbm() {
/* 256 */     return this.qlsxbm;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setQlsxbm(String qlsxbm) {
/* 262 */     this.qlsxbm = qlsxbm;
/*     */   }
/*     */   public String getEae024() {
/* 265 */     return this.eae024;
/*     */   }
/*     */   public void setEae024(String eae024) {
/* 268 */     this.eae024 = eae024;
/*     */   }
/*     */   public String getUid() {
/* 271 */     return this.uid;
/*     */   }
/*     */   public void setUid(String uid) {
/* 274 */     this.uid = uid;
/*     */   }
/*     */   public String getAyg004() {
/* 277 */     return this.ayg004;
/*     */   }
/*     */   public void setAyg004(String ayg004) {
/* 280 */     this.ayg004 = ayg004;
/*     */   }
/*     */   public PrePhase getPrephase() {
/* 283 */     return this.prephase;
/*     */   }
/*     */   public void setPrephase(PrePhase prephase) {
/* 286 */     this.prephase = prephase;
/*     */   }
/*     */   public PreAccept getPreaccept() {
/* 289 */     return this.preaccept;
/*     */   }
/*     */   public void setPreaccept(PreAccept preaccept) {
/* 292 */     this.preaccept = preaccept;
/*     */   }
/*     */   public PreAttr getPreattr() {
/* 295 */     return this.preattr;
/*     */   }
/*     */   public void setPreattr(PreAttr preattr) {
/* 298 */     this.preattr = preattr;
/*     */   }
/*     */   public PreTransact getPretransact() {
/* 301 */     return this.pretransact;
/*     */   }
/*     */   public void setPretransact(PreTransact pretransact) {
/* 304 */     this.pretransact = pretransact;
/*     */   }
/*     */   public String getAyg008() {
/* 307 */     return this.ayg008;
/*     */   }
/*     */   public void setAyg008(String ayg008) {
/* 310 */     this.ayg008 = ayg008;
/*     */   }
/*     */   public String getSsorgcode() {
/* 313 */     return this.ssorgcode;
/*     */   }
/*     */   public void setSsorgcode(String ssorgcode) {
/* 316 */     this.ssorgcode = ssorgcode;
/*     */   }
/*     */   public String getExtend() {
/* 319 */     return this.extend;
/*     */   }
/*     */   public void setExtend(String extend) {
/* 322 */     this.extend = extend;
/*     */   }
/*     */   public String getDataversion() {
/* 325 */     return this.dataversion;
/*     */   }
/*     */   public void setDataversion(String dataversion) {
/* 328 */     this.dataversion = dataversion;
/*     */   }
/*     */   public String getFlagsx() {
/* 331 */     return this.flagsx;
/*     */   }
/*     */   public void setFlagsx(String flagsx) {
/* 334 */     this.flagsx = flagsx;
/*     */   }
/*     */   public String getAaz001() {
/* 337 */     return this.aaz001;
/*     */   }
/*     */   public void setAaz001(String aaz001) {
/* 340 */     this.aaz001 = aaz001;
/*     */   }
/*     */   public PreTake getPretake() {
/* 343 */     return this.pretake;
/*     */   }
/*     */   public void setPretake(PreTake pretake) {
/* 346 */     this.pretake = pretake;
/*     */   }
/*     */   public String getInfotype() {
/* 349 */     return this.infotype;
/*     */   }
/*     */   public void setInfotype(String infotype) {
/* 352 */     this.infotype = infotype;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\ygzwutil\bs\YgzwDTO.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
