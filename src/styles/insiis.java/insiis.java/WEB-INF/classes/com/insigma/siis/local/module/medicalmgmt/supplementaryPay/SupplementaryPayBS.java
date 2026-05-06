/*    */ package WEB.com.insigma.siis.local.module.medicalmgmt.supplementaryPay;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.entity.Kc50;
/*    */ import com.insigma.siis.local.module.medicalmgmt.supplementaryPay.SupplementaryPayDTO;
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
/*    */ public class SupplementaryPayBS
/*    */   extends BSSupport
/*    */ {
/*    */   public SupplementaryPayDTO getCardInfo(Long aac001, String eaz050) throws AppException {
/* 30 */     HBSession sess = HBUtil.getHBSession();
/* 31 */     SupplementaryPayDTO dto = null;
/* 32 */     if (aac001 != null && !"".equals(aac001) && 
/* 33 */       eaz050 != null && !"".equals(eaz050)) {
/* 34 */       String sql = "from Kc54 where aae100='1' and aac001= " + aac001 + 
/* 35 */         " and eaz050 = '" + eaz050 + "'";
/* 36 */       List<?> kc54 = sess.createQuery(sql).list();
/* 37 */       dto = new SupplementaryPayDTO();
/* 38 */       dto.setKc54(kc54);
/*    */     } 
/* 40 */     return dto;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(SupplementaryPayDTO ccdto) throws AppException {
/* 49 */     HBSession sess = HBUtil.getHBSession();
/* 50 */     Kc50 kc50 = new Kc50();
/* 51 */     CopyEventBean.copy(ccdto, kc50);
/* 52 */     String aae008 = ccdto.getAae008();
/*    */     
/* 54 */     if (ccdto.getAaz328().longValue() > 0L) {
/* 55 */       kc50.setAaz338(ccdto.getAaz328());
/*    */     }
/* 57 */     kc50.setAaz328(Long.valueOf(HBUtil.getSequence("SQ_AAZ328")));
/* 58 */     kc50.setAae016("0");
/* 59 */     kc50.setAae100("1");
/*    */     
/* 61 */     kc50.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 62 */     kc50.setAae036(HBUtil.getSysdate());
/* 63 */     if (!aae008.equals("")) {
/* 64 */       kc50.setAae008(aae008);
/*    */     } else {
/* 66 */       kc50.setAae008(ccdto.getEaz049());
/*    */     } 
/* 68 */     kc50.setAae009(ccdto.getAae009());
/* 69 */     kc50.setAae010(ccdto.getAae010());
/* 70 */     sess.save(kc50);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void delete(SupplementaryPayDTO ccdto) throws AppException {
/* 79 */     HBSession sess = HBUtil.getHBSession();
/* 80 */     Query query = sess.createQuery("from Kc50 a where a.aaz328=:aaz328 ");
/* 81 */     query.setLong("aaz328", ccdto.getAaz328().longValue());
/* 82 */     List<Kc50> kc50Lst = query.list();
/* 83 */     if (kc50Lst.size() > 0) {
/* 84 */       Kc50 kc50 = kc50Lst.get(0);
/* 85 */       if ("1".equals(kc50.getAae016())) {
/* 86 */         throw new AppException("鏁版嵁宸插鏍革紝涓嶈兘鏇存敼鎴栧垹闄わ紒");
/*    */       }
/*    */       
/* 89 */       kc50.setAae100("0");
/* 90 */       sess.update(kc50);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\supplementaryPay\SupplementaryPayBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
