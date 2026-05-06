/*    */ package WEB.com.insigma.siis.local.module.unemploymentmgmt.benefitadjustpause;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.odin.framework.util.DateUtil;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*    */ import com.insigma.siis.local.business.unemployment.bs.BenefitAdjustPauseBS;
/*    */ import com.insigma.siis.local.business.unemployment.bs.BenefitAdjustPauseDTO;
/*    */ import com.insigma.siis.local.business.unemployment.bs.BenefitApplyRegDTO;
/*    */ import com.insigma.siis.local.util.SysCal;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ import net.sf.json.JSONArray;
/*    */ import net.sf.json.JSONObject;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class BenefitAdjustPauseVS
/*    */   extends VSSupport
/*    */ {
/*    */   public String searchStreet(String aae011) throws AppException {
/* 31 */     return (new BenefitAdjustPauseBS()).searchStreet(aae011);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public List<BenefitAdjustPauseDTO> retrivePerson(String eab009, String eab030) throws AppException {
/* 41 */     return (new BenefitAdjustPauseBS()).retrivePerson(eab009, eab030);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(BenefitAdjustPauseDTO benefitAdjustPauseDTO) throws AppException {
/* 51 */     Long aaz002 = BusinessLogBS.initializeBusLog("J10012", "2");
/* 52 */     Long aae002 = new Long(DateUtil.getYM((new SysCal()).getSysdate()).intValue());
/* 53 */     List<BenefitApplyRegDTO> benefitApplyRegDTOLst = new ArrayList<BenefitApplyRegDTO>();
/* 54 */     JSONArray jsonArray = JSONArray.fromObject(benefitAdjustPauseDTO.getGridAac001Data());
/* 55 */     BenefitAdjustPauseBS bs = new BenefitAdjustPauseBS();
/* 56 */     for (int i = 0; i < jsonArray.size(); i++) {
/* 57 */       JSONObject jObj = jsonArray.getJSONObject(i);
/* 58 */       Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "JCB4");
/* 59 */       Long aac001 = Long.valueOf(jObj.getString("aac001"));
/* 60 */       Long aaz159 = bs.retriveAaz159(aac001);
/* 61 */       BenefitApplyRegDTO benefitApplyRegDTO = new BenefitApplyRegDTO();
/* 62 */       benefitApplyRegDTO.setAac001(aac001);
/* 63 */       benefitApplyRegDTO.setAae002(aae002);
/* 64 */       benefitApplyRegDTO.setAaz002(aaz002);
/* 65 */       benefitApplyRegDTO.setAaz159(aaz159);
/* 66 */       benefitApplyRegDTO.setAaz308(aaz308);
/* 67 */       benefitApplyRegDTO.setEjc007(DateUtil.parseDate(DateUtil.formatDate((new SysCal()).getSysdate())));
/* 68 */       benefitApplyRegDTO.setEjc008(Long.valueOf(1L));
/* 69 */       benefitApplyRegDTO.setEjc016("03");
/* 70 */       benefitApplyRegDTOLst.add(benefitApplyRegDTO);
/*    */     } 
/*    */     
/* 73 */     bs.setBenefitApplyRegDTOLst(benefitApplyRegDTOLst);
/* 74 */     bs.save();
/* 75 */     AuditManager.addAudit(aaz002);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void audit(Long aaz002) throws AppException {
/* 83 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 97 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\modul\\unemploymentmgmt\benefitadjustpause\BenefitAdjustPauseVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
