/*    */ package WEB.com.insigma.siis.local.module.cooperativemedicalcare.specialcaremodify;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*    */ import com.insigma.siis.local.business.common.entity.Aa50;
/*    */ import com.insigma.siis.local.business.common.entity.Ac01;
/*    */ import com.insigma.siis.local.business.cooperativemedicalcare.bs.SpecialCareModifyBS;
/*    */ import com.insigma.siis.local.business.cooperativemedicalcare.entity.Acn4;
/*    */ import com.insigma.siis.local.module.cooperativemedicalcare.specialcaremodify.Acn5DTO;
/*    */ import com.insigma.siis.local.module.cooperativemedicalcare.specialcaremodify.SpecialCareModifyDTO;
/*    */ import java.util.HashMap;
/*    */ import java.util.Iterator;
/*    */ import java.util.List;
/*    */ import java.util.Vector;
/*    */ import org.hibernate.Query;
/*    */ 
/*    */ public class SpecialCareModifyVS
/*    */   extends VSSupport {
/*    */   public List<Acn5DTO> getPersonnelInfos(Long aac001) throws AppException {
/* 25 */     SpecialCareModifyBS bs = new SpecialCareModifyBS();
/* 26 */     return bs.getPersonnelInfos(aac001);
/*    */   }
/*    */   
/*    */   public List<Ac01> getBasicMess(Long aac001) throws AppException {
/* 30 */     SpecialCareModifyBS bs = new SpecialCareModifyBS();
/* 31 */     return bs.getBasicMess(aac001);
/*    */   }
/*    */   
/*    */   public List<Acn5DTO> save(SpecialCareModifyDTO dto) throws AppException {
/*    */     Long aaz002;
/*    */     try {
/* 37 */       aaz002 = BusinessLogBS.initializeBusLog("N20011", "1");
/* 38 */     } catch (Exception e) {
/* 39 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!", e);
/*    */     } 
/* 41 */     SpecialCareModifyBS bs = new SpecialCareModifyBS();
/* 42 */     dto.setAaz002(aaz002);
/*    */     
/* 44 */     AuditManager.addAudit(aaz002);
/* 45 */     return bs.save(dto);
/*    */   }
/*    */ 
/*    */   
/*    */   public void audit(Long aaz002) throws AppException {
/* 50 */     HBSession session = HBUtil.getHBSession();
/* 51 */     SpecialCareModifyBS bs = new SpecialCareModifyBS();
/* 52 */     Query query = session.createQuery(" from Aa50 a where a.aaz002 =:aaz002 order by a.aaz308 asc");
/* 53 */     query.setLong("aaz002", aaz002.longValue());
/* 54 */     List<Aa50> listAa50 = query.list();
/* 55 */     if (listAa50.size() <= 0) {
/* 56 */       throw new AppException("鎵句笉鍒颁笟鍔′簨浠朵俊鎭?");
/*    */     }
/* 58 */     CommonQueryBS queryAac001 = new CommonQueryBS();
/* 59 */     queryAac001.setConnection(session.connection());
/* 60 */     String sql = "select aac001 from sbds_userlog t where t.opseno in (select opseno from operationaudit t where t.seno in (" + aaz002 + "))";
/* 61 */     queryAac001.setQuerySQL(sql);
/* 62 */     Vector<?> vector = queryAac001.query();
/* 63 */     Iterator<?> iterator = vector.iterator();
/* 64 */     Long aac001 = Long.valueOf(0L);
/* 65 */     if (iterator != null)
/*    */     {
/* 67 */       while (iterator.hasNext()) {
/*    */         
/* 69 */         HashMap tmp = (HashMap)iterator.next();
/* 70 */         aac001 = Long.valueOf(tmp.get("aac001").toString());
/*    */       } 
/*    */     }
/* 73 */     if (aac001.longValue() == 0L) {
/* 74 */       throw new AppException("鎵句笉鍒颁笟鍔′汉鍛業D淇℃伅!");
/*    */     }
/* 76 */     Query queryAcn4Old = session.createQuery(" from Acn4 where aac001 =:aac001 ");
/* 77 */     queryAcn4Old.setLong("aac001", aac001.longValue());
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 82 */     List<Acn4> list = queryAcn4Old.list();
/* 83 */     for (Acn4 acn4 : list)
/*    */     {
/* 85 */       session.delete(acn4);
/*    */     }
/*    */     
/* 88 */     for (int i = 0; i < listAa50.size(); i++) {
/* 89 */       Aa50 aa50 = listAa50.get(i);
/* 90 */       if ("ACN5".equalsIgnoreCase(aa50.getAaz309()))
/* 91 */         bs.auditACN5(aa50.getAaz308()); 
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\cooperativemedicalcare\specialcaremodify\SpecialCareModifyVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
