/*    */ package WEB.com.insigma.siis.local.business.oldage.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.odin.framework.util.BeanUtil;
/*    */ import com.insigma.siis.local.business.benefitpay.entity.Ac72;
/*    */ import com.insigma.siis.local.business.oldage.bs.BenefitOtherOncePayItemDTO;
/*    */ import com.insigma.siis.local.business.oldage.bs.BenefitOtherOncePaySaveDTO;
/*    */ import com.insigma.siis.local.business.oldage.entity.Ic06;
/*    */ import com.insigma.siis.local.common.IEvent;
/*    */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*    */ 
/*    */ public class BenefitOrgOtherPayBS extends BSSupport implements IEvent {
/*    */   private BenefitOtherOncePaySaveDTO saveDTO;
/*    */   
/*    */   public BenefitOtherOncePaySaveDTO getSaveDTO() {
/* 19 */     return this.saveDTO;
/*    */   }
/*    */   private BenefitOtherOncePayItemDTO item;
/*    */   public void setSaveDTO(BenefitOtherOncePaySaveDTO saveDTO) {
/* 23 */     this.saveDTO = saveDTO;
/*    */   }
/*    */   
/*    */   public BenefitOtherOncePayItemDTO getItem() {
/* 27 */     return this.item;
/*    */   }
/*    */   
/*    */   public void setItem(BenefitOtherOncePayItemDTO item) {
/* 31 */     this.item = item;
/*    */   }
/*    */   
/*    */   public Object save() throws AppException {
/* 35 */     HBSession sess = HBUtil.getHBSession();
/* 36 */     Ic06 ic06 = new Ic06();
/* 37 */     CopyIgnoreProperty.copy(this.saveDTO, ic06);
/* 38 */     sess.save(ic06);
/*    */     
/* 40 */     Ac72 ac72 = new Ac72();
/* 41 */     BeanUtil.propertyCopy(this.item, ac72);
/* 42 */     sess.save(ac72);
/*    */     
/* 44 */     sess.flush();
/* 45 */     return null;
/*    */   }
/*    */   
/*    */   public void audit() throws AppException {}
/*    */   
/*    */   public void load(Long aaz308) throws AppException {}
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\oldage\bs\BenefitOrgOtherPayBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
