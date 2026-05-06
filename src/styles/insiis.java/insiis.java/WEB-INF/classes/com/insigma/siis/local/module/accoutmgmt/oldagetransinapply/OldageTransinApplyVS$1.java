/*     */ package WEB.com.insigma.siis.local.module.accoutmgmt.oldagetransinapply;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.accountmanage.bs.OldageTransinApplyEventBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.entity.Ic03;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ import com.insigma.siis.local.business.ygzwutil.bs.YgBS;
/*     */ import com.insigma.siis.local.business.ygzwutil.bs.YgDTO;
/*     */ import com.insigma.siis.local.module.accoutmgmt.oldagetransinapply.OldageTransinApplyVS;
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
/*     */ final class null
/*     */   implements IEventAudit
/*     */ {
/*     */   public void eventAudit(Long aaz308, String aaz309) throws AppException {
/* 270 */     if (aaz309.equalsIgnoreCase("AC28")) {
/* 271 */       OldageTransinApplyEventBS bs = new OldageTransinApplyEventBS(aaz308);
/*     */       try {
/* 273 */         bs.load(aaz308);
/* 274 */       } catch (Exception e) {
/* 275 */         throw new AppException("鑾峰彇浜嬩欢鏄庣粏鍑洪敊", e);
/*     */       } 
/*     */       
/*     */       try {
/* 279 */         bs.audit();
/*     */         
/* 281 */         HBSession sess = HBUtil.getHBSession();
/* 282 */         Query query = sess.createQuery("from Ic03 i where i.aaz308=:aaz308");
/* 283 */         query.setLong("aaz308", aaz308.longValue());
/* 284 */         List<Ic03> ic03Lst = query.list();
/* 285 */         if (ic03Lst.size() == 0) {
/* 286 */           throw new AppException("鑾峰彇浜嬩欢鏄庣粏鍑洪敊");
/*     */         }
/*     */ 
/*     */         
/* 290 */         YgDTO dto1 = new YgDTO();
/* 291 */         dto1.setAaa121("A2703");
/* 292 */         dto1.setAac001(((Ic03)ic03Lst.get(0)).getAac001().toString());
/* 293 */         dto1.setFunctionid("A2703");
/* 294 */         dto1.setSyncStatus("I");
/* 295 */         dto1.setSystemid("003");
/* 296 */         dto1.setFromdata("0");
/* 297 */         dto1.setEae024("0");
/* 298 */         YgBS ygbs = new YgBS();
/*     */         try {
/* 300 */           ygbs.banli(dto1);
/* 301 */         } catch (Exception e) {
/*     */           
/* 303 */           e.printStackTrace();
/*     */         } 
/*     */ 
/*     */         
/* 307 */         Thread.sleep(2000L);
/*     */ 
/*     */         
/* 310 */         YgDTO dto = new YgDTO();
/* 311 */         dto.setAaa121("A2704");
/* 312 */         dto.setAac001(((Ic03)ic03Lst.get(0)).getAac001().toString());
/* 313 */         dto.setFunctionid("A2704");
/* 314 */         dto.setSyncStatus("I");
/* 315 */         dto.setSystemid("003");
/* 316 */         dto.setFromdata("0");
/* 317 */         dto.setEae024("0");
/* 318 */         YgBS yg = new YgBS();
/*     */         try {
/* 320 */           yg.banjie(dto);
/* 321 */         } catch (Exception e) {
/*     */           
/* 323 */           e.printStackTrace();
/*     */         } 
/*     */ 
/*     */         
/* 327 */         Thread.sleep(2000L);
/*     */ 
/*     */         
/* 330 */         YgDTO dto2 = new YgDTO();
/* 331 */         dto2.setAaa121("A2705");
/* 332 */         dto2.setAac001(((Ic03)ic03Lst.get(0)).getAac001().toString());
/* 333 */         dto2.setFunctionid("A2705");
/* 334 */         dto2.setSyncStatus("I");
/* 335 */         dto2.setSystemid("003");
/* 336 */         dto2.setFromdata("0");
/* 337 */         dto2.setEae024("0");
/* 338 */         YgBS yg2 = new YgBS();
/*     */         try {
/* 340 */           yg2.songda(dto2);
/* 341 */         } catch (Exception e) {
/*     */           
/* 343 */           e.printStackTrace();
/*     */         }
/*     */       
/*     */       }
/* 347 */       catch (Exception e) {
/* 348 */         throw new AppException("淇濆瓨浜嬩欢鍑洪敊", e);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\accoutmgmt\oldagetransinapply\OldageTransinApplyVS$1.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
