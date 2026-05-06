/*     */ package WEB.com.insigma.siis.local.module.fundcollection.medicareback;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.sys.print.PrintManager;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.IdCardManageBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ShuXingAlterBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.UnitsPublicBS;
/*     */ import com.insigma.siis.local.business.common.bs.Aa1aBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogDTO;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.PersonnelCollectBS;
/*     */ import com.insigma.siis.local.common.BatchOplog;
/*     */ import com.insigma.siis.local.module.fundcollection.medicareback.MedicareBackBS;
/*     */ import com.insigma.siis.local.module.fundcollection.medicareback.MedicareBackDTO;
/*     */ import com.insigma.siis.local.module.fundcollection.medicareback.MedicareBackSaveDTO;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class MedicareBackVS
/*     */   extends VSSupport
/*     */ {
/*     */   public Double getEaa023() throws AppException {
/*  56 */     UnitsPublicBS payBs = new UnitsPublicBS();
/*  57 */     Double eaa023 = payBs.findEaa023();
/*  58 */     return eaa023;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<MedicareBackDTO> checkPersonBatchInsureInfo(String ac01Data, String aaa121, Double aaa122, Double aaa123, Double aic020, Double eaa125) throws AppException {
/*  68 */     IdCardManageBS idCardManageBS = new IdCardManageBS();
/*  69 */     PersonPublicBS personPublicBS = new PersonPublicBS();
/*  70 */     ShuXingAlterBS bs = new ShuXingAlterBS();
/*  71 */     HBSession sess = HBUtil.getHBSession();
/*  72 */     PersonnelCollectBS pcbs = new PersonnelCollectBS();
/*  73 */     List<MedicareBackDTO> batchList = new ArrayList<MedicareBackDTO>();
/*  74 */     JSONArray ac01List = JSONArray.fromObject(ac01Data);
/*  75 */     Long sno = Long.valueOf(HBUtil.getSequence("SQ_SNO"));
/*  76 */     for (int i = 0; i < ac01List.size(); i++) {
/*  77 */       MedicareBackDTO dto; JSONObject jObj = ac01List.getJSONObject(i);
/*  78 */       boolean checked = jObj.getBoolean("check");
/*  79 */       if (checked)
/*  80 */       { Long aac001 = null;
/*  81 */         Long aac006 = null;
/*  82 */         String aac004 = null;
/*  83 */         dto = new MedicareBackDTO();
/*  84 */         StringBuffer error = new StringBuffer();
/*  85 */         if (jObj.containsKey("aac003")) {
/*  86 */           dto.setAac003(jObj.getString("aac003"));
/*     */         } else {
/*  88 */           error.append("濮撳悕涓嶈兘涓虹┖ ");
/*  89 */           dto.setCheck(false);
/*  90 */           dto.setError(error.toString());
/*  91 */           batchList.add(dto);
/*     */           continue;
/*     */         } 
/*  94 */         if (jObj.containsKey("aae135")) {
/*  95 */           dto.setAae135(jObj.getString("aae135"));
/*     */         } else {
/*  97 */           error.append("濮撳悕涓嶈兘涓虹┖ ");
/*  98 */           dto.setCheck(false);
/*  99 */           dto.setError(error.toString());
/* 100 */           batchList.add(dto);
/*     */           continue;
/*     */         } 
/* 103 */         if (jObj.containsKey("aic004")) {
/* 104 */           dto.setAic004(Long.valueOf(jObj.getLong("aic004")));
/*     */         } else {
/* 106 */           error.append("涓柇鏈堟暟涓嶈兘涓虹┖ ");
/* 107 */           dto.setCheck(false);
/* 108 */           dto.setError(error.toString());
/* 109 */           batchList.add(dto);
/*     */           continue;
/*     */         } 
/* 112 */         dto.setCheck(true);
/*     */         
/* 114 */         if (jObj.containsKey("aae002")) {
/* 115 */           dto.setAae002(Long.valueOf(jObj.getLong("aae002")));
/*     */         } else {
/* 117 */           error.append("绉讳氦鏈堟暟涓嶈兘涓虹┖ ");
/* 118 */           dto.setCheck(false);
/* 119 */           dto.setError(error.toString());
/* 120 */           batchList.add(dto);
/*     */           continue;
/*     */         } 
/* 123 */         dto.setCheck(true);
/*     */ 
/*     */         
/* 126 */         if (dto.getAae135().length() < 13)
/* 127 */         { dto.setAae135(dto.getAae135()); }
/*     */         else
/* 129 */         { String aae135 = idCardManageBS.checkIdCard(dto.getAae135());
/* 130 */           if (aae135.equalsIgnoreCase("Error"))
/* 131 */           { error.append("韬唤璇佹牸寮忎笉瀵?");
/* 132 */             dto.setCheck(false);
/* 133 */             dto.setError(error.toString());
/* 134 */             batchList.add(dto); }
/*     */           else
/*     */           
/* 137 */           { dto.setAae135(aae135);
/*     */ 
/*     */ 
/*     */ 
/*     */             
/* 142 */             List<Ac01> ac01Lst = personPublicBS.findcheckPersonInfoByIdCard(dto.getAae135()); }  continue; }  } else { continue; }  List list = personPublicBS.findcheckPersonInfoByIdCard(dto.getAae135());
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 267 */     return batchList;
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
/*     */   public Long save_1(MedicareBackSaveDTO dto) throws AppException {
/* 289 */     MedicareBackBS bs = new MedicareBackBS();
/* 290 */     BusinessLogDTO logDto = new BusinessLogDTO();
/* 291 */     logDto.setAaa121(dto.getAaa121());
/* 292 */     logDto.setAaa121(dto.getAaa121());
/* 293 */     Long aaz002 = null;
/*     */     try {
/* 295 */       aaz002 = BusinessLogBS.initializeBusLog(dto.getAaa121(), "1");
/* 296 */     } catch (Exception e) {
/* 297 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!", e);
/*     */     } 
/* 299 */     dto.setAaz002(aaz002);
/* 300 */     bs.save(dto);
/*     */     
/* 302 */     AuditManager.addAudit(aaz002);
/* 303 */     PrintManager.addBillPrint("JX01019005", "", "sno " + aaz002, true, 1);
/* 304 */     PrintManager.addBillPrint("JX01019006", "", "sno " + aaz002, true, 2);
/*     */ 
/*     */     
/* 307 */     PrintManager.addBillPrint("JX01019037", "", "sno " + aaz002, true, 3);
/*     */     
/* 309 */     PrintManager.addBillPrint("JX01019017", "", "aaz002 " + aaz002, true, 4);
/*     */     
/* 311 */     PrintManager.addBillPrint("JX01019014", "", "aaz002 " + aaz002, true, 5);
/* 312 */     PrintManager.addBillPrint("JX01019016", "", "aaz002 " + aaz002 + " aae003 " + dto.getAae003().toString().substring(0, 4) + " aae004 " + dto.getAae003().toString().substring(4, 6) + " aae005 " + dto.getAae003().toString().substring(6, 8), true, 6);
/*     */ 
/*     */     
/* 315 */     PrintManager.addBillPrint("JX01019013", "", "aaz002 " + aaz002, true, 7);
/* 316 */     PrintManager.addBillPrint("JX01019015", "", "aaz002 " + aaz002 + " aae003 " + dto.getAae003().toString().substring(0, 4) + " aae004 " + dto.getAae003().toString().substring(4, 6) + " aae005 " + dto.getAae003().toString().substring(6, 8), true, 8);
/*     */     
/* 318 */     PrintManager.addBillPrint("JX01019018", "", "aaz002 " + aaz002, true, 9);
/*     */ 
/*     */     
/* 321 */     return aaz002;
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
/*     */   public Object savenew_1(MedicareBackSaveDTO dto) throws AppException {
/* 344 */     MedicareBackBS bs = new MedicareBackBS();
/* 345 */     BusinessLogDTO logDto = new BusinessLogDTO();
/* 346 */     String error_aac003 = "";
/* 347 */     String error_aae135 = "";
/* 348 */     HBSession session = HBUtil.getHBSession();
/* 349 */     BatchOplog blog = new BatchOplog();
/* 350 */     List<MedicareBackDTO> list = dto.getAc01Lst();
/* 351 */     Long sno = Long.valueOf(0L);
/* 352 */     for (int i = 0; i < list.size(); i++) {
/* 353 */       MedicareBackDTO ac01dto = list.get(i);
/*     */       try {
/* 355 */         blog.begin();
/* 356 */         error_aac003 = ac01dto.getAac003();
/* 357 */         error_aae135 = ac01dto.getAae135();
/* 358 */         logDto.setAaa121(dto.getAaa121());
/* 359 */         Long aaz002 = null;
/*     */         try {
/* 361 */           aaz002 = BusinessLogBS.initializeBusLog(dto.getAaa121(), "1");
/* 362 */         } catch (Exception e) {
/* 363 */           throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!", e);
/*     */         } 
/* 365 */         dto.setAaz002(aaz002);
/* 366 */         bs.savenew(ac01dto, dto, blog);
/*     */         
/* 368 */         AuditManager.addAudit(aaz002);
/* 369 */         PrintManager.addBillPrint("JX01019005", "", "sno " + aaz002, true, 1);
/* 370 */         PrintManager.addBillPrint("JX01019006", "", "sno " + aaz002, true, 2);
/*     */         
/* 372 */         PrintManager.addBillPrint("JX01019037", "", "sno " + aaz002, true, 3);
/*     */         
/* 374 */         PrintManager.addBillPrint("JX01019017", "", "aaz002 " + aaz002, true, 4);
/*     */         
/* 376 */         PrintManager.addBillPrint("JX01019014", "", "aaz002 " + aaz002, true, 5);
/* 377 */         PrintManager.addBillPrint("JX01019016", "", "aaz002 " + aaz002 + " aae003 " + dto.getAae003().toString().substring(0, 4) + " aae004 " + dto.getAae003().toString().substring(4, 6) + " aae005 " + dto.getAae003().toString().substring(6, 8), true, 6);
/*     */ 
/*     */         
/* 380 */         PrintManager.addBillPrint("JX01019013", "", "aaz002 " + aaz002, true, 7);
/* 381 */         PrintManager.addBillPrint("JX01019015", "", "aaz002 " + aaz002 + " aae003 " + dto.getAae003().toString().substring(0, 4) + " aae004 " + dto.getAae003().toString().substring(4, 6) + " aae005 " + dto.getAae003().toString().substring(6, 8), true, 8);
/*     */         
/* 383 */         PrintManager.addBillPrint("JX01019018", "", "aaz002 " + aaz002, true, 9);
/* 384 */         blog.end();
/* 385 */         session.flush();
/* 386 */         sno = aaz002;
/* 387 */       } catch (Exception e) {
/* 388 */         throw new AppException("韬唤璇侊細" + error_aae135 + ",濮撳悕锛? + 
/* 389 */             error_aac003 + ",閿欒淇℃伅锛? + e.toString());
/*     */       } 
/*     */     } 
/*     */     
/* 393 */     return sno;
/*     */   }
/*     */   
/*     */   public Long save(MedicareBackSaveDTO dto) throws AppException {
/* 397 */     BusinessLogDTO logDto = new BusinessLogDTO();
/* 398 */     logDto.setAaa121(dto.getAaa121());
/* 399 */     logDto.setAaa121(dto.getAaa121());
/* 400 */     Long aaz002 = BusinessLogBS.initializeBusLog(dto.getAaa121(), "1");
/* 401 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "Aala");
/* 402 */     Aa1aBS.save6Obj(dto, aaz002, aaz308, "save");
/* 403 */     AuditManager.addAudit(aaz002);
/* 404 */     return aaz002;
/*     */   }
/*     */   public Long savenew(MedicareBackSaveDTO dto) throws AppException {
/* 407 */     Long aaz002 = BusinessLogBS.initializeBusLog(dto.getAaa121(), "1");
/* 408 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "Aala");
/* 409 */     Aa1aBS.save6Obj(dto, aaz002, aaz308, "savenew");
/* 410 */     AuditManager.addAudit(aaz002);
/* 411 */     return aaz002;
/*     */   }
/*     */   public void audit(Long aaz002) throws AppException {
/* 414 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this, aaz002));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     try {
/* 496 */       BusinessLogBS.auditBusLog(aaz002, "1", "1");
/* 497 */     } catch (Exception e) {
/* 498 */       throw new AppException("瀹℃牳浜嬩欢鍑洪敊", e);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\fundcollection\medicareback\MedicareBackVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
