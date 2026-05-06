/*    */ package WEB.com.insigma.siis.local.module.medicalmgmt.medmaternity;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.odin.framework.sys.print.PrintManager;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs.InjuryMaternityDTO;
/*    */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs.MedMaternityEventBS;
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
/*    */ public class MedMaternityVS
/*    */   extends VSSupport
/*    */ {
/*    */   public InjuryMaternityDTO checkPeople(Long aac001) throws AppException {
/* 28 */     return (new MedMaternityEventBS()).checkPeople(aac001);
/*    */   }
/*    */   
/*    */   public RetCodeDTO checkInfo(InjuryMaternityDTO imDTO) throws AppException {
/* 32 */     return (new MedMaternityEventBS()).checkInfo(imDTO);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public InjuryMaternityDTO subPro(String ekz030) throws AppException {
/* 42 */     MedMaternityEventBS meBS = new MedMaternityEventBS();
/* 43 */     return meBS.subPro(ekz030);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public ReturnCodeDTO save(InjuryMaternityDTO imDTO) throws AppException {
/* 51 */     Long aaz002 = BusinessLogBS.initializeBusLog("K10006", "2");
/* 52 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "KCIB");
/* 53 */     imDTO.setAaz002(aaz002);
/* 54 */     imDTO.setAaz308(aaz308);
/* 55 */     MedMaternityEventBS bs = new MedMaternityEventBS();
/* 56 */     ReturnCodeDTO recDTO = bs.save(imDTO);
/* 57 */     bs.setInjuryMaternityDTO(imDTO);
/* 58 */     AuditManager.addAudit(aaz002);
/* 59 */     PrintManager.addBillPrint("YW03010003", "", "ID " + recDTO.getEkz027(), true, 1);
/* 60 */     return recDTO;
/*    */   }
/*    */   
/*    */   public void audit(Long aaz002) throws AppException {}
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\medmaternity\MedMaternityVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
