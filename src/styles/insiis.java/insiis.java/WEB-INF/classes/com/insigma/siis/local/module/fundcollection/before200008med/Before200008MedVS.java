/*     */ package WEB.com.insigma.siis.local.module.fundcollection.before200008med;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.sys.print.PrintManager;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ArchiveregDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonnelInsuranceBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.Ac45DTO;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.Before2008MedBS;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.Fill;
/*     */ import com.insigma.siis.local.module.fundcollection.before200008med.Before200008MedDTO;
/*     */ import com.insigma.siis.local.util.KeyAndValueDTO;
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
/*     */ public class Before200008MedVS
/*     */   extends VSSupport
/*     */ {
/*     */   public List<KeyAndValueDTO<Long, String>> getOrg(Long aac001) throws AppException {
/*  31 */     List<KeyAndValueDTO<Long, String>> list = (new PersonnelInsuranceBS()).getPersonnelInsuranceCompany(aac001.longValue());
/*  32 */     return list;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ArchiveregDTO getMedInsInf(Long aac001, Long aaz001) throws AppException {
/*  43 */     Before2008MedBS bs = new Before2008MedBS();
/*     */     
/*  45 */     return bs.getMedInsInf(aac001, aaz001);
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<Ac45DTO> calculate(String aaa121, Long aae041, Long aae042, double aae180, Long aaz157, Long aaz159, String aae140, String aab033, Long eac003, String eaa035) throws AppException {
/*  64 */     Fill fill = new Fill();
/*  65 */     List<Fill.Parameters> listParameters = null;
/*     */     
/*  67 */     if (eac003 == null || eac003.longValue() == 0L) {
/*  68 */       eac003 = Long.valueOf((aae042.longValue() / 100L - aae041.longValue() / 100L) * 12L + aae042.longValue() % 100L - aae041.longValue() % 100L);
/*     */     }
/*  70 */     listParameters = fill.getParameterList(aae041, aae042, aae180, aaz157, aaz159, aae140, aab033, eac003, eaa035);
/*  71 */     List<Ac45DTO> list = fill.calculateExtends(aaa121, listParameters, false, "0");
/*  72 */     return list;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object save(Before200008MedDTO befroe200008medDTO) throws AppException {
/*  81 */     String aaa121 = befroe200008medDTO.getAaa121();
/*  82 */     String aab033 = befroe200008medDTO.getAab033();
/*  83 */     String eaa035 = befroe200008medDTO.getEaa035();
/*  84 */     Fill fill = new Fill();
/*  85 */     List<Fill.Parameters> lists = null;
/*  86 */     String aae140 = befroe200008medDTO.getAae140();
/*  87 */     Long aae041 = befroe200008medDTO.getAae041();
/*  88 */     Long aae042 = befroe200008medDTO.getAae042();
/*  89 */     Double aae180 = befroe200008medDTO.getAae180();
/*  90 */     Long aaz157 = befroe200008medDTO.getAaz157();
/*  91 */     Long aaz159 = befroe200008medDTO.getAaz159();
/*  92 */     Long eac003 = befroe200008medDTO.getEac003();
/*  93 */     if (eac003 == null || eac003.longValue() == 0L) {
/*  94 */       eac003 = Long.valueOf((aae042.longValue() / 100L - aae041.longValue() / 100L) * 12L + aae042.longValue() % 100L - aae041.longValue() % 100L);
/*     */     }
/*  96 */     lists = fill.getParameterList(aae041, aae042, aae180.doubleValue(), aaz157, aaz159, aae140, aab033, eac003, eaa035);
/*  97 */     Long sno = fill.save(aaa121, lists, "0");
/*  98 */     AuditManager.addAudit(sno);
/*  99 */     if (befroe200008medDTO.getEaa035().equals("2")) {
/* 100 */       PrintManager.addBillPrint("YW01010015", "", "sno " + sno, true, 1);
/*     */     }
/* 102 */     return sno;
/*     */   }
/*     */   
/*     */   public void audit(Long businessID) throws AppException {
/* 106 */     Fill f = new Fill();
/* 107 */     f.setSno(businessID);
/* 108 */     f.audit();
/* 109 */     BusinessLogBS.auditBusLog(businessID, "1", "1");
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\fundcollection\before200008med\Before200008MedVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
