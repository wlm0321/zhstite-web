/*    */ package WEB.com.insigma.siis.local.module.medicalmgmt.especialdiseasemaintain;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*    */ import com.insigma.siis.local.business.medicalmgmt.common.bs.EspecialDiseaseMaintainEventBS;
/*    */ import com.insigma.siis.local.business.medicalmgmt.diseasecatalogmgmt.bs.DiseaseCategoryDTO;
/*    */ import com.insigma.siis.local.business.medicalmgmt.diseasecatalogmgmt.bs.DiseaseCategoryMgmtEventBS;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalmaintainmgmt.bs.EspecialDiseaseMaintainBS;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalmaintainmgmt.bs.EspecialDiseaseMaintainDTO;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class EspecialDiseaseMaintainVS
/*    */   extends VSSupport
/*    */ {
/*    */   public EspecialDiseaseMaintainDTO query(EspecialDiseaseMaintainDTO ehDTO) throws AppException {
/* 26 */     return (new EspecialDiseaseMaintainBS()).query(ehDTO);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(EspecialDiseaseMaintainDTO ehcDTO) throws AppException {
/* 34 */     Long aaz002 = null;
/*    */     try {
/* 36 */       aaz002 = BusinessLogBS.initializeBusLog("K10057", "1");
/*    */     }
/* 38 */     catch (Exception e) {
/* 39 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!");
/*    */     } 
/* 41 */     ehcDTO.setAaz002(aaz002);
/* 42 */     EspecialDiseaseMaintainEventBS ehcBS = new EspecialDiseaseMaintainEventBS();
/* 43 */     ehcBS.setMaindto(ehcDTO);
/* 44 */     ehcBS.save();
/* 45 */     AuditManager.addAudit(aaz002);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void audit(Long aaz002) throws AppException {
/* 54 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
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
/*    */     try {
/* 78 */       BusinessLogBS.auditBusLog(aaz002, "1", "1");
/* 79 */     } catch (Exception e) {
/* 80 */       throw new AppException("瀹℃牳浜嬩欢鍑洪敊", e);
/*    */     } 
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public DiseaseCategoryDTO getIme(String ekz021) throws AppException {
/* 91 */     return (new DiseaseCategoryMgmtEventBS()).getIme(ekz021);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\especialdiseasemaintain\EspecialDiseaseMaintainVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
