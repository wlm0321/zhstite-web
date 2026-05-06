/*     */ package WEB.com.insigma.siis.local.business.ibmmq;
/*     */ 
/*     */ import com.insigma.siis.local.business.ibmmq.ApplyInfo;
/*     */ import com.insigma.siis.local.business.ibmmq.DetailInfo;
/*     */ import com.insigma.siis.local.business.ibmmq.InfoHead;
/*     */ import com.insigma.siis.local.business.ibmmq.InsuranceInfo;
/*     */ import java.util.List;
/*     */ 
/*     */ public class RequestMessage {
/*     */   private InfoHead infohead;
/*     */   private InsuranceInfo insuranceinfo;
/*     */   private List<ApplyInfo> applyinfolist;
/*     */   private List<DetailInfo> detailinfolist;
/*     */   
/*     */   public InfoHead getInfohead() {
/*  16 */     return this.infohead;
/*     */   }
/*     */   public void setInfohead(InfoHead infohead) {
/*  19 */     this.infohead = infohead;
/*     */   }
/*     */ 
/*     */   
/*     */   public List<ApplyInfo> getApplyinfolist() {
/*  24 */     return this.applyinfolist;
/*     */   }
/*     */   public void setApplyinfolist(List<ApplyInfo> applyinfolist) {
/*  27 */     this.applyinfolist = applyinfolist;
/*     */   }
/*     */   public List<DetailInfo> getDetailinfolist() {
/*  30 */     return this.detailinfolist;
/*     */   }
/*     */   public void setDetailinfolist(List<DetailInfo> detailinfolist) {
/*  33 */     this.detailinfolist = detailinfolist;
/*     */   }
/*     */   public InsuranceInfo getInsuranceinfo() {
/*  36 */     return this.insuranceinfo;
/*     */   }
/*     */   public void setInsuranceinfo(InsuranceInfo insuranceinfo) {
/*  39 */     this.insuranceinfo = insuranceinfo;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String toXml1001() {
/*  48 */     StringBuffer sbXml = new StringBuffer();
/*  49 */     sbXml.append("<?xml version=\"1.0\" encoding=\"GBK\"?>");
/*  50 */     sbXml.append("<package version=\"1.0\">");
/*  51 */     sbXml.append("<pub>");
/*  52 */     sbXml.append("<code>1001</code>");
/*  53 */     sbXml.append("<msgnumber>" + this.infohead.getMsgnumber() + "</msgnumber>");
/*  54 */     sbXml.append("<czjname>" + this.infohead.getCzjname() + "<czjname>");
/*  55 */     sbXml.append("<sender>" + this.infohead.getSender() + "</sender>");
/*  56 */     sbXml.append("<recevier>" + this.infohead.getRecevier() + "</recevier>");
/*  57 */     sbXml.append("<msgstatus>" + this.infohead.getMsgstatus() + "</msgstatus>");
/*  58 */     sbXml.append("</pub>");
/*  59 */     sbXml.append("<req ansback=\"no\">");
/*  60 */     sbXml.append("<main fieldsname=\"INSURANCECODE|INSURANCENAME|STATUS|RECDATE\">");
/*  61 */     sbXml.append("<value>" + this.insuranceinfo.getInsuranceCode() + "|" + this.insuranceinfo.getInsuranceName() + "|" + this.insuranceinfo.getStatus() + "|" + this.insuranceinfo.getRecDate() + "</value>");
/*  62 */     sbXml.append("</main>");
/*  63 */     sbXml.append("</req>");
/*  64 */     sbXml.append("</package>");
/*     */     
/*  66 */     String xml = this.infohead.getBbh();
/*  67 */     xml = String.valueOf(xml) + this.infohead.getRq();
/*  68 */     xml = String.valueOf(xml) + this.infohead.getPch();
/*  69 */     xml = String.valueOf(xml) + this.infohead.getMsgnumber();
/*  70 */     xml = String.valueOf(xml) + this.infohead.getCzjname();
/*  71 */     xml = String.valueOf(xml) + this.infohead.getSender();
/*  72 */     xml = String.valueOf(xml) + this.infohead.getRecevier();
/*  73 */     xml = String.valueOf(xml) + this.infohead.getCode();
/*     */     
/*  75 */     byte[] bytes = sbXml.toString().getBytes();
/*  76 */     int lon = bytes.length;
/*  77 */     String len = (new StringBuilder(String.valueOf(lon))).toString();
/*  78 */     int length = len.length();
/*  79 */     if (length < 7) {
/*  80 */       for (int i = 0; i < 7 - length; i++) {
/*  81 */         len = "0" + len;
/*     */       }
/*     */     }
/*  84 */     xml = String.valueOf(xml) + len;
/*  85 */     xml = String.valueOf(xml) + this.infohead.getMsgstatus();
/*  86 */     xml = String.valueOf(xml) + sbXml;
/*     */     
/*  88 */     System.out.println(xml);
/*  89 */     return xml.toString();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String toXml1002() {
/*  98 */     StringBuffer sbXml = new StringBuffer();
/*  99 */     sbXml.append("<?xml version=\"1.0\" encoding=\"GBK\"?>");
/* 100 */     sbXml.append("<package version=\"1.0\">");
/* 101 */     sbXml.append("<pub>");
/* 102 */     sbXml.append("<code>1002</code>");
/* 103 */     sbXml.append("<msgnumber>" + this.infohead.getMsgnumber() + "</msgnumber>");
/* 104 */     sbXml.append("<czjname>" + this.infohead.getCzjname() + "<czjname>");
/* 105 */     sbXml.append("<sender>" + this.infohead.getSender() + "</sender>");
/* 106 */     sbXml.append("<recevier>" + this.infohead.getRecevier() + "</recevier>");
/* 107 */     sbXml.append("<msgstatus>" + this.infohead.getMsgstatus() + "</msgstatus>");
/* 108 */     sbXml.append("</pub>");
/* 109 */     sbXml.append("<req ansback=\"no\">");
/* 110 */     sbXml.append("<main fieldsname=\"YEAR|INSURANCECODE|INSURANCENAME|STATUS|RECDATE\">");
/* 111 */     sbXml.append("<value>" + this.insuranceinfo.getYear() + "|" + this.insuranceinfo.getInsuranceCode() + "|" + this.insuranceinfo.getInsuranceName() + "|0|" + this.insuranceinfo.getRecDate() + "</value>");
/* 112 */     sbXml.append("</main>");
/* 113 */     sbXml.append("</req>");
/* 114 */     sbXml.append("</package>");
/*     */     
/* 116 */     String xml = this.infohead.getBbh();
/* 117 */     xml = String.valueOf(xml) + this.infohead.getRq();
/* 118 */     xml = String.valueOf(xml) + this.infohead.getPch();
/* 119 */     xml = String.valueOf(xml) + this.infohead.getMsgnumber();
/* 120 */     xml = String.valueOf(xml) + this.infohead.getCzjname();
/* 121 */     xml = String.valueOf(xml) + this.infohead.getSender();
/* 122 */     xml = String.valueOf(xml) + this.infohead.getRecevier();
/* 123 */     xml = String.valueOf(xml) + this.infohead.getCode();
/*     */     
/* 125 */     byte[] bytes = sbXml.toString().getBytes();
/* 126 */     int lon = bytes.length;
/* 127 */     String len = (new StringBuilder(String.valueOf(lon))).toString();
/* 128 */     int length = len.length();
/* 129 */     if (length < 7) {
/* 130 */       for (int i = 0; i < 7 - length; i++) {
/* 131 */         len = "0" + len;
/*     */       }
/*     */     }
/* 134 */     xml = String.valueOf(xml) + len;
/* 135 */     xml = String.valueOf(xml) + this.infohead.getMsgstatus();
/* 136 */     xml = String.valueOf(xml) + sbXml;
/*     */     
/* 138 */     System.out.println(xml);
/* 139 */     return sbXml.toString();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String toXml1004() {
/* 148 */     StringBuffer sbXml = new StringBuffer();
/* 149 */     sbXml.append("<?xml version=\"1.0\" encoding=\"GBK\"?>");
/* 150 */     sbXml.append("<package version=\"1.0\">");
/* 151 */     sbXml.append("<pub>");
/* 152 */     sbXml.append("<code>1004</code>");
/* 153 */     sbXml.append("<msgnumber>" + this.infohead.getMsgnumber() + "</msgnumber>");
/* 154 */     sbXml.append("<czjname>" + this.infohead.getCzjname() + "<czjname>");
/* 155 */     sbXml.append("<sender>" + this.infohead.getSender() + "</sender>");
/* 156 */     sbXml.append("<recevier>" + this.infohead.getRecevier() + "</recevier>");
/* 157 */     sbXml.append("<msgstatus>" + this.infohead.getMsgstatus() + "</msgstatus>");
/* 158 */     sbXml.append("</pub>");
/* 159 */     sbXml.append("<req ansback=\"no\">");
/* 160 */     sbXml.append("<main fieldsname=\"PRESYSID|PRENO|PREYEAR|PREMONTH|PREDAY|ENTERCODE|TOTALMONEY|SETTLETYPE|RECNAME|RECBANKNO|RECBANKNAME|PAYMODE|CANCELED|SYSDATE\">"); int i;
/* 161 */     for (i = 0; i < this.applyinfolist.size(); i++) {
/* 162 */       sbXml.append("<value>" + ((ApplyInfo)this.applyinfolist.get(i)).getPreSysID() + "|" + ((ApplyInfo)this.applyinfolist.get(i)).getPreNo() + "|" + ((ApplyInfo)this.applyinfolist.get(i)).getPreYear() + "|" + ((ApplyInfo)this.applyinfolist.get(i)).getPreMonth() + "|" + ((ApplyInfo)this.applyinfolist.get(i)).getPreDay() + "|" + ((ApplyInfo)this.applyinfolist.get(i)).getEnterCode() + "|" + ((ApplyInfo)this.applyinfolist.get(i)).getTotalMoney() + "|" + ((ApplyInfo)this.applyinfolist.get(i)).getSettleType() + "|" + ((ApplyInfo)this.applyinfolist.get(i)).getRecName() + "|" + ((ApplyInfo)this.applyinfolist.get(i)).getRecBankNo() + "|" + ((ApplyInfo)this.applyinfolist.get(i)).getRecBankName() + "|" + ((ApplyInfo)this.applyinfolist.get(i)).getPayMode() + "|" + ((ApplyInfo)this.applyinfolist.get(i)).getCanceled() + "|" + ((ApplyInfo)this.applyinfolist.get(i)).getSysDate() + "</value>");
/*     */     }
/* 164 */     sbXml.append("</main>");
/* 165 */     sbXml.append("<detail fieldsname=\"PRESYSID|PRENO|PRELINE|TOTALMONEY|PREYEAR|GPLANDETAILID\">");
/* 166 */     for (i = 0; i < this.detailinfolist.size(); i++) {
/* 167 */       sbXml.append("<value>" + ((DetailInfo)this.detailinfolist.get(i)).getPreSysID() + "|" + ((DetailInfo)this.detailinfolist.get(i)).getPreNo() + "|" + ((DetailInfo)this.detailinfolist.get(i)).getPreLine() + "|" + ((DetailInfo)this.detailinfolist.get(i)).getTotalMoney() + "|" + ((DetailInfo)this.detailinfolist.get(i)).getPreYear() + "|" + ((DetailInfo)this.detailinfolist.get(i)).getGplanDetailID() + "</value>");
/*     */     }
/* 169 */     sbXml.append("</detail>");
/* 170 */     sbXml.append("</req>");
/* 171 */     sbXml.append("</package>");
/*     */     
/* 173 */     String xml = this.infohead.getBbh();
/* 174 */     xml = String.valueOf(xml) + this.infohead.getRq();
/* 175 */     xml = String.valueOf(xml) + this.infohead.getPch();
/* 176 */     xml = String.valueOf(xml) + this.infohead.getMsgnumber();
/* 177 */     xml = String.valueOf(xml) + this.infohead.getCzjname();
/* 178 */     xml = String.valueOf(xml) + this.infohead.getSender();
/* 179 */     xml = String.valueOf(xml) + this.infohead.getRecevier();
/* 180 */     xml = String.valueOf(xml) + this.infohead.getCode();
/*     */     
/* 182 */     byte[] bytes = sbXml.toString().getBytes();
/* 183 */     int lon = bytes.length;
/* 184 */     String len = (new StringBuilder(String.valueOf(lon))).toString();
/* 185 */     int length = len.length();
/* 186 */     if (length < 7) {
/* 187 */       for (int j = 0; j < 7 - length; j++) {
/* 188 */         len = "0" + len;
/*     */       }
/*     */     }
/* 191 */     xml = String.valueOf(xml) + len;
/* 192 */     xml = String.valueOf(xml) + this.infohead.getMsgstatus();
/* 193 */     xml = String.valueOf(xml) + sbXml;
/*     */     
/* 195 */     System.out.println(xml);
/* 196 */     return sbXml.toString();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String toXml1005() {
/* 206 */     StringBuffer sbXml = new StringBuffer();
/* 207 */     sbXml.append("<?xml version=\"1.0\" encoding=\"GBK\"?>");
/* 208 */     sbXml.append("<package version=\"1.0\">");
/* 209 */     sbXml.append("<pub>");
/* 210 */     sbXml.append("<code>1005</code>");
/* 211 */     sbXml.append("<msgnumber>" + this.infohead.getMsgnumber() + "</msgnumber>");
/* 212 */     sbXml.append("<czjname>" + this.infohead.getCzjname() + "<czjname>");
/* 213 */     sbXml.append("<sender>" + this.infohead.getSender() + "</sender>");
/* 214 */     sbXml.append("<recevier>" + this.infohead.getRecevier() + "</recevier>");
/* 215 */     sbXml.append("<msgstatus>" + this.infohead.getMsgstatus() + "</msgstatus>");
/* 216 */     sbXml.append("</pub>");
/* 217 */     sbXml.append("<req ansback=\"no\">");
/* 218 */     sbXml.append("<main fieldsname=\"PRESYSID|PRENO|PREYEAR|ENTERCODE| CANCELED|SYSTIME\">");
/* 219 */     for (int i = 0; i < this.applyinfolist.size(); i++) {
/* 220 */       sbXml.append("<value>" + ((ApplyInfo)this.applyinfolist.get(i)).getPreSysID() + "|" + ((ApplyInfo)this.applyinfolist.get(i)).getPreNo() + "|" + ((ApplyInfo)this.applyinfolist.get(i)).getPreYear() + "|" + ((ApplyInfo)this.applyinfolist.get(i)).getEnterCode() + "|" + ((ApplyInfo)this.applyinfolist.get(i)).getCanceled() + "|" + ((ApplyInfo)this.applyinfolist.get(i)).getSysDate() + "</value>");
/*     */     }
/* 222 */     sbXml.append("</main>");
/* 223 */     sbXml.append("</req>");
/* 224 */     sbXml.append("</package>");
/*     */     
/* 226 */     String xml = this.infohead.getBbh();
/* 227 */     xml = String.valueOf(xml) + this.infohead.getRq();
/* 228 */     xml = String.valueOf(xml) + this.infohead.getPch();
/* 229 */     xml = String.valueOf(xml) + this.infohead.getMsgnumber();
/* 230 */     xml = String.valueOf(xml) + this.infohead.getCzjname();
/* 231 */     xml = String.valueOf(xml) + this.infohead.getSender();
/* 232 */     xml = String.valueOf(xml) + this.infohead.getRecevier();
/* 233 */     xml = String.valueOf(xml) + this.infohead.getCode();
/*     */     
/* 235 */     byte[] bytes = sbXml.toString().getBytes();
/* 236 */     int lon = bytes.length;
/* 237 */     String len = (new StringBuilder(String.valueOf(lon))).toString();
/* 238 */     int length = len.length();
/* 239 */     if (length < 7) {
/* 240 */       for (int j = 0; j < 7 - length; j++) {
/* 241 */         len = "0" + len;
/*     */       }
/*     */     }
/* 244 */     xml = String.valueOf(xml) + len;
/* 245 */     xml = String.valueOf(xml) + this.infohead.getMsgstatus();
/* 246 */     xml = String.valueOf(xml) + sbXml;
/*     */     
/* 248 */     System.out.println(xml);
/* 249 */     return sbXml.toString();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String toXml1008() {
/* 258 */     StringBuffer sbXml = new StringBuffer();
/* 259 */     sbXml.append("<?xml version=\"1.0\" encoding=\"GBK\"?>");
/* 260 */     sbXml.append("<package version=\"1.0\">");
/* 261 */     sbXml.append("<pub>");
/* 262 */     sbXml.append("<code>1008</code>");
/* 263 */     sbXml.append("<msgnumber>" + this.infohead.getMsgnumber() + "</msgnumber>");
/* 264 */     sbXml.append("<czjname>" + this.infohead.getCzjname() + "<czjname>");
/* 265 */     sbXml.append("<sender>" + this.infohead.getSender() + "</sender>");
/* 266 */     sbXml.append("<recevier>" + this.infohead.getRecevier() + "</recevier>");
/* 267 */     sbXml.append("<msgstatus>" + this.infohead.getMsgstatus() + "</msgstatus>");
/* 268 */     sbXml.append("</pub>");
/* 269 */     sbXml.append("<req ansback=\"no\">");
/* 270 */     sbXml.append("<main fieldsname=\"PRESYSID|PRENO|PREYEAR|PREMONTH|PREDAY|ENTERCODE|TOTALMONEY|BILLNO|CHECK|CHKMSG\">");
/* 271 */     for (int i = 0; i < this.applyinfolist.size(); i++) {
/* 272 */       sbXml.append("<value>" + ((ApplyInfo)this.applyinfolist.get(i)).getPreSysID() + "|" + ((ApplyInfo)this.applyinfolist.get(i)).getPreNo() + "|" + ((ApplyInfo)this.applyinfolist.get(i)).getPreYear() + "|" + ((ApplyInfo)this.applyinfolist.get(i)).getPreMonth() + "|" + ((ApplyInfo)this.applyinfolist.get(i)).getPreDay() + "|" + ((ApplyInfo)this.applyinfolist.get(i)).getEnterCode() + "|" + ((ApplyInfo)this.applyinfolist.get(i)).getTotalMoney() + "|" + ((ApplyInfo)this.applyinfolist.get(i)).getEnterCode() + "|" + ((ApplyInfo)this.applyinfolist.get(i)).getEnterCode() + "|" + ((ApplyInfo)this.applyinfolist.get(i)).getEnterCode() + "</value>");
/*     */     }
/* 274 */     sbXml.append("</main>");
/* 275 */     sbXml.append("</req>");
/* 276 */     sbXml.append("</package>");
/* 277 */     String xml = this.infohead.getBbh();
/* 278 */     xml = String.valueOf(xml) + this.infohead.getRq();
/* 279 */     xml = String.valueOf(xml) + this.infohead.getPch();
/* 280 */     xml = String.valueOf(xml) + this.infohead.getMsgnumber();
/* 281 */     xml = String.valueOf(xml) + this.infohead.getCzjname();
/* 282 */     xml = String.valueOf(xml) + this.infohead.getSender();
/* 283 */     xml = String.valueOf(xml) + this.infohead.getRecevier();
/* 284 */     xml = String.valueOf(xml) + this.infohead.getCode();
/*     */     
/* 286 */     byte[] bytes = sbXml.toString().getBytes();
/* 287 */     int lon = bytes.length;
/* 288 */     String len = (new StringBuilder(String.valueOf(lon))).toString();
/* 289 */     int length = len.length();
/* 290 */     if (length < 7) {
/* 291 */       for (int j = 0; j < 7 - length; j++) {
/* 292 */         len = "0" + len;
/*     */       }
/*     */     }
/* 295 */     xml = String.valueOf(xml) + len;
/* 296 */     xml = String.valueOf(xml) + this.infohead.getMsgstatus();
/* 297 */     xml = String.valueOf(xml) + sbXml;
/*     */     
/* 299 */     System.out.println(xml);
/* 300 */     return sbXml.toString();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String toXml1009() {
/* 309 */     StringBuffer sbXml = new StringBuffer();
/* 310 */     sbXml.append("<?xml version=\"1.0\" encoding=\"GBK\"?>");
/* 311 */     sbXml.append("<package version=\"1.0\">");
/* 312 */     sbXml.append("<pub>");
/* 313 */     sbXml.append("<code>1008</code>");
/* 314 */     sbXml.append("<msgnumber>" + this.infohead.getMsgnumber() + "</msgnumber>");
/* 315 */     sbXml.append("<czjname>" + this.infohead.getCzjname() + "<czjname>");
/* 316 */     sbXml.append("<sender>" + this.infohead.getSender() + "</sender>");
/* 317 */     sbXml.append("<recevier>" + this.infohead.getRecevier() + "</recevier>");
/* 318 */     sbXml.append("<msgstatus>" + this.infohead.getMsgstatus() + "</msgstatus>");
/* 319 */     sbXml.append("</pub>");
/* 320 */     sbXml.append("<req ansback=\"no\">");
/* 321 */     sbXml.append("<main fieldsname=\"PRESYSID|PREYEAR|PREMONTH|ENTERCODE|INSURANCECODE|TOTALMONEY\">");
/* 322 */     for (int i = 0; i < this.applyinfolist.size(); i++) {
/* 323 */       sbXml.append("<value>" + ((ApplyInfo)this.applyinfolist.get(i)).getPreSysID() + "|" + ((ApplyInfo)this.applyinfolist.get(i)).getPreYear() + "|" + ((ApplyInfo)this.applyinfolist.get(i)).getPreMonth() + "|" + ((ApplyInfo)this.applyinfolist.get(i)).getEnterCode() + "|" + ((ApplyInfo)this.applyinfolist.get(i)).getEnterCode() + "|" + ((ApplyInfo)this.applyinfolist.get(i)).getTotalMoney() + "</value>");
/*     */     }
/* 325 */     sbXml.append("</main>");
/* 326 */     sbXml.append("</req>");
/* 327 */     sbXml.append("</package>");
/* 328 */     String xml = this.infohead.getBbh();
/* 329 */     xml = String.valueOf(xml) + this.infohead.getRq();
/* 330 */     xml = String.valueOf(xml) + this.infohead.getPch();
/* 331 */     xml = String.valueOf(xml) + this.infohead.getMsgnumber();
/* 332 */     xml = String.valueOf(xml) + this.infohead.getCzjname();
/* 333 */     xml = String.valueOf(xml) + this.infohead.getSender();
/* 334 */     xml = String.valueOf(xml) + this.infohead.getRecevier();
/* 335 */     xml = String.valueOf(xml) + this.infohead.getCode();
/*     */     
/* 337 */     byte[] bytes = sbXml.toString().getBytes();
/* 338 */     int lon = bytes.length;
/* 339 */     String len = (new StringBuilder(String.valueOf(lon))).toString();
/* 340 */     int length = len.length();
/* 341 */     if (length < 7) {
/* 342 */       for (int j = 0; j < 7 - length; j++) {
/* 343 */         len = "0" + len;
/*     */       }
/*     */     }
/* 346 */     xml = String.valueOf(xml) + len;
/* 347 */     xml = String.valueOf(xml) + this.infohead.getMsgstatus();
/* 348 */     xml = String.valueOf(xml) + sbXml;
/*     */     
/* 350 */     System.out.println(xml);
/* 351 */     return sbXml.toString();
/*     */   }
/*     */ 
/*     */   
/*     */   public String toXmlReplySuccess(String ywrq, String pch, String bwxh, String bwcd) {
/* 356 */     String str1 = "";
/* 357 */     str1 = String.valueOf(ywrq) + pch + bwxh + bwcd + "00                  ";
/* 358 */     return str1;
/*     */   }
/*     */   
/*     */   public String toXmlReplyFail(String ywrq, String pch, String bwxh, String bwcd, String cwdm, String cwxx) {
/* 362 */     String str1 = "";
/* 363 */     str1 = String.valueOf(ywrq) + pch + bwxh + bwcd + cwdm + cwxx;
/* 364 */     int len = cwxx.length();
/* 365 */     for (int i = 0; i < 18 - len; i++) {
/* 366 */       str1 = String.valueOf(str1) + " ";
/*     */     }
/* 368 */     return str1;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\ibmmq\RequestMessage.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
