/*    */ package WEB.com.insigma.siis.local.business.common.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.odin.framework.util.BeanUtil;
/*    */ import com.insigma.siis.local.business.common.bs.YearPolParDTO;
/*    */ import com.insigma.siis.local.business.common.entity.Aa02;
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
/*    */ public class YearPolParMgmtBS
/*    */ {
/*    */   public List<YearPolParDTO> getAa02Info(String eaa022) throws AppException {
/* 27 */     Query query = HBUtil.getHBSession().createQuery("from Aa02 where eaa022=:eaa022");
/* 28 */     query.setString("eaa022", eaa022);
/* 29 */     List<YearPolParDTO> aa02list = query.list();
/* 30 */     return aa02list;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(YearPolParDTO yppDTO) throws AppException {
/* 39 */     if (yppDTO.getEaz072().longValue() == 0L) {
/* 40 */       Aa02 aa02in = new Aa02();
/* 41 */       BeanUtil.propertyCopy(yppDTO, aa02in);
/* 42 */       aa02in.setEaz072(Long.valueOf(HBUtil.getSequence("SQ_EAZ072")));
/* 43 */       HBUtil.getHBSession().save(aa02in);
/*    */     }
/*    */     else {
/*    */       
/* 47 */       Aa02 aa02update = (Aa02)HBUtil.getHBSession().load(Aa02.class, yppDTO.getEaz072());
/* 48 */       BeanUtil.propertyCopy(yppDTO, aa02update);
/* 49 */       HBUtil.getHBSession().update(aa02update);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\common\bs\YearPolParMgmtBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
