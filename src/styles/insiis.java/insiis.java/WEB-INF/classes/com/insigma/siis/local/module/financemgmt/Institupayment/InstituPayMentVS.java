/*     */ package WEB.com.insigma.siis.local.module.financemgmt.Institupayment;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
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
/*     */ import com.insigma.siis.local.business.finance.entity.Ad11;
/*     */ import com.insigma.siis.local.business.finance.entity.TransferDetails;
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
/*     */ public class InstituPayMentVS
/*     */   extends VSSupport
/*     */ {
/*     */   private Long sno;
/*     */   
/*     */   public Long getSno() {
/*  43 */     return this.sno;
/*     */   }
/*     */   
/*     */   public void setSno(Long sno) {
/*  47 */     this.sno = sno;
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
/*  61 */     return (new PublicDefrayal()).getFinanceanteDefray(aaz107, aaa121, aae117, begin_date, end_date);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<KeyAndValueDTO<String, String>> getPayPara(String aaa121) throws AppException {
/*  71 */     return (new PublicDefrayal()).getPayPara(aaa121, ",");
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<KeyAndValueDTO<Long, String>> getCommunityBulwarkAccount(String aaa121) throws AppException {
/*  81 */     return (new PublicDefrayal()).getCommunityBulwarkAccount(aaa121);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<KeyAndValueDTO<String, String>> getDataDictionary(String aaa102) throws AppException {
/*  91 */     return (new PublicDefrayal()).getDataDictionary("AAA121", aaa102);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<DisposablePaymentDetailDTO> getDisposablePaymentDetail(Long ead001) throws AppException {
/* 101 */     return (new PublicDefrayal()).getDisposablePaymentDetail(ead001);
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
/* 115 */     FinanceTradeInterface fTrade = new FinanceTradeInterface();
/* 116 */     boolean flag = fTrade.isCZ614CTRL(dto.getAaa121_s());
/* 117 */     if (SysOpRightCommonBS.checkIsHoldTheRight("300003") && flag) {
/* 118 */       Ad11DTOS ad11dtos = new Ad11DTOS();
/* 119 */       BeanUtil.propertyCopy(dto, ad11dtos);
/*     */       
/* 121 */       ad11dtos.setAae036s(HBUtil.getSysdate().toString());
/* 122 */       ad11dtos.setAaa121(dto.getAaa121_s());
/*     */       
/* 124 */       String eaz052s = fTrade.sendCZ614(ad11dtos);
/* 125 */       dto.setEaz052s(eaz052s);
/*     */     } 
/*     */     
/* 128 */     PublicDefrayal def = new PublicDefrayal();
/* 129 */     def.getClass(); PublicDefrayal.Parameters p = new PublicDefrayal.Parameters(def, dto.getEad014(), dto.getEad131(), dto.getEad040(), dto.getAae008(), 
/* 130 */         dto.getAae009(), dto.getAae010(), dto.getEaz052(), dto.getFlag(), dto.getAae013());
/* 131 */     this.sno = def.save(dto.getAaa121_s(), p, dto.getEad001_s());
/*     */     
/* 133 */     AuditManager.addAudit(this.sno);
/* 134 */     return this.sno;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit(Long businessID) throws AppException {
/* 143 */     PublicDefrayal def = new PublicDefrayal();
/* 144 */     def.setSno(businessID);
/* 145 */     def.audit();
/* 146 */     BusinessLogBS.auditBusLog(businessID, "1", "1");
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void rollBack(Long ead001, String aaa121) throws AppException {
/* 157 */     boolean flag = false;
/* 158 */     if (!aaa121.equals("D10029")) {
/* 159 */       flag = true;
/*     */     }
/* 161 */     if (flag) {
/* 162 */       throw new AppException("璇ヤ笟鍔′笉鏀寔閫€鍥炲姛鑳?);
/*     */     }
/* 164 */     HBSession sess = HBUtil.getHBSession();
/* 165 */     Ad11 ad11 = (Ad11)sess.createQuery("from Ad11 where ead001=" + ead001).uniqueResult();
/* 166 */     if (ad11.getAaa121().equals("N10018") || ad11.getAaa121().equals("N10019") || ad11.getAaa121().equals("N10020")) {
/* 167 */       List<TransferDetails> list = sess.createQuery("from TransferDetails where ead001=:ead001").setLong("ead001", ead001.longValue()).list();
/* 168 */       if (list.size() < 0) {
/* 169 */         throw new AppException("涓嶅瓨鍦ㄧ浉鍏冲彂閫侀摱琛岃褰?);
/*     */       }
/* 171 */       for (int i = 0; i < list.size(); i++) {
/* 172 */         TransferDetails transferDetails = list.get(i);
/* 173 */         if (!transferDetails.getStateOfPayment().equals("1")) {
/* 174 */           throw new AppException("鏁版嵁宸茬粡鍙戦€侀摱琛岋紝涓嶅厑璁搁€€鍥?);
/*     */         }
/* 176 */         sess.delete(transferDetails);
/*     */       } 
/*     */     } else {
/*     */       
/* 180 */       (new FundReturnBS()).backMonthExpense(ead001);
/*     */     } 
/* 182 */     PublicDefrayal bs = new PublicDefrayal();
/* 183 */     bs.updateAae117(ead001, "4");
/*     */   }
/*     */   
/*     */   public List<FinancePayDTO> monthsendfinanace(Long begin, Long end) throws AppException {
/* 187 */     CentralizedPaymentBS bs = new CentralizedPaymentBS();
/* 188 */     bs.monthsendfinanace(begin, end);
/* 189 */     Long date = DateUtil.sysDateToNum();
/* 190 */     return bs.queryPayInfo(null, date, date);
/*     */   }
/*     */   
/*     */   public List<FinancePayDTO> monthsendfinanace2(Long begin, Long end) throws AppException {
/* 194 */     CentralizedPaymentBS2 bs = new CentralizedPaymentBS2();
/* 195 */     bs.monthsendfinanace(begin, end);
/* 196 */     Long date = DateUtil.sysDateToNum();
/* 197 */     return bs.queryPayInfo(null, date, date);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\financemgmt\Institupayment\InstituPayMentVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
