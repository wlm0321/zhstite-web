/*     */ package WEB.com.insigma.siis.local.module.maternitymgmt.benefitsubsidymonthlyverify;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.maternity.entity.Kc25Sy;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalexpensesallocatemgmt.bs.AllocateMonthlyDTO;
/*     */ import com.insigma.siis.local.module.maternitymgmt.benefitsubsidymonthlyverify.BenefitMonthlyVerifyForm;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import java.sql.CallableStatement;
/*     */ import java.sql.SQLException;
/*     */ import java.util.List;
/*     */ import net.sf.json.JSONArray;
/*     */ import net.sf.json.JSONObject;
/*     */ import org.hibernate.Query;
/*     */ import org.hibernate.SQLQuery;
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
/*     */ public class BenefitMonthlyVerifyVS
/*     */   extends VSSupport
/*     */ {
/*     */   public List<?> query(AllocateMonthlyDTO amdto) throws AppException {
/*  44 */     StringBuffer sql = new StringBuffer();
/*  45 */     sql.append("from Kf20 a,Kb01 b where a.aaz107 = b.aaz107 and a.aka018='2' and a.aae016='0' and a.eae020='40' ");
/*     */     
/*  47 */     if (amdto.getAae030() != null && !amdto.getAae030().equals("")) {
/*  48 */       sql.append(" and a.ake056 >= " + DateUtil.strDateToNum(amdto.getAae030()));
/*     */     }
/*  50 */     if (amdto.getAae031() != null && !amdto.getAae031().equals("")) {
/*  51 */       sql.append(" and a.ake056 <= " + DateUtil.strDateToNum(amdto.getAae031()));
/*     */     }
/*  53 */     if ("3".equals(amdto.getAka018())) {
/*  54 */       sql.append(" and a.eaz002 = '0'");
/*     */     }
/*  56 */     if ("4".equals(amdto.getAka018())) {
/*  57 */       sql.append(" and a.eaz002 = '1'");
/*     */     }
/*  59 */     if (amdto.getAka028() != null && !amdto.getAka028().equals("")) {
/*  60 */       sql.append(" and a.aka028 = " + amdto.getAka028());
/*     */     }
/*  62 */     if (amdto.getAaz107() != null && !amdto.getAaz107().equals("")) {
/*  63 */       sql.append(" and a.aaz107 = " + amdto.getAaz107());
/*     */     }
/*  65 */     if (amdto.getEkf004() != null && !amdto.getEkf004().equals("")) {
/*  66 */       sql.append(" and b.ekf004= " + amdto.getEkf004() + " ");
/*     */     }
/*     */ 
/*     */     
/*  70 */     HBSession sess = HBUtil.getHBSession();
/*  71 */     Query query = sess.createQuery(sql.toString());
/*  72 */     List<?> queryList = query.list();
/*  73 */     if (queryList.size() == 0) {
/*  74 */       return queryList;
/*     */     }
/*     */     
/*  77 */     AllocateMonthlyDTO aaaa = new AllocateMonthlyDTO();
/*  78 */     CopyIgnoreProperty.copy(queryList.get(0), aaaa);
/*  79 */     return queryList;
/*     */   }
/*     */ 
/*     */   
/*     */   public List<?> query0(String hql) throws AppException {
/*  84 */     StringBuffer sql = new StringBuffer();
/*  85 */     sql.append(hql);
/*  86 */     HBSession sess = HBUtil.getHBSession();
/*  87 */     SQLQuery sQLQuery = sess.createSQLQuery(sql.toString());
/*  88 */     List<?> list = sQLQuery.list();
/*     */     
/*  90 */     return list;
/*     */   }
/*     */   
/*     */   public void save(BenefitMonthlyVerifyForm bdto) throws AppException, SQLException {
/*  94 */     JSONArray jList = JSONArray.fromObject(bdto.getGrid1Data());
/*  95 */     for (int i = 0; i < jList.size(); i++) {
/*  96 */       JSONObject jObj = jList.getJSONObject(i);
/*  97 */       boolean checked = jObj.getBoolean("check");
/*  98 */       if (checked) {
/*  99 */         Long aaz308 = Long.valueOf(jObj.getLong("aaz308"));
/*     */ 
/*     */         
/* 102 */         if (aaz308 != null && !aaz308.equals("")) {
/* 103 */           HBSession session = HBUtil.getHBSession();
/* 104 */           CallableStatement proc = session.connection().prepareCall("{ call sim_medicaresy.p_Subsidymonthlyverify(?,?,?,?) }");
/* 105 */           proc.setLong(1, aaz308.longValue());
/* 106 */           proc.registerOutParameter(2, 12);
/* 107 */           proc.registerOutParameter(3, 4);
/* 108 */           proc.registerOutParameter(4, 12);
/* 109 */           proc.execute();
/* 110 */           if (proc.getInt(3) < 0) {
/* 111 */             throw new AppException(proc.getString(4));
/*     */           }
/* 113 */           Long aac001 = Long.valueOf(proc.getLong(2));
/*     */           
/* 115 */           if (proc != null) {
/* 116 */             proc.close();
/*     */           }
/*     */ 
/*     */ 
/*     */           
/* 121 */           String hql = "from Kc25Sy where ekz025='2' and aac001='" + aac001 + "'";
/* 122 */           List<Kc25Sy> list = session.createQuery(hql).list();
/* 123 */           if (list.isEmpty()) {
/* 124 */             throw new AppException("鎵句笉鍒板搴斾汉鍛樼姸鎬佺殑鐢熻偛缁撶畻淇℃伅锛乲c25_Sy:ekz025=2-->3,aac001=" + aac001);
/*     */           }
/* 126 */           for (int j = 0; j < list.size(); j++) {
/* 127 */             Kc25Sy kc25sy = list.get(j);
/* 128 */             kc25sy.setEkz025("3");
/* 129 */             session.update(kc25sy);
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   public void save0(String aaz3081) throws AppException, SQLException {
/* 137 */     if (aaz3081 != null && aaz3081 != "") {
/* 138 */       Long aaz308 = Long.valueOf(Long.parseLong(aaz3081));
/*     */       
/* 140 */       HBSession session = HBUtil.getHBSession();
/* 141 */       CallableStatement proc = session.connection().prepareCall("{ call sim_medicaresy.p_Subsidymonthlyverify(?,?,?,?) }");
/* 142 */       proc.setLong(1, aaz308.longValue());
/* 143 */       proc.registerOutParameter(2, 12);
/* 144 */       proc.registerOutParameter(3, 4);
/* 145 */       proc.registerOutParameter(4, 12);
/* 146 */       proc.execute();
/* 147 */       if (proc.getInt(3) < 0) {
/* 148 */         throw new AppException(proc.getString(4));
/*     */       }
/* 150 */       Long aac001 = Long.valueOf(proc.getLong(2));
/* 151 */       if (proc != null) {
/* 152 */         proc.close();
/*     */       }
/* 154 */       String sql = "update kc25_Sy set ekz025='3' where ekz025='2' and aac001='" + aac001 + "'";
/* 155 */       HBUtil.executeUpdate(sql.toString());
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void save1(String aaz3081) throws AppException, SQLException {
/* 161 */     if (aaz3081 != null && aaz3081 != "") {
/* 162 */       Long aaz308 = Long.valueOf(Long.parseLong(aaz3081));
/* 163 */       String sql = "update kc25_Sy set ekz025='1' where ekz025='2' and aac001 IN (SELECT aac001 FROM Mc09 WHERE aaz308 = '" + 
/* 164 */         aaz308 + "')";
/* 165 */       HBUtil.executeUpdate(sql.toString());
/* 166 */       String sql1 = "DELETE FROM Mc09 WHERE aaz308 = '" + aaz308 + "'";
/* 167 */       HBUtil.executeUpdate(sql1.toString());
/*     */     } 
/*     */   }
/*     */   
/*     */   public void saveAc72() throws AppException, SQLException {}
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\maternitymgmt\benefitsubsidymonthlyverify\BenefitMonthlyVerifyVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
