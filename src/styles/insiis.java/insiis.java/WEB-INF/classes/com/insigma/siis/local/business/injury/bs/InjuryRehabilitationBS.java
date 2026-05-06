/*    */ package WEB.com.insigma.siis.local.business.injury.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.odin.framework.util.BeanUtil;
/*    */ import com.insigma.siis.local.business.injury.bs.InjuryRehabilitationDTO;
/*    */ import com.insigma.siis.local.business.injury.entity.Lc15;
/*    */ import com.insigma.siis.local.common.IEvent;
/*    */ 
/*    */ public class InjuryRehabilitationBS
/*    */   implements IEvent {
/*    */   public InjuryRehabilitationDTO getInjuryDTO() {
/* 14 */     return this.injuryDTO;
/*    */   }
/*    */   InjuryRehabilitationDTO injuryDTO;
/*    */   public void setInjuryDTO(InjuryRehabilitationDTO injuryDTO) {
/* 18 */     this.injuryDTO = injuryDTO;
/*    */   }
/*    */   
/*    */   public Object save() throws AppException {
/* 22 */     HBSession sess = HBUtil.getHBSession();
/* 23 */     Lc15 lc15 = new Lc15();
/* 24 */     BeanUtil.propertyCopy(this.injuryDTO, lc15);
/*    */     
/* 26 */     sess.save(lc15);
/* 27 */     return null;
/*    */   }
/*    */   
/*    */   public void audit() throws AppException {}
/*    */   
/*    */   public void load(Long aaz308) throws AppException {}
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\injury\bs\InjuryRehabilitationBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
