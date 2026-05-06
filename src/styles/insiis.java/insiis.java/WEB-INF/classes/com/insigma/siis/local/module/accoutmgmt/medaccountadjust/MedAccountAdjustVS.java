/*    */ package WEB.com.insigma.siis.local.module.accoutmgmt.medaccountadjust;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.siis.local.business.accountmanage.bs.MedAccountAdjustBS;
/*    */ import com.insigma.siis.local.business.accountmanage.bs.MedAccountAdjustDTO;
/*    */ import com.insigma.siis.local.business.accountmanage.bs.MedAccountAdjustEventBS;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.common.bs.IEventAudit;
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
/*    */ public class MedAccountAdjustVS
/*    */   extends VSSupport
/*    */ {
/*    */   public MedAccountAdjustDTO findPersonInfo(Long aac001) throws AppException {
/* 25 */     MedAccountAdjustBS bs = new MedAccountAdjustBS();
/* 26 */     return bs.getPersonInfo(aac001);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(MedAccountAdjustDTO dto) throws AppException {
/* 33 */     Long aaz002 = null;
/*    */     try {
/* 35 */       aaz002 = BusinessLogBS.initializeBusLog("A20063", "1");
/* 36 */     } catch (Exception e) {
/* 37 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!");
/*    */     } 
/* 39 */     dto.setAaz002(aaz002);
/* 40 */     MedAccountAdjustEventBS bs = new MedAccountAdjustEventBS();
/* 41 */     bs.setMedAccountDTO(dto);
/* 42 */     bs.save();
/* 43 */     AuditManager.addAudit(aaz002);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void audit(Long aaz002) throws AppException {
/* 52 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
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
/* 75 */       BusinessLogBS.auditBusLog(aaz002, "1", "1");
/* 76 */     } catch (Exception e) {
/* 77 */       throw new AppException("瀹℃牳浜嬩欢鍑洪敊", e);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\accoutmgmt\medaccountadjust\MedAccountAdjustVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
