/*    */ package WEB.com.insigma.siis.local.business.archivesmgmt.comm.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.PersonInfoDTO;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.entity.Ac30;
/*    */ import com.insigma.siis.local.business.archivesmgmt.comm.entity.Archivealteraudit;
/*    */ import com.insigma.siis.local.business.common.entity.Ac01;
/*    */ import com.insigma.siis.local.util.SysCal;
/*    */ import com.lbs.leaf.cp.util.SysUtil;
/*    */ import java.util.List;
/*    */ import org.hibernate.Query;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class AuditCheckTimeBS
/*    */   extends BSSupport
/*    */ {
/*    */   public String audittimesave(PersonInfoDTO dto) throws AppException {
/* 23 */     HBSession session = HBUtil.getHBSession();
/* 24 */     Archivealteraudit archivealteraudit = new Archivealteraudit();
/* 25 */     archivealteraudit.setAac001(dto.getAac001());
/* 26 */     archivealteraudit.setAae011(
/* 27 */         SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 28 */     archivealteraudit.setAaz002(dto.getAaz002());
/* 29 */     archivealteraudit.setAae036((new SysCal()).getSysdate());
/* 30 */     Query ac31Query = session.createQuery(" from Ac30 a ,Ac31 b where a.aaz308=b.aaz308 and b.aae122 in ('AAC003','AAE135') and a.aac001=" + dto.getAac001());
/* 31 */     List<Ac30> ac30list = ac31Query.list();
/* 32 */     if (ac30list.size() >= 2) {
/* 33 */       Query ac01Query = session.createQuery("from Ac01 a where a.aac001=:aac001 and (a.aae135<>:aae135 or a.aac003<>:aac003)");
/* 34 */       ac01Query.setLong("aac001", dto.getAac001().longValue());
/* 35 */       ac01Query.setString("aae135", dto.getAae135());
/* 36 */       ac01Query.setString("aac003", dto.getAac003());
/* 37 */       List<Ac01> ac01list = ac01Query.list();
/* 38 */       if (ac01list.size() > 0) {
/* 39 */         archivealteraudit.setAuditflag("2");
/*    */       } else {
/* 41 */         archivealteraudit.setAuditflag("1");
/*    */       } 
/*    */     } else {
/* 44 */       archivealteraudit.setAuditflag("1");
/*    */     } 
/* 46 */     session.save(archivealteraudit);
/* 47 */     return archivealteraudit.getAuditflag();
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void firstauditsave(Long aac001) throws AppException {
/* 57 */     HBSession session = HBUtil.getHBSession();
/* 58 */     Query auditQuery = session.createQuery(" from Archivealteraudit a where a.aac001=:aac001 and a.auditflag='2'");
/* 59 */     auditQuery.setLong("aac001", aac001.longValue());
/* 60 */     List<Archivealteraudit> list = auditQuery.list();
/* 61 */     if (list.size() > 0) {
/* 62 */       Archivealteraudit archivealteraudit = new Archivealteraudit();
/* 63 */       archivealteraudit = list.get(0);
/* 64 */       archivealteraudit.setAuditflag("1");
/* 65 */       session.update(archivealteraudit);
/*    */     } 
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void secondaudit(Long aaz002) throws AppException {
/* 75 */     HBSession session = HBUtil.getHBSession();
/* 76 */     Query auditQuery = session.createQuery(" from Archivealteraudit a where a.aaz002=:aaz002 and a.auditflag='2'");
/* 77 */     auditQuery.setLong("aaz002", aaz002.longValue());
/* 78 */     List<Archivealteraudit> list = auditQuery.list();
/* 79 */     if (list.size() > 0) {
/* 80 */       throw new AppException("鎮ㄨ繕娌℃湁涓€瀹★紝涓嶈兘浜屽锛岃鎮ㄥ厛鍘讳竴瀹?");
/*    */     }
/* 82 */     Query auditQuery1 = session.createQuery(" from Archivealteraudit a where a.aaz002=:aaz002 and a.auditflag='1'");
/* 83 */     auditQuery1.setLong("aaz002", aaz002.longValue());
/* 84 */     List<Archivealteraudit> list1 = auditQuery1.list();
/* 85 */     if (list1.size() > 0) {
/* 86 */       Archivealteraudit archivealteraudit = new Archivealteraudit();
/* 87 */       archivealteraudit = list1.get(0);
/* 88 */       archivealteraudit.setAuditflag("0");
/* 89 */       session.update(archivealteraudit);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\archivesmgmt\comm\bs\AuditCheckTimeBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
