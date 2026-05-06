/*    */ package WEB.com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ArchiveregDTO;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac02;
/*    */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*    */ import java.util.ArrayList;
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
/*    */ public class PersonInsuranceBS
/*    */   extends BSSupport
/*    */ {
/*    */   public List<ArchiveregDTO.ArchiveInsurePara> getPersonnelInsuranceInfo(Long aac001) throws AppException {
/* 28 */     HBSession sess = HBUtil.getHBSession();
/* 29 */     List<ArchiveregDTO.ArchiveInsurePara> insureLst = new ArrayList<ArchiveregDTO.ArchiveInsurePara>();
/* 30 */     ArchiveregDTO dto = new ArchiveregDTO();
/* 31 */     Query query_ac02 = sess
/* 32 */       .createQuery("from Ac02 a where a.aac001=:aac001 and a.aac008='1' and a.aae140 in('10','11')");
/* 33 */     query_ac02.setLong("aac001", aac001.longValue());
/* 34 */     List<Ac02> ac02Lst = query_ac02.list();
/* 35 */     if (ac02Lst == null || ac02Lst.isEmpty()) {
/* 36 */       throw new AppException("鍏昏€佷繚闄╀笉鏄甯稿弬淇濓紒");
/*    */     }
/* 38 */     for (int i = 0; i < ac02Lst.size(); i++) {
/* 39 */       dto.getClass(); ArchiveregDTO.ArchiveInsurePara p = new ArchiveregDTO.ArchiveInsurePara(dto);
/* 40 */       CopyIgnoreProperty.copy(ac02Lst.get(i), p);
/* 41 */       insureLst.add(p);
/*    */     } 
/* 43 */     return insureLst;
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
/*    */ 
/*    */ 
/*    */   
/*    */   public List<ArchiveregDTO.ArchiveInsurePara> getPersonnelInsurance(Long aac001, String aae140) throws AppException {
/* 58 */     HBSession sess = HBUtil.getHBSession();
/* 59 */     List<ArchiveregDTO.ArchiveInsurePara> insureLst = new ArrayList<ArchiveregDTO.ArchiveInsurePara>();
/* 60 */     ArchiveregDTO dto = new ArchiveregDTO();
/* 61 */     Query query_ac02 = sess
/* 62 */       .createQuery("from Ac02 a where a.aac001=:aac001 and a.aac008='1' and a.aae140=:aae140");
/* 63 */     query_ac02.setLong("aac001", aac001.longValue());
/* 64 */     query_ac02.setString("aae140", aae140);
/* 65 */     List<Ac02> ac02Lst = query_ac02.list();
/* 66 */     if (ac02Lst == null || ac02Lst.isEmpty()) {
/* 67 */       throw new AppException("鍏昏€佷繚闄╀笉鏄甯稿弬淇濓紒");
/*    */     }
/* 69 */     for (int i = 0; i < ac02Lst.size(); i++) {
/* 70 */       dto.getClass(); ArchiveregDTO.ArchiveInsurePara p = new ArchiveregDTO.ArchiveInsurePara(dto);
/* 71 */       CopyIgnoreProperty.copy(ac02Lst.get(i), p);
/* 72 */       insureLst.add(p);
/*    */     } 
/* 74 */     return insureLst;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\archivesmgmt\archivesbuild\bs\PersonInsuranceBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
