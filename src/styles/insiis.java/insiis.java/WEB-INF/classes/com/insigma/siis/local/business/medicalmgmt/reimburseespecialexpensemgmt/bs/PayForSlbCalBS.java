/*    */ package WEB.com.insigma.siis.local.business.medicalmgmt.reimburseespecialexpensemgmt.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.medicalmgmt.reimburseespecialexpensemgmt.bs.PayForSlbCalDTO;
/*    */ import com.insigma.siis.local.business.medicalmgmt.reimburseespecialexpensemgmt.entity.Kci9;
/*    */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.entity.Kcib;
/*    */ import com.lbs.leaf.cp.util.SysUtil;
/*    */ import java.sql.CallableStatement;
/*    */ import java.sql.Connection;
/*    */ import java.sql.SQLException;
/*    */ import java.util.List;
/*    */ import net.sf.json.JSONArray;
/*    */ import net.sf.json.JSONObject;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class PayForSlbCalBS
/*    */   extends BSSupport
/*    */ {
/*    */   public List<?> query(PayForSlbCalDTO dto) throws AppException {
/* 27 */     StringBuffer sb = new StringBuffer();
/* 28 */     HBSession sess = HBUtil.getHBSession();
/* 29 */     Connection conn = HBUtil.getHBSession().connection();
/*    */ 
/*    */     
/*    */     try {
/* 33 */       CallableStatement proc = conn.prepareCall("{ call SIM_MEDICARE.P_PayForSlbCal(?,?,?,?,?,?,?) }");
/* 34 */       proc.setDouble(1, dto.getAae001().longValue());
/* 35 */       proc.setString(2, "1");
/* 36 */       Double a = new Double(0.0D);
/* 37 */       proc.setDouble(3, a.doubleValue());
/* 38 */       proc.setDouble(4, a.doubleValue());
/* 39 */       proc.setString(5, SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 40 */       proc.registerOutParameter(6, 4);
/* 41 */       proc.registerOutParameter(7, 12);
/*    */       
/* 43 */       proc.execute();
/* 44 */       Integer retcode = Integer.valueOf(proc.getInt(6));
/*    */       
/* 46 */       retcode.intValue();
/*    */     
/*    */     }
/* 49 */     catch (SQLException e) {
/* 50 */       e.printStackTrace();
/*    */     } 
/*    */ 
/*    */     
/* 54 */     sb.append("select a.aaz001, c.eac001,  c.aac003 , a.elc007 , d.aab004 ,c.aac001,x.aae044 ,x.aab004 aab0041  from Kci9 a ,Kcib b,Ac01 c ,Ae10 d,ke10_lx x where x.aac001=c.aac001 and  d.aaz001=a.aaz001 and a.aae016 is null   and  c.aac001=b.aac001 and a.ekz009=b.ekz009  and a.aae001=" + dto.getAae001());
/* 55 */     if (dto.getEke103() != null && !dto.getEke103().equals("")) {
/* 56 */       sb.append(" and eke103=" + dto.getEke103());
/*    */     }
/*    */     
/* 59 */     List<?> list = sess.createSQLQuery(sb.toString()).list();
/* 60 */     if (list.isEmpty()) {
/* 61 */       throw new AppException("鏃犵浼戠粨浣欐彁鐜颁俊鎭紒");
/*    */     }
/*    */ 
/*    */     
/* 65 */     return list;
/*    */   }
/*    */   public void save(PayForSlbCalDTO dto) throws AppException {
/* 68 */     HBSession sess = HBUtil.getHBSession();
/* 69 */     StringBuffer hql = new StringBuffer();
/* 70 */     JSONArray jList = JSONArray.fromObject(dto.getGrid1Data());
/*    */     
/* 72 */     for (int i = 0; i < jList.size(); i++) {
/* 73 */       JSONObject jObj = jList.getJSONObject(i);
/* 74 */       if (jObj.getBoolean("check")) {
/* 75 */         List<Kcib> kcibList = sess.createQuery("from Kcib where aac001=:aac001").setLong("aac001", jObj.getLong("aac001")).list();
/* 76 */         Kcib kcib = kcibList.get(0);
/* 77 */         List<Kci9> kci9List = sess.createQuery("from Kci9 where ekz009=:ekz009").setLong("ekz009", kcib.getEkz009().longValue()).list();
/* 78 */         Kci9 kci9 = kci9List.get(0);
/* 79 */         kci9.setAaz002(dto.getAaz002());
/* 80 */         kci9.setAae016("0");
/*    */         
/* 82 */         sess.update(kci9);
/* 83 */         sess.flush();
/*    */       } 
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\reimburseespecialexpensemgmt\bs\PayForSlbCalBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
