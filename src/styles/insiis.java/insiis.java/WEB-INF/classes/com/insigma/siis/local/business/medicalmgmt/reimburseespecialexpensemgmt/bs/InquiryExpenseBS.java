/*    */ package WEB.com.insigma.siis.local.business.medicalmgmt.reimburseespecialexpensemgmt.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalexpenseverifymgmt.entity.Kcz6;
/*    */ import com.insigma.siis.local.module.medicalmgmt.inquiryexpense.InquiryExpenseDTO;
/*    */ import com.insigma.siis.local.util.CopyEventBeanExtends;
/*    */ import com.lbs.leaf.cp.util.SysUtil;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class InquiryExpenseBS
/*    */   extends BSSupport
/*    */ {
/*    */   public InquiryExpenseDTO getPersonInquiryInfo(InquiryExpenseDTO dto) throws AppException {
/* 23 */     HBSession sess = HBUtil.getHBSession();
/* 24 */     InquiryExpenseDTO rdto = null;
/* 25 */     String hql = " from Kcz6 where 1=1";
/* 26 */     if (dto.getAac001() != null && dto.getAac001().longValue() > 0L) {
/* 27 */       hql = String.valueOf(hql) + " and aac001=" + dto.getAac001();
/*    */     }
/* 29 */     if (dto.getEkc001() != null && dto.getEkc001().longValue() > 0L) {
/* 30 */       hql = String.valueOf(hql) + " and ekc001=" + dto.getEkc001();
/*    */     }
/* 32 */     if (dto.getEaz032() != null && dto.getEaz032().longValue() > 0L) {
/* 33 */       hql = String.valueOf(hql) + " and eaz032=" + dto.getEaz032();
/*    */     }
/*    */     
/* 36 */     List<Kcz6> kcz6list = sess.createQuery(hql).list();
/* 37 */     if (kcz6list.size() > 0) {
/* 38 */       rdto = new InquiryExpenseDTO();
/* 39 */       CopyEventBeanExtends.copy(kcz6list.get(0), rdto);
/*    */     } 
/* 41 */     return rdto;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(InquiryExpenseDTO dto) throws AppException {
/* 50 */     HBSession sess = HBUtil.getHBSession();
/* 51 */     Kcz6 kcz6 = new Kcz6();
/* 52 */     CopyEventBeanExtends.copy(dto, kcz6);
/* 53 */     if (kcz6.getEaz032() == null || kcz6.getEaz032().longValue() <= 0L) {
/* 54 */       kcz6.setEaz032(Long.valueOf(HBUtil.getSequence("SQ_EAZ032")));
/* 55 */       kcz6.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 56 */       kcz6.setAae036(HBUtil.getSysdate());
/*    */     } 
/* 58 */     if (kcz6.getAae016().equals("1")) {
/* 59 */       kcz6.setAae014(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 60 */       kcz6.setAae015(HBUtil.getSysdate());
/*    */     } 
/* 62 */     sess.saveOrUpdate(kcz6);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\reimburseespecialexpensemgmt\bs\InquiryExpenseBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
