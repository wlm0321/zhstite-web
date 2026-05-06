/*    */ package WEB.com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs.CollectOrChaseDTO;
/*    */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.entity.Kc50;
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
/*    */ public class CollectOrChaseBS
/*    */   extends BSSupport
/*    */ {
/*    */   public CollectOrChaseDTO getCardInfo(Long aac001, String eaz050) throws AppException {
/* 27 */     HBSession sess = HBUtil.getHBSession();
/* 28 */     CollectOrChaseDTO dto = null;
/* 29 */     if (aac001 != null && !"".equals(aac001) && 
/* 30 */       eaz050 != null && !"".equals(eaz050)) {
/* 31 */       String sql = "from Kc54 where aae100='1' and aac001= " + aac001 + 
/* 32 */         " and eaz050 = '" + eaz050 + "'";
/* 33 */       List<?> kc54 = sess.createQuery(sql).list();
/* 34 */       dto = new CollectOrChaseDTO();
/* 35 */       dto.setKc54(kc54);
/*    */     } 
/* 37 */     return dto;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(CollectOrChaseDTO ccdto) throws AppException {
/* 46 */     HBSession sess = HBUtil.getHBSession();
/* 47 */     Kc50 kc50 = new Kc50();
/* 48 */     CopyEventBean.copy(ccdto, kc50);
/* 49 */     String aae008 = ccdto.getAae008();
/*    */     
/* 51 */     if (ccdto.getAaz328().longValue() > 0L) {
/* 52 */       kc50.setAaz338(ccdto.getAaz328());
/*    */     }
/* 54 */     kc50.setAaz328(Long.valueOf(HBUtil.getSequence("SQ_AAZ328")));
/* 55 */     kc50.setAae016("0");
/* 56 */     kc50.setAae100("1");
/* 57 */     kc50.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 58 */     kc50.setAae036(HBUtil.getSysdate());
/* 59 */     if (!aae008.equals("")) {
/* 60 */       kc50.setAae008(aae008);
/*    */     } else {
/* 62 */       kc50.setAae008(ccdto.getEaz049());
/*    */     } 
/* 64 */     kc50.setAae009(ccdto.getAae009());
/* 65 */     kc50.setAae010(ccdto.getAae010());
/* 66 */     sess.save(kc50);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void delete(CollectOrChaseDTO ccdto) throws AppException {
/* 75 */     HBSession sess = HBUtil.getHBSession();
/* 76 */     Query query = sess.createQuery("from Kc50 a where a.aaz328=:aaz328 ");
/* 77 */     query.setLong("aaz328", ccdto.getAaz328().longValue());
/* 78 */     List<Kc50> kc50Lst = query.list();
/* 79 */     if (kc50Lst.size() > 0) {
/* 80 */       Kc50 kc50 = kc50Lst.get(0);
/* 81 */       if ("1".equals(kc50.getAae016())) {
/* 82 */         throw new AppException("鏁版嵁宸插鏍革紝涓嶈兘鏇存敼鎴栧垹闄わ紒");
/*    */       }
/*    */       
/* 85 */       kc50.setAae100("0");
/* 86 */       sess.update(kc50);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\reimburseexpensemgmt\bs\CollectOrChaseBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
