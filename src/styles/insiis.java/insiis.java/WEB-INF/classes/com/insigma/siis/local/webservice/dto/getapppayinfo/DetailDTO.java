/*     */ package WEB.com.insigma.siis.local.webservice.dto.getapppayinfo;
/*     */ 
/*     */ import com.insigma.siis.local.webservice.dto.getapppayinfo.ProjectDTO;
/*     */ import javax.xml.bind.annotation.XmlRootElement;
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
/*     */ @XmlRootElement(name = "DETAIL")
/*     */ public class DetailDTO
/*     */ {
/*  42 */   private String REGICODE = "330400"; private String NOTICENO;
/*  43 */   private String CHANNELNO = "330401003"; private String ORIGINALNOTICENO; private String PAYER; private String PAYERSFZ; private String MAKEDATE; private String MAKETIME; private String TOTALMONEY;
/*  44 */   private String YWCODE = "";
/*  45 */   private String ENTERCODE = "109001";
/*  46 */   private String ENTERNAME = "鍢夊叴甯傚尰鐤椾繚闅滃眬";
/*  47 */   private String NOTICEDIS = "6";
/*  48 */   private String ISTRUENAME = "0"; private String EXPIREDPAYDATE; private String EXPIREDPAYTIME;
/*  49 */   private String ISCOUNTOVERDUE = "0";
/*  50 */   private String PRINTINFO = ""; private String FJ1; private String FJCONTENT1; private String FJ2; private String FJCONTENT2; private String FJ3;
/*     */   public DetailDTO() {
/*  52 */     ProjectDTO pro = new ProjectDTO();
/*  53 */     this.PROJECT = pro;
/*     */   }
/*     */   private String FJCONTENT3; private String FJ4; private String FJCONTENT4; private String FJ5; private String FJCONTENT5; private ProjectDTO PROJECT;
/*     */   public String getREGICODE() {
/*  57 */     return this.REGICODE;
/*     */   }
/*     */   
/*     */   public void setREGICODE(String rEGICODE) {
/*  61 */     this.REGICODE = rEGICODE;
/*     */   }
/*     */   
/*     */   public String getNOTICENO() {
/*  65 */     return this.NOTICENO;
/*     */   }
/*     */   
/*     */   public void setNOTICENO(String nOTICENO) {
/*  69 */     this.NOTICENO = nOTICENO;
/*     */   }
/*     */   
/*     */   public String getCHANNELNO() {
/*  73 */     return this.CHANNELNO;
/*     */   }
/*     */   
/*     */   public void setCHANNELNO(String cHANNELNO) {
/*  77 */     this.CHANNELNO = cHANNELNO;
/*     */   }
/*     */   
/*     */   public String getORIGINALNOTICENO() {
/*  81 */     return this.ORIGINALNOTICENO;
/*     */   }
/*     */   
/*     */   public void setORIGINALNOTICENO(String oRIGINALNOTICENO) {
/*  85 */     this.ORIGINALNOTICENO = oRIGINALNOTICENO;
/*     */   }
/*     */   
/*     */   public String getPAYER() {
/*  89 */     return this.PAYER;
/*     */   }
/*     */   
/*     */   public void setPAYER(String pAYER) {
/*  93 */     this.PAYER = pAYER;
/*     */   }
/*     */   
/*     */   public String getPAYERSFZ() {
/*  97 */     return this.PAYERSFZ;
/*     */   }
/*     */   
/*     */   public void setPAYERSFZ(String pAYERSFZ) {
/* 101 */     this.PAYERSFZ = pAYERSFZ;
/*     */   }
/*     */   
/*     */   public String getMAKEDATE() {
/* 105 */     return this.MAKEDATE;
/*     */   }
/*     */   
/*     */   public void setMAKEDATE(String mAKEDATE) {
/* 109 */     this.MAKEDATE = mAKEDATE;
/*     */   }
/*     */   
/*     */   public String getMAKETIME() {
/* 113 */     return this.MAKETIME;
/*     */   }
/*     */   
/*     */   public void setMAKETIME(String mAKETIME) {
/* 117 */     this.MAKETIME = mAKETIME;
/*     */   }
/*     */   
/*     */   public String getTOTALMONEY() {
/* 121 */     return this.TOTALMONEY;
/*     */   }
/*     */   
/*     */   public void setTOTALMONEY(String tOTALMONEY) {
/* 125 */     this.TOTALMONEY = tOTALMONEY;
/*     */   }
/*     */   
/*     */   public String getYWCODE() {
/* 129 */     return this.YWCODE;
/*     */   }
/*     */   
/*     */   public void setYWCODE(String yWCODE) {
/* 133 */     this.YWCODE = yWCODE;
/*     */   }
/*     */   
/*     */   public String getENTERCODE() {
/* 137 */     return this.ENTERCODE;
/*     */   }
/*     */   
/*     */   public void setENTERCODE(String eNTERCODE) {
/* 141 */     this.ENTERCODE = eNTERCODE;
/*     */   }
/*     */   
/*     */   public String getENTERNAME() {
/* 145 */     return this.ENTERNAME;
/*     */   }
/*     */   
/*     */   public void setENTERNAME(String eNTERNAME) {
/* 149 */     this.ENTERNAME = eNTERNAME;
/*     */   }
/*     */   
/*     */   public String getNOTICEDIS() {
/* 153 */     return this.NOTICEDIS;
/*     */   }
/*     */   
/*     */   public void setNOTICEDIS(String nOTICEDIS) {
/* 157 */     this.NOTICEDIS = nOTICEDIS;
/*     */   }
/*     */   
/*     */   public String getISTRUENAME() {
/* 161 */     return this.ISTRUENAME;
/*     */   }
/*     */   
/*     */   public void setISTRUENAME(String iSTRUENAME) {
/* 165 */     this.ISTRUENAME = iSTRUENAME;
/*     */   }
/*     */   
/*     */   public String getEXPIREDPAYDATE() {
/* 169 */     return this.EXPIREDPAYDATE;
/*     */   }
/*     */   
/*     */   public void setEXPIREDPAYDATE(String eXPIREDPAYDATE) {
/* 173 */     this.EXPIREDPAYDATE = eXPIREDPAYDATE;
/*     */   }
/*     */   
/*     */   public String getEXPIREDPAYTIME() {
/* 177 */     return this.EXPIREDPAYTIME;
/*     */   }
/*     */   
/*     */   public void setEXPIREDPAYTIME(String eXPIREDPAYTIME) {
/* 181 */     this.EXPIREDPAYTIME = eXPIREDPAYTIME;
/*     */   }
/*     */   
/*     */   public String getISCOUNTOVERDUE() {
/* 185 */     return this.ISCOUNTOVERDUE;
/*     */   }
/*     */   
/*     */   public void setISCOUNTOVERDUE(String iSCOUNTOVERDUE) {
/* 189 */     this.ISCOUNTOVERDUE = iSCOUNTOVERDUE;
/*     */   }
/*     */   
/*     */   public String getPRINTINFO() {
/* 193 */     return this.PRINTINFO;
/*     */   }
/*     */   
/*     */   public void setPRINTINFO(String pRINTINFO) {
/* 197 */     this.PRINTINFO = pRINTINFO;
/*     */   }
/*     */   
/*     */   public String getFJ1() {
/* 201 */     return this.FJ1;
/*     */   }
/*     */   
/*     */   public void setFJ1(String fJ1) {
/* 205 */     this.FJ1 = fJ1;
/*     */   }
/*     */   
/*     */   public String getFJCONTENT1() {
/* 209 */     return this.FJCONTENT1;
/*     */   }
/*     */   
/*     */   public void setFJCONTENT1(String fJCONTENT1) {
/* 213 */     this.FJCONTENT1 = fJCONTENT1;
/*     */   }
/*     */   
/*     */   public String getFJ2() {
/* 217 */     return this.FJ2;
/*     */   }
/*     */   
/*     */   public void setFJ2(String fJ2) {
/* 221 */     this.FJ2 = fJ2;
/*     */   }
/*     */   
/*     */   public String getFJCONTENT2() {
/* 225 */     return this.FJCONTENT2;
/*     */   }
/*     */   
/*     */   public void setFJCONTENT2(String fJCONTENT2) {
/* 229 */     this.FJCONTENT2 = fJCONTENT2;
/*     */   }
/*     */   
/*     */   public String getFJ3() {
/* 233 */     return this.FJ3;
/*     */   }
/*     */   
/*     */   public void setFJ3(String fJ3) {
/* 237 */     this.FJ3 = fJ3;
/*     */   }
/*     */   
/*     */   public String getFJCONTENT3() {
/* 241 */     return this.FJCONTENT3;
/*     */   }
/*     */   
/*     */   public void setFJCONTENT3(String fJCONTENT3) {
/* 245 */     this.FJCONTENT3 = fJCONTENT3;
/*     */   }
/*     */   
/*     */   public String getFJ4() {
/* 249 */     return this.FJ4;
/*     */   }
/*     */   
/*     */   public void setFJ4(String fJ4) {
/* 253 */     this.FJ4 = fJ4;
/*     */   }
/*     */   
/*     */   public String getFJCONTENT4() {
/* 257 */     return this.FJCONTENT4;
/*     */   }
/*     */   
/*     */   public void setFJCONTENT4(String fJCONTENT4) {
/* 261 */     this.FJCONTENT4 = fJCONTENT4;
/*     */   }
/*     */   
/*     */   public String getFJ5() {
/* 265 */     return this.FJ5;
/*     */   }
/*     */   
/*     */   public void setFJ5(String fJ5) {
/* 269 */     this.FJ5 = fJ5;
/*     */   }
/*     */   
/*     */   public String getFJCONTENT5() {
/* 273 */     return this.FJCONTENT5;
/*     */   }
/*     */   
/*     */   public void setFJCONTENT5(String fJCONTENT5) {
/* 277 */     this.FJCONTENT5 = fJCONTENT5;
/*     */   }
/*     */   
/*     */   public ProjectDTO getPROJECT() {
/* 281 */     return this.PROJECT;
/*     */   }
/*     */   
/*     */   public void setPROJECT(ProjectDTO pROJECT) {
/* 285 */     this.PROJECT = pROJECT;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\webservice\dto\getapppayinfo\DetailDTO.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
