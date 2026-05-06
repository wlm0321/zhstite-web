/*     */ package WEB.com.insigma.siis.local.module.fundcollection.contrbasesubmit;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.ContrBaseSubmitBS;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.ContrBaseSubmitDTO;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.ContrBaseSubmitEventBS;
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
/*     */ public class ContrBaseSubmitVS
/*     */   extends VSSupport
/*     */ {
/*     */   public List<ContrBaseSubmitDTO> getBaseByAaz001(Long aaz001) throws AppException {
/*  30 */     ContrBaseSubmitBS bs = new ContrBaseSubmitBS();
/*  31 */     return bs.getBaseByAaz001(aaz001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<Double> getMinBase(String year, String grid) throws AppException {
/*  41 */     List<Long> eac001list = new ArrayList<Long>();
/*  42 */     List<Long> aaz157list = new ArrayList<Long>();
/*  43 */     JSONArray jList = JSONArray.fromObject(grid);
/*     */     
/*  45 */     JSONObject obj = jList.getJSONObject(0);
/*  46 */     if (obj.get("aaz157") == null || obj.get("aaz157").equals("")) {
/*  47 */       for (int i = 0; i < jList.size(); i++) {
/*  48 */         JSONObject jObj = jList.getJSONObject(i);
/*  49 */         boolean checked = jObj.getBoolean("check");
/*  50 */         if (checked) {
/*  51 */           Long eac001 = Long.valueOf(jObj.getLong("eac001"));
/*  52 */           eac001list.add(eac001);
/*     */         } 
/*     */       } 
/*     */     } else {
/*     */       
/*  57 */       for (int i = 0; i < jList.size(); i++) {
/*  58 */         JSONObject jObj = jList.getJSONObject(i);
/*  59 */         boolean checked = jObj.getBoolean("check");
/*  60 */         if (checked) {
/*  61 */           Long aaz157 = Long.valueOf(jObj.getLong("aaz157"));
/*  62 */           aaz157list.add(aaz157);
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/*  67 */     ContrBaseSubmitBS bs = new ContrBaseSubmitBS();
/*  68 */     if (aaz157list.size() < 0) {
/*  69 */       aaz157list = bs.getAaz157byEac001(eac001list);
/*     */     }
/*     */     
/*  72 */     Long aae003 = Long.valueOf(String.valueOf(year) + "01");
/*  73 */     return bs.getMinBase(aae003, aaz157list);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<ContrBaseSubmitDTO> getSubmitBase(Long aaz001) throws AppException {
/*  82 */     ContrBaseSubmitBS bs = new ContrBaseSubmitBS();
/*  83 */     return bs.getSubmitBase(aaz001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void save(ContrBaseSubmitDTO contrbasesubmitDTO) throws AppException {
/*  92 */     Long businessID = BusinessLogBS.initializeBusLog("A20045", "1");
/*  93 */     ContrBaseSubmitEventBS bs = new ContrBaseSubmitEventBS();
/*  94 */     bs.setContrbasesubmitDTO(contrbasesubmitDTO);
/*  95 */     bs.getContrbasesubmitDTO().setBusinessID(businessID);
/*  96 */     bs.save();
/*  97 */     AuditManager.addAudit(businessID);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit(Long businessID) throws AppException {
/* 103 */     BusinessLogBS.eventAudit(businessID, (IEventAudit)new Object(this));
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
/* 116 */     BusinessLogBS.auditBusLog(businessID, "1", "1");
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\fundcollection\contrbasesubmit\ContrBaseSubmitVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
