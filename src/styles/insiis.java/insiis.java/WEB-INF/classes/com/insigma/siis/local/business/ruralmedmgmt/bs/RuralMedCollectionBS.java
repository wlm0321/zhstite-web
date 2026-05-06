/*    */ package WEB.com.insigma.siis.local.business.ruralmedmgmt.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*    */ import com.insigma.siis.local.business.ruralmedmgmt.bs.RuralMedCollectionDTO;
/*    */ import java.sql.CallableStatement;
/*    */ import java.util.HashMap;
/*    */ import java.util.Iterator;
/*    */ import java.util.Vector;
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
/*    */ public class RuralMedCollectionBS
/*    */   extends BSSupport
/*    */ {
/*    */   public RuralMedCollectionDTO save(RuralMedCollectionDTO ruralmedcolDTO) throws AppException {
/* 31 */     Long aae001 = ruralmedcolDTO.getAae001();
/* 32 */     String eab009 = ruralmedcolDTO.getEab009();
/* 33 */     HBSession sess = HBUtil.getHBSession();
/*    */     try {
/* 35 */       CallableStatement proc = sess.connection().prepareCall(
/* 36 */           "{call SBP_DENIZENMEDICAREMGMT.p_CollectBalanceByEab009(?,?,?,?)}");
/* 37 */       proc.setLong(1, aae001.longValue());
/* 38 */       proc.setString(2, eab009);
/* 39 */       proc.registerOutParameter(3, 4);
/* 40 */       proc.registerOutParameter(4, 12);
/* 41 */       proc.execute();
/* 42 */       int return_ret = proc.getInt(3);
/* 43 */       String return_msg = proc.getString(4);
/* 44 */       proc.close();
/* 45 */       if (return_ret == -1) {
/* 46 */         throw new AppException(return_msg);
/*    */       }
/* 48 */     } catch (Exception e) {
/* 49 */       throw new AppException("璋冪敤瀛樺偍杩囩▼寮傚父", e);
/*    */     } 
/* 51 */     StringBuffer sql = new StringBuffer();
/* 52 */     sql.append("select a.aae140 aae140, sum(a.aae022) aae022,sum(a.aae026) aae026,sum(a.aae024) aae024,sum(a.aae028) aae028 from ac46 a where a.aae001=" + 
/* 53 */         aae001 + " and a.eaz076 in (select aaa102 from aa10 where aaa100='EAZ076' and aaa105=" + eab009 + ") group by a.aae140");
/* 54 */     CommonQueryBS query = new CommonQueryBS();
/* 55 */     query.setConnection(sess.connection());
/* 56 */     query.setQuerySQL(sql.toString());
/* 57 */     Vector<?> vector = query.query();
/* 58 */     Iterator<?> iterator = vector.iterator();
/* 59 */     if (iterator.hasNext()) {
/* 60 */       while (iterator.hasNext()) {
/* 61 */         HashMap tmp = (HashMap)iterator.next();
/* 62 */         String aae140 = "";
/* 63 */         if (tmp.get("aae140") != null) {
/* 64 */           aae140 = tmp.get("aae140").toString();
/*    */         }
/* 66 */         if (aae140.equals("25")) {
/* 67 */           if (tmp.get("aae022") != null) {
/* 68 */             ruralmedcolDTO.setAae022_xiaoe(Double.valueOf(tmp.get("aae022").toString()));
/*    */           }
/* 70 */           if (tmp.get("aae024") != null) {
/* 71 */             ruralmedcolDTO.setAae024_xiaoe(Double.valueOf(tmp.get("aae024").toString()));
/*    */           }
/* 73 */           if (tmp.get("aae026") != null) {
/* 74 */             ruralmedcolDTO.setAae026_xiaoe(Double.valueOf(tmp.get("aae026").toString()));
/*    */           }
/* 76 */           if (tmp.get("aae028") != null) {
/* 77 */             ruralmedcolDTO.setAae028_xiaoe(Double.valueOf(tmp.get("aae028").toString()));
/*    */           }
/*    */         } 
/* 80 */         if (aae140.equals("26")) {
/* 81 */           if (tmp.get("aae022") != null) {
/* 82 */             ruralmedcolDTO.setAae022_dae(Double.valueOf(tmp.get("aae022").toString()));
/*    */           }
/* 84 */           if (tmp.get("aae024") != null) {
/* 85 */             ruralmedcolDTO.setAae024_dae(Double.valueOf(tmp.get("aae024").toString()));
/*    */           }
/* 87 */           if (tmp.get("aae026") != null) {
/* 88 */             ruralmedcolDTO.setAae026_dae(Double.valueOf(tmp.get("aae026").toString()));
/*    */           }
/* 90 */           if (tmp.get("aae028") != null) {
/* 91 */             ruralmedcolDTO.setAae028_dae(Double.valueOf(tmp.get("aae028").toString()));
/*    */           }
/*    */         } 
/*    */       } 
/*    */     }
/* 96 */     return ruralmedcolDTO;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\ruralmedmgmt\bs\RuralMedCollectionBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
