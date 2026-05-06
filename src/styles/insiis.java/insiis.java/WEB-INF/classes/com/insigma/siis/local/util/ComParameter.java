/*    */ package WEB.com.insigma.siis.local.util;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.common.entity.Aa01;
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
/*    */ public class ComParameter
/*    */ {
/*    */   public static Aa01 getAa01(String aaa001) throws AppException {
/* 22 */     Aa01 aa01 = new Aa01();
/* 23 */     HBSession session = HBUtil.getHBSession();
/* 24 */     Query query = session.createQuery(" from Aa01 where aaa001 =:aaa001");
/* 25 */     query.setString("aaa001", aaa001);
/* 26 */     aa01 = (Aa01)query.uniqueResult();
/* 27 */     if (aa01 == null) {
/* 28 */       throw new AppException("娌℃湁瀵瑰簲鍙傛暟锛?);
/*    */     }
/*    */     
/* 31 */     return aa01;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\loca\\util\ComParameter.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
