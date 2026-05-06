/*    */ package WEB.com.insigma.siis.local.business.communitymgmt.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac02;
/*    */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.ArchivesCommonBS;
/*    */ import com.insigma.siis.local.business.common.entity.Aa10;
/*    */ import com.insigma.siis.local.business.communitymgmt.bs.RetireDeclareDeathDTO;
/*    */ import com.insigma.siis.local.business.communitymgmt.entity.Ac97;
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
/*    */ public class RetireDeclareDeathBS
/*    */   extends BSSupport
/*    */ {
/*    */   public Boolean checkPersonIsRetireOrNot(Long aac001) throws AppException {
/* 27 */     String hql = "from Ac02 a where a.eac070 ='0' and a.aac001=" + aac001;
/* 28 */     List<Ac02> ac02Lst = ArchivesCommonBS.getQueryInfoByManulHQL(hql);
/* 29 */     if (ac02Lst.size() > 0) {
/* 30 */       return Boolean.valueOf(false);
/*    */     }
/* 32 */     return Boolean.valueOf(true);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public RetireDeclareDeathDTO getRetirePersonInfo(Long aac001) throws AppException {
/* 42 */     String hql = " from Ac06 a where a.aae135=(select b.aae135 from Ac01 b where b.aac001=" + 
/* 43 */       aac001 + ")";
/*    */     
/* 45 */     List<Ac06> ac06Lst = ArchivesCommonBS.getQueryInfoByManulHQL(hql);
/* 46 */     RetireDeclareDeathDTO dto = null;
/* 47 */     if (ac06Lst.size() > 0) {
/* 48 */       Ac06 ac06 = ac06Lst.get(0);
/* 49 */       dto = new RetireDeclareDeathDTO();
/* 50 */       dto.setEaz076(ac06.getEaz076());
/* 51 */       hql = "from Aa10 a where a.aaa100='EAZ076' and a.aaa102='" + ac06.getEaz076() + "'";
/* 52 */       List<Aa10> aa10Lst = ArchivesCommonBS.getQueryInfoByManulHQL(hql);
/* 53 */       if (aa10Lst.size() > 0) {
/* 54 */         Aa10 aa10 = aa10Lst.get(0);
/* 55 */         dto.setEab009(aa10.getAaa105());
/*    */       } 
/*    */     } 
/* 58 */     return dto;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(RetireDeclareDeathDTO dto) throws AppException {
/* 67 */     HBSession sess = HBUtil.getHBSession();
/* 68 */     Ac97 ac97 = new Ac97();
/* 69 */     CopyIgnoreProperty.copy(dto, ac97);
/* 70 */     ac97.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 71 */     ac97.setAae036(HBUtil.getSysdate());
/* 72 */     sess.save(ac97);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\communitymgmt\bs\RetireDeclareDeathBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
