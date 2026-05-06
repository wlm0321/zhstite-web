/*    */ package WEB.com.insigma.siis.local.business.fundcollect.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.fundcollect.bs.CainfuinfusetDTO;
/*    */ import com.insigma.siis.local.business.fundcollect.entity.Abe8;
/*    */ import java.util.List;
/*    */ import org.hibernate.Query;
/*    */ import org.hibernate.SQLQuery;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class CainfuinfusetBS
/*    */   extends BSSupport
/*    */ {
/*    */   public Long save(CainfuinfusetDTO cainfuinfusetDto) throws AppException {
/* 19 */     HBSession sess = HBUtil.getHBSession();
/* 20 */     Abe8 abe8 = new Abe8();
/* 21 */     abe8.setAaz308(cainfuinfusetDto.getAaz308());
/* 22 */     abe8.setAae001(cainfuinfusetDto.getAae001());
/* 23 */     abe8.setEab081(cainfuinfusetDto.getEab081());
/* 24 */     abe8.setEab082(cainfuinfusetDto.getEab082());
/* 25 */     abe8.setEab083(cainfuinfusetDto.getEab083());
/* 26 */     abe8.setEab084(cainfuinfusetDto.getEab084());
/* 27 */     abe8.setEab085(cainfuinfusetDto.getEab085());
/* 28 */     abe8.setEab086(cainfuinfusetDto.getEab086());
/* 29 */     sess.save(abe8);
/* 30 */     return cainfuinfusetDto.getAaz308();
/*    */   }
/*    */   
/*    */   public CainfuinfusetDTO getInfo(Long aae001) throws AppException {
/* 34 */     CainfuinfusetDTO dto = new CainfuinfusetDTO();
/* 35 */     HBSession session = HBUtil.getHBSession();
/* 36 */     Query query = session.createQuery("from Abe8 a where a.aae001=:aae001").setLong("aae001", aae001.longValue());
/* 37 */     List<Abe8> list = query.list();
/* 38 */     dto.setEab085(Double.valueOf(0.0D));
/* 39 */     for (Abe8 i : list) {
/* 40 */       dto.setEab085(Double.valueOf(dto.getEab085().doubleValue() + i.getEab085().doubleValue()));
/*    */     }
/* 42 */     String sql = "select  count(0) zjrs  from Ac01 a, Ac43 b, Ab01 c, Ae10 d, Aa10 e, Aa10 f where a.aac001 = b.aac001   and b.aae140 = '25'   and b.aae078 <> '0'   and b.aae017 = '0'   and b.eac002 = '0'   and b.aae003 >= 201501   and b.aae003 <= 201512   and to_char(b.aae079, 'yyyymmdd') <= 20160331   and aae022 >= 0   and aae024 >= 0   and b.Aaz001 = c.aaz001   and b.Aaz001 = d.aaz001   and c.aab001 = e.aaa102   and e.aaa100 = 'EAC131'   and e.aaa105 = f.aaa102   and f.aaa102 <> '330402101'   and f.aaa100 = 'EAC130'";
/* 43 */     SQLQuery sQLQuery = session.createSQLQuery(sql);
/* 44 */     List<Object[]> list_sql = sQLQuery.list();
/* 45 */     dto.setEab081(Long.valueOf(String.valueOf(list_sql.get(0))));
/*    */     
/* 47 */     sql = "select count(0) tfjts from ac01 a, ac43 b, ab01 c, ae10 d, aa10 e, aa10 f where a.aac001 = b.aac001 and b.aae140 = '25' and b.aae017 = '0' and b.aae022 < 0 and b.aae024 < 0 and b.aae003 >= 201501 and b.aae003 <= 201512 and to_char(b.aae079, 'yyyymmdd') <= 20160331 and b.Aaz001 = c.aaz001 and b.Aaz001 = d.aaz001 and c.aab001 = e.aaa102 and e.aaa100 = 'EAC131' and e.aaa105 = f.aaa102 and f.aaa102 <> '330402101' and f.aaa100 = 'EAC130'";
/* 48 */     sQLQuery = session.createSQLQuery(sql);
/* 49 */     list_sql = sQLQuery.list();
/* 50 */     dto.setEab083(Long.valueOf(String.valueOf(list_sql.get(0))));
/*    */     
/* 52 */     dto.setEab081(Long.valueOf(dto.getEab081().longValue() + dto.getEab083().longValue()));
/*    */     
/* 54 */     if (aae001.longValue() == 2015L) {
/* 55 */       dto.setEab084(Double.valueOf(41.11D));
/*    */     } else {
/* 57 */       dto.setEab084(Double.valueOf(49.35D));
/*    */     } 
/*    */     
/* 60 */     if (aae001.longValue() == 2015L) {
/* 61 */       dto.setEab085(Double.valueOf(1.2E7D));
/*    */     } else {
/* 63 */       dto.setEab085(Double.valueOf(0.0D));
/* 64 */       dto.setEab081(Long.valueOf(0L));
/* 65 */       dto.setEab083(Long.valueOf(0L));
/*    */     } 
/*    */ 
/*    */ 
/*    */     
/* 70 */     dto.setEab082(Long.valueOf(0L));
/*    */     
/* 72 */     dto.setEab086(Double.valueOf(0.0D));
/* 73 */     return dto;
/*    */   }
/*    */   
/*    */   public void audit(Long aaz002) throws AppException {}
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\fundcollect\bs\CainfuinfusetBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
