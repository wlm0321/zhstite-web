/*    */ package WEB.com.insigma.siis.local.business.ruralmedmgmt.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*    */ import com.insigma.siis.local.business.ruralmedmgmt.bs.RuralMedFundDTO;
/*    */ import com.insigma.siis.local.util.DateUtil;
/*    */ import java.sql.CallableStatement;
/*    */ import java.sql.Date;
/*    */ import java.util.ArrayList;
/*    */ import java.util.Date;
/*    */ import java.util.HashMap;
/*    */ import java.util.Iterator;
/*    */ import java.util.List;
/*    */ import java.util.Vector;
/*    */ 
/*    */ public class RuralMedTownFundBS extends BSSupport {
/*    */   public List<RuralMedFundDTO> getRuralMedTownFund(String eab009) throws AppException {
/* 21 */     StringBuffer sql = new StringBuffer();
/* 22 */     Long aae001 = Long.valueOf(DateUtil.sysDateToNum().longValue() / 10000L);
/* 23 */     sql.append("select a.aaa105 eab009, sum(b.aae022) aae022, sum(b.aae024) aae024, sum(b.aae026) aae026, sum(b.aae028) aae028 from aa10 a, ac46 b where aae078<>'1'and a.aaa100='EAZ076' and a.aaa102=b.eaz076 and b.aae001=");
/*    */     
/* 25 */     sql.append(aae001);
/* 26 */     if (eab009 != null && !eab009.equals("")) {
/* 27 */       sql.append(" and a.aaa105=" + eab009);
/*    */     }
/* 29 */     sql.append(" group by a.aaa105");
/* 30 */     HBSession session = HBUtil.getHBSession();
/* 31 */     CommonQueryBS query = new CommonQueryBS();
/* 32 */     query.setConnection(session.connection());
/* 33 */     query.setQuerySQL(sql.toString());
/* 34 */     Vector<?> vector = query.query();
/* 35 */     Iterator<?> iterator = vector.iterator();
/* 36 */     List<RuralMedFundDTO> list = new ArrayList<RuralMedFundDTO>();
/* 37 */     if (iterator.hasNext()) {
/* 38 */       while (iterator.hasNext()) {
/* 39 */         HashMap tmp = (HashMap)iterator.next();
/* 40 */         RuralMedFundDTO dto = new RuralMedFundDTO();
/* 41 */         if (tmp.get("eab009") != null) {
/* 42 */           dto.setEab009(tmp.get("eab009").toString());
/*    */         }
/* 44 */         if (tmp.get("aae022") != null) {
/* 45 */           dto.setAae022(Double.valueOf(tmp.get("aae022").toString()));
/*    */         }
/* 47 */         if (tmp.get("aae024") != null) {
/* 48 */           dto.setAae024(Double.valueOf(tmp.get("aae024").toString()));
/*    */         }
/* 50 */         if (tmp.get("aae026") != null) {
/* 51 */           dto.setAae026(Double.valueOf(tmp.get("aae026").toString()));
/*    */         }
/* 53 */         if (tmp.get("aae028") != null) {
/* 54 */           dto.setAae028(Double.valueOf(tmp.get("aae028").toString()));
/*    */         }
/*    */         
/* 57 */         list.add(dto);
/*    */       } 
/*    */     }
/* 60 */     return list;
/*    */   }
/*    */   
/*    */   public void save(String eab009, Long aae001, Date aae079) throws AppException {
/* 64 */     Date date = new Date(aae079.getTime());
/* 65 */     HBSession sess = HBUtil.getHBSession();
/*    */     try {
/* 67 */       CallableStatement proc = sess.connection().prepareCall(
/* 68 */           "{call SBP_DENIZENMEDICAREMGMT.p_RuralMedTownFund(?,?,?,?,?)}");
/* 69 */       proc.setString(1, eab009);
/* 70 */       proc.setLong(2, aae001.longValue());
/* 71 */       proc.setDate(3, date);
/* 72 */       proc.registerOutParameter(4, 4);
/* 73 */       proc.registerOutParameter(5, 12);
/* 74 */       proc.execute();
/* 75 */       int return_ret = proc.getInt(4);
/* 76 */       String return_msg = proc.getString(5);
/* 77 */       proc.close();
/* 78 */       if (return_ret == -1) {
/* 79 */         throw new AppException(return_msg);
/*    */       }
/* 81 */     } catch (Exception e) {
/* 82 */       throw new AppException("璋冪敤瀛樺偍杩囩▼寮傚父", e);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\ruralmedmgmt\bs\RuralMedTownFundBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
