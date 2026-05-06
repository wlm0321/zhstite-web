/*    */ package WEB.com.insigma.siis.local.business.medicalmgmt.common.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.medicalmgmt.common.entity.Ka01;
/*    */ import com.insigma.siis.local.module.medicalmgmt.supplementarymedcompute.SupplementaryMedParamDTO;
/*    */ import com.insigma.siis.local.util.CopyIgnoreProperty;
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
/*    */ public class SupplementaryMedParamSetBS
/*    */   extends BSSupport
/*    */ {
/*    */   public List<Ka01> query(SupplementaryMedParamDTO smpdto) {
/* 24 */     StringBuffer sql = new StringBuffer();
/* 25 */     sql.append("from Ka01 a where aae100='1'");
/* 26 */     if (smpdto.getAae030() != null && !smpdto.getAae030().equals("")) {
/* 27 */       sql.append(" and a.aae030 = '" + smpdto.getAae030() + "'");
/*    */     }
/* 29 */     if (smpdto.getAae031() != null && !smpdto.getAae031().equals("")) {
/* 30 */       sql.append(" and a.aae031 = '" + smpdto.getAae031() + "'");
/*    */     }
/* 32 */     HBSession sess = HBUtil.getHBSession();
/* 33 */     Query query = sess.createQuery(sql.toString());
/* 34 */     List<Ka01> list = query.list();
/* 35 */     return list;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(SupplementaryMedParamDTO smpdto) throws AppException {
/* 43 */     HBSession sess = HBUtil.getHBSession();
/*    */     
/* 45 */     boolean isExists = checkRepeat(smpdto.getAae030(), smpdto.getAae031(), smpdto.getAaz156());
/* 46 */     if (!isExists) {
/* 47 */       throw new AppException("瑕佷慨鏀规垨鏂板鐨勬暟鎹笌鐜版湁鏁版嵁鐨勬椂闂村瓨鍦ㄩ噸鍙?);
/*    */     }
/* 49 */     Ka01 ka01 = new Ka01();
/* 50 */     CopyIgnoreProperty.copy(smpdto, ka01);
/* 51 */     if (ka01.getAaz156().longValue() == 0L) {
/* 52 */       ka01.setAaz156(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ156"))));
/*    */     }
/* 54 */     ka01.setAae100("1");
/* 55 */     ka01.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 56 */     ka01.setAae036(HBUtil.getSysdate());
/* 57 */     sess.saveOrUpdate(ka01);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void delete(SupplementaryMedParamDTO smpdto) throws AppException {
/* 65 */     HBSession sess = HBUtil.getHBSession();
/* 66 */     Ka01 ka01 = (Ka01)sess.get(Ka01.class, smpdto.getAaz156());
/* 67 */     ka01.setAae100("0");
/* 68 */     ka01.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 69 */     ka01.setAae036(HBUtil.getSysdate());
/* 70 */     sess.update(ka01);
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
/*    */   public boolean checkRepeat(String aae030, String aae031, Long aaz156) throws AppException {
/* 82 */     HBSession sess = HBUtil.getHBSession();
/* 83 */     boolean isExists = true;
/* 84 */     StringBuffer hql = new StringBuffer();
/* 85 */     hql.append("from Ka01 a where aae100='1' and (");
/* 86 */     hql.append("    (a.aae030<=" + aae030 + " and a.aae031>=" + aae030 + ")");
/* 87 */     hql.append(" or (a.aae030<=" + aae031 + " and a.aae031>=" + aae031 + ")");
/* 88 */     hql.append(" or (a.aae030>=" + aae030 + " and a.aae031<=" + aae031 + ")");
/* 89 */     hql.append(" ) ");
/* 90 */     if (aaz156 != null && aaz156.longValue() > 0L) {
/* 91 */       hql.append(" and a.aaz156 <> '" + aaz156 + "'");
/*    */     }
/* 93 */     List<Ka01> list = sess.createQuery(hql.toString()).list();
/* 94 */     if (list.size() > 0) {
/* 95 */       isExists = false;
/*    */     }
/* 97 */     return isExists;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\common\bs\SupplementaryMedParamSetBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
