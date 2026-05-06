/*    */ package WEB.com.insigma.siis.local.module.fundcollection.ruralmedback;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.UnitsPublicBS;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogDTO;
/*    */ import com.insigma.siis.local.business.common.entity.Aa50;
/*    */ import com.insigma.siis.local.business.fundcollect.bs.PersonUnitsEventBS;
/*    */ import com.insigma.siis.local.module.fundcollection.ruralmedback.PersonUnitsDTO;
/*    */ import com.insigma.siis.local.module.insuredmgmt.insurereg.Ac20DTO;
/*    */ import java.util.List;
/*    */ import org.hibernate.Query;
/*    */ 
/*    */ public class PersonUnitsVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<Ac20DTO> findPersonInsureInfoEnd(Long aac001) throws AppException {
/* 22 */     UnitsPublicBS upbs = new UnitsPublicBS();
/* 23 */     return upbs.findPersonInsureInfo(aac001);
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
/*    */   public Long save(PersonUnitsDTO savedto) throws AppException {
/* 36 */     BusinessLogDTO logDto = new BusinessLogDTO();
/* 37 */     logDto.setAaa121("A90106");
/* 38 */     Long aaz002 = null;
/*    */     try {
/* 40 */       aaz002 = BusinessLogBS.initializeBusLog("A90106", "1");
/* 41 */     } catch (Exception e) {
/* 42 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!", e);
/*    */     } 
/* 44 */     savedto.setAaz002(aaz002);
/* 45 */     PersonUnitsEventBS bs = new PersonUnitsEventBS();
/* 46 */     bs.save(savedto);
/* 47 */     AuditManager.addAudit(aaz002);
/* 48 */     return aaz002;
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
/*    */   public void audit(Long aaz002) throws AppException {
/* 63 */     HBSession session = HBUtil.getHBSession();
/* 64 */     PersonUnitsEventBS eventbs = new PersonUnitsEventBS();
/* 65 */     Query query = session.createQuery(" from Aa50 a where a.aaz002 =:aaz002 order by a.aaz308 asc");
/* 66 */     query.setLong("aaz002", aaz002.longValue());
/* 67 */     List<Aa50> listAa50 = query.list();
/* 68 */     if (listAa50.size() <= 0) {
/* 69 */       throw new AppException("鎵句笉鍒颁笟鍔′簨浠朵俊鎭?");
/*    */     }
/* 71 */     for (int i = 0; i < listAa50.size(); i++) {
/* 72 */       Aa50 aa50 = listAa50.get(i);
/* 73 */       if ("AC05".equalsIgnoreCase(aa50.getAaz309())) {
/* 74 */         eventbs.load(aa50.getAaz308());
/*    */       }
/*    */     } 
/* 77 */     eventbs.audit();
/* 78 */     BusinessLogBS.auditBusLog(aaz002, "1", "1");
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\fundcollection\ruralmedback\PersonUnitsVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
