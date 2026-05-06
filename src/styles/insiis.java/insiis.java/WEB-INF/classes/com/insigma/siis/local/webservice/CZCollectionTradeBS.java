/*     */ package WEB.com.insigma.siis.local.webservice;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.siis.local.webservice.CZCollectionTradeLogBS;
/*     */ import com.insigma.siis.local.webservice.CZCollecttionDBUtil;
/*     */ import com.insigma.siis.local.webservice.CZCollecttionTradeBathBS;
/*     */ import com.insigma.siis.local.webservice.ErrorMessage;
/*     */ import com.insigma.siis.local.webservice.dto.getapppayinfo.GetAppPayInfoDTO;
/*     */ import com.insigma.siis.local.webservice.dto.getapppayinfo.GetAppPayInfosDTO;
/*     */ import com.insigma.siis.local.webservice.dto.getapppayinfo.RootRequestDTO;
/*     */ import com.insigma.siis.local.webservice.dto.getapppayinfo.RootResponseDTO;
/*     */ import com.insigma.siis.local.webservice.dto.getpayinfo.GetPayInfoDTO;
/*     */ import com.insigma.siis.local.webservice.dto.getpayinfo.RootRequestDTO;
/*     */ import com.insigma.siis.local.webservice.dto.getpayinfo.RootResponseDTO;
/*     */ import com.insigma.siis.local.webservice.dto.getrefundinfo.GetReFundInfoDTO;
/*     */ import com.insigma.siis.local.webservice.dto.getrefundinfo.RootRequestDTO;
/*     */ import com.insigma.siis.local.webservice.dto.getrefundinfo.RootResponseDTO;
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
/*     */ public class CZCollectionTradeBS
/*     */ {
/*     */   public RootResponseDTO execGetAppPayInfos(RootRequestDTO send, String tradeid) {
/*  33 */     RootResponseDTO ret = null;
/*  34 */     GetAppPayInfosDTO params = new GetAppPayInfosDTO(send);
/*  35 */     CZCollecttionDBUtil dbutil = new CZCollecttionDBUtil();
/*     */     
/*     */     try {
/*  38 */       ret = dbutil.execGetAppPayInfos(tradeid, params);
/*  39 */       ret.setREQUEST(send.getREQUEST());
/*  40 */     } catch (AppException e) {
/*     */       
/*  42 */       ret = new RootResponseDTO();
/*  43 */       ret.setREQUEST(send.getREQUEST());
/*  44 */       ret.getIS_SUCCESS().setCODE("99");
/*  45 */       ret.getIS_SUCCESS().setVALUE(e.getMessage());
/*     */     } 
/*  47 */     return ret;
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
/*     */   public RootResponseDTO execGetAppPayInfo(RootRequestDTO send, String tradeid) {
/*  62 */     RootResponseDTO ret = null;
/*  63 */     GetAppPayInfoDTO params = new GetAppPayInfoDTO(send);
/*  64 */     CZCollecttionDBUtil dbutil = new CZCollecttionDBUtil();
/*     */     
/*     */     try {
/*  67 */       ret = dbutil.execGetAppPayInfo(tradeid, params);
/*  68 */       ret.setREQUEST(send.getREQUEST());
/*  69 */     } catch (AppException e) {
/*     */       
/*  71 */       ret = new RootResponseDTO();
/*  72 */       ret.setREQUEST(send.getREQUEST());
/*  73 */       ret.getIS_SUCCESS().setCODE("99");
/*  74 */       ret.getIS_SUCCESS().setVALUE(e.getMessage());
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
/*     */   public RootResponseDTO execGetPayInfo(RootRequestDTO send, String tradeid) {
/*  90 */     RootResponseDTO ret = null;
/*  91 */     GetPayInfoDTO params = new GetPayInfoDTO(send);
/*  92 */     CZCollecttionDBUtil dbutil = new CZCollecttionDBUtil();
/*     */     
/*     */     try {
/*  95 */       ret = dbutil.execGetPayInfo(tradeid, params);
/*  96 */     } catch (AppException e) {
/*     */       
/*  98 */       ret = new RootResponseDTO();
/*  99 */       ret.getIS_SUCCESS().setCODE("99");
/* 100 */       ret.getIS_SUCCESS().setVALUE(e.getMessage());
/*     */     } 
/* 102 */     return ret;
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
/*     */   public RootResponseDTO execGetReFundInfo(RootRequestDTO send, String tradeid) {
/* 197 */     RootResponseDTO ret = null;
/* 198 */     GetReFundInfoDTO params = new GetReFundInfoDTO(send);
/* 199 */     CZCollecttionDBUtil dbutil = new CZCollecttionDBUtil();
/*     */     
/*     */     try {
/* 202 */       ret = dbutil.execGetReFundInfo(tradeid, params);
/* 203 */     } catch (AppException e) {
/*     */       
/* 205 */       ret = new RootResponseDTO();
/* 206 */       ret.getIS_SUCCESS().setCODE("99");
/* 207 */       ret.getIS_SUCCESS().setVALUE(e.getMessage());
/*     */     } 
/* 209 */     return ret;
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
/*     */   
/*     */   public ErrorMessage getDZFileByDate(String appdate) throws AppException {
/* 430 */     ErrorMessage erro = new ErrorMessage();
/*     */     
/* 432 */     String tradeid = CZCollectionTradeLogBS.getTradeID();
/* 433 */     CZCollecttionTradeBathBS bbs = new CZCollecttionTradeBathBS();
/* 434 */     bbs.downloadSingleAccountFile(tradeid, appdate, 
/* 435 */         "1");
/*     */     
/* 437 */     CZCollecttionDBUtil dbs = new CZCollecttionDBUtil();
/* 438 */     dbs.afterReceiveSingleAccountFile(tradeid);
/* 439 */     return erro;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\webservice\CZCollectionTradeBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
