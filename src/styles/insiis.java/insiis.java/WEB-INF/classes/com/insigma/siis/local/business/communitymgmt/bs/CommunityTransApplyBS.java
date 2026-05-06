/*    */ package WEB.com.insigma.siis.local.business.communitymgmt.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.ArchivesCommonBS;
/*    */ import com.insigma.siis.local.business.common.entity.Aa10;
/*    */ import com.insigma.siis.local.business.communitymgmt.bs.CommunityTransDTO;
/*    */ import com.insigma.siis.local.business.communitymgmt.entity.Ac98;
/*    */ import com.insigma.siis.local.business.ruralmedmgmt.entity.Ac06;
/*    */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*    */ import com.lbs.leaf.cp.util.SysUtil;
/*    */ import java.util.List;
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
/*    */ public class CommunityTransApplyBS
/*    */   extends BSSupport
/*    */ {
/*    */   public CommunityTransDTO getTransPersonInfo(Long aac001) throws AppException {
/* 29 */     String hql = " from Ac06 a where a.aae135=(select b.aae135 from Ac01 b where b.aac001=" + 
/* 30 */       aac001 + ")";
/*    */     
/* 32 */     List<Ac06> ac06Lst = ArchivesCommonBS.getQueryInfoByManulHQL(hql);
/* 33 */     CommunityTransDTO dto = null;
/* 34 */     if (ac06Lst.size() > 0) {
/* 35 */       Ac06 ac06 = ac06Lst.get(0);
/* 36 */       dto = new CommunityTransDTO();
/* 37 */       dto.setEaz076(ac06.getEaz076());
/* 38 */       hql = "from Aa10 a where a.aaa100='EAZ076' and a.aaa102='" + ac06.getEaz076() + "'";
/* 39 */       List<Aa10> aa10Lst = ArchivesCommonBS.getQueryInfoByManulHQL(hql);
/* 40 */       if (aa10Lst.size() > 0) {
/* 41 */         Aa10 aa10 = aa10Lst.get(0);
/* 42 */         dto.setEab009(aa10.getAaa105());
/*    */       } 
/*    */     } 
/* 45 */     return dto;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public CommunityTransDTO getTransInEventInfo(Long aac001) throws AppException {
/* 55 */     String hql = " from Ac98 a where a.aaz308=(select max(b.aaz308) from Ac98 b where b.aac001=" + 
/* 56 */       aac001 + ")";
/*    */     
/* 58 */     List<Ac98> ac98Lst = ArchivesCommonBS.getQueryInfoByManulHQL(hql);
/* 59 */     CommunityTransDTO dto = null;
/* 60 */     if (ac98Lst.size() > 0) {
/* 61 */       Ac98 ac98 = ac98Lst.get(0);
/* 62 */       dto = new CommunityTransDTO();
/* 63 */       dto.setEab009(ac98.getEab009());
/* 64 */       dto.setEaz076(ac98.getEaz076());
/* 65 */       dto.setAae013(ac98.getAae013());
/* 66 */       dto.setAae035(ac98.getAae035());
/*    */     } 
/* 68 */     return dto;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(CommunityTransDTO dto) throws AppException {
/* 77 */     HBSession sess = HBUtil.getHBSession();
/* 78 */     Ac98 ac98 = new Ac98();
/* 79 */     CopyIgnoreProperty.copy(dto, ac98);
/* 80 */     ac98.setAaz308(Long.valueOf(HBUtil.getSequence("SQ_AAZ308")));
/* 81 */     ac98.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 82 */     ac98.setAae036(HBUtil.getSysdate());
/* 83 */     sess.save(ac98);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\communitymgmt\bs\CommunityTransApplyBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
