/*    */ package WEB.com.insigma.siis.local.business.oldage.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.benefitpay.entity.Ac60;
/*    */ import com.insigma.siis.local.business.benefitpay.entity.Ic30;
/*    */ import com.insigma.siis.local.business.oldage.bs.CareerSuspensionDTO;
/*    */ import java.util.List;
/*    */ 
/*    */ public class CareerSuspensionBS {
/*    */   public List<CareerSuspensionDTO> seledai(String aab001) {
/* 13 */     return null;
/*    */   }
/*    */   public void audit(Long aaz002) throws AppException {
/* 16 */     HBSession sess = HBUtil.getHBSession();
/* 17 */     List<Ic30> li_ic30 = sess.createQuery("from Ic30 where aaz002=" + aaz002).list();
/* 18 */     if (li_ic30.size() > 0)
/* 19 */       for (int i = 0; i < li_ic30.size(); i++) {
/* 20 */         List<Ac60> li_ac60 = sess.createQuery("from Ac60 where aac001=" + ((Ic30)li_ic30.get(i)).getAac001() + 
/* 21 */             " and eae003='11' and aae116='0' and aaz001=" + ((Ic30)li_ic30.get(i)).getAaz001()).list();
/* 22 */         if (li_ac60.size() > 0)
/* 23 */           for (int j = 0; j < li_ac60.size(); j++) {
/* 24 */             ((Ac60)li_ac60.get(j)).setAae116("1");
/* 25 */             sess.update(li_ac60.get(j));
/*    */           }  
/*    */       }  
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\oldage\bs\CareerSuspensionBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
