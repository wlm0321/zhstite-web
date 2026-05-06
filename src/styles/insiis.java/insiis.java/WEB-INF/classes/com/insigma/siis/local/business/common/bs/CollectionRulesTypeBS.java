/*    */ package WEB.com.insigma.siis.local.business.common.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.common.entity.Aa05;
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
/*    */ public class CollectionRulesTypeBS
/*    */   extends BSSupport
/*    */ {
/*    */   public List<Aa05> getCollectionRulesType(String aae140) throws AppException {
/* 25 */     HBSession sess = HBUtil.getHBSession();
/* 26 */     String sql = "from Aa05 a";
/* 27 */     if (!"".equalsIgnoreCase(aae140) && aae140 != null)
/* 28 */       sql = String.valueOf(sql) + " where a.aae140='" + aae140 + "'"; 
/* 29 */     Query query = sess.createQuery(sql);
/* 30 */     List<Aa05> list_aa05 = query.list();
/* 31 */     if (list_aa05.size() <= 0)
/* 32 */       throw new AppException("涓嶅瓨鍦ㄦ闄╃鐨勫緛缂磋鍒欏弬鏁?); 
/* 33 */     return list_aa05;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public String getSpecialLogo(Long aaz289) throws AppException {
/* 40 */     HBSession sess = HBUtil.getHBSession();
/* 41 */     Query query = sess.createQuery("from Aa05 a where a.aaz289=:aaz289");
/* 42 */     query.setLong("aaz289", aaz289.longValue());
/* 43 */     List<Aa05> list_aa05 = query.list();
/* 44 */     String ezd001 = ((Aa05)list_aa05.get(0)).getEzd001();
/* 45 */     return ezd001;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\common\bs\CollectionRulesTypeBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
