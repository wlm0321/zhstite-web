/*    */ package WEB.com.insigma.siis.local.module.insuredmgmt.insureaccount;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.UnitsPublicBS;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogDTO;
/*    */ import com.insigma.siis.local.business.medicalmgmt.blacklistmgmt.entity.Kc51;
/*    */ import com.insigma.siis.local.module.insuredmgmt.insureaccount.Ac41DTO;
/*    */ import com.insigma.siis.local.module.insuredmgmt.insureaccount.InsureAccountBS;
/*    */ import com.insigma.siis.local.module.insuredmgmt.insureaccount.InsureAccountDTO;
/*    */ import com.insigma.siis.local.util.SysCal;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class InsureAccountVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<Ac41DTO> checkac41Info(Long aac001, String eac151) throws AppException {
/* 22 */     UnitsPublicBS bs = new UnitsPublicBS();
/* 23 */     SysCal syscal = new SysCal();
/* 24 */     Long aae003 = Long.valueOf(Long.valueOf(syscal.getOpym().toString().substring(0, 4)).longValue() - 1L);
/* 25 */     return bs.checkac41Info(aac001, eac151, aae003);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public List<Kc51> checkkc51Info(Long aac001) throws AppException {
/* 34 */     UnitsPublicBS bs = new UnitsPublicBS();
/* 35 */     return bs.checkkc51Info(aac001);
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
/*    */   public void save(InsureAccountDTO savedto) throws AppException {
/* 50 */     BusinessLogDTO logDto = new BusinessLogDTO();
/* 51 */     logDto.setAaa121("A10102");
/* 52 */     Long aaz002 = null;
/*    */     try {
/* 54 */       aaz002 = BusinessLogBS.initializeBusLog("A10102", "1");
/* 55 */     } catch (Exception e) {
/* 56 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!", e);
/*    */     } 
/* 58 */     savedto.setAaz002(aaz002);
/* 59 */     InsureAccountBS bs = new InsureAccountBS();
/* 60 */     bs.save(savedto);
/* 61 */     AuditManager.addAudit(aaz002);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void audit(Long aaz002) throws AppException {
/*    */     try {
/* 72 */       BusinessLogBS.auditBusLog(aaz002, "1", "1");
/* 73 */     } catch (Exception e) {
/* 74 */       throw new AppException("瀹℃牳浜嬩欢鍑洪敊", e);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\insuredmgmt\insureaccount\InsureAccountVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
