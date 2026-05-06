/*     */ package WEB.com.insigma.siis.local.module.financemgmt.fundentrybackpay;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogDTO;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ import com.insigma.siis.local.business.finance.bs.Ad10DTO;
/*     */ import com.insigma.siis.local.business.finance.bs.Ad50DTO;
/*     */ import com.insigma.siis.local.business.finance.bs.Ad51DTO;
/*     */ import com.insigma.siis.local.business.finance.bs.FundEntryBackPayBS;
/*     */ import com.insigma.siis.local.business.finance.bs.FundEntryBySelfBS;
/*     */ import com.insigma.siis.local.business.finance.bs.PerBankAccountDTO;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.AccountPaymentBS;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.AccountPaymentDetailsDTO;
/*     */ import com.insigma.siis.local.business.zerobalance.FinanceTradeInterface;
/*     */ import com.insigma.siis.local.module.financemgmt.fundentrybackpay.FundEntryBackPayDTO;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import net.sf.json.JSONArray;
/*     */ import net.sf.json.JSONObject;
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
/*     */ public class FundEntryBackPayVS
/*     */   extends VSSupport
/*     */ {
/*     */   private Long sno;
/*     */   
/*     */   public List<AccountPaymentDetailsDTO> getDetails(Long ead001) throws AppException {
/*  54 */     AccountPaymentBS bs = new AccountPaymentBS();
/*  55 */     return bs.getDetails(ead001);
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
/*     */   List<Ad10DTO> getAutonomousAccountData(Long aaz001, Long aac001, String aae140, Long aae002, String ead136) throws AppException {
/*  68 */     return (new FundEntryBySelfBS()).getAutonomousAccountData(aaz001, aac001, aae140, aae002, ead136);
/*     */   }
/*     */ 
/*     */   
/*     */   public PerBankAccountDTO getAccountDTO(Long ead001) throws AppException {
/*  73 */     FundEntryBackPayBS bs = new FundEntryBackPayBS();
/*  74 */     return bs.getAccountDTO(ead001);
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
/*     */   public Object save(FundEntryBackPayDTO dto) throws AppException {
/*  87 */     BusinessLogDTO logDto = new BusinessLogDTO();
/*  88 */     logDto.setAaa121(dto.getAaa121());
/*     */     
/*     */     try {
/*  91 */       this.sno = BusinessLogBS.initializeBusLog(dto.getAaa121(), "1");
/*  92 */     } catch (Exception e) {
/*  93 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!");
/*     */     } 
/*  95 */     Ad50DTO ad50dto = new Ad50DTO();
/*  96 */     ad50dto.setSno(this.sno);
/*  97 */     ad50dto.setAaa121(dto.getAaa121());
/*  98 */     ad50dto.setEad014(dto.getEad014());
/*  99 */     ad50dto.setEad040(dto.getEad040());
/* 100 */     ad50dto.setEad131(DateUtil.stringToDate(dto.getEad131(), "yyyy-MM-dd"));
/* 101 */     if (dto.getAaa121().equals("A20022") && dto.getSum().doubleValue() < 0.0D) {
/* 102 */       ad50dto.setEad041(Double.valueOf(-dto.getSum().doubleValue()));
/*     */     } else {
/* 104 */       ad50dto.setEad041(dto.getSum());
/*     */     } 
/* 106 */     ArrayList<Ad10DTO> arraylist = new ArrayList<Ad10DTO>();
/* 107 */     JSONArray jList = JSONArray.fromObject(dto.getAd10listData());
/* 108 */     for (int i = 0; i < jList.size(); i++) {
/* 109 */       JSONObject jObj = jList.getJSONObject(i);
/* 110 */       boolean checked = jObj.getBoolean("check");
/* 111 */       if (checked) {
/* 112 */         Ad10DTO ad10dto = new Ad10DTO();
/* 113 */         ad10dto.setEad001(Long.valueOf(jObj.getLong("ead001")));
/* 114 */         ad10dto.setEad168(Double.valueOf(jObj.getDouble("ead168")));
/* 115 */         ad10dto.setEad169(Double.valueOf(jObj.getDouble("ead169")));
/* 116 */         ad10dto.setAac001(Long.valueOf(jObj.getLong("aac001")));
/* 117 */         ad10dto.setAac003(jObj.getString("aac003"));
/* 118 */         ad10dto.setAae140(jObj.getString("aae140"));
/* 119 */         ad10dto.setAaa121(jObj.getString("aaa121"));
/* 120 */         ad10dto.setEad168(Double.valueOf(jObj.getDouble("ead168")));
/* 121 */         arraylist.add(ad10dto);
/*     */       } 
/*     */     } 
/* 124 */     dto.setList(arraylist);
/*     */     
/* 126 */     List<Ad51DTO> list = new ArrayList<Ad51DTO>();
/* 127 */     for (int j = 0; j < dto.getList().size(); j++) {
/* 128 */       Ad51DTO ad51dto = new Ad51DTO();
/* 129 */       ad51dto.setEad001(((Ad10DTO)dto.getList().get(j)).getEad001());
/* 130 */       if (dto.getAaa121().equals("A20022") && dto.getSum().doubleValue() < 0.0D) {
/* 131 */         Double aa = Double.valueOf(((Ad10DTO)dto.getList().get(j)).getEad168().doubleValue() + ((Ad10DTO)dto.getList().get(j)).getEad169().doubleValue());
/* 132 */         ad51dto.setEad041(Double.valueOf(-aa.doubleValue()));
/*     */       } else {
/* 134 */         ad51dto.setEad041(Double.valueOf(((Ad10DTO)dto.getList().get(j)).getEad168().doubleValue() + ((Ad10DTO)dto.getList().get(j)).getEad169().doubleValue()));
/*     */       } 
/* 136 */       list.add(ad51dto);
/*     */     } 
/*     */     
/* 139 */     ad50dto.setList(list);
/* 140 */     (new FundEntryBySelfBS()).save(ad50dto);
/* 141 */     (new FinanceTradeInterface()).FinanceCZ614TradeZS(dto.getList(), dto.getAae008(), dto.getAae009(), dto.getAae010());
/*     */ 
/*     */     
/* 144 */     AuditManager.addAudit(this.sno);
/*     */     
/* 146 */     return this.sno;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit(Long sno) throws AppException {
/* 155 */     BusinessLogBS.eventAudit(sno, (IEventAudit)new Object(this));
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
/* 167 */       BusinessLogBS.auditBusLog(sno, "1", "1");
/* 168 */     } catch (Exception e) {
/* 169 */       throw new AppException("瀹℃牳浜嬩欢鍑洪敊", e);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\financemgmt\fundentrybackpay\FundEntryBackPayVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
