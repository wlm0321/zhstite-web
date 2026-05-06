/*    */ package WEB.com.insigma.siis.local.business.oldage.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.odin.framework.util.BeanUtil;
/*    */ import com.insigma.siis.local.business.benefitpay.entity.Ac60;
/*    */ import com.insigma.siis.local.business.benefitpay.entity.Ac72;
/*    */ import com.insigma.siis.local.business.oldage.bs.EnterpriseOtherPayDTO;
/*    */ import com.insigma.siis.local.business.oldage.bs.EnterpriseOtherPayItemDTO;
/*    */ import com.insigma.siis.local.business.oldage.bs.EnterpriseOtherPaySaveDTO;
/*    */ import com.insigma.siis.local.business.oldage.entity.Ic06;
/*    */ import com.insigma.siis.local.business.oldage.entity.Ic10;
/*    */ import com.insigma.siis.local.common.IEvent;
/*    */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*    */ import org.hibernate.Query;
/*    */ 
/*    */ 
/*    */ public class EnterpriseOtherPayBS
/*    */   extends BSSupport
/*    */   implements IEvent
/*    */ {
/*    */   private EnterpriseOtherPaySaveDTO saveDTO;
/*    */   private EnterpriseOtherPayItemDTO item;
/*    */   
/*    */   public EnterpriseOtherPaySaveDTO getSaveDTO() {
/* 28 */     return this.saveDTO;
/*    */   }
/*    */   
/*    */   public void setSaveDTO(EnterpriseOtherPaySaveDTO saveDTO) {
/* 32 */     this.saveDTO = saveDTO;
/*    */   }
/*    */   
/*    */   public EnterpriseOtherPayItemDTO getItem() {
/* 36 */     return this.item;
/*    */   }
/*    */   
/*    */   public void setItem(EnterpriseOtherPayItemDTO item) {
/* 40 */     this.item = item;
/*    */   }
/*    */   
/*    */   public EnterpriseOtherPayDTO loadBasicMessage(Long aac001) throws AppException {
/* 44 */     HBSession session = HBUtil.getHBSession();
/* 45 */     String hql = "from Ic10 a where a.id.aac001=:aac001";
/* 46 */     Query query = session.createQuery(hql);
/* 47 */     query.setLong("aac001", aac001.longValue());
/* 48 */     Ic10 ic10 = (Ic10)query.uniqueResult();
/*    */     
/* 50 */     if (ic10 == null) {
/* 51 */       throw new AppException("璇ヤ汉鍛樺湪绂婚€€浼戜汉鍛樺熀纭€妗ｆ鏈壘鍒帮紒");
/*    */     }
/*    */ 
/*    */     
/* 55 */     String hql1 = "from Ac60 a where a.id.aac001=:aac001 and eae003='11'";
/* 56 */     Query query1 = session.createQuery(hql1);
/* 57 */     query1.setLong("aac001", aac001.longValue());
/*    */     
/* 59 */     Ac60 ac60 = (Ac60)query1.uniqueResult();
/*    */     
/* 61 */     if (ac60 == null) {
/* 62 */       throw new AppException("璇ヤ汉鍛樺湪瀹氭湡寰呴亣鍙戞斁妗ｆ鏈壘鍒帮紒");
/*    */     }
/*    */     
/* 65 */     EnterpriseOtherPayDTO dto = new EnterpriseOtherPayDTO();
/*    */     
/* 67 */     dto.setAaz001(ac60.getAaz001());
/* 68 */     dto.setAaz159(ac60.getAaz159());
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 73 */     return dto;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void audit() throws AppException {}
/*    */ 
/*    */ 
/*    */   
/*    */   public void load(Long aaz308) throws AppException {}
/*    */ 
/*    */ 
/*    */   
/*    */   public Object save() throws AppException {
/* 88 */     HBSession sess = HBUtil.getHBSession();
/* 89 */     Ic06 ic06 = new Ic06();
/* 90 */     CopyIgnoreProperty.copy(this.saveDTO, ic06);
/* 91 */     sess.save(ic06);
/*    */     
/* 93 */     Ac72 ac72 = new Ac72();
/* 94 */     BeanUtil.propertyCopy(this.item, ac72);
/* 95 */     sess.save(ac72);
/*    */     
/* 97 */     sess.flush();
/* 98 */     return null;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\oldage\bs\EnterpriseOtherPayBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
