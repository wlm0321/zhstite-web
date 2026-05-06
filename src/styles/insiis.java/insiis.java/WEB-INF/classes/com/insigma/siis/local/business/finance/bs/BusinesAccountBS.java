/*     */ package WEB.com.insigma.siis.local.business.finance.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.business.common.bs.SingleTableParameterMaintainBS;
/*     */ import com.insigma.siis.local.business.finance.bs.BusinesAccountDTO;
/*     */ import com.insigma.siis.local.business.finance.entity.Ad04;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.LinkedList;
/*     */ import java.util.List;
/*     */ import java.util.Vector;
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
/*     */ public class BusinesAccountBS
/*     */   extends SingleTableParameterMaintainBS<Ad04>
/*     */ {
/*     */   public BusinesAccountDTO load(Long ead016) throws AppException {
/*  34 */     HBSession session = HBUtil.getHBSession();
/*  35 */     Ad04 ad04 = (Ad04)session.get(Ad04.class, ead016);
/*  36 */     if (ad04 == null) {
/*  37 */       throw new AppException("涓嶅瓨鍦ㄨ涓氬姟绫诲瀷绀句繚甯愭埛鍏崇郴淇℃伅");
/*     */     }
/*  39 */     BusinesAccountDTO dto = new BusinesAccountDTO();
/*  40 */     CopyIgnoreProperty.copy(ad04, dto);
/*  41 */     return dto;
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
/*     */   public boolean gemination(String aaa121, Long ead014) throws AppException {
/*  53 */     HBSession session = HBUtil.getHBSession();
/*  54 */     Query query = session.createQuery("select count(a.ead016) from Ad04 a where a.aaa121 =:aaa121 and a.ead014 =:ead014");
/*  55 */     query.setString("aaa121", aaa121);
/*  56 */     query.setLong("ead014", ead014.longValue());
/*  57 */     if (((Long)query.uniqueResult()).longValue() > 0L) {
/*  58 */       return true;
/*     */     }
/*  60 */     return false;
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
/*     */   public List<BusinesAccountDTO> query(String aaa121) throws AppException {
/*  73 */     String sql = null;
/*  74 */     List<BusinesAccountDTO> list = null;
/*  75 */     if (aaa121 != null && !aaa121.equals("")) {
/*  76 */       aaa121 = aaa121.replaceAll("'", "'");
/*  77 */       sql = "select a.aae009,b.ead016,b.aaa121,a.ead014,b.ead017 from Ad03 a,Ad04 b where a.ead014 = b.ead014 and b.aaa121 ='" + aaa121 + "' order by b.aaa121";
/*     */     } else {
/*  79 */       sql = "select a.aae009,b.ead016,b.aaa121,a.ead014,b.ead017 from Ad03 a,Ad04 b where a.ead014 = b.ead014 order by b.aaa121";
/*     */     } 
/*  81 */     HBSession session = HBUtil.getHBSession();
/*  82 */     CommonQueryBS query = new CommonQueryBS();
/*  83 */     query.setConnection(session.connection());
/*  84 */     query.setQuerySQL(sql);
/*  85 */     Vector<?> vector = query.query();
/*  86 */     Iterator<?> iterator = vector.iterator();
/*  87 */     if (iterator.hasNext()) {
/*  88 */       list = new LinkedList<BusinesAccountDTO>();
/*  89 */       while (iterator.hasNext()) {
/*  90 */         BusinesAccountDTO dto = new BusinesAccountDTO();
/*  91 */         HashMap tmp = (HashMap)iterator.next();
/*  92 */         if (tmp.get("aae009") != null)
/*  93 */           dto.setAae009(tmp.get("aae009").toString()); 
/*  94 */         if (tmp.get("ead016") != null)
/*  95 */           dto.setEad016(Long.valueOf(tmp.get("ead016").toString())); 
/*  96 */         if (tmp.get("aaa121") != null)
/*  97 */           dto.setAaa121(tmp.get("aaa121").toString()); 
/*  98 */         if (tmp.get("ead014") != null)
/*  99 */           dto.setEad014(Long.valueOf(tmp.get("ead014").toString())); 
/* 100 */         if (tmp.get("ead017") != null)
/* 101 */           dto.setEad017(Long.valueOf(tmp.get("ead017").toString())); 
/* 102 */         list.add(dto);
/*     */       } 
/*     */     } 
/* 105 */     return list;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\finance\bs\BusinesAccountBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
