/*    */ package WEB.com.insigma.siis.local.business.common.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.odin.framework.util.BeanUtil;
/*    */ import com.insigma.siis.local.business.common.bs.YearParaDTO;
/*    */ import com.insigma.siis.local.business.common.entity.Aa03;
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
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class YearCal
/*    */ {
/*    */   public Long getYear(String eaa024, Long aae002) throws AppException {
/* 33 */     HBSession session = HBUtil.getHBSession();
/* 34 */     Query query = session.createQuery("from Aa03 a where a.eaa024=:eaa024 and a.aae041 <=:aae002 and a.aae042 >=:aae002");
/* 35 */     query.setString("eaa024", eaa024);
/* 36 */     query.setLong("aae002", aae002.longValue());
/* 37 */     List<Aa03> list = query.list();
/* 38 */     if (list.size() <= 0) {
/* 39 */       throw new AppException("鏈壘鍒板勾搴﹀弬鏁帮紒");
/*    */     }
/*    */     
/* 42 */     return ((Aa03)list.get(0)).getAae001();
/*    */   }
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
/*    */   public YearParaDTO getYearStartToEnd(String eaa024, Long aae001) throws AppException {
/* 55 */     HBSession session = HBUtil.getHBSession();
/* 56 */     Query query = session.createQuery("from Aa03 a where a.eaa024=:eaa024 and a.aae001=:aae001");
/* 57 */     query.setString("eaa024", eaa024);
/* 58 */     query.setLong("aae001", aae001.longValue());
/* 59 */     if (query.list().size() <= 0) {
/* 60 */       throw new AppException("鏈壘鍒板勾搴﹀弬鏁帮紒");
/*    */     }
/* 62 */     YearParaDTO yearparaDTO = new YearParaDTO();
/* 63 */     Aa03 aa03 = query.list().get(0);
/* 64 */     BeanUtil.propertyCopy(aa03, yearparaDTO);
/* 65 */     return yearparaDTO;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\common\bs\YearCal.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
