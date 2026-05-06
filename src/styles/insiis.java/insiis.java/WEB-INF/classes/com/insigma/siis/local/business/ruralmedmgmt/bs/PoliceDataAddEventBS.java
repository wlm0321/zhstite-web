/*    */ package WEB.com.insigma.siis.local.business.ruralmedmgmt.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.odin.framework.util.BeanUtil;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessEventDTO;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.ruralmedmgmt.bs.RuralMedInsureDTO;
/*    */ import com.insigma.siis.local.business.ruralmedmgmt.entity.Ac06;
/*    */ import com.insigma.siis.local.business.ruralmedmgmt.entity.Ac08;
/*    */ import com.insigma.siis.local.common.IEvent;
/*    */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*    */ import org.hibernate.Query;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class PoliceDataAddEventBS
/*    */   implements IEvent
/*    */ {
/*    */   private RuralMedInsureDTO rminsDTO;
/*    */   private Ac08 ac08;
/*    */   
/*    */   public Object save() throws AppException {
/* 29 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/* 30 */     eventDto.setAaz002(this.rminsDTO.getBusinessID());
/* 31 */     eventDto.setAaz309("AC08");
/*    */     
/* 33 */     Long aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/* 34 */     this.rminsDTO.setAaz308(aaz308);
/* 35 */     this.rminsDTO.setEaz089(Long.valueOf(0L));
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 44 */     this.rminsDTO.setEac100("0");
/*    */ 
/*    */ 
/*    */     
/* 48 */     Ac08 ac08 = new Ac08();
/* 49 */     CopyIgnoreProperty.copy(this.rminsDTO, ac08);
/* 50 */     HBUtil.getHBSession().save(ac08);
/* 51 */     return null;
/*    */   }
/*    */   public void load(Long aaz308) throws AppException {
/* 54 */     HBSession sess = HBUtil.getHBSession();
/* 55 */     Query query = sess.createQuery("from Ac08 a where a.aaz308=:aaz308");
/* 56 */     query.setLong("aaz308", aaz308.longValue());
/* 57 */     if (query.list().size() <= 0) {
/* 58 */       throw new AppException("鏈壘鍒颁簨浠朵俊鎭?);
/*    */     }
/* 60 */     this.ac08 = new Ac08();
/* 61 */     this.ac08 = query.list().get(0);
/*    */   }
/*    */   public void audit() throws AppException {
/* 64 */     if (this.ac08 == null) {
/* 65 */       throw new AppException("瀹℃牳鍑洪敊锛?);
/*    */     }
/* 67 */     Ac06 ac06 = new Ac06();
/* 68 */     BeanUtil.propertyCopy(this.ac08, ac06);
/* 69 */     Long eaz089 = Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_EAZ089")));
/* 70 */     ac06.setEaz089(eaz089);
/* 71 */     HBUtil.getHBSession().save(ac06);
/*    */   }
/*    */   public RuralMedInsureDTO getRminsDTO() {
/* 74 */     return this.rminsDTO;
/*    */   }
/*    */   public void setRminsDTO(RuralMedInsureDTO rminsDTO) {
/* 77 */     this.rminsDTO = rminsDTO;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\ruralmedmgmt\bs\PoliceDataAddEventBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
