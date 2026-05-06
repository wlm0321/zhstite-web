/*     */ package WEB.com.insigma.siis.local.module.unemploymentmgmt.benefitpausedispose;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.util.DateUtil;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitChangeDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ import com.insigma.siis.local.business.unemployment.bs.BenefitPauseDisposeBS;
/*     */ import com.insigma.siis.local.business.unemployment.bs.BenefitPauseDisposeDTO;
/*     */ import com.insigma.siis.local.module.unemploymentmgmt.benefitpausedispose.BenefitPauseDisposeFormDTO;
/*     */ import com.insigma.siis.local.util.SysCal;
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
/*     */ public class BenefitPauseDisposeVS
/*     */   extends VSSupport
/*     */ {
/*     */   public List<BenefitPauseDisposeDTO> loadBasicMessage(String aae002) throws AppException {
/*  34 */     return (new BenefitPauseDisposeBS()).loadBasicMessage(aae002);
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
/*     */   public void save(BenefitPauseDisposeFormDTO benefitPauseDisposeFormDTO) throws AppException {
/*  48 */     Long aaz002 = BusinessLogBS.initializeBusLog("J10018", "2");
/*     */ 
/*     */     
/*  51 */     SysCal syscal = new SysCal();
/*     */     
/*  53 */     BenefitPauseDisposeBS benefitPauseDisposeBS = new BenefitPauseDisposeBS();
/*     */ 
/*     */     
/*  56 */     JSONArray jList = JSONArray.fromObject(benefitPauseDisposeFormDTO.getSaveData());
/*     */     
/*  58 */     for (int i = 0; i < jList.size(); i++) {
/*     */ 
/*     */       
/*  61 */       Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "ACD7");
/*     */       
/*  63 */       JSONObject jObj = jList.getJSONObject(i);
/*  64 */       BenefitChangeDTO benefitChangeDTO = new BenefitChangeDTO();
/*  65 */       benefitChangeDTO.setAac001(Long.valueOf(jObj.getLong("aac001")));
/*  66 */       benefitChangeDTO.setAaz001(Long.valueOf(jObj.getLong("aaz001")));
/*  67 */       benefitChangeDTO.setAaz159(Long.valueOf(jObj.getLong("aaz159")));
/*  68 */       benefitChangeDTO.setAae002(syscal.getPyym());
/*  69 */       benefitChangeDTO.setAaz002(aaz002);
/*  70 */       benefitChangeDTO.setAaz308(aaz308);
/*  71 */       benefitChangeDTO.setEae003("50");
/*  72 */       benefitChangeDTO.setEac059(benefitPauseDisposeFormDTO.getEac059());
/*  73 */       benefitChangeDTO.setEac060(benefitPauseDisposeFormDTO.getEac060());
/*  74 */       benefitChangeDTO.setEac061(new Long(DateUtil.addMonths(syscal.getPjym().intValue(), 1)));
/*  75 */       benefitChangeDTO.setAae013("澶变笟寰呴亣鏆傚仠浜哄憳澶勭悊");
/*     */       
/*  77 */       benefitPauseDisposeBS.setBenefitChangeDTO(benefitChangeDTO);
/*  78 */       benefitPauseDisposeBS.save();
/*     */     } 
/*     */     
/*  81 */     AuditManager.addAudit(aaz002);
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
/*     */   public void audit(Long aaz002) throws AppException {
/*  93 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 101 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\modul\\unemploymentmgmt\benefitpausedispose\BenefitPauseDisposeVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
