/*     */ package WEB.com.insigma.siis.local.module.financemgmt.fundentrybyself;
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
/*     */ import com.insigma.siis.local.business.finance.bs.FundEntryBySelfBS;
/*     */ import com.insigma.siis.local.business.finance.bs.PublicDefrayal;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.AccountPaymentBS;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.AccountPaymentDetailsDTO;
/*     */ import com.insigma.siis.local.business.zerobalance.FinanceTradeInterface;
/*     */ import com.insigma.siis.local.business.zerobalance.FinanceTradeInterfaceDTO;
/*     */ import com.insigma.siis.local.module.financemgmt.fundentrybyself.FundEntryBySelfDTO;
/*     */ import com.insigma.siis.local.util.DateUtil;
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
/*     */ public class FundEntryBySelfVS
/*     */   extends VSSupport
/*     */ {
/*     */   private Long sno;
/*     */   
/*     */   public List<KeyAndValueDTO<Long, String>> getCommunityBulwarkAccount(String aaa121) throws AppException {
/*  57 */     return (new PublicDefrayal()).getCommunityBulwarkAccount(aaa121);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<KeyAndValueDTO<String, String>> getDataDictionary(String aaa102) throws AppException {
/*  67 */     return (new PublicDefrayal()).getDataDictionary("AAE140", aaa102);
/*     */   }
/*     */   
/*     */   public List<AccountPaymentDetailsDTO> getDetails(Long ead001) throws AppException {
/*  71 */     AccountPaymentBS bs = new AccountPaymentBS();
/*  72 */     return bs.getDetails(ead001);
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
/*  85 */     return (new FundEntryBySelfBS()).getAutonomousAccountData(aaz001, aac001, aae140, aae002, ead136);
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
/*     */   List<Ad10DTO> getAutonomousAccountDatas(Long aaz001, Long aac001, String aae140, Long aae002, String ead136) throws AppException {
/*  99 */     return (new FundEntryBySelfBS()).getAutonomousAccountDatas(aaz001, aac001, aae140, aae002, ead136);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object save(FundEntryBySelfDTO dto) throws AppException {
/* 110 */     if (dto.getBiaoji().equals("1")) {
/* 111 */       String flag = "0";
/* 112 */       flag = (new FundEntryBySelfBS()).checkFinanceSet(((Ad10DTO)dto.getList().get(0)).getAaa121());
/* 113 */       if (flag.equalsIgnoreCase("0")) {
/* 114 */         throw new AppException("涓嶅厑璁歌涓氬姟浼犺緭璐㈡斂");
/*     */       }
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
/* 148 */       List<FinanceTradeInterfaceDTO> list = new ArrayList<FinanceTradeInterfaceDTO>();
/* 149 */       FinanceTradeInterfaceDTO tradedto = new FinanceTradeInterfaceDTO();
/* 150 */       tradedto.setEad001(((Ad10DTO)dto.getList().get(0)).getEad001());
/* 151 */       list.add(tradedto);
/* 152 */       tradedto.setFlag("0");
/* 153 */       FinanceTradeInterface trade = new FinanceTradeInterface();
/* 154 */       trade.FinanceCZ615Trade(((Ad10DTO)dto.getList().get(0)).getAac001(), ((Ad10DTO)dto.getList().get(0)).getAaz001(), list, "090001");
/*     */     } else {
/*     */       
/* 157 */       BusinessLogDTO logDto = new BusinessLogDTO();
/* 158 */       logDto.setAaa121(dto.getAaa121());
/*     */       
/*     */       try {
/* 161 */         this.sno = BusinessLogBS.initializeBusLog(dto.getAaa121(), "1");
/* 162 */       } catch (Exception e) {
/* 163 */         throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!");
/*     */       } 
/* 165 */       Ad50DTO ad50dto = new Ad50DTO();
/* 166 */       ad50dto.setSno(this.sno);
/* 167 */       ad50dto.setAaa121(dto.getAaa121());
/* 168 */       ad50dto.setEad014(dto.getEad014());
/* 169 */       ad50dto.setEad040(dto.getEad040());
/* 170 */       ad50dto.setEad131(DateUtil.stringToDate(dto.getEad131(), "yyyy-MM-dd"));
/* 171 */       ad50dto.setEad041(dto.getSum());
/* 172 */       ad50dto.setEaz052s(dto.getEaz052s());
/* 173 */       List<Ad51DTO> list = new ArrayList<Ad51DTO>();
/* 174 */       for (int i = 0; i < dto.getList().size(); i++) {
/* 175 */         Ad51DTO ad51dto = new Ad51DTO();
/* 176 */         ad51dto.setEad001(((Ad10DTO)dto.getList().get(i)).getEad001());
/* 177 */         ad51dto.setEad041(Double.valueOf(((Ad10DTO)dto.getList().get(i)).getEad168().doubleValue() + ((Ad10DTO)dto.getList().get(i)).getEad169().doubleValue()));
/* 178 */         list.add(ad51dto);
/*     */       } 
/*     */       
/* 181 */       ad50dto.setList(list);
/* 182 */       (new FundEntryBySelfBS()).save(ad50dto);
/*     */       
/* 184 */       AuditManager.addAudit(this.sno);
/*     */     } 
/*     */     
/* 187 */     return this.sno;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit(Long sno) throws AppException {
/* 196 */     BusinessLogBS.eventAudit(sno, (IEventAudit)new Object(this));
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
/* 208 */       BusinessLogBS.auditBusLog(sno, "1", "1");
/* 209 */     } catch (Exception e) {
/* 210 */       throw new AppException("瀹℃牳浜嬩欢鍑洪敊", e);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\financemgmt\fundentrybyself\FundEntryBySelfVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
