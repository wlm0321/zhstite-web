/*    */ package WEB.com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs.KmnRegDTO;
/*    */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.entity.Kc44;
/*    */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*    */ import com.lbs.leaf.cp.util.SysUtil;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class KmnRegHosBS
/*    */   extends BSSupport
/*    */ {
/*    */   public void save(KmnRegDTO kmndto) throws AppException {
/* 20 */     HBSession sess = HBUtil.getHBSession();
/*    */     
/* 22 */     if (kmndto.getAaz237().longValue() <= 0L) {
/* 23 */       boolean isExists = checkRepeat(kmndto.getAae030(), kmndto.getAae031(), kmndto.getAac001());
/* 24 */       if (!isExists) {
/* 25 */         throw new AppException("瑕佹柊澧炵殑鏁版嵁涓庣幇鏈夋暟鎹殑鏃堕棿瀛樺湪閲嶅彔");
/*    */       }
/*    */     } 
/* 28 */     Kc44 kc44 = new Kc44();
/* 29 */     CopyIgnoreProperty.copy(kmndto, kc44);
/* 30 */     if (kc44.getaaz237().longValue() == 0L) {
/* 31 */       kc44.setaaz237(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ237"))));
/*    */     }
/* 33 */     kc44.setAae016("1");
/* 34 */     kc44.setAae100("1");
/* 35 */     kc44.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 36 */     kc44.setAae036(HBUtil.getSysdate());
/* 37 */     sess.saveOrUpdate(kc44);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void delete(KmnRegDTO kmndto) throws AppException {
/* 45 */     HBSession sess = HBUtil.getHBSession();
/* 46 */     Kc44 kc44 = (Kc44)sess.get(Kc44.class, kmndto.getAaz237());
/* 47 */     kc44.setAae016("2");
/* 48 */     kc44.setAae100("0");
/* 49 */     kc44.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 50 */     kc44.setAae036(HBUtil.getSysdate());
/* 51 */     sess.update(kc44);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public boolean checkRepeat(String aae030, String aae031, Long aac001) throws AppException {
/* 63 */     HBSession sess = HBUtil.getHBSession();
/* 64 */     boolean isExists = true;
/* 65 */     StringBuffer hql = new StringBuffer();
/* 66 */     hql.append("from Kc44 a where aae100='1' and aae016='1' and  (");
/* 67 */     hql.append("    (a.aae030<=" + aae030 + " and a.aae031>=" + aae030 + ")");
/* 68 */     hql.append(" or (a.aae030<=" + aae031 + " and a.aae031>=" + aae031 + ")");
/* 69 */     hql.append(" or (a.aae030>=" + aae030 + " and a.aae031<=" + aae031 + ")");
/* 70 */     hql.append(" ) ");
/* 71 */     if (aac001 != null && aac001.longValue() > 0L) {
/* 72 */       hql.append(" and a.aac001 = '" + aac001 + "'");
/*    */     }
/* 74 */     List<Kc44> list = sess.createQuery(hql.toString()).list();
/* 75 */     if (list.size() > 0) {
/* 76 */       isExists = false;
/*    */     }
/* 78 */     return isExists;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\reimburseexpensemgmt\bs\KmnRegHosBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
