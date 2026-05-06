/*    */ package WEB.com.insigma.siis.local.business.finance.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.common.bs.SingleTableParameterMaintainBS;
/*    */ import com.insigma.siis.local.business.finance.bs.FinanceInterfaceMaintenanceDTO;
/*    */ import com.insigma.siis.local.business.finance.entity.Ad01;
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
/*    */ 
/*    */ public class FinanceInterfaceMaintenanceBS
/*    */   extends SingleTableParameterMaintainBS<Ad01>
/*    */ {
/*    */   public FinanceInterfaceMaintenanceDTO load(Long ead002) throws AppException {
/* 28 */     HBSession session = HBUtil.getHBSession();
/* 29 */     Ad01 ad01 = (Ad01)session.get(Ad01.class, ead002);
/* 30 */     if (ad01 == null)
/* 31 */       throw new AppException("涓嶅瓨鍦ㄨ储鍔′笟鍔℃帴鍙ｅ弬鏁颁俊鎭?); 
/* 32 */     FinanceInterfaceMaintenanceDTO dto = new FinanceInterfaceMaintenanceDTO();
/* 33 */     CopyIgnoreProperty.copy(ad01, dto);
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
/*    */   
/*    */   public boolean gemination(String aaa121, String ead019, String aae100) throws AppException {
/* 46 */     HBSession session = HBUtil.getHBSession();
/* 47 */     Query query = session.createQuery("select count(a.ead002) from Ad01 a where a.aaa121 =:aaa121 and (a.ead019 =:ead019 or a.ead019 <> '' or a.ead019 is not null) and a.aae100 =:aae100");
/* 48 */     query.setString("aaa121", aaa121);
/* 49 */     query.setString("ead019", ead019);
/* 50 */     query.setString("aae100", aae100);
/* 51 */     if (((Long)query.uniqueResult()).longValue() > 0L) {
/* 52 */       return true;
/*    */     }
/* 54 */     return false;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\finance\bs\FinanceInterfaceMaintenanceBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
