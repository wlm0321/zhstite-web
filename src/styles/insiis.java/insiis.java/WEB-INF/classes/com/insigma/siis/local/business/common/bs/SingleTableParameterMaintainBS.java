/*    */ package WEB.com.insigma.siis.local.business.common.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*    */ import java.util.LinkedList;
/*    */ import java.util.List;
/*    */ import org.hibernate.Query;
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
/*    */ public abstract class SingleTableParameterMaintainBS<beanType>
/*    */ {
/*    */   public <dtoType> void save(dtoType dto, Class<beanType> classes) throws AppException {
/* 30 */     beanType obj = null;
/*    */     try {
/* 32 */       obj = classes.newInstance();
/* 33 */     } catch (InstantiationException e) {
/* 34 */       throw new AppException("鏋勯€犲け璐?, e);
/* 35 */     } catch (IllegalAccessException e) {
/* 36 */       throw new AppException("鏋勯€犲け璐?, e);
/*    */     } 
/* 38 */     CopyIgnoreProperty.copy(dto, obj);
/* 39 */     HBSession session = HBUtil.getHBSession();
/* 40 */     session.save(obj);
/*    */   }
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
/*    */   public <dtoType> void update(dtoType dto, Class<beanType> classes) throws AppException {
/* 53 */     beanType obj = null;
/*    */     try {
/* 55 */       obj = classes.newInstance();
/* 56 */     } catch (InstantiationException e) {
/* 57 */       throw new AppException("鏋勯€犲け璐?, e);
/* 58 */     } catch (IllegalAccessException e) {
/* 59 */       throw new AppException("鏋勯€犲け璐?, e);
/*    */     } 
/* 61 */     CopyIgnoreProperty.copy(dto, obj);
/* 62 */     HBSession session = HBUtil.getHBSession();
/* 63 */     session.update(obj);
/*    */   }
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
/*    */   public <dtoType> List<dtoType> query(String hql, Class<dtoType> classes) throws AppException {
/* 76 */     HBSession session = HBUtil.getHBSession();
/* 77 */     Query query = session.createQuery(hql);
/* 78 */     List<beanType> lst = query.list();
/* 79 */     List<dtoType> list = null;
/* 80 */     if (lst != null && !lst.isEmpty()) {
/* 81 */       list = new LinkedList<dtoType>();
/* 82 */       for (beanType ad01 : lst) {
/* 83 */         dtoType dto = null;
/*    */         try {
/* 85 */           dto = classes.newInstance();
/* 86 */         } catch (InstantiationException e) {
/* 87 */           throw new AppException("鏋勯€犲け璐?, e);
/* 88 */         } catch (IllegalAccessException e) {
/* 89 */           throw new AppException("鏋勯€犲け璐?, e);
/*    */         } 
/* 91 */         CopyIgnoreProperty.copy(ad01, dto);
/* 92 */         list.add(dto);
/*    */       } 
/*    */     } 
/* 95 */     return list;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\common\bs\SingleTableParameterMaintainBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
