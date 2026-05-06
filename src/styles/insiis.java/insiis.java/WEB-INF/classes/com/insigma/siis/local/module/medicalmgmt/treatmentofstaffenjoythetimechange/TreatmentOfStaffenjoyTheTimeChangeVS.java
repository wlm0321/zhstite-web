/*    */ package WEB.com.insigma.siis.local.module.medicalmgmt.treatmentofstaffenjoythetimechange;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogDTO;
/*    */ import com.insigma.siis.local.business.common.entity.Aa50;
/*    */ import com.insigma.siis.local.business.medicalmgmt.blacklistmgmt.entity.Kc51;
/*    */ import com.insigma.siis.local.business.medicalmgmt.blacklistmgmt.entity.Kc51ls;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.bs.TimeChangeBS;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.bs.TreatmentOfStaffenjoyTheTimeChangeDTO;
/*    */ import com.insigma.siis.local.util.CopyEventBeanExtends;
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
/*    */ public class TreatmentOfStaffenjoyTheTimeChangeVS
/*    */   extends VSSupport
/*    */ {
/*    */   public Long save(TreatmentOfStaffenjoyTheTimeChangeDTO ChangeDTO) throws AppException {
/*    */     Long aaz002;
/* 33 */     BusinessLogDTO logDto = new BusinessLogDTO();
/* 34 */     logDto.setAaa121("Y10012");
/*    */     
/*    */     try {
/* 37 */       aaz002 = BusinessLogBS.initializeBusLog("Y10012", "1");
/* 38 */     } catch (Exception e) {
/* 39 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!");
/*    */     } 
/* 41 */     TimeChangeBS TBS = new TimeChangeBS();
/* 42 */     ChangeDTO.setAaz002(aaz002);
/* 43 */     TBS.doSave(ChangeDTO);
/* 44 */     AuditManager.addAudit(aaz002);
/* 45 */     return aaz002;
/*    */   }
/*    */ 
/*    */   
/*    */   public void audit(Long aaz002) throws AppException {
/* 50 */     HBSession session = HBUtil.getHBSession();
/* 51 */     Query query_aa50 = session.createQuery(" from Aa50 a where a.aaz002 =:aaz002 order by a.aaz308 asc");
/* 52 */     query_aa50.setLong("aaz002", aaz002.longValue());
/* 53 */     List<Aa50> list_aa50 = query_aa50.list();
/* 54 */     for (int i = 0; i < list_aa50.size(); i++) {
/*    */       
/* 56 */       Aa50 aa50 = list_aa50.get(i);
/* 57 */       if ("kc51".equalsIgnoreCase(aa50.getAaz309())) {
/*    */         
/* 59 */         Query query_kc51ls = session.createQuery("from Kc51ls a where a.aaz308=:aaz308");
/* 60 */         query_kc51ls.setLong("aaz308", aa50.getAaz308().longValue());
/* 61 */         if (query_kc51ls.list().size() < 0)
/* 62 */           throw new AppException("鑾峰彇浜哄憳寰呴亣鏇存柊淇℃伅澶辫触"); 
/* 63 */         Kc51ls kc51ls = (Kc51ls)query_kc51ls.uniqueResult();
/* 64 */         Query query_kc51 = session.createQuery("from Kc51 a where a.ekz004=:ekz004");
/* 65 */         query_kc51.setLong("ekz004", kc51ls.getEkz004().longValue());
/* 66 */         if (query_kc51.list().size() < 0)
/* 67 */           throw new AppException("鑾峰彇浜哄憳寰呴亣鍘熸湁淇℃伅澶辫触"); 
/* 68 */         Kc51 kc51 = query_kc51.list().get(0);
/*    */         
/* 70 */         CopyEventBeanExtends.copy(kc51ls, kc51);
/* 71 */         kc51.setAae030(kc51ls.getAae030());
/* 72 */         kc51.setAae031(kc51ls.getAae031());
/* 73 */         session.update(kc51);
/*    */       } 
/*    */     } 
/*    */ 
/*    */     
/*    */     try {
/* 79 */       BusinessLogBS.auditBusLog(aaz002, "1", "1");
/* 80 */     } catch (Exception e) {
/* 81 */       throw new AppException("瀹℃牳浜嬩欢鍑洪敊", e);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\treatmentofstaffenjoythetimechange\TreatmentOfStaffenjoyTheTimeChangeVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
