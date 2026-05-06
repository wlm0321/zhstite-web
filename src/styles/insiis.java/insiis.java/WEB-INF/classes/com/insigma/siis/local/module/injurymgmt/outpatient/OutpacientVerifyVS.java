/*     */ package WEB.com.insigma.siis.local.module.injurymgmt.outpatient;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogDTO;
/*     */ import com.insigma.siis.local.business.injury.bs.OutpacientVerifyBS;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalexpenseverifymgmt.bs.DeductRetDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalexpenseverifymgmt.bs.MedDetListDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs.ExpenseMasterDTO;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class OutpacientVerifyVS
/*     */   extends VSSupport
/*     */ {
/*     */   private Long aaz002;
/*     */   
/*     */   public List<?> applyQuery(ExpenseMasterDTO emdto) throws AppException {
/*  30 */     return (new OutpacientVerifyBS()).applyQuery(emdto);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public MedDetListDTO queryItem(MedDetListDTO mdldto) {
/*  38 */     return (new OutpacientVerifyBS()).queryItem(mdldto);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<?> queryFund(MedDetListDTO mdldto) {
/*  47 */     return (new OutpacientVerifyBS()).queryFund(mdldto);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public DeductRetDTO deductSave(MedDetListDTO mdldto) throws AppException {
/*     */     Long aaz002, aaz308;
/*  55 */     BusinessLogDTO logDto = new BusinessLogDTO();
/*  56 */     logDto.setAaa121("K10022");
/*     */     try {
/*  58 */       aaz002 = BusinessLogBS.initializeBusLog("K10022", "2");
/*  59 */       aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "KC36");
/*  60 */     } catch (Exception e) {
/*  61 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!");
/*     */     } 
/*  63 */     mdldto.setAaz002(aaz002);
/*  64 */     mdldto.setAaz308(aaz308);
/*     */     
/*  66 */     return (new OutpacientVerifyBS()).deductSave(mdldto);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public DeductRetDTO deductFundSave(MedDetListDTO mdldto) throws AppException {
/*     */     Long aaz002, aaz308;
/*  74 */     OutpacientVerifyBS bs = new OutpacientVerifyBS();
/*     */     
/*  76 */     BusinessLogDTO logDto = new BusinessLogDTO();
/*  77 */     logDto.setAaa121("K10022");
/*  78 */     if (mdldto.getAaz308() != null) {
/*  79 */       bs.deletefund(mdldto.getAaz308());
/*     */     }
/*     */     try {
/*  82 */       aaz002 = BusinessLogBS.initializeBusLog("K10022", "2");
/*  83 */       aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "KC36");
/*  84 */     } catch (Exception e) {
/*  85 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!");
/*     */     } 
/*  87 */     mdldto.setAaz002(aaz002);
/*  88 */     mdldto.setAaz308(aaz308);
/*  89 */     return bs.deductFundSave(mdldto);
/*     */   }
/*     */   
/*     */   public void changeFund(MedDetListDTO dto) throws AppException {
/*  93 */     OutpacientVerifyBS bs = new OutpacientVerifyBS();
/*     */     
/*     */     try {
/*  96 */       Long aaz002 = BusinessLogBS.initializeBusLog("K10022", "2");
/*  97 */       Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "KC35");
/*  98 */       dto.setAaz002(aaz002);
/*  99 */       dto.setAaz308(aaz308);
/* 100 */       bs.changeFund(dto);
/* 101 */     } catch (Exception e) {
/*     */       
/* 103 */       throw new AppException("鍩洪噾鎵ｆ寮傚父");
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\injurymgmt\outpatient\OutpacientVerifyVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
