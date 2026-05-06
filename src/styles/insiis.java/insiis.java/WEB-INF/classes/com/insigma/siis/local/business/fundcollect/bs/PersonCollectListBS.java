/*    */ package WEB.com.insigma.siis.local.business.fundcollect.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessEventDTO;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.fundcollect.bs.Ac43DTO;
/*    */ import com.insigma.siis.local.common.IEvent;
/*    */ import com.insigma.siis.local.util.SysCal;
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
/*    */ public abstract class PersonCollectListBS
/*    */   extends BSSupport
/*    */   implements IEvent
/*    */ {
/*    */   private Long aaz308;
/*    */   private Ac43DTO ac43DTO;
/*    */   
/*    */   public PersonCollectListBS() {}
/*    */   
/*    */   public PersonCollectListBS(Ac43DTO ac43DTO, Long aaz308) {
/* 35 */     this.ac43DTO = ac43DTO;
/* 36 */     this.aaz308 = aaz308;
/*    */   }
/*    */   
/*    */   public PersonCollectListBS(Ac43DTO ac43DTO) {
/* 40 */     this.ac43DTO = ac43DTO;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public Long getAaz308() {
/* 47 */     return this.aaz308;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void setAaz308(Long newVal) {
/* 56 */     this.aaz308 = newVal;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public Ac43DTO getAc43DTO() {
/* 63 */     return this.ac43DTO;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void setAc43DTO(Ac43DTO newVal) {
/* 72 */     this.ac43DTO = newVal;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public Object save() throws AppException {
/* 80 */     HBSession session = HBUtil.getHBSession();
/* 81 */     Long aaz223 = Long.valueOf(HBUtil.getSequence("SQ_AAZ223"));
/* 82 */     this.ac43DTO.setAaz223(aaz223);
/* 83 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/* 84 */     eventDto.setAaz002(this.ac43DTO.getSno());
/* 85 */     eventDto.setAaz309("AC43");
/* 86 */     SysCal sc = new SysCal();
/*    */     try {
/* 88 */       if (this.aaz308 == null || this.aaz308.longValue() == 0L) {
/* 89 */         this.aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/* 90 */         this.ac43DTO.setAaz308(this.aaz308);
/*    */       } 
/* 92 */     } catch (Exception e) {
/* 93 */       throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!!");
/*    */     } 
/* 95 */     this.ac43DTO.setAae002(Long.valueOf(sc.getOpym().longValue() + sc.getColMode()));
/* 96 */     session.save(this.ac43DTO);
/* 97 */     session.flush();
/* 98 */     return null;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\fundcollect\bs\PersonCollectListBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
