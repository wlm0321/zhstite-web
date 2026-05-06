/*     */ package WEB.com.insigma.siis.local.module.financemgmt.jgsocializedpayment;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.finance.bs.Ad11DTO;
/*     */ import com.insigma.siis.local.business.finance.bs.DisposablePaymentDetailDTO;
/*     */ import com.insigma.siis.local.business.finance.bs.PublicDefrayal;
/*     */ import com.insigma.siis.local.module.financemgmt.socializedpayment.SocializedPaymentDTO;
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
/*     */ public class JgSocializedPaymentVS
/*     */   extends VSSupport
/*     */ {
/*     */   private Long sno;
/*     */   private String aaa121s;
/*     */   private SocializedPaymentDTO dtos;
/*     */   private String aaa121;
/*     */   public Long aae002s;
/*     */   
/*     */   public String getAaa121() {
/*  44 */     return this.aaa121;
/*     */   }
/*     */   
/*     */   public void setAaa121(String aaa121) {
/*  48 */     this.aaa121 = aaa121;
/*     */   }
/*     */   
/*     */   public SocializedPaymentDTO getDtos() {
/*  52 */     return this.dtos;
/*     */   }
/*     */   
/*     */   public void setDtos(SocializedPaymentDTO dtos) {
/*  56 */     this.dtos = dtos;
/*     */   }
/*     */   
/*     */   public String getAaa121s() {
/*  60 */     return this.aaa121s;
/*     */   }
/*     */   
/*     */   public void setAaa121s(String aaa121s) {
/*  64 */     this.aaa121s = aaa121s;
/*     */   }
/*     */   
/*     */   public Long getSno() {
/*  68 */     return this.sno;
/*     */   }
/*     */   
/*     */   public void setSno(Long sno) {
/*  72 */     this.sno = sno;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<KeyAndValueDTO<Long, String>> getCommunityBulwarkAccount(String aaa121) throws AppException {
/*  82 */     return (new PublicDefrayal()).getCommunityBulwarkAccount(aaa121);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<KeyAndValueDTO<String, String>> getDataDictionary(String aaa102) throws AppException {
/*  92 */     return (new PublicDefrayal()).getDataDictionary("AAA121", aaa102);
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
/*     */   public List<Ad11DTO> getFinanceanteDefray(String aae008, String aaa121, String aae117, Long aae002) throws AppException {
/* 105 */     this.aae002s = aae002;
/* 106 */     if (aaa121.equals("I99998") || aaa121.equals("I99999") || aaa121.equals("T99998")) {
/* 107 */       return (new PublicDefrayal()).getFinanceanteDefray2(aae008, aaa121, aae117, aae002);
/*     */     }
/* 109 */     return (new PublicDefrayal()).getFinanceanteDefray(aae008, aaa121, aae117, aae002);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<DisposablePaymentDetailDTO> getDisposablePaymentDetail(Long ead001) throws AppException {
/* 120 */     return (new PublicDefrayal()).getDisposablePaymentDetail(ead001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object save(SocializedPaymentDTO dto) throws AppException {
/* 131 */     PublicDefrayal def = new PublicDefrayal();
/* 132 */     if (dto.getAaa121().equals("I99999")) {
/* 133 */       this.sno = def.saveAd82(dto.getAae002());
/* 134 */     } else if (dto.getAaa121().equals("I99998")) {
/* 135 */       this.sno = def.saves(dto.getAae002());
/* 136 */     } else if (dto.getAaa121().equals("T99998")) {
/* 137 */       this.sno = def.saveAd83(dto.getAae002());
/*     */     } else {
/* 139 */       this.aaa121s = dto.getAaa121_s();
/* 140 */       this.aaa121 = dto.getAaa121();
/*     */       
/* 142 */       List<Long> list = new ArrayList<Long>();
/*     */ 
/*     */       
/* 145 */       def.getClass(); PublicDefrayal.Parameters p = new PublicDefrayal.Parameters(def, dto.getEad014(), dto.getEad131(), dto.getEad040(), 
/* 146 */           true, dto.getAae013());
/* 147 */       for (int i = 0; i < dto.getSpList().size(); i++) {
/* 148 */         list.addAll(def.getEad001(dto.getSpList().get(i)));
/*     */       }
/* 150 */       dto.setEad001_s(list);
/* 151 */       this.sno = def.save(dto.getAaa121_s(), p, dto.getEad001_s());
/*     */     } 
/*     */     
/* 154 */     AuditManager.addAudit(this.sno);
/* 155 */     return this.sno;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<KeyAndValueDTO<String, String>> getPayPara(String aaa121) throws AppException {
/* 165 */     return (new PublicDefrayal()).getPayPara(aaa121, ",");
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit(Long businessID) throws AppException {
/* 174 */     PublicDefrayal def = new PublicDefrayal();
/* 175 */     def.setSno(businessID);
/* 176 */     this.sno = businessID;
/* 177 */     def.audit();
/* 178 */     BusinessLogBS.auditBusLog(businessID, "1", "1");
/*     */   }
/*     */ 
/*     */   
/*     */   public Long getAae002s() {
/* 183 */     return this.aae002s;
/*     */   }
/*     */   
/*     */   public void setAae002s(Long aae002s) {
/* 187 */     this.aae002s = aae002s;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\financemgmt\jgsocializedpayment\JgSocializedPaymentVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
