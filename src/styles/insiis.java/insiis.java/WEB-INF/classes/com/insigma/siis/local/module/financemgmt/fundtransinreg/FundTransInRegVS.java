/*     */ package WEB.com.insigma.siis.local.module.financemgmt.fundtransinreg;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogDTO;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ import com.insigma.siis.local.business.finance.bs.Ad54DTO;
/*     */ import com.insigma.siis.local.business.finance.bs.Ad91DTO;
/*     */ import com.insigma.siis.local.business.finance.bs.FundTransInRegEventBS;
/*     */ import com.insigma.siis.local.business.finance.bs.FundTransinAlterBS;
/*     */ import com.insigma.siis.local.business.finance.bs.PublicDefrayal;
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
/*     */ public class FundTransInRegVS
/*     */   extends VSSupport
/*     */ {
/*     */   private Long sno;
/*     */   
/*     */   public Long save(Ad54DTO dto) throws AppException {
/*  47 */     BusinessLogDTO logDto = new BusinessLogDTO();
/*  48 */     logDto.setAaa121(dto.getAaa121());
/*     */     
/*     */     try {
/*  51 */       this.sno = BusinessLogBS.initializeBusLog(dto.getAaa121(), "1");
/*  52 */     } catch (Exception e) {
/*  53 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!");
/*     */     } 
/*  55 */     dto.setSno(this.sno);
/*  56 */     FundTransInRegEventBS fbs = new FundTransInRegEventBS(dto);
/*  57 */     fbs.save();
/*     */     
/*  59 */     AuditManager.addAudit(this.sno);
/*  60 */     return this.sno;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit(Long sno) throws AppException {
/*  70 */     BusinessLogBS.eventAudit(sno, (IEventAudit)new Object(this));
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
/*     */     try {
/*  83 */       BusinessLogBS.auditBusLog(sno, "1", "1");
/*  84 */     } catch (Exception e) {
/*  85 */       throw new AppException("瀹℃牳浜嬩欢鍑洪敊", e);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<KeyAndValueDTO<Long, String>> getCommunityBulwarkAccount(String aaa121) throws AppException {
/*  96 */     return (new PublicDefrayal()).getCommunityBulwarkAccount(aaa121);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<KeyAndValueDTO<String, String>> getDataDictionary(String aae140) throws AppException {
/* 106 */     return (new FundTransInRegEventBS()).getDataDictionary(aae140);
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
/*     */   public boolean repeatcheck(String parm, String aac003, Double ead041) throws AppException {
/* 118 */     return (new FundTransInRegEventBS()).checkdetails(parm, aac003, ead041);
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
/*     */   public List<Ad91DTO> getPersonName(String aae140, Long aaz001, Long ead014, Long aae002, String ead131, String ead138, String aae135, String aac003) throws AppException {
/* 131 */     return (new FundTransinAlterBS()).getAd91Name(aae140, aaz001, ead014, aae002, ead131, ead138, aae135, aac003);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\financemgmt\fundtransinreg\FundTransInRegVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
