/*      */ package WEB.com.insigma.siis.local.business.medicalmgmt.medicalexpenseverifymgmt.bs;
/*      */ 
/*      */ import com.fasterxml.jackson.databind.ObjectMapper;
/*      */ import com.insigma.odin.framework.AppException;
/*      */ import com.insigma.odin.framework.BSSupport;
/*      */ import com.insigma.odin.framework.persistence.HBSession;
/*      */ import com.insigma.odin.framework.persistence.HBUtil;
/*      */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*      */ import com.insigma.siis.local.business.finance.bs.BankTypeDTO;
/*      */ import com.insigma.siis.local.business.finance.bs.BankTypeInfo;
/*      */ import com.insigma.siis.local.business.finance.bs.CityCodeDTO;
/*      */ import com.insigma.siis.local.business.finance.bs.CityInfo;
/*      */ import com.insigma.siis.local.business.finance.bs.ProvinceCodeDTO;
/*      */ import com.insigma.siis.local.business.finance.bs.ProvinceInfo;
/*      */ import com.insigma.siis.local.business.finance.bs.QueryCityCodeDTO;
/*      */ import com.insigma.siis.local.business.finance.bs.ResponseContent;
/*      */ import com.insigma.siis.local.business.finance.bs.TradeInfo;
/*      */ import com.insigma.siis.local.business.finance.bs.TransactionDetailstDTO;
/*      */ import com.insigma.siis.local.business.finance.bs.TransferDetailsDTO;
/*      */ import com.insigma.siis.local.business.finance.bs.TransferDetailsInfo;
/*      */ import com.insigma.siis.local.business.finance.bs.TransferResultEnquiryDTO;
/*      */ import com.insigma.siis.local.business.finance.bs.TransferResultEnquiryInfo;
/*      */ import com.insigma.siis.local.business.finance.bs.UnionBankNoDTO;
/*      */ import com.insigma.siis.local.business.finance.entity.Ad11;
/*      */ import com.insigma.siis.local.business.finance.entity.BankTypeInfo;
/*      */ import com.insigma.siis.local.business.finance.entity.CityCodeInfo;
/*      */ import com.insigma.siis.local.business.finance.entity.OperatingRecord;
/*      */ import com.insigma.siis.local.business.finance.entity.OperatingRecordData;
/*      */ import com.insigma.siis.local.business.finance.entity.ProvinceCode;
/*      */ import com.insigma.siis.local.business.finance.entity.TransactionDetailst;
/*      */ import com.insigma.siis.local.business.finance.entity.TransferDetails;
/*      */ import com.insigma.siis.local.common.EnumTranChannel;
/*      */ import com.insigma.siis.local.module.medicalmgmt.bankCorporateDirectLinkage.QueryUnionBankNoDTO;
/*      */ import com.insigma.siis.local.module.medicalmgmt.bankCorporateDirectLinkage.TransferAccountsDTO;
/*      */ import com.insigma.siis.local.module.medicalmgmt.bankCorporateDirectLinkage.TransferDetailsDTO;
/*      */ import com.insigma.siis.local.util.XMLTransferAccountsUtil;
/*      */ import java.io.BufferedReader;
/*      */ import java.io.InputStreamReader;
/*      */ import java.io.PrintWriter;
/*      */ import java.net.URL;
/*      */ import java.net.URLConnection;
/*      */ import java.net.URLEncoder;
/*      */ import java.text.DecimalFormat;
/*      */ import java.text.SimpleDateFormat;
/*      */ import java.util.ArrayList;
/*      */ import java.util.Date;
/*      */ import java.util.HashMap;
/*      */ import java.util.Iterator;
/*      */ import java.util.List;
/*      */ import java.util.Vector;
/*      */ import org.hibernate.Query;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ public class RequestBankCorporateDirectLinkageBS
/*      */   extends BSSupport
/*      */ {
/*      */   private static final String URL = "http://10.82.2.105:9999";
/*      */   private static final String transpondURL = "http://10.82.2.105:7071/bce/yq.do";
/*      */   private static final String custNo = "2000964650";
/*      */   private static final String accountNo = "231000003593833000008";
/*      */   private static final String userId = "000000";
/*      */   private static final String transferAccountsTranCode = "100007";
/*      */   private static final String queryTheDetailTranCode = "200002";
/*      */   private static final String transferResultEnquiryBsnCode = "200009";
/*      */   private static final String transferResultEnquiryCode = "800004";
/*      */   private static final String queryProvinceCode = "100013";
/*      */   private static final String queryBankType = "100016";
/*      */   private static final String queryCityCode = "100014";
/*      */   private static final String queryUnionBankNo = "100015";
/*  109 */   private static final Integer page = Integer.valueOf(1);
/*      */ 
/*      */   
/*  112 */   private static final Integer showNum = Integer.valueOf(50);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private static final String flowNoType = "0";
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void transferAccounts(TransferAccountsDTO taDTO) throws AppException {
/*  125 */     List<TransferDetails> list = queryOrderNo(taDTO.getOrderNo1());
/*      */     
/*  127 */     if (list.size() > 500) {
/*      */       
/*  129 */       List<TransferDetails> tdList = new ArrayList<TransferDetails>();
/*      */       
/*  131 */       for (int i = 0; i < list.size(); i++) {
/*      */ 
/*      */         
/*  134 */         tdList.add(list.get(i));
/*      */         
/*  136 */         if (tdList.size() == 500) {
/*      */           
/*      */           try {
/*  139 */             StringBuffer sbf = transferAccountsHttp(tdList);
/*      */ 
/*      */             
/*  142 */             changeInStatus(tdList, "2", sbf);
/*  143 */             tdList.clear();
/*      */           }
/*  145 */           catch (Exception e) {
/*  146 */             throw new AppException("鎵归噺杞处澶辫触", e);
/*      */           } 
/*      */         }
/*      */ 
/*      */         
/*  151 */         if (list.size() - tdList.size() < 500) {
/*      */           
/*      */           try {
/*  154 */             StringBuffer sbf = transferAccountsHttp(tdList);
/*      */ 
/*      */             
/*  157 */             changeInStatus(tdList, "2", sbf);
/*      */             
/*  159 */             tdList.clear();
/*      */             
/*  161 */             for (int j = i + 1; j < list.size(); j++) {
/*  162 */               tdList.add(list.get(j));
/*      */             }
/*      */             
/*  165 */             StringBuffer sbf1 = transferAccountsHttp(tdList);
/*      */ 
/*      */             
/*  168 */             changeInStatus(tdList, "2", sbf1);
/*      */           }
/*  170 */           catch (Exception e) {
/*  171 */             throw new AppException("鎵归噺杞处澶辫触", e);
/*      */           } 
/*      */ 
/*      */           
/*      */           return;
/*      */         } 
/*      */       } 
/*      */     } else {
/*  179 */       StringBuffer sbf = transferAccountsHttp(list);
/*      */ 
/*      */       
/*  182 */       changeInStatus(list, "2", sbf);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public List<TransactionDetailst> queryTheDetail(TransferDetailsInfo tdInfo) throws AppException {
/*  192 */     int days = (int)((tdInfo.getEndDate().getTime() - 
/*  193 */       tdInfo.getBeginDate().getTime()) / 86400000L);
/*  194 */     if (days > 30) {
/*  195 */       throw new AppException("璧峰鏃ユ湡鍜岀粓姝㈡棩鏈熼棿闅斾笉鑳藉ぇ浜?0澶?);
/*      */     }
/*      */ 
/*      */     
/*  199 */     StringBuffer sbf = queryTheDetailXML(tdInfo, page);
/*      */ 
/*      */     
/*      */     try {
/*  203 */       String sbfUrl = URLEncoder.encode(sbf.toString(), "UTF-8");
/*      */ 
/*      */       
/*  206 */       StringBuffer detailXML = sendHttp(sbfUrl, "200002");
/*      */ 
/*      */       
/*  209 */       ResponseContent<TransactionDetailstDTO> tdDTO = XMLTransferAccountsUtil.queryTheDetailXML(detailXML.toString());
/*      */       
/*  211 */       HBSession sess = HBUtil.getHBSession();
/*  212 */       Query query = sess.createQuery("from TransactionDetailst where transferdate between to_date('" + (new SimpleDateFormat("yyyy-MM-dd")).format(tdInfo.getBeginDate()) + "','yyyy-mm-dd') and to_date('" + (new SimpleDateFormat("yyyy-MM-dd")).format(tdInfo.getEndDate()) + "','yyyy-mm-dd')");
/*  213 */       List<TransactionDetailst> tdlist = query.list();
/*      */       
/*  215 */       if (!tdlist.isEmpty()) {
/*  216 */         for (TransactionDetailst td : tdlist) {
/*  217 */           sess.delete(td);
/*      */         }
/*      */       }
/*      */       
/*  221 */       ObjectMapper mapper = new ObjectMapper();
/*  222 */       String respHead = mapper.writeValueAsString(tdDTO.getRespHead());
/*      */       
/*  224 */       List<String> dataList = new ArrayList<String>();
/*      */       
/*  226 */       for (TransactionDetailst TransactionDetailst : ((TransactionDetailstDTO)tdDTO.getResponseBody()).getTransDetailList())
/*      */       {
/*  228 */         dataList.add(String.valueOf(respHead) + ",page:" + ((TransactionDetailstDTO)tdDTO.getResponseBody()).getPage() + ",TotalNumber:" + ((TransactionDetailstDTO)tdDTO.getResponseBody()).getTotalNumber() + mapper.writeValueAsString(TransactionDetailst));
/*      */       }
/*      */ 
/*      */ 
/*      */       
/*  233 */       saveOperatingRecord(tdDTO.getRespHead().getSerialNo(), dataList, "1");
/*      */ 
/*      */       
/*  236 */       saveQueryTheDetail(((TransactionDetailstDTO)tdDTO.getResponseBody()).getTransDetailList());
/*      */ 
/*      */       
/*  239 */       if (((TransactionDetailstDTO)tdDTO.getResponseBody()).getTotalNumber().intValue() > 50) {
/*      */         
/*  241 */         int num = (((TransactionDetailstDTO)tdDTO.getResponseBody()).getTotalNumber().intValue() % 50 == 0) ? (((TransactionDetailstDTO)tdDTO.getResponseBody()).getTotalNumber().intValue() / 50) : (((TransactionDetailstDTO)tdDTO.getResponseBody()).getTotalNumber().intValue() / 50 + 1);
/*      */         
/*  243 */         for (int i = 2; i <= num; i++) {
/*      */ 
/*      */           
/*  246 */           StringBuffer sbf1 = queryTheDetailXML(tdInfo, Integer.valueOf(i));
/*      */ 
/*      */           
/*  249 */           String sbfUrl1 = URLEncoder.encode(sbf1.toString(), "UTF-8");
/*      */ 
/*      */           
/*  252 */           StringBuffer detailXML1 = sendHttp(sbfUrl1, "200002");
/*      */ 
/*      */           
/*  255 */           ResponseContent<TransactionDetailstDTO> tdDTO1 = XMLTransferAccountsUtil.queryTheDetailXML(detailXML1.toString());
/*      */ 
/*      */           
/*  258 */           String respHead1 = mapper.writeValueAsString(tdDTO1.getRespHead());
/*      */           
/*  260 */           List<String> dataList1 = new ArrayList<String>();
/*      */           
/*  262 */           for (TransactionDetailst TransactionDetailst : ((TransactionDetailstDTO)tdDTO1.getResponseBody()).getTransDetailList())
/*      */           {
/*  264 */             dataList1.add(String.valueOf(respHead1) + ",page:" + ((TransactionDetailstDTO)tdDTO1.getResponseBody()).getPage() + ",TotalNumber:" + ((TransactionDetailstDTO)tdDTO1.getResponseBody()).getTotalNumber() + mapper.writeValueAsString(TransactionDetailst));
/*      */           }
/*      */ 
/*      */ 
/*      */           
/*  269 */           saveOperatingRecord(tdDTO1.getRespHead().getSerialNo(), dataList1, "1");
/*      */ 
/*      */           
/*  272 */           saveQueryTheDetail(((TransactionDetailstDTO)tdDTO1.getResponseBody()).getTransDetailList());
/*      */           
/*  274 */           for (TransactionDetailst transactionDetailst : ((TransactionDetailstDTO)tdDTO1.getResponseBody()).getTransDetailList())
/*      */           {
/*  276 */             ((TransactionDetailstDTO)tdDTO.getResponseBody()).getTransDetailList().add(transactionDetailst);
/*      */           }
/*      */         } 
/*      */       } 
/*      */ 
/*      */ 
/*      */       
/*  283 */       return ((TransactionDetailstDTO)tdDTO.getResponseBody()).getTransDetailList();
/*      */     }
/*  285 */     catch (Exception e) {
/*  286 */       throw new AppException("鏌ヨ璐︽埛浜ゆ槗鏄庣粏澶辫触", e);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public List<TransferDetails> transferResultEnquiry(String batchNoStr) throws AppException {
/*  295 */     String[] beingProcessed = { "00", "10", "20", "21", "37", "48", "49", 
/*  296 */         "50", "99" };
/*      */     
/*  298 */     String[] transferFailed = { "01", "11", "91", "92", "93", "94", "95", 
/*  299 */         "96", "97", "98" };
/*      */     
/*  301 */     List<TransferDetails> dtList = new ArrayList<TransferDetails>();
/*      */     
/*  303 */     String[] batchNoArr = batchNoStr.split(",");
/*      */ 
/*      */     
/*  306 */     List<String> batchNoList = new ArrayList<String>();
/*  307 */     int estimateBatchNo = 1; try {
/*      */       byte b; int i;
/*      */       String[] arrayOfString;
/*  310 */       for (i = (arrayOfString = batchNoArr).length, b = 0; b < i; ) { String batchNo = arrayOfString[b];
/*      */         
/*  312 */         if (!batchNo.isEmpty()) {
/*      */           
/*  314 */           for (String bn : batchNoList) {
/*      */             
/*  316 */             if (bn.equals(batchNo)) {
/*  317 */               estimateBatchNo = 2;
/*      */             }
/*      */           } 
/*      */ 
/*      */           
/*  322 */           if (estimateBatchNo != 1) {
/*  323 */             estimateBatchNo = 1;
/*      */           }
/*      */           else {
/*      */             
/*  327 */             batchNoList.add(batchNo);
/*      */ 
/*      */             
/*  330 */             StringBuffer sbf = transferResultEnquiryXML("0", batchNo);
/*      */ 
/*      */ 
/*      */             
/*  334 */             String sbfUrl = URLEncoder.encode(sbf.toString(), "UTF-8");
/*      */             
/*  336 */             StringBuffer detailXML = sendHttp(sbfUrl, "200009");
/*      */             
/*  338 */             ResponseContent<TransferResultEnquiryDTO> tdDTO = XMLTransferAccountsUtil.transferResultEnquiryXML(detailXML.toString());
/*      */ 
/*      */             
/*  341 */             HBSession sess = HBUtil.getHBSession();
/*  342 */             TransferDetails td = new TransferDetails();
/*      */             
/*  344 */             Iterator<TransferResultEnquiryInfo> iterator = ((TransferResultEnquiryDTO)tdDTO.getResponseBody()).getList().iterator(); while (iterator.hasNext()) { TransferResultEnquiryInfo treInfo = iterator.next();
/*  345 */               Query query = sess
/*  346 */                 .createQuery("from TransferDetails where orderNo = :orderNo");
/*  347 */               query.setString("orderNo", treInfo.getCorpSN());
/*  348 */               List<TransferDetails> tdList = query.list();
/*      */               
/*  350 */               td = tdList.get(0);
/*      */               
/*  352 */               if (treInfo.getState().equals("90"))
/*  353 */                 td.setStateOfPayment("0");  byte b1;
/*      */               int j;
/*      */               String[] arrayOfString1;
/*  356 */               for (j = (arrayOfString1 = beingProcessed).length, b1 = 0; b1 < j; ) { String bp = arrayOfString1[b1];
/*  357 */                 if (treInfo.getState().equals(bp)) {
/*  358 */                   td.setStateOfPayment("2");
/*      */                   break;
/*      */                 } 
/*      */                 b1++; }
/*      */               
/*  363 */               for (j = (arrayOfString1 = transferFailed).length, b1 = 0; b1 < j; ) { String tf = arrayOfString1[b1];
/*  364 */                 if (treInfo.getState().equals(tf)) {
/*  365 */                   td.setStateOfPayment("3"); break;
/*      */                 } 
/*      */                 b1++; }
/*      */               
/*  369 */               sess.update(td);
/*  370 */               dtList.add(td); }
/*      */ 
/*      */ 
/*      */             
/*  374 */             ObjectMapper mapper = new ObjectMapper();
/*  375 */             String respHead1 = mapper.writeValueAsString(tdDTO.getRespHead());
/*      */             
/*  377 */             List<String> dataList1 = new ArrayList<String>();
/*      */             
/*  379 */             for (TransferResultEnquiryInfo treInfo : ((TransferResultEnquiryDTO)tdDTO.getResponseBody()).getList())
/*      */             {
/*  381 */               dataList1.add(String.valueOf(respHead1) + mapper.writeValueAsString(treInfo));
/*      */             }
/*      */ 
/*      */ 
/*      */             
/*  386 */             saveOperatingRecord(tdDTO.getRespHead().getSerialNo(), dataList1, "1");
/*      */           } 
/*      */         }  b++; }
/*  389 */        return dtList;
/*      */     }
/*  391 */     catch (Exception e) {
/*  392 */       throw new AppException("杞处缁撴灉鏌ヨ澶辫触", e);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public StringBuffer transferAccountsHttp(List<TransferDetails> list) throws AppException {
/*  399 */     StringBuffer sbf = new StringBuffer();
/*      */ 
/*      */     
/*      */     try {
/*  403 */       sbf.append("&url=" + URLEncoder.encode("http://10.82.2.105:7071/bce/yq.do", "UTF-8"));
/*  404 */       sbf.append("&tranCode=100007");
/*      */       
/*  406 */       sbf.append("&transData=" + 
/*  407 */           URLEncoder.encode(
/*  408 */             transformXML(list, "100007").toString(), "UTF-8"));
/*      */       
/*  410 */       PrintWriter out = null;
/*  411 */       BufferedReader in = null;
/*  412 */       StringBuffer result = new StringBuffer();
/*  413 */       URL realUrl = new URL("http://10.82.2.105:9999");
/*      */       
/*  415 */       URLConnection conn = realUrl.openConnection();
/*      */       
/*  417 */       conn.setConnectTimeout(60000);
/*  418 */       conn.setReadTimeout(60000);
/*      */       
/*  420 */       conn.setRequestProperty("Method ", "post");
/*  421 */       conn.setRequestProperty("EncType ", "utf-8");
/*  422 */       conn.setRequestProperty("accept", "*/*");
/*  423 */       conn.setRequestProperty("connection", "Keep-Alive");
/*  424 */       conn.setRequestProperty("user-agent", 
/*  425 */           "Mozilla/4.0 (compatible; MSIE 6.0; Windows NT 5.1;SV1)");
/*      */       
/*  427 */       conn.setDoOutput(true);
/*  428 */       conn.setDoInput(true);
/*      */       
/*  430 */       out = new PrintWriter(conn.getOutputStream());
/*      */       
/*  432 */       out.print(sbf.toString());
/*      */       
/*  434 */       out.flush();
/*      */       
/*  436 */       in = new BufferedReader(
/*  437 */           new InputStreamReader(conn.getInputStream(), "utf8"));
/*      */       String line;
/*  439 */       while ((line = in.readLine()) != null) {
/*  440 */         result.append(line);
/*      */       }
/*  442 */       if (out != null) {
/*  443 */         out.close();
/*      */       }
/*  445 */       if (in != null) {
/*  446 */         in.close();
/*      */       }
/*  448 */       return result;
/*  449 */     } catch (Exception e) {
/*  450 */       throw new AppException("鎵归噺杞处澶辫触", e);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public StringBuffer sendHttp(String data, String trancode) throws AppException {
/*  458 */     StringBuffer sbf = new StringBuffer();
/*      */ 
/*      */     
/*      */     try {
/*  462 */       sbf.append("&url=" + URLEncoder.encode("http://10.82.2.105:7071/bce/yq.do", "UTF-8"));
/*  463 */       sbf.append("&tranCode=" + trancode);
/*      */       
/*  465 */       sbf.append("&transData=" + data);
/*      */       
/*  467 */       PrintWriter out = null;
/*  468 */       BufferedReader in = null;
/*  469 */       StringBuffer result = new StringBuffer();
/*  470 */       URL realUrl = new URL("http://10.82.2.105:9999");
/*      */       
/*  472 */       URLConnection conn = realUrl.openConnection();
/*      */       
/*  474 */       conn.setConnectTimeout(60000);
/*  475 */       conn.setReadTimeout(60000);
/*      */       
/*  477 */       conn.setRequestProperty("Method ", "post");
/*  478 */       conn.setRequestProperty("EncType ", "utf-8");
/*  479 */       conn.setRequestProperty("accept", "*/*");
/*  480 */       conn.setRequestProperty("connection", "Keep-Alive");
/*  481 */       conn.setRequestProperty("user-agent", 
/*  482 */           "Mozilla/4.0 (compatible; MSIE 6.0; Windows NT 5.1;SV1)");
/*      */       
/*  484 */       conn.setDoOutput(true);
/*  485 */       conn.setDoInput(true);
/*      */       
/*  487 */       out = new PrintWriter(conn.getOutputStream());
/*      */       
/*  489 */       out.print(sbf.toString());
/*      */       
/*  491 */       out.flush();
/*      */       
/*  493 */       in = new BufferedReader(
/*  494 */           new InputStreamReader(conn.getInputStream(), "utf8"));
/*      */       String line;
/*  496 */       while ((line = in.readLine()) != null) {
/*  497 */         result.append(line);
/*      */       }
/*  499 */       if (out != null) {
/*  500 */         out.close();
/*      */       }
/*  502 */       if (in != null) {
/*  503 */         in.close();
/*      */       }
/*  505 */       return result;
/*  506 */     } catch (Exception e) {
/*  507 */       throw new AppException("璇锋眰鍙戦€佸け璐?, e);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void changeInStatus(List<TransferDetails> list, String status, StringBuffer sbf) throws AppException {
/*  515 */     HBSession sess = HBUtil.getHBSession();
/*      */     
/*  517 */     Date date = new Date();
/*      */ 
/*      */     
/*      */     try {
/*  521 */       ResponseContent<TransferDetailsDTO> tdDTO = XMLTransferAccountsUtil.transferAccountsXML(sbf.toString());
/*      */ 
/*      */       
/*  524 */       ObjectMapper mapper = new ObjectMapper();
/*  525 */       String respHead1 = mapper.writeValueAsString(tdDTO.getRespHead());
/*      */       
/*  527 */       List<String> dataList1 = new ArrayList<String>();
/*      */       
/*  529 */       for (TradeInfo tradeInfo : ((TransferDetailsDTO)tdDTO.getResponseBody()).getBsnList())
/*      */       {
/*  531 */         dataList1.add(String.valueOf(respHead1) + ",BatchNo:" + ((TransferDetailsDTO)tdDTO.getResponseBody()).getBatchNo() + mapper.writeValueAsString(tradeInfo));
/*      */       }
/*      */ 
/*      */ 
/*      */       
/*  536 */       saveOperatingRecord(tdDTO.getRespHead().getSerialNo(), dataList1, "1");
/*      */ 
/*      */       
/*  539 */       if (tdDTO.getRespHead().getRetCode().equals("0000")) {
/*      */         
/*  541 */         for (TransferDetails transferDetails : list) {
/*      */           
/*  543 */           Query query = sess.createQuery("from TransferDetails where orderNo = :orderNo");
/*  544 */           query.setString("orderNo", transferDetails.getOrderNo());
/*  545 */           List<TransferDetails> tdList = query.list();
/*      */           
/*  547 */           if (!tdList.isEmpty()) {
/*      */             
/*  549 */             TransferDetails td = tdList.get(0);
/*      */             
/*  551 */             td.setStateOfPayment(status);
/*  552 */             td.setBatchNo(((TransferDetailsDTO)tdDTO.getResponseBody()).getBatchNo());
/*  553 */             td.setTransferTime(date);
/*      */             
/*  555 */             sess.update(td);
/*      */           } 
/*      */         } 
/*      */       } else {
/*      */         
/*  560 */         throw new AppException("鎵归噺璐︾姸鎬佸け璐?);
/*      */       } 
/*  562 */     } catch (Exception e) {
/*  563 */       throw new AppException("鏇存柊杞处鐘舵€佸け璐?, e);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public StringBuffer transformXML(List<TransferDetails> list, String tranCode) {
/*  570 */     StringBuffer sbf = new StringBuffer();
/*  571 */     String reqHead = "";
/*      */     
/*  573 */     List<String> dataList = new ArrayList<String>();
/*      */     
/*  575 */     String serialNo = 
/*  576 */       String.valueOf((new SimpleDateFormat("yyyyMMddHHmmssSSS")).format(new Date())) + 
/*  577 */       "t";
/*      */     
/*  579 */     sbf.append("<?xml version='1.0' encoding='UTF-8'?><ebank><reqHead>");
/*  580 */     sbf.append("<custNo>2000964650</custNo>");
/*  581 */     sbf.append("<userId>000000</userId>");
/*  582 */     sbf.append("<tranCode>" + tranCode + "</tranCode>");
/*  583 */     sbf.append("<serialNo>" + serialNo + "</serialNo>");
/*  584 */     sbf.append("<reqDate>" + (
/*  585 */         new SimpleDateFormat("yyyyMMdd")).format(new Date()) + 
/*  586 */         "</reqDate>");
/*  587 */     sbf.append("<reqTime>" + (
/*  588 */         new SimpleDateFormat("HHmmssSSS")).format(new Date()) + 
/*  589 */         "</reqTime></reqHead><reqBody><iBatchOrderList>");
/*  590 */     reqHead = sbf.toString();
/*  591 */     for (TransferDetails transferDetails : list) {
/*  592 */       sbf.append("<row>");
/*  593 */       sbf.append("<orderNo>" + transferDetails.getOrderNo() + 
/*  594 */           "</orderNo>");
/*  595 */       sbf.append("<payAccount>" + transferDetails.getPayAccount() + 
/*  596 */           "</payAccount>");
/*  597 */       sbf.append("<payAccountName>" + transferDetails.getPayAccountName() + 
/*  598 */           "</payAccountName>");
/*  599 */       sbf.append("<recAccount>" + transferDetails.getRecAccount() + 
/*  600 */           "</recAccount>");
/*  601 */       sbf.append("<recAccountName>" + transferDetails.getRecAccountName() + 
/*  602 */           "</recAccountName>");
/*  603 */       sbf.append("<recAccountOpenBank>" + 
/*  604 */           transferDetails.getRecAccountOpenBank() + 
/*  605 */           "</recAccountOpenBank>");
/*  606 */       sbf.append("<recBankType>" + transferDetails.getRecBankType() + 
/*  607 */           "</recBankType>");
/*  608 */       DecimalFormat decimalFormat = new DecimalFormat("###0.00");
/*  609 */       String payAmout = decimalFormat.format(transferDetails.getPayAmount());
/*  610 */       sbf.append("<payAmount>" + payAmout + 
/*  611 */           "</payAmount>");
/*  612 */       sbf.append("<payUse>" + transferDetails.getPayUse() + "</payUse>");
/*  613 */       sbf.append("<payRem>" + transferDetails.getPayRem() + "</payRem>");
/*  614 */       sbf.append("<unionBankNo>" + transferDetails.getUnionBankNo() + 
/*  615 */           "</unionBankNo>");
/*  616 */       sbf.append("<tranMate>" + transferDetails.getTranMate() + 
/*  617 */           "</tranMate>");
/*  618 */       sbf.append("</row>");
/*      */     } 
/*      */     
/*  621 */     sbf.append("</iBatchOrderList></reqBody></ebank>");
/*      */     
/*  623 */     String reqBody = sbf.toString();
/*  624 */     String[] reqBodyArr = reqBody.split("</row>");
/*      */     
/*  626 */     for (int i = 0; i < reqBodyArr.length; i++) {
/*      */       
/*  628 */       if (i == 0) {
/*  629 */         dataList.add(reqBodyArr[i]);
/*      */       } else {
/*  631 */         dataList.add(String.valueOf(reqHead) + reqBodyArr[i]);
/*      */       } 
/*      */     } 
/*      */ 
/*      */ 
/*      */     
/*  637 */     saveOperatingRecord(serialNo, dataList, "0");
/*      */     
/*  639 */     return sbf;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public StringBuffer queryTheDetailXML(TransferDetailsInfo tdInfo, Integer page) {
/*  645 */     StringBuffer sbf = new StringBuffer();
/*  646 */     String serialNo = 
/*  647 */       String.valueOf((new SimpleDateFormat("yyyyMMddHHmmssSSS")).format(new Date())) + 
/*  648 */       "qt";
/*      */     
/*  650 */     sbf
/*  651 */       .append("<?xml version=\"1.0\" encoding=\"UTF-8\"?><ebank><reqHead>");
/*  652 */     sbf.append("<custNo>2000964650</custNo>");
/*  653 */     sbf.append("<userId>000000</userId>");
/*  654 */     sbf.append("<tranCode>200002</tranCode>");
/*  655 */     sbf.append("<serialNo>" + serialNo + "</serialNo>");
/*  656 */     sbf.append("<reqDate>" + (
/*  657 */         new SimpleDateFormat("yyyyMMdd")).format(new Date()) + 
/*  658 */         "</reqDate>");
/*  659 */     sbf.append("<reqTime>" + (
/*  660 */         new SimpleDateFormat("HHmmssSSS")).format(new Date()) + 
/*  661 */         "</reqTime></reqHead><reqBody>");
/*  662 */     sbf.append("<accountNo>231000003593833000008</accountNo>");
/*  663 */     sbf.append("<beginDate>" + (new SimpleDateFormat("yyyyMMdd")).format(tdInfo.getBeginDate()) + "</beginDate>");
/*  664 */     sbf.append("<endDate>" + (new SimpleDateFormat("yyyyMMdd")).format(tdInfo.getEndDate()) + "</endDate>");
/*  665 */     sbf.append("<page>" + page + "</page>");
/*  666 */     sbf.append("<showNum>" + showNum + "</showNum>");
/*  667 */     sbf.append("</reqBody></ebank>");
/*      */     
/*  669 */     List<String> dataList = new ArrayList<String>();
/*  670 */     dataList.add(sbf.toString());
/*      */     
/*  672 */     saveOperatingRecord(serialNo, dataList, "0");
/*      */     
/*  674 */     return sbf;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public StringBuffer transferResultEnquiryXML(String flowNoType, String batchNo) {
/*  680 */     StringBuffer sbf = new StringBuffer();
/*  681 */     String serialNo = 
/*  682 */       String.valueOf((new SimpleDateFormat("yyyyMMddHHmmssSSS")).format(new Date())) + 
/*  683 */       "qtr";
/*      */     
/*  685 */     sbf
/*  686 */       .append("<?xml version=\"1.0\" encoding=\"UTF-8\"?><ebank><reqHead>");
/*  687 */     sbf.append("<custNo>2000964650</custNo>");
/*  688 */     sbf.append("<userId>000000</userId>");
/*  689 */     sbf.append("<tranCode>200009</tranCode>");
/*  690 */     sbf.append("<serialNo>" + serialNo + "</serialNo>");
/*  691 */     sbf.append("<reqDate>" + (
/*  692 */         new SimpleDateFormat("yyyyMMdd")).format(new Date()) + 
/*  693 */         "</reqDate>");
/*  694 */     sbf.append("<reqTime>" + (
/*  695 */         new SimpleDateFormat("HHmmssSSS")).format(new Date()) + 
/*  696 */         "</reqTime></reqHead><reqBody>");
/*  697 */     sbf.append("<flowNoType>" + flowNoType + "</flowNoType>");
/*  698 */     sbf.append("<bsnCode>800004</bsnCode>");
/*  699 */     sbf.append("<orderFlowNo>" + batchNo + "</orderFlowNo>");
/*  700 */     sbf.append("</reqBody></ebank>");
/*      */     
/*  702 */     List<String> dataList = new ArrayList<String>();
/*  703 */     dataList.add(sbf.toString());
/*      */     
/*  705 */     saveOperatingRecord(serialNo, dataList, "0");
/*      */     
/*  707 */     return sbf;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void saveOperatingRecord(String serialNo, List<String> dataList, String type) {
/*  713 */     HBSession sess = HBUtil.getHBSession();
/*      */ 
/*      */     
/*  716 */     OperatingRecord or = new OperatingRecord();
/*      */     
/*      */     try {
/*  719 */       or.setId(Long.valueOf(HBUtil.getSequence("sq_operatingrecord")));
/*  720 */       or.setSerialNo(serialNo);
/*  721 */       or.setOperatingTime(new Date());
/*  722 */       or.setOperationType(type);
/*      */       
/*  724 */       sess.save(or);
/*      */       
/*  726 */       for (String data : dataList)
/*      */       {
/*  728 */         OperatingRecordData ord = new OperatingRecordData();
/*      */         
/*  730 */         ord.setId(Long.valueOf(HBUtil.getSequence("sq_operatingrecorddata")));
/*  731 */         ord.setOperatingRecordId(or.getId());
/*  732 */         ord.setCarryData(data);
/*      */         
/*  734 */         sess.save(ord);
/*      */       }
/*      */     
/*  737 */     } catch (NumberFormatException e) {
/*      */       
/*  739 */       e.printStackTrace();
/*  740 */     } catch (AppException e) {
/*      */       
/*  742 */       e.printStackTrace();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public List<TransferDetailsDTO> queryTransferAccounts(TransferAccountsDTO taDTO, String type) throws AppException {
/*  751 */     List<TransferDetailsDTO> tfdDTO = new ArrayList<TransferDetailsDTO>();
/*      */     
/*  753 */     HBSession sess = HBUtil.getHBSession();
/*  754 */     StringBuffer sbf = new StringBuffer();
/*  755 */     sbf.append("select t.id,t.orderno,t.payaccount,t.payaccountname,t.recaccount,t.recaccountname,t.recaccountopenbank,t.recbanktype,t.payamount,t.payuse,t.payrem,t.unionbankno,t.tranmate,t.stateofpayment,t.transfertime,t.batchno,t.ead001,t.generatedtime,a.aae117 from TRANSFER_DETAILS t join ad11 a on t.ead001 = a.ead001 where t.stateOfPayment='" + type + "'");
/*      */     
/*  757 */     SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
/*  758 */     SimpleDateFormat sdf2 = new SimpleDateFormat("yyyyMMdd");
/*      */     
/*  760 */     String beginDate = "";
/*  761 */     String endDate = "";
/*      */     try {
/*  763 */       beginDate = sdf2.format(sdf.parse(taDTO.getBeginDate()));
/*  764 */       endDate = sdf2.format(sdf.parse(taDTO.getEndDate()));
/*  765 */     } catch (Exception e) {
/*  766 */       e.printStackTrace();
/*      */     } 
/*      */     
/*  769 */     if ("1".equals(type)) {
/*      */       
/*  771 */       sbf.append(" and to_char(t.GENERATEDTIME,'yyyymmdd') between " + beginDate + " and " + endDate);
/*      */     }
/*      */     else {
/*      */       
/*  775 */       sbf.append(" and to_char(t.TRANSFERTIME,'yyyymmdd') between " + beginDate + " and " + endDate);
/*      */     } 
/*      */ 
/*      */     
/*  779 */     if (!taDTO.getUsername().isEmpty()) {
/*  780 */       sbf.append("and t.RECACCOUNTNAME = '" + taDTO.getUsername() + "'");
/*      */     }
/*      */     
/*  783 */     if (!taDTO.getMoney().isEmpty()) {
/*  784 */       sbf.append("and t.PAYAMOUNT = '" + taDTO.getMoney() + "'");
/*      */     }
/*      */     
/*  787 */     CommonQueryBS query = new CommonQueryBS();
/*  788 */     query.setConnection(sess.connection());
/*      */     
/*  790 */     query.setQuerySQL(sbf.toString());
/*  791 */     Vector<?> vector = query.query();
/*  792 */     Iterator<?> iterator = vector.iterator();
/*  793 */     if (iterator.hasNext()) {
/*  794 */       while (iterator.hasNext()) {
/*  795 */         TransferDetailsDTO dto = new TransferDetailsDTO();
/*  796 */         HashMap tmp = (HashMap)iterator.next();
/*  797 */         if (tmp.get("orderno") != null)
/*  798 */           dto.setOrderNo(tmp.get("orderno").toString()); 
/*  799 */         if (tmp.get("payaccount") != null)
/*  800 */           dto.setPayAccount(tmp.get("payaccount").toString()); 
/*  801 */         if (tmp.get("payaccountname") != null)
/*  802 */           dto.setPayAccountName(tmp.get("payaccountname").toString()); 
/*  803 */         if (tmp.get("recaccount") != null)
/*  804 */           dto.setRecAccount(tmp.get("recaccount").toString()); 
/*  805 */         if (tmp.get("recaccountname") != null)
/*  806 */           dto.setRecAccountName(tmp.get("recaccountname").toString()); 
/*  807 */         if (tmp.get("recaccountopenbank") != null)
/*  808 */           dto.setRecAccountOpenBank(tmp.get("recaccountopenbank").toString()); 
/*  809 */         if (tmp.get("recbanktype") != null)
/*  810 */           dto.setRecBankType(tmp.get("recbanktype").toString()); 
/*  811 */         if (tmp.get("payamount") != null)
/*  812 */           dto.setPayAmount(Double.valueOf(tmp.get("payamount").toString())); 
/*  813 */         if (tmp.get("payuse") != null)
/*  814 */           dto.setPayUse(tmp.get("payuse").toString()); 
/*  815 */         if (tmp.get("payrem") != null)
/*  816 */           dto.setPayRem(tmp.get("payrem").toString()); 
/*  817 */         if (tmp.get("unionbankno") != null)
/*  818 */           dto.setUnionBankNo(tmp.get("unionbankno").toString()); 
/*  819 */         if (tmp.get("tranmate") != null)
/*  820 */           dto.setTranMate(tmp.get("tranmate").toString()); 
/*  821 */         if (tmp.get("stateofpayment") != null)
/*  822 */           dto.setStateOfPayment(tmp.get("stateofpayment").toString()); 
/*  823 */         if (tmp.get("batchno") != null)
/*  824 */           dto.setBatchNo(tmp.get("batchno").toString()); 
/*  825 */         if (tmp.get("ead001") != null)
/*  826 */           dto.setEad001(Long.valueOf(tmp.get("ead001").toString())); 
/*  827 */         if (tmp.get("id") != null)
/*  828 */           dto.setId(Long.valueOf(tmp.get("id").toString())); 
/*  829 */         if (tmp.get("transfertime") != null)
/*  830 */           dto.setTransferTime(tmp.get("transfertime").toString()); 
/*  831 */         if (tmp.get("aae117") != null)
/*  832 */           dto.setAae117(tmp.get("aae117").toString()); 
/*  833 */         tfdDTO.add(dto);
/*      */       } 
/*      */     }
/*  836 */     return tfdDTO;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public List<TransferDetails> queryOrderNo(String orderNo) throws AppException {
/*  842 */     List<TransferDetails> tdList = new ArrayList<TransferDetails>();
/*      */     
/*  844 */     HBSession sess = HBUtil.getHBSession();
/*  845 */     CommonQueryBS query = new CommonQueryBS();
/*  846 */     query.setConnection(sess.connection());
/*      */     
/*  848 */     query.setQuerySQL("select * from TRANSFER_DETAILS where orderNo in(" + orderNo + ")");
/*  849 */     Vector<?> vector = query.query();
/*  850 */     Iterator<?> iterator = vector.iterator();
/*  851 */     if (iterator.hasNext()) {
/*  852 */       while (iterator.hasNext()) {
/*  853 */         TransferDetails dto = new TransferDetails();
/*  854 */         HashMap tmp = (HashMap)iterator.next();
/*  855 */         if (tmp.get("orderno") != null)
/*  856 */           dto.setOrderNo(tmp.get("orderno").toString()); 
/*  857 */         if (tmp.get("payaccount") != null)
/*  858 */           dto.setPayAccount(tmp.get("payaccount").toString()); 
/*  859 */         if (tmp.get("payaccountname") != null)
/*  860 */           dto.setPayAccountName(tmp.get("payaccountname").toString()); 
/*  861 */         if (tmp.get("recaccount") != null)
/*  862 */           dto.setRecAccount(tmp.get("recaccount").toString()); 
/*  863 */         if (tmp.get("recaccountname") != null)
/*  864 */           dto.setRecAccountName(tmp.get("recaccountname").toString()); 
/*  865 */         if (tmp.get("recaccountopenbank") != null)
/*  866 */           dto.setRecAccountOpenBank(tmp.get("recaccountopenbank").toString()); 
/*  867 */         if (tmp.get("recbanktype") != null)
/*  868 */           dto.setRecBankType(tmp.get("recbanktype").toString()); 
/*  869 */         if (tmp.get("payamount") != null)
/*  870 */           dto.setPayAmount(Double.valueOf(tmp.get("payamount").toString())); 
/*  871 */         if (tmp.get("payuse") != null)
/*  872 */           dto.setPayUse(tmp.get("payuse").toString()); 
/*  873 */         if (tmp.get("payrem") != null)
/*  874 */           dto.setPayRem(tmp.get("payrem").toString()); 
/*  875 */         if (tmp.get("unionbankno") != null)
/*  876 */           dto.setUnionBankNo(tmp.get("unionbankno").toString()); 
/*  877 */         if (tmp.get("tranmate") != null)
/*  878 */           dto.setTranMate(tmp.get("tranmate").toString()); 
/*  879 */         tdList.add(dto);
/*      */       } 
/*      */     }
/*      */     
/*  883 */     return tdList;
/*      */   }
/*      */ 
/*      */   
/*      */   public void saveQueryTheDetail(List<TransactionDetailst> tdlistInsert) throws AppException {
/*  888 */     HBSession sess = HBUtil.getHBSession();
/*      */     
/*  890 */     if (tdlistInsert != null || tdlistInsert.size() > 0) {
/*  891 */       for (TransactionDetailst transactionDetailst : tdlistInsert) {
/*  892 */         transactionDetailst.setId(Long.valueOf(HBUtil.getSequence("Sq_Transactiondetails")));
/*  893 */         sess.save(transactionDetailst);
/*  894 */         transactionDetailst
/*  895 */           .setTranChannel(transformTranChannel(
/*  896 */               transactionDetailst.getTranChannel()));
/*      */       } 
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void ModificationTransferAccounts(TransferDetailsDTO tdDTO) throws AppException {
/*  904 */     HBSession sess = HBUtil.getHBSession();
/*      */     
/*  906 */     Query query = sess.createQuery("from TransferDetails where orderNo = :orderNo");
/*  907 */     query.setString("orderNo", tdDTO.getOrderNo());
/*  908 */     List<TransferDetails> tdList = query.list();
/*      */     
/*  910 */     TransferDetails td = tdList.get(0);
/*  911 */     td.setRecAccount(tdDTO.getRecAccount());
/*  912 */     td.setRecAccountName(tdDTO.getRecAccountName());
/*  913 */     td.setRecAccountOpenBank(tdDTO.getRecAccountOpenBank());
/*  914 */     td.setRecBankType(tdDTO.getRecBankType());
/*  915 */     td.setUnionBankNo(tdDTO.getUnionBankNo());
/*  916 */     td.setStateOfPayment("1");
/*      */     
/*  918 */     sess.update(td);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void sendBack(String orderNoStr) throws AppException {
/*  925 */     String[] orderNoarr = orderNoStr.split(",");
/*      */     
/*  927 */     HBSession sess = HBUtil.getHBSession(); byte b; int i;
/*      */     String[] arrayOfString1;
/*  929 */     for (i = (arrayOfString1 = orderNoarr).length, b = 0; b < i; ) { String orderNo = arrayOfString1[b];
/*      */       
/*  931 */       Query query = sess.createQuery("from TransferDetails where orderNo = :orderNo");
/*  932 */       query.setString("orderNo", orderNo);
/*  933 */       List<TransferDetails> tdList = query.list();
/*      */       
/*  935 */       TransferDetails td = tdList.get(0);
/*      */ 
/*      */       
/*  938 */       if ("3".equals(td.getStateOfPayment())) {
/*      */         
/*  940 */         Query query1 = sess.createQuery("from Ad11 where ead001 = " + td.getEad001());
/*  941 */         List<Ad11> ad11List = query1.list();
/*      */         
/*  943 */         if (!ad11List.isEmpty()) {
/*      */           
/*  945 */           Ad11 ad11 = ad11List.get(0);
/*  946 */           if (!"0".equals(ad11.getAae117())) {
/*  947 */             ad11.setAae117("0");
/*  948 */             sess.update(ad11);
/*      */           } else {
/*  950 */             throw new AppException("鏀粯鏍囪涓嶈兘涓烘湭鏀粯锛?);
/*      */           }
/*      */         
/*      */         } 
/*      */       } else {
/*      */         
/*  956 */         throw new AppException("鍙兘灏嗚浆璐︾姸鎬佷负杞处澶辫触鐨勬暟鎹洖閫€锛?);
/*      */       } 
/*      */       b++; }
/*      */   
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void queryProvinceCode() throws AppException {
/*  967 */     StringBuffer result = new StringBuffer();
/*      */ 
/*      */     
/*      */     try {
/*  971 */       result.append(sendHttp(URLEncoder.encode(queryProvinceCodeXML("100013").toString(), "UTF-8"), "100013"));
/*      */     }
/*  973 */     catch (Exception e) {
/*  974 */       e.printStackTrace();
/*      */     } 
/*      */     
/*  977 */     ResponseContent<ProvinceCodeDTO> rc = XMLTransferAccountsUtil.queryProvinceCodeXML(result);
/*      */ 
/*      */     
/*  980 */     saveProvinceCode(((ProvinceCodeDTO)rc.getResponseBody()).getProvinceInfo());
/*      */     
/*  982 */     StringBuffer result2 = new StringBuffer();
/*      */ 
/*      */     
/*      */     try {
/*  986 */       result2.append(sendHttp(URLEncoder.encode(queryProvinceCodeXML("100016").toString(), "UTF-8"), "100016"));
/*      */     }
/*  988 */     catch (Exception e) {
/*  989 */       e.printStackTrace();
/*      */     } 
/*      */ 
/*      */     
/*  993 */     ResponseContent<BankTypeDTO> rc2 = XMLTransferAccountsUtil.queryBankTypeXML(result2);
/*      */ 
/*      */     
/*  996 */     saveBankType(((BankTypeDTO)rc2.getResponseBody()).getBtList());
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void queryCityCode(QueryCityCodeDTO qcDTO) throws AppException {
/* 1003 */     StringBuffer result = new StringBuffer();
/*      */ 
/*      */     
/*      */     try {
/* 1007 */       result.append(sendHttp(URLEncoder.encode(queryCityCodeCodeXML(qcDTO).toString(), "UTF-8"), "100014"));
/*      */     }
/* 1009 */     catch (Exception e) {
/* 1010 */       e.printStackTrace();
/*      */     } 
/*      */     
/* 1013 */     ResponseContent<CityCodeDTO> rc = XMLTransferAccountsUtil.queryCityCodeXML(result);
/*      */ 
/*      */     
/* 1016 */     saveCityCode(qcDTO, (CityCodeDTO)rc.getResponseBody());
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public ResponseContent<UnionBankNoDTO> queryUnionBankNo(QueryUnionBankNoDTO qubDTO) throws AppException {
/* 1022 */     StringBuffer result = new StringBuffer();
/*      */     
/* 1024 */     HBSession sess = HBUtil.getHBSession();
/*      */ 
/*      */     
/* 1027 */     Query query = sess.createQuery("from BankTypeInfo where bankType = :bankType");
/* 1028 */     query.setString("bankType", qubDTO.getBankType());
/* 1029 */     List<BankTypeInfo> pcList = query.list();
/*      */     
/* 1031 */     String bankName = "";
/*      */     
/* 1033 */     if (!pcList.isEmpty())
/*      */     {
/* 1035 */       bankName = ((BankTypeInfo)pcList.get(0)).getBankName();
/*      */     }
/*      */ 
/*      */ 
/*      */     
/*      */     try {
/* 1041 */       result.append(sendHttp(URLEncoder.encode(queryUnionBankNoXML(qubDTO, bankName).toString(), "UTF-8"), "100015"));
/*      */     }
/* 1043 */     catch (Exception e) {
/* 1044 */       e.printStackTrace();
/*      */     } 
/*      */     
/* 1047 */     ResponseContent<UnionBankNoDTO> rc = XMLTransferAccountsUtil.queryUnionBankNoXML(result);
/* 1048 */     return rc;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public StringBuffer queryProvinceCodeXML(String tranCode) throws AppException {
/* 1057 */     StringBuffer sbf = new StringBuffer();
/* 1058 */     String serialNo = 
/* 1059 */       String.valueOf((new SimpleDateFormat("yyyyMMddHHmmssSSS")).format(new Date())) + 
/* 1060 */       "qpc";
/*      */     
/* 1062 */     sbf.append("<?xml version=\"1.0\" encoding=\"UTF-8\"?><ebank><reqHead>");
/* 1063 */     sbf.append("<custNo>2000964650</custNo>");
/* 1064 */     sbf.append("<userId>000000</userId>");
/* 1065 */     sbf.append("<tranCode>" + tranCode + "</tranCode>");
/* 1066 */     sbf.append("<serialNo>" + serialNo + "</serialNo>");
/* 1067 */     sbf.append("<reqDate>" + (
/* 1068 */         new SimpleDateFormat("yyyyMMdd")).format(new Date()) + 
/* 1069 */         "</reqDate>");
/* 1070 */     sbf.append("<reqTime>" + (
/* 1071 */         new SimpleDateFormat("HHmmssSSS")).format(new Date()) + 
/* 1072 */         "</reqTime></reqHead><reqBody>");
/* 1073 */     sbf.append("</reqBody></ebank>");
/*      */     
/* 1075 */     return sbf;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public StringBuffer queryCityCodeCodeXML(QueryCityCodeDTO qcDTO) {
/* 1081 */     StringBuffer sbf = new StringBuffer();
/* 1082 */     String serialNo = 
/* 1083 */       String.valueOf((new SimpleDateFormat("yyyyMMddHHmmssSSS")).format(new Date())) + 
/* 1084 */       "qcc";
/*      */     
/* 1086 */     sbf.append("<?xml version=\"1.0\" encoding=\"UTF-8\"?><ebank><reqHead>");
/* 1087 */     sbf.append("<custNo>2000964650</custNo>");
/* 1088 */     sbf.append("<userId>000000</userId>");
/* 1089 */     sbf.append("<tranCode>100014</tranCode>");
/* 1090 */     sbf.append("<serialNo>" + serialNo + "</serialNo>");
/* 1091 */     sbf.append("<reqDate>" + (
/* 1092 */         new SimpleDateFormat("yyyyMMdd")).format(new Date()) + 
/* 1093 */         "</reqDate>");
/* 1094 */     sbf.append("<reqTime>" + (
/* 1095 */         new SimpleDateFormat("HHmmssSSS")).format(new Date()) + 
/* 1096 */         "</reqTime></reqHead><reqBody>");
/* 1097 */     sbf.append("<bankType>" + qcDTO.getBankType() + "</bankType>");
/* 1098 */     sbf.append("<provinceCode>" + qcDTO.getProvinceCode() + "</provinceCode>");
/* 1099 */     sbf.append("</reqBody></ebank>");
/*      */     
/* 1101 */     return sbf;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public StringBuffer queryUnionBankNoXML(QueryUnionBankNoDTO qubDTO, String bankName) {
/* 1107 */     StringBuffer sbf = new StringBuffer();
/* 1108 */     String serialNo = 
/* 1109 */       String.valueOf((new SimpleDateFormat("yyyyMMddHHmmssSSS")).format(new Date())) + 
/* 1110 */       "qub";
/*      */     
/* 1112 */     sbf.append("<?xml version=\"1.0\" encoding=\"UTF-8\"?><ebank><reqHead>");
/* 1113 */     sbf.append("<custNo>2000964650</custNo>");
/* 1114 */     sbf.append("<userId>000000</userId>");
/* 1115 */     sbf.append("<tranCode>100015</tranCode>");
/* 1116 */     sbf.append("<serialNo>" + serialNo + "</serialNo>");
/* 1117 */     sbf.append("<reqDate>" + (
/* 1118 */         new SimpleDateFormat("yyyyMMdd")).format(new Date()) + 
/* 1119 */         "</reqDate>");
/* 1120 */     sbf.append("<reqTime>" + (
/* 1121 */         new SimpleDateFormat("HHmmssSSS")).format(new Date()) + 
/* 1122 */         "</reqTime></reqHead><reqBody>");
/* 1123 */     sbf.append("<bankType>" + qubDTO.getBankType() + "</bankType>");
/* 1124 */     sbf.append("<provinceCode>" + qubDTO.getProvinceCode() + "</provinceCode>");
/* 1125 */     sbf.append("<bankName>" + bankName + "</bankName>");
/* 1126 */     sbf.append("<cityCode>" + qubDTO.getCityCode() + "</cityCode>");
/* 1127 */     sbf.append("<rcuFlag>" + qubDTO.getRcuFlag() + "</rcuFlag>");
/* 1128 */     sbf.append("</reqBody></ebank>");
/*      */     
/* 1130 */     return sbf;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void saveProvinceCode(List<ProvinceInfo> provinceInfo) throws AppException {
/* 1137 */     HBSession sess = HBUtil.getHBSession();
/*      */     
/* 1139 */     Query query = sess.createQuery("from ProvinceCode");
/* 1140 */     List<ProvinceCode> pcList = query.list();
/*      */ 
/*      */     
/* 1143 */     if (!pcList.isEmpty()) {
/* 1144 */       for (ProvinceCode provinceCode : pcList) {
/* 1145 */         if (provinceCode != null) {
/* 1146 */           sess.delete(provinceCode);
/*      */         }
/*      */       } 
/*      */     }
/*      */ 
/*      */     
/* 1152 */     for (ProvinceInfo pi : provinceInfo) {
/*      */       
/* 1154 */       ProvinceCode pc = new ProvinceCode();
/* 1155 */       pc.setId(Long.valueOf(HBUtil.getSequence("SQ_PROVINCECODE")));
/* 1156 */       pc.setProvinceCode(pi.getProvinceCode());
/* 1157 */       pc.setProvinceName(pi.getProvinceName());
/*      */       
/* 1159 */       sess.save(pc);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void saveBankType(List<BankTypeInfo> btList) throws AppException {
/* 1169 */     HBSession sess = HBUtil.getHBSession();
/*      */     
/* 1171 */     Query query = sess.createQuery("from BankTypeInfo");
/* 1172 */     List<BankTypeInfo> pcList = query.list();
/*      */ 
/*      */     
/* 1175 */     if (!pcList.isEmpty()) {
/* 1176 */       for (BankTypeInfo bt : pcList) {
/* 1177 */         if (bt != null) {
/* 1178 */           sess.delete(bt);
/*      */         }
/*      */       } 
/*      */     }
/*      */ 
/*      */     
/* 1184 */     for (BankTypeInfo bt : btList) {
/*      */       
/* 1186 */       BankTypeInfo bti = new BankTypeInfo();
/* 1187 */       bti.setId(Long.valueOf(HBUtil.getSequence("SQ_BANKTYPEINFO")));
/* 1188 */       bti.setBankType(bt.getBankType());
/* 1189 */       bti.setBankName(bt.getBankName());
/*      */       
/* 1191 */       sess.save(bti);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void saveCityCode(QueryCityCodeDTO qcDTO, CityCodeDTO ccDTO) throws AppException {
/* 1200 */     HBSession sess = HBUtil.getHBSession();
/*      */     
/* 1202 */     Query query = sess.createQuery("from CityCodeInfo where provinceCode = :provinceCode");
/* 1203 */     query.setString("provinceCode", qcDTO.getProvinceCode());
/* 1204 */     List<CityCodeInfo> pcList = query.list();
/*      */ 
/*      */     
/* 1207 */     if (!pcList.isEmpty()) {
/* 1208 */       for (CityCodeInfo bt : pcList) {
/* 1209 */         if (bt != null) {
/* 1210 */           sess.delete(bt);
/*      */         }
/*      */       } 
/*      */     }
/*      */ 
/*      */     
/* 1216 */     for (CityInfo ci : ccDTO.getICityInfo()) {
/*      */       
/* 1218 */       CityCodeInfo cci = new CityCodeInfo();
/* 1219 */       cci.setId(Long.valueOf(HBUtil.getSequence("SQ_CITYCODEINFO")));
/* 1220 */       cci.setProvinceCode(qcDTO.getProvinceCode());
/* 1221 */       cci.setRcuFlag(ccDTO.getRcuFlag());
/* 1222 */       cci.setCityCode(ci.getCityCode());
/* 1223 */       cci.setCityName(ci.getCityName());
/*      */       
/* 1225 */       sess.save(cci);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String transformTranChannel(String tranChannel) {
/* 1233 */     String value = "";
/*      */ 
/*      */     
/* 1236 */     try { EnumTranChannel etc = EnumTranChannel.valueOf(tranChannel);
/* 1237 */       switch (etc)
/*      */       { case null:
/* 1239 */           value = "鑷姪缁堢";
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */           
/* 1341 */           return value;case CA: value = "ATM"; return value;case CC: value = "鐢佃瘽閾惰鎴朇ALLCENTER"; return value;case CP: value = "鐢佃瘽POS"; return value;case ER: value = "宸敊骞冲彴"; return value;case FM: value = "璐㈠姟绠＄悊"; return value;case FX: value = "鍥介檯涓氬姟"; return value;case IA: value = "鍐滀俊閾堕€氬厬"; return value;case IB: value = "鏀粯瀹?; return value;case IC: value = "宸ヨ鏌滈潰閫?; return value;case ID: value = "鐢靛瓙姹囩エ"; return value;case IE: value = "缃戦摱"; return value;case IK: value = "瀹佹尝甯傛皯鍗?; return value;case IL: value = "鍐滀俊閾剁數瀛愭眹鍏?; return value;case IM: value = "鍓嶇疆"; return value;case IN: value = "瀹佹尝鍚屽煄鏀粯"; return value;case IP: value = "POS"; return value;case IR: value = "浜鸿鎺ュ彛(澶у皬棰?"; return value;case IT: value = "浠栬锛堟敮鎸佹煖闈㈤€氾級"; return value;case IU: value = "閾惰仈"; return value;case IX: value = "灏忛閫氬瓨閫氬厬"; return value;case IZ: value = "瀹佹尝閫氬厬鍊熻鏉ヨ处"; return value;case I3: value = "绗笁鏂?; return value;case MI: value = "淇℃伅绠＄悊"; return value;case ME: value = "鎵嬫満閾惰"; return value;case NA: value = "鍐滀俊閾禔TM"; return value;case SM: value = "鐭鏈嶅姟"; return value;case TE: value = "鏌滈潰"; return value;case UA: value = "閾惰仈ATM"; return value;case UP: value = "閾惰仈POS"; return value;case UT: value = "閾惰仈鏌滈潰"; return value;case SL: value = "璺ㄨ蹇€熸眹娆?; return value; }  value = tranChannel; } catch (Exception e) { e.printStackTrace(); }  return value;
/*      */   }
/*      */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\medicalexpenseverifymgmt\bs\RequestBankCorporateDirectLinkageBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
