/*    */ package WEB.com.insigma.siis.local.business.injury.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.odin.framework.util.BeanUtil;
/*    */ import com.insigma.siis.local.business.benefitpay.entity.Ace4;
/*    */ import com.insigma.siis.local.business.oldage.bs.BatchAdjustDataTypeDTO;
/*    */ import com.insigma.siis.local.common.IEvent;
/*    */ import org.hibernate.Query;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class BatchBS
/*    */   extends BSSupport
/*    */   implements IEvent
/*    */ {
/*    */   public BatchAdjustDataTypeDTO loadDataType(BatchAdjustDataTypeDTO dataTypeDTO) throws AppException {
/* 23 */     HBSession sess = HBUtil.getHBSession();
/*    */     
/* 25 */     String hql = "from Ace4 ac where ac.id.eae003=:eae003 and ac.id.eae015=:eae015";
/* 26 */     Query query = sess.createQuery(hql);
/* 27 */     query.setString("eae003", dataTypeDTO.getEae003());
/* 28 */     query.setString("eae015", dataTypeDTO.getEae015());
/* 29 */     Ace4 ace4 = (Ace4)query.uniqueResult();
/*    */     
/* 31 */     if (ace4 == null) {
/* 32 */       throw new AppException("娌℃湁鍖归厤鐨勬暟鎹被鍨嬶紒");
/*    */     }
/*    */     
/* 35 */     BeanUtil.propertyCopy(ace4, dataTypeDTO);
/*    */     
/* 37 */     return dataTypeDTO;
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
/* 52 */     return null;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\injury\bs\BatchBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
