/*     */ package WEB.com.insigma.siis.local.business.finance.bs;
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
/*     */ 
/*     */ 
/*     */ public class U8DTO
/*     */   implements Serializable
/*     */ {
/*     */   private int iperiod;
/*  21 */   private String csign = "璁?;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  26 */   private int isignseq = 1;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private int ino_id;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private int inid;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private Date dbill_date;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private int idoc;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private String cbill;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private String cdigest;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private String ccode;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  66 */   private double md = 0.0D;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  71 */   private double mc = 0.0D;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private String cn_id;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private Date dt_date;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private String cdept_id;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private String ccus_id;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private String csup_id;
/*     */ 
/*     */ 
/*     */   
/*     */   private String citem_id;
/*     */ 
/*     */ 
/*     */   
/*     */   private String citem_class;
/*     */ 
/*     */ 
/*     */   
/*     */   private String csettle;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getIperiod() {
/* 114 */     return this.iperiod;
/*     */   }
/*     */   
/*     */   public void setIperiod(int iperiod) {
/* 118 */     this.iperiod = iperiod;
/*     */   }
/*     */   
/*     */   public String getCsign() {
/* 122 */     return this.csign;
/*     */   }
/*     */   
/*     */   public void setCsign(String csign) {
/* 126 */     this.csign = csign;
/*     */   }
/*     */   
/*     */   public int getIsignseq() {
/* 130 */     return this.isignseq;
/*     */   }
/*     */   
/*     */   public void setIsignseq(int isignseq) {
/* 134 */     this.isignseq = isignseq;
/*     */   }
/*     */   
/*     */   public int getIno_id() {
/* 138 */     return this.ino_id;
/*     */   }
/*     */   
/*     */   public void setIno_id(int ino_id) {
/* 142 */     this.ino_id = ino_id;
/*     */   }
/*     */   
/*     */   public int getInid() {
/* 146 */     return this.inid;
/*     */   }
/*     */   
/*     */   public void setInid(int inid) {
/* 150 */     this.inid = inid;
/*     */   }
/*     */   
/*     */   public Date getDbill_date() {
/* 154 */     return this.dbill_date;
/*     */   }
/*     */   
/*     */   public void setDbill_date(Date dbill_date) {
/* 158 */     this.dbill_date = dbill_date;
/*     */   }
/*     */   
/*     */   public int getIdoc() {
/* 162 */     return this.idoc;
/*     */   }
/*     */   
/*     */   public void setIdoc(int idoc) {
/* 166 */     this.idoc = idoc;
/*     */   }
/*     */   
/*     */   public String getCbill() {
/* 170 */     return this.cbill;
/*     */   }
/*     */   
/*     */   public void setCbill(String cbill) {
/* 174 */     this.cbill = cbill;
/*     */   }
/*     */   
/*     */   public String getCdigest() {
/* 178 */     return this.cdigest;
/*     */   }
/*     */   
/*     */   public void setCdigest(String cdigest) {
/* 182 */     this.cdigest = cdigest;
/*     */   }
/*     */   
/*     */   public String getCcode() {
/* 186 */     return this.ccode;
/*     */   }
/*     */   
/*     */   public void setCcode(String ccode) {
/* 190 */     this.ccode = ccode;
/*     */   }
/*     */   
/*     */   public double getMd() {
/* 194 */     return this.md;
/*     */   }
/*     */   
/*     */   public void setMd(double md) {
/* 198 */     this.md = md;
/*     */   }
/*     */   
/*     */   public double getMc() {
/* 202 */     return this.mc;
/*     */   }
/*     */   
/*     */   public void setMc(double mc) {
/* 206 */     this.mc = mc;
/*     */   }
/*     */   
/*     */   public String getCn_id() {
/* 210 */     return this.cn_id;
/*     */   }
/*     */   
/*     */   public void setCn_id(String cn_id) {
/* 214 */     this.cn_id = cn_id;
/*     */   }
/*     */   
/*     */   public Date getDt_date() {
/* 218 */     return this.dt_date;
/*     */   }
/*     */   
/*     */   public void setDt_date(Date dt_date) {
/* 222 */     this.dt_date = dt_date;
/*     */   }
/*     */   
/*     */   public String getCdept_id() {
/* 226 */     return this.cdept_id;
/*     */   }
/*     */   
/*     */   public void setCdept_id(String cdept_id) {
/* 230 */     this.cdept_id = cdept_id;
/*     */   }
/*     */   
/*     */   public String getCcus_id() {
/* 234 */     return this.ccus_id;
/*     */   }
/*     */   
/*     */   public void setCcus_id(String ccus_id) {
/* 238 */     this.ccus_id = ccus_id;
/*     */   }
/*     */   
/*     */   public String getCsup_id() {
/* 242 */     return this.csup_id;
/*     */   }
/*     */   
/*     */   public void setCsup_id(String csup_id) {
/* 246 */     this.csup_id = csup_id;
/*     */   }
/*     */   
/*     */   public String getCitem_id() {
/* 250 */     return this.citem_id;
/*     */   }
/*     */   
/*     */   public void setCitem_id(String citem_id) {
/* 254 */     this.citem_id = citem_id;
/*     */   }
/*     */   
/*     */   public String getCitem_class() {
/* 258 */     return this.citem_class;
/*     */   }
/*     */   
/*     */   public void setCitem_class(String citem_class) {
/* 262 */     this.citem_class = citem_class;
/*     */   }
/*     */   
/*     */   public String getCsettle() {
/* 266 */     return this.csettle;
/*     */   }
/*     */   
/*     */   public void setCsettle(String csettle) {
/* 270 */     this.csettle = csettle;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\finance\bs\U8DTO.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
