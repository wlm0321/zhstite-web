/*    */ package WEB.com.insigma.siis.local.business.finance.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.common.bs.SingleTableParameterMaintainBS;
/*    */ import com.insigma.siis.local.business.finance.bs.CertificateMappingAccountDTO;
/*    */ import com.insigma.siis.local.business.finance.entity.Ad21;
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
/*    */ public class CertificateMappingAccountBS
/*    */   extends SingleTableParameterMaintainBS<Ad21>
/*    */ {
/*    */   public CertificateMappingAccountDTO load(Long ead171) throws AppException {
/* 28 */     HBSession session = HBUtil.getHBSession();
/* 29 */     Ad21 ad21 = (Ad21)session.get(Ad21.class, ead171);
/* 30 */     if (ad21 == null) {
/* 31 */       throw new AppException("涓嶅瓨鍦ㄥ嚟璇佺敓鎴愯处濂楄鍒欏弬鏁颁俊鎭?);
/*    */     }
/* 33 */     CertificateMappingAccountDTO dto = new CertificateMappingAccountDTO();
/* 34 */     CopyIgnoreProperty.copy(ad21, dto);
/* 35 */     return dto;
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
/*    */   public boolean gemination(String aaa121, String ead172, Long ead014) throws AppException {
/* 47 */     HBSession session = HBUtil.getHBSession();
/* 48 */     Query query = session.createQuery("select count(a.ead171) from Ad21 a  where a.aaa121 =:aaa121 and a.ead172 =:ead172 and a.ead014 =:ead014");
/*    */     
/* 50 */     query.setString("aaa121", aaa121);
/* 51 */     query.setString("ead172", ead172);
/* 52 */     query.setLong("ead014", ead014.longValue());
/* 53 */     if (((Long)query.uniqueResult()).longValue() > 0L) {
/* 54 */       return true;
/*    */     }
/* 56 */     return false;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\finance\bs\CertificateMappingAccountBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
