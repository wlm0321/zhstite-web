/*     */ package WEB.com.insigma.siis.local.business.netbank.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.siis.local.business.netbank.bs.ConfigManager;
/*     */ import com.insigma.siis.local.business.netbank.bs.MiscUtil;
/*     */ import java.util.HashMap;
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
/*     */ public class RequestMessage
/*     */ {
/*     */   private String packageId;
/*     */   private int reqType;
/*     */   public static final int PAYENT = 0;
/*     */   public static final int PAYPER = 1;
/*     */   public static final int Q_PAYENT = 2;
/*     */   public static final int Q_PAYPER = 3;
/*     */   private HashMap<String, Object> reqParam;
/*     */   
/*     */   public RequestMessage(int reqType) throws AppException {
/*  31 */     ConfigManager configManager = ConfigManager.getInstance();
/*  32 */     this.packageId = configManager.generatePackageId();
/*  33 */     this.reqParam = new HashMap<String, Object>();
/*  34 */     this.reqType = reqType;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String toXml() throws AppException {
/*  43 */     StringBuffer sbXml = new StringBuffer();
/*     */     
/*  45 */     if (this.reqType == 1) {
/*  46 */       sbXml.append("<?xml version=\"1.0\" encoding = \"GB2312\"?>\n");
/*  47 */       sbXml.append("  <CMS>\n");
/*  48 */       sbXml.append("    <eb>\n");
/*  49 */       sbXml.append("      <pub>\n");
/*  50 */       sbXml.append("        <TransCode>PAYPER</TransCode>\n");
/*  51 */       sbXml.append("        <CIS>120890000582986</CIS>\n");
/*  52 */       sbXml.append("        <BankCode>102</BankCode>\n");
/*  53 */       sbXml.append("        <ID>ywsbcs1.y.1208</ID>\n");
/*  54 */       sbXml.append("        <TranDate>" + MiscUtil.getCurrentTimeStr("now").substring(0, 8) + "</TranDate>\n");
/*  55 */       sbXml.append("        <TranTime>" + MiscUtil.getCurrentTimeStr("now").substring(8) + "</TranTime>\n");
/*  56 */       sbXml.append("        <fSeqno>" + this.packageId + "</fSeqno>\n");
/*  57 */       sbXml.append("      </pub>\n");
/*  58 */       sbXml.append("      <in>\n");
/*  59 */       sbXml.append("        <OnlBatF>1</OnlBatF>\n");
/*  60 */       sbXml.append("        <SettleMode>0</SettleMode>\n");
/*  61 */       sbXml.append("        <TotalNum>1</TotalNum>\n");
/*  62 */       sbXml.append("        <TotalAmt>" + this.reqParam.get("PayAmt") + "</TotalAmt>\n");
/*  63 */       sbXml.append("        <SignTime>" + MiscUtil.getCurrentTimeStr() + "</SignTime>\n");
/*  64 */       sbXml.append("        <ReqReserved1></ReqReserved1>\n");
/*  65 */       sbXml.append("        <ReqReserved2></ReqReserved2>\n");
/*  66 */       sbXml.append("        <rd>\n");
/*  67 */       sbXml.append("          <iSeqno>" + this.packageId + "</iSeqno>\n");
/*  68 */       sbXml.append("          <ReimburseNo></ReimburseNo>\n");
/*  69 */       sbXml.append("          <ReimburseNum></ReimburseNum>\n");
/*  70 */       sbXml.append("          <StartDate></StartDate>\n");
/*  71 */       sbXml.append("          <StartTime></StartTime>\n");
/*  72 */       sbXml.append("          <PayType>1</PayType>\n");
/*  73 */       sbXml.append("          <PayAccNo>" + this.reqParam.get("PayAccNo") + "</PayAccNo>\n");
/*  74 */       sbXml.append("          <PayAccNameCN>" + this.reqParam.get("PayAccNameCN") + "</PayAccNameCN>\n");
/*  75 */       sbXml.append("          <PayAccNameEN></PayAccNameEN>\n");
/*  76 */       sbXml.append("          <RecAccNo>" + this.reqParam.get("RecAccNo") + "</RecAccNo>\n");
/*  77 */       sbXml.append("          <RecAccNameCN>" + this.reqParam.get("RecAccNameCN") + "</RecAccNameCN>\n");
/*  78 */       sbXml.append("          <RecAccNameEN></RecAccNameEN>\n");
/*  79 */       sbXml.append("          <SysIOFlg>2</SysIOFlg>\n");
/*  80 */       sbXml.append("          <IsSameCity></IsSameCity>\n");
/*  81 */       sbXml.append("          <RecICBCCode></RecICBCCode>\n");
/*  82 */       sbXml.append("          <RecCityName>" + this.reqParam.get("RecCityName") + "</RecCityName>\n");
/*  83 */       sbXml.append("          <RecBankNo></RecBankNo>\n");
/*  84 */       sbXml.append("          <RecBankName>" + this.reqParam.get("RecBankName") + "</RecBankName>\n");
/*  85 */       sbXml.append("          <CurrType>001</CurrType>\n");
/*  86 */       sbXml.append("          <PayAmt>" + this.reqParam.get("PayAmt") + "</PayAmt>\n");
/*  87 */       sbXml.append("          <UseCode></UseCode>\n");
/*  88 */       sbXml.append("          <UseCN>" + this.reqParam.get("Name") + "</UseCN>\n");
/*  89 */       sbXml.append("          <EnSummary></EnSummary>\n");
/*  90 */       sbXml.append("          <PostScript></PostScript>\n");
/*  91 */       sbXml.append("          <Summary></Summary>\n");
/*  92 */       sbXml.append("          <Ref></Ref>\n");
/*  93 */       sbXml.append("          <Oref></Oref>\n");
/*  94 */       sbXml.append("          <ERPSqn></ERPSqn>\n");
/*  95 */       sbXml.append("          <BusCode></BusCode>\n");
/*  96 */       sbXml.append("          <ERPcheckno></ERPcheckno>\n");
/*  97 */       sbXml.append("          <CrvouhType></CrvouhType>\n");
/*  98 */       sbXml.append("          <CrvouhName></CrvouhName>\n");
/*  99 */       sbXml.append("          <CrvouhNo></CrvouhNo>\n");
/* 100 */       sbXml.append("          <ReqReserved3></ReqReserved3>\n");
/* 101 */       sbXml.append("          <ReqReserved4></ReqReserved4>\n");
/* 102 */       sbXml.append("        </rd>\n");
/* 103 */       sbXml.append("      </in>\n");
/* 104 */       sbXml.append("    </eb>\n");
/* 105 */       sbXml.append("  </CMS>\n");
/* 106 */     } else if (this.reqType == 0) {
/* 107 */       sbXml.append("<?xml version=\"1.0\" encoding = \"GB2312\"?>\n");
/* 108 */       sbXml.append("  <CMS>\n");
/* 109 */       sbXml.append("    <eb>\n");
/* 110 */       sbXml.append("      <pub>\n");
/* 111 */       sbXml.append("        <TransCode>PAYENT</TransCode>\n");
/* 112 */       sbXml.append("        <CIS>120890000582986</CIS>\n");
/* 113 */       sbXml.append("        <BankCode>102</BankCode>\n");
/* 114 */       sbXml.append("        <ID>ywsbcs1.y.1208</ID>\n");
/* 115 */       sbXml.append("        <TranDate>" + MiscUtil.getCurrentTimeStr("now").substring(0, 8) + "</TranDate>\n");
/* 116 */       sbXml.append("        <TranTime>" + MiscUtil.getCurrentTimeStr("now").substring(8) + "</TranTime>\n");
/* 117 */       sbXml.append("        <fSeqno>" + this.packageId + "</fSeqno>\n");
/* 118 */       sbXml.append("      </pub>\n");
/* 119 */       sbXml.append("      <in>\n");
/* 120 */       sbXml.append("        <OnlBatF>1</OnlBatF>\n");
/* 121 */       sbXml.append("        <SettleMode>0</SettleMode>\n");
/* 122 */       sbXml.append("        <TotalNum>1</TotalNum>\n");
/* 123 */       sbXml.append("        <TotalAmt>" + this.reqParam.get("PayAmt") + "</TotalAmt>\n");
/* 124 */       sbXml.append("        <SignTime>" + MiscUtil.getCurrentTimeStr() + "</SignTime>\n");
/* 125 */       sbXml.append("        <ReqReserved1></ReqReserved1>\n");
/* 126 */       sbXml.append("        <ReqReserved2></ReqReserved2>\n");
/* 127 */       sbXml.append("        <rd>\n");
/* 128 */       sbXml.append("          <iSeqno>" + this.packageId + "</iSeqno>\n");
/* 129 */       sbXml.append("          <ReimburseNo></ReimburseNo>\n");
/* 130 */       sbXml.append("          <ReimburseNum></ReimburseNum>\n");
/* 131 */       sbXml.append("          <StartDate></StartDate>\n");
/* 132 */       sbXml.append("          <StartTime></StartTime>\n");
/* 133 */       sbXml.append("          <PayType>1</PayType>\n");
/* 134 */       sbXml.append("          <PayAccNo>" + this.reqParam.get("PayAccNo") + "</PayAccNo>\n");
/* 135 */       sbXml.append("          <PayAccNameCN>" + this.reqParam.get("PayAccNameCN") + "</PayAccNameCN>\n");
/* 136 */       sbXml.append("          <PayAccNameEN></PayAccNameEN>\n");
/* 137 */       sbXml.append("          <RecAccNo>" + this.reqParam.get("RecAccNo") + "</RecAccNo>\n");
/* 138 */       sbXml.append("          <RecAccNameCN>" + this.reqParam.get("RecAccNameCN") + "</RecAccNameCN>\n");
/* 139 */       sbXml.append("          <RecAccNameEN></RecAccNameEN>\n");
/* 140 */       sbXml.append("          <SysIOFlg>2</SysIOFlg>\n");
/* 141 */       sbXml.append("          <IsSameCity></IsSameCity>\n");
/* 142 */       sbXml.append("          <Prop>0</Prop>\n");
/* 143 */       sbXml.append("          <RecICBCCode></RecICBCCode>\n");
/* 144 */       sbXml.append("          <RecCityName>" + this.reqParam.get("RecCityName") + "</RecCityName>\n");
/* 145 */       sbXml.append("          <RecBankNo></RecBankNo>\n");
/* 146 */       sbXml.append("          <RecBankName>" + this.reqParam.get("RecBankName") + "</RecBankName>\n");
/* 147 */       sbXml.append("          <CurrType>001</CurrType>\n");
/* 148 */       sbXml.append("          <PayAmt>" + this.reqParam.get("PayAmt") + "</PayAmt>\n");
/* 149 */       sbXml.append("          <UseCode></UseCode>\n");
/* 150 */       sbXml.append("          <UseCN>" + this.reqParam.get("Name") + "</UseCN>\n");
/* 151 */       sbXml.append("          <EnSummary></EnSummary>\n");
/* 152 */       sbXml.append("          <PostScript></PostScript>\n");
/* 153 */       sbXml.append("          <Summary></Summary>\n");
/* 154 */       sbXml.append("          <Ref></Ref>\n");
/* 155 */       sbXml.append("          <Oref></Oref>\n");
/* 156 */       sbXml.append("          <ERPSqn></ERPSqn>\n");
/* 157 */       sbXml.append("          <BusCode></BusCode>\n");
/* 158 */       sbXml.append("          <ERPcheckno></ERPcheckno>\n");
/* 159 */       sbXml.append("          <CrvouhType></CrvouhType>\n");
/* 160 */       sbXml.append("          <CrvouhName></CrvouhName>\n");
/* 161 */       sbXml.append("          <CrvouhNo></CrvouhNo>\n");
/* 162 */       sbXml.append("          <ReqReserved3></ReqReserved3>\n");
/* 163 */       sbXml.append("          <ReqReserved4></ReqReserved4>\n");
/* 164 */       sbXml.append("        </rd>\n");
/* 165 */       sbXml.append("      </in>\n");
/* 166 */       sbXml.append("    </eb>\n");
/* 167 */       sbXml.append("  </CMS>\n");
/* 168 */     } else if (this.reqType == 3) {
/* 169 */       sbXml.append("<?xml version=\"1.0\" encoding = \"GBK\"?>\n");
/* 170 */       sbXml.append("  <CMS>\n");
/* 171 */       sbXml.append("    <eb>\n");
/* 172 */       sbXml.append("      <pub>\n");
/* 173 */       sbXml.append("        <TransCode>QPAYPER</TransCode>\n");
/* 174 */       sbXml.append("        <CIS>120890000582986</CIS>\n");
/* 175 */       sbXml.append("        <BankCode>102</BankCode>\n");
/* 176 */       sbXml.append("        <ID>ywsbcs1.y.1208</ID>\n");
/* 177 */       sbXml.append("        <TranDate>" + MiscUtil.getCurrentTimeStr("now").substring(0, 8) + "</TranDate>\n");
/* 178 */       sbXml.append("        <TranTime>" + MiscUtil.getCurrentTimeStr("now").substring(8) + "</TranTime>\n");
/* 179 */       sbXml.append("        <fSeqno>" + this.packageId + "</fSeqno>\n");
/* 180 */       sbXml.append("      </pub>\n");
/* 181 */       sbXml.append("      <in>\n");
/* 182 */       sbXml.append("        <QryfSeqno>" + this.reqParam.get("QryfSeqno") + "</QryfSeqno>\n");
/* 183 */       sbXml.append("        <QrySerialNo>" + this.reqParam.get("QrySerialNo") + "</QrySerialNo>\n");
/* 184 */       sbXml.append("        <ReqReserved1></ReqReserved1>\n");
/* 185 */       sbXml.append("        <ReqReserved2></ReqReserved2>\n");
/* 186 */       sbXml.append("        <rd>\n");
/* 187 */       sbXml.append("          <iSeqno>" + this.packageId + "</iSeqno>\n");
/* 188 */       sbXml.append("          <QryiSeqno>" + this.reqParam.get("QryfSeqno") + "</QryiSeqno>\n");
/* 189 */       sbXml.append("          <QryOrderNo>" + this.reqParam.get("QryOrderNo") + "</QryOrderNo>\n");
/* 190 */       sbXml.append("          <ReqReserved3></ReqReserved3>\n");
/* 191 */       sbXml.append("          <ReqReserved4></ReqReserved4>\n");
/* 192 */       sbXml.append("        </rd>\n");
/* 193 */       sbXml.append("      </in>\n");
/* 194 */       sbXml.append("    </eb>\n");
/* 195 */       sbXml.append("  </CMS>\n");
/* 196 */     } else if (this.reqType == 2) {
/* 197 */       sbXml.append("<?xml version=\"1.0\" encoding = \"GBK\"?>\n");
/* 198 */       sbXml.append("  <CMS>\n");
/* 199 */       sbXml.append("    <eb>\n");
/* 200 */       sbXml.append("      <pub>\n");
/* 201 */       sbXml.append("        <TransCode>QPAYENT</TransCode>\n");
/* 202 */       sbXml.append("        <CIS>120890000582986</CIS>\n");
/* 203 */       sbXml.append("        <BankCode>102</BankCode>\n");
/* 204 */       sbXml.append("        <ID>ywsbcs1.y.1208</ID>\n");
/* 205 */       sbXml.append("        <TranDate>" + MiscUtil.getCurrentTimeStr("now").substring(0, 8) + "</TranDate>\n");
/* 206 */       sbXml.append("        <TranTime>" + MiscUtil.getCurrentTimeStr("now").substring(8) + "</TranTime>\n");
/* 207 */       sbXml.append("        <fSeqno>" + this.packageId + "</fSeqno>\n");
/* 208 */       sbXml.append("      </pub>\n");
/* 209 */       sbXml.append("      <in>\n");
/* 210 */       sbXml.append("        <QryfSeqno>" + this.reqParam.get("QryfSeqno") + "</QryfSeqno>\n");
/* 211 */       sbXml.append("        <QrySerialNo>" + this.reqParam.get("QrySerialNo") + "</QrySerialNo>\n");
/* 212 */       sbXml.append("        <ReqReserved1></ReqReserved1>\n");
/* 213 */       sbXml.append("        <ReqReserved2></ReqReserved2>\n");
/* 214 */       sbXml.append("        <rd>\n");
/* 215 */       sbXml.append("          <iSeqno>" + this.packageId + "</iSeqno>\n");
/* 216 */       sbXml.append("          <QryiSeqno>" + this.reqParam.get("QryfSeqno") + "</QryiSeqno>\n");
/* 217 */       sbXml.append("          <QryOrderNo>" + this.reqParam.get("QryOrderNo") + "</QryOrderNo>\n");
/* 218 */       sbXml.append("          <ReqReserved3></ReqReserved3>\n");
/* 219 */       sbXml.append("          <ReqReserved4></ReqReserved4>\n");
/* 220 */       sbXml.append("        </rd>\n");
/* 221 */       sbXml.append("      </in>\n");
/* 222 */       sbXml.append("    </eb>\n");
/* 223 */       sbXml.append("  </CMS>\n");
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 230 */     return sbXml.toString();
/*     */   }
/*     */   
/*     */   protected void setReqParam(String key, Object value) {
/* 234 */     this.reqParam.put(key, value);
/*     */   }
/*     */   
/*     */   protected void removeReqParam(String key) {
/* 238 */     this.reqParam.remove(key);
/*     */   }
/*     */   
/*     */   public String getPackageId() throws AppException {
/* 242 */     return this.packageId;
/*     */   }
/*     */   
/*     */   public int getReqType() {
/* 246 */     return this.reqType;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\netbank\bs\RequestMessage.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
