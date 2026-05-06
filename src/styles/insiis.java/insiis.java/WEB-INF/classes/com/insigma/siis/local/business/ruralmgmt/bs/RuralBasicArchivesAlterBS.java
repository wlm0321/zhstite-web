/*    */ package WEB.com.insigma.siis.local.business.ruralmgmt.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac02;
/*    */ import com.insigma.siis.local.business.benefitpay.bs.ArchivesAlterEventBS;
/*    */ import com.insigma.siis.local.business.common.entity.Ac01;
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
/*    */ public class RuralBasicArchivesAlterBS
/*    */   extends ArchivesAlterEventBS
/*    */ {
/*    */   public Object loadEntity(Long aac001) {
/* 25 */     HBSession sess = HBUtil.getHBSession();
/* 26 */     String hql = "from Ac01 a where a.aac001=:aac001";
/* 27 */     Query query = sess.createQuery(hql);
/* 28 */     query.setLong("aac001", aac001.longValue());
/* 29 */     return query.uniqueResult();
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public Long loadAaz159(Long aac001) {
/* 36 */     HBSession sess = HBUtil.getHBSession();
/* 37 */     String hql = "from Ac02 a where a.aac001=:aac001 and a.aae140='14'";
/* 38 */     Query query = sess.createQuery(hql);
/* 39 */     query.setLong("aac001", aac001.longValue());
/* 40 */     Ac02 ac02 = (Ac02)query.uniqueResult();
/* 41 */     return ac02.getAaz159();
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void audit() throws AppException {
/* 52 */     HBSession sess = HBUtil.getHBSession();
/* 53 */     Ac01 ac01 = (Ac01)loadEntity(getArchivesAlterDTO().getAac001());
/* 54 */     setNewValue(ac01, "Ac01");
/* 55 */     sess.update(ac01);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\ruralmgmt\bs\RuralBasicArchivesAlterBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
