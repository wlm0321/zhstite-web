/*    */ package WEB.com.insigma.siis.local.module.civilmedical.civilthreenoorholdermodify;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.siis.local.business.civilmedical.civilthreenoorholdermodify.CivilThreeNoOrHolderModifyBS;
/*    */ import com.insigma.siis.local.business.civilmedical.entity.Hkm1;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*    */ import com.insigma.siis.local.business.common.entity.Aa50;
/*    */ import com.insigma.siis.local.business.common.entity.Ac01;
/*    */ import com.insigma.siis.local.module.civilmedical.civilthreenoorholdermodify.CivilThreeNoOrHolderModifyDTO;
/*    */ import com.insigma.siis.local.module.civilmedical.civilthreenoorholdermodify.Hkm1DTO;
/*    */ import java.util.ArrayList;
/*    */ import java.util.HashMap;
/*    */ import java.util.Iterator;
/*    */ import java.util.List;
/*    */ import java.util.Vector;
/*    */ import org.hibernate.Query;
/*    */ 
/*    */ public class CivilThreeNoOrHolderModifyVS
/*    */   extends VSSupport {
/*    */   public List<Hkm1DTO> getPersonnelInfos(Long aac001) throws AppException {
/* 26 */     CivilThreeNoOrHolderModifyBS bs = new CivilThreeNoOrHolderModifyBS();
/* 27 */     return bs.getPersonnelInfos(aac001);
/*    */   }
/*    */   
/*    */   public List<Ac01> getBasicMess(Long aac001) throws AppException {
/* 31 */     CivilThreeNoOrHolderModifyBS bs = new CivilThreeNoOrHolderModifyBS();
/* 32 */     return bs.getBasicMess(aac001);
/*    */   }
/*    */   public List<Hkm1DTO> save(CivilThreeNoOrHolderModifyDTO dto) throws AppException {
/*    */     Long aaz002;
/*    */     try {
/* 37 */       aaz002 = BusinessLogBS.initializeBusLog("H50000", "1");
/* 38 */     } catch (Exception e) {
/* 39 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!", e);
/*    */     } 
/* 41 */     CivilThreeNoOrHolderModifyBS bs = new CivilThreeNoOrHolderModifyBS();
/* 42 */     dto.setAaz002(aaz002);
/* 43 */     List<Hkm1DTO> batchList = new ArrayList<Hkm1DTO>();
/* 44 */     batchList = bs.save(dto);
/* 45 */     AuditManager.addAudit(aaz002);
/* 46 */     return batchList;
/*    */   }
/*    */ 
/*    */   
/*    */   public void audit(Long aaz002) throws AppException {
/* 51 */     HBSession session = HBUtil.getHBSession();
/* 52 */     CivilThreeNoOrHolderModifyBS bs = new CivilThreeNoOrHolderModifyBS();
/* 53 */     Query query = session.createQuery(" from Aa50 a where a.aaz002 =:aaz002 order by a.aaz308 asc");
/* 54 */     query.setLong("aaz002", aaz002.longValue());
/* 55 */     List<Aa50> listAa50 = query.list();
/* 56 */     if (listAa50.size() <= 0) {
/* 57 */       throw new AppException("鎵句笉鍒颁笟鍔′簨浠朵俊鎭?");
/*    */     }
/* 59 */     CommonQueryBS queryAac001 = new CommonQueryBS();
/* 60 */     queryAac001.setConnection(session.connection());
/* 61 */     String sql = "select aac001 from sbds_userlog t where t.opseno in (select opseno from operationaudit t where t.seno in (" + aaz002 + "))";
/* 62 */     queryAac001.setQuerySQL(sql);
/* 63 */     Vector<?> vector = queryAac001.query();
/* 64 */     Iterator<?> iterator = vector.iterator();
/* 65 */     Long aac001 = Long.valueOf(0L);
/* 66 */     if (iterator != null)
/*    */     {
/* 68 */       while (iterator.hasNext()) {
/*    */         
/* 70 */         HashMap tmp = (HashMap)iterator.next();
/* 71 */         aac001 = Long.valueOf(tmp.get("aac001").toString());
/*    */       } 
/*    */     }
/* 74 */     if (aac001.longValue() == 0L) {
/* 75 */       throw new AppException("鎵句笉鍒颁笟鍔′汉鍛業D淇℃伅!");
/*    */     }
/* 77 */     Query queryhkm1Old = session.createQuery(" from Hkm1 where aac001 =:aac001 ");
/* 78 */     queryhkm1Old.setLong("aac001", aac001.longValue());
/* 79 */     List<Hkm1> listhkm1 = queryhkm1Old.list();
/* 80 */     if (listhkm1.size() > 0) {
/* 81 */       for (int j = 0; j < listhkm1.size(); j++) {
/* 82 */         Hkm1 hkm1 = listhkm1.get(j);
/* 83 */         session.delete(hkm1);
/*    */       } 
/*    */     }
/*    */     
/* 87 */     for (int i = 0; i < listAa50.size(); i++) {
/* 88 */       Aa50 aa50 = listAa50.get(i);
/* 89 */       if ("HKM1T".equalsIgnoreCase(aa50.getAaz309()))
/* 90 */         bs.auditHKM1T(aa50.getAaz308()); 
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\civilmedical\civilthreenoorholdermodify\CivilThreeNoOrHolderModifyVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
