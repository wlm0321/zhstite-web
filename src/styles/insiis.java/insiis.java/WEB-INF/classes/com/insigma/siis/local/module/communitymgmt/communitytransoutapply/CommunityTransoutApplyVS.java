/*    */ package WEB.com.insigma.siis.local.module.communitymgmt.communitytransoutapply;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*    */ import com.insigma.siis.local.business.communitymgmt.bs.CommunityTransApplyBS;
/*    */ import com.insigma.siis.local.business.communitymgmt.bs.CommunityTransDTO;
/*    */ import com.insigma.siis.local.business.communitymgmt.bs.CommunityTransoutApplyEventBS;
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
/*    */ public class CommunityTransoutApplyVS
/*    */   extends VSSupport
/*    */ {
/*    */   public CommunityTransDTO getTransinPersonInfo(Long aac001) throws AppException {
/* 27 */     CommunityTransApplyBS bs = new CommunityTransApplyBS();
/* 28 */     return bs.getTransPersonInfo(aac001);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public CommunityTransDTO getTransInEventInfo(Long aac001) throws AppException {
/* 38 */     CommunityTransApplyBS bs = new CommunityTransApplyBS();
/* 39 */     CommunityTransDTO dto = bs.getTransInEventInfo(aac001);
/* 40 */     if (dto == null) {
/* 41 */       throw new AppException("璇ヤ汉鍛樿繕鏈埌杞叆鍦板仛绀惧尯杞叆鎿嶄綔锛?);
/*    */     }
/* 43 */     return dto;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(CommunityTransDTO dto) throws AppException {
/* 53 */     Long aaz002 = null;
/*    */     try {
/* 55 */       aaz002 = BusinessLogBS.initializeBusLog("A20077", "1");
/* 56 */     } catch (Exception e) {
/* 57 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!", e);
/*    */     } 
/*    */     
/* 60 */     dto.setAaz002(aaz002);
/* 61 */     CommunityTransoutApplyEventBS bs = new CommunityTransoutApplyEventBS();
/*    */ 
/*    */     
/* 64 */     bs.setDto(dto);
/* 65 */     bs.save();
/* 66 */     AuditManager.addAudit(aaz002);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void audit(Long aaz002) throws AppException {
/* 77 */     CommunityTransoutApplyEventBS bs = new CommunityTransoutApplyEventBS();
/* 78 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this, bs));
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
/* 99 */     BusinessLogBS.auditBusLog(aaz002, "1", "1");
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\communitymgmt\communitytransoutapply\CommunityTransoutApplyVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
