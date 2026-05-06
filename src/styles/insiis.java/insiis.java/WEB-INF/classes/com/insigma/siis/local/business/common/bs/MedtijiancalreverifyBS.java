/*    */ package WEB.com.insigma.siis.local.business.common.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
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
/*    */ 
/*    */ 
/*    */ public class MedtijiancalreverifyBS
/*    */   extends BSSupport
/*    */ {
/*    */   public List<?> queryByRetype(String eke054, String aae016, String aac001, String akc021) throws AppException {
/* 27 */     HBSession sess = HBUtil.getHBSession();
/* 28 */     StringBuffer sql = new StringBuffer();
/* 29 */     sql.append("select a.eac001,a.aac003,k.akc021,k.eke083,k.eke084,k.aaz308,k.aaz002,k.aac001 from Ac01 a,Kcid k where a.aac001 = k.aac001 and k.akc021 like '4%'");
/*    */     
/* 31 */     if (!eke054.equals("")) {
/* 32 */       sql.append("  and k.eke054 = '" + eke054 + "'");
/*    */     }
/* 34 */     if (!aae016.equals("")) {
/* 35 */       sql.append("  and k.aae016 = '" + aae016 + "'");
/*    */     }
/* 37 */     if (!aac001.equals(""))
/*    */     {
/*    */       
/* 40 */       sql.append(" and k.aac001 = '" + aac001 + "'");
/*    */     }
/* 42 */     if (!akc021.equals(""))
/*    */     {
/*    */       
/* 45 */       sql.append(" and k.akc021 = '" + akc021 + "'");
/*    */     }
/*    */     
/* 48 */     Query query = sess.createQuery(sql.toString());
/* 49 */     List<?> queryList = query.list();
/* 50 */     if (queryList.size() < 0) {
/* 51 */       throw new AppException("娌℃湁淇℃伅锛?);
/*    */     }
/* 53 */     return queryList;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\common\bs\MedtijiancalreverifyBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
