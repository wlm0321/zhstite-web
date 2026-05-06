/*    */ package WEB.com.insigma.siis.local.module.fundcollection.deemedrepayable;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.ArchivesPublicBS;
/*    */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.InsuranceRelation;
/*    */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.InsuranceRelationInterFace;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.common.entity.Aa50;
/*    */ import com.insigma.siis.local.business.fundcollect.bs.DeemedRepayableBS;
/*    */ import com.insigma.siis.local.business.fundcollect.bs.DeemedRepayableDTO;
/*    */ import com.insigma.siis.local.business.fundcollect.bs.PersonInfoDTO;
/*    */ import com.insigma.siis.local.module.insuredmgmt.insurereg.Ac02DTO;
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
/*    */ public class DeemedRepayableVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<PersonInfoDTO> getOrgPerson(Long aaz001, Long aac001) throws AppException {
/* 34 */     return (new DeemedRepayableBS()).getOrgPerson(aaz001, aac001);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(DeemedRepayableDTO dto) throws AppException {
/* 42 */     Long aaz002 = null;
/*    */     try {
/* 44 */       aaz002 = BusinessLogBS.initializeBusLog("A10061", "1");
/* 45 */     } catch (Exception e) {
/* 46 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!", e);
/*    */     } 
/* 48 */     dto.setAaz002(aaz002);
/* 49 */     DeemedRepayableBS bs = new DeemedRepayableBS();
/* 50 */     bs.save(dto);
/* 51 */     AuditManager.addAudit(aaz002);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void audit(Long aaz002) throws AppException {
/* 58 */     DeemedRepayableBS bs = new DeemedRepayableBS();
/* 59 */     HBSession session = HBUtil.getHBSession();
/* 60 */     Query query_aa50 = session.createQuery(" from Aa50 a where a.aaz002 =:aaz002 order by a.aaz308 asc");
/* 61 */     query_aa50.setLong("aaz002", aaz002.longValue());
/* 62 */     List<Aa50> list_aa50 = query_aa50.list();
/* 63 */     List<Ac02DTO> list_ac02 = new ArrayList<Ac02DTO>();
/* 64 */     for (int i = 0; i < list_aa50.size(); i++) {
/*    */       
/* 66 */       Aa50 aa50 = list_aa50.get(i);
/* 67 */       if ("CAudit".equalsIgnoreCase(aa50.getAaz309()))
/*    */       {
/* 69 */         bs.saveOrgRepayInfo(aa50.getAaz308());
/*    */       }
/* 71 */       if ("AC05".equalsIgnoreCase(aa50.getAaz309())) {
/*    */         
/* 73 */         Ac02DTO ac02dto = bs.saveToAc02(aa50.getAaz308());
/* 74 */         ac02dto.setEaz132("2");
/* 75 */         list_ac02.add(ac02dto);
/*    */       } 
/*    */     } 
/* 78 */     (new ArchivesPublicBS()).insuredRelationMaintain(list_ac02, "", (InsuranceRelationInterFace)new InsuranceRelation());
/*    */     
/*    */     try {
/* 81 */       BusinessLogBS.auditBusLog(aaz002, "1", "1");
/* 82 */     } catch (Exception e) {
/* 83 */       throw new AppException("瀹℃牳浜嬩欢鍑洪敊", e);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\fundcollection\deemedrepayable\DeemedRepayableVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
