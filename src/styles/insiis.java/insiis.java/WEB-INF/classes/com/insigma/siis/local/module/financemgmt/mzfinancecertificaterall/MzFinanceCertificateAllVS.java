/*     */ package WEB.com.insigma.siis.local.module.financemgmt.mzfinancecertificaterall;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogDTO;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ import com.insigma.siis.local.business.finance.bs.Ad13DTO;
/*     */ import com.insigma.siis.local.business.finance.bs.BrowseFinanceCertificateDTO;
/*     */ import com.insigma.siis.local.business.finance.bs.CreateFinanceCertificateDTO;
/*     */ import com.insigma.siis.local.business.finance.bs.FinanceCertificateBS;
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
/*     */ public class MzFinanceCertificateAllVS
/*     */   extends VSSupport
/*     */ {
/*     */   private Long sno;
/*     */   
/*     */   public List<Ad13DTO> getAd13(String ead005, String aaa121_s, String ead040, String ead130, String begin_time, String end_time, String ead041s, String aaa122, String eac001) throws AppException {
/*  39 */     return (new FinanceCertificateBS()).getAd13(ead005, aaa121_s, ead040, ead130, begin_time, end_time, ead041s, aaa122, eac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<BrowseFinanceCertificateDTO> BrowseFinanceCertificate(String ead028, String ead005, String aaa121, String ead040) throws AppException {
/*  49 */     return (new FinanceCertificateBS()).BrowseFinanceCertificate(ead028, ead005, aaa121, ead040);
/*     */   }
/*     */   
/*     */   public Object CreateFinanceCertificate(CreateFinanceCertificateDTO dto) throws AppException {
/*  53 */     BusinessLogDTO logDto = new BusinessLogDTO();
/*  54 */     logDto.setAaa121("D10100");
/*     */     
/*     */     try {
/*  57 */       this.sno = BusinessLogBS.initializeBusLog("D10100", "1");
/*     */     
/*     */     }
/*  60 */     catch (Exception e) {
/*  61 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!");
/*     */     } 
/*  63 */     dto.setSno(this.sno);
/*  64 */     FinanceCertificateBS fbs = new FinanceCertificateBS(dto);
/*     */ 
/*     */ 
/*     */     
/*  68 */     AuditManager.addAudit(this.sno);
/*  69 */     return fbs.save();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit(Long businessID) throws AppException {
/*  79 */     BusinessLogBS.eventAudit(businessID, (IEventAudit)new Object(this));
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
/*  92 */     BusinessLogBS.auditBusLog(businessID, "1", "1");
/*     */   }
/*     */   
/*     */   public Long getSno() {
/*  96 */     return this.sno;
/*     */   }
/*     */   
/*     */   public void setSno(Long sno) {
/* 100 */     this.sno = sno;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\financemgmt\mzfinancecertificaterall\MzFinanceCertificateAllVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
