/*    */ package WEB.com.insigma.siis.local.module.injurymgmt.inhospital;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogDTO;
/*    */ import com.insigma.siis.local.business.injury.bs.OutpacientVerifyBS;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalexpenseverifymgmt.bs.DeductRetDTO;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalexpenseverifymgmt.bs.MedDetListDTO;
/*    */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs.ExpenseMasterDTO;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class InHospitalVS
/*    */   extends VSSupport
/*    */ {
/*    */   private Long aaz002;
/*    */   
/*    */   public List<?> applyQuery(ExpenseMasterDTO emdto) throws AppException {
/* 25 */     return (new OutpacientVerifyBS()).applyQuery(emdto);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public MedDetListDTO queryItem(MedDetListDTO mdldto) {
/* 34 */     return (new OutpacientVerifyBS()).queryItem(mdldto);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public List<?> queryFund(MedDetListDTO mdldto) {
/* 44 */     return (new OutpacientVerifyBS()).queryFund(mdldto);
/*    */   }
/*    */ 
/*    */   
/*    */   public DeductRetDTO deductSave(MedDetListDTO mdldto) throws AppException {
/*    */     Long aaz002, aaz308;
/* 50 */     BusinessLogDTO logDto = new BusinessLogDTO();
/* 51 */     logDto.setAaa121("K10021");
/*    */     try {
/* 53 */       aaz002 = BusinessLogBS.initializeBusLog("K10021", "2");
/* 54 */       aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "KC36");
/* 55 */     } catch (Exception e) {
/* 56 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!");
/*    */     } 
/* 58 */     mdldto.setAaz002(aaz002);
/* 59 */     mdldto.setAaz308(aaz308);
/* 60 */     return (new OutpacientVerifyBS()).deductSave(mdldto);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public DeductRetDTO deductFundSave(MedDetListDTO mdldto) throws AppException {
/*    */     Long aaz002, aaz308;
/* 67 */     OutpacientVerifyBS bs = new OutpacientVerifyBS();
/* 68 */     BusinessLogDTO logDto = new BusinessLogDTO();
/* 69 */     logDto.setAaa121("K10022");
/* 70 */     if (mdldto.getAaz308() != null) {
/* 71 */       bs.deletefund(mdldto.getAaz308());
/*    */     }
/*    */     
/*    */     try {
/* 75 */       aaz002 = BusinessLogBS.initializeBusLog("K10021", "2");
/* 76 */       aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "KC36");
/* 77 */     } catch (Exception e) {
/* 78 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!");
/*    */     } 
/* 80 */     mdldto.setAaz002(aaz002);
/* 81 */     mdldto.setAaz308(aaz308);
/* 82 */     return bs.deductFundSave(mdldto);
/*    */   }
/*    */   
/*    */   public void changeFund(MedDetListDTO dto) throws AppException {
/* 86 */     OutpacientVerifyBS bs = new OutpacientVerifyBS();
/*    */ 
/*    */     
/*    */     try {
/* 90 */       Long aaz002 = BusinessLogBS.initializeBusLog("K10021", "2");
/*    */       
/* 92 */       Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "KC35");
/* 93 */       dto.setAaz002(aaz002);
/* 94 */       dto.setAaz308(aaz308);
/* 95 */       bs.changeFund(dto);
/* 96 */     } catch (Exception e) {
/*    */       
/* 98 */       throw new AppException("鍩洪噾鎵ｆ寮傚父");
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\injurymgmt\inhospital\InHospitalVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
