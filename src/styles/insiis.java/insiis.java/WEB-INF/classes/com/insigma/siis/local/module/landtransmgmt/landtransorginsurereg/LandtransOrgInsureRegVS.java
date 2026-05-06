/*    */ package WEB.com.insigma.siis.local.module.landtransmgmt.landtransorginsurereg;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.OrgInfoPublicBS;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogDTO;
/*    */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*    */ import com.insigma.siis.local.business.landtransmgmt.bs.LandtransOrgInfoDTO;
/*    */ import com.insigma.siis.local.business.landtransmgmt.bs.LandtransOrgInsureRegBS;
/*    */ import com.insigma.siis.local.util.DateUtil;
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
/*    */ public class LandtransOrgInsureRegVS
/*    */   extends VSSupport
/*    */ {
/*    */   public void save(LandtransOrgInfoDTO orgInfodto) throws AppException {
/* 28 */     BusinessLogDTO logDto = new BusinessLogDTO();
/* 29 */     logDto.setAaa121("A10003");
/* 30 */     Long aaz002 = null;
/* 31 */     String aaz001 = null;
/*    */     try {
/* 33 */       aaz002 = BusinessLogBS.initializeBusLog("A10003", "1");
/* 34 */     } catch (Exception e) {
/* 35 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!", e);
/*    */     } 
/* 37 */     OrgInfoPublicBS publicBs = new OrgInfoPublicBS();
/*    */ 
/*    */     
/* 40 */     orgInfodto.setAaz001(Long.valueOf(aaz001));
/* 41 */     orgInfodto.setAaz002(aaz002);
/* 42 */     orgInfodto.setAab019("87");
/* 43 */     orgInfodto.setAab020("900");
/* 44 */     orgInfodto.setEab010("0");
/* 45 */     orgInfodto.setEab014("5");
/* 46 */     orgInfodto.setAae045(orgInfodto.getAae004());
/* 47 */     orgInfodto.setAae047(DateUtil.sysDateToNum());
/* 48 */     LandtransOrgInsureRegBS bs = new LandtransOrgInsureRegBS();
/* 49 */     bs.setOrgDto(orgInfodto);
/* 50 */     bs.save();
/* 51 */     AuditManager.addAudit(aaz002);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void audit(Long aaz002) throws AppException {
/* 57 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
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
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\landtransmgmt\landtransorginsurereg\LandtransOrgInsureRegVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
