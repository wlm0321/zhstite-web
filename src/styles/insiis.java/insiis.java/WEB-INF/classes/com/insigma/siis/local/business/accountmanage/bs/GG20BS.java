/*    */ package WEB.com.insigma.siis.local.business.accountmanage.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.accountmanage.entity.GG20;
/*    */ import com.insigma.siis.local.module.confirm.ConfirmQueryFrom;
/*    */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*    */ import com.lbs.leaf.cp.util.SysUtil;
/*    */ import java.util.Date;
/*    */ 
/*    */ public class GG20BS
/*    */   extends BSSupport {
/*    */   public void conFirm(ConfirmQueryFrom from) throws AppException {
/* 16 */     HBSession sess = HBUtil.getHBSession();
/*    */     
/* 18 */     GG20 gg20 = new GG20();
/* 19 */     CopyIgnoreProperty.copy(from, gg20);
/* 20 */     gg20.setAae036(new Date());
/* 21 */     gg20.setAae012(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 22 */     sess.save(gg20);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\accountmanage\bs\GG20BS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
