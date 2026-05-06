/*     */ package WEB.com.insigma.siis.local.business.medicalmgmt.common.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.OrgIntelligentSearchBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.FinanacePayAssistantDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.FinancePayDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.FinancePayItemDTO;
/*     */ import com.insigma.siis.local.business.finance.bs.FinanceInterface;
/*     */ import com.insigma.siis.local.business.medicalmgmt.common.bs.GetFinancialInterfaceDTO;
/*     */ import net.sf.json.JSONArray;
/*     */ import net.sf.json.JSONObject;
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
/*     */ public class GetFinancialInterfaceBS
/*     */ {
/*     */   public static void getFinancialInterface(GetFinancialInterfaceDTO gfidto) throws AppException {
/*  26 */     FinancePayDTO fp = new FinancePayDTO();
/*  27 */     fp.setAaa121(gfidto.getAaa121());
/*  28 */     fp.setAaz002(gfidto.getAaz002());
/*  29 */     fp.setAae002(gfidto.getAae002());
/*  30 */     fp.setAae145(gfidto.getAae145());
/*  31 */     fp.setEad031(gfidto.getEad031());
/*  32 */     fp.setAaz001(gfidto.getAaz001());
/*  33 */     fp.setAac001(gfidto.getAac001());
/*  34 */     fp.setAae011(gfidto.getAae011());
/*  35 */     FinanacePayAssistantDTO fpa = new FinanacePayAssistantDTO();
/*  36 */     fpa.setAaz159(gfidto.getAaz159());
/*  37 */     gfidto.getAaz001();
/*     */ 
/*     */ 
/*     */     
/*  41 */     fpa.setEac001(gfidto.getEac001());
/*  42 */     fpa.setAac003(gfidto.getAac003());
/*  43 */     fpa.setAaa121(gfidto.getAaa121());
/*     */     
/*  45 */     FinancePayItemDTO fpidto = new FinancePayItemDTO();
/*  46 */     fpidto.setAaa157(gfidto.getAaa157());
/*  47 */     fpidto.setEad018(gfidto.getEad018());
/*  48 */     StringBuffer sb = new StringBuffer();
/*  49 */     JSONObject jsonin = JSONObject.fromObject(fp);
/*  50 */     sb.append(jsonin.toString());
/*  51 */     sb.append(";");
/*  52 */     JSONArray jsonarr = JSONArray.fromObject(fpidto);
/*  53 */     sb.append(jsonarr.toString());
/*  54 */     sb.append(";");
/*  55 */     jsonin = JSONObject.fromObject(fpa);
/*  56 */     sb.append(jsonin.toString());
/*  57 */     String jsonout = (new FinanceInterface()).financeinterface(sb.toString());
/*  58 */     JSONObject jsonobj = JSONObject.fromObject(jsonout);
/*  59 */     if (jsonobj.getInt("ri_ret") != 0) {
/*  60 */       throw new AppException("璋冪敤璐㈠姟鎺ュ彛澶辫触锛? + jsonobj.getString("rv_msg"));
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static String getFinancialInterface1(GetFinancialInterfaceDTO gfidto) throws AppException {
/*  69 */     FinancePayDTO fp = new FinancePayDTO();
/*  70 */     fp.setAaa121(gfidto.getAaa121());
/*  71 */     fp.setAaz002(gfidto.getAaz002());
/*  72 */     fp.setAae002(gfidto.getAae002());
/*  73 */     fp.setAae145(gfidto.getAae145());
/*  74 */     fp.setEad031(gfidto.getEad031());
/*  75 */     fp.setAaz001(gfidto.getAaz001());
/*  76 */     fp.setAae011(gfidto.getAae011());
/*  77 */     FinanacePayAssistantDTO fpa = new FinanacePayAssistantDTO();
/*  78 */     fpa.setAab019("10");
/*  79 */     fpa.setAaa121(gfidto.getAaa121());
/*  80 */     FinancePayItemDTO fpidto = new FinancePayItemDTO();
/*  81 */     fpidto.setAaa157(gfidto.getAaa157());
/*  82 */     fpidto.setEad018(gfidto.getEad018());
/*  83 */     StringBuffer sb = new StringBuffer();
/*  84 */     JSONObject jsonin = JSONObject.fromObject(fp);
/*  85 */     sb.append(jsonin.toString());
/*  86 */     sb.append(";");
/*  87 */     JSONArray jsonarr = JSONArray.fromObject(fpidto);
/*  88 */     sb.append(jsonarr.toString());
/*  89 */     sb.append(";");
/*  90 */     jsonin = JSONObject.fromObject(fpa);
/*  91 */     sb.append(jsonin.toString());
/*  92 */     String jsonout = (new FinanceInterface()).financeinterface(sb.toString());
/*  93 */     JSONObject jsonobj = JSONObject.fromObject(jsonout);
/*  94 */     if (jsonobj.getInt("ri_ret") != 0) {
/*  95 */       throw new AppException("璋冪敤璐㈠姟鎺ュ彛澶辫触锛? + jsonobj.getString("rv_msg"));
/*     */     }
/*  97 */     return jsonout;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void getFinancialInterface3(GetFinancialInterfaceDTO gfidto) throws AppException {
/* 105 */     FinancePayDTO fp = new FinancePayDTO();
/* 106 */     OrgIntelligentSearchBS oisbs = new OrgIntelligentSearchBS();
/* 107 */     fp.setAaa121(gfidto.getAaa121());
/* 108 */     fp.setAaz002(gfidto.getAaz002());
/* 109 */     fp.setAae002(gfidto.getAae002());
/* 110 */     fp.setAae145(gfidto.getAae145());
/* 111 */     fp.setEad031(gfidto.getEad031());
/* 112 */     fp.setAaz001(gfidto.getAaz001());
/* 113 */     fp.setAac001(gfidto.getAac001());
/* 114 */     fp.setAae011(gfidto.getAae011());
/* 115 */     FinanacePayAssistantDTO fpa = new FinanacePayAssistantDTO();
/* 116 */     fpa.setAaz159(gfidto.getAaz159());
/* 117 */     if (gfidto.getAaz001() != null)
/*     */     {
/*     */       
/* 120 */       fpa.setAab019(oisbs.getOrgInfoByEab001(gfidto.getEab001()).getAab019());
/*     */     }
/* 122 */     fpa.setEac001(gfidto.getEac001());
/* 123 */     fpa.setAac003(gfidto.getAac003());
/* 124 */     fpa.setAaa121(gfidto.getAaa121());
/* 125 */     FinancePayItemDTO fpidto = new FinancePayItemDTO();
/* 126 */     fpidto.setAaa157(gfidto.getAaa157());
/* 127 */     fpidto.setEad018(gfidto.getEad018());
/* 128 */     StringBuffer sb = new StringBuffer();
/* 129 */     JSONObject jsonin = JSONObject.fromObject(fp);
/* 130 */     sb.append(jsonin.toString());
/* 131 */     sb.append(";");
/* 132 */     JSONArray jsonarr = JSONArray.fromObject(fpidto);
/* 133 */     sb.append(jsonarr.toString());
/* 134 */     sb.append(";");
/* 135 */     jsonin = JSONObject.fromObject(fpa);
/* 136 */     sb.append(jsonin.toString());
/* 137 */     String jsonout = (new FinanceInterface()).financeinterface(sb.toString());
/* 138 */     JSONObject jsonobj = JSONObject.fromObject(jsonout);
/* 139 */     if (jsonobj.getInt("ri_ret") != 0)
/* 140 */       throw new AppException("璋冪敤璐㈠姟鎺ュ彛澶辫触锛? + jsonobj.getString("rv_msg")); 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\common\bs\GetFinancialInterfaceBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
