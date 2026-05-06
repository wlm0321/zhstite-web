/*     */ package WEB.com.insigma.siis.local.module.oldagemgmt.enterbenefitpatch;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitEventBS;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Acd1;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.business.oldage.bs.EnterbenefitpatchBS;
/*     */ import com.insigma.siis.local.business.oldage.entity.Ic09;
/*     */ import com.insigma.siis.local.business.ygzwutil.bs.YgBS;
/*     */ import com.insigma.siis.local.business.ygzwutil.bs.YgDTO;
/*     */ import com.insigma.siis.local.module.oldagemgmt.enterbenefitpatch.EnterbenefitpatchVS;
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
/*     */ final class null
/*     */   implements IEventAudit
/*     */ {
/* 269 */   Long aac001 = null;
/*     */ 
/*     */ 
/*     */   
/*     */   public void eventAudit(Long aaz308, String aaz309) throws AppException {
/* 274 */     if (aaz309.equalsIgnoreCase("IC09")) {
/*     */       
/* 276 */       HBSession sess = HBUtil.getHBSession();
/* 277 */       List<Ic09> li_ic09 = sess.createQuery("from Ic09 where aaz308=" + aaz308).list();
/* 278 */       this.aac001 = ((Ic09)li_ic09.get(0)).getAac001();
/* 279 */       if (ygdto.getAac001() == null || !ygdto.getAac001().equals(((Ic09)li_ic09.get(0)).getAac001())) {
/* 280 */         ygdto.setAac001((String)((Ic09)li_ic09.get(0)).getAac001());
/* 281 */         ygdto.setTotle(((Ic09)li_ic09.get(0)).getEic009());
/* 282 */         List<Ac01> li_ac01 = sess.createQuery(" from Ac01 where aac001=" + ((Ic09)li_ic09.get(0)).getAac001()).list();
/* 283 */         ygdto.setZfaae135(((Ac01)li_ac01.get(0)).getAae135());
/* 284 */         ygdto.setZfperson(((Ac01)li_ac01.get(0)).getAac003());
/*     */         try {
/* 286 */           ygbs.jfjlbanjie(ygdto);
/* 287 */           Thread.sleep(2000L);
/* 288 */           ygdto.setAaa121("F1302");
/* 289 */           ygdto.setFunctionid("F1302");
/* 290 */           ygbs.jfjlzhixing(ygdto);
/* 291 */         } catch (Exception e) {
/* 292 */           throw new AppException(e.getMessage());
/*     */         } 
/*     */       } 
/*     */       
/* 296 */       EnterbenefitpatchBS bs = new EnterbenefitpatchBS();
/* 297 */       bs.load(aaz308);
/* 298 */       bs.audit();
/* 299 */     } else if (aaz309.equalsIgnoreCase("ACD1")) {
/*     */       
/* 301 */       HBSession sess = HBUtil.getHBSession();
/* 302 */       List<Acd1> li_acd1 = sess.createQuery("from Acd1 where aaz308=" + aaz308).list();
/* 303 */       if (ygdto.getAac001() == null || !ygdto.getAac001().equals(((Acd1)li_acd1.get(0)).getAac001())) {
/* 304 */         ygdto.setAac001((String)((Acd1)li_acd1.get(0)).getAac001());
/* 305 */         ygdto.setTotle(((Acd1)li_acd1.get(0)).getEac046());
/* 306 */         List<Ac01> li_ac01 = sess.createQuery("from Ac01 where aac001=" + ((Acd1)li_acd1.get(0)).getAac001()).list();
/* 307 */         ygdto.setZfaae135(((Ac01)li_ac01.get(0)).getAae135());
/* 308 */         ygdto.setZfperson(((Ac01)li_ac01.get(0)).getAac003());
/*     */         try {
/* 310 */           ygbs.jfjlbanjie(ygdto);
/* 311 */           Thread.sleep(2000L);
/* 312 */           ygdto.setAaa121("F1302");
/* 313 */           ygdto.setFunctionid("F1302");
/* 314 */           ygbs.jfjlzhixing(ygdto);
/* 315 */         } catch (Exception e) {
/* 316 */           throw new AppException(e.getMessage());
/*     */         } 
/*     */       } 
/*     */       
/* 320 */       OnceBenefitEventBS onceBenefitEventBS = new OnceBenefitEventBS();
/* 321 */       onceBenefitEventBS.load(aaz308);
/* 322 */       onceBenefitEventBS.audit();
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\oldagemgmt\enterbenefitpatch\EnterbenefitpatchVS$1.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
