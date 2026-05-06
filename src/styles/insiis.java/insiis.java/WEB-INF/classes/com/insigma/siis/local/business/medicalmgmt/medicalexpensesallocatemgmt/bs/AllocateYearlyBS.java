/*     */ package WEB.com.insigma.siis.local.business.medicalmgmt.medicalexpensesallocatemgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalexpensesallocatemgmt.bs.ReimburseEspeciallyDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalexpensesallocatemgmt.entity.Kf27;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalexpensesallocatemgmt.entity.Kf30;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.sql.CallableStatement;
/*     */ import java.sql.SQLException;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Vector;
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
/*     */ public class AllocateYearlyBS
/*     */   extends BSSupport
/*     */ {
/*     */   public List<?> query(ReimburseEspeciallyDTO redto) throws AppException {
/*  37 */     String sql = "";
/*  38 */     String sql1 = "";
/*  39 */     if (redto.getAaz107() != null) {
/*  40 */       sql1 = String.valueOf(sql1) + " and aaz107=" + redto.getAaz107();
/*     */     }
/*  42 */     if (redto.getEkf004() != null && !redto.getEkf004().equals("")) {
/*  43 */       sql1 = String.valueOf(sql1) + " and ekf004=" + redto.getEkf004();
/*     */     }
/*  45 */     Long aae030 = DateUtil.strDateToNum(redto.getAae030().substring(0, 7));
/*  46 */     Long aae031 = DateUtil.strDateToNum(redto.getAae031().substring(0, 7));
/*  47 */     sql = " select b.aaz107,b.akb020,b.aae044 ,a.akb094,a.akc264,a.ekb011,a.aae041,a.aae042,a.aka028,a.aka018,ekz002  from (select a.akb094,a.akc264,a.ekb011,a.aae041,a.aae042,a.aaz107,a.aka028,a.aka018,ekz002  from kf27 a where a.aka018 in('1','2') and a.aae140='20' and ((a.aae041<=" + 
/*     */ 
/*     */       
/*  50 */       aae030 + " and a.aae042>=" + aae030 + ") or " + 
/*  51 */       "(a.aae041<=" + aae031 + " and a.aae042>=" + aae031 + ") or " + 
/*  52 */       "(a.aae041>" + aae030 + " and a.aae042<" + aae031 + "))) a," + 
/*  53 */       "(select *銆€from kb01 where 1=1 " + sql1 + ") b " + 
/*  54 */       "where a.aaz107(+)=b.aaz107 and b.akb022='1'";
/*  55 */     HBSession sess = HBUtil.getHBSession();
/*  56 */     SQLQuery sQLQuery = sess.createSQLQuery(sql);
/*  57 */     List<?> queryList = sQLQuery.list();
/*  58 */     return queryList;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void save(ReimburseEspeciallyDTO redto1) throws AppException, SQLException {
/*  69 */     Long aae030 = DateUtil.strDateToNum(redto1.getAae030());
/*  70 */     Long aae031 = DateUtil.strDateToNum(redto1.getAae031());
/*  71 */     HBSession session = HBUtil.getHBSession();
/*  72 */     String sql = " select nvl(sum(AKB094-EKB011-(AKB069+EKB020)+EKB027-EKB028+EKB029),0) yzf,nvl(sum(AKB090),0) yl,nvl(sum(akc264),0) sjzf  from Kf30 where eke108='20' and ekz002='0' and aka018 ='3' and aaz107=" + 
/*  73 */       redto1.getAaz107() + 
/*  74 */       " and SUBSTR(To_Char(ake056),1,6)>='" + aae030 + "' and nvl(SUBSTR(To_Char(ake056),1,6),999999)<='" + aae031 + "' ";
/*  75 */     CommonQueryBS query = new CommonQueryBS();
/*  76 */     query.setConnection(session.connection());
/*  77 */     query.setQuerySQL(sql);
/*  78 */     Vector<?> vector = query.query();
/*  79 */     Iterator<?> iterator = vector.iterator();
/*  80 */     Double akb094 = Double.valueOf(0.0D);
/*  81 */     Double ekb011 = Double.valueOf(0.0D);
/*  82 */     Double akc264 = Double.valueOf(0.0D);
/*  83 */     if (iterator.hasNext()) {
/*  84 */       HashMap tmp = (HashMap)iterator.next();
/*  85 */       akb094 = Double.valueOf(tmp.get("yzf").toString());
/*  86 */       ekb011 = Double.valueOf(tmp.get("yl").toString());
/*  87 */       akc264 = Double.valueOf(tmp.get("sjzf").toString());
/*     */     } 
/*  89 */     Kf27 kf27 = new Kf27();
/*  90 */     CopyIgnoreProperty.copy(redto1, kf27);
/*  91 */     kf27.setAaa027("330400");
/*  92 */     kf27.setAaz107(redto1.getAaz107());
/*  93 */     kf27.setAkb020(redto1.getAkb020());
/*  94 */     kf27.setAka028("0");
/*  95 */     kf27.setAae140("20");
/*  96 */     kf27.setAae041(new Long(redto1.getAae030().substring(0, 6)));
/*  97 */     kf27.setAae042(new Long(redto1.getAae031().substring(0, 6)));
/*  98 */     kf27.setAke056(new Long(DateUtil.dateToString(HBUtil.getSysdate(), "yyyyMMdd")));
/*  99 */     kf27.setAkb094(akb094);
/* 100 */     kf27.setEkb011(ekb011);
/* 101 */     kf27.setAkc264(akc264);
/* 102 */     kf27.setAka018("1");
/* 103 */     kf27.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 104 */     kf27.setAae036(HBUtil.getSysdate());
/* 105 */     kf27.setAae016("0");
/* 106 */     kf27.setEkz002(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_EKZ002"))));
/* 107 */     if (akc264.doubleValue() > 0.0D) {
/* 108 */       session.save(kf27);
/*     */     }
/* 110 */     StringBuffer sql3 = new StringBuffer();
/* 111 */     sql3.append(" update kf30 a set EKZ002=" + kf27.getEkz002() + ",AAE117='0' ");
/* 112 */     sql3.append(" where EKZ002='0' and aka018 ='3' and eke108='20' and aaz107=" + redto1.getAaz107() + 
/* 113 */         " and (SUBSTR(To_Char(aae030),1,6)>='" + aae030 + "' and nvl(SUBSTR(To_Char(aae030),1,6),999999)<='" + aae031 + "')  ");
/* 114 */     HBUtil.executeUpdate(sql3.toString());
/*     */   }
/*     */   
/*     */   public void saveNb(ReimburseEspeciallyDTO redto1) throws AppException, SQLException {
/* 118 */     Long aae030 = DateUtil.strDateToNum(redto1.getAae030());
/* 119 */     Long aae031 = DateUtil.strDateToNum(redto1.getAae031());
/* 120 */     String eka024 = "2";
/* 121 */     String flag = "1";
/* 122 */     HBSession session = HBUtil.getHBSession();
/* 123 */     CallableStatement proc = session.connection().prepareCall(
/* 124 */         "{ call Sim_Medicare.p_Agryearcalc(?,?,?,?,?,?,?,?,?,?) }");
/* 125 */     proc.setLong(1, redto1.getAaz002().longValue());
/* 126 */     proc.setLong(2, redto1.getAaz308().longValue());
/* 127 */     proc.setLong(3, aae030.longValue());
/* 128 */     proc.setLong(4, aae031.longValue());
/* 129 */     proc.setLong(5, redto1.getAaz107().longValue());
/* 130 */     proc.setString(6, eka024);
/* 131 */     proc.setString(7, SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 132 */     proc.setString(8, flag);
/* 133 */     proc.registerOutParameter(9, 4);
/* 134 */     proc.registerOutParameter(10, 12);
/* 135 */     proc.execute();
/* 136 */     if (proc.getInt(9) < 0) {
/* 137 */       throw new AppException(proc.getString(10));
/*     */     }
/* 139 */     if (proc != null) {
/* 140 */       proc.close();
/*     */     }
/*     */   }
/*     */   
/*     */   public List<?> allocateYearlyList(ReimburseEspeciallyDTO redto) throws AppException {
/* 145 */     HBSession sess = HBUtil.getHBSession();
/* 146 */     Long aae030 = DateUtil.strDateToNum(redto.getAae030());
/* 147 */     Long aae031 = DateUtil.strDateToNum(redto.getAae031());
/*     */     
/* 149 */     if (redto.getEkz002() == null) {
/* 150 */       redto.setEkz002(new Long(0L));
/*     */     }
/* 152 */     String sql = " from Kf30 where eke108='20' and ekz002=" + redto.getEkz002() + " and SUBSTR(To_Char(ake056),1,6)>='" + aae030 + "' " + 
/* 153 */       " and nvl(SUBSTR(To_Char(ake056),1,6),999999)<='" + aae031 + "' and aka018='3' and aaz107=" + redto.getAaz107() + " ";
/*     */ 
/*     */     
/* 156 */     List<Kf30> list = sess.createQuery(sql).list();
/*     */     
/* 158 */     if (list.size() == 0);
/*     */ 
/*     */     
/* 161 */     return list;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\medicalexpensesallocatemgmt\bs\AllocateYearlyBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
