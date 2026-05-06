/*    */ package WEB.com.insigma.siis.local.module.medicalmgmt.payforespecialoutpacient;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.odin.framework.sys.print.PrintManager;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonnelInsuranceBS;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.medicalmgmt.common.bs.MedicalCommonBS;
/*    */ import com.insigma.siis.local.business.medicalmgmt.reimburseespecialexpensemgmt.bs.PayforespecialoutpacientBS;
/*    */ import com.insigma.siis.local.business.medicalmgmt.reimburseespecialexpensemgmt.bs.PayforespecialoutpacientDTO;
/*    */ import com.insigma.siis.local.business.medicalmgmt.reimburseespecialexpensemgmt.bs.PayforespecialoutpacientQueryDTO;
/*    */ import java.util.HashMap;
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
/*    */ public class PayforespecialoutpacientVS
/*    */   extends VSSupport
/*    */ {
/*    */   Long aaz002;
/*    */   
/*    */   public PayforespecialoutpacientQueryDTO isEspPacient(Long aac001) throws AppException {
/* 31 */     MedicalCommonBS mcBS = new MedicalCommonBS();
/* 32 */     String dylb = MedicalCommonBS.getPerMedType(aac001);
/* 33 */     PayforespecialoutpacientQueryDTO pepqDTO = new PayforespecialoutpacientQueryDTO();
/* 34 */     if (dylb.equals("31") || dylb.equals("35") || dylb.equals("13") || dylb.equals("19") || dylb.equals("23") || dylb.equals("27") || dylb.equals("24") || dylb.equals("32") || dylb.equals("36") || dylb.equals("34")) {
/* 35 */       pepqDTO.setAac001(aac001);
/*    */     } else {
/* 37 */       throw new AppException("璇ヤ汉鍛樹笉鏄壒娈婁汉鍛?");
/*    */     } 
/* 39 */     PayforespecialoutpacientBS pfopBS = new PayforespecialoutpacientBS();
/* 40 */     pfopBS.setAkc021(dylb);
/* 41 */     return pfopBS.isEspPacient(aac001);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public PayforespecialoutpacientDTO queryItemInfo(PayforespecialoutpacientQueryDTO pqDTO) throws AppException {
/* 50 */     return (new PayforespecialoutpacientBS()).queryExpense(pqDTO);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public Long savePayForEsp(PayforespecialoutpacientDTO ppDTO) throws AppException {
/*    */     try {
/* 60 */       this.aaz002 = BusinessLogBS.initializeBusLog("K10003", "2");
/* 61 */     } catch (Exception e) {
/* 62 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!");
/*    */     } 
/* 64 */     PayforespecialoutpacientBS pfBS = new PayforespecialoutpacientBS();
/* 65 */     ppDTO.setAaz002(this.aaz002);
/* 66 */     pfBS.setAaz002(this.aaz002);
/* 67 */     ppDTO.setAaz308(BusinessLogBS.initializeBusEvent(this.aaz002, "KCI9"));
/* 68 */     HashMap<Object, Object> tmp = new HashMap<Object, Object>();
/*    */     try {
/* 70 */       tmp = MedicalCommonBS.getQualification(ppDTO.getAac001(), HBUtil.getSysdate());
/* 71 */     } catch (Exception e) {
/* 72 */       e.printStackTrace();
/*    */     } 
/* 74 */     ppDTO.setEae020((String)tmp.get(Integer.valueOf(1)));
/* 75 */     PersonnelInsuranceBS piBS = new PersonnelInsuranceBS();
/* 76 */     ppDTO.setAaz159(piBS.getPersonnelInsuranceOne(ppDTO.getAac001().longValue(), ppDTO.getEae020()).getAaz159());
/* 77 */     ppDTO.setAaz001(piBS.getPersonnelInsuranceOne(ppDTO.getAac001().longValue(), ppDTO.getEae020()).getAaz001());
/* 78 */     ppDTO.setEka019("32");
/* 79 */     Long aaz3081 = pfBS.saveEspInfo(ppDTO);
/* 80 */     PrintManager.addBillPrint("YW03010019", "", "JZID " + aaz3081, true, 1);
/* 81 */     return aaz3081;
/*    */   }
/*    */   public Long getAaz002() {
/* 84 */     return this.aaz002;
/*    */   }
/*    */   public void setAaz002(Long aaz002) {
/* 87 */     this.aaz002 = aaz002;
/*    */   }
/*    */   
/*    */   public Double updateExpense(Long aaz216, Long aaz217) throws AppException {
/* 91 */     return (new PayforespecialoutpacientBS()).updateExpense(aaz216, aaz217);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\payforespecialoutpacient\PayforespecialoutpacientVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
