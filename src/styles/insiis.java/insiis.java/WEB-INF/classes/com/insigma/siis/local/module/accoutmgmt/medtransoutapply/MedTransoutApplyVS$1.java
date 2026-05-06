/*     */ package WEB.com.insigma.siis.local.module.accoutmgmt.medtransoutapply;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.accountmanage.bs.MedTransoutApplyEventBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.entity.Kc05;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ import com.insigma.siis.local.business.ygzwutil.bs.YgBS;
/*     */ import com.insigma.siis.local.business.ygzwutil.bs.YgDTO;
/*     */ import com.insigma.siis.local.module.accoutmgmt.medtransoutapply.MedTransoutApplyVS;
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
/*     */ final class null
/*     */   implements IEventAudit
/*     */ {
/*     */   public void eventAudit(Long aaz308, String aaz309) throws AppException {
/* 232 */     if (aaz309.equalsIgnoreCase("AC27")) {
/* 233 */       MedTransoutApplyEventBS bs = new MedTransoutApplyEventBS();
/*     */       try {
/* 235 */         bs.load(aaz308);
/* 236 */       } catch (Exception e) {
/* 237 */         throw new AppException("鑾峰彇浜嬩欢鏄庣粏鍑洪敊", e);
/*     */       } 
/*     */       try {
/* 240 */         bs.audit();
/*     */         
/* 242 */         HBSession sess = HBUtil.getHBSession();
/* 243 */         Query query = sess.createQuery("from Kc05 a where a.aaz308=:aaz308");
/* 244 */         query.setLong("aaz308", aaz308.longValue());
/* 245 */         List<Kc05> kc05Lst = query.list();
/* 246 */         if (kc05Lst.size() == 0) {
/* 247 */           throw new AppException("鑾峰彇浜嬩欢鏄庣粏鍑洪敊");
/*     */         }
/*     */ 
/*     */         
/* 251 */         YgDTO dto1 = new YgDTO();
/* 252 */         dto1.setAaa121("A2803");
/* 253 */         dto1.setAac001(((Kc05)kc05Lst.get(0)).getAac001().toString());
/* 254 */         dto1.setFunctionid("A2803");
/* 255 */         dto1.setSyncStatus("I");
/* 256 */         dto1.setSystemid("003");
/* 257 */         dto1.setFromdata("0");
/* 258 */         dto1.setEae024("0");
/* 259 */         YgBS ygbs = new YgBS();
/*     */         try {
/* 261 */           ygbs.banli(dto1);
/* 262 */         } catch (Exception e) {
/*     */           
/* 264 */           e.printStackTrace();
/*     */         } 
/*     */ 
/*     */         
/* 268 */         Thread.sleep(2000L);
/*     */ 
/*     */         
/* 271 */         YgDTO dto = new YgDTO();
/* 272 */         dto.setAaa121("A2804");
/* 273 */         dto.setAac001(((Kc05)kc05Lst.get(0)).getAac001().toString());
/* 274 */         dto.setFunctionid("A2804");
/* 275 */         dto.setSyncStatus("I");
/* 276 */         dto.setSystemid("003");
/* 277 */         dto.setFromdata("0");
/* 278 */         dto.setEae024("0");
/* 279 */         YgBS yg = new YgBS();
/*     */         try {
/* 281 */           yg.banjie(dto);
/* 282 */         } catch (Exception e) {
/*     */           
/* 284 */           e.printStackTrace();
/*     */         } 
/*     */ 
/*     */         
/* 288 */         Thread.sleep(2000L);
/*     */ 
/*     */         
/* 291 */         YgDTO dto3 = new YgDTO();
/* 292 */         dto3.setAaa121("A2805");
/* 293 */         dto3.setAac001(((Kc05)kc05Lst.get(0)).getAac001().toString());
/* 294 */         dto3.setFunctionid("A2805");
/* 295 */         dto3.setSyncStatus("I");
/* 296 */         dto3.setSystemid("003");
/* 297 */         dto3.setFromdata("0");
/* 298 */         dto3.setEae024("0");
/* 299 */         YgBS yg3 = new YgBS();
/*     */         try {
/* 301 */           yg3.songda(dto3);
/* 302 */         } catch (Exception e) {
/*     */           
/* 304 */           e.printStackTrace();
/*     */         }
/*     */       
/*     */       }
/* 308 */       catch (Exception e) {
/* 309 */         throw new AppException("淇濆瓨浜嬩欢鍑洪敊", e);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\accoutmgmt\medtransoutapply\MedTransoutApplyVS$1.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
