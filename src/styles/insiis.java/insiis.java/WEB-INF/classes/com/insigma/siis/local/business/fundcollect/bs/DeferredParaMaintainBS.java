/*     */ package WEB.com.insigma.siis.local.business.fundcollect.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.DeferredPayRulesDTO;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.DeferredTransferRulesDTO;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Aa49;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Aa51;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Aa52;
/*     */ import com.insigma.siis.local.util.CopyEventBeanExtends;
/*     */ import com.insigma.siis.local.util.KeyAndValueDTO;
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
/*     */ public class DeferredParaMaintainBS
/*     */   extends BSSupport
/*     */ {
/*     */   public List<DeferredPayRulesDTO> getPayRulesInfo(String aaa121, String aae140) throws AppException {
/*  31 */     String sql = "from Aa52 a where a.aaa121='" + aaa121 + "'";
/*  32 */     if (!"".equalsIgnoreCase(aae140))
/*  33 */       sql = String.valueOf(sql) + "and a.aae140='" + aae140 + "'"; 
/*  34 */     Query query = HBUtil.getHBSession().createQuery(sql);
/*  35 */     List<Aa52> aa52list = query.list();
/*  36 */     List<DeferredPayRulesDTO> list = new ArrayList<DeferredPayRulesDTO>();
/*  37 */     for (int i = 0; i < aa52list.size(); i++) {
/*  38 */       Aa52 aa52 = aa52list.get(i);
/*  39 */       DeferredPayRulesDTO dto = new DeferredPayRulesDTO();
/*  40 */       CopyEventBeanExtends.copy(aa52, dto);
/*  41 */       list.add(dto);
/*     */     } 
/*  43 */     return list;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<KeyAndValueDTO<Long, String>> getPayRules() throws AppException {
/*  53 */     List<KeyAndValueDTO<Long, String>> list = new ArrayList<KeyAndValueDTO<Long, String>>();
/*  54 */     List<Aa51> list_aa51 = HBUtil.getHBSession().createQuery("from Aa51 a ").list();
/*  55 */     if (list_aa51.size() > 0)
/*     */     {
/*  57 */       for (int i = 0; i < list_aa51.size(); i++) {
/*     */         
/*  59 */         KeyAndValueDTO<Long, String> dto = new KeyAndValueDTO();
/*  60 */         dto.setKey(((Aa51)list_aa51.get(i)).getAaz314());
/*  61 */         dto.setValue(((Aa51)list_aa51.get(i)).getEaa081());
/*  62 */         list.add(dto);
/*     */       } 
/*     */     }
/*  65 */     return list;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Aa51 getPayRule(Long aaz314) throws AppException {
/*  74 */     Query query = HBUtil.getHBSession().createQuery("from Aa51 a where a.aaz314=:aaz314");
/*  75 */     query.setLong("aaz314", aaz314.longValue());
/*  76 */     Aa51 aa51 = query.list().get(0);
/*  77 */     return aa51;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<Aa49> getTransferRulesInfo(String aaz314) throws AppException {
/*  87 */     Query query = HBUtil.getHBSession().createQuery("from Aa49 a where a.aaz314=:aaz314");
/*  88 */     query.setString("aaz314", aaz314);
/*  89 */     List<Aa49> list_aa49 = query.list();
/*  90 */     List<Aa49> lst_aa49 = new ArrayList<Aa49>();
/*  91 */     for (int i = 0; i < list_aa49.size(); i++) {
/*  92 */       Aa49 aa49 = list_aa49.get(i);
/*  93 */       lst_aa49.add(aa49);
/*     */     } 
/*  95 */     return lst_aa49;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void savePayRules(DeferredPayRulesDTO dto) throws AppException {
/* 104 */     HBSession sess = HBUtil.getHBSession();
/* 105 */     Aa52 aa52 = new Aa52();
/* 106 */     CopyEventBeanExtends.copy(dto, aa52);
/* 107 */     if (aa52.getAaz314().longValue() <= 0L)
/* 108 */       aa52.setAaz314(Long.valueOf(HBUtil.getSequence("SQ_AAZ314"))); 
/* 109 */     sess.saveOrUpdate(aa52);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void saveTransferRules(DeferredTransferRulesDTO dto) throws AppException {
/* 117 */     HBSession sess = HBUtil.getHBSession();
/* 118 */     Aa49 aa49 = new Aa49();
/* 119 */     CopyEventBeanExtends.copy(dto, aa49);
/* 120 */     if (aa49.getAaz316().longValue() <= 0L)
/* 121 */       aa49.setAaz316(Long.valueOf(HBUtil.getSequence("SQ_AAZ316"))); 
/* 122 */     sess.saveOrUpdate(aa49);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\fundcollect\bs\DeferredParaMaintainBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
