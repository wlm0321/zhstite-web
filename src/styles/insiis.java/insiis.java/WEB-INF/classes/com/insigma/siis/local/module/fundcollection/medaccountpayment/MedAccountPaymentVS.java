/*     */ package WEB.com.insigma.siis.local.module.fundcollection.medaccountpayment;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ import com.insigma.siis.local.business.finance.bs.Ad10DTO;
/*     */ import com.insigma.siis.local.business.finance.bs.TaxAccountBS;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.AccountPaymentBS;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.AccountPaymentDetailsDTO;
/*     */ import com.insigma.siis.local.module.fundcollection.medaccountpayment.MedAccountPaymentDTO;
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
/*     */ public class MedAccountPaymentVS
/*     */   extends VSSupport
/*     */ {
/*     */   public List<Ad10DTO> getTaxAccountData(Long aaz001, Long aac001, String aae140, Long begin_time, Long end_time, String ead136, String aab033) throws AppException {
/*  40 */     if (aae140 == null || aae140.equals("")) {
/*  41 */       aae140 = "20,21,22,23";
/*     */     }
/*  43 */     return (new TaxAccountBS()).getAccountData(aaz001, aac001, aae140, begin_time, end_time, ead136, aab033);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void save(MedAccountPaymentDTO dto) throws AppException {
/*  52 */     AccountPaymentBS bs = new AccountPaymentBS();
/*     */     
/*  54 */     Date aae079 = DateUtil.stringToDate(dto.getAae228().toString(), "yyyy-MM-dd");
/*     */ 
/*     */     
/*  57 */     String eae051 = dto.getEae051();
/*     */     
/*  59 */     Long aaz002 = BusinessLogBS.initializeBusLog("A20073", "1");
/*  60 */     Long aae002 = (new SysCal()).getOpym();
/*  61 */     JSONArray jList = JSONArray.fromObject(dto.getAd10listData());
/*  62 */     List<Ad10DTO> ead001list = new ArrayList<Ad10DTO>();
/*  63 */     for (int i = 0; i < jList.size(); i++) {
/*  64 */       JSONObject jObj = jList.getJSONObject(i);
/*  65 */       boolean checked = jObj.getBoolean("check");
/*  66 */       String ead136 = jObj.getString("ead136");
/*  67 */       if (checked && ead136.equals("0")) {
/*  68 */         Ad10DTO ad10dto = new Ad10DTO();
/*  69 */         Long ead001 = Long.valueOf(jObj.getLong("ead001"));
/*  70 */         double eae054 = jObj.getDouble("eae054");
/*  71 */         double eae055 = jObj.getDouble("eae055");
/*  72 */         ad10dto.setEad001(ead001);
/*  73 */         ad10dto.setEae054(eae054);
/*  74 */         ad10dto.setEae055(eae055);
/*  75 */         ead001list.add(ad10dto);
/*     */       } 
/*     */     } 
/*  78 */     bs.setAae002(aae002);
/*  79 */     bs.setAae079(aae079);
/*  80 */     bs.setAaz002(aaz002);
/*  81 */     bs.setEae051(eae051);
/*  82 */     bs.setEad001list(ead001list);
/*  83 */     bs.save();
/*  84 */     AuditManager.addAudit(aaz002);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit(Long sno) throws AppException {
/*  94 */     BusinessLogBS.eventAudit(sno, (IEventAudit)new Object(this));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     try {
/* 104 */       BusinessLogBS.auditBusLog(sno, "1", "1");
/* 105 */     } catch (Exception e) {
/* 106 */       throw new AppException("瀹℃牳浜嬩欢鍑洪敊", e);
/*     */     } 
/*     */   }
/*     */   
/*     */   public List<AccountPaymentDetailsDTO> getDetails(Long ead001) throws AppException {
/* 111 */     AccountPaymentBS bs = new AccountPaymentBS();
/* 112 */     return bs.getDetails(ead001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean chechEae051(String eae051) throws AppException {
/* 122 */     return (new AccountPaymentBS()).chechEae051(eae051);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Double getEab025(Long ead001) throws AppException {
/* 132 */     return (new AccountPaymentBS()).getEab025(ead001);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\fundcollection\medaccountpayment\MedAccountPaymentVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
