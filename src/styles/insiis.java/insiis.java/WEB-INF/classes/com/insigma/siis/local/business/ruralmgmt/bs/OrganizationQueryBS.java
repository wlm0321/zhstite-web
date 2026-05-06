/*    */ package WEB.com.insigma.siis.local.business.ruralmgmt.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*    */ import com.insigma.siis.local.business.ruralmgmt.bs.OrganizationQueryDTO;
/*    */ import com.insigma.siis.local.util.CopyIgnoreProperty;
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
/*    */ 
/*    */ 
/*    */ 
/*    */ public class OrganizationQueryBS
/*    */   extends BSSupport
/*    */ {
/*    */   public OrganizationQueryDTO loadBasicMessage(Long aaz001) throws AppException {
/* 27 */     HBSession sess = HBUtil.getHBSession();
/*    */     
/* 29 */     String hql = "select a.eab001,b.aae044,a.aab019,a.aab020,c.aaz313,a.aab030,b.aae004,b.aae005,b.aae006 from ab01 a,ae10 b,ab03 c where a.aaz001=" + 
/*    */       
/* 31 */       aaz001 + " and a.aaz001=b.aaz001 and a.aaz001=c.aaz001 and a.eab014='4' " + 
/*    */       
/* 33 */       "order by a.eab001";
/*    */     
/* 35 */     CommonQueryBS query = new CommonQueryBS();
/* 36 */     query.setConnection(sess.connection());
/* 37 */     query.setQuerySQL(hql);
/* 38 */     Vector<?> vector = query.query();
/* 39 */     Iterator<?> iterator = vector.iterator();
/*    */     
/* 41 */     OrganizationQueryDTO dto = new OrganizationQueryDTO();
/*    */     
/* 43 */     if (iterator.hasNext()) {
/* 44 */       HashMap tmp = (HashMap)iterator.next();
/* 45 */       CopyIgnoreProperty.copyHashMap(tmp, dto);
/*    */     } 
/*    */     
/* 48 */     return dto;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\ruralmgmt\bs\OrganizationQueryBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
