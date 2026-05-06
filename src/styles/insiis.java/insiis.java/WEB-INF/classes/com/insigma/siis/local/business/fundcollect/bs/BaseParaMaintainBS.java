/*    */ package WEB.com.insigma.siis.local.business.fundcollect.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.fundcollect.bs.BaseParaDTO;
/*    */ import com.insigma.siis.local.business.fundcollect.entity.Aa06;
/*    */ import com.insigma.siis.local.util.CopyEventBeanExtends;
/*    */ import java.util.ArrayList;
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
/*    */ public class BaseParaMaintainBS
/*    */   extends BSSupport
/*    */ {
/*    */   public List<BaseParaDTO> getBasePara(String aae140) throws AppException {
/* 28 */     String sql = "from Aa06 a";
/* 29 */     if (!"".equalsIgnoreCase(aae140) && aae140 != null)
/* 30 */       sql = String.valueOf(sql) + " where a.aae140='" + aae140 + "'"; 
/* 31 */     Query query = HBUtil.getHBSession().createQuery(sql);
/* 32 */     List<Aa06> aa06list = query.list();
/* 33 */     List<BaseParaDTO> list = new ArrayList<BaseParaDTO>();
/* 34 */     for (Aa06 i : aa06list) {
/* 35 */       BaseParaDTO bpDTO = new BaseParaDTO();
/* 36 */       CopyEventBeanExtends.copy(i, bpDTO);
/* 37 */       list.add(bpDTO);
/*    */     } 
/* 39 */     return list;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(BaseParaDTO dto) throws AppException {
/* 47 */     HBSession sess = HBUtil.getHBSession();
/* 48 */     if (dto.getAaz136().longValue() <= 0L)
/* 49 */       dto.setAaz136(Long.valueOf(HBUtil.getSequence("SQ_AAZ136"))); 
/* 50 */     Aa06 aa06 = new Aa06();
/* 51 */     CopyEventBeanExtends.copy(dto, aa06);
/* 52 */     sess.saveOrUpdate(aa06);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\fundcollect\bs\BaseParaMaintainBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
