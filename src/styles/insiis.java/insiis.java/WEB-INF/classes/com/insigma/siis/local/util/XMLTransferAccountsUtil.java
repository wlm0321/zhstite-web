/*     */ package WEB.com.insigma.siis.local.util;
/*     */ 
/*     */ import com.insigma.siis.local.business.finance.bs.BankInfo;
/*     */ import com.insigma.siis.local.business.finance.bs.BankTypeDTO;
/*     */ import com.insigma.siis.local.business.finance.bs.BankTypeInfo;
/*     */ import com.insigma.siis.local.business.finance.bs.CityCodeDTO;
/*     */ import com.insigma.siis.local.business.finance.bs.CityInfo;
/*     */ import com.insigma.siis.local.business.finance.bs.ProvinceCodeDTO;
/*     */ import com.insigma.siis.local.business.finance.bs.ProvinceInfo;
/*     */ import com.insigma.siis.local.business.finance.bs.RespHead;
/*     */ import com.insigma.siis.local.business.finance.bs.ResponseContent;
/*     */ import com.insigma.siis.local.business.finance.bs.TradeInfo;
/*     */ import com.insigma.siis.local.business.finance.bs.TransactionDetailstDTO;
/*     */ import com.insigma.siis.local.business.finance.bs.TransferDetailsDTO;
/*     */ import com.insigma.siis.local.business.finance.bs.TransferResultEnquiryDTO;
/*     */ import com.insigma.siis.local.business.finance.bs.TransferResultEnquiryInfo;
/*     */ import com.insigma.siis.local.business.finance.bs.UnionBankNoDTO;
/*     */ import com.insigma.siis.local.business.finance.entity.TransactionDetailst;
/*     */ import java.text.SimpleDateFormat;
/*     */ import java.util.ArrayList;
/*     */ import java.util.HashMap;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import org.dom4j.Document;
/*     */ import org.dom4j.DocumentHelper;
/*     */ import org.dom4j.Element;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class XMLTransferAccountsUtil
/*     */ {
/*     */   public static ResponseContent<TransferDetailsDTO> transferAccountsXML(String xmlStr) {
/*  40 */     Document document = null;
/*  41 */     HashMap<String, String> map = new HashMap<String, String>();
/*     */ 
/*     */     
/*  44 */     List<Map<String, String>> bsnList = new ArrayList<Map<String, String>>();
/*     */ 
/*     */     
/*     */     try {
/*  48 */       document = DocumentHelper.parseText(xmlStr);
/*  49 */       Element rootElement = document.getRootElement();
/*     */       
/*  51 */       List<Element> ebankElementList = rootElement.elements();
/*     */       
/*  53 */       for (Element ebankElement : ebankElementList) {
/*     */ 
/*     */         
/*  56 */         List<Element> resHeadElementList = ebankElement.elements();
/*  57 */         for (Element resHeadElement : resHeadElementList)
/*     */         {
/*  59 */           map.put(resHeadElement.getName(), resHeadElement.getText());
/*     */ 
/*     */           
/*  62 */           List<Element> bnListElementList = resHeadElement.elements();
/*     */           
/*  64 */           for (Element bnListElement : bnListElementList)
/*     */           {
/*     */             
/*  67 */             List<Element> rowElementList = bnListElement.elements();
/*  68 */             HashMap<String, String> rowMap = new HashMap<String, String>();
/*     */             
/*  70 */             for (Element rowElemen : rowElementList)
/*     */             {
/*  72 */               rowMap.put(rowElemen.getName(), rowElemen.getText());
/*     */             }
/*     */ 
/*     */             
/*  76 */             bsnList.add(rowMap);
/*     */           }
/*     */         
/*     */         }
/*     */       
/*     */       } 
/*  82 */     } catch (Exception e) {
/*  83 */       e.printStackTrace();
/*     */     } 
/*     */     
/*  86 */     ResponseContent<TransferDetailsDTO> rc = new ResponseContent();
/*     */     
/*  88 */     RespHead rh = new RespHead();
/*     */     
/*  90 */     rh.setRetCode(map.get("retCode"));
/*  91 */     rh.setResDate(map.get("resDate"));
/*  92 */     rh.setResTime(map.get("resTime"));
/*  93 */     rh.setCustNo(map.get("custNo"));
/*  94 */     rh.setUserId(map.get("userId"));
/*  95 */     rh.setTranCode(map.get("tranCode"));
/*  96 */     rh.setSerialNo(map.get("serialNo"));
/*  97 */     rh.setReqDate(map.get("reqDate"));
/*  98 */     rh.setReqTime(map.get("reqTime"));
/*     */     
/* 100 */     TransferDetailsDTO tdDTO = new TransferDetailsDTO();
/*     */     
/* 102 */     tdDTO.setBatchNo(map.get("batchNo"));
/* 103 */     tdDTO.setBsnList(new ArrayList());
/*     */     
/* 105 */     for (Map<String, String> rowMap : bsnList) {
/*     */       
/* 107 */       TradeInfo tInfo = new TradeInfo();
/* 108 */       tInfo.setCommFlowNo(rowMap.get("commFlowNo"));
/* 109 */       tInfo.setPayAccountNo(rowMap.get("payAccountNo"));
/* 110 */       tInfo.setRecAccountNo(rowMap.get("recAccountNo"));
/* 111 */       tInfo.setAmount(Double.valueOf(rowMap.get("amount")));
/*     */       
/* 113 */       tdDTO.getBsnList().add(tInfo);
/*     */     } 
/*     */ 
/*     */     
/* 117 */     rc.setRespHead(rh);
/* 118 */     rc.setResponseBody(tdDTO);
/*     */     
/* 120 */     return rc;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static ResponseContent<TransactionDetailstDTO> queryTheDetailXML(String xmlStr) {
/* 126 */     Document document = null;
/* 127 */     HashMap<String, String> map = new HashMap<String, String>();
/*     */ 
/*     */     
/* 130 */     List<Map<String, String>> bsnList = new ArrayList<Map<String, String>>();
/*     */ 
/*     */     
/*     */     try {
/* 134 */       document = DocumentHelper.parseText(xmlStr);
/* 135 */       Element rootElement = document.getRootElement();
/*     */       
/* 137 */       List<Element> ebankElementList = rootElement.elements();
/*     */       
/* 139 */       for (Element ebankElement : ebankElementList) {
/*     */ 
/*     */         
/* 142 */         List<Element> resHeadElementList = ebankElement.elements();
/* 143 */         for (Element resHeadElement : resHeadElementList)
/*     */         {
/* 145 */           map.put(resHeadElement.getName(), resHeadElement.getText());
/*     */ 
/*     */           
/* 148 */           List<Element> bnListElementList = resHeadElement.elements();
/*     */           
/* 150 */           for (Element bnListElement : bnListElementList)
/*     */           {
/*     */             
/* 153 */             List<Element> rowElementList = bnListElement.elements();
/* 154 */             HashMap<String, String> rowMap = new HashMap<String, String>();
/*     */             
/* 156 */             for (Element rowElemen : rowElementList)
/*     */             {
/* 158 */               rowMap.put(rowElemen.getName(), rowElemen.getText());
/*     */             }
/*     */ 
/*     */             
/* 162 */             bsnList.add(rowMap);
/*     */           }
/*     */         
/*     */         }
/*     */       
/*     */       } 
/* 168 */     } catch (Exception e) {
/* 169 */       e.printStackTrace();
/*     */     } 
/*     */     
/* 172 */     ResponseContent<TransactionDetailstDTO> rc = new ResponseContent();
/*     */     
/* 174 */     RespHead rh = new RespHead();
/*     */     
/* 176 */     rh.setRetCode(map.get("retCode"));
/* 177 */     rh.setResDate(map.get("resDate"));
/* 178 */     rh.setResTime(map.get("resTime"));
/* 179 */     rh.setCustNo(map.get("custNo"));
/* 180 */     rh.setUserId(map.get("userId"));
/* 181 */     rh.setTranCode(map.get("tranCode"));
/* 182 */     rh.setSerialNo(map.get("serialNo"));
/* 183 */     rh.setReqDate(map.get("reqDate"));
/* 184 */     rh.setReqTime(map.get("reqTime"));
/*     */     
/* 186 */     TransactionDetailstDTO tdDTO = new TransactionDetailstDTO();
/*     */     
/* 188 */     tdDTO.setPage(Integer.valueOf(map.get("page")));
/* 189 */     tdDTO.setTotalNumber(Integer.valueOf(map.get("totalNumber")));
/* 190 */     tdDTO.setTransDetailList(new ArrayList());
/* 191 */     SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd");
/* 192 */     for (Map<String, String> map2 : bsnList) {
/*     */       
/* 194 */       TransactionDetailst td = new TransactionDetailst();
/*     */ 
/*     */       
/*     */       try {
/* 198 */         td.setAccountNo(map2.get("accountNo"));
/* 199 */         td.setTransferDate(sdf
/* 200 */             .parse(map2.get("transferDate")));
/* 201 */         td.setSpmTransferDate(sdf.format(td.getTransferDate()));
/* 202 */         td.setTransferFlowNo(map2.get("transferFlowNo"));
/* 203 */         td.setSubTranFlow(map2.get("subTranFlow"));
/* 204 */         td.setCurrencyType(map2.get("currencyType"));
/* 205 */         td.setCashFlag(map2.get("cashFlag"));
/* 206 */         td.setLoanFlag(map2.get("loanFlag"));
/* 207 */         td.setTransferSum(Double.valueOf(map2.get("transferSum")));
/* 208 */         td.setBalance(Double.valueOf(map2.get("balance")));
/* 209 */         td.setVouchersNo(map2.get("vouchersNo"));
/* 210 */         td.setOtherAccNo(map2.get("otherAccNo"));
/* 211 */         td.setRecAccountName(map2.get("recAccountName"));
/* 212 */         td.setTransferTime((new SimpleDateFormat("yyyy-MM-dd-HH.mm.ss.SSSSS")).parse(map2.get("transferTime")));
/* 213 */         td.setTransferTimeDate(sdf.format(td.getTransferTime()));
/* 214 */         td.setTranChannel(map2.get("tranChannel"));
/* 215 */         td.setRemark(map2.get("remark"));
/* 216 */         td.setRemarkCode(map2.get("remarkCode"));
/*     */       }
/* 218 */       catch (Exception e) {
/* 219 */         e.printStackTrace();
/*     */       } 
/*     */       
/* 222 */       tdDTO.getTransDetailList().add(td);
/*     */     } 
/*     */ 
/*     */     
/* 226 */     rc.setRespHead(rh);
/* 227 */     rc.setResponseBody(tdDTO);
/*     */     
/* 229 */     return rc;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static ResponseContent<TransferResultEnquiryDTO> transferResultEnquiryXML(String xmlStr) {
/* 235 */     Document document = null;
/* 236 */     HashMap<String, String> map = new HashMap<String, String>();
/*     */ 
/*     */     
/* 239 */     List<Map<String, String>> bsnList = new ArrayList<Map<String, String>>();
/*     */ 
/*     */     
/*     */     try {
/* 243 */       document = DocumentHelper.parseText(xmlStr);
/* 244 */       Element rootElement = document.getRootElement();
/*     */       
/* 246 */       List<Element> ebankElementList = rootElement.elements();
/*     */       
/* 248 */       for (Element ebankElement : ebankElementList) {
/*     */ 
/*     */         
/* 251 */         List<Element> resHeadElementList = ebankElement.elements();
/* 252 */         for (Element resHeadElement : resHeadElementList)
/*     */         {
/* 254 */           map.put(resHeadElement.getName(), resHeadElement.getText());
/*     */ 
/*     */           
/* 257 */           List<Element> bnListElementList = resHeadElement.elements();
/*     */           
/* 259 */           for (Element bnListElement : bnListElementList)
/*     */           {
/*     */             
/* 262 */             List<Element> rowElementList = bnListElement.elements();
/* 263 */             HashMap<String, String> rowMap = new HashMap<String, String>();
/*     */             
/* 265 */             for (Element rowElemen : rowElementList)
/*     */             {
/* 267 */               rowMap.put(rowElemen.getName(), rowElemen.getText());
/*     */             }
/*     */ 
/*     */             
/* 271 */             bsnList.add(rowMap);
/*     */           }
/*     */         
/*     */         }
/*     */       
/*     */       } 
/* 277 */     } catch (Exception e) {
/* 278 */       e.printStackTrace();
/*     */     } 
/*     */     
/* 281 */     ResponseContent<TransferResultEnquiryDTO> rc = new ResponseContent();
/*     */     
/* 283 */     RespHead rh = new RespHead();
/*     */     
/* 285 */     rh.setRetCode(map.get("retCode"));
/* 286 */     rh.setResDate(map.get("resDate"));
/* 287 */     rh.setResTime(map.get("resTime"));
/* 288 */     rh.setCustNo(map.get("custNo"));
/* 289 */     rh.setUserId(map.get("userId"));
/* 290 */     rh.setTranCode(map.get("tranCode"));
/* 291 */     rh.setSerialNo(map.get("serialNo"));
/* 292 */     rh.setReqDate(map.get("reqDate"));
/* 293 */     rh.setReqTime(map.get("reqTime"));
/*     */     
/* 295 */     TransferResultEnquiryDTO tdDTO = new TransferResultEnquiryDTO();
/*     */     
/* 297 */     tdDTO.setList(new ArrayList());
/*     */     
/* 299 */     for (Map<String, String> map2 : bsnList) {
/*     */       
/* 301 */       TransferResultEnquiryInfo td = new TransferResultEnquiryInfo();
/*     */ 
/*     */       
/*     */       try {
/* 305 */         td.setOrderFlowNo(map2.get("orderFlowNo"));
/* 306 */         td.setCorpSN(map2.get("corpSN"));
/* 307 */         td.setState(map2.get("state"));
/* 308 */         td.setErrorMessage(map2.get("errorMessage"));
/* 309 */         td.setAmount(Double.valueOf(map2.get("amount")).doubleValue());
/*     */       }
/* 311 */       catch (Exception e) {
/* 312 */         e.printStackTrace();
/*     */       } 
/*     */       
/* 315 */       tdDTO.getList().add(td);
/*     */     } 
/*     */ 
/*     */     
/* 319 */     rc.setRespHead(rh);
/* 320 */     rc.setResponseBody(tdDTO);
/*     */     
/* 322 */     return rc;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static ResponseContent<ProvinceCodeDTO> queryProvinceCodeXML(StringBuffer result) {
/* 328 */     Document document = null;
/* 329 */     HashMap<String, String> map = new HashMap<String, String>();
/*     */ 
/*     */     
/* 332 */     List<Map<String, String>> bsnList = new ArrayList<Map<String, String>>();
/*     */ 
/*     */     
/*     */     try {
/* 336 */       document = DocumentHelper.parseText(result.toString());
/* 337 */       Element rootElement = document.getRootElement();
/*     */       
/* 339 */       List<Element> ebankElementList = rootElement.elements();
/*     */       
/* 341 */       for (Element ebankElement : ebankElementList) {
/*     */ 
/*     */         
/* 344 */         List<Element> resHeadElementList = ebankElement.elements();
/* 345 */         for (Element resHeadElement : resHeadElementList)
/*     */         {
/* 347 */           map.put(resHeadElement.getName(), resHeadElement.getText());
/*     */ 
/*     */           
/* 350 */           List<Element> bnListElementList = resHeadElement.elements();
/*     */           
/* 352 */           for (Element bnListElement : bnListElementList)
/*     */           {
/*     */             
/* 355 */             List<Element> rowElementList = bnListElement.elements();
/* 356 */             HashMap<String, String> rowMap = new HashMap<String, String>();
/*     */             
/* 358 */             for (Element rowElemen : rowElementList)
/*     */             {
/* 360 */               rowMap.put(rowElemen.getName(), rowElemen.getText());
/*     */             }
/*     */ 
/*     */             
/* 364 */             bsnList.add(rowMap);
/*     */           }
/*     */         
/*     */         }
/*     */       
/*     */       } 
/* 370 */     } catch (Exception e) {
/* 371 */       e.printStackTrace();
/*     */     } 
/*     */     
/* 374 */     ResponseContent<ProvinceCodeDTO> rc = new ResponseContent();
/*     */     
/* 376 */     RespHead rh = new RespHead();
/*     */     
/* 378 */     rh.setRetCode(map.get("retCode"));
/* 379 */     rh.setResDate(map.get("resDate"));
/* 380 */     rh.setResTime(map.get("resTime"));
/* 381 */     rh.setCustNo(map.get("custNo"));
/* 382 */     rh.setUserId(map.get("userId"));
/* 383 */     rh.setTranCode(map.get("tranCode"));
/* 384 */     rh.setSerialNo(map.get("serialNo"));
/* 385 */     rh.setReqDate(map.get("reqDate"));
/* 386 */     rh.setReqTime(map.get("reqTime"));
/*     */     
/* 388 */     ProvinceCodeDTO tdDTO = new ProvinceCodeDTO();
/*     */     
/* 390 */     tdDTO.setProvinceInfo(new ArrayList());
/*     */     
/* 392 */     for (Map<String, String> map2 : bsnList) {
/*     */       
/* 394 */       ProvinceInfo td = new ProvinceInfo();
/*     */ 
/*     */       
/*     */       try {
/* 398 */         td.setProvinceCode(map2.get("provinceCode"));
/* 399 */         td.setProvinceName(map2.get("provinceName"));
/*     */       }
/* 401 */       catch (Exception e) {
/* 402 */         e.printStackTrace();
/*     */       } 
/*     */       
/* 405 */       tdDTO.getProvinceInfo().add(td);
/*     */     } 
/*     */ 
/*     */     
/* 409 */     rc.setRespHead(rh);
/* 410 */     rc.setResponseBody(tdDTO);
/*     */     
/* 412 */     return rc;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static ResponseContent<BankTypeDTO> queryBankTypeXML(StringBuffer result) {
/* 418 */     Document document = null;
/* 419 */     HashMap<String, String> map = new HashMap<String, String>();
/*     */ 
/*     */     
/* 422 */     List<Map<String, String>> bsnList = new ArrayList<Map<String, String>>();
/*     */ 
/*     */     
/*     */     try {
/* 426 */       document = DocumentHelper.parseText(result.toString());
/* 427 */       Element rootElement = document.getRootElement();
/*     */       
/* 429 */       List<Element> ebankElementList = rootElement.elements();
/*     */       
/* 431 */       for (Element ebankElement : ebankElementList) {
/*     */ 
/*     */         
/* 434 */         List<Element> resHeadElementList = ebankElement.elements();
/* 435 */         for (Element resHeadElement : resHeadElementList)
/*     */         {
/* 437 */           map.put(resHeadElement.getName(), resHeadElement.getText());
/*     */ 
/*     */           
/* 440 */           List<Element> bnListElementList = resHeadElement.elements();
/*     */           
/* 442 */           for (Element bnListElement : bnListElementList)
/*     */           {
/*     */             
/* 445 */             List<Element> rowElementList = bnListElement.elements();
/* 446 */             HashMap<String, String> rowMap = new HashMap<String, String>();
/*     */             
/* 448 */             for (Element rowElemen : rowElementList)
/*     */             {
/* 450 */               rowMap.put(rowElemen.getName(), rowElemen.getText());
/*     */             }
/*     */ 
/*     */             
/* 454 */             bsnList.add(rowMap);
/*     */           }
/*     */         
/*     */         }
/*     */       
/*     */       } 
/* 460 */     } catch (Exception e) {
/* 461 */       e.printStackTrace();
/*     */     } 
/*     */     
/* 464 */     ResponseContent<BankTypeDTO> rc = new ResponseContent();
/*     */     
/* 466 */     RespHead rh = new RespHead();
/*     */     
/* 468 */     rh.setRetCode(map.get("retCode"));
/* 469 */     rh.setResDate(map.get("resDate"));
/* 470 */     rh.setResTime(map.get("resTime"));
/* 471 */     rh.setCustNo(map.get("custNo"));
/* 472 */     rh.setUserId(map.get("userId"));
/* 473 */     rh.setTranCode(map.get("tranCode"));
/* 474 */     rh.setSerialNo(map.get("serialNo"));
/* 475 */     rh.setReqDate(map.get("reqDate"));
/* 476 */     rh.setReqTime(map.get("reqTime"));
/*     */     
/* 478 */     BankTypeDTO tdDTO = new BankTypeDTO();
/*     */     
/* 480 */     tdDTO.setBtList(new ArrayList());
/*     */     
/* 482 */     for (Map<String, String> map2 : bsnList) {
/*     */       
/* 484 */       BankTypeInfo bt = new BankTypeInfo();
/*     */ 
/*     */       
/*     */       try {
/* 488 */         bt.setBankType(map2.get("bankType"));
/* 489 */         bt.setBankName(map2.get("bankName"));
/*     */       }
/* 491 */       catch (Exception e) {
/* 492 */         e.printStackTrace();
/*     */       } 
/*     */       
/* 495 */       tdDTO.getBtList().add(bt);
/*     */     } 
/*     */ 
/*     */     
/* 499 */     rc.setRespHead(rh);
/* 500 */     rc.setResponseBody(tdDTO);
/*     */     
/* 502 */     return rc;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static ResponseContent<CityCodeDTO> queryCityCodeXML(StringBuffer result) {
/* 508 */     Document document = null;
/* 509 */     HashMap<String, String> map = new HashMap<String, String>();
/*     */ 
/*     */     
/* 512 */     List<Map<String, String>> bsnList = new ArrayList<Map<String, String>>();
/*     */ 
/*     */     
/*     */     try {
/* 516 */       document = DocumentHelper.parseText(result.toString());
/* 517 */       Element rootElement = document.getRootElement();
/*     */       
/* 519 */       List<Element> ebankElementList = rootElement.elements();
/*     */       
/* 521 */       for (Element ebankElement : ebankElementList) {
/*     */ 
/*     */         
/* 524 */         List<Element> resHeadElementList = ebankElement.elements();
/* 525 */         for (Element resHeadElement : resHeadElementList)
/*     */         {
/* 527 */           map.put(resHeadElement.getName(), resHeadElement.getText());
/*     */ 
/*     */           
/* 530 */           List<Element> bnListElementList = resHeadElement.elements();
/*     */           
/* 532 */           for (Element bnListElement : bnListElementList)
/*     */           {
/*     */             
/* 535 */             List<Element> rowElementList = bnListElement.elements();
/* 536 */             HashMap<String, String> rowMap = new HashMap<String, String>();
/*     */             
/* 538 */             for (Element rowElemen : rowElementList)
/*     */             {
/* 540 */               rowMap.put(rowElemen.getName(), rowElemen.getText());
/*     */             }
/*     */ 
/*     */             
/* 544 */             bsnList.add(rowMap);
/*     */           }
/*     */         
/*     */         }
/*     */       
/*     */       } 
/* 550 */     } catch (Exception e) {
/* 551 */       e.printStackTrace();
/*     */     } 
/*     */     
/* 554 */     ResponseContent<CityCodeDTO> rc = new ResponseContent();
/*     */     
/* 556 */     RespHead rh = new RespHead();
/*     */     
/* 558 */     rh.setRetCode(map.get("retCode"));
/* 559 */     rh.setResDate(map.get("resDate"));
/* 560 */     rh.setResTime(map.get("resTime"));
/* 561 */     rh.setCustNo(map.get("custNo"));
/* 562 */     rh.setUserId(map.get("userId"));
/* 563 */     rh.setTranCode(map.get("tranCode"));
/* 564 */     rh.setSerialNo(map.get("serialNo"));
/* 565 */     rh.setReqDate(map.get("reqDate"));
/* 566 */     rh.setReqTime(map.get("reqTime"));
/*     */     
/* 568 */     CityCodeDTO tdDTO = new CityCodeDTO();
/*     */     
/* 570 */     tdDTO.setRcuFlag(map.get("rcuFlag"));
/* 571 */     tdDTO.setICityInfo(new ArrayList());
/*     */     
/* 573 */     for (Map<String, String> map2 : bsnList) {
/*     */       
/* 575 */       CityInfo ci = new CityInfo();
/*     */ 
/*     */       
/*     */       try {
/* 579 */         ci.setCityCode(map2.get("cityCode"));
/* 580 */         ci.setCityName(map2.get("cityName"));
/*     */       }
/* 582 */       catch (Exception e) {
/* 583 */         e.printStackTrace();
/*     */       } 
/*     */       
/* 586 */       tdDTO.getICityInfo().add(ci);
/*     */     } 
/*     */ 
/*     */     
/* 590 */     rc.setRespHead(rh);
/* 591 */     rc.setResponseBody(tdDTO);
/*     */     
/* 593 */     return rc;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static ResponseContent<UnionBankNoDTO> queryUnionBankNoXML(StringBuffer result) {
/* 599 */     Document document = null;
/* 600 */     HashMap<String, String> map = new HashMap<String, String>();
/*     */ 
/*     */     
/* 603 */     List<Map<String, String>> bsnList = new ArrayList<Map<String, String>>();
/*     */ 
/*     */     
/*     */     try {
/* 607 */       document = DocumentHelper.parseText(result.toString());
/* 608 */       Element rootElement = document.getRootElement();
/*     */       
/* 610 */       List<Element> ebankElementList = rootElement.elements();
/*     */       
/* 612 */       for (Element ebankElement : ebankElementList) {
/*     */ 
/*     */         
/* 615 */         List<Element> resHeadElementList = ebankElement.elements();
/* 616 */         for (Element resHeadElement : resHeadElementList)
/*     */         {
/* 618 */           map.put(resHeadElement.getName(), resHeadElement.getText());
/*     */ 
/*     */           
/* 621 */           List<Element> bnListElementList = resHeadElement.elements();
/*     */           
/* 623 */           for (Element bnListElement : bnListElementList)
/*     */           {
/*     */             
/* 626 */             List<Element> rowElementList = bnListElement.elements();
/* 627 */             HashMap<String, String> rowMap = new HashMap<String, String>();
/*     */             
/* 629 */             for (Element rowElemen : rowElementList)
/*     */             {
/* 631 */               rowMap.put(rowElemen.getName(), rowElemen.getText());
/*     */             }
/*     */ 
/*     */             
/* 635 */             bsnList.add(rowMap);
/*     */           }
/*     */         
/*     */         }
/*     */       
/*     */       } 
/* 641 */     } catch (Exception e) {
/* 642 */       e.printStackTrace();
/*     */     } 
/*     */     
/* 645 */     ResponseContent<UnionBankNoDTO> rc = new ResponseContent();
/*     */     
/* 647 */     RespHead rh = new RespHead();
/*     */     
/* 649 */     rh.setRetCode(map.get("retCode"));
/* 650 */     rh.setResDate(map.get("resDate"));
/* 651 */     rh.setResTime(map.get("resTime"));
/* 652 */     rh.setCustNo(map.get("custNo"));
/* 653 */     rh.setUserId(map.get("userId"));
/* 654 */     rh.setTranCode(map.get("tranCode"));
/* 655 */     rh.setSerialNo(map.get("serialNo"));
/* 656 */     rh.setReqDate(map.get("reqDate"));
/* 657 */     rh.setReqTime(map.get("reqTime"));
/*     */     
/* 659 */     UnionBankNoDTO tdDTO = new UnionBankNoDTO();
/*     */     
/* 661 */     tdDTO.setIBankInfo(new ArrayList());
/*     */     
/* 663 */     for (Map<String, String> map2 : bsnList) {
/*     */       
/* 665 */       BankInfo bi = new BankInfo();
/*     */ 
/*     */       
/*     */       try {
/* 669 */         bi.setUnionBankNo(map2.get("unionBankNo"));
/* 670 */         bi.setBankName(map2.get("bankName"));
/*     */       }
/* 672 */       catch (Exception e) {
/* 673 */         e.printStackTrace();
/*     */       } 
/*     */       
/* 676 */       tdDTO.getIBankInfo().add(bi);
/*     */     } 
/*     */     
/* 679 */     rc.setRespHead(rh);
/* 680 */     rc.setResponseBody(tdDTO);
/*     */     
/* 682 */     return rc;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\loca\\util\XMLTransferAccountsUtil.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
