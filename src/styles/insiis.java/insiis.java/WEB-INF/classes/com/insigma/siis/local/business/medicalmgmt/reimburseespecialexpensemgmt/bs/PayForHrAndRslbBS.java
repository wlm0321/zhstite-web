/*     */ package WEB.com.insigma.siis.local.business.medicalmgmt.reimburseespecialexpensemgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseespecialexpensemgmt.bs.PayForEspeialServantDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseespecialexpensemgmt.bs.PayForSlbCalDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseespecialexpensemgmt.entity.Kci9;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.entity.Kcib;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.sql.CallableStatement;
/*     */ import java.sql.Connection;
/*     */ import java.sql.SQLException;
/*     */ import java.util.List;
/*     */ import net.sf.json.JSONArray;
/*     */ import net.sf.json.JSONObject;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class PayForHrAndRslbBS
/*     */   extends BSSupport
/*     */ {
/*     */   public List<?> query(PayForSlbCalDTO dto) throws AppException {
/*  58 */     StringBuffer sb = new StringBuffer();
/*  59 */     HBSession sess = HBUtil.getHBSession();
/*  60 */     Connection conn = HBUtil.getHBSession().connection();
/*     */ 
/*     */     
/*     */     try {
/*  64 */       CallableStatement proc = conn.prepareCall("{ call SIM_MEDICARE.P_PayForSlbCal(?,?,?,?,?,?,?) }");
/*  65 */       proc.setDouble(1, dto.getAae001().longValue());
/*     */       
/*  67 */       if (dto.getAac001() == null || dto.getAac001().equals("")) {
/*  68 */         proc.setString(2, "2");
/*  69 */         dto.setEke103("2");
/*     */         
/*  71 */         proc.setString(3, dto.getAaz001());
/*  72 */         proc.setDouble(4, (new Double(0.0D)).doubleValue());
/*     */       } else {
/*  74 */         proc.setString(2, "3");
/*  75 */         dto.setEke103("3");
/*  76 */         proc.setString(3, "0");
/*  77 */         proc.setDouble(4, dto.getAac001().longValue());
/*     */       } 
/*     */       
/*  80 */       Double a = new Double(0.0D);
/*     */ 
/*     */       
/*  83 */       proc.setString(5, SysUtil.getCacheCurrentUser().getUser().getUsername());
/*  84 */       proc.registerOutParameter(6, 4);
/*  85 */       proc.registerOutParameter(7, 12);
/*  86 */       proc.execute();
/*  87 */       Integer retcode = Integer.valueOf(proc.getInt(6));
/*  88 */       if (retcode.intValue() < 0) {
/*  89 */         throw new AppException(proc.getString(7));
/*     */       }
/*  91 */     } catch (SQLException e) {
/*  92 */       e.printStackTrace();
/*     */     } 
/*  94 */     sb.append("select a.aaz001, c.eac001,  c.aac003 , a.elc007 , d.aab004 ,c.aac001 from Kci9 a ,Kcib b,Ac01 c ,Ae10 d where d.aaz001=a.aaz001 and a.aae016 is null and  a.eke103='" + dto.getEke103() + "' and  c.aac001=b.aac001 and a.ekz009=b.ekz009 and a.aae001=" + dto.getAae001());
/*  95 */     if (dto.getAac001() != null && !dto.getAac001().equals("")) {
/*  96 */       sb.append(" and b.aac001=" + dto.getAac001());
/*     */     }
/*  98 */     if (dto.getAac001() != null && !dto.getAaz001().equals("")) {
/*  99 */       sb.append(" and a.aaz001=" + dto.getAaz001());
/*     */     }
/*     */     
/* 102 */     List<?> list = sess.createQuery(sb.toString()).list();
/* 103 */     if (list.isEmpty()) {
/* 104 */       throw new AppException("鏃犵浼戠粨浣欐彁鐜颁俊鎭紒");
/*     */     }
/*     */ 
/*     */     
/* 108 */     return list;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void save(PayForSlbCalDTO dto) throws AppException {
/* 114 */     HBSession sess = HBUtil.getHBSession();
/* 115 */     StringBuffer hql = new StringBuffer();
/* 116 */     JSONArray jList = JSONArray.fromObject(dto.getGrid1Data());
/*     */     
/* 118 */     for (int i = 0; i < jList.size(); i++) {
/* 119 */       JSONObject jObj = jList.getJSONObject(i);
/* 120 */       if (jObj.getBoolean("check")) {
/* 121 */         List<Kcib> kcibList = sess.createQuery("from Kcib where aac001=:aac001").setLong("aac001", jObj.getLong("aac001")).list();
/* 122 */         Kcib kcib = kcibList.get(0);
/* 123 */         kcib.setElc007(new Double(dto.getHjje()));
/* 124 */         List<Kci9> kci9List = sess.createQuery("from Kci9 where ekz009=:ekz009").setLong("ekz009", kcib.getEkz009().longValue()).list();
/* 125 */         Kci9 kci9 = kci9List.get(0);
/* 126 */         kci9.setAaz002(dto.getAaz002());
/* 127 */         kci9.setAae016("0");
/* 128 */         kci9.setAae133(dto.getAae133());
/* 129 */         kci9.setAae136(dto.getAae136());
/* 130 */         kci9.setElc007(new Double(dto.getHjje()));
/* 131 */         sess.update(kcib);
/* 132 */         sess.update(kci9);
/* 133 */         sess.flush();
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<?> queryItem(PayForEspeialServantDTO pfesdto) {
/* 143 */     StringBuffer sql = new StringBuffer();
/* 144 */     sql.append("from Kc24 a where 1=1 and a.aac001 = " + pfesdto.getAac001());
/* 145 */     sql.append(" and a.eke054 = " + pfesdto.getEke054());
/* 146 */     HBSession sess = HBUtil.getHBSession();
/* 147 */     Query query = sess.createQuery(sql.toString());
/* 148 */     List<?> queryList = query.list();
/* 149 */     return queryList;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\reimburseespecialexpensemgmt\bs\PayForHrAndRslbBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
