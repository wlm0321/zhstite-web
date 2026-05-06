/*     */ package WEB.com.insigma.siis.local.module.fundcollection.paymentwageimportJBYL;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.IdCardManageBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonInsureCheckBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonnelInsuranceBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.AC04Fb;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.BatchCheckBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.entity.Batchcheck;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.PaymentWageDeclareEventJBYLBS;
/*     */ import com.insigma.siis.local.business.transfer.util.DateFactory;
/*     */ import com.insigma.siis.local.business.ygzwutil.bs.YgBS;
/*     */ import com.insigma.siis.local.business.ygzwutil.bs.YgDTO;
/*     */ import com.insigma.siis.local.module.fundcollection.paymentwageimport.PaymentWageImportDTO;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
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
/*     */ public class PaymentWageImportJBYLVS
/*     */   extends VSSupport
/*     */ {
/*     */   public List<AC04Fb> selectAc04(String flag) {
/*  40 */     HBSession sess = HBUtil.getHBSession();
/*  41 */     String hql = " from AC04Fb where flag=" + flag;
/*  42 */     List<AC04Fb> li_ac04 = sess.createQuery(hql).list();
/*  43 */     return li_ac04;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean checkOrgPerson(Long aaz001, String aae140) throws AppException {
/*  51 */     return (new PaymentWageDeclareEventJBYLBS()).checkOrgPerson(aaz001, aae140);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<PaymentWageImportDTO> getOrgPerson(Long aaz001, String aae140) throws AppException {
/*  61 */     return (new PaymentWageDeclareEventJBYLBS()).getOrgPerson(aaz001, aae140);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<PaymentWageImportDTO> checkPersonBatchInsure(Long aaz001_s, String aae140, String payimportData) throws AppException {
/*  70 */     IdCardManageBS idCardManageBS = new IdCardManageBS();
/*     */     
/*  72 */     PersonInsureCheckBS bs = new PersonInsureCheckBS();
/*  73 */     PersonInsureCheckBS personInsureCheckBS = new PersonInsureCheckBS();
/*  74 */     PersonnelInsuranceBS insureBs = new PersonnelInsuranceBS();
/*  75 */     PaymentWageDeclareEventJBYLBS paymentBs = new PaymentWageDeclareEventJBYLBS();
/*     */     
/*  77 */     List<PaymentWageImportDTO> batchList = new ArrayList<PaymentWageImportDTO>();
/*  78 */     List<PaymentWageImportDTO> dtoList = paymentBs.getOrgPerson(aaz001_s, aae140);
/*  79 */     JSONArray ac01List = JSONArray.fromObject(payimportData);
/*  80 */     System.out.print(String.valueOf(dtoList.size()) + "--" + ac01List.size());
/*  81 */     if (ac01List.size() != dtoList.size()) {
/*  82 */       StringBuffer sberror = new StringBuffer();
/*  83 */       List<PaymentWageImportDTO> unlist = unnecessaryPerson(ac01List, dtoList);
/*  84 */       if (unlist.size() > 0 && unlist != null) {
/*  85 */         sberror.append("涓婂勾搴曚笉瀛樺湪浜哄憳锛?);
/*  86 */         for (int m = 0; m < unlist.size(); m++)
/*  87 */           sberror.append(String.valueOf(((PaymentWageImportDTO)unlist.get(m)).getEac001()) + ","); 
/*  88 */         sberror.append("--");
/*     */       } 
/*  90 */       List<PaymentWageImportDTO> lesslist = lessPerson(ac01List, dtoList);
/*  91 */       if (lesslist.size() > 0 && lesslist != null) {
/*  92 */         sberror.append("灏戠敵鎶ヤ汉鍛橈細");
/*  93 */         for (int n = 0; n < lesslist.size(); n++)
/*  94 */           sberror.append(String.valueOf(((PaymentWageImportDTO)lesslist.get(n)).getEac001()) + ","); 
/*     */       } 
/*  96 */       throw new AppException(sberror.toString());
/*     */     } 
/*  98 */     Long sno = Long.valueOf(HBUtil.getSequence("SQ_SNO"));
/*  99 */     for (int i = 0; i < ac01List.size(); i++) {
/* 100 */       JSONObject jObj = ac01List.getJSONObject(i);
/* 101 */       boolean checked = jObj.getBoolean("check");
/* 102 */       if (checked) {
/* 103 */         StringBuffer error = new StringBuffer();
/* 104 */         PaymentWageImportDTO dto = new PaymentWageImportDTO();
/*     */         try {
/* 106 */           dto.setAac003(jObj.getString("aac003"));
/* 107 */         } catch (Exception e) {
/* 108 */           error.append("濮撳悕鏃犳硶鎵惧埌 ");
/* 109 */           dto.setCheck(Boolean.valueOf(false));
/* 110 */           dto.setError(error.toString());
/* 111 */           batchList.add(dto);
/*     */         } 
/*     */         
/*     */         try {
/* 115 */           dto.setAae135(jObj.getString("aae135"));
/* 116 */         } catch (Exception e) {
/* 117 */           error.append("韬唤璇佹棤娉曟壘鍒?");
/* 118 */           dto.setCheck(Boolean.valueOf(false));
/* 119 */           dto.setError(error.toString());
/* 120 */           batchList.add(dto);
/*     */         } 
/*     */         
/*     */         try {
/* 124 */           dto.setAic020(jObj.getString("aic020"));
/* 125 */         } catch (Exception e) {
/* 126 */           error.append("鍩烘暟鏃犳硶鎵惧埌 ");
/* 127 */           dto.setCheck(Boolean.valueOf(false));
/* 128 */           dto.setError(error.toString());
/* 129 */           batchList.add(dto);
/*     */         } 
/*     */         
/*     */         try {
/* 133 */           dto.setAac040(Double.valueOf(jObj.getDouble("aac040")));
/* 134 */         } catch (Exception e) {
/* 135 */           dto.setAac040(Double.valueOf(0.0D));
/*     */         } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 158 */         dto.setCheck(Boolean.valueOf(true));
/*     */         
/* 160 */         String aae135 = idCardManageBS.checkIdCard(dto.getAae135());
/* 161 */         if (aae135.equalsIgnoreCase("Error")) {
/* 162 */           error.append("韬唤璇佹牸寮忎笉瀵?");
/* 163 */           dto.setCheck(Boolean.valueOf(false));
/* 164 */           dto.setError(error.toString());
/* 165 */           batchList.add(dto);
/*     */         } else {
/*     */           
/* 168 */           dto.setAae135(aae135);
/*     */           
/* 170 */           String sex = String.valueOf(idCardManageBS.getSexFromIdCard(dto.getAae135()));
/* 171 */           Ac01 ac01 = (new BatchCheckBS()).findPersonBasicInfo(dto.getAae135(), dto.getAac003());
/* 172 */           Long aac001 = ac01.getAac001();
/*     */           
/* 174 */           if (aac001 == null) {
/* 175 */             error.append(String.valueOf(jObj.getString("aac003")) + "娌℃湁鐧昏锛屾棤娉曠敵鎶?);
/* 176 */             dto.setCheck(Boolean.valueOf(false));
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*     */           }
/*     */           else {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */             
/* 188 */             dto.setAac001(aac001);
/* 189 */             dto.setEac001(ac01.getEac001());
/* 190 */             Long aaz001 = Long.valueOf(jObj.getLong("aaz001"));
/* 191 */             dto.setAaz001(aaz001);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */             
/* 216 */             if (bs.checkPersonInsureState(aac001)) {
/* 217 */               error.append(String.valueOf(jObj.getString("aac003")) + "渚涘吇鐘舵€佷笉鍏佽鍙備繚,璇峰厛缁堟渚涘吇");
/* 218 */               dto.setCheck(Boolean.valueOf(false));
/*     */             } 
/* 220 */             if (!personInsureCheckBS.insureAgeCheck(aac001) && sex.equals("1")) {
/* 221 */               error.append("鍙備繚鐨勫勾榫勪笉鍦?6锛?0鍛ㄥ瞾涔嬮棿 ");
/* 222 */               dto.setCheck(Boolean.valueOf(false));
/*     */             } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */             
/* 232 */             if (personInsureCheckBS.checkPersonInsureState(aac001)) {
/* 233 */               error.append("渚涘吇鐘舵€佷笉鍏佽鍙備繚,璇峰厛缁堟渚涘吇 ");
/* 234 */               dto.setCheck(Boolean.valueOf(false));
/*     */             } 
/*     */           } 
/*     */           
/* 238 */           dto.setError(error.toString());
/* 239 */           batchList.add(dto);
/* 240 */           dto.setCheckid(i);
/* 241 */           dto.setSno(sno);
/* 242 */           dto.setId(Long.valueOf(HBUtil.getSequence("SQ_BATCHCHECKID")));
/* 243 */           BatchCheckBS.save(dto, Batchcheck.class);
/*     */         } 
/*     */       } 
/* 246 */     }  batchList = BatchCheckBS.PaymentBatchImportCheck(batchList, sno);
/* 247 */     return batchList;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void save(PaymentWageImportDTO dto) throws AppException {
/* 256 */     Long aaz002 = null;
/*     */     try {
/* 258 */       aaz002 = BusinessLogBS.initializeBusLog("A20145", "1");
/* 259 */     } catch (Exception e) {
/* 260 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!", e);
/*     */     } 
/* 262 */     PersonPublicBS personPublicBS = new PersonPublicBS();
/* 263 */     JSONArray ac01List = null;
/* 264 */     if (dto.getMode().longValue() == 2L) {
/* 265 */       ac01List = JSONArray.fromObject(dto.getPayimportData());
/*     */     } else {
/* 267 */       ac01List = JSONArray.fromObject(dto.getPayimport2Data());
/* 268 */     }  PaymentWageDeclareEventJBYLBS bs = new PaymentWageDeclareEventJBYLBS();
/* 269 */     for (int i = 0; i < ac01List.size(); i++) {
/* 270 */       JSONObject jObj = ac01List.getJSONObject(i);
/* 271 */       boolean checked = jObj.getBoolean("check");
/* 272 */       if (checked) {
/* 273 */         dto.setAaz001(Long.valueOf(jObj.getLong("aaz001")));
/* 274 */         dto.setAac001(Long.valueOf(jObj.getLong("aac001")));
/*     */         
/* 276 */         dto.setEac001(jObj.getString("eac001"));
/* 277 */         dto.setAac003(jObj.getString("aac003"));
/* 278 */         dto.setAae135(jObj.getString("aae135"));
/*     */         
/* 280 */         dto.setAic020(jObj.getString("aic020"));
/* 281 */         String aac040 = jObj.getString("aac040");
/* 282 */         if (aac040 != null && !"".equalsIgnoreCase(aac040)) {
/* 283 */           dto.setAac040(Double.valueOf(aac040));
/*     */         } else {
/* 285 */           dto.setAac040(Double.valueOf(0.0D));
/*     */         } 
/*     */         
/* 288 */         dto.setAaz002(aaz002);
/* 289 */         bs.savePaymentWageImport(dto);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void save2(PaymentWageImportDTO dto) throws Exception {
/* 298 */     Long aaz002 = null;
/*     */     try {
/* 300 */       aaz002 = BusinessLogBS.initializeBusLog("A20046", "1");
/* 301 */     } catch (Exception e) {
/* 302 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!", e);
/*     */     } 
/* 304 */     HBSession sess = HBUtil.getHBSession();
/* 305 */     JSONArray ac01List = JSONArray.fromObject(dto.getPayimportData());
/* 306 */     for (int i = 0; i < ac01List.size(); i++) {
/* 307 */       JSONObject jObj = ac01List.getJSONObject(i);
/* 308 */       AC04Fb ac04 = new AC04Fb();
/* 309 */       ac04.setFalg("0");
/* 310 */       ac04.setAaz002(aaz002);
/* 311 */       ac04.setAae036(DateFactory.nowDate("yyyy-MM-dd HH:mm:ss"));
/* 312 */       if (jObj.getBoolean("check"))
/* 313 */       { ac04.setChecked("0"); }
/* 314 */       else { ac04.setChecked("1"); }
/* 315 */        dto.setAaz001(Long.valueOf(jObj.getLong("aaz001")));
/*     */ 
/*     */ 
/*     */       
/* 319 */       dto.setEac001(jObj.getString("eac001"));
/* 320 */       dto.setAac003(jObj.getString("aac003"));
/* 321 */       dto.setAae135(jObj.getString("aae135"));
/* 322 */       dto.setAae140(dto.getAae140());
/* 323 */       String sql = "select a.aac001,a.aaz157 from ac20 a,ac01 b where a.aac001=b.aac001 and b.eac001='" + 
/* 324 */         jObj.getString("eac001") + "' and b.aae135='" + jObj.getString("aae135") + 
/* 325 */         "' and a.aae140='" + dto.getAae140() + "' and a.aac031='1' ";
/* 326 */       List<Object[]> li = sess.createSQLQuery(sql).list();
/* 327 */       if (li.size() <= 0) {
/* 328 */         throw new AppException(String.valueOf(jObj.getString("eac001")) + "--" + jObj.getString("aac003") + "--璇ヤ汉鍛樺瓨鍦ㄩ棶棰?);
/*     */       }
/* 330 */       dto.setAac001(Long.valueOf(Long.parseLong((String)((Object[])li.get(0))[0])));
/* 331 */       dto.setAaz157(Long.valueOf(Long.parseLong((String)((Object[])li.get(0))[1])));
/* 332 */       dto.setAic020(jObj.getString("aic020"));
/* 333 */       String aac040 = jObj.getString("aac040");
/* 334 */       if (aac040 != null && !"".equalsIgnoreCase(aac040)) {
/* 335 */         dto.setAac040(Double.valueOf(aac040));
/*     */       } else {
/* 337 */         dto.setAac040(Double.valueOf(0.0D));
/*     */       } 
/*     */       
/* 340 */       CopyIgnoreProperty.copy(dto, ac04);
/* 341 */       ac04.setNumid(DateFactory.getJFJSNUMID());
/* 342 */       ac04.setNumed(Long.valueOf(jObj.getLong("num")));
/*     */       
/* 344 */       YgBS bs = new YgBS();
/* 345 */       YgDTO ygdto = new YgDTO();
/* 346 */       ygdto.setAaa121("A20046");
/* 347 */       ygdto.setFunctionid("502716C424C369538821783CCBADA476");
/* 348 */       ygdto.setAac001(ac04.getAac001().toString());
/* 349 */       ygdto.setSyncStatus("I");
/* 350 */       ygdto.setSystemid("003");
/* 351 */       ygdto.setFromdata("0");
/* 352 */       ygdto.setEae024("0");
/* 353 */       bs.shenbao(ygdto);
/* 354 */       sess.save(ac04);
/* 355 */       sess.flush();
/*     */     } 
/*     */   }
/*     */   public void save3(PaymentWageImportDTO dto) throws Exception {
/* 359 */     Long aaz002 = null;
/*     */     try {
/* 361 */       aaz002 = BusinessLogBS.initializeBusLog("A20145", "1");
/* 362 */     } catch (Exception e) {
/* 363 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!", e);
/*     */     } 
/* 365 */     YgBS bsb = new YgBS();
/* 366 */     YgDTO ygdto = new YgDTO();
/* 367 */     ygdto.setAaa121("A20045");
/* 368 */     ygdto.setFunctionid("73F1DCBB10B315C3B92A21E931378314");
/* 369 */     ygdto.setSystemid("003");
/* 370 */     PersonPublicBS personPublicBS = new PersonPublicBS();
/* 371 */     JSONArray ac01List = JSONArray.fromObject(dto.getPayimport2Data());
/* 372 */     PaymentWageDeclareEventJBYLBS bs = new PaymentWageDeclareEventJBYLBS();
/* 373 */     HBSession sess = HBUtil.getHBSession();
/* 374 */     for (int i = 0; i < ac01List.size(); i++) {
/* 375 */       JSONObject jObj = ac01List.getJSONObject(i);
/* 376 */       String checked = jObj.getString("checked");
/* 377 */       if (checked.equals("0")) {
/* 378 */         List<AC04Fb> li = sess.createQuery("from AC04Fb where numid=" + jObj.getLong("numid")).list();
/* 379 */         if (li.size() > 0) {
/* 380 */           if (dto.getFlag().equals("2")) {
/* 381 */             ((AC04Fb)li.get(0)).setFalg("5");
/* 382 */             sess.update(li.get(0));
/* 383 */             ygdto.setAac001(((AC04Fb)li.get(0)).getAac001().toString());
/* 384 */             ygdto.setSyncStatus("U");
/* 385 */             ygdto.setFromdata("0");
/* 386 */             ygdto.setEae024("2");
/* 387 */             bsb.shouli(ygdto);
/* 388 */             if (i == ac01List.size() - 1)
/*     */               return; 
/*     */           } 
/* 391 */           ((AC04Fb)li.get(0)).setFalg("1");
/* 392 */           sess.update(li.get(0));
/*     */         } 
/* 394 */         dto.setAaz001(Long.valueOf(jObj.getLong("aaz001")));
/* 395 */         dto.setAac001(Long.valueOf(jObj.getLong("aac001")));
/* 396 */         dto.setAaz157(Long.valueOf(jObj.getLong("aaz157")));
/* 397 */         dto.setEac001(jObj.getString("eac001"));
/* 398 */         dto.setAac003(jObj.getString("aac003"));
/* 399 */         dto.setAae135(jObj.getString("aae135"));
/* 400 */         dto.setAae140(jObj.getString("aae140"));
/* 401 */         dto.setAic020(jObj.getString("aic020"));
/* 402 */         String aac040 = jObj.getString("aac040");
/* 403 */         if (aac040 != null && !"".equalsIgnoreCase(aac040)) {
/* 404 */           dto.setAac040(Double.valueOf(aac040));
/*     */         } else {
/* 406 */           dto.setAac040(Double.valueOf(0.0D));
/*     */         } 
/*     */         
/* 409 */         dto.setAaz002(aaz002);
/* 410 */         ygdto.setAac001(((AC04Fb)li.get(0)).getAac001().toString());
/* 411 */         ygdto.setSyncStatus("I");
/* 412 */         ygdto.setFromdata("0");
/* 413 */         ygdto.setEae024("0");
/* 414 */         bsb.shouli(ygdto);
/*     */         
/* 416 */         bs.savePaymentWageImport(dto);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<PaymentWageImportDTO> unnecessaryPerson(JSONArray ac01List, List<PaymentWageImportDTO> dtolist) throws AppException {
/* 428 */     List<PaymentWageImportDTO> unlist = new ArrayList<PaymentWageImportDTO>();
/* 429 */     for (int i = 0; i < ac01List.size(); i++) {
/* 430 */       JSONObject jObj = ac01List.getJSONObject(i);
/* 431 */       String eac001 = jObj.getString("eac001");
/* 432 */       for (int j = 0; j < dtolist.size(); j++) {
/* 433 */         if (((PaymentWageImportDTO)dtolist.get(j)).getEac001().equalsIgnoreCase(eac001)) {
/* 434 */           j = dtolist.size();
/*     */         
/*     */         }
/* 437 */         else if (j == dtolist.size() - 1) {
/* 438 */           PaymentWageImportDTO dto = new PaymentWageImportDTO();
/* 439 */           dto.setEac001(eac001);
/* 440 */           unlist.add(dto);
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/* 445 */     return unlist;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<PaymentWageImportDTO> lessPerson(JSONArray ac01List, List<PaymentWageImportDTO> dtolist) throws AppException {
/* 455 */     List<PaymentWageImportDTO> lesslist = new ArrayList<PaymentWageImportDTO>();
/* 456 */     for (int j = 0; j < dtolist.size(); j++) {
/* 457 */       for (int i = 0; i < ac01List.size(); i++) {
/* 458 */         JSONObject jObj = ac01List.getJSONObject(i);
/* 459 */         String eac001 = jObj.getString("eac001");
/* 460 */         if (((PaymentWageImportDTO)dtolist.get(j)).getEac001().equalsIgnoreCase(eac001)) {
/* 461 */           i = ac01List.size();
/*     */         
/*     */         }
/* 464 */         else if (i == ac01List.size() - 1) {
/* 465 */           PaymentWageImportDTO dto = new PaymentWageImportDTO();
/* 466 */           dto.setEac001(((PaymentWageImportDTO)dtolist.get(j)).getEac001());
/* 467 */           lesslist.add(dto);
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/* 472 */     return lesslist;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\fundcollection\paymentwageimportJBYL\PaymentWageImportJBYLVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
