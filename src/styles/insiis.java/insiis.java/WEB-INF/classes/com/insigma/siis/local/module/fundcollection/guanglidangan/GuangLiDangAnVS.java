/*    */ package WEB.com.insigma.siis.local.module.fundcollection.guanglidangan;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.accountmanage.entity.Ic54;
/*    */ import com.insigma.siis.local.business.transfer.util.DateFactory;
/*    */ import com.insigma.siis.local.module.fundcollection.guanglidangan.GuangLiDangAnForm;
/*    */ import java.util.List;
/*    */ 
/*    */ public class GuangLiDangAnVS
/*    */   extends VSSupport
/*    */ {
/*    */   public void save(GuangLiDangAnForm form) throws AppException {
/* 16 */     HBSession sess = HBUtil.getHBSession();
/* 17 */     List<Ic54> li = DateFactory.JsonOne(Ic54.class, form.getIc54date(), null);
/* 18 */     for (int i = 0; i < li.size(); i++) {
/* 19 */       if (((Ic54)li.get(i)).getEaz097() != null && !((Ic54)li.get(i)).getEaz097().equals("") && ((Ic54)li.get(i)).getEaz097().longValue() != 0L) {
/* 20 */         sess.update(li.get(i));
/*    */       } else {
/* 22 */         String sq_eaz097 = HBUtil.getSequence("sq_eaz097");
/* 23 */         ((Ic54)li.get(i)).setEaz097(Long.valueOf(Long.parseLong(sq_eaz097)));
/* 24 */         sess.save(li.get(i));
/*    */       } 
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\fundcollection\guanglidangan\GuangLiDangAnVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
