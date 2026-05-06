/*     */ package WEB.com.insigma.siis.local.module.medicalmgmt.bankCorporateDirectLinkage;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.siis.local.business.finance.bs.BankInfo;
/*     */ import com.insigma.siis.local.business.finance.bs.QueryCityCodeDTO;
/*     */ import com.insigma.siis.local.business.finance.bs.TransferDetailsInfo;
/*     */ import com.insigma.siis.local.business.finance.bs.UnionBankNoDTO;
/*     */ import com.insigma.siis.local.business.finance.entity.TransactionDetailst;
/*     */ import com.insigma.siis.local.business.finance.entity.TransferDetails;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalexpenseverifymgmt.bs.RequestBankCorporateDirectLinkageBS;
/*     */ import com.insigma.siis.local.module.medicalmgmt.bankCorporateDirectLinkage.QueryUnionBankNoDTO;
/*     */ import com.insigma.siis.local.module.medicalmgmt.bankCorporateDirectLinkage.TransferAccountsDTO;
/*     */ import com.insigma.siis.local.module.medicalmgmt.bankCorporateDirectLinkage.TransferDetailsDTO;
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
/*     */ 
/*     */ public class TransferAccountsVS
/*     */   extends VSSupport
/*     */ {
/*     */   private static final String TransferDetailsType = "1";
/*     */   
/*     */   public List<TransferDetailsDTO> queryTransferAccounts(TransferAccountsDTO taDTO) throws AppException {
/*  36 */     return (new RequestBankCorporateDirectLinkageBS()).queryTransferAccounts(taDTO, "1");
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void transferAccounts(TransferAccountsDTO taDTO) throws AppException {
/*  44 */     (new RequestBankCorporateDirectLinkageBS()).transferAccounts(taDTO);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<TransactionDetailst> queryTheDetail(TransferDetailsInfo tdInfo) throws AppException {
/*  52 */     return (new RequestBankCorporateDirectLinkageBS()).queryTheDetail(tdInfo);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<TransferDetails> queryTransferAccountsResults(String batchNoStr) throws AppException {
/*  60 */     return (new RequestBankCorporateDirectLinkageBS()).transferResultEnquiry(batchNoStr);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<TransferDetailsDTO> queryTransferAccounts2(TransferAccountsDTO taDTO) throws AppException {
/*  67 */     return (new RequestBankCorporateDirectLinkageBS()).queryTransferAccounts(taDTO, taDTO.getStateOfPayment());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<TransferDetailsDTO> queryTransferAccounts3(TransferAccountsDTO taDTO) throws AppException {
/*  74 */     return (new RequestBankCorporateDirectLinkageBS()).queryTransferAccounts(taDTO, taDTO.getStateOfPayment());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void ModificationTransferAccounts(TransferDetailsDTO tdDTO) throws AppException {
/*  82 */     (new RequestBankCorporateDirectLinkageBS()).ModificationTransferAccounts(tdDTO);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void sendBack(String orderNoStr) throws AppException {
/*  90 */     (new RequestBankCorporateDirectLinkageBS()).sendBack(orderNoStr);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void queryProvinceCode(String a) throws AppException {
/*  98 */     (new RequestBankCorporateDirectLinkageBS()).queryProvinceCode();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void queryCityCode(QueryCityCodeDTO qcDTO) throws AppException {
/* 106 */     (new RequestBankCorporateDirectLinkageBS()).queryCityCode(qcDTO);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<BankInfo> queryUnionBankNo(QueryUnionBankNoDTO qubDTO) throws AppException {
/* 114 */     return ((UnionBankNoDTO)(new RequestBankCorporateDirectLinkageBS()).queryUnionBankNo(qubDTO).getResponseBody()).getIBankInfo();
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\bankCorporateDirectLinkage\TransferAccountsVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
