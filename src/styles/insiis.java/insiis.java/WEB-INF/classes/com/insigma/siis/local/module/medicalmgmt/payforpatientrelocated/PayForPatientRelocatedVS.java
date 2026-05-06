/*    */ package WEB.com.insigma.siis.local.module.medicalmgmt.payforpatientrelocated;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.sys.print.PrintManager;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*    */ import com.insigma.siis.local.business.medicalmgmt.reimburseespecialexpensemgmt.bs.PayForEspeialServantDTO;
/*    */ import com.insigma.siis.local.business.medicalmgmt.reimburseespecialexpensemgmt.bs.PayForPatientRelocatedBS;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class PayForPatientRelocatedVS
/*    */   extends VSSupport
/*    */ {
/* 16 */   Long aaz002 = null;
/* 17 */   Long aaz308 = null;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public boolean isTheMan(PayForEspeialServantDTO pfesdto) throws NumberFormatException, AppException {
/* 26 */     PayForPatientRelocatedBS pfprbs = new PayForPatientRelocatedBS();
/* 27 */     return pfprbs.isTheMan(pfesdto.getAac001());
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public Double showMedAcc(PayForEspeialServantDTO pfesdto) throws AppException {
/* 36 */     PayForPatientRelocatedBS pfprbs = new PayForPatientRelocatedBS();
/* 37 */     return pfprbs.showMedAcc(pfesdto.getAac001());
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public Long save(PayForEspeialServantDTO pfesdto) throws AppException {
/* 46 */     PayForPatientRelocatedBS pfprbs = new PayForPatientRelocatedBS();
/*    */     try {
/* 48 */       this.aaz002 = BusinessLogBS.initializeBusLog("K10009", "1");
/* 49 */     } catch (Exception e) {
/* 50 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!", e);
/*    */     } 
/* 52 */     pfesdto.setAaz002(this.aaz002);
/* 53 */     Long aaz308 = pfprbs.save(pfesdto);
/*    */     
/* 55 */     PrintManager.addBillPrint("YW03010018", "", "ID " + aaz308, true, 1);
/* 56 */     return aaz308;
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
/*    */   public void audit(Long aaz002) throws AppException {
/* 68 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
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
/* 86 */       BusinessLogBS.auditBusLog(aaz002, "1", "1");
/* 87 */     } catch (Exception e) {
/* 88 */       throw new AppException("瀹℃牳浜嬩欢鍑洪敊", e);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\payforpatientrelocated\PayForPatientRelocatedVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
