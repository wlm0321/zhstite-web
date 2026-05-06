/*     */ package WEB.com.insigma.siis.local.module.fundcollection.medicareback;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.print.PrintManager;
/*     */ import com.insigma.siis.local.business.common.bs.Aa1aBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogDTO;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ import com.insigma.siis.local.business.transfer.util.CreatOne;
/*     */ import com.insigma.siis.local.common.BatchOplog;
/*     */ import com.insigma.siis.local.module.fundcollection.medicareback.MedicareBackBS;
/*     */ import com.insigma.siis.local.module.fundcollection.medicareback.MedicareBackDTO;
/*     */ import com.insigma.siis.local.module.fundcollection.medicareback.MedicareBackSaveDTO;
/*     */ import com.insigma.siis.local.module.fundcollection.medicareback.MedicareBackVS;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ final class null
/*     */   implements IEventAudit
/*     */ {
/*     */   public void eventAudit(Long aaz308, String aaz309) throws AppException {
/* 416 */     Long aaz002f = aaz002;
/* 417 */     String biaoji = Aa1aBS.getbiaoji(aaz002f, aaz308);
/* 418 */     String jsonStr = Aa1aBS.getForm(aaz002f, aaz308).getJson();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 425 */     MedicareBackSaveDTO dto = null;
/*     */     try {
/* 427 */       dto = (new CreatOne()).JSONtoBean("[" + jsonStr + "]", MedicareBackSaveDTO.class, "").get(0);
/* 428 */     } catch (Exception e1) {
/*     */       
/* 430 */       e1.printStackTrace();
/*     */     } 
/*     */ 
/*     */     
/* 434 */     if (biaoji != null && biaoji.equals("save")) {
/* 435 */       MedicareBackBS bs = new MedicareBackBS();
/* 436 */       dto.setAaz002(aaz002f);
/* 437 */       bs.save(dto);
/* 438 */       PrintManager.addBillPrint("JX01019005", "", "sno " + aaz002, true, 1);
/* 439 */       PrintManager.addBillPrint("JX01019006", "", "sno " + aaz002, true, 2);
/* 440 */       PrintManager.addBillPrint("JX01019037", "", "sno " + aaz002, true, 3);
/* 441 */       PrintManager.addBillPrint("JX01019017", "", "aaz002 " + aaz002, true, 4);
/* 442 */       PrintManager.addBillPrint("JX01019014", "", "aaz002 " + aaz002, true, 5);
/* 443 */       PrintManager.addBillPrint("JX01019016", "", "aaz002 " + aaz002 + " aae003 " + dto.getAae003().toString().substring(0, 4) + " aae004 " + dto.getAae003().toString().substring(4, 6) + " aae005 " + dto.getAae003().toString().substring(6, 8), true, 6);
/* 444 */       PrintManager.addBillPrint("JX01019013", "", "aaz002 " + aaz002, true, 7);
/* 445 */       PrintManager.addBillPrint("JX01019015", "", "aaz002 " + aaz002 + " aae003 " + dto.getAae003().toString().substring(0, 4) + " aae004 " + dto.getAae003().toString().substring(4, 6) + " aae005 " + dto.getAae003().toString().substring(6, 8), true, 8);
/* 446 */       PrintManager.addBillPrint("JX01019018", "", "aaz002 " + aaz002, true, 9);
/* 447 */     } else if (biaoji != null && biaoji.equals("savenew")) {
/* 448 */       MedicareBackBS bs = new MedicareBackBS();
/* 449 */       BusinessLogDTO logDto = new BusinessLogDTO();
/* 450 */       String error_aac003 = "";
/* 451 */       String error_aae135 = "";
/* 452 */       HBSession session = HBUtil.getHBSession();
/* 453 */       BatchOplog blog = new BatchOplog();
/* 454 */       List<MedicareBackDTO> list = dto.getAc01Lst();
/* 455 */       Long sno = Long.valueOf(0L);
/* 456 */       for (int i = 0; i < list.size(); i++) {
/* 457 */         MedicareBackDTO ac01dto = list.get(i);
/*     */         try {
/* 459 */           blog.begin();
/* 460 */           error_aac003 = ac01dto.getAac003();
/* 461 */           error_aae135 = ac01dto.getAae135();
/* 462 */           logDto.setAaa121(dto.getAaa121());
/* 463 */           if (i == 0) {
/* 464 */             dto.setAaz002(aaz002f);
/*     */           } else {
/* 466 */             Long aaz002 = null;
/* 467 */             aaz002 = BusinessLogBS.initializeBusLog(dto.getAaa121(), "1");
/* 468 */             dto.setAaz002(aaz002);
/*     */           } 
/*     */           
/* 471 */           bs.savenew(ac01dto, dto, blog);
/* 472 */           PrintManager.addBillPrint("JX01019005", "", "sno " + aaz002, true, 1);
/* 473 */           PrintManager.addBillPrint("JX01019006", "", "sno " + aaz002, true, 2);
/* 474 */           PrintManager.addBillPrint("JX01019037", "", "sno " + aaz002, true, 3);
/* 475 */           PrintManager.addBillPrint("JX01019017", "", "aaz002 " + aaz002, true, 4);
/* 476 */           PrintManager.addBillPrint("JX01019014", "", "aaz002 " + aaz002, true, 5);
/* 477 */           PrintManager.addBillPrint("JX01019016", "", "aaz002 " + aaz002 + " aae003 " + dto.getAae003().toString().substring(0, 4) + " aae004 " + dto.getAae003().toString().substring(4, 6) + " aae005 " + dto.getAae003().toString().substring(6, 8), true, 6);
/* 478 */           PrintManager.addBillPrint("JX01019013", "", "aaz002 " + aaz002, true, 7);
/* 479 */           PrintManager.addBillPrint("JX01019015", "", "aaz002 " + aaz002 + " aae003 " + dto.getAae003().toString().substring(0, 4) + " aae004 " + dto.getAae003().toString().substring(4, 6) + " aae005 " + dto.getAae003().toString().substring(6, 8), true, 8);
/* 480 */           PrintManager.addBillPrint("JX01019018", "", "aaz002 " + aaz002, true, 9);
/* 481 */           blog.end();
/* 482 */           session.flush();
/* 483 */           sno = aaz002;
/* 484 */         } catch (Exception e) {
/* 485 */           throw new AppException("韬唤璇侊細" + error_aae135 + ",濮撳悕锛? + 
/* 486 */               error_aac003 + ",閿欒淇℃伅锛? + e.toString());
/*     */         } 
/*     */       } 
/*     */     } else {
/* 490 */       throw new AppException("瀹℃牳澶辫触");
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\fundcollection\medicareback\MedicareBackVS$1.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
