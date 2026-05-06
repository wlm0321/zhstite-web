/*    */ package WEB.com.insigma.siis.local.business.fundcollect.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ArchiveregDTO;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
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
/*    */ public class Before2008MedBS
/*    */   extends BSSupport
/*    */ {
/*    */   public ArchiveregDTO getMedInsInf(Long aac001, Long aaz001) throws AppException {
/* 28 */     HBSession sess = HBUtil.getHBSession();
/* 29 */     Query query_ac20 = sess.createQuery("from Ac20 a where a.aac001=:aac001 and a.aaz001=:aaz001 and a.aac031=:aac031 and aae140=:aae140");
/* 30 */     query_ac20.setLong("aac001", aac001.longValue());
/* 31 */     query_ac20.setLong("aaz001", aaz001.longValue());
/* 32 */     query_ac20.setString("aac031", "1");
/* 33 */     query_ac20.setString("aae140", "20");
/* 34 */     List<Ac20> ac20Lst = query_ac20.list();
/* 35 */     if (ac20Lst.size() <= 0) {
/* 36 */       throw new AppException("璇ヤ汉鍛樻湭鍦ㄨ鍗曚綅涓嬪弬鍔犲熀鏈尰鐤楅櫓绉?);
/*    */     }
/* 38 */     ArchiveregDTO archiveregDTO = new ArchiveregDTO();
/* 39 */     Ac20 ac20 = ac20Lst.get(0);
/* 40 */     archiveregDTO.setAae140(ac20.getAae140());
/*    */ 
/*    */ 
/*    */     
/* 44 */     archiveregDTO.setAaz157(ac20.getAaz157().toString());
/* 45 */     archiveregDTO.setAaz159(ac20.getAaz159().toString());
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 54 */     return archiveregDTO;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\fundcollect\bs\Before2008MedBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
