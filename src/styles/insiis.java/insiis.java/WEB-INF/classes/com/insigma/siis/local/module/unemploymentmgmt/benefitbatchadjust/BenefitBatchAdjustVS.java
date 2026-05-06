/*    */ package WEB.com.insigma.siis.local.module.unemploymentmgmt.benefitbatchadjust;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.odin.framework.util.DateUtil;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.unemployment.bs.BenefitBatchAdjustDTO;
/*    */ import com.insigma.siis.local.business.unemployment.bs.BenefitBatchAdjustEventBS;
/*    */ import com.insigma.siis.local.util.SysCal;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class BenefitBatchAdjustVS
/*    */   extends VSSupport
/*    */ {
/*    */   public void save(BenefitBatchAdjustDTO benefitBatchAdjustDTO) throws AppException {
/* 21 */     Long aaz002 = BusinessLogBS.initializeBusLog("J10015", "2");
/* 22 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "JCA5");
/* 23 */     Long aae002 = new Long(DateUtil.getYM((new SysCal()).getSysdate()).intValue());
/* 24 */     benefitBatchAdjustDTO.setAaz002(aaz002);
/* 25 */     benefitBatchAdjustDTO.setAaz308(aaz308);
/* 26 */     benefitBatchAdjustDTO.setAae002(aae002);
/* 27 */     BenefitBatchAdjustEventBS benefitBatchAdjustEventBS = new BenefitBatchAdjustEventBS();
/* 28 */     benefitBatchAdjustEventBS.setBenefitBatchAdjustDTO(benefitBatchAdjustDTO);
/* 29 */     benefitBatchAdjustEventBS.save();
/* 30 */     AuditManager.addAudit(aaz002);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\modul\\unemploymentmgmt\benefitbatchadjust\BenefitBatchAdjustVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
