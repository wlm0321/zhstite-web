/*     */ package WEB.com.epsoft.jxwsmis.entity;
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
/*     */ public class HeadInfoDTO
/*     */ {
/*  27 */   private String TRADECODE = "";
/*  28 */   private String RETCODE = "00";
/*  29 */   private String RETMSG = "";
/*  30 */   private String TRADENO = "";
/*  31 */   private String SENDSYSID = "";
/*  32 */   private String RECEIVESYSID = "";
/*  33 */   private String ISFILE = "0";
/*  34 */   private String FILENAME = "";
/*  35 */   private String PCH = "";
/*  36 */   private String COUNTNUM = "";
/*  37 */   private String THISID = "";
/*  38 */   private String THISNUM = "";
/*  39 */   private String ISEND = "";
/*  40 */   private String OPERATOR = "";
/*  41 */   private String PARAM1 = "";
/*  42 */   private String PARAM2 = "";
/*  43 */   private String PARAM3 = "";
/*  44 */   private String PARAM4 = "";
/*     */ 
/*     */ 
/*     */   
/*     */   private String headinfostr;
/*     */ 
/*     */ 
/*     */   
/*     */   public com.epsoft.jxwsmis.entity.HeadInfoDTO info2string() {
/*  53 */     this.headinfostr = "<TRADECODE>" + this.TRADECODE + "</TRADECODE>";
/*  54 */     this.headinfostr = String.valueOf(this.headinfostr) + "<RETCODE>" + this.RETCODE + "</RETCODE>";
/*  55 */     this.headinfostr = String.valueOf(this.headinfostr) + "<RETMSG>" + ((this.RETMSG == null) ? "" : this.RETMSG) + "</RETMSG>";
/*  56 */     this.headinfostr = String.valueOf(this.headinfostr) + "<TRADENO>" + this.TRADENO + "</TRADENO>";
/*  57 */     this.headinfostr = String.valueOf(this.headinfostr) + "<SENDSYSID>" + this.SENDSYSID + "</SENDSYSID>";
/*  58 */     this.headinfostr = String.valueOf(this.headinfostr) + "<RECEIVESYSID>" + this.RECEIVESYSID + "</RECEIVESYSID>";
/*  59 */     this.headinfostr = String.valueOf(this.headinfostr) + "<ISFILE>" + this.ISFILE + "</ISFILE>";
/*  60 */     this.headinfostr = String.valueOf(this.headinfostr) + "<FILENAME>" + ((this.FILENAME == null) ? "" : this.FILENAME) + "</FILENAME>";
/*  61 */     this.headinfostr = String.valueOf(this.headinfostr) + "<PCH>" + ((this.PCH == null) ? "" : this.PCH) + "</PCH>";
/*  62 */     this.headinfostr = String.valueOf(this.headinfostr) + "<COUNTNUM>" + ((this.COUNTNUM == null) ? "" : this.COUNTNUM) + "</COUNTNUM>";
/*  63 */     this.headinfostr = String.valueOf(this.headinfostr) + "<ISEND>" + ((this.ISEND == null) ? "" : this.ISEND) + "</ISEND>";
/*  64 */     this.headinfostr = String.valueOf(this.headinfostr) + "<OPERATOR>" + ((this.OPERATOR == null) ? "" : this.OPERATOR) + "</OPERATOR>";
/*  65 */     this.headinfostr = String.valueOf(this.headinfostr) + "<PARAM1>" + ((this.PARAM1 == null) ? "" : this.PARAM1) + 
/*  66 */       "</PARAM1>";
/*  67 */     this.headinfostr = String.valueOf(this.headinfostr) + "<PARAM2>" + ((this.PARAM2 == null) ? "" : this.PARAM2) + 
/*  68 */       "</PARAM2>";
/*  69 */     this.headinfostr = String.valueOf(this.headinfostr) + "<PARAM3>" + ((this.PARAM3 == null) ? "" : this.PARAM3) + 
/*  70 */       "</PARAM3>";
/*  71 */     this.headinfostr = String.valueOf(this.headinfostr) + "<PARAM4>" + ((this.PARAM4 == null) ? "" : this.PARAM4) + 
/*  72 */       "</PARAM4>";
/*  73 */     return this;
/*     */   }
/*     */   
/*     */   public String getHeadinfostr() {
/*  77 */     return this.headinfostr;
/*     */   }
/*     */   
/*     */   public void setHeadinfostr(String headinfostr) {
/*  81 */     this.headinfostr = headinfostr;
/*     */   }
/*     */   
/*     */   public String getTRADECODE() {
/*  85 */     return this.TRADECODE;
/*     */   }
/*     */   
/*     */   public void setTRADECODE(String tRADECODE) {
/*  89 */     this.TRADECODE = tRADECODE;
/*     */   }
/*     */   
/*     */   public String getRETCODE() {
/*  93 */     return this.RETCODE;
/*     */   }
/*     */   
/*     */   public void setRETCODE(String rETCODE) {
/*  97 */     this.RETCODE = rETCODE;
/*     */   }
/*     */   
/*     */   public String getRETMSG() {
/* 101 */     return this.RETMSG;
/*     */   }
/*     */   
/*     */   public void setRETMSG(String rETMSG) {
/* 105 */     this.RETMSG = rETMSG;
/*     */   }
/*     */   
/*     */   public String getTRADENO() {
/* 109 */     return this.TRADENO;
/*     */   }
/*     */   
/*     */   public void setTRADENO(String tRADENO) {
/* 113 */     this.TRADENO = tRADENO;
/*     */   }
/*     */   
/*     */   public String getSENDSYSID() {
/* 117 */     return this.SENDSYSID;
/*     */   }
/*     */   
/*     */   public void setSENDSYSID(String sENDSYSID) {
/* 121 */     this.SENDSYSID = sENDSYSID;
/*     */   }
/*     */   
/*     */   public String getRECEIVESYSID() {
/* 125 */     return this.RECEIVESYSID;
/*     */   }
/*     */   
/*     */   public void setRECEIVESYSID(String rECEIVESYSID) {
/* 129 */     this.RECEIVESYSID = rECEIVESYSID;
/*     */   }
/*     */   
/*     */   public String getISFILE() {
/* 133 */     return this.ISFILE;
/*     */   }
/*     */   
/*     */   public void setISFILE(String iSFILE) {
/* 137 */     this.ISFILE = iSFILE;
/*     */   }
/*     */   
/*     */   public String getFILENAME() {
/* 141 */     return this.FILENAME;
/*     */   }
/*     */   
/*     */   public void setFILENAME(String fILENAME) {
/* 145 */     this.FILENAME = fILENAME;
/*     */   }
/*     */   
/*     */   public String getPCH() {
/* 149 */     return this.PCH;
/*     */   }
/*     */   
/*     */   public void setPCH(String pCH) {
/* 153 */     this.PCH = pCH;
/*     */   }
/*     */   
/*     */   public String getCOUNTNUM() {
/* 157 */     return this.COUNTNUM;
/*     */   }
/*     */   
/*     */   public void setCOUNTNUM(String cOUNTNUM) {
/* 161 */     this.COUNTNUM = cOUNTNUM;
/*     */   }
/*     */   
/*     */   public String getTHISID() {
/* 165 */     return this.THISID;
/*     */   }
/*     */   
/*     */   public void setTHISID(String tHISID) {
/* 169 */     this.THISID = tHISID;
/*     */   }
/*     */   
/*     */   public String getTHISNUM() {
/* 173 */     return this.THISNUM;
/*     */   }
/*     */   
/*     */   public void setTHISNUM(String tHISNUM) {
/* 177 */     this.THISNUM = tHISNUM;
/*     */   }
/*     */   
/*     */   public String getISEND() {
/* 181 */     return this.ISEND;
/*     */   }
/*     */   
/*     */   public void setISEND(String iSEND) {
/* 185 */     this.ISEND = iSEND;
/*     */   }
/*     */   
/*     */   public String getOPERATOR() {
/* 189 */     return this.OPERATOR;
/*     */   }
/*     */   
/*     */   public void setOPERATOR(String oPERATOR) {
/* 193 */     this.OPERATOR = oPERATOR;
/*     */   }
/*     */   
/*     */   public String getPARAM1() {
/* 197 */     return this.PARAM1;
/*     */   }
/*     */   
/*     */   public void setPARAM1(String pARAM1) {
/* 201 */     this.PARAM1 = pARAM1;
/*     */   }
/*     */   
/*     */   public String getPARAM2() {
/* 205 */     return this.PARAM2;
/*     */   }
/*     */   
/*     */   public void setPARAM2(String pARAM2) {
/* 209 */     this.PARAM2 = pARAM2;
/*     */   }
/*     */   
/*     */   public String getPARAM3() {
/* 213 */     return this.PARAM3;
/*     */   }
/*     */   
/*     */   public void setPARAM3(String pARAM3) {
/* 217 */     this.PARAM3 = pARAM3;
/*     */   }
/*     */   
/*     */   public String getPARAM4() {
/* 221 */     return this.PARAM4;
/*     */   }
/*     */   
/*     */   public void setPARAM4(String pARAM4) {
/* 225 */     this.PARAM4 = pARAM4;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\epsoft\jxwsmis\entity\HeadInfoDTO.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
