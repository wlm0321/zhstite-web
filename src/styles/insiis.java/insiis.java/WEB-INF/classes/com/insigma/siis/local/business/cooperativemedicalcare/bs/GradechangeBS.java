/*    */ package WEB.com.insigma.siis.local.business.cooperativemedicalcare.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*    */ import com.insigma.siis.local.business.common.entity.Ab01;
/*    */ import com.insigma.siis.local.business.common.entity.Ac01;
/*    */ import com.insigma.siis.local.business.common.entity.Ae10;
/*    */ import com.insigma.siis.local.business.cooperativemedicalcare.bs.GradechangeDTO;
/*    */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*    */ import java.util.List;
/*    */ import org.hibernate.Query;
/*    */ 
/*    */ public class GradechangeBS extends BSSupport {
/*    */   public GradechangeDTO checkJoinInsurance(Long aac001) throws AppException {
/* 18 */     HBSession sess = HBUtil.getHBSession();
/* 19 */     GradechangeDTO dto = new GradechangeDTO();
/*    */     
/* 21 */     Query query = sess.createQuery("from Ac01 a where a.aac001=:aac001");
/* 22 */     query.setLong("aac001", aac001.longValue());
/* 23 */     List<Ac01> ac01Lst = query.list();
/* 24 */     Ac01 ac01 = ac01Lst.get(0);
/* 25 */     CopyIgnoreProperty.copy(ac01, dto);
/*    */     
/* 27 */     Query query1 = sess.createQuery("from Ac20 a where a.aac001=:aac001 and aae140='25'");
/* 28 */     query1.setLong("aac001", aac001.longValue());
/* 29 */     List<Ac20> ac20Lst = query1.list();
/* 30 */     Ac20 ac20 = ac20Lst.get(0);
/* 31 */     CopyIgnoreProperty.copy(ac20, dto);
/*    */     
/* 33 */     Query query2 = sess.createQuery("from Ab01 a where a.aaz001=:aaz001");
/* 34 */     query2.setLong("aaz001", dto.getAaz001().longValue());
/* 35 */     List<Ab01> ab01Lst = query2.list();
/* 36 */     Ab01 ab01 = ab01Lst.get(0);
/* 37 */     CopyIgnoreProperty.copy(ab01, dto);
/*    */     
/* 39 */     Query query3 = sess.createQuery("from Ae10 a where a.aaz001=:aaz001");
/* 40 */     query3.setLong("aaz001", dto.getAaz001().longValue());
/* 41 */     List<Ae10> ae10Lst = query3.list();
/* 42 */     Ae10 ae10 = ae10Lst.get(0);
/* 43 */     CopyIgnoreProperty.copy(ae10, dto);
/*    */     
/* 45 */     return dto;
/*    */   }
/*    */ 
/*    */   
/*    */   public Object save(Long aac001) throws AppException {
/* 50 */     HBSession sess = HBUtil.getHBSession();
/* 51 */     String hql_ac20 = "from Ac20 a where a.aac001=:aac001 and a.aae140='25'";
/* 52 */     Query query_ac20 = sess.createQuery(hql_ac20);
/* 53 */     query_ac20.setLong("aac001", aac001.longValue());
/* 54 */     List<Ac20> list_ac20 = query_ac20.list();
/* 55 */     for (Ac20 ac20 : list_ac20) {
/* 56 */       ac20.setAaz289(Long.valueOf(2504L));
/* 57 */       sess.update(ac20);
/*    */     } 
/* 59 */     return null;
/*    */   }
/*    */   
/*    */   public void load(Long aaz308) throws AppException {}
/*    */   
/*    */   public void audit() throws AppException {}
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\cooperativemedicalcare\bs\GradechangeBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
