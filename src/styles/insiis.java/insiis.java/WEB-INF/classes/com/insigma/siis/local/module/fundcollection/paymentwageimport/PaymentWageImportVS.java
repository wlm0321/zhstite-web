/*     */ package WEB.com.insigma.siis.local.module.fundcollection.paymentwageimport;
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
/*     */ import com.insigma.siis.local.business.fundcollect.bs.PaymentWageDeclareEventBS;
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
/*     */ public class PaymentWageImportVS
/*     */   extends VSSupport
/*     */ {
/*     */   public List<AC04Fb> selectAc04(String flag) {
/*  38 */     HBSession sess = HBUtil.getHBSession();
/*  39 */     String hql = " from AC04Fb where flag=" + flag;
/*  40 */     List<AC04Fb> li_ac04 = sess.createQuery(hql).list();
/*  41 */     return li_ac04;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean checkOrgPerson(Long aaz001, String aae140) throws AppException {
/*  49 */     return (new PaymentWageDeclareEventBS()).checkOrgPerson(aaz001, aae140);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<PaymentWageImportDTO> getOrgPerson(Long aaz001, String aae140) throws AppException {
/*  59 */     return (new PaymentWageDeclareEventBS()).getOrgPerson(aaz001, aae140);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<PaymentWageImportDTO> checkPersonBatchInsure(Long aaz001_s, String aae140, String payimportData) throws AppException {
/*  68 */     IdCardManageBS idCardManageBS = new IdCardManageBS();
/*     */     
/*  70 */     PersonInsureCheckBS bs = new PersonInsureCheckBS();
/*  71 */     PersonInsureCheckBS personInsureCheckBS = new PersonInsureCheckBS();
/*  72 */     PersonnelInsuranceBS insureBs = new PersonnelInsuranceBS();
/*  73 */     PaymentWageDeclareEventBS paymentBs = new PaymentWageDeclareEventBS();
/*     */     
/*  75 */     List<PaymentWageImportDTO> batchList = new ArrayList<PaymentWageImportDTO>();
/*  76 */     List<PaymentWageImportDTO> dtoList = paymentBs.getOrgPerson(aaz001_s, aae140);
/*  77 */     JSONArray ac01List = JSONArray.fromObject(payimportData);
/*  78 */     System.out.print(String.valueOf(dtoList.size()) + "--" + ac01List.size());
/*  79 */     if (ac01List.size() != dtoList.size()) {
/*  80 */       StringBuffer sberror = new StringBuffer();
/*  81 */       List<PaymentWageImportDTO> unlist = unnecessaryPerson(ac01List, dtoList);
/*  82 */       if (unlist.size() > 0 && unlist != null) {
/*  83 */         sberror.append("涓婂勾搴曚笉瀛樺湪浜哄憳锛?);
/*  84 */         for (int m = 0; m < unlist.size(); m++)
/*  85 */           sberror.append(String.valueOf(((PaymentWageImportDTO)unlist.get(m)).getEac001()) + ","); 
/*  86 */         sberror.append("--");
/*     */       } 
/*  88 */       List<PaymentWageImportDTO> lesslist = lessPerson(ac01List, dtoList);
/*  89 */       if (lesslist.size() > 0 && lesslist != null) {
/*  90 */         sberror.append("灏戠敵鎶ヤ汉鍛橈細");
/*  91 */         for (int n = 0; n < lesslist.size(); n++)
/*  92 */           sberror.append(String.valueOf(((PaymentWageImportDTO)lesslist.get(n)).getEac001()) + ","); 
/*     */       } 
/*  94 */       throw new AppException(sberror.toString());
/*     */     } 
/*  96 */     Long sno = Long.valueOf(HBUtil.getSequence("SQ_SNO"));
/*  97 */     for (int i = 0; i < ac01List.size(); i++) {
/*  98 */       JSONObject jObj = ac01List.getJSONObject(i);
/*  99 */       boolean checked = jObj.getBoolean("check");
/* 100 */       if (checked) {
/* 101 */         StringBuffer error = new StringBuffer();
/* 102 */         PaymentWageImportDTO dto = new PaymentWageImportDTO();
/*     */         try {
/* 104 */           dto.setAac003(jObj.getString("aac003"));
/* 105 */         } catch (Exception e) {
/* 106 */           error.append("濮撳悕鏃犳硶鎵惧埌 ");
/* 107 */           dto.setCheck(Boolean.valueOf(false));
/* 108 */           dto.setError(error.toString());
/* 109 */           batchList.add(dto);
/*     */         } 
/*     */         
/*     */         try {
/* 113 */           dto.setAae135(jObj.getString("aae135"));
/* 114 */         } catch (Exception e) {
/* 115 */           error.append("韬唤璇佹棤娉曟壘鍒?");
/* 116 */           dto.setCheck(Boolean.valueOf(false));
/* 117 */           dto.setError(error.toString());
/* 118 */           batchList.add(dto);
/*     */         } 
/*     */         
/*     */         try {
/* 122 */           dto.setAic020(jObj.getString("aic020"));
/* 123 */         } catch (Exception e) {
/* 124 */           error.append("鍩烘暟鏃犳硶鎵惧埌 ");
/* 125 */           dto.setCheck(Boolean.valueOf(false));
/* 126 */           dto.setError(error.toString());
/* 127 */           batchList.add(dto);
/*     */         } 
/*     */         
/*     */         try {
/* 131 */           dto.setAac040(Double.valueOf(jObj.getDouble("aac040")));
/* 132 */         } catch (Exception e) {
/* 133 */           dto.setAac040(Double.valueOf(0.0D));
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
/* 156 */         dto.setCheck(Boolean.valueOf(true));
/*     */         
/* 158 */         String aae135 = idCardManageBS.checkIdCard(dto.getAae135());
/* 159 */         if (aae135.equalsIgnoreCase("Error")) {
/* 160 */           error.append("韬唤璇佹牸寮忎笉瀵?");
/* 161 */           dto.setCheck(Boolean.valueOf(false));
/* 162 */           dto.setError(error.toString());
/* 163 */           batchList.add(dto);
/*     */         } else {
/*     */           
/* 166 */           dto.setAae135(aae135);
/*     */           
/* 168 */           String sex = String.valueOf(idCardManageBS.getSexFromIdCard(dto.getAae135()));
/* 169 */           Ac01 ac01 = (new BatchCheckBS()).findPersonBasicInfo(dto.getAae135(), dto.getAac003());
/* 170 */           Long aac001 = ac01.getAac001();
/*     */           
/* 172 */           if (aac001 == null) {
/* 173 */             error.append(String.valueOf(jObj.getString("aac003")) + "娌℃湁鐧昏锛屾棤娉曠敵鎶?);
/* 174 */             dto.setCheck(Boolean.valueOf(false));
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
/* 186 */             dto.setAac001(aac001);
/* 187 */             dto.setEac001(ac01.getEac001());
/* 188 */             Long aaz001 = Long.valueOf(jObj.getLong("aaz001"));
/* 189 */             dto.setAaz001(aaz001);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */             
/* 214 */             if (bs.checkPersonInsureState(aac001)) {
/* 215 */               error.append(String.valueOf(jObj.getString("aac003")) + "渚涘吇鐘舵€佷笉鍏佽鍙備繚,璇峰厛缁堟渚涘吇");
/* 216 */               dto.setCheck(Boolean.valueOf(false));
/*     */             } 
/* 218 */             if (!personInsureCheckBS.insureAgeCheck(aac001) && sex.equals("1")) {
/* 219 */               error.append("鍙備繚鐨勫勾榫勪笉鍦?6锛?0鍛ㄥ瞾涔嬮棿 ");
/* 220 */               dto.setCheck(Boolean.valueOf(false));
/*     */             } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */             
/* 230 */             if (personInsureCheckBS.checkPersonInsureState(aac001)) {
/* 231 */               error.append("渚涘吇鐘舵€佷笉鍏佽鍙備繚,璇峰厛缁堟渚涘吇 ");
/* 232 */               dto.setCheck(Boolean.valueOf(false));
/*     */             } 
/*     */           } 
/*     */           
/* 236 */           dto.setError(error.toString());
/* 237 */           batchList.add(dto);
/* 238 */           dto.setCheckid(i);
/* 239 */           dto.setSno(sno);
/* 240 */           dto.setId(Long.valueOf(HBUtil.getSequence("SQ_BATCHCHECKID")));
/* 241 */           BatchCheckBS.save(dto, Batchcheck.class);
/*     */         } 
/*     */       } 
/* 244 */     }  batchList = BatchCheckBS.PaymentBatchImportCheck(batchList, sno);
/* 245 */     return batchList;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void save(PaymentWageImportDTO dto) throws AppException {
/* 254 */     Long aaz002 = null;
/*     */     try {
/* 256 */       aaz002 = BusinessLogBS.initializeBusLog("A20045", "1");
/* 257 */     } catch (Exception e) {
/* 258 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!", e);
/*     */     } 
/* 260 */     PersonPublicBS personPublicBS = new PersonPublicBS();
/* 261 */     JSONArray ac01List = null;
/* 262 */     if (dto.getMode().longValue() == 1L) {
/* 263 */       ac01List = JSONArray.fromObject(dto.getPayimportData());
/*     */     } else {
/* 265 */       ac01List = JSONArray.fromObject(dto.getPayimport2Data());
/* 266 */     }  PaymentWageDeclareEventBS bs = new PaymentWageDeclareEventBS();
/* 267 */     for (int i = 0; i < ac01List.size(); i++) {
/* 268 */       JSONObject jObj = ac01List.getJSONObject(i);
/* 269 */       boolean checked = jObj.getBoolean("check");
/* 270 */       if (checked) {
/* 271 */         dto.setAaz001(Long.valueOf(jObj.getLong("aaz001")));
/* 272 */         dto.setAac001(Long.valueOf(jObj.getLong("aac001")));
/*     */         
/* 274 */         dto.setEac001(jObj.getString("eac001"));
/* 275 */         dto.setAac003(jObj.getString("aac003"));
/* 276 */         dto.setAae135(jObj.getString("aae135"));
/*     */         
/* 278 */         dto.setAic020(jObj.getString("aic020"));
/* 279 */         String aac040 = jObj.getString("aac040");
/* 280 */         if (aac040 != null && !"".equalsIgnoreCase(aac040)) {
/* 281 */           dto.setAac040(Double.valueOf(aac040));
/*     */         } else {
/* 283 */           dto.setAac040(Double.valueOf(0.0D));
/*     */         } 
/*     */         
/* 286 */         dto.setAaz002(aaz002);
/* 287 */         bs.savePaymentWageImport(dto);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void save2(PaymentWageImportDTO dto) throws Exception {
/* 296 */     Long aaz002 = null;
/*     */     try {
/* 298 */       aaz002 = BusinessLogBS.initializeBusLog("A20046", "1");
/* 299 */     } catch (Exception e) {
/* 300 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!", e);
/*     */     } 
/* 302 */     HBSession sess = HBUtil.getHBSession();
/* 303 */     JSONArray ac01List = JSONArray.fromObject(dto.getPayimportData());
/* 304 */     for (int i = 0; i < ac01List.size(); i++) {
/* 305 */       JSONObject jObj = ac01List.getJSONObject(i);
/* 306 */       AC04Fb ac04 = new AC04Fb();
/* 307 */       ac04.setFalg("0");
/* 308 */       ac04.setAaz002(aaz002);
/* 309 */       ac04.setAae036(DateFactory.nowDate("yyyy-MM-dd HH:mm:ss"));
/* 310 */       if (jObj.getBoolean("check"))
/* 311 */       { ac04.setChecked("0"); }
/* 312 */       else { ac04.setChecked("1"); }
/* 313 */        dto.setAaz001(Long.valueOf(jObj.getLong("aaz001")));
/*     */ 
/*     */ 
/*     */       
/* 317 */       dto.setEac001(jObj.getString("eac001"));
/* 318 */       dto.setAac003(jObj.getString("aac003"));
/* 319 */       dto.setAae135(jObj.getString("aae135"));
/* 320 */       dto.setAae140(dto.getAae140());
/* 321 */       String sql = "select a.aac001,a.aaz157 from ac20 a,ac01 b where a.aac001=b.aac001 and b.eac001='" + 
/* 322 */         jObj.getString("eac001") + "' and b.aae135='" + jObj.getString("aae135") + 
/* 323 */         "' and a.aae140='" + dto.getAae140() + "' and a.aac031='1' ";
/* 324 */       List<Object[]> li = sess.createSQLQuery(sql).list();
/* 325 */       if (li.size() <= 0) {
/* 326 */         throw new AppException(String.valueOf(jObj.getString("eac001")) + "--" + jObj.getString("aac003") + "--璇ヤ汉鍛樺瓨鍦ㄩ棶棰?);
/*     */       }
/* 328 */       dto.setAac001(Long.valueOf(Long.parseLong((String)((Object[])li.get(0))[0])));
/* 329 */       dto.setAaz157(Long.valueOf(Long.parseLong((String)((Object[])li.get(0))[1])));
/* 330 */       dto.setAic020(jObj.getString("aic020"));
/* 331 */       String aac040 = jObj.getString("aac040");
/* 332 */       if (aac040 != null && !"".equalsIgnoreCase(aac040)) {
/* 333 */         dto.setAac040(Double.valueOf(aac040));
/*     */       } else {
/* 335 */         dto.setAac040(Double.valueOf(0.0D));
/*     */       } 
/*     */       
/* 338 */       CopyIgnoreProperty.copy(dto, ac04);
/* 339 */       ac04.setNumid(DateFactory.getJFJSNUMID());
/* 340 */       ac04.setNumed(Long.valueOf(jObj.getLong("num")));
/*     */       
/* 342 */       YgBS bs = new YgBS();
/* 343 */       YgDTO ygdto = new YgDTO();
/* 344 */       ygdto.setAaa121("A20046");
/* 345 */       ygdto.setFunctionid("502716C424C369538821783CCBADA476");
/* 346 */       ygdto.setAac001(ac04.getAac001().toString());
/* 347 */       ygdto.setSyncStatus("I");
/* 348 */       ygdto.setSystemid("003");
/* 349 */       ygdto.setFromdata("0");
/* 350 */       ygdto.setEae024("0");
/* 351 */       bs.shenbao(ygdto);
/* 352 */       sess.save(ac04);
/* 353 */       sess.flush();
/*     */     } 
/*     */   }
/*     */   public void save3(PaymentWageImportDTO dto) throws Exception {
/* 357 */     Long aaz002 = null;
/*     */     try {
/* 359 */       aaz002 = BusinessLogBS.initializeBusLog("A20045", "1");
/* 360 */     } catch (Exception e) {
/* 361 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!", e);
/*     */     } 
/* 363 */     YgBS bsb = new YgBS();
/* 364 */     YgDTO ygdto = new YgDTO();
/* 365 */     ygdto.setAaa121("A20045");
/* 366 */     ygdto.setFunctionid("73F1DCBB10B315C3B92A21E931378314");
/* 367 */     ygdto.setSystemid("003");
/* 368 */     PersonPublicBS personPublicBS = new PersonPublicBS();
/* 369 */     JSONArray ac01List = JSONArray.fromObject(dto.getPayimport2Data());
/* 370 */     PaymentWageDeclareEventBS bs = new PaymentWageDeclareEventBS();
/* 371 */     HBSession sess = HBUtil.getHBSession();
/* 372 */     for (int i = 0; i < ac01List.size(); i++) {
/* 373 */       JSONObject jObj = ac01List.getJSONObject(i);
/* 374 */       String checked = jObj.getString("checked");
/* 375 */       if (checked.equals("0")) {
/* 376 */         List<AC04Fb> li = sess.createQuery("from AC04Fb where numid=" + jObj.getLong("numid")).list();
/* 377 */         if (li.size() > 0) {
/* 378 */           if (dto.getFlag().equals("2")) {
/* 379 */             ((AC04Fb)li.get(0)).setFalg("5");
/* 380 */             sess.update(li.get(0));
/* 381 */             ygdto.setAac001(((AC04Fb)li.get(0)).getAac001().toString());
/* 382 */             ygdto.setSyncStatus("U");
/* 383 */             ygdto.setFromdata("0");
/* 384 */             ygdto.setEae024("2");
/* 385 */             bsb.shouli(ygdto);
/* 386 */             if (i == ac01List.size() - 1)
/*     */               return; 
/*     */           } 
/* 389 */           ((AC04Fb)li.get(0)).setFalg("1");
/* 390 */           sess.update(li.get(0));
/*     */         } 
/* 392 */         dto.setAaz001(Long.valueOf(jObj.getLong("aaz001")));
/* 393 */         dto.setAac001(Long.valueOf(jObj.getLong("aac001")));
/* 394 */         dto.setAaz157(Long.valueOf(jObj.getLong("aaz157")));
/* 395 */         dto.setEac001(jObj.getString("eac001"));
/* 396 */         dto.setAac003(jObj.getString("aac003"));
/* 397 */         dto.setAae135(jObj.getString("aae135"));
/* 398 */         dto.setAae140(jObj.getString("aae140"));
/* 399 */         dto.setAic020(jObj.getString("aic020"));
/* 400 */         String aac040 = jObj.getString("aac040");
/* 401 */         if (aac040 != null && !"".equalsIgnoreCase(aac040)) {
/* 402 */           dto.setAac040(Double.valueOf(aac040));
/*     */         } else {
/* 404 */           dto.setAac040(Double.valueOf(0.0D));
/*     */         } 
/*     */         
/* 407 */         dto.setAaz002(aaz002);
/* 408 */         ygdto.setAac001(((AC04Fb)li.get(0)).getAac001().toString());
/* 409 */         ygdto.setSyncStatus("I");
/* 410 */         ygdto.setFromdata("0");
/* 411 */         ygdto.setEae024("0");
/* 412 */         bsb.shouli(ygdto);
/*     */         
/* 414 */         bs.savePaymentWageImport(dto);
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
/* 426 */     List<PaymentWageImportDTO> unlist = new ArrayList<PaymentWageImportDTO>();
/* 427 */     for (int i = 0; i < ac01List.size(); i++) {
/* 428 */       JSONObject jObj = ac01List.getJSONObject(i);
/* 429 */       String eac001 = jObj.getString("eac001");
/* 430 */       for (int j = 0; j < dtolist.size(); j++) {
/* 431 */         if (((PaymentWageImportDTO)dtolist.get(j)).getEac001().equalsIgnoreCase(eac001)) {
/* 432 */           j = dtolist.size();
/*     */         
/*     */         }
/* 435 */         else if (j == dtolist.size() - 1) {
/* 436 */           PaymentWageImportDTO dto = new PaymentWageImportDTO();
/* 437 */           dto.setEac001(eac001);
/* 438 */           unlist.add(dto);
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/* 443 */     return unlist;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<PaymentWageImportDTO> lessPerson(JSONArray ac01List, List<PaymentWageImportDTO> dtolist) throws AppException {
/* 453 */     List<PaymentWageImportDTO> lesslist = new ArrayList<PaymentWageImportDTO>();
/* 454 */     for (int j = 0; j < dtolist.size(); j++) {
/* 455 */       for (int i = 0; i < ac01List.size(); i++) {
/* 456 */         JSONObject jObj = ac01List.getJSONObject(i);
/* 457 */         String eac001 = jObj.getString("eac001");
/* 458 */         if (((PaymentWageImportDTO)dtolist.get(j)).getEac001().equalsIgnoreCase(eac001)) {
/* 459 */           i = ac01List.size();
/*     */         
/*     */         }
/* 462 */         else if (i == ac01List.size() - 1) {
/* 463 */           PaymentWageImportDTO dto = new PaymentWageImportDTO();
/* 464 */           dto.setEac001(((PaymentWageImportDTO)dtolist.get(j)).getEac001());
/* 465 */           lesslist.add(dto);
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/* 470 */     return lesslist;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\fundcollection\paymentwageimport\PaymentWageImportVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
