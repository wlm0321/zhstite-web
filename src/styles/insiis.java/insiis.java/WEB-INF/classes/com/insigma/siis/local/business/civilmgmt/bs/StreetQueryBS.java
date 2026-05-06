/*    */ package WEB.com.insigma.siis.local.business.civilmgmt.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*    */ import com.insigma.siis.local.module.civilmgmt.streetquery.InComeInfoDTO;
/*    */ import java.util.HashMap;
/*    */ import java.util.Iterator;
/*    */ import java.util.Vector;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class StreetQueryBS
/*    */   extends BSSupport
/*    */ {
/*    */   public InComeInfoDTO getinfo(String aac001) throws AppException {
/* 23 */     InComeInfoDTO incomeInfoDTO = new InComeInfoDTO();
/* 24 */     String sql = "select decode(count(1),0,0,1) as a1,0 as b1,0 as c1  from Ac01 a,Ac60 b  where a.aac001 = b.aac001 and  b.aae116 =0  and exists(select 1 from ac61 c where b.aac001 = c.aac001 and c.AAE042 is null and b.aac001=" + 
/* 25 */       aac001 + ")";
/* 26 */     HBSession sess = HBUtil.getHBSession();
/* 27 */     CommonQueryBS query1 = new CommonQueryBS();
/* 28 */     query1.setConnection(sess.connection());
/* 29 */     query1.setQuerySQL(sql.toString());
/* 30 */     Vector<?> vector = query1.query();
/* 31 */     Iterator<?> iterator = vector.iterator();
/*    */     
/* 33 */     while (iterator.hasNext()) {
/* 34 */       HashMap hashMap = (HashMap)iterator.next();
/*    */     }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 42 */     return incomeInfoDTO;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\civilmgmt\bs\StreetQueryBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
