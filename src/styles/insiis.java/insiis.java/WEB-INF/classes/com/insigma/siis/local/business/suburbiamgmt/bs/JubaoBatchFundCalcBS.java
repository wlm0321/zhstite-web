/*    */ package WEB.com.insigma.siis.local.business.suburbiamgmt.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.comm.CommQueryBS;
/*    */ import com.insigma.odin.framework.comm.query.PageQueryData;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.common.search.SearchDTO;
/*    */ import com.lbs.leaf.cp.util.SysUtil;
/*    */ import java.sql.CallableStatement;
/*    */ import java.sql.SQLException;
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
/*    */ public class JubaoBatchFundCalcBS
/*    */   extends BSSupport
/*    */ {
/*    */   public PageQueryData searchPersonInfo(SearchDTO searchDTO) throws AppException {
/* 32 */     String sql = searchDTO.getSearchText();
/*    */     
/* 34 */     CommQueryBS bs = new CommQueryBS();
/* 35 */     return bs.query(sql, "SQL", (Integer.valueOf(searchDTO.getStart()) == null) ? 0 : searchDTO.getStart(), searchDTO.getLimit());
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(String eab009, Long aaz001) throws AppException {
/* 42 */     HBSession session = HBUtil.getHBSession();
/* 43 */     Long aaz002 = BusinessLogBS.initializeBusLog("T20090", "1");
/* 44 */     if (aaz001 == null) {
/* 45 */       aaz001 = Long.valueOf(0L);
/*    */     }
/* 47 */     CallableStatement proc = null;
/*    */     try {
/* 49 */       proc = session
/* 50 */         .connection()
/* 51 */         .prepareCall(
/* 52 */           "{ call Sbp_Denizenoldmgmt.p_Jubaofundcollection(?,?,?,?,?,?,?) }");
/*    */       
/* 54 */       proc.setLong(1, 0L);
/* 55 */       proc.setLong(2, aaz001.longValue());
/* 56 */       proc.setString(3, eab009);
/* 57 */       proc.setString(4, "T20090");
/* 58 */       proc.setString(5, SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 59 */       proc.registerOutParameter(6, 4);
/* 60 */       proc.registerOutParameter(7, 12);
/* 61 */       proc.execute();
/* 62 */       Integer ret = Integer.valueOf(proc.getInt(6));
/* 63 */       String msg = proc.getString(7);
/* 64 */       if (ret.intValue() == -1) {
/* 65 */         throw new AppException(msg);
/*    */       }
/* 67 */       session.flush();
/* 68 */     } catch (SQLException e) {
/* 69 */       throw new AppException("涓汉缂磋垂鏍稿畾澶辫触", e);
/*    */     } finally {
/*    */       try {
/* 72 */         if (proc != null)
/* 73 */           proc.close(); 
/* 74 */       } catch (SQLException ex) {
/* 75 */         throw new AppException("", ex);
/*    */       } 
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\suburbiamgmt\bs\JubaoBatchFundCalcBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
