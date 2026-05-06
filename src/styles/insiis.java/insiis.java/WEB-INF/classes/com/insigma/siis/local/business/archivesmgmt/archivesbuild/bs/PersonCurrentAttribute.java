/*    */ package WEB.com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac10;
/*    */ import java.util.List;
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
/*    */ public class PersonCurrentAttribute
/*    */   extends BSSupport
/*    */ {
/*    */   public String getPersonAttribute(Long aac001, String aac155) throws AppException {
/* 38 */     HBSession session = HBUtil.getHBSession();
/* 39 */     Query query = session
/* 40 */       .createQuery("from Ac10 a where a.aac001=:aac001 and a.aac155=:aac155");
/* 41 */     query.setLong("aac001", aac001.longValue());
/* 42 */     query.setString("aac155", aac155);
/* 43 */     List<Ac10> list = query.list();
/* 44 */     if (list.size() <= 0) {
/* 45 */       throw new AppException("鍙栧緱浜哄憳褰撳墠灞炴€уけ璐?");
/*    */     }
/* 47 */     return ((Ac10)list.get(0)).getAac156();
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\archivesmgmt\archivesbuild\bs\PersonCurrentAttribute.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
