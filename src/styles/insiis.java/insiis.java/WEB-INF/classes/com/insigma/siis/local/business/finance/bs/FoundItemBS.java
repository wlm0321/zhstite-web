/*     */ package WEB.com.insigma.siis.local.business.finance.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.finance.bs.FoundItemDTO;
/*     */ import com.insigma.siis.local.business.finance.entity.Aa16;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import java.util.LinkedList;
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
/*     */ 
/*     */ 
/*     */ public class FoundItemBS
/*     */ {
/*     */   public void save(FoundItemDTO dto) throws AppException {
/*  29 */     Aa16 aa16 = new Aa16();
/*  30 */     CopyIgnoreProperty.copy(dto, aa16);
/*  31 */     HBSession session = HBUtil.getHBSession();
/*  32 */     session.save(aa16);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void update(FoundItemDTO dto) throws AppException {
/*  43 */     Aa16 aa16 = new Aa16();
/*  44 */     CopyIgnoreProperty.copy(dto, aa16);
/*  45 */     HBSession session = HBUtil.getHBSession();
/*  46 */     session.update(aa16);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<FoundItemDTO> query(String aaa007) throws AppException {
/*  57 */     HBSession session = HBUtil.getHBSession();
/*  58 */     Query query = null;
/*  59 */     if (aaa007 != null && !aaa007.equals("")) {
/*  60 */       query = session.createQuery("select a from Aa16 a where a.aaa007 =:aaa007 order by a.aaa157 desc");
/*  61 */       query.setString("aaa007", aaa007);
/*     */     } else {
/*  63 */       query = session.createQuery("select a from Aa16 a  order by a.aaa157 desc");
/*     */     } 
/*  65 */     List<Aa16> lst = query.list();
/*  66 */     List<FoundItemDTO> list = null;
/*  67 */     if (lst != null && !lst.isEmpty()) {
/*  68 */       list = new LinkedList<FoundItemDTO>();
/*  69 */       for (Aa16 aa16 : lst) {
/*  70 */         FoundItemDTO dto = new FoundItemDTO();
/*  71 */         CopyIgnoreProperty.copy(aa16, dto);
/*  72 */         list.add(dto);
/*     */       } 
/*     */     } 
/*  75 */     return list;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public FoundItemDTO load(String aaa157) throws AppException {
/*  85 */     HBSession session = HBUtil.getHBSession();
/*  86 */     Aa16 aa16 = (Aa16)session.get(Aa16.class, aaa157);
/*  87 */     if (aa16 == null) {
/*  88 */       throw new AppException("涓嶅瓨鍦ㄨ鍩洪噾娆鹃」淇℃伅");
/*     */     }
/*  90 */     FoundItemDTO dto = new FoundItemDTO();
/*  91 */     CopyIgnoreProperty.copy(aa16, dto);
/*  92 */     return dto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean gemination(String aaa157, String aad006) throws AppException {
/* 103 */     HBSession session = HBUtil.getHBSession();
/* 104 */     Query query = session.createQuery("select count(a.aaa157) from Aa16 a where a.aaa157 =:aaa157 and a.aad006 =:aad006");
/* 105 */     query.setString("aaa157", aaa157);
/* 106 */     query.setString("aad006", aad006);
/* 107 */     if (((Long)query.uniqueResult()).longValue() > 0L) {
/* 108 */       return true;
/*     */     }
/* 110 */     return false;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\finance\bs\FoundItemBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
