/*    */ package WEB.com.insigma.siis.local.business.cooperativemedicalcare.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.fundcollect.entity.Ac43;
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
/*    */ public class HZYLPublicBS
/*    */   extends BSSupport
/*    */ {
/*    */   public boolean opinionExistsAc45(Long aac001) throws AppException {
/* 24 */     HBSession sess = HBUtil.getHBSession();
/* 25 */     Query queryAc43 = sess.createQuery(" from Ac43 where aac001=:aac001 and aae140='25' and Substr(aae003,0,4)=to_char(to_number(to_char(sysdate,'yyyy'))+0) and eac002='0' and aae058>0 ");
/* 26 */     queryAc43.setLong("aac001", aac001.longValue());
/* 27 */     List<Ac43> ac43List = queryAc43.list();
/* 28 */     if (ac43List.size() > 0) {
/* 29 */       return true;
/*    */     }
/* 31 */     return false;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\cooperativemedicalcare\bs\HZYLPublicBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
