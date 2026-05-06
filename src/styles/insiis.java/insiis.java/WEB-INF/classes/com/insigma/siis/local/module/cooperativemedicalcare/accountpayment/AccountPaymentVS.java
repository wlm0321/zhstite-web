/*     */ package WEB.com.insigma.siis.local.module.cooperativemedicalcare.accountpayment;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ import com.insigma.siis.local.business.cooperativemedicalcare.bs.AccountPaymentHZYLBS;
/*     */ import com.insigma.siis.local.business.finance.bs.Ad10DTO;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.AccountPaymentDetailsDTO;
/*     */ import com.insigma.siis.local.module.cooperativemedicalcare.accountpayment.AccountPaymentDTO;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Date;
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
/*     */ public class AccountPaymentVS
/*     */   extends VSSupport
/*     */ {
/*     */   public List<Ad10DTO> getTaxAccountData(Long aaz001, Long aac001, String aae140, Long begin_time, Long end_time, String ead136, String aab033) throws AppException {
/*  40 */     return (new AccountPaymentHZYLBS()).getAccountData(aaz001, aac001, aae140, begin_time, end_time, ead136, aab033);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void save(AccountPaymentDTO dto) throws AppException {
/*  49 */     AccountPaymentHZYLBS bs = new AccountPaymentHZYLBS();
/*  50 */     Date aae079 = DateUtil.stringToDate(dto.getAae228().toString(), "yyyy-MM-dd");
/*  51 */     String eae051 = dto.getEae051();
/*     */     
/*  53 */     Long aaz002 = BusinessLogBS.initializeBusLog("N20005", "1");
/*  54 */     Long aae002 = (new SysCal()).getOpym();
/*  55 */     JSONArray jList = JSONArray.fromObject(dto.getAd10listData());
/*  56 */     List<Ad10DTO> ead001list = new ArrayList<Ad10DTO>();
/*  57 */     for (int i = 0; i < jList.size(); i++) {
/*  58 */       JSONObject jObj = jList.getJSONObject(i);
/*  59 */       boolean checked = jObj.getBoolean("check");
/*  60 */       String ead136 = jObj.getString("ead136");
/*  61 */       if (checked && ead136.equals("0")) {
/*  62 */         Ad10DTO ad10dto = new Ad10DTO();
/*  63 */         Long ead001 = Long.valueOf(jObj.getLong("ead001"));
/*  64 */         double eae054 = jObj.getDouble("eae054");
/*  65 */         double eae055 = jObj.getDouble("eae055");
/*  66 */         ad10dto.setEad001(ead001);
/*  67 */         ad10dto.setEae054(eae054);
/*  68 */         ad10dto.setEae055(eae055);
/*  69 */         ead001list.add(ad10dto);
/*     */       } 
/*     */     } 
/*  72 */     bs.setAae002(aae002);
/*  73 */     bs.setAae079(aae079);
/*  74 */     bs.setAaz002(aaz002);
/*  75 */     bs.setEae051(eae051);
/*  76 */     bs.setEad001list(ead001list);
/*  77 */     bs.save();
/*  78 */     AuditManager.addAudit(aaz002);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit(Long sno) throws AppException {
/*  87 */     BusinessLogBS.eventAudit(sno, (IEventAudit)new Object(this));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     try {
/*  97 */       BusinessLogBS.auditBusLog(sno, "1", "1");
/*  98 */     } catch (Exception e) {
/*  99 */       throw new AppException("瀹℃牳浜嬩欢鍑洪敊", e);
/*     */     } 
/*     */   }
/*     */   
/*     */   public List<AccountPaymentDetailsDTO> getDetails(Long ead001) throws AppException {
/* 104 */     AccountPaymentHZYLBS bs = new AccountPaymentHZYLBS();
/* 105 */     return bs.getDetails(ead001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean chechEae051(String eae051) throws AppException {
/* 115 */     return (new AccountPaymentHZYLBS()).chechEae051(eae051);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Double getEab025(Long ead001) throws AppException {
/* 125 */     return (new AccountPaymentHZYLBS()).getEab025(ead001);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\cooperativemedicalcare\accountpayment\AccountPaymentVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
