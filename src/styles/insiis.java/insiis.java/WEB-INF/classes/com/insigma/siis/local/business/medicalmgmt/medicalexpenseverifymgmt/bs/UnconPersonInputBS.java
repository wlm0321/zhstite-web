/*    */ package WEB.com.insigma.siis.local.business.medicalmgmt.medicalexpenseverifymgmt.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalexpensesallocatemgmt.entity.Kcz1;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalexpenseverifymgmt.bs.UnconPersonInputDTO;
/*    */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*    */ import com.lbs.leaf.cp.util.SysUtil;
/*    */ import java.util.List;
/*    */ import org.hibernate.Query;
/*    */ 
/*    */ public class UnconPersonInputBS
/*    */   extends BSSupport
/*    */ {
/*    */   public void doSave(UnconPersonInputDTO upidto) throws NumberFormatException, AppException {
/* 18 */     HBSession sess = HBUtil.getHBSession();
/* 19 */     StringBuffer sql = new StringBuffer();
/* 20 */     sql.append("from Kcz1 a where a.aaz216=" + upidto.getAaz216());
/* 21 */     Query query = sess.createQuery(sql.toString());
/* 22 */     List<?> queryList = query.list();
/* 23 */     if (queryList.size() > 0) {
/* 24 */       throw new AppException("璇ョ粨绠楀彿:" + upidto.getAaz216() + "宸茬敵璇疯繃闈炲父瑙勶紒");
/*    */     }
/* 26 */     Kcz1 kcz1 = new Kcz1();
/* 27 */     kcz1.setEkz003(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_EKZ003"))));
/* 28 */     CopyIgnoreProperty.copy(upidto, kcz1);
/* 29 */     kcz1.setEaz002("0");
/* 30 */     kcz1.setEaz005("0");
/* 31 */     kcz1.setEaz006("1");
/* 32 */     kcz1.setEaz008("0");
/* 33 */     kcz1.setEkz025("0");
/* 34 */     kcz1.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 35 */     kcz1.setAae036(HBUtil.getSysdate());
/* 36 */     sess.save(kcz1);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\medicalexpenseverifymgmt\bs\UnconPersonInputBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
