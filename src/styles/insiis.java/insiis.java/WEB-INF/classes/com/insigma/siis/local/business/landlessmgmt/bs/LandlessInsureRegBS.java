/*    */ package WEB.com.insigma.siis.local.business.landlessmgmt.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.comm.CommQueryBS;
/*    */ import com.insigma.odin.framework.comm.query.PageQueryData;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.common.search.SearchDTO;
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
/*    */ public class LandlessInsureRegBS
/*    */   extends BSSupport
/*    */ {
/*    */   public PageQueryData searchPersonInfo(SearchDTO searchDTO) throws AppException {
/* 28 */     String sql = searchDTO.getSearchText();
/*    */     
/* 30 */     CommQueryBS bs = new CommQueryBS();
/* 31 */     return bs.query(sql, "SQL", (Integer.valueOf(searchDTO.getStart()) == null) ? 0 : searchDTO.getStart(), searchDTO.getLimit());
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public Double getCollectionPara(Long aaz289) throws AppException {
/* 42 */     HBSession sess = HBUtil.getHBSession();
/* 43 */     Query query = sess.createQuery("select a.aaa041 from Aa05 a where a.aaz289=:aaz289 and aae100=:aae100");
/* 44 */     query.setLong("aaz289", aaz289.longValue());
/* 45 */     query.setString("aae100", "1");
/* 46 */     List<Double> list = query.list();
/* 47 */     if (list.size() <= 0) {
/* 48 */       throw new AppException("鏈壘鍒板緛缂磋鍒欏弬鏁?);
/*    */     }
/* 50 */     return list.get(0);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public Boolean checkLandlessReg(String aae135) throws AppException {
/* 60 */     HBSession sess = HBUtil.getHBSession();
/* 61 */     Query query = sess.createQuery("from Act1 a where a.aae135=:aae135 and a.aae140=:aae140");
/* 62 */     query.setString("aae135", aae135);
/* 63 */     query.setString("aae140", "13");
/* 64 */     if (query.list().size() > 0)
/*    */     {
/* 66 */       return Boolean.valueOf(true);
/*    */     }
/* 68 */     return Boolean.valueOf(false);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public Boolean checkOldReg(Long aac001) throws AppException {
/* 78 */     HBSession sess = HBUtil.getHBSession();
/* 79 */     Query query = sess.createQuery("from Ac02 a where a.aae140 in ('10','11','12','13','15') and a.aac001=:aac001 and a.aac008='1'");
/*    */     
/* 81 */     query.setLong("aac001", aac001.longValue());
/* 82 */     if (query.list().size() > 0)
/*    */     {
/* 84 */       return Boolean.valueOf(true);
/*    */     }
/* 86 */     return Boolean.valueOf(false);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\landlessmgmt\bs\LandlessInsureRegBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
