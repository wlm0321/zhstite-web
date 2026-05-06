/*    */ package WEB.com.insigma.siis.local.module.civilcheckmgmt.producereport;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.odin.framework.sys.print.PrintManager;
/*    */ import com.insigma.siis.local.business.civilcheckmgmt.producereport.ProduceReportBS;
/*    */ import com.insigma.siis.local.business.civilmgmt.bs.HK25DTO;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.module.civilcheckmgmt.producereport.ProduceReportFormDTO;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class ProduceReportVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<HK25DTO> takeHK25(Long aac001) throws AppException {
/* 21 */     return (new ProduceReportBS()).takeInfo(aac001);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public ProduceReportFormDTO checkPerson(Long hkc001) throws AppException {
/* 31 */     return (new ProduceReportBS()).checkPerson(hkc001);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(ProduceReportFormDTO dto) throws AppException {
/* 42 */     Long aaz002 = BusinessLogBS.initializeBusLog("H10006", "2");
/*    */     
/* 44 */     (new ProduceReportBS()).save(dto);
/* 45 */     PrintManager.addBillPrint("JX04010108", " ", "hkc001 " + dto.getHkc001(), true, 1);
/* 46 */     PrintManager.addBillPrint("JX04010109", " ", "hkc001 " + dto.getHkc001(), true, 1);
/* 47 */     PrintManager.addBillPrint("04010102", " ", "hkc001 " + dto.getHkc001(), true, 1);
/* 48 */     AuditManager.addAudit(aaz002);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\civilcheckmgmt\producereport\ProduceReportVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
