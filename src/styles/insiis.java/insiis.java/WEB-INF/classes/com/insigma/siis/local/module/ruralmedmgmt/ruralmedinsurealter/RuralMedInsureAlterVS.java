/*    */ package WEB.com.insigma.siis.local.module.ruralmedmgmt.ruralmedinsurealter;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessEventDTO;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogDTO;
/*    */ import com.insigma.siis.local.business.ruralmedmgmt.bs.RuralMedInsureAlterBS;
/*    */ import com.insigma.siis.local.business.ruralmedmgmt.bs.RuralMedInsureAlterEventBS;
/*    */ import com.insigma.siis.local.business.ruralmedmgmt.bs.RuralMedInsureDTO;
/*    */ import java.util.List;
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
/*    */ public class RuralMedInsureAlterVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<RuralMedInsureDTO> getInsInfoByAae135(Long aae001, String aae135) throws AppException {
/* 27 */     RuralMedInsureAlterBS bs = new RuralMedInsureAlterBS();
/* 28 */     return bs.getInsInfoByAae135(aae001, aae135);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public List<RuralMedInsureDTO> getRuralMedInsureInfo(Long aae001, String eaz088) throws AppException {
/* 38 */     RuralMedInsureAlterBS bs = new RuralMedInsureAlterBS();
/* 39 */     return bs.getRuralMedInsureInfo(aae001, eaz088);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(RuralMedInsureDTO rminsalterDTO) throws AppException {
/* 48 */     BusinessLogDTO logDto = new BusinessLogDTO();
/* 49 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/* 50 */     logDto.setAaa121("A20039");
/*    */     
/* 52 */     Long businessID = BusinessLogBS.initializeBusLog("A20039", "1");
/* 53 */     eventDto.setAaz002(businessID);
/* 54 */     eventDto.setAaz309("AC07");
/*    */     
/* 56 */     RuralMedInsureAlterEventBS bs = new RuralMedInsureAlterEventBS();
/* 57 */     bs.setInsurealterDTO(rminsalterDTO);
/* 58 */     bs.save();
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\ruralmedmgmt\ruralmedinsurealter\RuralMedInsureAlterVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
