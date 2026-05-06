/*    */ package WEB.com.insigma.siis.local.module.cooperativemedicalcare.specialpropertyalter;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessEventDTO;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.cooperativemedicalcare.bs.HZYLBackDTO;
/*    */ import com.insigma.siis.local.business.cooperativemedicalcare.bs.HZYLPublicBS;
/*    */ import com.insigma.siis.local.business.cooperativemedicalcare.bs.HZYLnewpeopleBS;
/*    */ import com.insigma.siis.local.business.cooperativemedicalcare.bs.SpecialPropertyAlterBS;
/*    */ import com.insigma.siis.local.module.cooperativemedicalcare.specialpropertyalter.SpecialPropertyAlterDTO;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class SpecialPropertyAlterVS
/*    */   extends VSSupport
/*    */ {
/*    */   public boolean opinionExistsAc45(Long aac001) throws AppException {
/* 21 */     return (new HZYLPublicBS()).opinionExistsAc45(aac001);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public HZYLBackDTO getACN2(Long aac001) throws AppException {
/* 30 */     return (new HZYLnewpeopleBS()).getACN2(aac001);
/*    */   }
/*    */   
/*    */   public Long save(SpecialPropertyAlterDTO dto) throws AppException {
/* 34 */     Long aaz002 = null;
/*    */     try {
/* 36 */       aaz002 = BusinessLogBS.initializeBusLog("N20015", "1");
/* 37 */     } catch (Exception e) {
/* 38 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!", e);
/*    */     } 
/*    */     
/* 41 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/* 42 */     eventDto.setAaz002(aaz002);
/* 43 */     eventDto.setAaz309("ACN2");
/* 44 */     Long aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/*    */     
/* 46 */     dto.setAaz002(aaz002);
/* 47 */     dto.setAaz308(aaz308);
/* 48 */     SpecialPropertyAlterBS bs = new SpecialPropertyAlterBS();
/* 49 */     bs.save(dto);
/* 50 */     AuditManager.addAudit(aaz002);
/* 51 */     return aaz002;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void audit(Long aaz002) throws AppException {
/* 59 */     SpecialPropertyAlterBS bs = new SpecialPropertyAlterBS();
/* 60 */     bs.audit(aaz002);
/* 61 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\cooperativemedicalcare\specialpropertyalter\SpecialPropertyAlterVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
