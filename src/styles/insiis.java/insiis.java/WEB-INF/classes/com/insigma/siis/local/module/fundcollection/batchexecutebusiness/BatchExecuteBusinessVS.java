/*     */ package WEB.com.insigma.siis.local.module.fundcollection.batchexecutebusiness;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.siis.local.business.finance.bs.Ad10DTO;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.Aa60AndAa61DTO;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.Ab90DTO;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.BatchExecuteBusinessBS;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.BatchExecuteBusinessDTO;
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
/*     */ public class BatchExecuteBusinessVS
/*     */   extends VSSupport
/*     */ {
/*     */   public List<Aa60AndAa61DTO> getExecutePlan(String aaa121, Long aae002) throws AppException {
/*  31 */     return (new BatchExecuteBusinessBS()).getExecutePlan(aaa121, aae002);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String execute(BatchExecuteBusinessDTO dto) throws AppException {
/*  41 */     return (new BatchExecuteBusinessBS()).execute(dto);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<Ab90DTO> getBusinessRecord(Long eaz083) throws AppException {
/*  51 */     return (new BatchExecuteBusinessBS()).getBusinessRecord(eaz083);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void rollbackall(Long aae002, Long eaz083) throws AppException {
/*  61 */     (new BatchExecuteBusinessBS()).rollbackall(aae002, eaz083);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Integer complete(Long aae002) throws AppException {
/*  71 */     return (new BatchExecuteBusinessBS()).complete(aae002);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void rollbackunit(Long aaz001, Long aae002, Long eaz083) throws AppException {
/*  82 */     (new BatchExecuteBusinessBS()).rollbackunit(aaz001, aae002, eaz083);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void execute_org(Long aaz001, Long aae002, Long eaz083) throws AppException {
/*  93 */     (new BatchExecuteBusinessBS()).execute_org(aaz001, aae002, eaz083);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void sendfinance(Long aae002, Long aaz001, Long eaz083) throws AppException {
/* 103 */     (new BatchExecuteBusinessBS()).sendfinance(aae002, aaz001, eaz083);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void backfinance(Long aae002) throws AppException {
/* 112 */     (new BatchExecuteBusinessBS()).backfinance(aae002);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void backsinglefinance(Long aaz001, Long aae002) throws AppException {
/* 122 */     (new BatchExecuteBusinessBS()).backsinglefinance(aaz001, aae002);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<Ad10DTO> getFinanceData(Long aaz001, Long aae002) throws AppException {
/* 132 */     return (new BatchExecuteBusinessBS()).getFinanceData(aaz001, aae002);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void sendTax(Long aae002, String grid) throws AppException {
/* 142 */     (new BatchExecuteBusinessBS()).sendTax(aae002, grid);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void resend(Long ead001) throws AppException {
/* 151 */     (new BatchExecuteBusinessBS()).resend(ead001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean checkBlack(Long aae002) throws AppException {
/* 161 */     return (new BatchExecuteBusinessBS()).checkBlack(aae002);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\fundcollection\batchexecutebusiness\BatchExecuteBusinessVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
