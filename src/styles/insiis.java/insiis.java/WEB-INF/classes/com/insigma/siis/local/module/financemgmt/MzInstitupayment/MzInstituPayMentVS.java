/*     */ package WEB.com.insigma.siis.local.module.financemgmt.MzInstitupayment;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.sysmanager.business.sysoprightacl.SysOpRightCommonBS;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.finance.bs.Ad11DTO;
/*     */ import com.insigma.siis.local.business.finance.bs.Ad11DTOS;
/*     */ import com.insigma.siis.local.business.finance.bs.CentralizedPaymentBS;
/*     */ import com.insigma.siis.local.business.finance.bs.CentralizedPaymentBS2;
/*     */ import com.insigma.siis.local.business.finance.bs.DisposablePaymentDetailDTO;
/*     */ import com.insigma.siis.local.business.finance.bs.FinancePayDTO;
/*     */ import com.insigma.siis.local.business.finance.bs.PublicDefrayal;
/*     */ import com.insigma.siis.local.business.medicalmgmt.common.bs.FundReturnBS;
/*     */ import com.insigma.siis.local.business.zerobalance.FinanceTradeInterface;
/*     */ import com.insigma.siis.local.module.financemgmt.Institupayment.InstituPayMentDTO;
/*     */ import com.insigma.siis.local.util.DateUtil;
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
/*     */ public class MzInstituPayMentVS
/*     */   extends VSSupport
/*     */ {
/*     */   private Long sno;
/*     */   
/*     */   public Long getSno() {
/*  40 */     return this.sno;
/*     */   }
/*     */   
/*     */   public void setSno(Long sno) {
/*  44 */     this.sno = sno;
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
/*     */   public List<Ad11DTO> getFinanceanteDefray(Long aaz107, String aaa121, String aae117, String begin_date, String end_date) throws AppException {
/*  58 */     return (new PublicDefrayal()).getFinanceanteDefray(aaz107, aaa121, aae117, begin_date, end_date);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<KeyAndValueDTO<String, String>> getPayPara(String aaa121) throws AppException {
/*  68 */     return (new PublicDefrayal()).getPayPara(aaa121, ",");
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<KeyAndValueDTO<Long, String>> getCommunityBulwarkAccount(String aaa121) throws AppException {
/*  78 */     return (new PublicDefrayal()).getCommunityBulwarkAccount(aaa121);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<KeyAndValueDTO<String, String>> getDataDictionary(String aaa102) throws AppException {
/*  88 */     return (new PublicDefrayal()).getDataDictionary("AAA121", aaa102);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<DisposablePaymentDetailDTO> getDisposablePaymentDetail(Long ead001) throws AppException {
/*  98 */     return (new PublicDefrayal()).getDisposablePaymentDetail(ead001);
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
/*     */   public Object saveInstituPayMent(InstituPayMentDTO dto) throws AppException {
/* 112 */     FinanceTradeInterface fTrade = new FinanceTradeInterface();
/* 113 */     boolean flag = fTrade.isCZ614CTRL(dto.getAaa121_s());
/* 114 */     if (SysOpRightCommonBS.checkIsHoldTheRight("300003") && flag) {
/* 115 */       Ad11DTOS ad11dtos = new Ad11DTOS();
/* 116 */       BeanUtil.propertyCopy(dto, ad11dtos);
/*     */       
/* 118 */       ad11dtos.setAae036s(HBUtil.getSysdate().toString());
/* 119 */       ad11dtos.setAaa121(dto.getAaa121_s());
/*     */       
/* 121 */       String eaz052s = fTrade.sendCZ614(ad11dtos);
/* 122 */       dto.setEaz052s(eaz052s);
/*     */     } 
/*     */     
/* 125 */     PublicDefrayal def = new PublicDefrayal();
/* 126 */     def.getClass(); PublicDefrayal.Parameters p = new PublicDefrayal.Parameters(def, dto.getEad014(), dto.getEad131(), dto.getEad040(), dto.getAae008(), 
/* 127 */         dto.getAae009(), dto.getAae010(), dto.getEaz052(), dto.getFlag(), dto.getAae013());
/* 128 */     this.sno = def.save(dto.getAaa121_s(), p, dto.getEad001_s());
/*     */     
/* 130 */     AuditManager.addAudit(this.sno);
/* 131 */     return this.sno;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit(Long businessID) throws AppException {
/* 140 */     PublicDefrayal def = new PublicDefrayal();
/* 141 */     def.setSno(businessID);
/* 142 */     def.audit();
/* 143 */     BusinessLogBS.auditBusLog(businessID, "1", "1");
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void rollBack(Long ead001, String aaa121) throws AppException {
/* 153 */     boolean flag = false;
/* 154 */     if (!aaa121.equals("D10029")) {
/* 155 */       flag = true;
/*     */     }
/* 157 */     if (flag) {
/* 158 */       throw new AppException("璇ヤ笟鍔′笉鏀寔閫€鍥炲姛鑳?);
/*     */     }
/* 160 */     (new FundReturnBS()).backMonthExpense(ead001);
/* 161 */     PublicDefrayal bs = new PublicDefrayal();
/* 162 */     bs.updateAae117(ead001, "4");
/*     */   }
/*     */   
/*     */   public List<FinancePayDTO> monthsendfinanace(Long begin, Long end) throws AppException {
/* 166 */     CentralizedPaymentBS bs = new CentralizedPaymentBS();
/* 167 */     bs.monthsendfinanace(begin, end);
/* 168 */     Long date = DateUtil.sysDateToNum();
/* 169 */     return bs.queryPayInfo(null, date, date);
/*     */   }
/*     */   
/*     */   public List<FinancePayDTO> monthsendfinanace2(Long begin, Long end) throws AppException {
/* 173 */     CentralizedPaymentBS2 bs = new CentralizedPaymentBS2();
/* 174 */     bs.monthsendfinanace(begin, end);
/* 175 */     Long date = DateUtil.sysDateToNum();
/* 176 */     return bs.queryPayInfo(null, date, date);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\financemgmt\MzInstitupayment\MzInstituPayMentVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
