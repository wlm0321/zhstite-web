/*    */ package WEB.com.insigma.siis.local.module.medicalmgmt.institusection;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.medicalmgmt.diseasecatalogmgmt.bs.DiseaseCategoryDTO;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalorganizationmgmt.bs.HospLimitedItemDTO;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalorganizationmgmt.bs.InstitusectionEventBS;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalorganizationmgmt.bs.OrgInstitusectionDTO;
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
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class InstitusectionVS
/*    */   extends VSSupport
/*    */ {
/*    */   public DiseaseCategoryDTO getIme(String ekz021) throws AppException {
/* 28 */     return (new InstitusectionEventBS()).getIme(ekz021);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public List<HospLimitedItemDTO> query(OrgInstitusectionDTO oiDTO) throws AppException {
/* 38 */     return (new InstitusectionEventBS()).query(oiDTO);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public List<HospLimitedItemDTO> queryInfo(OrgInstitusectionDTO oiDTO) throws AppException {
/* 48 */     return (new InstitusectionEventBS()).queryInfo(oiDTO);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(OrgInstitusectionDTO oiDTO) throws AppException {
/* 56 */     InstitusectionEventBS bs = new InstitusectionEventBS();
/* 57 */     bs.save(oiDTO);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\institusection\InstitusectionVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
