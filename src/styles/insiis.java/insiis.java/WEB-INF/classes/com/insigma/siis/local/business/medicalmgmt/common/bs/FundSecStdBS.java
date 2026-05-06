/*    */ package WEB.com.insigma.siis.local.business.medicalmgmt.common.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.medicalmgmt.common.bs.FundSecStdDTO;
/*    */ import com.insigma.siis.local.business.medicalmgmt.common.entity.Ka12;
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
/*    */ public class FundSecStdBS
/*    */ {
/*    */   public List<Ka12> query(FundSecStdDTO fssdto) {
/* 27 */     StringBuffer sql = new StringBuffer();
/* 28 */     sql.append("from Ka12 a where 1=1");
/* 29 */     if (fssdto.getEke034() != null && !fssdto.getEke034().equals("")) {
/* 30 */       sql.append(" and a.eke034 = '" + fssdto.getEke034() + "'");
/*    */     }
/* 32 */     if (fssdto.getEka014() != null && !fssdto.getEka014().equals("")) {
/* 33 */       sql.append(" and a.eka014 = '" + fssdto.getEka014() + "'");
/*    */     }
/* 35 */     if (fssdto.getAka101() != null && !fssdto.getAka101().equals("")) {
/* 36 */       sql.append(" and a.aka101 = '" + fssdto.getAka101() + "'");
/*    */     }
/* 38 */     HBSession sess = HBUtil.getHBSession();
/* 39 */     Query query = sess.createQuery(sql.toString());
/* 40 */     List<Ka12> list = query.list();
/* 41 */     return list;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(FundSecStdDTO fssdto) throws AppException {
/* 49 */     HBSession sess = HBUtil.getHBSession();
/* 50 */     Ka12 ka12 = new Ka12();
/* 51 */     fssdto.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 52 */     fssdto.setAae036(HBUtil.getSysdate());
/* 53 */     fssdto.setAaz131(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ131"))));
/* 54 */     CopyIgnoreProperty.copy(fssdto, ka12);
/* 55 */     sess.save(ka12);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void update(FundSecStdDTO fssdto) throws AppException {
/* 63 */     HBSession sess = HBUtil.getHBSession();
/* 64 */     Ka12 ka12 = new Ka12();
/* 65 */     fssdto.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 66 */     fssdto.setAae036(HBUtil.getSysdate());
/* 67 */     CopyIgnoreProperty.copy(fssdto, ka12);
/* 68 */     sess.update(ka12);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\common\bs\FundSecStdBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
