/*     */ package WEB.com.insigma.siis.local.module.accoutmgmt.oldagetransoutapply;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.accountmanage.bs.OldageTransoutApplyEventBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.entity.Ic03;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ import com.insigma.siis.local.business.ygzwutil.bs.YgBS;
/*     */ import com.insigma.siis.local.business.ygzwutil.bs.YgDTO;
/*     */ import com.insigma.siis.local.module.accoutmgmt.oldagetransoutapply.OldageTransoutApplyVS;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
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
/* 410 */     if (aaz309.equalsIgnoreCase("AC27")) {
/* 411 */       OldageTransoutApplyEventBS bs = new OldageTransoutApplyEventBS();
/*     */       try {
/* 413 */         bs.load(aaz308);
/* 414 */       } catch (Exception e) {
/* 415 */         throw new AppException("鑾峰彇浜嬩欢鏄庣粏鍑洪敊", e);
/*     */       } 
/*     */       try {
/* 418 */         bs.audit();
/*     */         
/* 420 */         HBSession sess = HBUtil.getHBSession();
/* 421 */         Query query = sess.createQuery("from Ic03 i where i.aaz308=:aaz308");
/* 422 */         query.setLong("aaz308", aaz308.longValue());
/* 423 */         List<Ic03> ic03Lst = query.list();
/* 424 */         if (ic03Lst.size() == 0) {
/* 425 */           throw new AppException("鑾峰彇浜嬩欢鏄庣粏鍑洪敊");
/*     */         }
/*     */ 
/*     */         
/* 429 */         YgDTO dto1 = new YgDTO();
/* 430 */         dto1.setAaa121("A2603");
/* 431 */         dto1.setAac001(((Ic03)ic03Lst.get(0)).getAac001().toString());
/* 432 */         dto1.setFunctionid("A2603");
/* 433 */         dto1.setSyncStatus("I");
/* 434 */         dto1.setSystemid("003");
/* 435 */         dto1.setFromdata("0");
/* 436 */         dto1.setEae024("0");
/* 437 */         YgBS ygbs = new YgBS();
/*     */         try {
/* 439 */           ygbs.banli(dto1);
/* 440 */         } catch (Exception e) {
/*     */           
/* 442 */           e.printStackTrace();
/*     */         } 
/*     */         
/* 445 */         Thread.sleep(2000L);
/*     */ 
/*     */         
/* 448 */         YgDTO dto2 = new YgDTO();
/* 449 */         dto2.setAaa121("A2604");
/* 450 */         dto2.setAac001(((Ic03)ic03Lst.get(0)).getAac001().toString());
/* 451 */         dto2.setFunctionid("A2604");
/* 452 */         dto2.setSyncStatus("I");
/* 453 */         dto2.setSystemid("003");
/* 454 */         dto2.setFromdata("0");
/* 455 */         dto2.setEae024("0");
/* 456 */         YgBS ygbs2 = new YgBS();
/*     */         try {
/* 458 */           ygbs2.banjie(dto2);
/* 459 */         } catch (Exception e) {
/*     */           
/* 461 */           e.printStackTrace();
/*     */         } 
/*     */         
/* 464 */         Thread.sleep(2000L);
/*     */ 
/*     */         
/* 467 */         YgDTO dto3 = new YgDTO();
/* 468 */         dto3.setAaa121("A2605");
/* 469 */         dto3.setAac001(((Ic03)ic03Lst.get(0)).getAac001().toString());
/* 470 */         dto3.setFunctionid("A2605");
/* 471 */         dto3.setSyncStatus("I");
/* 472 */         dto3.setSystemid("003");
/* 473 */         dto3.setFromdata("0");
/* 474 */         dto3.setEae024("0");
/* 475 */         YgBS ygbs3 = new YgBS();
/*     */         try {
/* 477 */           ygbs3.songda(dto3);
/* 478 */         } catch (Exception e) {
/*     */           
/* 480 */           e.printStackTrace();
/*     */         }
/*     */       
/* 483 */       } catch (Exception e) {
/* 484 */         throw new AppException("淇濆瓨浜嬩欢鍑洪敊", e);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\accoutmgmt\oldagetransoutapply\OldageTransoutApplyVS$1.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
