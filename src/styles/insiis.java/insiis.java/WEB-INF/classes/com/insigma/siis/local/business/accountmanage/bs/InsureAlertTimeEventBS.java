/*    */ package WEB.com.insigma.siis.local.business.accountmanage.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac02;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*    */ import com.insigma.siis.local.module.insuredmgmt.stopsixmonths.InsureAlertTimeDTO;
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
/*    */ public class InsureAlertTimeEventBS
/*    */   extends BSSupport
/*    */ {
/*    */   public Object save(InsureAlertTimeDTO dto) throws AppException {
/* 27 */     HBSession session = HBUtil.getHBSession();
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 33 */     Long aaz159 = dto.getAaz159();
/* 34 */     Query query_ac02 = session.createQuery("from Ac02 a where a.aaz159=:aaz159");
/* 35 */     query_ac02.setLong("aaz159", aaz159.longValue());
/* 36 */     List<Ac02> ac02Lst = query_ac02.list();
/* 37 */     if (ac02Lst != null && !ac02Lst.isEmpty()) {
/* 38 */       Ac02 ac02 = ac02Lst.get(0);
/* 39 */       ac02.setAac033(dto.getAac033());
/* 40 */       ac02.setAae206(dto.getAae206());
/* 41 */       ac02.setAae030(dto.getAae030c());
/* 42 */       ac02.setAab050(dto.getAae030c());
/* 43 */       session.update(ac02);
/*    */     } 
/*    */     
/* 46 */     Long aaz157 = dto.getAaz157();
/* 47 */     Query query_ac20 = session.createQuery("from Ac20 a where a.aaz157=:aaz157");
/* 48 */     query_ac20.setLong("aaz157", aaz157.longValue());
/* 49 */     List<Ac20> ac20Lst = query_ac20.list();
/* 50 */     if (ac20Lst != null && !ac20Lst.isEmpty()) {
/* 51 */       Ac20 ac20 = ac20Lst.get(0);
/* 52 */       ac20.setAae030(dto.getAae030j());
/* 53 */       session.update(ac20);
/*    */     } 
/*    */     
/* 56 */     return null;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\accountmanage\bs\InsureAlertTimeEventBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
