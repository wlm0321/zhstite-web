/*    */ package WEB.com.insigma.siis.local.module.maternitymgmt.avgsalaryalter;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.odin.framework.util.BeanUtil;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*    */ import com.insigma.siis.local.business.maternity.bs.AvgSalaryAlterBS;
/*    */ import com.insigma.siis.local.business.maternity.bs.AvgSalaryAlterSaveDTO;
/*    */ import com.insigma.siis.local.module.maternitymgmt.avgsalaryalter.AvgSalaryAlterFormDTO;
/*    */ import com.insigma.siis.local.util.SysCal;
/*    */ 
/*    */ public class AvgSalaryAlterVS
/*    */   extends VSSupport {
/*    */   public Double loadAvgSalary(Long aaz001, String eaa021) throws AppException {
/* 17 */     return (new AvgSalaryAlterBS()).loadAvgSalary(aaz001, eaa021);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public Long save(AvgSalaryAlterFormDTO avgSalaryAlterFormDTO) throws AppException {
/* 27 */     Long aaz002 = BusinessLogBS.initializeBusLog("M10007", "2");
/* 28 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "MA03");
/*    */     
/* 30 */     AvgSalaryAlterSaveDTO avgSalaryAlterSaveDTO = new AvgSalaryAlterSaveDTO();
/*    */     
/* 32 */     BeanUtil.propertyCopy(avgSalaryAlterFormDTO, avgSalaryAlterSaveDTO);
/* 33 */     avgSalaryAlterSaveDTO.setAae002((new SysCal()).getPyym());
/* 34 */     avgSalaryAlterSaveDTO.setAaz002(aaz002);
/* 35 */     avgSalaryAlterSaveDTO.setAaz308(aaz308);
/* 36 */     avgSalaryAlterSaveDTO.setEaa022(avgSalaryAlterFormDTO.getEaa023s());
/*    */     
/* 38 */     AvgSalaryAlterBS avgSalaryAlterBS = new AvgSalaryAlterBS();
/* 39 */     avgSalaryAlterBS.setAvgSalaryAlterSaveDTO(avgSalaryAlterSaveDTO);
/* 40 */     avgSalaryAlterBS.save();
/*    */     
/* 42 */     AuditManager.addAudit(aaz002);
/* 43 */     return aaz002;
/*    */   }
/*    */   
/*    */   public void audit(Long aaz002) throws AppException {
/* 47 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 56 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\maternitymgmt\avgsalaryalter\AvgSalaryAlterVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
