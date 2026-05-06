/*    */ package WEB.com.insigma.siis.local.business.medicalmgmt.common.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.medicalmgmt.common.bs.TreatArithMgmtDTO;
/*    */ import com.insigma.siis.local.business.medicalmgmt.common.entity.Ka14;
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
/*    */ public class TreatArithMgmtBS
/*    */ {
/*    */   public List<?> query(TreatArithMgmtDTO tamdto) {
/* 26 */     StringBuffer sql = new StringBuffer();
/* 27 */     sql.append("select a.eke029,a.eke030,a.aae030,a.aae031,a.aae100,a.aae013 from Ka14 a where 1=1");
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
/*    */   public void save(TreatArithMgmtDTO tamdto) throws AppException {
/* 39 */     HBSession sess = HBUtil.getHBSession();
/* 40 */     Ka14 ka14 = new Ka14();
/* 41 */     tamdto.setAae030(tamdto.getAae030().replace("-", ""));
/* 42 */     tamdto.setAae031(tamdto.getAae031().replace("-", ""));
/* 43 */     tamdto.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 44 */     tamdto.setAae036(HBUtil.getSysdate());
/* 45 */     tamdto.setEke029(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_EKE029"))));
/* 46 */     CopyIgnoreProperty.copy(tamdto, ka14);
/* 47 */     sess.save(ka14);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void update(TreatArithMgmtDTO tamdto) throws AppException {
/* 55 */     HBSession sess = HBUtil.getHBSession();
/* 56 */     Ka14 ka14 = new Ka14();
/* 57 */     tamdto.setAae030(tamdto.getAae030().replace("-", ""));
/* 58 */     tamdto.setAae031(tamdto.getAae031().replace("-", ""));
/* 59 */     tamdto.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 60 */     tamdto.setAae036(HBUtil.getSysdate());
/* 61 */     CopyIgnoreProperty.copy(tamdto, ka14);
/* 62 */     sess.update(ka14);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\common\bs\TreatArithMgmtBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
