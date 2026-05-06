/*     */ package WEB.com.insigma.siis.local.module.medicalmgmt.hospitalizeverify;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalexpenseverifymgmt.bs.DeductRetDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalexpenseverifymgmt.bs.MedDetListDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalexpenseverifymgmt.bs.OutpacientVerifyBS;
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
/*     */ 
/*     */ public class HospitalizeVerifyVS
/*     */   extends VSSupport
/*     */ {
/*     */   private Long aaz002;
/*     */   
/*     */   public List<?> applyQuery(ExpenseMasterDTO emdto) throws AppException {
/*  31 */     return (new OutpacientVerifyBS()).applyQuery(emdto);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public MedDetListDTO queryItem(MedDetListDTO mdldto) {
/*  39 */     return (new OutpacientVerifyBS()).queryItem(mdldto);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<?> queryFund(MedDetListDTO mdldto) {
/*  48 */     return (new OutpacientVerifyBS()).queryFund(mdldto);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public DeductRetDTO deductSave(MedDetListDTO mdldto) throws AppException {
/*     */     Long aaz002, aaz308;
/*  56 */     BusinessLogDTO logDto = new BusinessLogDTO();
/*  57 */     logDto.setAaa121("K10021");
/*     */     try {
/*  59 */       aaz002 = BusinessLogBS.initializeBusLog("K10021", "2");
/*  60 */       aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "KC36");
/*  61 */     } catch (Exception e) {
/*  62 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!");
/*     */     } 
/*  64 */     mdldto.setAaz002(aaz002);
/*  65 */     mdldto.setAaz308(aaz308);
/*     */     
/*  67 */     return (new OutpacientVerifyBS()).deductSave(mdldto);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public DeductRetDTO deductFundSave(MedDetListDTO mdldto) throws AppException {
/*     */     Long aaz002, aaz308;
/*  75 */     OutpacientVerifyBS bs = new OutpacientVerifyBS();
/*     */     
/*  77 */     BusinessLogDTO logDto = new BusinessLogDTO();
/*  78 */     logDto.setAaa121("K10022");
/*  79 */     if (mdldto.getAaz308() != null) {
/*  80 */       bs.deletefund(mdldto.getAaz308());
/*     */     }
/*     */     try {
/*  83 */       aaz002 = BusinessLogBS.initializeBusLog("K10021", "2");
/*  84 */       aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "KC36");
/*  85 */     } catch (Exception e) {
/*  86 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!");
/*     */     } 
/*  88 */     mdldto.setAaz002(aaz002);
/*  89 */     mdldto.setAaz308(aaz308);
/*  90 */     return bs.deductFundSave(mdldto);
/*     */   }
/*     */   
/*     */   public void changeFund(MedDetListDTO dto) throws AppException {
/*  94 */     OutpacientVerifyBS bs = new OutpacientVerifyBS();
/*     */     
/*     */     try {
/*  97 */       bs.changeFund(dto);
/*  98 */     } catch (Exception e) {
/*     */       
/* 100 */       throw new AppException("鍩洪噾鎵ｆ寮傚父");
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\hospitalizeverify\HospitalizeVerifyVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
