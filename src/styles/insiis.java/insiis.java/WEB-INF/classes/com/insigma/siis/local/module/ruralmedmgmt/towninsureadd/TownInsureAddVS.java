/*    */ package WEB.com.insigma.siis.local.module.ruralmedmgmt.towninsureadd;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessEventDTO;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.ruralmedmgmt.bs.PoliceDataMaintainBS;
/*    */ import com.insigma.siis.local.business.ruralmedmgmt.bs.RuralMedInsureAddDTO;
/*    */ import com.insigma.siis.local.business.ruralmedmgmt.bs.RuralMedInsureDTO;
/*    */ import com.insigma.siis.local.business.ruralmedmgmt.bs.TownInsureAddEventBS;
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
/*    */ public class TownInsureAddVS
/*    */   extends VSSupport
/*    */ {
/*    */   public RuralMedInsureDTO getPoliceData(String aae135, Long aae001) throws AppException {
/* 63 */     PoliceDataMaintainBS bs = new PoliceDataMaintainBS();
/*    */ 
/*    */     
/* 66 */     RuralMedInsureDTO dto = bs.getPoliceData(aae135, aae001);
/* 67 */     return dto;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public List<RuralMedInsureDTO> getRuralMedInsureInfo(Long aae001, String eaz088, String eaz076, String eaz077) throws AppException {
/* 77 */     TownInsureAddEventBS bs = new TownInsureAddEventBS();
/* 78 */     return bs.getRuralMedInsureInfo(aae001, eaz088, eaz076, eaz077);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(RuralMedInsureAddDTO dto) throws AppException {
/* 87 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/* 88 */     Long businessID = BusinessLogBS.initializeBusLog(dto.getAaa121(), "1");
/* 89 */     eventDto.setAaz002(businessID);
/* 90 */     eventDto.setAaz309("AC07");
/* 91 */     Long aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/* 92 */     dto.setAaz308(aaz308);
/* 93 */     TownInsureAddEventBS bs = new TownInsureAddEventBS();
/* 94 */     bs.setDto(dto);
/* 95 */     bs.save();
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\ruralmedmgmt\towninsureadd\TownInsureAddVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
