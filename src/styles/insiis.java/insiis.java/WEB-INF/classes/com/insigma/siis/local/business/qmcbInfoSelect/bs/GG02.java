/*    */ package WEB.com.insigma.siis.local.business.qmcbInfoSelect.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.qmcbInfoSelect.entity.Gg02;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class GG02
/*    */ {
/*    */   public void add(Gg02 gg02) {
/* 14 */     HBSession sess = HBUtil.getHBSession();
/* 15 */     sess.save(gg02);
/* 16 */     sess.flush();
/*    */   }
/*    */   public List<String> sele2(String opseno) {
/* 19 */     HBSession sess = HBUtil.getHBSession();
/* 20 */     List<String> li = sess.createSQLQuery("select a.msg from gg02 a, operationaudit b where a.opseno=b.auopseno and b.opseno in(" + opseno + ")").list();
/* 21 */     return li;
/*    */   }
/*    */   public List<String> sele(String opesno) {
/* 24 */     HBSession sess = HBUtil.getHBSession();
/* 25 */     List<String> li = sess.createSQLQuery("select a.msg from gg02 a where a.opseno in(" + opesno + ")").list();
/* 26 */     return li;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\qmcbInfoSelect\bs\GG02.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
