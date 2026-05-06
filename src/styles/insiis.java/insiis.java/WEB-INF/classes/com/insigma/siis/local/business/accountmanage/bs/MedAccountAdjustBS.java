/*    */ package WEB.com.insigma.siis.local.business.accountmanage.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.accountmanage.bs.MedAccountAdjustDTO;
/*    */ import java.util.Iterator;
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
/*    */ 
/*    */ public class MedAccountAdjustBS
/*    */ {
/*    */   public MedAccountAdjustDTO getPersonInfo(Long aac001) throws AppException {
/* 26 */     HBSession session = HBUtil.getHBSession();
/* 27 */     Query query = session.createQuery("select a.aac003,a.aac001,b.aaz001,c.aab001,d.aab004 from Ac01 a ,Ac20 b,Ab01 c ,Ae10 d where a.aac001=b.aac001 and b.aaz001=c.aaz001 and c.aaz001=d.aaz001 and a.aac001=:aac001");
/*    */ 
/*    */     
/* 30 */     query.setLong("aac001", aac001.longValue());
/* 31 */     Iterator<?> iterator = query.iterate();
/* 32 */     MedAccountAdjustDTO dto = new MedAccountAdjustDTO();
/* 33 */     while (iterator.hasNext()) {
/* 34 */       Object[] obj = (Object[])iterator.next();
/* 35 */       dto.setAac003((String)obj[0]);
/* 36 */       dto.setAac001((Long)obj[1]);
/* 37 */       dto.setAaz001((Long)obj[2]);
/* 38 */       dto.setEab001((String)obj[3]);
/* 39 */       dto.setAab004((String)obj[4]);
/*    */     } 
/* 41 */     return dto;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\accountmanage\bs\MedAccountAdjustBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
