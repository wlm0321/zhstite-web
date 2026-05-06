/*    */ package WEB.com.insigma.siis.local.business.oldage.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.odin.framework.util.BeanUtil;
/*    */ import com.insigma.siis.local.business.benefitpay.entity.Ac60;
/*    */ import com.insigma.siis.local.business.oldage.bs.CounterfeitInformationInputDTO;
/*    */ import com.insigma.siis.local.business.oldage.bs.CounterfeitInformationInputSaveDTO;
/*    */ import com.insigma.siis.local.business.oldage.entity.Ica7;
/*    */ import com.insigma.siis.local.common.IEvent;
/*    */ import java.util.List;
/*    */ import org.hibernate.Query;
/*    */ 
/*    */ public class CounterfeitInformationInputBS
/*    */   extends BSSupport
/*    */   implements IEvent {
/*    */   private CounterfeitInformationInputSaveDTO savedto;
/*    */   
/*    */   public CounterfeitInformationInputSaveDTO getSavedto() {
/* 22 */     return this.savedto;
/*    */   }
/*    */ 
/*    */   
/*    */   public void setSavedto(CounterfeitInformationInputSaveDTO savedto) {
/* 27 */     this.savedto = savedto;
/*    */   }
/*    */ 
/*    */   
/*    */   public CounterfeitInformationInputDTO checkperson(Long aac001) throws AppException {
/* 32 */     CounterfeitInformationInputDTO dto = new CounterfeitInformationInputDTO();
/*    */     
/* 34 */     Query query = HBUtil.getHBSession().createQuery("from Ac60 t where t.id.aac001=:aac001").setLong("aac001", aac001.longValue());
/* 35 */     List<Ac60> list = query.list();
/* 36 */     if (query.list().isEmpty()) {
/* 37 */       throw new AppException("鍙戞斁妗ｆ涓棤璇ヤ汉鍛樹俊鎭紒");
/*    */     }
/* 39 */     dto.setAaz001(((Ac60)list.get(0)).getAaz001());
/* 40 */     dto.setAaz159(((Ac60)list.get(0)).getAaz159());
/* 41 */     return dto;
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
/* 56 */     HBSession sess = HBUtil.getHBSession();
/* 57 */     Ica7 ica7 = new Ica7();
/* 58 */     BeanUtil.propertyCopy(this.savedto, ica7);
/* 59 */     sess.save(ica7);
/* 60 */     sess.flush();
/* 61 */     return null;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\oldage\bs\CounterfeitInformationInputBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
