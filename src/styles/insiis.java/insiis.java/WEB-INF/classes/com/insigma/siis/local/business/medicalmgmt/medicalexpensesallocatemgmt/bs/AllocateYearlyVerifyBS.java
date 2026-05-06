/*     */ package WEB.com.insigma.siis.local.business.medicalmgmt.medicalexpensesallocatemgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.FinancePayDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.FinancePayItemDTO;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.business.common.entity.Ae02;
/*     */ import com.insigma.siis.local.business.finance.bs.FinanceInterface;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalexpensesallocatemgmt.bs.AllocateYearFinanceDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalexpensesallocatemgmt.bs.ReimburseEspeciallyDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalexpensesallocatemgmt.entity.Kf27;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalexpensesallocatemgmt.entity.Kf30;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalexpensesallocatemgmt.entity.Kf33;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalorganizationmgmt.entity.Kb01;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Vector;
/*     */ import net.sf.json.JSONArray;
/*     */ import net.sf.json.JSONObject;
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
/*     */ public class AllocateYearlyVerifyBS
/*     */   extends BSSupport
/*     */ {
/*     */   public List<?> query(ReimburseEspeciallyDTO redto) throws AppException {
/*  42 */     String sql = "";
/*  43 */     String sql1 = "";
/*  44 */     if (redto.getAaz107() != null) {
/*  45 */       sql1 = String.valueOf(sql1) + " and a.aaz107=" + redto.getAaz107();
/*     */     }
/*  47 */     if (redto.getAka018() != null && !redto.getAka018().equals("")) {
/*  48 */       sql1 = String.valueOf(sql1) + " and a.aka018=" + redto.getAka018();
/*     */     }
/*  50 */     if (redto.getEkf004() != null && !redto.getEkf004().equals("")) {
/*  51 */       sql1 = String.valueOf(sql1) + " and ekf004=" + redto.getEkf004();
/*     */     }
/*  53 */     Long aae030 = DateUtil.strDateToNum(redto.getAae030().substring(0, 7));
/*  54 */     Long aae031 = DateUtil.strDateToNum(redto.getAae031().substring(0, 7));
/*  55 */     sql = " select b.aaz107,b.akb020,b.aae044 ,a.akb094,a.akc264,a.ekb011,a.aae041,a.aae042, a.aka028 ,a.aka018 ,ekz002 from kf27 a,kb01 b  where a.aae140='20' and aka028='0' and a.aaz107=b.aaz107 and  ((a.aae041<=" + 
/*     */ 
/*     */       
/*  58 */       aae030 + " and a.aae042>" + aae030 + ") or " + 
/*  59 */       "  (a.aae041<=" + aae031 + " and a.aae042>=" + aae031 + ") or " + 
/*  60 */       "  (a.aae041>" + aae030 + " and a.aae042<" + aae031 + "))" + 
/*  61 */       " and  b.akb022 = '1' " + sql1;
/*  62 */     HBSession sess = HBUtil.getHBSession();
/*  63 */     SQLQuery sQLQuery = sess.createSQLQuery(String.valueOf(sql) + " order by b.aae013 ");
/*  64 */     List<?> queryList = sQLQuery.list();
/*  65 */     return queryList;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void save(ReimburseEspeciallyDTO redto) throws Exception {
/*  74 */     StringBuffer sql = new StringBuffer();
/*  75 */     HBSession sess = HBUtil.getHBSession();
/*  76 */     sql.append(" from Kf27 a where a.ekz002 = " + redto.getEkz002());
/*  77 */     Kf27 kf27 = (Kf27)sess.createQuery(sql.toString()).uniqueResult();
/*  78 */     kf27.setAka018("3");
/*  79 */     kf27.setAae016("1");
/*  80 */     kf27.setAae014(SysUtil.getCacheCurrentUser().getUser().getUsername());
/*  81 */     kf27.setAae015(HBUtil.getSysdate());
/*  82 */     Kf33 kf33 = new Kf33();
/*  83 */     if (kf27.getEkb012() == null) {
/*  84 */       redto.setEkb012(new Double(0.0D));
/*     */     } else {
/*  86 */       redto.setEkb012(kf27.getEkb012());
/*     */     } 
/*  88 */     CopyIgnoreProperty.copy(kf27, kf33);
/*  89 */     kf33.setAkc264(redto.getAkc264());
/*  90 */     kf33.setEkb011(redto.getEkb011());
/*     */     
/*  92 */     kf27.setAkc264(redto.getAkc264());
/*  93 */     kf27.setEkb011(redto.getEkb011());
/*  94 */     sess.save(kf27);
/*  95 */     Ae02 ae02 = (Ae02)sess.load(Ae02.class, kf27.getAaz002());
/*  96 */     FinancePayDTO fp = new FinancePayDTO();
/*  97 */     fp.setAaa121(ae02.getAaa121());
/*  98 */     fp.setAaz002(ae02.getAaz002());
/*  99 */     fp.setAae002(ae02.getAae002());
/* 100 */     fp.setAae145("11");
/* 101 */     fp.setAae003(kf33.getAke056());
/* 102 */     fp.setAae011(kf33.getAae011());
/*     */     
/* 104 */     FinancePayItemDTO fpidto = new FinancePayItemDTO();
/* 105 */     fpidto.setEad018(Double.valueOf(redto.getEkb011().doubleValue() - redto.getEkb012().doubleValue()));
/* 106 */     fp.setEad031(Double.valueOf(redto.getEkb011().doubleValue() - redto.getEkb012().doubleValue()));
/* 107 */     String s = "select aaa157 from Ka25 where eka014='99' and eke107='" + kf33.getAaz107() + "' ";
/* 108 */     String aaa157 = sess.createSQLQuery(s).uniqueResult().toString();
/* 109 */     fpidto.setAaa157(aaa157);
/*     */     
/* 111 */     AllocateYearFinanceDTO ayf = new AllocateYearFinanceDTO();
/* 112 */     s = "from Kb01 where aaz107=" + kf33.getAaz107();
/* 113 */     List<Kb01> kb01List = sess.createQuery(s).list();
/* 114 */     if (kb01List.size() == 0);
/*     */ 
/*     */     
/* 117 */     Kb01 kb01 = kb01List.get(0);
/* 118 */     fp.setAae008(kb01.getAae008());
/* 119 */     fp.setAae009(kb01.getAae009());
/* 120 */     fp.setAae010(kb01.getAae010());
/* 121 */     ayf.setAaz107(kb01.getAaz107());
/* 122 */     ayf.setAkb020(kb01.getAkb020());
/* 123 */     ayf.setAae044(kb01.getAae044());
/*     */     
/* 125 */     StringBuffer sb = new StringBuffer();
/* 126 */     JSONObject jsonin = JSONObject.fromObject(fp);
/* 127 */     sb.append(jsonin.toString());
/* 128 */     sb.append(";");
/* 129 */     JSONArray jsonarr = JSONArray.fromObject(fpidto);
/* 130 */     sb.append(jsonarr.toString());
/* 131 */     sb.append(";");
/* 132 */     jsonin = JSONObject.fromObject(ayf);
/* 133 */     sb.append(jsonin.toString());
/* 134 */     String jsonout = (new FinanceInterface()).financeinterface(sb.toString());
/* 135 */     JSONObject jsonobj = JSONObject.fromObject(jsonout);
/* 136 */     if (jsonobj.getInt("ri_ret") != 0) {
/* 137 */       throw new AppException("璋冪敤璐㈠姟鎺ュ彛澶辫触锛? + jsonobj.getString("rv_msg"));
/*     */     }
/* 139 */     kf33.setEad001(Long.valueOf(jsonobj.getLong("ead001")));
/*     */     
/* 141 */     sess.save(kf33);
/*     */     
/* 143 */     Long aae030 = kf27.getAae041();
/* 144 */     Long aae031 = kf27.getAae042();
/*     */     
/* 146 */     StringBuffer sql3 = new StringBuffer();
/* 147 */     sql3.append(" update kf30 a set AAE117='1' ");
/* 148 */     sql3.append(" where EKZ002='" + kf33.getEkz002() + "' and aka018 ='3' and aaz107=" + redto.getAaz107() + 
/* 149 */         " and SUBSTR(To_Char(aae030),1,6)>='" + aae030 + "' and SUBSTR(To_Char(aae030),1,6)<='" + aae031 + "'");
/* 150 */     HBUtil.executeUpdate(sql3.toString());
/*     */   }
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
/*     */   public void unsave(ReimburseEspeciallyDTO redto) throws AppException {
/* 255 */     HBSession sess = HBUtil.getHBSession();
/* 256 */     StringBuffer sql = new StringBuffer();
/* 257 */     sql.append(" from Kf27 a where a.ekz002 = " + redto.getEkz002());
/* 258 */     Kf27 kf27 = (Kf27)sess.createQuery(sql.toString()).uniqueResult();
/* 259 */     kf27.setAka018("0");
/* 260 */     kf27.setAae016("2");
/* 261 */     sess.update(kf27);
/*     */     
/* 263 */     CommonQueryBS query = new CommonQueryBS();
/* 264 */     query.setConnection(sess.connection());
/* 265 */     String sqlkf30 = "select a.* from kf30 a where a.ekz002='" + redto.getEkz002() + "'";
/* 266 */     query.setQuerySQL(sqlkf30);
/* 267 */     Vector<?> vector = query.query();
/* 268 */     Iterator<?> iterator = vector.iterator();
/* 269 */     while (iterator.hasNext()) {
/* 270 */       HashMap map = (HashMap)iterator.next();
/* 271 */       Kf30 kf30 = new Kf30();
/* 272 */       CopyIgnoreProperty.copyHashMap(map, kf30);
/* 273 */       kf30.setEkz002(Long.valueOf(0L));
/* 274 */       sess.update(kf30);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public List<?> allocateYearlyList(ReimburseEspeciallyDTO redto) throws AppException {
/* 280 */     HBSession sess = HBUtil.getHBSession();
/* 281 */     Long aae030 = DateUtil.strDateToNum(redto.getAae030());
/* 282 */     Long aae031 = DateUtil.strDateToNum(redto.getAae031());
/* 283 */     String sql = "  from Kf30 where eke108='20' and (SUBSTR(To_Char(aae030),1,6)>='" + aae030 + "' and SUBSTR(To_Char(aae030),1,6)<='" + aae031 + "'   or aae031 is null ) and aka018 = '2' and aaz107=" + redto.getAaz107() + " ";
/* 284 */     List<Kf30> list = sess.createQuery(sql).list();
/* 285 */     if (list.size() == 0);
/*     */ 
/*     */ 
/*     */     
/* 289 */     return list;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\medicalexpensesallocatemgmt\bs\AllocateYearlyVerifyBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
