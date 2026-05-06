/*    */ package WEB.com.insigma.siis.local.business.fundcollect.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.common.entity.Aa05;
/*    */ import com.insigma.siis.local.business.fundcollect.bs.CollectionParaDTO;
/*    */ import com.insigma.siis.local.util.CopyEventBeanExtends;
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
/*    */ public class CollectionParaMaintainBS
/*    */   extends BSSupport
/*    */ {
/*    */   public List<Aa05> getCollectionPara(String aae140) throws AppException {
/* 28 */     HBSession sess = HBUtil.getHBSession();
/* 29 */     String sql = "from Aa05 a";
/* 30 */     if (!"".equalsIgnoreCase(aae140) && aae140 != null)
/* 31 */       sql = String.valueOf(sql) + " where a.aae140='" + aae140 + "'"; 
/* 32 */     Query query = sess.createQuery(sql);
/* 33 */     List<Aa05> aa05list = query.list();
/* 34 */     return aa05list;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(CollectionParaDTO dto) throws AppException {
/* 42 */     HBSession sess = HBUtil.getHBSession();
/* 43 */     if (dto.getEaz098().longValue() <= 0L)
/* 44 */       dto.setEaz098(Long.valueOf(HBUtil.getSequence("SQ_EAZ098"))); 
/* 45 */     Aa05 aa05 = new Aa05();
/* 46 */     CopyEventBeanExtends.copy(dto, aa05);
/* 47 */     sess.saveOrUpdate(aa05);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\fundcollect\bs\CollectionParaMaintainBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
