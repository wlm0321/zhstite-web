/*    */ package WEB.com.insigma.siis.local.business.medicalmgmt.common.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.medicalmgmt.common.bs.TreatAlgorithmMatchDTO;
/*    */ import com.insigma.siis.local.business.medicalmgmt.common.entity.Ka13;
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
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class TreatAlgorithmMatchBS
/*    */ {
/*    */   public List<?> query(TreatAlgorithmMatchDTO tamdto) {
/* 26 */     StringBuffer sql = new StringBuffer();
/* 27 */     sql.append("select a.eke029,a.eke030,a.aae030,a.aae031,a.aae100 from Ka14 a where 1=1");
/* 28 */     HBSession sess = HBUtil.getHBSession();
/* 29 */     Query query = sess.createQuery(sql.toString());
/* 30 */     List<?> list = query.list();
/* 31 */     return list;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public List<?> queryInfo(TreatAlgorithmMatchDTO tamdto) {
/* 39 */     StringBuffer sql = new StringBuffer();
/* 40 */     sql.append("from Ka13 a where 1=1");
/* 41 */     sql.append(" and a.eke029 = " + tamdto.getEke029());
/* 42 */     HBSession sess = HBUtil.getHBSession();
/* 43 */     Query query = sess.createQuery(sql.toString());
/* 44 */     List<?> list = query.list();
/* 45 */     return list;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(TreatAlgorithmMatchDTO tamdto) throws AppException {
/* 53 */     HBSession sess = HBUtil.getHBSession();
/* 54 */     Ka13 ka13 = new Ka13();
/* 55 */     tamdto.setAae030(tamdto.getAae030().replace("-", ""));
/* 56 */     tamdto.setAae031(tamdto.getAae031().replace("-", ""));
/* 57 */     tamdto.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 58 */     tamdto.setAae036(HBUtil.getSysdate());
/* 59 */     tamdto.setEke028(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_EKE028"))));
/* 60 */     CopyIgnoreProperty.copy(tamdto, ka13);
/* 61 */     sess.save(ka13);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void update(TreatAlgorithmMatchDTO tamdto) throws AppException {
/* 69 */     HBSession sess = HBUtil.getHBSession();
/* 70 */     Ka13 ka13 = new Ka13();
/* 71 */     tamdto.setAae030(tamdto.getAae030().replace("-", ""));
/* 72 */     tamdto.setAae031(tamdto.getAae031().replace("-", ""));
/* 73 */     tamdto.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 74 */     tamdto.setAae036(HBUtil.getSysdate());
/* 75 */     CopyIgnoreProperty.copy(tamdto, ka13);
/* 76 */     sess.update(ka13);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\common\bs\TreatAlgorithmMatchBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
