/*    */ package WEB.com.insigma.siis.local.module.medicalmgmt.psespdiseasemgmt;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.medicalmgmt.diseasecatalogmgmt.bs.EspDiseaseCatalogDTO;
/*    */ import com.insigma.siis.local.business.medicalmgmt.diseasecatalogmgmt.bs.ItemListDTO;
/*    */ import com.insigma.siis.local.business.medicalmgmt.diseasecatalogmgmt.bs.PsEspDiseaseMgmtEventBS;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalorganizationmgmt.bs.OrgInstitusectionDTO;
/*    */ import com.insigma.siis.local.util.KeyAndValueDTO;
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
/*    */ 
/*    */ 
/*    */ 
/*    */ public class PsEspDiseaseMgmtVS
/*    */   extends VSSupport
/*    */ {
/*    */   public ItemListDTO checkPeople(Long aac001) throws AppException {
/* 32 */     return (new PsEspDiseaseMgmtEventBS()).checkPeople(aac001);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public List<KeyAndValueDTO> getAka035KeyAndValue(OrgInstitusectionDTO oiDTO) throws AppException {
/* 43 */     return (new PsEspDiseaseMgmtEventBS()).getAka035KeyAndValue(oiDTO);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public ItemListDTO getInfo(EspDiseaseCatalogDTO edcDTO) throws AppException {
/* 53 */     return (new PsEspDiseaseMgmtEventBS()).getInfo(edcDTO);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public ItemListDTO queryInfo(EspDiseaseCatalogDTO edcDTO) throws AppException {
/* 63 */     return (new PsEspDiseaseMgmtEventBS()).queryInfo(edcDTO);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(ItemListDTO ilDTO) throws AppException {
/* 72 */     PsEspDiseaseMgmtEventBS bs = new PsEspDiseaseMgmtEventBS();
/* 73 */     bs.save(ilDTO);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void doAdd(EspDiseaseCatalogDTO edcDTO) throws AppException {
/* 82 */     PsEspDiseaseMgmtEventBS bs = new PsEspDiseaseMgmtEventBS();
/* 83 */     bs.doAdd(edcDTO);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\psespdiseasemgmt\PsEspDiseaseMgmtVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
