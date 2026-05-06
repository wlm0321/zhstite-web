/*     */ package WEB.com.insigma.siis.local.business.finance.bs;
/*     */ 
/*     */ import java.io.Serializable;
/*     */ import java.util.Date;
/*     */ 
/*     */ 
/*     */ public class FinancePayDTO
/*     */   implements Serializable
/*     */ {
/*     */   private Long ezd001;
/*     */   private String transno;
/*     */   private String transcode;
/*     */   private Date transdate;
/*     */   private Date procdate;
/*     */   private String receaccname;
/*     */   private String recebankacc;
/*     */   private String recebanknodename;
/*     */   private String recebanknodecode;
/*     */   private Double money;
/*     */   private String remark;
/*     */   private String balanceproject;
/*     */   private String paymenttype;
/*     */   private String isend;
/*     */   private String resultcode;
/*     */   private String resultinfo;
/*     */   private String vouno;
/*     */   private String eae024;
/*     */   private String eae124;
/*     */   private Date eae125;
/*     */   private Long opseno;
/*     */   private String ead185;
/*     */   private String ezd001s;
/*     */   private String checked;
/*     */   private String aac003;
/*     */   private String aae135;
/*     */   private String aae008;
/*     */   private String aae009;
/*     */   private String aae010;
/*     */   private String ead001;
/*     */   private String begin;
/*     */   private String end;
/*     */   private String bsb001;
/*     */   private String aaz030;
/*     */   private String bac043;
/*     */   private String bac046;
/*     */   private String bankno;
/*     */   private String sbno;
/*     */   private String payno;
/*     */   private String payname;
/*     */   private String dealdate;
/*     */   
/*     */   public String getEad185() {
/*  53 */     return this.ead185;
/*     */   }
/*     */   public void setEad185(String ead185) {
/*  56 */     this.ead185 = ead185;
/*     */   }
/*     */   public Long getEzd001() {
/*  59 */     return this.ezd001;
/*     */   }
/*     */   public void setEzd001(Long ezd001) {
/*  62 */     this.ezd001 = ezd001;
/*     */   }
/*     */   public String getTransno() {
/*  65 */     return this.transno;
/*     */   }
/*     */   public void setTransno(String transno) {
/*  68 */     this.transno = transno;
/*     */   }
/*     */   public String getTranscode() {
/*  71 */     return this.transcode;
/*     */   }
/*     */   public void setTranscode(String transcode) {
/*  74 */     this.transcode = transcode;
/*     */   }
/*     */   public Date getTransdate() {
/*  77 */     return this.transdate;
/*     */   }
/*     */   public void setTransdate(Date transdate) {
/*  80 */     this.transdate = transdate;
/*     */   }
/*     */   public Date getProcdate() {
/*  83 */     return this.procdate;
/*     */   }
/*     */   public void setProcdate(Date procdate) {
/*  86 */     this.procdate = procdate;
/*     */   }
/*     */   public String getReceaccname() {
/*  89 */     return this.receaccname;
/*     */   }
/*     */   public void setReceaccname(String receaccname) {
/*  92 */     this.receaccname = receaccname;
/*     */   }
/*     */   public String getRecebankacc() {
/*  95 */     return this.recebankacc;
/*     */   }
/*     */   public void setRecebankacc(String recebankacc) {
/*  98 */     this.recebankacc = recebankacc;
/*     */   }
/*     */   public String getRecebanknodename() {
/* 101 */     return this.recebanknodename;
/*     */   }
/*     */   public void setRecebanknodename(String recebanknodename) {
/* 104 */     this.recebanknodename = recebanknodename;
/*     */   }
/*     */   public String getRecebanknodecode() {
/* 107 */     return this.recebanknodecode;
/*     */   }
/*     */   public void setRecebanknodecode(String recebanknodecode) {
/* 110 */     this.recebanknodecode = recebanknodecode;
/*     */   }
/*     */   public Double getMoney() {
/* 113 */     return this.money;
/*     */   }
/*     */   public void setMoney(Double money) {
/* 116 */     this.money = money;
/*     */   }
/*     */   public String getRemark() {
/* 119 */     return this.remark;
/*     */   }
/*     */   public void setRemark(String remark) {
/* 122 */     this.remark = remark;
/*     */   }
/*     */   public String getBalanceproject() {
/* 125 */     return this.balanceproject;
/*     */   }
/*     */   public void setBalanceproject(String balanceproject) {
/* 128 */     this.balanceproject = balanceproject;
/*     */   }
/*     */   public String getPaymenttype() {
/* 131 */     return this.paymenttype;
/*     */   }
/*     */   public void setPaymenttype(String paymenttype) {
/* 134 */     this.paymenttype = paymenttype;
/*     */   }
/*     */   public String getIsend() {
/* 137 */     return this.isend;
/*     */   }
/*     */   public void setIsend(String isend) {
/* 140 */     this.isend = isend;
/*     */   }
/*     */   public String getResultcode() {
/* 143 */     return this.resultcode;
/*     */   }
/*     */   public void setResultcode(String resultcode) {
/* 146 */     this.resultcode = resultcode;
/*     */   }
/*     */   public String getResultinfo() {
/* 149 */     return this.resultinfo;
/*     */   }
/*     */   public void setResultinfo(String resultinfo) {
/* 152 */     this.resultinfo = resultinfo;
/*     */   }
/*     */   public String getVouno() {
/* 155 */     return this.vouno;
/*     */   }
/*     */   public void setVouno(String vouno) {
/* 158 */     this.vouno = vouno;
/*     */   }
/*     */   public String getEae024() {
/* 161 */     return this.eae024;
/*     */   }
/*     */   public void setEae024(String eae024) {
/* 164 */     this.eae024 = eae024;
/*     */   }
/*     */   public String getEae124() {
/* 167 */     return this.eae124;
/*     */   }
/*     */   public void setEae124(String eae124) {
/* 170 */     this.eae124 = eae124;
/*     */   }
/*     */   public Date getEae125() {
/* 173 */     return this.eae125;
/*     */   }
/*     */   public void setEae125(Date eae125) {
/* 176 */     this.eae125 = eae125;
/*     */   }
/*     */   public Long getOpseno() {
/* 179 */     return this.opseno;
/*     */   }
/*     */   public void setOpseno(Long opseno) {
/* 182 */     this.opseno = opseno;
/*     */   }
/*     */   public String getEzd001s() {
/* 185 */     return this.ezd001s;
/*     */   }
/*     */   public void setEzd001s(String ezd001s) {
/* 188 */     this.ezd001s = ezd001s;
/*     */   }
/*     */   public String getChecked() {
/* 191 */     return this.checked;
/*     */   }
/*     */   public void setChecked(String checked) {
/* 194 */     this.checked = checked;
/*     */   }
/*     */   public String getAac003() {
/* 197 */     return this.aac003;
/*     */   }
/*     */   public void setAac003(String aac003) {
/* 200 */     this.aac003 = aac003;
/*     */   }
/*     */   public String getAae135() {
/* 203 */     return this.aae135;
/*     */   }
/*     */   public void setAae135(String aae135) {
/* 206 */     this.aae135 = aae135;
/*     */   }
/*     */   public String getAae008() {
/* 209 */     return this.aae008;
/*     */   }
/*     */   public void setAae008(String aae008) {
/* 212 */     this.aae008 = aae008;
/*     */   }
/*     */   public String getAae009() {
/* 215 */     return this.aae009;
/*     */   }
/*     */   public void setAae009(String aae009) {
/* 218 */     this.aae009 = aae009;
/*     */   }
/*     */   public String getAae010() {
/* 221 */     return this.aae010;
/*     */   }
/*     */   public void setAae010(String aae010) {
/* 224 */     this.aae010 = aae010;
/*     */   }
/*     */   public String getEad001() {
/* 227 */     return this.ead001;
/*     */   }
/*     */   public void setEad001(String ead001) {
/* 230 */     this.ead001 = ead001;
/*     */   }
/*     */   public String getBegin() {
/* 233 */     return this.begin;
/*     */   }
/*     */   public void setBegin(String begin) {
/* 236 */     this.begin = begin;
/*     */   }
/*     */   public String getEnd() {
/* 239 */     return this.end;
/*     */   }
/*     */   public void setEnd(String end) {
/* 242 */     this.end = end;
/*     */   }
/*     */   public String getBsb001() {
/* 245 */     return this.bsb001;
/*     */   }
/*     */   public void setBsb001(String bsb001) {
/* 248 */     this.bsb001 = bsb001;
/*     */   }
/*     */   public String getAaz030() {
/* 251 */     return this.aaz030;
/*     */   }
/*     */   public void setAaz030(String aaz030) {
/* 254 */     this.aaz030 = aaz030;
/*     */   }
/*     */   public String getBac043() {
/* 257 */     return this.bac043;
/*     */   }
/*     */   public void setBac043(String bac043) {
/* 260 */     this.bac043 = bac043;
/*     */   }
/*     */   public String getBac046() {
/* 263 */     return this.bac046;
/*     */   }
/*     */   public void setBac046(String bac046) {
/* 266 */     this.bac046 = bac046;
/*     */   }
/*     */   public String getBankno() {
/* 269 */     return this.bankno;
/*     */   }
/*     */   public void setBankno(String bankno) {
/* 272 */     this.bankno = bankno;
/*     */   }
/*     */   public String getSbno() {
/* 275 */     return this.sbno;
/*     */   }
/*     */   public void setSbno(String sbno) {
/* 278 */     this.sbno = sbno;
/*     */   }
/*     */   public String getPayno() {
/* 281 */     return this.payno;
/*     */   }
/*     */   public void setPayno(String payno) {
/* 284 */     this.payno = payno;
/*     */   }
/*     */   public String getPayname() {
/* 287 */     return this.payname;
/*     */   }
/*     */   public void setPayname(String payname) {
/* 290 */     this.payname = payname;
/*     */   }
/*     */   public String getDealdate() {
/* 293 */     return this.dealdate;
/*     */   }
/*     */   public void setDealdate(String dealdate) {
/* 296 */     this.dealdate = dealdate;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\finance\bs\FinancePayDTO.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
