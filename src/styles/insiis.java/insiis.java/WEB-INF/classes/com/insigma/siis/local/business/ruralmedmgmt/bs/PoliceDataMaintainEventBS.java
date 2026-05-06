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
/*    */ import org.hibernate.Query;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class PoliceDataMaintainEventBS
/*    */   implements IEvent
/*    */ {
/*    */   private RuralMedInsureDTO basicinfoDTO;
/*    */   private Ac08 ac08;
/*    */   
/*    */   public Object save() throws AppException {
/* 28 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/* 29 */     eventDto.setAaz002(this.basicinfoDTO.getBusinessID());
/* 30 */     eventDto.setAaz309("AC08");
/*    */     
/* 32 */     Long aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/* 33 */     Ac08 ac08 = new Ac08();
/* 34 */     BeanUtil.propertyCopy(this.basicinfoDTO, ac08);
/* 35 */     ac08.setAaz308(aaz308);
/* 36 */     HBUtil.getHBSession().save(ac08);
/* 37 */     return null;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void load(Long aaz308) throws AppException {
/* 44 */     HBSession sess = HBUtil.getHBSession();
/* 45 */     Query query = sess.createQuery("from Ac08 a where a.aaz308=:aaz308");
/* 46 */     query.setLong("aaz308", aaz308.longValue());
/* 47 */     if (query.list().size() <= 0) {
/* 48 */       throw new AppException("鏈壘鍒颁簨浠朵俊鎭?);
/*    */     }
/* 50 */     this.ac08 = new Ac08();
/* 51 */     this.ac08 = query.list().get(0);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void audit() throws AppException {
/* 58 */     if (this.ac08 == null) {
/* 59 */       throw new AppException("瀹℃牳鍑洪敊锛?);
/*    */     }
/* 61 */     Ac06 ac06 = new Ac06();
/* 62 */     BeanUtil.propertyCopy(this.ac08, ac06);
/* 63 */     HBUtil.getHBSession().update(ac06);
/*    */   }
/*    */   
/*    */   public RuralMedInsureDTO getBasicinfoDTO() {
/* 67 */     return this.basicinfoDTO;
/*    */   }
/*    */   public void setBasicinfoDTO(RuralMedInsureDTO basicinfoDTO) {
/* 70 */     this.basicinfoDTO = basicinfoDTO;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\ruralmedmgmt\bs\PoliceDataMaintainEventBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
