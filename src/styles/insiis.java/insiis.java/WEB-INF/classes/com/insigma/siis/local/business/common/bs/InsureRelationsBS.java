/*    */ package WEB.com.insigma.siis.local.business.common.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.common.bs.InsureRelationsDTO;
/*    */ import com.insigma.siis.local.business.common.entity.Ea32;
/*    */ import com.insigma.siis.local.util.CopyEventBeanExtends;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ import net.sf.json.JSONArray;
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
/*    */ public class InsureRelationsBS
/*    */   extends BSSupport
/*    */ {
/*    */   public List<Ea32> getInsureRelations(String eac066) throws AppException {
/* 30 */     HBSession sess = HBUtil.getHBSession();
/* 31 */     List<Ea32> list_ea32 = new ArrayList<Ea32>();
/* 32 */     String sql = "from Ea32";
/* 33 */     if (eac066 != null && !"".equalsIgnoreCase(eac066))
/* 34 */       sql = String.valueOf(sql) + " where eac066='" + eac066 + "'"; 
/* 35 */     sql = String.valueOf(sql) + " order by eaz125 asc";
/* 36 */     Query query = sess.createQuery(sql);
/* 37 */     if (query.list().size() <= 0)
/* 38 */       throw new AppException("涓嶅瓨鍦ㄩ櫓绉嶈鍒?); 
/* 39 */     list_ea32 = query.list();
/* 40 */     return list_ea32;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(InsureRelationsDTO dto) throws AppException {
/* 50 */     HBSession sess = HBUtil.getHBSession();
/* 51 */     int k = 0;
/* 52 */     if (dto.getEaz126() != null && dto.getEaz127() != null && dto.getEaz128() != null && dto.getEac066() != null && 
/* 53 */       !"".equalsIgnoreCase(dto.getEaz126()) && !"".equalsIgnoreCase(dto.getEaz127()) && 
/* 54 */       !"".equalsIgnoreCase(dto.getEaz128()) && !"".equalsIgnoreCase(dto.getEac066())) {
/*    */       
/* 56 */       k++;
/* 57 */       Ea32 ea32 = new Ea32();
/* 58 */       CopyEventBeanExtends.copy(dto, ea32);
/* 59 */       if (dto.getEaz125().longValue() == 0L)
/* 60 */         ea32.setEaz125(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_EAZ125")))); 
/* 61 */       sess.saveOrUpdate(ea32);
/*    */     } 
/* 63 */     if (dto.getDelData() != null && !dto.getDelData().equals("")) {
/*    */       
/* 65 */       k++;
/* 66 */       JSONArray del = JSONArray.fromObject(dto.getDelData());
/* 67 */       for (int j = 0; j < del.size(); j++) {
/* 68 */         Long eaz125 = Long.valueOf(del.getLong(j));
/* 69 */         Ea32 ea32_del = (Ea32)sess.get(Ea32.class, eaz125);
/* 70 */         sess.delete(ea32_del);
/*    */       } 
/*    */     } 
/* 73 */     if (k <= 0)
/* 74 */       throw new AppException("娌℃湁瀵逛换浣曡鍒欒繘琛屾搷浣?); 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\common\bs\InsureRelationsBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
