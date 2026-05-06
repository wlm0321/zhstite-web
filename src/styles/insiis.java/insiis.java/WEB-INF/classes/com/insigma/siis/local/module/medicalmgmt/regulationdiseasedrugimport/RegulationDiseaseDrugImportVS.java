/*    */ package WEB.com.insigma.siis.local.module.medicalmgmt.regulationdiseasedrugimport;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.module.medicalmgmt.regulationdiseasedrugimport.RegulationDiseaseDrugImportBS;
/*    */ import com.insigma.siis.local.module.medicalmgmt.regulationdiseasedrugimport.RegulationDiseaseDrugImportDTO;
/*    */ import java.util.List;
/*    */ 
/*    */ public class RegulationDiseaseDrugImportVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<RegulationDiseaseDrugImportDTO> check(String listData) throws AppException {
/* 13 */     RegulationDiseaseDrugImportBS bs = new RegulationDiseaseDrugImportBS();
/* 14 */     return bs.check(listData);
/*    */   }
/*    */ 
/*    */   
/*    */   public void save(RegulationDiseaseDrugImportDTO dto) throws AppException {
/* 19 */     RegulationDiseaseDrugImportBS bs = new RegulationDiseaseDrugImportBS();
/* 20 */     bs.save(dto);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\regulationdiseasedrugimport\RegulationDiseaseDrugImportVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
