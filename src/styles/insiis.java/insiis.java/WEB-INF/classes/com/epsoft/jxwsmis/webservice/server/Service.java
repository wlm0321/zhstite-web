/*     */ package WEB.com.epsoft.jxwsmis.webservice.server;
/*     */ 
/*     */ import com.insigma.siis.local.webservice.CZCollectionTradeBS;
/*     */ import com.insigma.siis.local.webservice.CZCollectionTradeLogBS;
/*     */ import com.insigma.siis.local.webservice.CZCollectionTradeService;
/*     */ import com.insigma.siis.local.webservice.dto.getapppayinfo.RootRequestDTO;
/*     */ import com.insigma.siis.local.webservice.dto.getapppayinfo.RootResponseDTO;
/*     */ import com.insigma.siis.local.webservice.dto.getpayinfo.RootRequestDTO;
/*     */ import com.insigma.siis.local.webservice.dto.getpayinfo.RootResponseDTO;
/*     */ import com.insigma.siis.local.webservice.dto.getrefundinfo.RootRequestDTO;
/*     */ import com.insigma.siis.local.webservice.dto.getrefundinfo.RootResponseDTO;
/*     */ import com.insigma.siis.local.webservice.util.JXUtil;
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
/*     */ public class Service
/*     */ {
/*     */   public String Get_AppPay_Infos(String sendinfo) {
/*  43 */     String remip = CZCollectionTradeService.getClientIp();
/*     */     
/*  45 */     System.out.println("浼犲叆鎶ユ枃锛? + sendinfo);
/*  46 */     RootRequestDTO send = null;
/*  47 */     String ret = null;
/*     */     try {
/*  49 */       CZCollectionTradeBS bs = new CZCollectionTradeBS();
/*  50 */       String tradeid = CZCollectionTradeLogBS.getTradeID();
/*     */       
/*  52 */       send = 
/*  53 */         (RootRequestDTO)JXUtil.jxInParse(
/*  54 */           "application/xml", 
/*  55 */           sendinfo, 
/*  56 */           RootRequestDTO.class);
/*     */       
/*  58 */       CZCollectionTradeLogBS.insertTradeLog(tradeid, sendinfo, 
/*  59 */           "Get_AppPay_Infos", remip);
/*     */       
/*  61 */       RootResponseDTO retdto = bs
/*  62 */         .execGetAppPayInfos(send, tradeid);
/*  63 */       retdto.setERRMSG(retdto.getIS_SUCCESS().getVALUE());
/*     */ 
/*     */       
/*  66 */       ret = (String)JXUtil.jxOutPackage("application/xml", retdto);
/*     */       
/*  68 */       System.out.println("杩斿洖鎶ユ枃锛? + ret);
/*  69 */       CZCollectionTradeLogBS.updateTradeLog(tradeid, ret);
/*  70 */       System.out.println("鏂规硶 Get_AppPay_Infos 娴嬭瘯鎴愬姛锛?);
/*  71 */     } catch (Exception e) {
/*     */       
/*  73 */       e.printStackTrace();
/*  74 */       return e.getMessage();
/*     */     } 
/*  76 */     return ret;
/*     */   }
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
/*     */   public String Get_AppPay_Info(String sendinfo) {
/*  92 */     String remip = CZCollectionTradeService.getClientIp();
/*     */     
/*  94 */     System.out.println("浼犲叆鎶ユ枃锛? + sendinfo);
/*  95 */     RootRequestDTO send = null;
/*  96 */     String ret = null;
/*     */     try {
/*  98 */       CZCollectionTradeBS bs = new CZCollectionTradeBS();
/*  99 */       String tradeid = CZCollectionTradeLogBS.getTradeID();
/*     */       
/* 101 */       send = 
/* 102 */         (RootRequestDTO)JXUtil.jxInParse(
/* 103 */           "application/xml", 
/* 104 */           sendinfo, 
/* 105 */           RootRequestDTO.class);
/*     */       
/* 107 */       CZCollectionTradeLogBS.insertTradeLog(tradeid, sendinfo, "Get_AppPay_Info", remip);
/*     */       
/* 109 */       RootResponseDTO retdto = bs
/* 110 */         .execGetAppPayInfo(send, tradeid);
/* 111 */       retdto.setERRMSG(retdto.getIS_SUCCESS().getVALUE());
/*     */       
/* 113 */       ret = (String)JXUtil.jxOutPackage("application/xml", retdto);
/*     */       
/* 115 */       CZCollectionTradeLogBS.updateTradeLog(tradeid, ret);
/* 116 */       System.out.println("鏂规硶  Get_AppPay_Info 娴嬭瘯鎴愬姛锛?);
/* 117 */       System.out.println("杩斿洖鎶ユ枃锛? + sendinfo);
/* 118 */     } catch (Exception e) {
/*     */       
/* 120 */       e.printStackTrace();
/* 121 */       return e.getMessage();
/*     */     } 
/* 123 */     return ret;
/*     */   }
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
/*     */   public String GetPay_Info(String sendinfo) {
/* 139 */     String remip = CZCollectionTradeService.getClientIp();
/*     */     
/* 141 */     System.out.println("浼犲叆鎶ユ枃锛? + sendinfo);
/* 142 */     RootRequestDTO send = null;
/* 143 */     String ret = null;
/*     */     try {
/* 145 */       CZCollectionTradeBS bs = new CZCollectionTradeBS();
/* 146 */       String tradeid = CZCollectionTradeLogBS.getTradeID();
/*     */       
/* 148 */       send = 
/* 149 */         (RootRequestDTO)JXUtil.jxInParse(
/* 150 */           "application/xml", 
/* 151 */           sendinfo, 
/* 152 */           RootRequestDTO.class);
/*     */       
/* 154 */       CZCollectionTradeLogBS.insertTradeLog(tradeid, sendinfo, 
/* 155 */           "GetPay_Info", remip);
/*     */       
/* 157 */       RootResponseDTO retdto = bs
/* 158 */         .execGetPayInfo(send, tradeid);
/*     */       
/* 160 */       ret = (String)JXUtil.jxOutPackage("application/xml", retdto);
/*     */       
/* 162 */       CZCollectionTradeLogBS.updateTradeLog(tradeid, ret);
/* 163 */       System.out.println("鏂规硶  GetPay_Info 娴嬭瘯鎴愬姛锛?);
/* 164 */       System.out.println("杩斿洖鎶ユ枃锛? + ret);
/* 165 */     } catch (Exception e) {
/*     */       
/* 167 */       e.printStackTrace();
/* 168 */       return e.getMessage();
/*     */     } 
/* 170 */     return ret;
/*     */   }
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
/*     */   public String GetReFund_Info(String sendinfo) {
/* 186 */     String remip = CZCollectionTradeService.getClientIp();
/*     */     
/* 188 */     System.out.println("浼犲叆鎶ユ枃锛? + sendinfo);
/* 189 */     RootRequestDTO send = null;
/* 190 */     String ret = null;
/*     */     try {
/* 192 */       CZCollectionTradeBS bs = new CZCollectionTradeBS();
/* 193 */       String tradeid = CZCollectionTradeLogBS.getTradeID();
/*     */       
/* 195 */       send = 
/* 196 */         (RootRequestDTO)JXUtil.jxInParse(
/* 197 */           "application/xml", 
/* 198 */           sendinfo, 
/* 199 */           RootRequestDTO.class);
/*     */       
/* 201 */       CZCollectionTradeLogBS.insertTradeLog(tradeid, sendinfo, 
/* 202 */           "GetReFund_Info", remip);
/*     */       
/* 204 */       RootResponseDTO retdto = bs
/* 205 */         .execGetReFundInfo(send, tradeid);
/* 206 */       retdto.setERRMSG(retdto.getIS_SUCCESS().getVALUE());
/*     */       
/* 208 */       ret = (String)JXUtil.jxOutPackage("application/xml", retdto);
/*     */       
/* 210 */       CZCollectionTradeLogBS.updateTradeLog(tradeid, ret);
/*     */     
/*     */     }
/* 213 */     catch (Exception e) {
/*     */       
/* 215 */       e.printStackTrace();
/* 216 */       return e.getMessage();
/*     */     } 
/* 218 */     return ret;
/*     */   }
/*     */   
/*     */   public String Get_Basic_Info(String sendinfo) throws Exception {
/* 222 */     CZCollectionTradeService tradeservice = new CZCollectionTradeService();
/* 223 */     String ret = tradeservice.Get_Basic_Info(sendinfo);
/* 224 */     return ret;
/*     */   }
/*     */   
/*     */   public String GetSearchPay_Info(String sendinfo) throws Exception {
/* 228 */     CZCollectionTradeService tradeservice = new CZCollectionTradeService();
/* 229 */     String ret = tradeservice.GetSearchPay_Info(sendinfo);
/* 230 */     return ret;
/*     */   }
/*     */   
/*     */   public String SetReFund_Info(String sendinfo) throws Exception {
/* 234 */     CZCollectionTradeService tradeservice = new CZCollectionTradeService();
/* 235 */     String ret = tradeservice.SetReFund_Info(sendinfo);
/* 236 */     return ret;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\epsoft\jxwsmis\webservice\server\Service.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
