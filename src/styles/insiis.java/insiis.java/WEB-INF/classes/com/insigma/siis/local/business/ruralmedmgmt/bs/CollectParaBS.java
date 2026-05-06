/*    */ package WEB.com.insigma.siis.local.business.ruralmedmgmt.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.odin.framework.util.BeanUtil;
/*    */ import com.insigma.siis.local.business.common.bs.YearCal;
/*    */ import com.insigma.siis.local.business.common.bs.YearParaDTO;
/*    */ import com.insigma.siis.local.business.fundcollect.entity.Aa05;
/*    */ import com.insigma.siis.local.business.ruralmedmgmt.bs.CollectParaDTO;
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
/*    */ public class CollectParaBS
/*    */ {
/*    */   public List<CollectParaDTO> getCollectPara(Long aae001) throws AppException {
/* 28 */     HBSession sess = HBUtil.getHBSession();
/*    */     
/* 30 */     YearCal yearCal = new YearCal();
/* 31 */     YearParaDTO yearDTO = yearCal.getYearStartToEnd("20", aae001);
/* 32 */     Long aae041 = yearDTO.getAae041();
/* 33 */     Long aae042 = yearDTO.getAae042();
/*    */ 
/*    */     
/* 36 */     Query queryCollPara = sess.createQuery("from Aa05 a where (a.aae140=:aae140_1 or a.aae140=:aae140_2) and a.aae041=:aae041 and a.aae042=:aae042");
/* 37 */     queryCollPara.setString("aae140_1", "25");
/* 38 */     queryCollPara.setString("aae140_2", "26");
/* 39 */     queryCollPara.setLong("aae041", aae041.longValue());
/* 40 */     queryCollPara.setLong("aae042", aae042.longValue());
/* 41 */     if (queryCollPara.list().size() <= 0) {
/* 42 */       throw new AppException("鏈彇寰楁柊鍐滃尰寰佺即鍙傛暟锛?);
/*    */     }
/* 44 */     List<CollectParaDTO> collparalist = new ArrayList<CollectParaDTO>();
/*    */     
/* 46 */     for (int i = 0; i < queryCollPara.list().size(); i++) {
/* 47 */       Aa05 aa05 = queryCollPara.list().get(i);
/* 48 */       CollectParaDTO collparaDTO = new CollectParaDTO();
/* 49 */       BeanUtil.propertyCopy(aa05, collparaDTO);
/* 50 */       collparalist.add(collparaDTO);
/*    */     } 
/* 52 */     return collparalist;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\ruralmedmgmt\bs\CollectParaBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
