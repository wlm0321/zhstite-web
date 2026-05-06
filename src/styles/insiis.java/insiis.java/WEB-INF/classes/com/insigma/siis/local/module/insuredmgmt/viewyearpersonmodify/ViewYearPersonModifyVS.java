/*    */ package WEB.com.insigma.siis.local.module.insuredmgmt.viewyearpersonmodify;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ViewYearPersonModifyBS;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ViewYearPersonModifyBSDTO;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac02;
/*    */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.ArchivesPublicBS;
/*    */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.InsuranceRelation;
/*    */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.InsuranceRelationInterFace;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogDTO;
/*    */ import com.insigma.siis.local.business.common.entity.Aa50;
/*    */ import com.insigma.siis.local.business.fundcollect.bs.DeemedRepayableBS;
/*    */ import com.insigma.siis.local.module.insuredmgmt.insurereg.Ac02DTO;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ import org.hibernate.Query;
/*    */ 
/*    */ public class ViewYearPersonModifyVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<Ac02> findById(Long aac001, String aae140) throws AppException {
/* 27 */     return (new ViewYearPersonModifyBS()).findById(aac001, aae140);
/*    */   }
/*    */   public void save(ViewYearPersonModifyBSDTO dto) throws AppException {
/*    */     Long aaz002;
/* 31 */     BusinessLogDTO logDto = new BusinessLogDTO();
/* 32 */     logDto.setAaa121("A90105");
/*    */     
/*    */     try {
/* 35 */       aaz002 = BusinessLogBS.initializeBusLog("A90105", "1");
/* 36 */     } catch (Exception e) {
/* 37 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!");
/*    */     } 
/* 39 */     ViewYearPersonModifyBS bs = new ViewYearPersonModifyBS();
/* 40 */     dto.setAaz002(aaz002);
/* 41 */     bs.save(dto);
/* 42 */     AuditManager.addAudit(aaz002);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void audit(Long aaz002) throws AppException {
/* 52 */     DeemedRepayableBS bs = new DeemedRepayableBS();
/* 53 */     HBSession session = HBUtil.getHBSession();
/* 54 */     Query query_aa50 = session.createQuery(" from Aa50 a where a.aaz002 =:aaz002 order by a.aaz308 asc");
/* 55 */     query_aa50.setLong("aaz002", aaz002.longValue());
/* 56 */     List<Aa50> list_aa50 = query_aa50.list();
/* 57 */     List<Ac02DTO> list_ac02 = new ArrayList<Ac02DTO>();
/* 58 */     for (int i = 0; i < list_aa50.size(); i++) {
/*    */       
/* 60 */       Aa50 aa50 = list_aa50.get(i);
/* 61 */       if ("AC05".equalsIgnoreCase(aa50.getAaz309())) {
/*    */         
/* 63 */         Ac02DTO ac02dto = bs.saveToAc02(aa50.getAaz308());
/* 64 */         ac02dto.setEaz132("2");
/* 65 */         list_ac02.add(ac02dto);
/*    */       } 
/*    */     } 
/* 68 */     (new ArchivesPublicBS()).insuredRelationMaintain(list_ac02, "", (InsuranceRelationInterFace)new InsuranceRelation());
/*    */     
/*    */     try {
/* 71 */       BusinessLogBS.auditBusLog(aaz002, "1", "1");
/* 72 */     } catch (Exception e) {
/* 73 */       throw new AppException("瀹℃牳浜嬩欢鍑洪敊", e);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\insuredmgmt\viewyearpersonmodify\ViewYearPersonModifyVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
