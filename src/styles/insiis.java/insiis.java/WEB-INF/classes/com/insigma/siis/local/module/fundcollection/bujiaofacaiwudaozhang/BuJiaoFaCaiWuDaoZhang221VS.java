/*    */ package WEB.com.insigma.siis.local.module.fundcollection.bujiaofacaiwudaozhang;
/*    */ 
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.finance.entity.Ad10;
/*    */ import com.insigma.siis.local.module.fundcollection.bujiaofacaiwudaozhang.BuJiaoFaCaiWuDaoZhang221From;
/*    */ import java.util.Date;
/*    */ import java.util.List;
/*    */ 
/*    */ public class BuJiaoFaCaiWuDaoZhang221VS extends VSSupport {
/*    */   public void save(BuJiaoFaCaiWuDaoZhang221From from) {
/* 13 */     HBSession sess = HBUtil.getHBSession();
/* 14 */     String[] ead001 = from.getSavedata().split(",");
/* 15 */     for (int i = 0; i < ead001.length; i++) {
/* 16 */       List<Ad10> li_ad10 = sess.createQuery(" from Ad10 where ead136='0' and ead001=" + ead001[i]).list();
/* 17 */       for (int j = 0; j < li_ad10.size(); j++) {
/* 18 */         ((Ad10)li_ad10.get(j)).setEad136("9");
/* 19 */         ((Ad10)li_ad10.get(j)).setAae079(new Date());
/* 20 */         sess.update(li_ad10.get(j));
/*    */       } 
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\fundcollection\bujiaofacaiwudaozhang\BuJiaoFaCaiWuDaoZhang221VS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
