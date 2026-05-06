/*     */ package WEB.com.insigma.siis.local.webservice;
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.feishuijiekou.entity.Cz30;
/*     */ import com.insigma.siis.local.business.feishuijiekou.entity.Cz31;
/*     */ import com.insigma.siis.local.business.feishuijiekou.entity.Cz32;
/*     */ import com.insigma.siis.local.webservice.CZCollectionTradeBS;
/*     */ import com.insigma.siis.local.webservice.CZCollectionTradeLogBS;
/*     */ import com.insigma.siis.local.webservice.dto.getbasicinfo.DetailDTO;
/*     */ import com.insigma.siis.local.webservice.dto.getbasicinfo.ProjectDTO;
/*     */ import com.insigma.siis.local.webservice.dto.getbasicinfo.RootResponseDTO;
/*     */ import com.insigma.siis.local.webservice.dto.getpayinfo.RootRequestDTO;
/*     */ import com.insigma.siis.local.webservice.dto.getsearchpayinfo.DetailDTO;
/*     */ import com.insigma.siis.local.webservice.dto.getsearchpayinfo.RootResponseDTO;
/*     */ import com.insigma.siis.local.webservice.sty.wsclient.RemottingService;
/*     */ import com.insigma.siis.local.webservice.sty.wsclient.RemottingServiceImplService;
/*     */ import com.insigma.siis.local.webservice.util.JXUtil;
/*     */ import javax.servlet.http.HttpServletRequest;
/*     */ import org.apache.axis2.context.MessageContext;
/*     */ 
/*     */ public class CZCollectionTradeService {
/*     */   public static String getClientIp() {
/*  24 */     MessageContext mc = MessageContext.getCurrentMessageContext();
/*  25 */     HttpServletRequest request = (HttpServletRequest)mc
/*  26 */       .getProperty(HTTPConstants.MC_HTTP_SERVLETREQUEST);
/*  27 */     System.out.println("remote  ip:  " + request.getRemoteAddr());
/*  28 */     return request.getRemoteAddr();
/*     */   }
/*     */ 
/*     */   
/*     */   public String TestSTYService(String sendinfo) {
/*  33 */     String remip = getClientIp();
/*  34 */     System.out.println("浼犲叆鎶ユ枃锛? + sendinfo + "-----|" + remip);
/*  35 */     return "娴嬭瘯鎴愬姛锛?;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String Get_Basic_Info(String sendinfo) throws Exception {
/*  46 */     String tradeid = CZCollectionTradeLogBS.getTradeID();
/*     */     
/*  48 */     String remip = "127.0.0.1";
/*     */     
/*  50 */     CZCollectionTradeLogBS.insertTradeLog(tradeid, sendinfo, 
/*  51 */         "GetBasic_Info", remip);
/*     */ 
/*     */     
/*  54 */     RemottingServiceImplService service = new RemottingServiceImplService();
/*  55 */     RemottingService server = service.getRemottingServiceImplPort();
/*     */     
/*  57 */     String receiveinfo = server.getBasicInfo(sendinfo);
/*     */     
/*  59 */     if ("".equals(receiveinfo) || receiveinfo == null) {
/*  60 */       CZCollectionTradeLogBS.updateTradeLog(tradeid, "");
/*  61 */       throw new AppException("鏈敹鍒拌繑鍥炴姤鏂?");
/*     */     } 
/*     */ 
/*     */     
/*  65 */     CZCollectionTradeLogBS.updateTradeLog(tradeid, receiveinfo);
/*     */ 
/*     */ 
/*     */     
/*  69 */     RootResponseDTO root = (RootResponseDTO)JXUtil.jxInParse(
/*  70 */         "application/xml", receiveinfo, RootResponseDTO.class);
/*     */     
/*  72 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/*  74 */     if (root.getIS_SUCCESS().getCODE().equals("00")) {
/*  75 */       for (int i = 0; i < root.getRESPONSE().getRESULT().getDETAIL().size(); i++) {
/*  76 */         DetailDTO detaildto = root.getRESPONSE().getRESULT().getDETAIL().get(i);
/*  77 */         if (detaildto != null && !detaildto.equals("") && detaildto.getCHANNELNO() != null && !detaildto.getCHANNELNO().equals("")) {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*  88 */           Cz30 cz30 = new Cz30();
/*  89 */           cz30.setTradeid(Long.valueOf(Long.parseLong(tradeid)));
/*  90 */           cz30.setChannelno(detaildto.getCHANNELNO());
/*  91 */           cz30.setChannelname(detaildto.getCHANNELNAME());
/*  92 */           cz30.setRegicode(detaildto.getREGICODE());
/*  93 */           cz30.setReginame(detaildto.getREGINAME());
/*  94 */           cz30.setEntecode(detaildto.getENTECODE());
/*  95 */           cz30.setEntename(detaildto.getENTENAME());
/*  96 */           sess.save(cz30);
/*  97 */           for (int j = 0; j < detaildto.getPROJECT().size(); j++) {
/*  98 */             ProjectDTO projectdto = detaildto.getPROJECT().get(j);
/*  99 */             if (projectdto != null && !projectdto.equals("") && projectdto.getCHITCODE() != null && !projectdto.getCHITCODE().equals("")) {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */               
/* 113 */               Cz31 cz31 = new Cz31();
/* 114 */               cz31.setDwcztradeid(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_DWCZTRADEID").toString())));
/* 115 */               cz31.setTradeid(Long.valueOf(Long.parseLong(tradeid)));
/* 116 */               cz31.setChitcode(projectdto.getCHITCODE());
/* 117 */               cz31.setChitname(projectdto.getCHITNAME());
/* 118 */               cz31.setInitcode(projectdto.getINITCODE());
/* 119 */               cz31.setInitname(projectdto.getINITNAME());
/* 120 */               cz31.setSectioncode(projectdto.getSECTIONCODE());
/* 121 */               cz31.setSectionname(projectdto.getSECTIONNAME());
/* 122 */               cz31.setStandardtype(projectdto.getSTANDARDTYPE());
/* 123 */               cz31.setFixstandard(projectdto.getFIXSTANDARD());
/* 124 */               cz31.setMaxstandard(projectdto.getMAXSTANDARD());
/* 125 */               cz31.setMinstandard(projectdto.getMINSTANDARD());
/* 126 */               sess.save(cz31);
/*     */             } 
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } else {
/*     */       
/* 133 */       System.out.println(root.getERRMSG());
/*     */     } 
/* 135 */     sess.flush();
/* 136 */     return receiveinfo;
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
/*     */   public String GetSearchPay_Info(String sendinfo) throws Exception {
/* 150 */     String tradeid = CZCollectionTradeLogBS.getTradeID();
/*     */     
/* 152 */     String remip = "127.0.0.1";
/*     */     
/* 154 */     CZCollectionTradeLogBS.insertTradeLog(tradeid, sendinfo, 
/* 155 */         "GetSearchPay_Info", remip);
/*     */ 
/*     */     
/* 158 */     RemottingServiceImplService service = new RemottingServiceImplService();
/* 159 */     RemottingService server = service.getRemottingServiceImplPort();
/*     */     
/* 161 */     String receiveinfo = server.getSearchPayInfo(sendinfo);
/*     */     
/* 163 */     if ("".equals(receiveinfo) || receiveinfo == null) {
/* 164 */       CZCollectionTradeLogBS.updateTradeLog(tradeid, "");
/* 165 */       throw new AppException("鏈敹鍒拌繑鍥炴姤鏂?");
/*     */     } 
/*     */ 
/*     */     
/* 169 */     CZCollectionTradeLogBS.updateTradeLog(tradeid, receiveinfo);
/*     */ 
/*     */     
/* 172 */     RootResponseDTO root = (RootResponseDTO)JXUtil.jxInParse(
/* 173 */         "application/xml", receiveinfo, RootResponseDTO.class);
/*     */     
/* 175 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/* 177 */     if (root.getIS_SUCCESS().getCODE().equals("00")) {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 206 */       DetailDTO detaildto = root.getRESPONSE().getRESULT().getDETAIL();
/* 207 */       Cz32 cz32 = new Cz32();
/* 208 */       cz32.setTradeid(Long.valueOf(Long.parseLong(tradeid)));
/* 209 */       cz32.setNoticeno(detaildto.getNOTICENO());
/* 210 */       cz32.setChannelno(detaildto.getCHANNELNO());
/* 211 */       cz32.setOriginalnoticeno(detaildto.getORIGINALNOTICENO());
/* 212 */       cz32.setCheckcode(detaildto.getCHECKCODE());
/* 213 */       cz32.setPaylistno(detaildto.getPAYLISTNO());
/* 214 */       cz32.setPayno(detaildto.getPAYNO());
/* 215 */       cz32.setCertificateno(detaildto.getCERTIFICATENO());
/* 216 */       cz32.setYwcode(detaildto.getYWCODE());
/* 217 */       cz32.setTradecode(detaildto.getTRADECODE());
/* 218 */       cz32.setTradename(detaildto.getTRADENAME());
/* 219 */       cz32.setWaycode(detaildto.getWAYCODE());
/* 220 */       cz32.setWayname(detaildto.getWAYNAME());
/* 221 */       cz32.setTradeno(detaildto.getTRADENO());
/* 222 */       cz32.setTradedate(detaildto.getTRADEDATE());
/* 223 */       cz32.setPaymoney(Double.valueOf(Double.parseDouble(detaildto.getPAYMONEY())));
/* 224 */       cz32.setPaydate(Long.valueOf(Long.parseLong(detaildto.getPAYDATE())));
/* 225 */       cz32.setPaytime(Long.valueOf(Long.parseLong(detaildto.getPAYTIME())));
/*     */       
/* 227 */       sess.save(cz32);
/*     */     } else {
/* 229 */       System.out.println(root.getERRMSG());
/*     */     } 
/* 231 */     sess.flush();
/* 232 */     return receiveinfo;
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
/*     */   public String SetReFund_Info(String sendinfo) throws Exception {
/* 245 */     String tradeid = CZCollectionTradeLogBS.getTradeID();
/*     */     
/* 247 */     String remip = "127.0.0.1";
/*     */     
/* 249 */     CZCollectionTradeLogBS.insertTradeLog(tradeid, sendinfo, 
/* 250 */         "SetReFund_Info", remip);
/*     */ 
/*     */     
/* 253 */     RemottingServiceImplService service = new RemottingServiceImplService();
/* 254 */     RemottingService server = service.getRemottingServiceImplPort();
/*     */     
/* 256 */     String receiveinfo = server.setReFundInfo(sendinfo);
/*     */     
/* 258 */     if ("".equals(receiveinfo) || receiveinfo == null) {
/* 259 */       CZCollectionTradeLogBS.updateTradeLog(tradeid, "");
/* 260 */       throw new AppException("鏈敹鍒拌繑鍥炴姤鏂?");
/*     */     } 
/*     */ 
/*     */     
/* 264 */     CZCollectionTradeLogBS.updateTradeLog(tradeid, receiveinfo);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 284 */     return receiveinfo;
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
/*     */   public String GetPay_Info(String sendinfo) {
/* 404 */     String remip = "127.0.0.1";
/*     */ 
/*     */     
/* 407 */     RootRequestDTO send = null;
/* 408 */     String ret = null;
/*     */     try {
/* 410 */       CZCollectionTradeBS bs = new CZCollectionTradeBS();
/* 411 */       String tradeid = CZCollectionTradeLogBS.getTradeID();
/*     */       
/* 413 */       send = 
/* 414 */         (RootRequestDTO)JXUtil.jxInParse(
/* 415 */           "application/xml", 
/* 416 */           sendinfo, 
/* 417 */           RootRequestDTO.class);
/*     */       
/* 419 */       CZCollectionTradeLogBS.insertTradeLog(tradeid, sendinfo, 
/* 420 */           "GetPay_Info", remip);
/*     */       
/* 422 */       RootResponseDTO retdto = bs
/* 423 */         .execGetPayInfo(send, tradeid);
/*     */       
/* 425 */       ret = (String)JXUtil.jxOutPackage("application/xml", retdto);
/*     */       
/* 427 */       CZCollectionTradeLogBS.updateTradeLog(tradeid, ret);
/*     */     
/*     */     }
/* 430 */     catch (Exception e) {
/*     */       
/* 432 */       e.printStackTrace();
/* 433 */       return e.getMessage();
/*     */     } 
/* 435 */     return ret;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\webservice\CZCollectionTradeService.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
