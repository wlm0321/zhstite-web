/*     */ package WEB.com.insigma.siis.local.business.finance.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.finance.bs.InsurMappingFoundDTO;
/*     */ import com.insigma.siis.local.business.finance.entity.Aa15;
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
/*     */ 
/*     */ 
/*     */ public class InsurMappingFoundBS
/*     */ {
/*     */   public void save(InsurMappingFoundDTO dto) throws AppException {
/*  31 */     Aa15 aa15 = new Aa15();
/*  32 */     CopyIgnoreProperty.copy(dto, aa15);
/*  33 */     String aaz072 = HBUtil.getSequence("SQ_AAZ072");
/*  34 */     aa15.setAaz072(Long.valueOf(aaz072));
/*  35 */     HBSession session = HBUtil.getHBSession();
/*  36 */     session.save(aa15);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void update(InsurMappingFoundDTO dto) throws AppException {
/*  47 */     Aa15 aa15 = new Aa15();
/*  48 */     CopyIgnoreProperty.copy(dto, aa15);
/*  49 */     HBSession session = HBUtil.getHBSession();
/*  50 */     session.update(aa15);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<InsurMappingFoundDTO> query() throws AppException {
/*  60 */     HBSession session = HBUtil.getHBSession();
/*  61 */     Query query = session.createQuery("select a from Aa15 a order by a.aae140");
/*  62 */     List<Aa15> lst = query.list();
/*  63 */     List<InsurMappingFoundDTO> list = null;
/*  64 */     if (lst != null && !lst.isEmpty()) {
/*  65 */       list = new LinkedList<InsurMappingFoundDTO>();
/*  66 */       for (Aa15 aa15 : lst) {
/*  67 */         InsurMappingFoundDTO dto = new InsurMappingFoundDTO();
/*  68 */         CopyIgnoreProperty.copy(aa15, dto);
/*  69 */         list.add(dto);
/*     */       } 
/*     */     } 
/*  72 */     return list;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public InsurMappingFoundDTO load(Long aaz072) throws AppException {
/*  82 */     HBSession session = HBUtil.getHBSession();
/*  83 */     Aa15 aa15 = (Aa15)session.get(Aa15.class, aaz072);
/*  84 */     if (aa15 == null) {
/*  85 */       throw new AppException("涓嶅瓨鍦ㄨ淇濋櫓闄╃瀵瑰簲鍩洪噾鍙傛暟淇℃伅");
/*     */     }
/*  87 */     InsurMappingFoundDTO dto = new InsurMappingFoundDTO();
/*  88 */     CopyIgnoreProperty.copy(aa15, dto);
/*  89 */     return dto;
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
/*     */   public boolean gemination(String aae140, String aaa007, String aae100) throws AppException {
/* 101 */     HBSession session = HBUtil.getHBSession();
/* 102 */     Query query = session.createQuery("select count(a.aaz072) from Aa15 a where a.aae140 =:aae140 and a.aaa007 =:aaa007 and a.aae100 =:aae100");
/*     */     
/* 104 */     query.setString("aae140", aae140);
/* 105 */     query.setString("aaa007", aaa007);
/* 106 */     query.setString("aae100", aae100);
/* 107 */     if (((Long)query.uniqueResult()).longValue() > 0L) {
/* 108 */       return true;
/*     */     }
/* 110 */     return false;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\finance\bs\InsurMappingFoundBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
