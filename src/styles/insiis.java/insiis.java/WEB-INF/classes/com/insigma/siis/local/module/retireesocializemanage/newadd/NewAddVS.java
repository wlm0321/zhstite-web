/*     */ package WEB.com.insigma.siis.local.module.retireesocializemanage.newadd;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.IdCardManageBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.retireesocializemanage.bs.NewAddBS;
/*     */ import com.insigma.siis.local.module.retireesocializemanage.newadd.If01InfoDto;
/*     */ import com.insigma.siis.local.module.retireesocializemanage.newadd.If02InfoDto;
/*     */ import com.insigma.siis.local.module.retireesocializemanage.newadd.NewAddDto;
/*     */ import com.insigma.siis.local.util.SysCal;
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
/*     */ public class NewAddVS
/*     */   extends VSSupport
/*     */ {
/*     */   public List<If01InfoDto> checkPersonBatchInsureInfo(String if01Data, String eab009) throws AppException {
/*  30 */     IdCardManageBS idCardManageBS = new IdCardManageBS();
/*  31 */     JSONArray if01List = JSONArray.fromObject(if01Data);
/*  32 */     SysCal syscal = new SysCal();
/*  33 */     List<If01InfoDto> batchList = new ArrayList<If01InfoDto>();
/*  34 */     for (int i = 0; i < if01List.size(); i++) {
/*  35 */       JSONObject jObj = if01List.getJSONObject(i);
/*  36 */       boolean checked = jObj.getBoolean("check");
/*  37 */       if (checked) {
/*  38 */         NewAddBS bs = new NewAddBS();
/*  39 */         If01InfoDto dto = new If01InfoDto();
/*  40 */         dto.setAac003(jObj.getString("aac003"));
/*  41 */         dto.setAae135(jObj.getString("aae135"));
/*  42 */         if (jObj.containsKey("ifa001")) {
/*  43 */           dto.setIfa001(jObj.getString("ifa001"));
/*     */         } else {
/*  45 */           dto.setIfa001("");
/*     */         } 
/*  47 */         if (jObj.containsKey("ifa002")) {
/*  48 */           dto.setIfa002(jObj.getString("ifa002"));
/*     */         } else {
/*  50 */           dto.setIfa002("");
/*     */         } 
/*  52 */         if (jObj.containsKey("ifa003")) {
/*  53 */           dto.setIfa003(jObj.getString("ifa003"));
/*     */         } else {
/*  55 */           dto.setIfa003("");
/*     */         } 
/*  57 */         if (jObj.containsKey("aae006")) {
/*  58 */           dto.setAae006(jObj.getString("aae006"));
/*     */         } else {
/*  60 */           dto.setAae006("");
/*     */         } 
/*  62 */         if (jObj.containsKey("aae007")) {
/*  63 */           dto.setAae007(jObj.getString("aae007"));
/*     */         } else {
/*  65 */           dto.setAae007("");
/*     */         } 
/*  67 */         if (jObj.containsKey("aae005")) {
/*  68 */           dto.setAae005(jObj.getString("aae005"));
/*     */         } else {
/*  70 */           dto.setAae005("");
/*     */         } 
/*  72 */         if (jObj.containsKey("eab030")) {
/*  73 */           dto.setEab030(jObj.getString("eab030"));
/*     */         } else {
/*  75 */           dto.setEab030("");
/*     */         } 
/*  77 */         if (jObj.containsKey("ifa004")) {
/*  78 */           dto.setIfa004(jObj.getString("ifa004"));
/*     */         } else {
/*  80 */           dto.setIfa004("");
/*     */         } 
/*  82 */         if (jObj.containsKey("ifa005")) {
/*  83 */           dto.setIfa005(jObj.getString("ifa005"));
/*     */         } else {
/*  85 */           dto.setIfa005("");
/*     */         } 
/*  87 */         if (jObj.containsKey("ifa006")) {
/*  88 */           dto.setIfa006(jObj.getString("ifa006"));
/*     */         } else {
/*  90 */           dto.setIfa006("");
/*     */         } 
/*  92 */         if (jObj.containsKey("ifa007")) {
/*  93 */           dto.setIfa007(jObj.getString("ifa007"));
/*     */         } else {
/*  95 */           dto.setIfa007("");
/*     */         } 
/*  97 */         if (jObj.containsKey("ifa008")) {
/*  98 */           dto.setIfa008(jObj.getString("ifa008"));
/*     */         } else {
/* 100 */           dto.setIfa008("");
/*     */         } 
/* 102 */         if (jObj.containsKey("ifa010")) {
/* 103 */           dto.setIfa010(jObj.getString("ifa010"));
/*     */         } else {
/* 105 */           dto.setIfa010("");
/*     */         } 
/*     */         
/* 108 */         String aae135 = idCardManageBS.checkIdCard(dto.getAae135());
/* 109 */         if (aae135.equalsIgnoreCase("Error")) {
/* 110 */           dto.setCwxx("韬唤璇佹牸寮忎笉瀵癸紒");
/* 111 */           dto.setCheck(false);
/* 112 */           dto.setTemp("1");
/* 113 */           batchList.add(dto);
/*     */ 
/*     */ 
/*     */         
/*     */         }
/* 118 */         else if (!bs.checkAae135(dto.getAae135())) {
/* 119 */           dto.setCwxx("娌℃湁璇ヤ汉鍛橈紒");
/* 120 */           dto.setCheck(false);
/* 121 */           dto.setTemp("1");
/* 122 */           batchList.add(dto);
/*     */ 
/*     */ 
/*     */         
/*     */         }
/* 127 */         else if (!bs.checkAae135AndAac003(dto.getAae135(), dto.getAac003())) {
/* 128 */           dto.setCwxx("韬唤璇佸拰濮撳悕瀵逛笉涓婏紒");
/* 129 */           dto.setCheck(false);
/* 130 */           dto.setTemp("1");
/* 131 */           batchList.add(dto);
/*     */         
/*     */         }
/*     */         else {
/*     */           
/* 136 */           Long aac001 = bs.getAac001ByAae135(dto.getAae135());
/* 137 */           if (aac001 != null && !"".equals(aac001))
/* 138 */           { if (!bs.checkRetire(aac001))
/* 139 */             { dto.setCwxx("璇ヤ汉鍛樻病鏈夐€€浼戞。妗堟垨鑰呰浜哄憳宸茬粡閫€浼戠粓姝簡锛?);
/* 140 */               dto.setCheck(false);
/* 141 */               dto.setTemp("1");
/* 142 */               batchList.add(dto);
/*     */               
/*     */                }
/*     */             
/* 146 */             else if (!bs.checkAc60(aac001))
/* 147 */             { dto.setCwxx("璇ヤ汉鍛樻病鏈夐€€浼戞。妗堟垨鑰呰浜哄憳宸茬粡閫€浼戠粓姝簡锛?);
/* 148 */               dto.setCheck(false);
/* 149 */               dto.setTemp("1");
/* 150 */               batchList.add(dto); }
/*     */             else
/*     */             
/* 153 */             { dto.setAac001(aac001);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */               
/* 164 */               if (dto.getAae006() == null || "".equals(dto.getAae006()))
/* 165 */               { dto.setCwxx("甯稿勾灞呬綇鍦颁负蹇呭～椤?");
/* 166 */                 dto.setCheck(false);
/* 167 */                 dto.setTemp("1");
/* 168 */                 batchList.add(dto);
/*     */                 
/*     */                  }
/*     */               
/* 172 */               else if (dto.getAae005() == null || "".equals(dto.getAae005()))
/* 173 */               { dto.setCwxx("鑱旂郴鐢佃瘽涓哄繀濉」!");
/* 174 */                 dto.setCheck(false);
/* 175 */                 dto.setTemp("1");
/* 176 */                 batchList.add(dto);
/*     */                 
/*     */                  }
/*     */               
/* 180 */               else if (dto.getEab030() == null || "".equals(dto.getEab030()))
/* 181 */               { dto.setCwxx("浜哄憳鎵€鍦ㄦ潙绀惧尯涓哄繀濉」!");
/* 182 */                 dto.setCheck(false);
/* 183 */                 dto.setTemp("1");
/* 184 */                 batchList.add(dto);
/*     */                  }
/*     */               
/* 187 */               else if (dto.getIfa010() == null || "".equals(dto.getIfa010()))
/* 188 */               { dto.setCwxx("浜哄憳鐨勬埛绫嶅湴鍧€涓哄繀濉」!");
/* 189 */                 dto.setCheck(false);
/* 190 */                 dto.setTemp("1");
/* 191 */                 batchList.add(dto);
/*     */                 
/*     */                  }
/*     */               
/* 195 */               else if (!"".equals(dto.getIfa001()) && 
/* 196 */                 !bs.checkAa10("IFA001", dto.getIfa001()))
/* 197 */               { dto.setCwxx("璇ヤ汉鍛樼殑鏀挎不闈㈣矊鏈夎!");
/* 198 */                 dto.setCheck(false);
/* 199 */                 dto.setTemp("1");
/* 200 */                 batchList.add(dto);
/*     */                 
/*     */                  }
/*     */               
/* 204 */               else if (!"".equals(dto.getIfa002()) && 
/* 205 */                 !bs.checkAa10("IFA002", dto.getIfa002()))
/* 206 */               { dto.setCwxx("璇ヤ汉鍛樼殑鏂囧寲绋嬪害鏈夎!");
/* 207 */                 dto.setCheck(false);
/* 208 */                 dto.setTemp("1");
/* 209 */                 batchList.add(dto);
/*     */ 
/*     */                 
/*     */                  }
/*     */               
/* 214 */               else if (!"".equals(dto.getIfa003()) && 
/* 215 */                 !bs.checkAa10("IFA003", dto.getIfa003()))
/* 216 */               { dto.setCwxx("璇ヤ汉鍛樼殑鍋ュ悍鐘跺喌鏈夎!");
/* 217 */                 dto.setCheck(false);
/* 218 */                 dto.setTemp("1");
/* 219 */                 batchList.add(dto);
/*     */ 
/*     */                 
/*     */                  }
/*     */               
/* 224 */               else if (!"".equals(dto.getEab030()) && 
/* 225 */                 !bs.checkAa10_2("EAB030", dto.getEab030(), eab009))
/* 226 */               { dto.setCwxx("璇ヤ汉鍛樼殑鎵€鍦ㄦ潙绀惧尯鏈夎!");
/* 227 */                 dto.setCheck(false);
/* 228 */                 dto.setTemp("1");
/* 229 */                 batchList.add(dto);
/*     */ 
/*     */                 
/*     */                  }
/*     */               
/* 234 */               else if (!"".equals(dto.getIfa004()) && 
/* 235 */                 !bs.checkAa10("IFA004", dto.getIfa004()))
/* 236 */               { dto.setCwxx("璇ヤ汉鍛樼殑浜轰簨妗ｆ瀛樻斁鏈夎!");
/* 237 */                 dto.setCheck(false);
/* 238 */                 dto.setTemp("1");
/* 239 */                 batchList.add(dto);
/*     */                 
/*     */                  }
/*     */               
/* 243 */               else if (!"".equals(dto.getIfa007()) && 
/* 244 */                 !bs.checkAa10("IFA007", dto.getIfa007()))
/* 245 */               { dto.setCwxx("璇ヤ汉鍛樼殑閫€浼戝悗鐩墠鍙戞尌鏈夎!");
/* 246 */                 dto.setCheck(false);
/* 247 */                 dto.setTemp("1");
/* 248 */                 batchList.add(dto);
/*     */                 
/*     */                  }
/*     */               
/* 252 */               else if (!"".equals(dto.getIfa008()) && 
/* 253 */                 !bs.checkAa10("IFA008", dto.getIfa008()))
/* 254 */               { dto.setCwxx("璇ヤ汉鍛樼殑鐗规畩浜哄憳鎯呭喌鏈夎!");
/* 255 */                 dto.setCheck(false);
/* 256 */                 dto.setTemp("1");
/* 257 */                 batchList.add(dto);
/*     */                  }
/*     */               
/*     */               else
/*     */               
/*     */               { 
/* 263 */                 dto.setCheck(true);
/* 264 */                 dto.setTemp("0");
/* 265 */                 batchList.add(dto); }  }  } else { dto.setCwxx("娌℃湁璇ヤ汉鍛橈紒"); dto.setCheck(false); dto.setTemp("1"); batchList.add(dto); } 
/*     */         } 
/*     */       } 
/* 268 */     }  return batchList;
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
/*     */   public List<If02InfoDto> checkPersonBatchInsureInfo2(String if02Data) throws AppException {
/* 280 */     IdCardManageBS idCardManageBS = new IdCardManageBS();
/* 281 */     JSONArray if02List = JSONArray.fromObject(if02Data);
/* 282 */     SysCal syscal = new SysCal();
/* 283 */     List<If02InfoDto> batchList = new ArrayList<If02InfoDto>();
/* 284 */     for (int i = 0; i < if02List.size(); i++) {
/* 285 */       JSONObject jObj = if02List.getJSONObject(i);
/* 286 */       boolean checked = jObj.getBoolean("check");
/* 287 */       if (checked) {
/* 288 */         NewAddBS bs = new NewAddBS();
/* 289 */         If02InfoDto dto = new If02InfoDto();
/*     */ 
/*     */         
/* 292 */         if (jObj.containsKey("aac003")) {
/* 293 */           dto.setAac003(jObj.getString("aac003"));
/*     */         } else {
/* 295 */           dto.setCwxx("浜哄憳濮撳悕涓嶈兘涓虹┖");
/* 296 */           dto.setCheck(false);
/* 297 */           dto.setTemp("1");
/* 298 */           batchList.add(dto);
/*     */           i++;
/*     */         } 
/* 301 */         if (jObj.containsKey("aae135")) {
/* 302 */           dto.setAae135(jObj.getString("aae135"));
/*     */         } else {
/* 304 */           dto.setCwxx("浜哄憳韬唤璇佷笉鑳戒负绌?);
/* 305 */           dto.setCheck(false);
/* 306 */           dto.setTemp("1");
/* 307 */           batchList.add(dto);
/*     */           i++;
/*     */         } 
/* 310 */         if (jObj.containsKey("aac0032")) {
/* 311 */           dto.setAac0032(jObj.getString("aac0032"));
/*     */         } else {
/* 313 */           dto.setCwxx("瀹跺涵浜哄憳濮撳悕涓嶈兘涓虹┖");
/* 314 */           dto.setCheck(false);
/* 315 */           dto.setTemp("1");
/* 316 */           batchList.add(dto);
/*     */           i++;
/*     */         } 
/* 319 */         if (jObj.containsKey("aae1352")) {
/* 320 */           dto.setAae1352(jObj.getString("aae1352"));
/*     */         } else {
/* 322 */           dto.setCwxx("瀹跺涵浜哄憳韬唤璇佷笉鑳戒负绌?);
/* 323 */           dto.setCheck(false);
/* 324 */           dto.setTemp("1");
/* 325 */           batchList.add(dto);
/*     */           
/*     */           i++;
/*     */         } 
/* 329 */         if (jObj.containsKey("aaa156")) {
/* 330 */           dto.setAaa156(jObj.getString("aaa156"));
/*     */         } else {
/* 332 */           dto.setAaa156("");
/*     */         } 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 338 */         String aae135 = idCardManageBS.checkIdCard(dto.getAae135());
/* 339 */         if (aae135.equalsIgnoreCase("Error")) {
/* 340 */           dto.setCwxx("韬唤璇佹牸寮忎笉瀵癸紒");
/* 341 */           dto.setCheck(false);
/* 342 */           dto.setTemp("1");
/* 343 */           batchList.add(dto);
/*     */ 
/*     */ 
/*     */         
/*     */         }
/* 348 */         else if (!bs.checkAae135(dto.getAae135())) {
/* 349 */           dto.setCwxx("娌℃湁璇ヤ汉鍛橈紒");
/* 350 */           dto.setCheck(false);
/* 351 */           dto.setTemp("1");
/* 352 */           batchList.add(dto);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/*     */         }
/* 359 */         else if (!bs.checkAae135AndAac003(dto.getAae135(), dto.getAac003())) {
/* 360 */           dto.setCwxx("韬唤璇佸拰濮撳悕瀵逛笉涓婏紒");
/* 361 */           dto.setCheck(false);
/* 362 */           dto.setTemp("1");
/* 363 */           batchList.add(dto);
/*     */         }
/*     */         else {
/*     */           
/* 367 */           String aae1352 = idCardManageBS.checkIdCard(dto.getAae1352());
/* 368 */           if (aae1352.equalsIgnoreCase("Error"))
/* 369 */           { dto.setCwxx("瀹跺涵浜哄憳鐨勮韩浠借瘉鏍煎紡涓嶅锛?);
/* 370 */             dto.setCheck(false);
/* 371 */             dto.setTemp("1");
/* 372 */             batchList.add(dto);
/*     */ 
/*     */             
/*     */              }
/*     */           
/* 377 */           else if (!bs.checkAae135(dto.getAae1352()))
/* 378 */           { dto.setCwxx("娌℃湁璇ュ搴汉鍛橈紒");
/* 379 */             dto.setCheck(false);
/* 380 */             dto.setTemp("1");
/* 381 */             batchList.add(dto);
/*     */ 
/*     */             
/*     */              }
/*     */           
/* 386 */           else if (!bs.checkAae135AndAac003(dto.getAae1352(), dto.getAac0032()))
/* 387 */           { dto.setCwxx("瀹跺涵浜哄憳鐨勮韩浠借瘉鍜屽鍚嶅涓嶄笂锛?);
/* 388 */             dto.setCheck(false);
/* 389 */             dto.setTemp("1");
/* 390 */             batchList.add(dto);
/*     */              }
/*     */           
/*     */           else
/*     */           
/* 395 */           { Long aac001 = bs.getAac001ByAae135(dto.getAae135());
/* 396 */             if (aac001 != null && !"".equals(aac001))
/* 397 */             { if (!bs.checkRetire(aac001))
/* 398 */               { dto.setCwxx("璇ヤ汉鍛樻病鏈夐€€浼戞。妗堟垨鑰呰浜哄憳宸茬粡閫€浼戠粓姝簡锛?);
/* 399 */                 dto.setCheck(false);
/* 400 */                 dto.setTemp("1");
/* 401 */                 batchList.add(dto);
/*     */                 
/*     */                  }
/*     */               
/* 405 */               else if (!bs.checkAc60(aac001))
/* 406 */               { dto.setCwxx("璇ヤ汉鍛樻病鏈夐€€浼戞。妗堟垨鑰呰浜哄憳宸茬粡閫€浼戠粓姝簡锛?);
/* 407 */                 dto.setCheck(false);
/* 408 */                 dto.setTemp("1");
/* 409 */                 batchList.add(dto); }
/*     */               else
/*     */               
/* 412 */               { dto.setAac001(aac001);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */                 
/* 422 */                 if (!bs.checkAac001InIf01(dto.getAac001()))
/* 423 */                 { dto.setCwxx("璇ヤ汉鍛樹笉鏄ぞ浼氬寲绠＄悊浜哄憳涓嶈兘瀵煎叆浜哄憳");
/* 424 */                   dto.setCheck(false);
/* 425 */                   dto.setTemp("1");
/* 426 */                   batchList.add(dto);
/*     */                   
/*     */                    }
/*     */                 
/*     */                 else
/*     */                 
/*     */                 { 
/* 433 */                   Long aac0012 = bs.getAac001ByAae135(dto.getAae1352());
/* 434 */                   dto.setAac0012(aac0012);
/*     */ 
/*     */                   
/* 437 */                   if (dto.getAaa156() == null || "".equals(dto.getAaa156()))
/* 438 */                   { dto.setCwxx("璇ヤ汉鍛樼殑鍏崇郴涓哄繀濉」!");
/* 439 */                     dto.setCheck(false);
/* 440 */                     dto.setTemp("1");
/* 441 */                     batchList.add(dto);
/*     */                      }
/*     */                   
/* 444 */                   else if (!bs.checkAa10("AAA156", dto.getAaa156()))
/* 445 */                   { dto.setCwxx("璇ヤ汉鍛樼殑鍏崇郴鏈夎!");
/* 446 */                     dto.setCheck(false);
/* 447 */                     dto.setTemp("1");
/* 448 */                     batchList.add(dto);
/*     */                      }
/*     */                   
/*     */                   else
/*     */                   
/*     */                   { 
/* 454 */                     dto.setCheck(true);
/* 455 */                     dto.setTemp("0");
/* 456 */                     batchList.add(dto); }  }  }  } else { dto.setCwxx("娌℃湁璇ヤ汉鍛橈紒"); dto.setCheck(false); dto.setTemp("1"); batchList.add(dto); }  } 
/*     */         } 
/*     */       } 
/* 459 */     }  return batchList;
/*     */   }
/*     */ 
/*     */   
/*     */   public Long save(NewAddDto dto) throws AppException {
/* 464 */     Long aaz002 = null;
/*     */     try {
/* 466 */       aaz002 = BusinessLogBS.initializeBusLog("I30002", "1");
/* 467 */     } catch (Exception exception) {}
/*     */ 
/*     */ 
/*     */     
/* 471 */     List<If01InfoDto> lists = new ArrayList<If01InfoDto>();
/* 472 */     JSONArray jList = JSONArray.fromObject(dto.getGrid1Data());
/* 473 */     for (int i = 0; i < jList.size(); i++) {
/* 474 */       JSONObject jObj = jList.getJSONObject(i);
/* 475 */       If01InfoDto list = new If01InfoDto();
/* 476 */       boolean boo = jObj.getBoolean("check");
/* 477 */       if (boo) {
/* 478 */         String temp = jObj.getString("temp");
/* 479 */         if (temp != null && !"".equals(temp) && "0".equals(temp)) {
/* 480 */           list.setAac001(Long.valueOf(jObj.getLong("aac001")));
/* 481 */           if (jObj.containsKey("ifa001")) {
/* 482 */             list.setIfa001(jObj.getString("ifa001"));
/*     */           } else {
/* 484 */             list.setIfa001("");
/*     */           } 
/* 486 */           if (jObj.containsKey("ifa002")) {
/* 487 */             list.setIfa002(jObj.getString("ifa002"));
/*     */           } else {
/* 489 */             list.setIfa002("");
/*     */           } 
/* 491 */           if (jObj.containsKey("ifa003")) {
/* 492 */             list.setIfa003(jObj.getString("ifa003"));
/*     */           } else {
/* 494 */             list.setIfa003("");
/*     */           } 
/* 496 */           if (jObj.containsKey("aae006")) {
/* 497 */             list.setAae006(jObj.getString("aae006"));
/*     */           } else {
/* 499 */             list.setAae006("");
/*     */           } 
/* 501 */           if (jObj.containsKey("aae007")) {
/* 502 */             list.setAae007(jObj.getString("aae007"));
/*     */           } else {
/* 504 */             list.setAae007("");
/*     */           } 
/* 506 */           if (jObj.containsKey("aae005")) {
/* 507 */             list.setAae005(jObj.getString("aae005"));
/*     */           } else {
/* 509 */             list.setAae005("");
/*     */           } 
/* 511 */           if (jObj.containsKey("eab030")) {
/* 512 */             list.setEab030(jObj.getString("eab030"));
/*     */           } else {
/* 514 */             list.setEab030("");
/*     */           } 
/* 516 */           if (jObj.containsKey("ifa004")) {
/* 517 */             list.setIfa004(jObj.getString("ifa004"));
/*     */           } else {
/* 519 */             list.setIfa004("");
/*     */           } 
/* 521 */           if (jObj.containsKey("ifa005")) {
/* 522 */             list.setIfa005(jObj.getString("ifa005"));
/*     */           } else {
/* 524 */             list.setIfa005("");
/*     */           } 
/* 526 */           if (jObj.containsKey("ifa006")) {
/* 527 */             list.setIfa006(jObj.getString("ifa006"));
/*     */           } else {
/* 529 */             list.setIfa006("");
/*     */           } 
/* 531 */           if (jObj.containsKey("ifa007")) {
/* 532 */             list.setIfa007(jObj.getString("ifa007"));
/*     */           } else {
/* 534 */             list.setIfa007("");
/*     */           } 
/* 536 */           if (jObj.containsKey("ifa008")) {
/* 537 */             list.setIfa008(jObj.getString("ifa008"));
/*     */           } else {
/* 539 */             list.setIfa008("");
/*     */           } 
/* 541 */           if (jObj.containsKey("ifa010")) {
/* 542 */             list.setIfa010(jObj.getString("ifa010"));
/*     */           } else {
/* 544 */             list.setIfa010("");
/*     */           } 
/* 546 */           lists.add(list);
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/* 551 */     dto.setLists(lists);
/*     */ 
/*     */     
/* 554 */     List<If02InfoDto> list2s = new ArrayList<If02InfoDto>();
/* 555 */     JSONArray jList2 = JSONArray.fromObject(dto.getGrid2Data());
/* 556 */     for (int j = 0; j < jList2.size(); j++) {
/* 557 */       JSONObject jObj = jList2.getJSONObject(j);
/* 558 */       If02InfoDto list = new If02InfoDto();
/* 559 */       boolean boo = jObj.getBoolean("check");
/* 560 */       if (boo) {
/* 561 */         String temp = jObj.getString("temp");
/* 562 */         if (temp != null && !"".equals(temp) && "0".equals(temp)) {
/* 563 */           list.setAac001(Long.valueOf(jObj.getLong("aac001")));
/* 564 */           list.setAac0012(Long.valueOf(jObj.getLong("aac0012")));
/* 565 */           if (jObj.containsKey("aac003")) {
/* 566 */             list.setAac003(jObj.getString("aac003"));
/*     */           } else {
/* 568 */             list.setAac003("");
/*     */           } 
/* 570 */           if (jObj.containsKey("aae135")) {
/* 571 */             list.setAae135(jObj.getString("aae135"));
/*     */           } else {
/* 573 */             list.setAae135("");
/*     */           } 
/* 575 */           if (jObj.containsKey("aac0032")) {
/* 576 */             list.setAac0032(jObj.getString("aac0032"));
/*     */           } else {
/* 578 */             list.setAac0032("");
/*     */           } 
/* 580 */           if (jObj.containsKey("aae1352")) {
/* 581 */             list.setAae1352(jObj.getString("aae1352"));
/*     */           } else {
/* 583 */             list.setAae1352("");
/*     */           } 
/* 585 */           if (jObj.containsKey("aaa156")) {
/* 586 */             list.setAaa156(jObj.getString("aaa156"));
/*     */           } else {
/* 588 */             list.setAaa156("");
/*     */           } 
/* 590 */           if (jObj.containsKey("ifa011")) {
/* 591 */             list.setIfa011(jObj.getString("ifa011"));
/*     */           } else {
/* 593 */             list.setIfa011("");
/*     */           } 
/* 595 */           if (jObj.containsKey("ifa012")) {
/* 596 */             list.setIfa012(jObj.getString("ifa012"));
/*     */           } else {
/* 598 */             list.setIfa012("");
/*     */           } 
/* 600 */           if (jObj.containsKey("ifa003")) {
/* 601 */             list.setIfa003(jObj.getString("ifa003"));
/*     */           } else {
/* 603 */             list.setIfa003("");
/*     */           } 
/* 605 */           if (jObj.containsKey("aae005")) {
/* 606 */             list.setAae005(jObj.getString("aae005"));
/*     */           } else {
/* 608 */             list.setAae005("");
/*     */           } 
/* 610 */           if (jObj.containsKey("aae007")) {
/* 611 */             list.setAae007(jObj.getString("aae007"));
/*     */           } else {
/* 613 */             list.setAae007("");
/*     */           } 
/* 615 */           if (jObj.containsKey("ifa013")) {
/* 616 */             list.setIfa013(jObj.getString("ifa013"));
/*     */           } else {
/* 618 */             list.setIfa013("");
/*     */           } 
/* 620 */           list2s.add(list);
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/* 625 */     dto.setList2s(list2s);
/*     */ 
/*     */ 
/*     */     
/* 629 */     NewAddBS bs = new NewAddBS();
/* 630 */     dto.setAaz002(aaz002);
/* 631 */     bs.save(dto);
/* 632 */     AuditManager.addAudit(aaz002);
/* 633 */     return aaz002;
/*     */   }
/*     */ 
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/* 638 */     BusinessLogBS.auditBusLog(aaz002, "1", "1");
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\retireesocializemanage\newadd\NewAddVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
