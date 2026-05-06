/*     */ package WEB.com.insigma.siis.local.module.financemgmt.taxaccount;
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
/*     */ import com.insigma.siis.local.business.finance.bs.PublicDefrayal;
/*     */ import com.insigma.siis.local.business.finance.bs.TaxAccountBS;
/*     */ import com.insigma.siis.local.module.financemgmt.taxaccount.TaxAccountDTO;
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
/*     */ public class TaxAccountVS
/*     */   extends VSSupport
/*     */ {
/*     */   private Long sno;
/*     */   
/*     */   public List<KeyAndValueDTO<Long, String>> getCommunityBulwarkAccount(String aaa121) throws AppException {
/*  40 */     return (new PublicDefrayal()).getCommunityBulwarkAccount(aaa121);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<KeyAndValueDTO<String, String>> getDataDictionary(String aaa102) throws AppException {
/*  50 */     return (new PublicDefrayal()).getDataDictionary("AAE140", aaa102);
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
/*     */   
/*     */   List<Ad10DTO> getTaxAccountData(Long aaz001, Long aac001, String aae140, Long begin_time, Long end_time, String ead136) throws AppException {
/*  65 */     return (new TaxAccountBS()).getTaxAccountData(aaz001, aac001, aae140, begin_time, end_time, ead136);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object save(TaxAccountDTO dto) throws AppException {
/*  76 */     BusinessLogDTO logDto = new BusinessLogDTO();
/*  77 */     logDto.setAaa121(dto.getAaa121());
/*     */     
/*     */     try {
/*  80 */       this.sno = BusinessLogBS.initializeBusLog(dto.getAaa121(), "1");
/*  81 */     } catch (Exception e) {
/*  82 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!");
/*     */     } 
/*  84 */     Ad50DTO ad50dto = new Ad50DTO();
/*  85 */     ad50dto.setSno(this.sno);
/*  86 */     ad50dto.setAaa121(dto.getAaa121());
/*  87 */     ad50dto.setEad014(dto.getEad014());
/*  88 */     ad50dto.setEad040(dto.getEad040());
/*  89 */     ad50dto.setEad131(DateUtil.stringToDate(dto.getEad131(), "yyyy-MM-dd"));
/*  90 */     ad50dto.setEad041(dto.getSum());
/*  91 */     List<Ad51DTO> list = new ArrayList<Ad51DTO>();
/*  92 */     for (int i = 0; i < dto.getList().size(); i++) {
/*  93 */       Ad51DTO ad51dto = new Ad51DTO();
/*  94 */       ad51dto.setEad001(((Ad10DTO)dto.getList().get(i)).getEad001());
/*  95 */       ad51dto.setEad041(Double.valueOf(((Ad10DTO)dto.getList().get(i)).getEad168().doubleValue() + ((Ad10DTO)dto.getList().get(i)).getEad169().doubleValue()));
/*  96 */       list.add(ad51dto);
/*     */     } 
/*     */     
/*  99 */     ad50dto.setList(list);
/* 100 */     (new TaxAccountBS()).save(ad50dto);
/*     */     
/* 102 */     AuditManager.addAudit(this.sno);
/* 103 */     return this.sno;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit(Long sno) throws AppException {
/* 112 */     BusinessLogBS.eventAudit(sno, (IEventAudit)new Object(this));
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
/* 124 */       BusinessLogBS.auditBusLog(sno, "1", "1");
/* 125 */     } catch (Exception e) {
/* 126 */       throw new AppException("瀹℃牳浜嬩欢鍑洪敊", e);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\financemgmt\taxaccount\TaxAccountVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
