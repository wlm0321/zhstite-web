/*    */ package WEB.com.insigma.siis.local.business.suburbiamgmt.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.odin.framework.util.BeanUtil;
/*    */ import com.insigma.siis.local.business.benefitpay.bs.BenefitChangeDTO;
/*    */ import com.insigma.siis.local.business.benefitpay.bs.BenefitChangeEventBS;
/*    */ import com.insigma.siis.local.business.oldage.bs.BankAccountInfoDTO;
/*    */ import com.insigma.siis.local.business.suburbiamgmt.bs.BenefitTerminateDTO;
/*    */ import com.insigma.siis.local.business.suburbiamgmt.entity.Acdc;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class DeadpersonTerminateBS
/*    */   extends BenefitChangeEventBS
/*    */ {
/*    */   private List<BankAccountInfoDTO> items;
/*    */   BenefitChangeDTO benefitChangeDTO;
/*    */   private BenefitTerminateDTO benefitTerminateSaveDTO;
/*    */   
/*    */   public List<BankAccountInfoDTO> getItems() {
/* 24 */     return this.items;
/*    */   }
/*    */   
/*    */   public void setItems(List<BankAccountInfoDTO> items) {
/* 28 */     this.items = items;
/*    */   }
/*    */ 
/*    */   
/*    */   public BenefitTerminateDTO getBenefitTerminateSaveDTO() {
/* 33 */     return this.benefitTerminateSaveDTO;
/*    */   }
/*    */ 
/*    */   
/*    */   public void setBenefitTerminateSaveDTO(BenefitTerminateDTO benefitTerminateSaveDTO) {
/* 38 */     this.benefitTerminateSaveDTO = benefitTerminateSaveDTO;
/*    */   }
/*    */ 
/*    */   
/*    */   public Object save() throws AppException {
/* 43 */     HBSession sess = HBUtil.getHBSession();
/* 44 */     Acdc acdc = new Acdc();
/* 45 */     BeanUtil.propertyCopy(this.benefitChangeDTO, acdc);
/* 46 */     acdc.setAic249(Double.valueOf(1400.0D));
/* 47 */     acdc.setAae013("灞呬繚鎵归噺缁堟");
/* 48 */     acdc.setAic249(this.benefitChangeDTO.getEac046());
/* 49 */     sess.save(acdc);
/*    */ 
/*    */     
/* 52 */     super.setBenefitChangeDTO(this.benefitChangeDTO);
/*    */     
/* 54 */     return null;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public BenefitChangeDTO getBenefitChangeDTO() {
/* 60 */     return this.benefitChangeDTO;
/*    */   }
/*    */   
/*    */   public void setBenefitChangeDTO(BenefitChangeDTO benefitChangeDTO) {
/* 64 */     this.benefitChangeDTO = benefitChangeDTO;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\suburbiamgmt\bs\DeadpersonTerminateBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
