/*    */ package WEB.com.insigma.siis.local.module.xianshangylzy.ybzlslprint;
/*    */ 
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.task.taskdto.ZYD02DTO;
/*    */ import com.insigma.siis.local.module.xianshangylzy.ybzlslprint.YbzlslForm;
/*    */ import java.util.Iterator;
/*    */ import org.apache.commons.lang.StringUtils;
/*    */ import org.hibernate.SQLQuery;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class YbzlslPrintVS
/*    */   extends VSSupport
/*    */ {
/*    */   public ZYD02DTO queryZyD02ByAga001(String aga001) throws Exception {
/* 18 */     HBSession sess = HBUtil.getHBSession();
/* 19 */     ZYD02DTO zydto = new ZYD02DTO();
/* 20 */     StringBuffer buff = new StringBuffer();
/* 21 */     buff.append(" select aae009,bae005,bae214,eab218 ,aae010,bae007,b.aaz308,b.aac002,b.aac003");
/* 22 */     buff.append("   from zy_7103 a, zy_d02 b ");
/* 23 */     buff.append("  where a.aaz308 = b.aaz308 ");
/* 24 */     buff.append("    and b.aaz308 in (select max(aaz308) from zy_d02 where 1 = 1 group by aga001)");
/* 25 */     buff.append("    and a.aga001 = :aga001");
/* 26 */     SQLQuery query = sess.createSQLQuery(buff.toString());
/* 27 */     query.setString("aga001", aga001);
/* 28 */     Iterator<Object[]> ite = query.list().iterator();
/* 29 */     while (ite.hasNext()) {
/* 30 */       Object[] obj = ite.next();
/* 31 */       zydto.setAae009((obj[0] == null) ? "" : obj[0].toString());
/* 32 */       zydto.setBae005((obj[1] == null) ? "" : obj[1].toString());
/* 33 */       zydto.setBae214((obj[2] == null) ? "" : obj[2].toString());
/* 34 */       zydto.setEab218((obj[3] == null) ? "" : obj[3].toString());
/* 35 */       zydto.setAae010((obj[4] == null) ? "" : obj[4].toString());
/* 36 */       zydto.setBae007((obj[5] == null) ? "" : obj[5].toString());
/* 37 */       zydto.setAaz308((obj[6] == null) ? null : Long.valueOf(Long.parseLong(obj[6].toString())));
/* 38 */       zydto.setAac002((obj[7] == null) ? "" : obj[7].toString());
/* 39 */       zydto.setAac003((obj[8] == null) ? "" : obj[8].toString());
/*    */     } 
/*    */     
/* 42 */     if (!StringUtils.isEmpty(zydto.getAac002())) {
/* 43 */       query = sess.createSQLQuery("select aac001 from ac01 where aae135=:aae135 and aac003=:aac003");
/* 44 */       query.setString("aae135", zydto.getAac002());
/* 45 */       query.setString("aac003", zydto.getAac003().trim());
/* 46 */       ite = query.list().iterator();
/* 47 */       while (ite.hasNext()) {
/* 48 */         Object obj = ite.next();
/* 49 */         zydto.setAac001((obj == null) ? "" : obj.toString());
/*    */       } 
/*    */     } 
/* 52 */     return zydto;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public Long save(YbzlslForm zyfrom) throws Exception {
/* 58 */     StringBuffer buff = new StringBuffer();
/* 59 */     buff.append(" update zy_d02 ");
/* 60 */     buff.append("    set aae009 = :aae009 , bae005 = :bae005 , bae214 = :bae214 , eab218 = :eab218 , aae010 = :aae010 , bae007 = :bae007  ");
/* 61 */     buff.append("  where aaz308 = :aaz308 ");
/* 62 */     HBSession sess = HBUtil.getHBSession();
/* 63 */     SQLQuery query = sess.createSQLQuery(buff.toString());
/* 64 */     query.setString("aae009", zyfrom.getAae009());
/* 65 */     query.setString("bae005", zyfrom.getBae005());
/* 66 */     query.setString("bae214", zyfrom.getBae214());
/* 67 */     query.setString("eab218", zyfrom.getEab218());
/* 68 */     query.setString("aae010", zyfrom.getAae010());
/* 69 */     query.setString("bae007", zyfrom.getBae007());
/* 70 */     query.setLong("aaz308", zyfrom.getAaz308().longValue());
/* 71 */     return Long.valueOf(query.executeUpdate());
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\xianshangylzy\ybzlslprint\YbzlslPrintVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
