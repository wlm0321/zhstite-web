/*     */ package WEB.com.insigma.siis.local.business.medicalmgmt.medicalexpensesallocatemgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalexpensesallocatemgmt.bs.EspecialDiseaseCalcDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalexpensesallocatemgmt.entity.Kfz3;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalexpensesallocatemgmt.entity.Kfz4;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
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
/*     */ public class EspecialDiseaseCalcBS
/*     */ {
/*     */   public List<?> getEspecialDisease(EspecialDiseaseCalcDTO edcdto) {
/*  27 */     StringBuffer sql = new StringBuffer();
/*  28 */     Long ake010bg = Long.valueOf(Long.parseLong(edcdto.getAke010bg().replace("-", "")));
/*  29 */     Long ake010ed = Long.valueOf(Long.parseLong(edcdto.getAke010ed().replace("-", "")));
/*  30 */     sql.append("select b.aaz107,c.aae044,a.eaz006,b.eke043,count(1) from Kcz1 a, Kc24 b,Kb01 c  where a.aaz216 = b.aaz216 and a.eaz002='1' and b.aaz107 = c.aaz107 and a.eaz006 <> '1' and a.ekz025 <> '2'");
/*  31 */     sql.append(" and b.ake010 >= " + ake010bg);
/*  32 */     sql.append(" and b.ake010 <= " + ake010ed);
/*  33 */     sql.append(" and b.aaz107 =" + edcdto.getAaz107());
/*  34 */     sql.append(" group by a.eaz006,c.aae044,b.aaz107,b.eke043");
/*  35 */     HBSession sess = HBUtil.getHBSession();
/*  36 */     SQLQuery sQLQuery = sess.createSQLQuery(sql.toString());
/*  37 */     List<?> return_List = sQLQuery.list();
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
/*  48 */     return return_List;
/*     */   }
/*     */ 
/*     */   
/*     */   public void save(EspecialDiseaseCalcDTO edcdto) throws NumberFormatException, AppException, SQLException {
/*  53 */     HBSession sess = HBUtil.getHBSession();
/*  54 */     StringBuffer sql = new StringBuffer();
/*  55 */     Long ake010bg = Long.valueOf(Long.parseLong(edcdto.getAke010bg().replace("-", "")));
/*  56 */     Long ake010ed = Long.valueOf(Long.parseLong(edcdto.getAke010ed().replace("-", "")));
/*  57 */     sql.append("from Kfz3 a where 1=1 and a.aka018='0'");
/*  58 */     sql.append(" and a.aae030 = " + ake010bg);
/*  59 */     sql.append(" and a.aae031 = " + ake010ed);
/*  60 */     sql.append(" and a.aaz107 =" + edcdto.getAaz107());
/*  61 */     Query query = sess.createQuery(sql.toString());
/*  62 */     if (query.list().size() > 0) {
/*  63 */       Kfz3 kfz31 = query.list().get(0);
/*  64 */       kfz31.setAka018("-1");
/*  65 */       sess.update(kfz31);
/*     */     } 
/*  67 */     Long eaz024 = Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ272")));
/*  68 */     Kfz3 kfz3 = new Kfz3();
/*  69 */     kfz3.setAaz002(edcdto.getAaz002());
/*  70 */     kfz3.setAaz308(edcdto.getAaz308());
/*  71 */     kfz3.setEaz024(eaz024);
/*  72 */     kfz3.setAaz107(edcdto.getAaz107());
/*  73 */     kfz3.setAkb020(edcdto.getAaz107().toString());
/*  74 */     kfz3.setAae140("20");
/*  75 */     kfz3.setAka028("4");
/*  76 */     kfz3.setAae030(ake010bg);
/*  77 */     kfz3.setAae031(ake010ed);
/*  78 */     kfz3.setAae209(Long.valueOf(Long.parseLong(edcdto.getAke010ed().replace("-", "").substring(0, 5))));
/*  79 */     kfz3.setAke056(Long.valueOf(Long.parseLong("0")));
/*  80 */     kfz3.setAkb094(edcdto.getAkb094());
/*  81 */     kfz3.setAka018("0");
/*  82 */     kfz3.setAae011(SysUtil.getCacheCurrentUser().getUser().getOperatorname());
/*  83 */     kfz3.setAae036(HBUtil.getSysdate());
/*  84 */     kfz3.setAae016("0");
/*  85 */     sess.save(kfz3);
/*     */     
/*  87 */     JSONArray jList = JSONArray.fromObject(edcdto.getGrid1Data());
/*  88 */     for (int i = 0; i < jList.size(); i++) {
/*  89 */       JSONObject jObj = jList.getJSONObject(i);
/*  90 */       Kfz4 kfz4 = new Kfz4();
/*  91 */       kfz4.setEaz024(eaz024);
/*  92 */       kfz4.setEkz042(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ272"))));
/*  93 */       kfz4.setEkb009(Double.valueOf(jObj.getDouble("eke043")));
/*  94 */       kfz4.setEaz014(Long.valueOf(jObj.getLong("eaz014")));
/*  95 */       kfz4.setEkb022(Double.valueOf(jObj.getDouble("ekb022")));
/*  96 */       kfz4.setAke030(Double.valueOf(jObj.getDouble("ake030")));
/*  97 */       kfz4.setAkb094(Double.valueOf(jObj.getDouble("akb094")));
/*  98 */       kfz4.setEaz006(jObj.getString("eaz006"));
/*  99 */       sess.save(kfz4);
/*     */     } 
/*     */     
/* 102 */     CallableStatement proc = sess.connection().prepareCall("{ call Sim_Medicare.p_EspecialDiseaseCalc(?,?,?,?,?,?) }");
/* 103 */     proc.setLong(1, ake010bg.longValue());
/* 104 */     proc.setLong(2, ake010ed.longValue());
/* 105 */     proc.setLong(3, edcdto.getAaz107().longValue());
/* 106 */     proc.setString(4, "1");
/* 107 */     proc.registerOutParameter(5, 4);
/* 108 */     proc.registerOutParameter(6, 12);
/* 109 */     proc.execute();
/* 110 */     if (proc.getInt(5) == -1) {
/* 111 */       throw new AppException(proc.getString(6));
/*     */     }
/* 113 */     if (proc != null)
/* 114 */       proc.close(); 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\medicalexpensesallocatemgmt\bs\EspecialDiseaseCalcBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
