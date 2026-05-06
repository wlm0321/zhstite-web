/*     */ package WEB.com.insigma.siis.local.business.fundcollect.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.LedgerParaDTO;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Aa07;
/*     */ import com.insigma.siis.local.module.fundcollection.ledgerparamaintain.Aa07DTO;
/*     */ import com.insigma.siis.local.util.CopyEventBeanExtends;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class LedgerParaMaintainBS
/*     */   extends BSSupport
/*     */ {
/*     */   public List<Aa07DTO> getLedgerPara(String aae140) throws AppException {
/*  30 */     HBSession session = HBUtil.getHBSession();
/*  31 */     String sql = "from Aa07 a";
/*  32 */     if (!"".equalsIgnoreCase(aae140) && aae140 != null)
/*  33 */       sql = String.valueOf(sql) + " where a.aae140='" + aae140 + "'"; 
/*  34 */     Query query = session.createQuery(sql);
/*  35 */     List<Aa07> list_aa07 = query.list();
/*  36 */     List<Aa07DTO> list_dto = new ArrayList<Aa07DTO>();
/*  37 */     for (int i = 0; i < list_aa07.size(); i++) {
/*     */       
/*  39 */       Aa07DTO dto = new Aa07DTO();
/*  40 */       CopyEventBeanExtends.copy(list_aa07.get(i), dto);
/*  41 */       list_dto.add(dto);
/*     */     } 
/*  43 */     return list_dto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void save(LedgerParaDTO dto) throws AppException {
/* 138 */     HBSession sess = HBUtil.getHBSession();
/* 139 */     if (dto.getAaz112().longValue() <= 0L)
/* 140 */       dto.setAaz112(Long.valueOf(HBUtil.getSequence("SQ_AAZ112"))); 
/* 141 */     Aa07 aa07 = new Aa07();
/* 142 */     CopyEventBeanExtends.copy(dto, aa07);
/* 143 */     sess.saveOrUpdate(aa07);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\fundcollect\bs\LedgerParaMaintainBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
