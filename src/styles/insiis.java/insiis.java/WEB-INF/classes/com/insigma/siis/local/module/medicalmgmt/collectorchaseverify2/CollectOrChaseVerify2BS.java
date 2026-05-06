/*    */ package WEB.com.insigma.siis.local.module.medicalmgmt.collectorchaseverify2;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs.CollectOrChaseDTO;
/*    */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.entity.Kc59;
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
/*    */ public class CollectOrChaseVerify2BS
/*    */   extends BSSupport
/*    */ {
/*    */   public void auditpass(CollectOrChaseDTO ccdto) throws AppException {
/* 42 */     HBSession sess = HBUtil.getHBSession();
/* 43 */     Query query = sess.createQuery("from Kc59 a where a.aaz328=:aaz328");
/* 44 */     query.setLong("aaz328", ccdto.getAaz328().longValue());
/* 45 */     List<Kc59> kc59Lst = query.list();
/* 46 */     if (kc59Lst.size() > 0) {
/* 47 */       Kc59 kc59 = kc59Lst.get(0);
/* 48 */       if ("1".equals(kc59.getEaz002())) {
/* 49 */         throw new AppException("鏁版嵁宸插鏍革紝鏃犻渶鍐嶆瀹℃牳锛?);
/*    */       }
/*    */       
/* 52 */       kc59.setEaz002("1");
/* 53 */       kc59.setEaz003(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 54 */       kc59.setEaz004(HBUtil.getSysdate());
/* 55 */       sess.update(kc59);
/*    */     } 
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void auditnopass(CollectOrChaseDTO ccdto) throws AppException {
/* 66 */     HBSession sess = HBUtil.getHBSession();
/* 67 */     Query query = sess.createQuery("from Kc59 a where a.aaz328=:aaz328");
/* 68 */     query.setLong("aaz328", ccdto.getAaz328().longValue());
/* 69 */     List<Kc59> kc59Lst = query.list();
/* 70 */     if (kc59Lst.size() > 0) {
/* 71 */       Kc59 kc59 = kc59Lst.get(0);
/* 72 */       if ("1".equals(kc59.getEaz002())) {
/* 73 */         throw new AppException("鏁版嵁宸插鏍革紝涓嶈兘浣滃簾锛?);
/*    */       }
/*    */       
/* 76 */       kc59.setEaz002("2");
/* 77 */       kc59.setEaz003(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 78 */       kc59.setEaz004(HBUtil.getSysdate());
/* 79 */       sess.update(kc59);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\collectorchaseverify2\CollectOrChaseVerify2BS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
