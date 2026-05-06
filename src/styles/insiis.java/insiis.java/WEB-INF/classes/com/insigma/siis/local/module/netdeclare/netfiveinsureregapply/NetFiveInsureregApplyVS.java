/*    */ package WEB.com.insigma.siis.local.module.netdeclare.netfiveinsureregapply;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.FindOrgInfoRtnDTO;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.OrganizationPublicBS;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.netdeclare.bs.NetDeclareBS;
/*    */ import com.insigma.siis.local.module.netdeclare.netfiveinsureregapply.NetFiveInsureregApplyDTO;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class NetFiveInsureregApplyVS
/*    */   extends VSSupport
/*    */ {
/*    */   public NetFiveInsureregApplyDTO getHistoryApplyInfo(Long aaz001) throws AppException {
/* 24 */     return (new NetDeclareBS()).getHistoryApplyInfo(aaz001);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public FindOrgInfoRtnDTO findOrgInfo(String eab001) throws AppException {
/* 34 */     OrganizationPublicBS bs = new OrganizationPublicBS();
/* 35 */     return bs.getOrginfo(eab001);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(NetFiveInsureregApplyDTO dto) throws AppException {
/* 44 */     Long aaz002 = null;
/*    */     try {
/* 46 */       aaz002 = BusinessLogBS.initializeBusLog("A20105", "1");
/* 47 */     } catch (Exception e) {
/* 48 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!", e);
/*    */     } 
/* 50 */     dto.setAaz002(aaz002);
/* 51 */     (new NetDeclareBS()).saveNetFiveInsurereg(dto);
/* 52 */     AuditManager.addAudit(aaz002);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void audit(Long aaz002) throws AppException {
/* 59 */     NetDeclareBS bs = new NetDeclareBS();
/* 60 */     bs.auditNetFiveInsurereg(aaz002);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\netdeclare\netfiveinsureregapply\NetFiveInsureregApplyVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
