/*    */ package WEB.com.insigma.siis.local.business.retireesocializemanage.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.comm.CommQueryBS;
/*    */ import com.insigma.odin.framework.comm.query.PageQueryData;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.odin.framework.util.BeanUtil;
/*    */ import com.insigma.siis.local.business.common.search.SearchDTO;
/*    */ import com.insigma.siis.local.business.oldage.bs.BenefitAdjustPolicySaveDTO;
/*    */ import com.insigma.siis.local.business.retireesocializemanage.entity.If05;
/*    */ import com.insigma.siis.local.module.retireesocializemanage.operationguidequery.OperationGuideQueryDTO;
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
/*    */ public class OperationGuideQueryBS
/*    */   extends BSSupport
/*    */ {
/*    */   public PageQueryData intelligentSearchOrgInfo(SearchDTO searchDTO) throws AppException {
/* 28 */     String sql = "select a.ifa040,a.ifa041,a.ifa042,a.ifa043 from If05 a order by a.ifa043 desc";
/* 29 */     CommQueryBS bs = new CommQueryBS();
/*    */     
/* 31 */     return bs.query(sql, "SQL", (Integer.valueOf(searchDTO.getStart()) == null) ? 0 : searchDTO.getStart(), searchDTO.getLimit());
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void savePolicy(OperationGuideQueryDTO dto) throws AppException {
/* 42 */     HBSession session = HBUtil.getHBSession();
/*    */     
/* 44 */     If05 if05 = new If05();
/* 45 */     BeanUtil.propertyCopy(dto, if05);
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 52 */     if (dto.getIfa040() == null) {
/* 53 */       if05.setIfa040(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_IFA040"))));
/* 54 */       session.save(if05);
/*    */     } else {
/* 56 */       session.update(if05);
/*    */     } 
/* 58 */     session.flush();
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void deletePolicy(BenefitAdjustPolicySaveDTO benefitAdjustPolicySaveDTO) throws AppException {
/* 69 */     HBSession sess = HBUtil.getHBSession();
/*    */     
/* 71 */     String hql = "from If05 ac where ac.ifa040=:ifa040";
/* 72 */     Query query = sess.createQuery(hql);
/* 73 */     query.setLong("ifa040", benefitAdjustPolicySaveDTO.getEae022().longValue());
/* 74 */     If05 if05 = (If05)query.uniqueResult();
/* 75 */     sess.delete(if05);
/* 76 */     sess.flush();
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\retireesocializemanage\bs\OperationGuideQueryBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
