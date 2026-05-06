/*     */ package WEB.com.insigma.siis.local.module.oldagemgmt.archivesquery;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.comm.CommQueryBS;
/*     */ import com.insigma.odin.framework.comm.query.PageQueryData;
/*     */ import com.insigma.siis.local.business.oldage.bs.AlertQueryDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.ArchivesQueryDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.ArchivesQueryEventBS;
/*     */ import com.insigma.siis.local.business.oldage.bs.ArchivesQueryPayDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.BenefitOtherOncePayQueryDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.HistoryPayInfoDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.OldAccountDTO;
/*     */ import com.insigma.siis.local.common.BankAccount.BankAccountDTO;
/*     */ import com.insigma.siis.local.common.BankAccount.BankAccountPublic;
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
/*     */ public class ArchivesQueryVS
/*     */   extends VSSupport
/*     */ {
/*     */   public ArchivesQueryDTO retrieveArchives(Long aac001, String param1) throws AppException {
/*  30 */     return (new ArchivesQueryEventBS()).retrieveArchives(aac001, param1);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public BankAccountDTO getBankAcc(Long aac001) throws AppException {
/*  40 */     return BankAccountPublic.takeBindingBankCard(aac001);
/*     */   }
/*     */   public PageQueryData retriveMonthPayInfo(Long aac001, Long bgAae002, Long edAae002, String start, String limit) throws AppException {
/*  43 */     CommQueryBS bs = new CommQueryBS();
/*  44 */     String sql = "";
/*  45 */     if (bgAae002.longValue() <= edAae002.longValue() && bgAae002.longValue() != 0L) {
/*  46 */       sql = "select '' hz,t.eaz047,t.aae002,t.eae003,t.eac046,t.eic013,t.aae145,t.aae008,t.aae010,t.eaz049,t.aae009,t.eac014,t.eac015,t.eac016,t.aae013 from ac82 t where t.aac001=" + aac001 + " and t.eae003 in('10','11','13','16') and (t.aae002 between " + bgAae002 + " and " + edAae002 + ") order by t.aae002 desc";
/*  47 */     } else if (bgAae002.longValue() == 0L && edAae002.longValue() != 0L) {
/*  48 */       sql = "select '' hz,t.eaz047,t.aae002,t.eae003,t.eac046,t.eic013,t.aae145,t.aae008,t.aae010,t.eaz049,t.aae009,t.eac014,t.eac015,t.eac016,t.aae013 from ac82 t where t.aac001=" + aac001 + " and t.eae003 in('10','11','13','16') and (t.aae002 <=" + edAae002 + ") order by t.aae002 desc";
/*  49 */     } else if (bgAae002.longValue() != 0L && edAae002.longValue() == 0L) {
/*  50 */       sql = "select '' hz,t.eaz047,t.aae002,t.eae003,t.eac046,t.eic013,t.aae145,t.aae008,t.aae010,t.eaz049,t.aae009,t.eac014,t.eac015,t.eac016,t.aae013 from ac82 t where t.aac001=" + aac001 + " and t.eae003 in('10','11','13','16') and (t.aae002 >=" + bgAae002 + ") order by t.aae002 desc";
/*     */     } else {
/*  52 */       sql = "select '' hz,t.eaz047,t.aae002,t.eae003,t.eac046,t.eic013,t.aae145,t.aae008,t.aae010,t.eaz049,t.aae009,t.eac014,t.eac015,t.eac016,t.aae013 from ac82 t where t.aac001=" + aac001 + " and t.eae003 in('10','11','13','16') order by t.aae002 desc";
/*     */     } 
/*     */     
/*  55 */     return bs.query(sql, "SQL", (start == null) ? 0 : Integer.parseInt(start), Integer.parseInt(limit));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public List<ArchivesQueryPayDTO> retriveMonthPayInfo1(Long aac001, String bgAae002, String edAae002, String param1) throws AppException {
/*  61 */     return (new ArchivesQueryEventBS()).retriveMonthPayInfo1(aac001, bgAae002, edAae002, param1);
/*     */   }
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
/*     */   public List<HistoryPayInfoDTO> retrieveHisPayInfo(Long aac001, Long eaz047) throws AppException {
/*  75 */     return (new ArchivesQueryEventBS()).retrieveHisPayInfo(aac001, eaz047);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<OldAccountDTO> retrieveOldAccountInfo(Long aac001) throws AppException {
/*  84 */     return (new ArchivesQueryEventBS()).retrieveOldAccountInfo(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<AlertQueryDTO> AlertQuery(Long aac001) throws AppException {
/*  95 */     return (new ArchivesQueryEventBS()).AlertQuery(aac001);
/*     */   }
/*     */ 
/*     */   
/*     */   public List<BenefitOtherOncePayQueryDTO> BenefitOtherOncePay(Long aac001) throws AppException {
/* 100 */     return (new ArchivesQueryEventBS()).BenefitOtherOncePay(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ArchivesQueryDTO finddeadperson(Long aac001) throws AppException {
/* 112 */     return (new ArchivesQueryEventBS()).finddeadperson(aac001);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\oldagemgmt\archivesquery\ArchivesQueryVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
