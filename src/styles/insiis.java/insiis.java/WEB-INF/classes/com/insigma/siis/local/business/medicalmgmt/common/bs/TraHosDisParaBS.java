/*    */ package WEB.com.insigma.siis.local.business.medicalmgmt.common.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.medicalmgmt.common.bs.TraHosDisParaDTO;
/*    */ import com.insigma.siis.local.business.medicalmgmt.common.entity.Ka11;
/*    */ import com.insigma.siis.local.business.medicalmgmt.common.entity.Ka26;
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
/*    */ 
/*    */ public class TraHosDisParaBS
/*    */ {
/*    */   public List<?> query(TraHosDisParaDTO thdpdto) {
/* 28 */     StringBuffer sql = new StringBuffer();
/* 29 */     sql.append("from Ka26 a where 1=1");
/* 30 */     if (thdpdto.getEke065() != null && !thdpdto.getEke065().equals("")) {
/* 31 */       sql.append(" and a.eke065 = " + thdpdto.getEke065());
/*    */     }
/* 33 */     if (thdpdto.getAkc021() != null && !thdpdto.getAkc021().equals("")) {
/* 34 */       sql.append(" and a.akc021 = '" + thdpdto.getAkc021() + "'");
/*    */     }
/* 36 */     HBSession sess = HBUtil.getHBSession();
/* 37 */     Query query = sess.createQuery(sql.toString());
/* 38 */     List<Ka11> list = query.list();
/* 39 */     return list;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(TraHosDisParaDTO thdpdto) throws AppException {
/* 47 */     HBSession sess = HBUtil.getHBSession();
/* 48 */     Ka26 ka26 = new Ka26();
/* 49 */     thdpdto.setAae030(thdpdto.getAae030().replace("-", ""));
/* 50 */     thdpdto.setAae031(thdpdto.getAae031().replace("-", ""));
/* 51 */     thdpdto.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 52 */     thdpdto.setAae036(HBUtil.getSysdate());
/* 53 */     thdpdto.setEke028(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_EKE028"))));
/* 54 */     CopyIgnoreProperty.copy(thdpdto, ka26);
/* 55 */     sess.save(ka26);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void update(TraHosDisParaDTO thdpdto) throws AppException {
/* 63 */     HBSession sess = HBUtil.getHBSession();
/* 64 */     Ka26 ka26 = new Ka26();
/* 65 */     thdpdto.setAae030(thdpdto.getAae030().replace("-", ""));
/* 66 */     thdpdto.setAae031(thdpdto.getAae031().replace("-", ""));
/* 67 */     thdpdto.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 68 */     thdpdto.setAae036(HBUtil.getSysdate());
/* 69 */     CopyIgnoreProperty.copy(thdpdto, ka26);
/* 70 */     sess.update(ka26);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\common\bs\TraHosDisParaBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
