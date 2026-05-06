/*    */ package WEB.com.insigma.siis.local.business.finance.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.common.bs.SingleTableParameterMaintainBS;
/*    */ import com.insigma.siis.local.business.finance.bs.ChequeUseDTO;
/*    */ import com.insigma.siis.local.business.finance.entity.Ad20;
/*    */ import com.insigma.siis.local.util.CopyIgnoreProperty;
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
/*    */ public class ChequeUseBS
/*    */   extends SingleTableParameterMaintainBS<Ad20>
/*    */ {
/*    */   public ChequeUseDTO load(Long ead133) throws AppException {
/* 27 */     HBSession session = HBUtil.getHBSession();
/* 28 */     Ad20 ad20 = (Ad20)session.get(Ad20.class, ead133);
/* 29 */     if (ad20 == null) {
/* 30 */       throw new AppException("涓嶅瓨鍦ㄦ敮绁ㄧ敤閫斾俊鎭?);
/*    */     }
/* 32 */     ChequeUseDTO dto = new ChequeUseDTO();
/* 33 */     CopyIgnoreProperty.copy(ad20, dto);
/* 34 */     return dto;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public boolean gemination(String aaa121, String eaz056) throws AppException {
/* 45 */     HBSession session = HBUtil.getHBSession();
/* 46 */     Query query = session.createQuery("select count(a.ead133) from Ad20 a where a.aaa121 =:aaa121 and a.eaz056 =:eaz056");
/* 47 */     query.setString("aaa121", aaa121);
/* 48 */     query.setString("eaz056", eaz056);
/* 49 */     if (((Long)query.uniqueResult()).longValue() > 0L) {
/* 50 */       return true;
/*    */     }
/* 52 */     return false;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\finance\bs\ChequeUseBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
