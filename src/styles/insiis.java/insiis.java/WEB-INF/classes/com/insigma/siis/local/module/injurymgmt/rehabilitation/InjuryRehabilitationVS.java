/*    */ package WEB.com.insigma.siis.local.module.injurymgmt.rehabilitation;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.odin.framework.util.BeanUtil;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*    */ import com.insigma.siis.local.business.injury.bs.InjuryRehabilitationBS;
/*    */ import com.insigma.siis.local.business.injury.bs.InjuryRehabilitationDTO;
/*    */ import com.insigma.siis.local.module.injurymgmt.rehabilitation.InjuryRehabilitationFormDTO;
/*    */ import com.insigma.siis.local.util.SysCal;
/*    */ 
/*    */ public class InjuryRehabilitationVS extends VSSupport {
/*    */   public Long save(InjuryRehabilitationFormDTO injuryFormDTO) throws AppException {
/* 16 */     Long aaz002 = BusinessLogBS.initializeBusLog("L10023", "2");
/* 17 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "LC15");
/*    */     
/* 19 */     SysCal syscal = new SysCal();
/*    */     
/* 21 */     InjuryRehabilitationBS injuryBS = new InjuryRehabilitationBS();
/* 22 */     InjuryRehabilitationDTO injuryDTO = new InjuryRehabilitationDTO();
/* 23 */     BeanUtil.propertyCopy(injuryFormDTO, injuryDTO);
/*    */ 
/*    */     
/* 26 */     injuryDTO.setAaz002(aaz002);
/* 27 */     injuryDTO.setAaz308(aaz308);
/* 28 */     injuryDTO.setAae002(syscal.getPyym());
/* 29 */     injuryBS.setInjuryDTO(injuryDTO);
/* 30 */     injuryBS.save();
/* 31 */     AuditManager.addAudit(aaz002);
/* 32 */     return aaz002;
/*    */   }
/*    */   public void audit(Long aaz002) throws AppException {
/* 35 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 45 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\injurymgmt\rehabilitation\InjuryRehabilitationVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
