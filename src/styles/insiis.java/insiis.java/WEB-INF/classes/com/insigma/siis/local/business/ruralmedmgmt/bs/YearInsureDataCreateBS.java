/*    */ package WEB.com.insigma.siis.local.business.ruralmedmgmt.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*    */ import com.insigma.siis.local.business.ruralmedmgmt.bs.YearInsureDataCreateDTO;
/*    */ import java.sql.CallableStatement;
/*    */ import java.util.HashMap;
/*    */ import java.util.Iterator;
/*    */ import java.util.Vector;
/*    */ 
/*    */ public class YearInsureDataCreateBS
/*    */   extends BSSupport
/*    */ {
/*    */   public YearInsureDataCreateDTO save(YearInsureDataCreateDTO dto) throws AppException {
/* 18 */     String eab009 = dto.getEab009();
/* 19 */     Long aae001 = dto.getAae001();
/* 20 */     HBSession sess = HBUtil.getHBSession();
/*    */     try {
/* 22 */       CallableStatement proc = sess.connection().prepareCall(
/* 23 */           "{call SBP_DENIZENMEDICAREMGMT.p_DenizenauditByEab009(?,?,?,?)}");
/* 24 */       proc.setString(1, eab009);
/* 25 */       proc.setLong(2, aae001.longValue());
/* 26 */       proc.registerOutParameter(3, 4);
/* 27 */       proc.registerOutParameter(4, 12);
/* 28 */       proc.execute();
/* 29 */       int return_ret = proc.getInt(3);
/* 30 */       String return_msg = proc.getString(4);
/* 31 */       proc.close();
/* 32 */       if (return_ret == -1) {
/* 33 */         throw new AppException(return_msg);
/*    */       }
/* 35 */     } catch (Exception e) {
/* 36 */       throw new AppException("璋冪敤瀛樺偍杩囩▼寮傚父", e);
/*    */     } 
/* 38 */     StringBuffer sql = new StringBuffer();
/* 39 */     sql.append("select sum(decode(a.aae140, '25', 1, 0)) xiaoe, sum(decode(a.aae140, '26', 1, 0)) dae from ac47 a where a.aae001=" + 
/* 40 */         aae001 + " and a.eaz076 in (select aaa102 from aa10 where aaa100='EAZ076' and aaa105=" + eab009 + ")");
/*    */     
/* 42 */     CommonQueryBS query = new CommonQueryBS();
/* 43 */     query.setConnection(sess.connection());
/* 44 */     query.setQuerySQL(sql.toString());
/* 45 */     Vector<?> vector = query.query();
/* 46 */     Iterator<?> iterator = vector.iterator();
/* 47 */     if (iterator.hasNext()) {
/* 48 */       HashMap tmp = (HashMap)iterator.next();
/* 49 */       if (tmp.get("dae") != null) {
/* 50 */         dto.setDaenum(Long.valueOf(tmp.get("dae").toString()));
/*    */       }
/* 52 */       if (tmp.get("xiaoe") != null) {
/* 53 */         dto.setXiaoenum(Long.valueOf(tmp.get("xiaoe").toString()));
/*    */       }
/*    */     } 
/* 56 */     return dto;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\ruralmedmgmt\bs\YearInsureDataCreateBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
