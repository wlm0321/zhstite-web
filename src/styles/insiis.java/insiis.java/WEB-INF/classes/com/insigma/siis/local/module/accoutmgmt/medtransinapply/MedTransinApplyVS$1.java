/*     */ package WEB.com.insigma.siis.local.module.accoutmgmt.medtransinapply;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.accountmanage.bs.MedTransinApplyEventBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.entity.Kc05;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ import com.insigma.siis.local.business.ygzwutil.bs.YgBS;
/*     */ import com.insigma.siis.local.business.ygzwutil.bs.YgDTO;
/*     */ import com.insigma.siis.local.module.accoutmgmt.medtransinapply.MedTransinApplyVS;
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
/*     */ final class null
/*     */   implements IEventAudit
/*     */ {
/*     */   public void eventAudit(Long aaz308, String aaz309) throws AppException {
/* 283 */     if (aaz309.equalsIgnoreCase("AC28")) {
/* 284 */       MedTransinApplyEventBS bs = new MedTransinApplyEventBS();
/*     */       try {
/* 286 */         bs.load(aaz308);
/* 287 */       } catch (Exception e) {
/* 288 */         throw new AppException("鑾峰彇浜嬩欢鏄庣粏鍑洪敊", e);
/*     */       } 
/*     */       try {
/* 291 */         bs.audit();
/*     */         
/* 293 */         HBSession sess = HBUtil.getHBSession();
/* 294 */         Query query = sess.createQuery("from Kc05 a where a.aaz308=:aaz308");
/* 295 */         query.setLong("aaz308", aaz308.longValue());
/* 296 */         List<Kc05> kc05Lst = query.list();
/* 297 */         if (kc05Lst.size() == 0) {
/* 298 */           throw new AppException("鑾峰彇浜嬩欢鏄庣粏鍑洪敊");
/*     */         }
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 304 */         YgDTO dto1 = new YgDTO();
/* 305 */         dto1.setAaa121("A2903");
/* 306 */         dto1.setAac001(((Kc05)kc05Lst.get(0)).getAac001().toString());
/* 307 */         dto1.setFunctionid("A2903");
/* 308 */         dto1.setSyncStatus("I");
/* 309 */         dto1.setSystemid("003");
/* 310 */         dto1.setFromdata("0");
/* 311 */         dto1.setEae024("0");
/* 312 */         YgBS ygbs = new YgBS();
/*     */         try {
/* 314 */           ygbs.banli(dto1);
/* 315 */         } catch (Exception e) {
/*     */           
/* 317 */           e.printStackTrace();
/*     */         } 
/*     */ 
/*     */         
/* 321 */         Thread.sleep(2000L);
/*     */ 
/*     */         
/* 324 */         YgDTO dto = new YgDTO();
/* 325 */         dto.setAaa121("A2904");
/* 326 */         dto.setAac001(((Kc05)kc05Lst.get(0)).getAac001().toString());
/* 327 */         dto.setFunctionid("A2904");
/* 328 */         dto.setSyncStatus("I");
/* 329 */         dto.setSystemid("003");
/* 330 */         dto.setFromdata("0");
/* 331 */         dto.setEae024("0");
/* 332 */         YgBS yg = new YgBS();
/*     */         try {
/* 334 */           yg.banjie(dto);
/* 335 */         } catch (Exception e) {
/*     */           
/* 337 */           e.printStackTrace();
/*     */         } 
/*     */ 
/*     */         
/* 341 */         Thread.sleep(2000L);
/*     */ 
/*     */         
/* 344 */         YgDTO dto2 = new YgDTO();
/* 345 */         dto2.setAaa121("A2905");
/* 346 */         dto2.setAac001(((Kc05)kc05Lst.get(0)).getAac001().toString());
/* 347 */         dto2.setFunctionid("A2905");
/* 348 */         dto2.setSyncStatus("I");
/* 349 */         dto2.setSystemid("003");
/* 350 */         dto2.setFromdata("0");
/* 351 */         dto2.setEae024("0");
/* 352 */         YgBS yg2 = new YgBS();
/*     */         try {
/* 354 */           yg2.songda(dto2);
/* 355 */         } catch (Exception e) {
/*     */           
/* 357 */           e.printStackTrace();
/*     */         }
/*     */       
/* 360 */       } catch (Exception e) {
/* 361 */         throw new AppException("淇濆瓨浜嬩欢鍑洪敊", e);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\accoutmgmt\medtransinapply\MedTransinApplyVS$1.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
