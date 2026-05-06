/*    */ package WEB.com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.entity.Ac40;
/*    */ import com.insigma.siis.local.module.medicalmgmt.jzgzdq.JzgzdqDTO;
/*    */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*    */ import com.lbs.leaf.cp.util.SysUtil;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class JzgzdqBS
/*    */   extends BSSupport
/*    */ {
/*    */   public JzgzdqDTO getJzgzdqInfo(Long aac001, String aae016) throws AppException {
/* 22 */     HBSession sess = HBUtil.getHBSession();
/* 23 */     String hql = "from Ac40 a,Ac01 b,Sysuser c where b.aac001=a.aac001 and c.username=a.aae011 ";
/* 24 */     if (aac001.longValue() > 0L) {
/* 25 */       hql = String.valueOf(hql) + " and a.aac001=" + aac001;
/*    */     }
/* 27 */     if (!"".equals(aae016) && !"null".equals(aae016)) {
/* 28 */       hql = String.valueOf(hql) + " and a.aae016='" + aae016 + "' ";
/*    */     }
/* 30 */     hql = String.valueOf(hql) + " order by a.aab302 ";
/* 31 */     List<?> ac40list = sess.createQuery(hql).list();
/* 32 */     JzgzdqDTO dto = null;
/* 33 */     if (ac40list.size() > 0) {
/* 34 */       dto = new JzgzdqDTO();
/* 35 */       dto.setAc40list(ac40list);
/*    */     } 
/* 37 */     return dto;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(JzgzdqDTO jzdto) throws AppException {
/* 45 */     HBSession sess = HBUtil.getHBSession();
/* 46 */     Ac40 ac40 = new Ac40();
/* 47 */     CopyIgnoreProperty.copy(jzdto, ac40);
/* 48 */     if (ac40.getAaz401().longValue() == 0L) {
/* 49 */       ac40.setAaz401(Long.valueOf(HBUtil.getSequence("SQ_AAZ401")));
/*    */     }
/* 51 */     ac40.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 52 */     ac40.setAae036(HBUtil.getSysdate());
/* 53 */     ac40.setAae016("0");
/* 54 */     sess.saveOrUpdate(ac40);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void audit(Long aaz401, String aae016) throws AppException {
/* 62 */     HBSession sess = HBUtil.getHBSession();
/* 63 */     Ac40 ac40 = (Ac40)sess.get(Ac40.class, aaz401);
/* 64 */     ac40.setAae016(aae016);
/* 65 */     ac40.setAae014(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 66 */     ac40.setAae015(HBUtil.getSysdate());
/* 67 */     sess.update(ac40);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\medicalbenefitapplymgmt\bs\JzgzdqBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
