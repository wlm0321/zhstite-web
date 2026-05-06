/*    */ package WEB.com.insigma.siis.local.business.ruralmedmgmt.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.ruralmedmgmt.bs.YearInsureDataCreateDTO;
/*    */ import com.insigma.siis.local.util.DateUtil;
/*    */ import com.insigma.siis.local.util.SysCal;
/*    */ import com.lbs.leaf.cp.util.SysUtil;
/*    */ import java.sql.CallableStatement;
/*    */ import java.sql.Date;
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
/*    */ public class RuralMedAccountBS
/*    */   extends BSSupport
/*    */ {
/*    */   public void save(YearInsureDataCreateDTO dto) throws AppException {
/* 27 */     String eab009 = dto.getEab009();
/* 28 */     Long aae001 = dto.getAae001();
/* 29 */     String aae011 = SysUtil.getCacheCurrentUser().getUser().getUsername();
/* 30 */     Date aae036 = DateUtil.getSqlDate((new SysCal()).getSysdate());
/* 31 */     HBSession sess = HBUtil.getHBSession();
/*    */     try {
/* 33 */       CallableStatement proc = sess.connection().prepareCall(
/* 34 */           "{call SBP_DENIZENMEDICAREMGMT.p_RuralMedAccountByEab009(?,?,?,?,?,?)}");
/* 35 */       proc.setString(1, eab009);
/* 36 */       proc.setLong(2, aae001.longValue());
/* 37 */       proc.setString(3, aae011);
/* 38 */       proc.setDate(4, aae036);
/* 39 */       proc.registerOutParameter(5, 4);
/* 40 */       proc.registerOutParameter(6, 12);
/* 41 */       proc.execute();
/* 42 */       int return_ret = proc.getInt(5);
/* 43 */       String return_msg = proc.getString(6);
/* 44 */       proc.close();
/* 45 */       if (return_ret == -1) {
/* 46 */         throw new AppException(return_msg);
/*    */       }
/* 48 */     } catch (Exception e) {
/* 49 */       throw new AppException("璋冪敤瀛樺偍杩囩▼寮傚父", e);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\ruralmedmgmt\bs\RuralMedAccountBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
