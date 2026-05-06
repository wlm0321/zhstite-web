/*     */ package WEB.com.insigma.siis.local.module.ruralmgmt.payback;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitEventBS;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ import com.insigma.siis.local.business.common.entity.Aa50;
/*     */ import com.insigma.siis.local.business.oldage.entity.Ic06;
/*     */ import com.insigma.siis.local.business.ruralmgmt.bs.PayBackBS;
/*     */ import com.insigma.siis.local.module.ruralmgmt.payback.PayBackVS;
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
/*     */ final class null
/*     */   implements IEventAudit
/*     */ {
/*     */   public void eventAudit(Long aaz308, String aaz309) throws AppException {
/* 180 */     if (aaz309.equalsIgnoreCase("IC06")) {
/* 181 */       PayBackBS bs = new PayBackBS();
/* 182 */       bs.load(aaz308);
/* 183 */       bs.audit();
/*     */ 
/*     */       
/* 186 */       HBSession sess = HBUtil.getHBSession();
/* 187 */       Query queryAa50 = sess.createQuery("from Aa50 a where a.aaz309='ACD1' and aaz002=(select aa.aaz002 from Aa50 aa where aa.aaz308=:aaz308)");
/* 188 */       queryAa50.setLong("aaz308", aaz308.longValue());
/* 189 */       List<Aa50> listsAa50 = queryAa50.list();
/* 190 */       if (listsAa50.size() > 0) {
/* 191 */         Query query = sess.createQuery("from Ic06 a where a.aaz308=:aaz308");
/* 192 */         query.setLong("aaz308", aaz308.longValue());
/* 193 */         List<Ic06> listsIc06 = query.list();
/* 194 */         if (listsIc06.size() > 0) {
/* 195 */           if ("35".equals(((Ic06)listsIc06.get(0)).getEic023()))
/* 196 */             bs.audit2("A21002", ((Aa50)listsAa50.get(0)).getAaz308()); 
/* 197 */           if ("39".equals(((Ic06)listsIc06.get(0)).getEic023())) {
/* 198 */             bs.audit2("T30021", ((Aa50)listsAa50.get(0)).getAaz308());
/*     */           }
/*     */         }
/*     */       
/*     */       } 
/* 203 */     } else if (aaz309.equalsIgnoreCase("ACD1")) {
/* 204 */       OnceBenefitEventBS onceBenefitEventBS = new OnceBenefitEventBS();
/* 205 */       onceBenefitEventBS.load(aaz308);
/* 206 */       onceBenefitEventBS.audit();
/* 207 */       PayBackBS bs = new PayBackBS();
/* 208 */       bs.sendFinance(aaz308);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\ruralmgmt\payback\PayBackVS$1.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
