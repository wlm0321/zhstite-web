/*    */ package WEB.com.insigma.siis.local.module.medicalmgmt.chronicdiseasedrugsimport;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalcatalogmgmt.bs.ChronicDiseaseDrugsImportBS;
/*    */ import com.insigma.siis.local.module.medicalmgmt.chronicdiseasedrugsimport.ChronicDiseaseDrugImportDTO;
/*    */ import java.util.List;
/*    */ 
/*    */ public class ChronicDiseaseDrugImportVS
/*    */   extends VSSupport {
/*    */   public List<ChronicDiseaseDrugImportDTO> check(String listData) throws AppException {
/* 12 */     ChronicDiseaseDrugsImportBS bs = new ChronicDiseaseDrugsImportBS();
/* 13 */     return bs.check(listData);
/*    */   }
/*    */ 
/*    */   
/*    */   public void save(ChronicDiseaseDrugImportDTO dto) throws AppException {
/* 18 */     ChronicDiseaseDrugsImportBS bs = new ChronicDiseaseDrugsImportBS();
/* 19 */     bs.save(dto);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\chronicdiseasedrugsimport\ChronicDiseaseDrugImportVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
