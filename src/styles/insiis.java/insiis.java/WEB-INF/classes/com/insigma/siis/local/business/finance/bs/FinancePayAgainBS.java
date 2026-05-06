/*    */ package WEB.com.insigma.siis.local.business.finance.bs;
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.odin.framework.util.BeanUtil;
/*    */ import com.insigma.siis.local.business.finance.bs.FinancePayDTO;
/*    */ import com.insigma.siis.local.business.finance.bs.PerBankAccountDTO;
/*    */ import com.insigma.siis.local.business.finance.entity.Adf7;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalorganizationmgmt.entity.Kc54;
/*    */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ import org.hibernate.Query;
/*    */ 
/*    */ public class FinancePayAgainBS extends BSSupport {
/*    */   public List<FinancePayDTO> queryPayInfo(String vouno, Long begin, Long end) throws AppException {
/* 18 */     HBSession sess = HBUtil.getHBSession();
/* 19 */     Query query = sess.createQuery("select a from Adf7 a where  a.vouno=:vouno  and to_char(a.transdate, 'yyyymmdd') between :begin and :end");
/*    */     
/* 21 */     query.setString("vouno", vouno);
/* 22 */     query.setLong("begin", begin.longValue());
/* 23 */     query.setLong("end", end.longValue());
/*    */ 
/*    */     
/* 26 */     List<Adf7> listAdf7 = query.list();
/* 27 */     List<FinancePayDTO> list = new ArrayList<FinancePayDTO>();
/*    */     
/* 29 */     for (Adf7 i : listAdf7) {
/* 30 */       FinancePayDTO dto = new FinancePayDTO();
/* 31 */       BeanUtil.propertyCopy(i, dto);
/* 32 */       list.add(dto);
/*    */     } 
/* 34 */     return list;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public PerBankAccountDTO getPerBankAccountDTO(Long aac001, String aaa082) throws AppException {
/* 46 */     if (aac001 == null || aac001.longValue() == 0L) {
/* 47 */       throw new AppException("浜哄憳ID涓嶈兘涓虹┖");
/*    */     }
/* 49 */     HBSession session = HBUtil.getHBSession();
/* 50 */     Query query = session.createQuery("select a from Kc54 a where a.aac001 =:aac001 and a.eaz050 in ('1','2') order by a.eaz050");
/* 51 */     query.setLong("aac001", aac001.longValue());
/* 52 */     List<Kc54> list = query.list();
/* 53 */     PerBankAccountDTO dto = null;
/* 54 */     if (list != null && list.size() > 0) {
/* 55 */       dto = new PerBankAccountDTO();
/* 56 */       CopyIgnoreProperty.copy(list.get(0), dto);
/*    */     } 
/* 58 */     return dto;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\finance\bs\FinancePayAgainBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
