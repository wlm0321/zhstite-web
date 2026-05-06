/*    */ package WEB.com.insigma.siis.local.business.ruralmedmgmt.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*    */ import com.insigma.siis.local.business.ruralmedmgmt.bs.RuralMedFundDTO;
/*    */ import com.insigma.siis.local.business.ruralmedmgmt.entity.Ac46;
/*    */ import com.insigma.siis.local.util.DateUtil;
/*    */ import java.util.ArrayList;
/*    */ import java.util.Date;
/*    */ import java.util.HashMap;
/*    */ import java.util.Iterator;
/*    */ import java.util.List;
/*    */ import java.util.Vector;
/*    */ 
/*    */ public class RuralMedPerFundBS extends BSSupport {
/*    */   public List<RuralMedFundDTO> getRuralMedPerFund(Long aac001) throws AppException {
/* 20 */     StringBuffer sql = new StringBuffer();
/* 21 */     Long aae001 = Long.valueOf(DateUtil.sysDateToNum().longValue() / 10000L);
/* 22 */     sql.append("select eac087, eaz076, eaz077, aae001, aae022, aae024, aae026, aae028,Case When a.aac001<> 0 Or a.aac001 is Not Null Then (Select b.aac003 from ac01 b Where b.aac001 = a.aac001) Else '' End As aac003, Case When eaz076 is Not Null Then (Select c.aaa105 from aa10 c Where c.aaa100='EAZ076' and c.aaa102 = eaz076) Else '' End As eab009  from Ac46 a where a.aae001=");
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 28 */     sql.append(aae001);
/* 29 */     if (aac001 != null && aac001.longValue() != 0L) {
/* 30 */       sql.append(" and a.aac001=" + aac001);
/*    */     }
/* 32 */     sql.append(" and a.aae078<>'1'");
/*    */     
/* 34 */     HBSession session = HBUtil.getHBSession();
/* 35 */     CommonQueryBS query = new CommonQueryBS();
/* 36 */     query.setConnection(session.connection());
/* 37 */     query.setQuerySQL(sql.toString());
/* 38 */     Vector<?> vector = query.query();
/* 39 */     Iterator<?> iterator = vector.iterator();
/* 40 */     List<RuralMedFundDTO> list = new ArrayList<RuralMedFundDTO>();
/* 41 */     if (iterator.hasNext()) {
/* 42 */       while (iterator.hasNext()) {
/* 43 */         HashMap tmp = (HashMap)iterator.next();
/* 44 */         RuralMedFundDTO dto = new RuralMedFundDTO();
/* 45 */         if (tmp.get("eac087") != null) {
/* 46 */           dto.setEac087(Long.valueOf(tmp.get("eac087").toString()));
/*    */         }
/* 48 */         if (tmp.get("aae022") != null) {
/* 49 */           dto.setAae022(Double.valueOf(tmp.get("aae022").toString()));
/*    */         }
/* 51 */         if (tmp.get("aae024") != null) {
/* 52 */           dto.setAae024(Double.valueOf(tmp.get("aae024").toString()));
/*    */         }
/* 54 */         if (tmp.get("aae026") != null) {
/* 55 */           dto.setAae026(Double.valueOf(tmp.get("aae026").toString()));
/*    */         }
/* 57 */         if (tmp.get("aae028") != null) {
/* 58 */           dto.setAae028(Double.valueOf(tmp.get("aae028").toString()));
/*    */         }
/* 60 */         if (tmp.get("aac003") != null) {
/* 61 */           dto.setAac003(tmp.get("aac003").toString());
/*    */         }
/* 63 */         if (tmp.get("eaz076") != null) {
/* 64 */           dto.setEaz076(tmp.get("eaz076").toString());
/*    */         }
/* 66 */         if (tmp.get("eaz077") != null) {
/* 67 */           dto.setEaz077(tmp.get("eaz077").toString());
/*    */         }
/* 69 */         if (tmp.get("eab009") != null) {
/* 70 */           dto.setEab009(tmp.get("eab009").toString());
/*    */         }
/* 72 */         if (tmp.get("aae001") != null) {
/* 73 */           dto.setAae001(Long.valueOf(tmp.get("aae001").toString()));
/*    */         }
/* 75 */         list.add(dto);
/*    */       } 
/*    */     }
/* 78 */     return list;
/*    */   }
/*    */   
/*    */   public void save(Long eac087, Date aae079) throws AppException {
/* 82 */     HBSession sess = HBUtil.getHBSession();
/* 83 */     Ac46 ac46 = (Ac46)sess.load(Ac46.class, eac087);
/* 84 */     ac46.setAae078("1");
/* 85 */     ac46.setAae079(aae079);
/* 86 */     sess.update(ac46);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\ruralmedmgmt\bs\RuralMedPerFundBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
