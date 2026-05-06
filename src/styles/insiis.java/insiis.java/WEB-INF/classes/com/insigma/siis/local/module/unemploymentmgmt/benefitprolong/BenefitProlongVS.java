/*    */ package WEB.com.insigma.siis.local.module.unemploymentmgmt.benefitprolong;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.odin.framework.util.DateUtil;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*    */ import com.insigma.siis.local.business.unemployment.bs.ArchivesQueryEventBS;
/*    */ import com.insigma.siis.local.business.unemployment.bs.BenefitProlongBS;
/*    */ import com.insigma.siis.local.business.unemployment.bs.BenefitProlongDTO;
/*    */ import com.insigma.siis.local.business.unemployment.bs.BenefitProlongSaveDTO;
/*    */ import com.insigma.siis.local.module.unemploymentmgmt.benefitprolong.BenefitProlongFormDTO;
/*    */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*    */ import com.insigma.siis.local.util.SysCal;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ import net.sf.json.JSONArray;
/*    */ import net.sf.json.JSONObject;
/*    */ 
/*    */ 
/*    */ public class BenefitProlongVS
/*    */   extends VSSupport
/*    */ {
/*    */   public Long retriveAac001(String ejc001) throws AppException {
/* 26 */     return (new ArchivesQueryEventBS()).retriveAac001(ejc001);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public BenefitProlongDTO canChange(Long aac001) throws AppException {
/* 35 */     return (new BenefitProlongBS()).canChange(aac001);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(BenefitProlongFormDTO formdto) throws AppException {
/* 41 */     Long aaz002 = BusinessLogBS.initializeBusLog("J10020", "2");
/* 42 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "JCA3");
/* 43 */     Long aae002 = new Long(DateUtil.getYM((new SysCal()).getSysdate()).intValue());
/* 44 */     formdto.setAae002(aae002);
/* 45 */     formdto.setAaz308(aaz308);
/* 46 */     formdto.setAaz002(aaz002);
/* 47 */     BenefitProlongSaveDTO savedto = new BenefitProlongSaveDTO();
/* 48 */     CopyIgnoreProperty.copy(formdto, savedto);
/* 49 */     JSONArray jList = JSONArray.fromObject(formdto.getSaveData());
/* 50 */     List<BenefitProlongSaveDTO> items = new ArrayList<BenefitProlongSaveDTO>();
/* 51 */     for (int i = 0; i < jList.size(); i++) {
/* 52 */       JSONObject jObj = jList.getJSONObject(i);
/* 53 */       BenefitProlongSaveDTO dto1 = new BenefitProlongSaveDTO();
/* 54 */       if (jObj.containsKey("month")) {
/* 55 */         dto1.setEac064(Long.valueOf(jObj.getLong("month")));
/*    */       }
/* 57 */       items.add(dto1);
/*    */     } 
/* 59 */     BenefitProlongBS bs = new BenefitProlongBS();
/* 60 */     bs.setDto(savedto);
/* 61 */     bs.setItems(items);
/* 62 */     bs.save();
/* 63 */     AuditManager.addAudit(aaz002);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void audit(Long aaz002) throws AppException {
/* 73 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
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
/* 86 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\modul\\unemploymentmgmt\benefitprolong\BenefitProlongVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
