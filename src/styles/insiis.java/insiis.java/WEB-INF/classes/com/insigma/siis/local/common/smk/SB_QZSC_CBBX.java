/*     */ package WEB.com.insigma.siis.local.common.smk;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class SB_QZSC_CBBX
/*     */   implements Serializable
/*     */ {
/*     */   private static final long serialVersionUID = -6269156557002224935L;
/*     */   private Long xh;
/*     */   private String sbbh;
/*     */   private String dwbm;
/*     */   private String xzlb;
/*     */   private Date sccbsj;
/*     */   private Date bdsj;
/*     */   private String cbzt;
/*     */   private Double jfjs;
/*     */   private String czlx;
/*     */   private Date czsj;
/*     */   private String clbz;
/*     */   private Date clsj;
/*     */   private Long aaz002;
/*     */   
/*     */   public SB_QZSC_CBBX() {}
/*     */   
/*     */   public SB_QZSC_CBBX(Long xh, String sbbh, String dwbm, String xzlb) {
/*  44 */     this.xh = xh;
/*  45 */     this.sbbh = sbbh;
/*  46 */     this.dwbm = dwbm;
/*  47 */     this.xzlb = xzlb;
/*     */   }
/*     */ 
/*     */   
/*     */   public SB_QZSC_CBBX(Long xh, String sbbh, String dwbm, String xzlb, Date sccbsj, Date bdsj, String cbzt, Double jfjs, String czlx, Date czsj, String clbz, Date clsj, Long aaz002) {
/*  52 */     this.xh = xh;
/*  53 */     this.sbbh = sbbh;
/*  54 */     this.dwbm = dwbm;
/*  55 */     this.xzlb = xzlb;
/*  56 */     this.sccbsj = sccbsj;
/*  57 */     this.bdsj = bdsj;
/*  58 */     this.cbzt = cbzt;
/*  59 */     this.jfjs = jfjs;
/*  60 */     this.czlx = czlx;
/*  61 */     this.czsj = czsj;
/*  62 */     this.clbz = clbz;
/*  63 */     this.clsj = clsj;
/*  64 */     this.aaz002 = aaz002;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Long getXh() {
/*  71 */     return this.xh;
/*     */   }
/*     */   
/*     */   public void setXh(Long xh) {
/*  75 */     this.xh = xh;
/*     */   }
/*     */   
/*     */   public String getSbbh() {
/*  79 */     return this.sbbh;
/*     */   }
/*     */   
/*     */   public void setSbbh(String sbbh) {
/*  83 */     this.sbbh = sbbh;
/*     */   }
/*     */   
/*     */   public String getDwbm() {
/*  87 */     return this.dwbm;
/*     */   }
/*     */   
/*     */   public void setDwbm(String dwbm) {
/*  91 */     this.dwbm = dwbm;
/*     */   }
/*     */   
/*     */   public String getXzlb() {
/*  95 */     return this.xzlb;
/*     */   }
/*     */   
/*     */   public void setXzlb(String xzlb) {
/*  99 */     this.xzlb = xzlb;
/*     */   }
/*     */   
/*     */   public Date getSccbsj() {
/* 103 */     return this.sccbsj;
/*     */   }
/*     */   
/*     */   public void setSccbsj(Date sccbsj) {
/* 107 */     this.sccbsj = sccbsj;
/*     */   }
/*     */   
/*     */   public Date getBdsj() {
/* 111 */     return this.bdsj;
/*     */   }
/*     */   
/*     */   public void setBdsj(Date bdsj) {
/* 115 */     this.bdsj = bdsj;
/*     */   }
/*     */   
/*     */   public String getCbzt() {
/* 119 */     return this.cbzt;
/*     */   }
/*     */   
/*     */   public void setCbzt(String cbzt) {
/* 123 */     this.cbzt = cbzt;
/*     */   }
/*     */   
/*     */   public Double getJfjs() {
/* 127 */     return this.jfjs;
/*     */   }
/*     */   
/*     */   public void setJfjs(Double jfjs) {
/* 131 */     this.jfjs = jfjs;
/*     */   }
/*     */   
/*     */   public String getCzlx() {
/* 135 */     return this.czlx;
/*     */   }
/*     */   
/*     */   public void setCzlx(String czlx) {
/* 139 */     this.czlx = czlx;
/*     */   }
/*     */   
/*     */   public Date getCzsj() {
/* 143 */     return this.czsj;
/*     */   }
/*     */   
/*     */   public void setCzsj(Date czsj) {
/* 147 */     this.czsj = czsj;
/*     */   }
/*     */   
/*     */   public String getClbz() {
/* 151 */     return this.clbz;
/*     */   }
/*     */   
/*     */   public void setClbz(String clbz) {
/* 155 */     this.clbz = clbz;
/*     */   }
/*     */   
/*     */   public Date getClsj() {
/* 159 */     return this.clsj;
/*     */   }
/*     */   
/*     */   public void setClsj(Date clsj) {
/* 163 */     this.clsj = clsj;
/*     */   }
/*     */   
/*     */   public Long getAaz002() {
/* 167 */     return this.aaz002;
/*     */   }
/*     */   
/*     */   public void setAaz002(Long aaz002) {
/* 171 */     this.aaz002 = aaz002;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\common\smk\SB_QZSC_CBBX.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
