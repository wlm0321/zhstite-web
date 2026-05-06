/*    */ package WEB.com.insigma.siis.local.business.medicalmgmt.common.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.medicalmgmt.common.bs.PayStandardDTO;
/*    */ import com.insigma.siis.local.business.medicalmgmt.common.entity.Ka11;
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
/*    */ public class PayStandardBS
/*    */ {
/*    */   public List<Ka11> query(PayStandardDTO psdto) {
/* 27 */     StringBuffer sql = new StringBuffer();
/* 28 */     sql.append("from Ka11 a where 1=1");
/* 29 */     if (psdto.getAka101() != null && !psdto.getAka101().equals("")) {
/* 30 */       sql.append(" and a.aka101 = '" + psdto.getAka101() + "'");
/*    */     }
/* 32 */     if (psdto.getAkc021() != null && !psdto.getAkc021().equals("")) {
/* 33 */       sql.append(" and a.akc021 = '" + psdto.getAkc021() + "'");
/*    */     }
/* 35 */     if (psdto.getEae020() != null && !psdto.getEae020().equals("")) {
/* 36 */       sql.append(" and a.eae020 = '" + psdto.getEae020() + "'");
/*    */     }
/* 38 */     HBSession sess = HBUtil.getHBSession();
/* 39 */     Query query = sess.createQuery(sql.toString());
/* 40 */     List<Ka11> list = query.list();
/* 41 */     return list;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(PayStandardDTO psdto) throws AppException {
/* 49 */     HBSession sess = HBUtil.getHBSession();
/* 50 */     Ka11 ka11 = new Ka11();
/* 51 */     psdto.setAka101("00");
/* 52 */     psdto.setAae030(psdto.getAae030().replace("-", ""));
/* 53 */     psdto.setAae031(psdto.getAae031().replace("-", ""));
/* 54 */     psdto.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 55 */     psdto.setAae036(HBUtil.getSysdate());
/* 56 */     psdto.setAaz156(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ156"))));
/* 57 */     CopyIgnoreProperty.copy(psdto, ka11);
/* 58 */     sess.save(ka11);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void update(PayStandardDTO psdto) throws AppException {
/* 66 */     HBSession sess = HBUtil.getHBSession();
/* 67 */     Ka11 ka11 = new Ka11();
/* 68 */     psdto.setAae030(psdto.getAae030().replace("-", ""));
/* 69 */     psdto.setAae031(psdto.getAae031().replace("-", ""));
/* 70 */     psdto.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 71 */     psdto.setAae036(HBUtil.getSysdate());
/* 72 */     psdto.setAka101("00");
/* 73 */     CopyIgnoreProperty.copy(psdto, ka11);
/* 74 */     sess.update(ka11);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\common\bs\PayStandardBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
