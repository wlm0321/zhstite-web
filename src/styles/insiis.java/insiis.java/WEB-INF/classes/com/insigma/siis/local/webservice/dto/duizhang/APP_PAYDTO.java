/*     */ package WEB.com.insigma.siis.local.webservice.dto.duizhang;
/*     */ 
/*     */ import com.insigma.siis.local.webservice.dto.duizhang.ProjectDTO;
/*     */ import java.util.List;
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
/*     */ public class APP_PAYDTO
/*     */ {
/*     */   private String REGICODE;
/*     */   private String NOTICENO;
/*     */   private String PAYLISTNO;
/*     */   private String CHANNELNO;
/*     */   private String ORIGINALNOTICENO;
/*     */   private String NOTICEDIS;
/*     */   private String PAYER;
/*     */   private String PAYERSFZ;
/*     */   private String MAKEDATE;
/*     */   private String MAKETIME;
/*     */   private String TOTALMONEY;
/*     */   private String YWCODE;
/*     */   private String ENTERCODE;
/*     */   private String ENTERNAME;
/*     */   private String ISTRUENAME;
/*     */   
/*     */   public String getREGICODE() {
/*  38 */     return this.REGICODE;
/*     */   } private String EXPIREDPAYDATE; private String EXPIREDPAYTIME; private String ISCOUNTOVERDUE; private String PRINTINFO; private String FJ1; private String FJCONTENT1; private String FJ2; private String FJCONTENT2; private String FJ3; private String FJCONTENT3; private String FJ4; private String FJCONTENT4; private String FJ5; private String FJCONTENT5; private List<ProjectDTO> PROJECT;
/*     */   public void setREGICODE(String regicode) {
/*  41 */     this.REGICODE = regicode;
/*     */   }
/*     */   public String getNOTICENO() {
/*  44 */     return this.NOTICENO;
/*     */   }
/*     */   public void setNOTICENO(String noticeno) {
/*  47 */     this.NOTICENO = noticeno;
/*     */   }
/*     */   public String getPAYLISTNO() {
/*  50 */     return this.PAYLISTNO;
/*     */   }
/*     */   public void setPAYLISTNO(String paylistno) {
/*  53 */     this.PAYLISTNO = paylistno;
/*     */   }
/*     */   public String getCHANNELNO() {
/*  56 */     return this.CHANNELNO;
/*     */   }
/*     */   public void setCHANNELNO(String channelno) {
/*  59 */     this.CHANNELNO = channelno;
/*     */   }
/*     */   public String getORIGINALNOTICENO() {
/*  62 */     return this.ORIGINALNOTICENO;
/*     */   }
/*     */   public void setORIGINALNOTICENO(String originalnoticeno) {
/*  65 */     this.ORIGINALNOTICENO = originalnoticeno;
/*     */   }
/*     */   public String getNOTICEDIS() {
/*  68 */     return this.NOTICEDIS;
/*     */   }
/*     */   public void setNOTICEDIS(String noticedis) {
/*  71 */     this.NOTICEDIS = noticedis;
/*     */   }
/*     */   public String getPAYER() {
/*  74 */     return this.PAYER;
/*     */   }
/*     */   public void setPAYER(String payer) {
/*  77 */     this.PAYER = payer;
/*     */   }
/*     */   public String getPAYERSFZ() {
/*  80 */     return this.PAYERSFZ;
/*     */   }
/*     */   public void setPAYERSFZ(String payersfz) {
/*  83 */     this.PAYERSFZ = payersfz;
/*     */   }
/*     */   public String getMAKEDATE() {
/*  86 */     return this.MAKEDATE;
/*     */   }
/*     */   public void setMAKEDATE(String makedate) {
/*  89 */     this.MAKEDATE = makedate;
/*     */   }
/*     */   public String getMAKETIME() {
/*  92 */     return this.MAKETIME;
/*     */   }
/*     */   public void setMAKETIME(String maketime) {
/*  95 */     this.MAKETIME = maketime;
/*     */   }
/*     */   public String getTOTALMONEY() {
/*  98 */     return this.TOTALMONEY;
/*     */   }
/*     */   public void setTOTALMONEY(String totalmoney) {
/* 101 */     this.TOTALMONEY = totalmoney;
/*     */   }
/*     */   public String getYWCODE() {
/* 104 */     return this.YWCODE;
/*     */   }
/*     */   public void setYWCODE(String ywcode) {
/* 107 */     this.YWCODE = ywcode;
/*     */   }
/*     */   public String getENTERCODE() {
/* 110 */     return this.ENTERCODE;
/*     */   }
/*     */   public void setENTERCODE(String entercode) {
/* 113 */     this.ENTERCODE = entercode;
/*     */   }
/*     */   public String getENTERNAME() {
/* 116 */     return this.ENTERNAME;
/*     */   }
/*     */   public void setENTERNAME(String entername) {
/* 119 */     this.ENTERNAME = entername;
/*     */   }
/*     */   public String getISTRUENAME() {
/* 122 */     return this.ISTRUENAME;
/*     */   }
/*     */   public void setISTRUENAME(String istruename) {
/* 125 */     this.ISTRUENAME = istruename;
/*     */   }
/*     */   public String getEXPIREDPAYDATE() {
/* 128 */     return this.EXPIREDPAYDATE;
/*     */   }
/*     */   public void setEXPIREDPAYDATE(String expiredpaydate) {
/* 131 */     this.EXPIREDPAYDATE = expiredpaydate;
/*     */   }
/*     */   public String getEXPIREDPAYTIME() {
/* 134 */     return this.EXPIREDPAYTIME;
/*     */   }
/*     */   public void setEXPIREDPAYTIME(String expiredpaytime) {
/* 137 */     this.EXPIREDPAYTIME = expiredpaytime;
/*     */   }
/*     */   public String getISCOUNTOVERDUE() {
/* 140 */     return this.ISCOUNTOVERDUE;
/*     */   }
/*     */   public void setISCOUNTOVERDUE(String iscountoverdue) {
/* 143 */     this.ISCOUNTOVERDUE = iscountoverdue;
/*     */   }
/*     */   public String getPRINTINFO() {
/* 146 */     return this.PRINTINFO;
/*     */   }
/*     */   public void setPRINTINFO(String printinfo) {
/* 149 */     this.PRINTINFO = printinfo;
/*     */   }
/*     */   public String getFJ1() {
/* 152 */     return this.FJ1;
/*     */   }
/*     */   public void setFJ1(String fj1) {
/* 155 */     this.FJ1 = fj1;
/*     */   }
/*     */   public String getFJCONTENT1() {
/* 158 */     return this.FJCONTENT1;
/*     */   }
/*     */   public void setFJCONTENT1(String fjcontent1) {
/* 161 */     this.FJCONTENT1 = fjcontent1;
/*     */   }
/*     */   public String getFJ2() {
/* 164 */     return this.FJ2;
/*     */   }
/*     */   public void setFJ2(String fj2) {
/* 167 */     this.FJ2 = fj2;
/*     */   }
/*     */   public String getFJCONTENT2() {
/* 170 */     return this.FJCONTENT2;
/*     */   }
/*     */   public void setFJCONTENT2(String fjcontent2) {
/* 173 */     this.FJCONTENT2 = fjcontent2;
/*     */   }
/*     */   public String getFJ3() {
/* 176 */     return this.FJ3;
/*     */   }
/*     */   public void setFJ3(String fj3) {
/* 179 */     this.FJ3 = fj3;
/*     */   }
/*     */   public String getFJCONTENT3() {
/* 182 */     return this.FJCONTENT3;
/*     */   }
/*     */   public void setFJCONTENT3(String fjcontent3) {
/* 185 */     this.FJCONTENT3 = fjcontent3;
/*     */   }
/*     */   public String getFJ4() {
/* 188 */     return this.FJ4;
/*     */   }
/*     */   public void setFJ4(String fj4) {
/* 191 */     this.FJ4 = fj4;
/*     */   }
/*     */   public String getFJCONTENT4() {
/* 194 */     return this.FJCONTENT4;
/*     */   }
/*     */   public void setFJCONTENT4(String fjcontent4) {
/* 197 */     this.FJCONTENT4 = fjcontent4;
/*     */   }
/*     */   public String getFJ5() {
/* 200 */     return this.FJ5;
/*     */   }
/*     */   public void setFJ5(String fj5) {
/* 203 */     this.FJ5 = fj5;
/*     */   }
/*     */   public String getFJCONTENT5() {
/* 206 */     return this.FJCONTENT5;
/*     */   }
/*     */   public void setFJCONTENT5(String fjcontent5) {
/* 209 */     this.FJCONTENT5 = fjcontent5;
/*     */   }
/*     */   public List<ProjectDTO> getPROJECT() {
/* 212 */     return this.PROJECT;
/*     */   }
/*     */   public void setPROJECT(List<ProjectDTO> project) {
/* 215 */     this.PROJECT = project;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\webservice\dto\duizhang\APP_PAYDTO.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
