/*    */ package WEB.com.insigma.siis.local.module.medicalmgmt.collectorchase2;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs.CollectOrChaseDTO;
/*    */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.entity.Kc59;
/*    */ import com.insigma.siis.local.util.CopyEventBean;
/*    */ import com.lbs.leaf.cp.util.SysUtil;
/*    */ import java.util.List;
/*    */ import org.hibernate.Query;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class CollectOrChase2BS
/*    */   extends BSSupport
/*    */ {
/*    */   public void save(CollectOrChaseDTO ccdto) throws AppException {
/* 30 */     HBSession sess = HBUtil.getHBSession();
/* 31 */     Kc59 kc59 = new Kc59();
/* 32 */     CopyEventBean.copy(ccdto, kc59);
/*    */     
/* 34 */     if (ccdto.getAaz328().longValue() > 0L) {
/* 35 */       kc59.setAaz338(ccdto.getAaz328());
/*    */     }
/* 37 */     kc59.setAaz328(Long.valueOf(HBUtil.getSequence("SQ_AAZ328")));
/* 38 */     kc59.setAae016("0");
/* 39 */     kc59.setAae100("1");
/* 40 */     kc59.setEaz002("0");
/* 41 */     kc59.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 42 */     kc59.setAae036(HBUtil.getSysdate());
/* 43 */     sess.save(kc59);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void delete(CollectOrChaseDTO ccdto) throws AppException {
/* 52 */     HBSession sess = HBUtil.getHBSession();
/* 53 */     Query query = sess.createQuery("from Kc59 a where a.aaz328=:aaz328 ");
/* 54 */     query.setLong("aaz328", ccdto.getAaz328().longValue());
/* 55 */     List<Kc59> kc59Lst = query.list();
/* 56 */     if (kc59Lst.size() > 0) {
/* 57 */       Kc59 kc59 = kc59Lst.get(0);
/* 58 */       if ("1".equals(kc59.getAae016())) {
/* 59 */         throw new AppException("鏁版嵁宸插鏍革紝涓嶈兘鏇存敼鎴栧垹闄わ紒");
/*    */       }
/*    */       
/* 62 */       if ("1".equals(kc59.getEaz002())) {
/* 63 */         throw new AppException("鏁版嵁宸插鏍革紝涓嶈兘鏇存敼鎴栧垹闄わ紒");
/*    */       }
/* 65 */       kc59.setAae100("0");
/* 66 */       sess.update(kc59);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\collectorchase2\CollectOrChase2BS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
