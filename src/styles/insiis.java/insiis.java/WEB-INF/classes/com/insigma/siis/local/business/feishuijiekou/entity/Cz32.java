/*     */ package WEB.com.insigma.siis.local.business.feishuijiekou.entity;
/*     */ 
/*     */ import java.io.Serializable;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class Cz32
/*     */   implements Serializable
/*     */ {
/*     */   private Long tradeid;
/*     */   private String noticeno;
/*     */   private String channelno;
/*     */   private String originalnoticeno;
/*     */   private String checkcode;
/*     */   private String paylistno;
/*     */   private String payno;
/*     */   private String certificateno;
/*     */   private String ywcode;
/*     */   private String tradecode;
/*     */   private String tradename;
/*     */   private String waycode;
/*     */   private String wayname;
/*     */   private String tradeno;
/*     */   private String tradedate;
/*     */   private Double paymoney;
/*     */   private Long paydate;
/*     */   private Long paytime;
/*     */   
/*     */   public Cz32() {}
/*     */   
/*     */   public Cz32(Long tradeid) {
/*  34 */     this.tradeid = tradeid;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Cz32(Long tradeid, String noticeno, String channelno, String originalnoticeno, String checkcode, String paylistno, String payno, String certificateno, String ywcode, String tradecode, String tradename, String waycode, String wayname, String tradeno, String tradedate, Double paymoney, Long paydate, Long paytime) {
/*  44 */     this.tradeid = tradeid;
/*  45 */     this.noticeno = noticeno;
/*  46 */     this.channelno = channelno;
/*  47 */     this.originalnoticeno = originalnoticeno;
/*  48 */     this.checkcode = checkcode;
/*  49 */     this.paylistno = paylistno;
/*  50 */     this.payno = payno;
/*  51 */     this.certificateno = certificateno;
/*  52 */     this.ywcode = ywcode;
/*  53 */     this.tradecode = tradecode;
/*  54 */     this.tradename = tradename;
/*  55 */     this.waycode = waycode;
/*  56 */     this.wayname = wayname;
/*  57 */     this.tradeno = tradeno;
/*  58 */     this.tradedate = tradedate;
/*  59 */     this.paymoney = paymoney;
/*  60 */     this.paydate = paydate;
/*  61 */     this.paytime = paytime;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Long getTradeid() {
/*  67 */     return this.tradeid;
/*     */   }
/*     */   
/*     */   public void setTradeid(Long tradeid) {
/*  71 */     this.tradeid = tradeid;
/*     */   }
/*     */   
/*     */   public String getNoticeno() {
/*  75 */     return this.noticeno;
/*     */   }
/*     */   
/*     */   public void setNoticeno(String noticeno) {
/*  79 */     this.noticeno = noticeno;
/*     */   }
/*     */   
/*     */   public String getChannelno() {
/*  83 */     return this.channelno;
/*     */   }
/*     */   
/*     */   public void setChannelno(String channelno) {
/*  87 */     this.channelno = channelno;
/*     */   }
/*     */   
/*     */   public String getOriginalnoticeno() {
/*  91 */     return this.originalnoticeno;
/*     */   }
/*     */   
/*     */   public void setOriginalnoticeno(String originalnoticeno) {
/*  95 */     this.originalnoticeno = originalnoticeno;
/*     */   }
/*     */   
/*     */   public String getCheckcode() {
/*  99 */     return this.checkcode;
/*     */   }
/*     */   
/*     */   public void setCheckcode(String checkcode) {
/* 103 */     this.checkcode = checkcode;
/*     */   }
/*     */   
/*     */   public String getPaylistno() {
/* 107 */     return this.paylistno;
/*     */   }
/*     */   
/*     */   public void setPaylistno(String paylistno) {
/* 111 */     this.paylistno = paylistno;
/*     */   }
/*     */   
/*     */   public String getPayno() {
/* 115 */     return this.payno;
/*     */   }
/*     */   
/*     */   public void setPayno(String payno) {
/* 119 */     this.payno = payno;
/*     */   }
/*     */   
/*     */   public String getCertificateno() {
/* 123 */     return this.certificateno;
/*     */   }
/*     */   
/*     */   public void setCertificateno(String certificateno) {
/* 127 */     this.certificateno = certificateno;
/*     */   }
/*     */   
/*     */   public String getYwcode() {
/* 131 */     return this.ywcode;
/*     */   }
/*     */   
/*     */   public void setYwcode(String ywcode) {
/* 135 */     this.ywcode = ywcode;
/*     */   }
/*     */   
/*     */   public String getTradecode() {
/* 139 */     return this.tradecode;
/*     */   }
/*     */   
/*     */   public void setTradecode(String tradecode) {
/* 143 */     this.tradecode = tradecode;
/*     */   }
/*     */   
/*     */   public String getTradename() {
/* 147 */     return this.tradename;
/*     */   }
/*     */   
/*     */   public void setTradename(String tradename) {
/* 151 */     this.tradename = tradename;
/*     */   }
/*     */   
/*     */   public String getWaycode() {
/* 155 */     return this.waycode;
/*     */   }
/*     */   
/*     */   public void setWaycode(String waycode) {
/* 159 */     this.waycode = waycode;
/*     */   }
/*     */   
/*     */   public String getWayname() {
/* 163 */     return this.wayname;
/*     */   }
/*     */   
/*     */   public void setWayname(String wayname) {
/* 167 */     this.wayname = wayname;
/*     */   }
/*     */   
/*     */   public String getTradeno() {
/* 171 */     return this.tradeno;
/*     */   }
/*     */   
/*     */   public void setTradeno(String tradeno) {
/* 175 */     this.tradeno = tradeno;
/*     */   }
/*     */   
/*     */   public String getTradedate() {
/* 179 */     return this.tradedate;
/*     */   }
/*     */   
/*     */   public void setTradedate(String tradedate) {
/* 183 */     this.tradedate = tradedate;
/*     */   }
/*     */   
/*     */   public Double getPaymoney() {
/* 187 */     return this.paymoney;
/*     */   }
/*     */   
/*     */   public void setPaymoney(Double paymoney) {
/* 191 */     this.paymoney = paymoney;
/*     */   }
/*     */   
/*     */   public Long getPaydate() {
/* 195 */     return this.paydate;
/*     */   }
/*     */   
/*     */   public void setPaydate(Long paydate) {
/* 199 */     this.paydate = paydate;
/*     */   }
/*     */   
/*     */   public Long getPaytime() {
/* 203 */     return this.paytime;
/*     */   }
/*     */   
/*     */   public void setPaytime(Long paytime) {
/* 207 */     this.paytime = paytime;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\feishuijiekou\entity\Cz32.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
