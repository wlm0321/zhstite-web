/*    */ package WEB.com.insigma.siis.local.module.medicalmgmt.especialdiseasecalc;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.sys.print.PrintManager;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogDTO;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalexpensesallocatemgmt.bs.EspecialDiseaseCalcBS;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalexpensesallocatemgmt.bs.EspecialDiseaseCalcDTO;
/*    */ import java.sql.SQLException;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class EspecialDiseaseCalcVS
/*    */   extends VSSupport
/*    */ {
/*    */   private Long aaz002;
/*    */   private Long aaz308;
/*    */   
/*    */   public List<?> getEspecialDisease(EspecialDiseaseCalcDTO edcdto) {
/* 28 */     EspecialDiseaseCalcBS edcbs = new EspecialDiseaseCalcBS();
/* 29 */     return edcbs.getEspecialDisease(edcdto);
/*    */   }
/*    */   
/*    */   public void save(EspecialDiseaseCalcDTO edcdto) throws AppException, NumberFormatException, SQLException {
/* 33 */     EspecialDiseaseCalcBS edcbs = new EspecialDiseaseCalcBS();
/* 34 */     BusinessLogDTO logDto = new BusinessLogDTO();
/* 35 */     logDto.setAaa121("K10051");
/*    */     try {
/* 37 */       this.aaz002 = BusinessLogBS.initializeBusLog("K10051", "2");
/* 38 */       this.aaz308 = BusinessLogBS.initializeBusEvent(this.aaz002, "KFZ3");
/* 39 */     } catch (Exception e) {
/* 40 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!");
/*    */     } 
/* 42 */     edcdto.setAaz002(this.aaz002);
/* 43 */     edcdto.setAaz308(this.aaz308);
/* 44 */     edcbs.save(edcdto);
/* 45 */     String aae030 = edcdto.getAke010bg().replace("-", "");
/* 46 */     String aae031 = edcdto.getAke010ed().replace("-", "");
/* 47 */     PrintManager.addBillPrint("YW03010025", "", "AAE030 " + aae030 + " AAE031 " + aae031 + " AAZ107 " + edcdto.getAaz107(), true, 0);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\especialdiseasecalc\EspecialDiseaseCalcVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
