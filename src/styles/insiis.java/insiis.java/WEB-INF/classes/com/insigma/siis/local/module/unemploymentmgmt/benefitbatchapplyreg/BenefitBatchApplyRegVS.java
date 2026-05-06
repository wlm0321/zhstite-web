/*     */ package WEB.com.insigma.siis.local.module.unemploymentmgmt.benefitbatchapplyreg;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.util.DateUtil;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ import com.insigma.siis.local.business.unemployment.bs.BenefitApplyRegDTO;
/*     */ import com.insigma.siis.local.business.unemployment.bs.BenefitBatchApplyRegBS;
/*     */ import com.insigma.siis.local.business.unemployment.bs.BenefitBatchApplyRegDTO;
/*     */ import com.insigma.siis.local.util.SysCal;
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
/*     */ public class BenefitBatchApplyRegVS
/*     */   extends VSSupport
/*     */ {
/*     */   public String searchStreet(String aae011) throws AppException {
/*  33 */     return (new BenefitBatchApplyRegBS()).searchStreet(aae011);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<BenefitBatchApplyRegDTO> retrivePerson(String eab009, String eab030) throws AppException {
/*  43 */     return (new BenefitBatchApplyRegBS()).retrivePerson(eab009, eab030);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void save(BenefitApplyRegDTO benefitApplyRegDTO1) throws AppException {
/*  53 */     Long aaz002 = BusinessLogBS.initializeBusLog("J10012", "2");
/*     */     
/*  55 */     Long aae002 = new Long(DateUtil.getYM((new SysCal()).getSysdate()).intValue());
/*  56 */     List<BenefitApplyRegDTO> benefitApplyRegDTOLst = new ArrayList<BenefitApplyRegDTO>();
/*  57 */     JSONArray jsonArray = JSONArray.fromObject(benefitApplyRegDTO1.getGridAac001Data());
/*  58 */     BenefitBatchApplyRegBS bs = new BenefitBatchApplyRegBS();
/*     */     
/*  60 */     for (int i = 0; i < jsonArray.size(); i++) {
/*  61 */       JSONObject jObj = jsonArray.getJSONObject(i);
/*  62 */       Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "JCA4");
/*  63 */       Long aac001 = Long.valueOf(jObj.getString("aac001"));
/*     */ 
/*     */       
/*  66 */       Long aaz159 = bs.retriveAaz159(aac001);
/*  67 */       BenefitApplyRegDTO benefitApplyRegDTO = new BenefitApplyRegDTO();
/*  68 */       benefitApplyRegDTO.setAac001(aac001);
/*  69 */       benefitApplyRegDTO.setAae002(aae002);
/*  70 */       benefitApplyRegDTO.setAaz002(aaz002);
/*  71 */       benefitApplyRegDTO.setAaz159(aaz159);
/*  72 */       benefitApplyRegDTO.setAaz308(aaz308);
/*  73 */       benefitApplyRegDTO.setEjc007(DateUtil.parseDate(DateUtil.formatDate((new SysCal()).getSysdate())));
/*  74 */       benefitApplyRegDTO.setEjc008(Long.valueOf(1L));
/*  75 */       benefitApplyRegDTO.setEjc016("03");
/*  76 */       benefitApplyRegDTOLst.add(benefitApplyRegDTO);
/*     */     } 
/*     */     
/*  79 */     bs.setBenefitApplyRegDTOLst(benefitApplyRegDTOLst);
/*  80 */     bs.save();
/*  81 */     AuditManager.addAudit(aaz002);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/*  89 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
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
/* 103 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\modul\\unemploymentmgmt\benefitbatchapplyreg\BenefitBatchApplyRegVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
