/*     */ package WEB.com.insigma.siis.local.module.accoutmgmt.oldaccountbalanceaccrual;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.siis.local.business.accountmanage.bs.OldAccountBalanceAccrualDTO;
/*     */ import com.insigma.siis.local.business.accountmanage.bs.OldageAccountBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ArchiveregDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonnelInsuranceBS;
/*     */ import com.insigma.siis.local.business.common.bs.YearCal;
/*     */ import com.insigma.siis.local.util.KeyAndValueDTO;
/*     */ import java.util.ArrayList;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class OldAccountBalanceAccrualVS
/*     */   extends VSSupport
/*     */ {
/*     */   public List<KeyAndValueDTO> getAae140KeyAndValue(Long aac001) throws AppException {
/*  54 */     PersonPublicBS bs = new PersonPublicBS();
/*  55 */     List<KeyAndValueDTO> lst = bs.getAae140KeyAndValue(aac001, "1");
/*  56 */     if (lst.size() == 0) {
/*  57 */       lst = bs.getAae140KeyAndValue(aac001, "4");
/*     */     }
/*  59 */     List<KeyAndValueDTO> lst2 = new ArrayList<KeyAndValueDTO>();
/*  60 */     for (int i = 0; i < lst.size(); i++) {
/*  61 */       KeyAndValueDTO dto = lst.get(i);
/*  62 */       if (dto.getKey() != null && (dto.getKey().toString().equalsIgnoreCase("10") || dto.getKey().toString().equalsIgnoreCase("11"))) {
/*  63 */         lst2.add(dto);
/*     */       }
/*     */     } 
/*  66 */     return lst2;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void save(OldAccountBalanceAccrualDTO oldAccountBalanceAccrualDTO) throws AppException {
/*  76 */     PersonPublicBS bs = new PersonPublicBS();
/*  77 */     PersonnelInsuranceBS insureBs = new PersonnelInsuranceBS();
/*  78 */     List<ArchiveregDTO.ArchiveInsurePara> dtoLst = insureBs.getPersonnelInsuranceInfo(oldAccountBalanceAccrualDTO.getAac001(), 
/*  79 */         "1", "1", oldAccountBalanceAccrualDTO.getAae140());
/*  80 */     if (dtoLst.size() == 0) {
/*  81 */       dtoLst = insureBs.getPersonnelInsuranceInfo(oldAccountBalanceAccrualDTO.getAac001(), 
/*  82 */           "1", "3", oldAccountBalanceAccrualDTO.getAae140());
/*     */     }
/*  84 */     if (dtoLst.size() == 0) {
/*  85 */       dtoLst = insureBs.getPersonnelInsuranceInfo(oldAccountBalanceAccrualDTO.getAac001(), 
/*  86 */           "4", "3", oldAccountBalanceAccrualDTO.getAae140());
/*     */     }
/*  88 */     Long aaz159 = null;
/*  89 */     String aae140 = null;
/*  90 */     for (int i = 0; i < dtoLst.size(); i++) {
/*  91 */       ArchiveregDTO.ArchiveInsurePara p = dtoLst.get(0);
/*  92 */       aaz159 = p.getAaz159();
/*     */     } 
/*  94 */     if (aaz159 == null) {
/*  95 */       throw new AppException("璇ヤ汉鍛樻棤缁撹浆鐨勫吇鑰佽处鎴蜂俊鎭?);
/*     */     }
/*  97 */     if (oldAccountBalanceAccrualDTO.getFlag().equalsIgnoreCase("2")) {
/*  98 */       OldageAccountBS.deleteAccountByAaz159(aaz159);
/*     */     }
/* 100 */     aae140 = bs.getAae140ByAaz159(aaz159);
/* 101 */     Long eac038 = oldAccountBalanceAccrualDTO.getEac038();
/* 102 */     String eac040 = oldAccountBalanceAccrualDTO.getEac040();
/* 103 */     YearCal yearBs = new YearCal();
/* 104 */     Long year = yearBs.getYear(aae140, eac038);
/* 105 */     OldageAccountBS.getAccountBalanceacCrual(aaz159, year, aae140, eac038, eac040, oldAccountBalanceAccrualDTO.getAac001());
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\accoutmgmt\oldaccountbalanceaccrual\OldAccountBalanceAccrualVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
