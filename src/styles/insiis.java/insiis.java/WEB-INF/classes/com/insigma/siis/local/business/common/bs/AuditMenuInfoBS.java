/*    */ package WEB.com.insigma.siis.local.business.common.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.common.entity.Ea08;
/*    */ import java.util.List;
/*    */ import org.hibernate.Query;
/*    */ 
/*    */ 
/*    */ public class AuditMenuInfoBS
/*    */ {
/*    */   public List<Ea08> QueryInfo(String parent, String aaa116) {
/* 13 */     HBSession sess = HBUtil.getHBSession();
/* 14 */     Query query = sess.createQuery("from Ea08 a where a.parent='" + parent + "' and a.aaa116='" + aaa116 + "' order by orderno");
/* 15 */     List<Ea08> list = query.list();
/* 16 */     return list;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\common\bs\AuditMenuInfoBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
