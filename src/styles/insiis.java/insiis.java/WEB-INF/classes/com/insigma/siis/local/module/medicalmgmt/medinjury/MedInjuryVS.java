/*    */ package WEB.com.insigma.siis.local.module.medicalmgmt.medinjury;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.odin.framework.sys.print.PrintManager;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs.InjuryMaternityDTO;
/*    */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs.MedInjuryEventBS;
/*    */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs.RetCodeDTO;
/*    */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs.ReturnCodeDTO;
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
/*    */ public class MedInjuryVS
/*    */   extends VSSupport
/*    */ {
/*    */   public InjuryMaternityDTO checkPeople(Long aac001) throws AppException {
/* 28 */     return (new MedInjuryEventBS()).checkPeople(aac001);
/*    */   }
/*    */   
/*    */   public RetCodeDTO checkInfo(InjuryMaternityDTO imDTO) throws AppException {
/* 32 */     return (new MedInjuryEventBS()).checkInfo(imDTO);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public ReturnCodeDTO save(InjuryMaternityDTO imDTO) throws AppException {
/* 40 */     Long aaz002 = BusinessLogBS.initializeBusLog("K10005", "2");
/* 41 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "KCIB");
/* 42 */     imDTO.setAaz002(aaz002);
/* 43 */     imDTO.setAaz308(aaz308);
/* 44 */     MedInjuryEventBS bs = new MedInjuryEventBS();
/* 45 */     ReturnCodeDTO recDTO = bs.save(imDTO);
/* 46 */     bs.setInjuryMaternityDTO(imDTO);
/* 47 */     AuditManager.addAudit(aaz002);
/* 48 */     PrintManager.addBillPrint("YW03010002", "", "ID " + recDTO.getEkz027(), true, 1);
/* 49 */     return recDTO;
/*    */   }
/*    */   
/*    */   public void audit(Long aaz002) throws AppException {}
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\medinjury\MedInjuryVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
