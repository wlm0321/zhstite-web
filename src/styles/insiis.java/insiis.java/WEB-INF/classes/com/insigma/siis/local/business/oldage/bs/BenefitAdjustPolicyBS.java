/*    */ package WEB.com.insigma.siis.local.business.oldage.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.comm.CommQueryBS;
/*    */ import com.insigma.odin.framework.comm.query.PageQueryData;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.odin.framework.util.BeanUtil;
/*    */ import com.insigma.siis.local.business.benefitpay.entity.Ace1;
/*    */ import com.insigma.siis.local.business.common.search.SearchDTO;
/*    */ import com.insigma.siis.local.business.oldage.bs.BenefitAdjustPolicySaveDTO;
/*    */ import com.insigma.siis.local.common.IEvent;
/*    */ import org.hibernate.Query;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class BenefitAdjustPolicyBS
/*    */   extends BSSupport
/*    */   implements IEvent
/*    */ {
/*    */   public PageQueryData intelligentSearchOrgInfo(SearchDTO searchDTO) throws AppException {
/* 25 */     String sql = "select a.eae022,a.eae023,a.eae024,a.eae025 from Ace1 a order by a.eae025 desc";
/* 26 */     CommQueryBS bs = new CommQueryBS();
/*    */     
/* 28 */     return bs.query(sql, "SQL", (Integer.valueOf(searchDTO.getStart()) == null) ? 0 : searchDTO.getStart(), searchDTO.getLimit());
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void savePolicy(BenefitAdjustPolicySaveDTO benefitAdjustPolicySaveDTO) throws AppException {
/* 39 */     HBSession session = HBUtil.getHBSession();
/*    */     
/* 41 */     Ace1 ace1 = new Ace1();
/* 42 */     BeanUtil.propertyCopy(benefitAdjustPolicySaveDTO, ace1);
/*    */     
/* 44 */     if (benefitAdjustPolicySaveDTO.getEae022() == null) {
/* 45 */       ace1.setEae022(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_EAE022"))));
/* 46 */       session.save(ace1);
/*    */     } else {
/* 48 */       session.update(ace1);
/*    */     } 
/* 50 */     session.flush();
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void deletePolicy(BenefitAdjustPolicySaveDTO benefitAdjustPolicySaveDTO) throws AppException {
/* 60 */     HBSession sess = HBUtil.getHBSession();
/*    */     
/* 62 */     String hql = "from Ace1 ac where ac.eae022=:eae022";
/* 63 */     Query query = sess.createQuery(hql);
/* 64 */     query.setLong("eae022", benefitAdjustPolicySaveDTO.getEae022().longValue());
/* 65 */     Ace1 ace1 = (Ace1)query.uniqueResult();
/* 66 */     sess.delete(ace1);
/* 67 */     sess.flush();
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void audit() throws AppException {}
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void load(Long aaz308) throws AppException {}
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public Object save() throws AppException {
/* 84 */     return null;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\oldage\bs\BenefitAdjustPolicyBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
