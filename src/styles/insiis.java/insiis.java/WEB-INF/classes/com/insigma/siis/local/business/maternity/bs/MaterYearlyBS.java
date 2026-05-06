/*     */ package WEB.com.insigma.siis.local.business.maternity.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.injury.bs.MonthSettlementDTO;
/*     */ import com.insigma.siis.local.business.maternity.bs.MaterYearlyDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalexpensesallocatemgmt.entity.Kf27;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalexpensesallocatemgmt.entity.Kf30;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.math.BigDecimal;
/*     */ import java.sql.CallableStatement;
/*     */ import java.sql.SQLException;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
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
/*     */ public class MaterYearlyBS
/*     */   extends BSSupport
/*     */ {
/*     */   public List<?> query(MaterYearlyDTO redto) throws AppException {
/*  37 */     String sql = "";
/*  38 */     String sql1 = "";
/*  39 */     if (redto.getAaz107() != null) {
/*  40 */       sql1 = String.valueOf(sql1) + " and aaz107=" + redto.getAaz107();
/*     */     }
/*  42 */     Long aae030 = DateUtil.strDateToNum(redto.getAae030().substring(0, 7));
/*  43 */     Long aae031 = DateUtil.strDateToNum(redto.getAae031().substring(0, 7));
/*     */     
/*  45 */     sql = " select b.aaz107,b.akb020,b.aae044 ,a.akb094,a.akc264,a.ekb011,a.aae041,a.aae042, a.aka028 ,a.aka018 ,ekz002 from  (select a.akb094,a.akc264,a.ekb011,a.aae041,a.aae042,a.aaz107,a.aka028,a.aka018,ekz002 from kf27 a  where a.aka018 in('1','2' ) and a.aae140='40'  and ((a.aae041<=" + 
/*     */ 
/*     */       
/*  48 */       aae030 + " and a.aae042>=" + aae030 + ") or (a.aae041<=" + aae031 + " and a.aae042>=" + aae031 + ") or (a.aae041>" + aae030 + " and a.aae042<" + aae031 + "))) a " + 
/*  49 */       ",(select *銆€from kb01 where 1=1 " + sql1 + ") b where " + 
/*  50 */       " a.aaz107(+)=b.aaz107 and b.akb022='1'";
/*     */     
/*  52 */     HBSession sess = HBUtil.getHBSession();
/*  53 */     SQLQuery sQLQuery = sess.createSQLQuery(sql);
/*  54 */     List<?> queryList = sQLQuery.list();
/*  55 */     return queryList;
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
/*     */   public void save(MaterYearlyDTO redto1) throws AppException, SQLException {
/*  67 */     Long aae030 = DateUtil.strDateToNum(redto1.getAae030());
/*  68 */     Long aae031 = DateUtil.strDateToNum(redto1.getAae031());
/*  69 */     HBSession session = HBUtil.getHBSession();
/*  70 */     String sql = " select  nvl( sum(akb090),0)  from Kf30 where eke108='40' and (SUBSTR(To_Char(aae030),1,6)>='" + aae030 + "' and SUBSTR(To_Char(aae030),1,6)<='" + aae031 + "'   or aae031 is null ) and aka018 ='2' and aaz107=" + redto1.getAaz107() + " ";
/*  71 */     SQLQuery sQLQuery = session.createSQLQuery(sql);
/*  72 */     Double akb094 = Double.valueOf(((BigDecimal)sQLQuery.uniqueResult()).doubleValue());
/*  73 */     Kf27 kf27 = new Kf27();
/*  74 */     CopyIgnoreProperty.copy(redto1, kf27);
/*  75 */     kf27.setAaa027("330400");
/*  76 */     kf27.setAaz107(redto1.getAaz107());
/*  77 */     kf27.setAkb020(redto1.getAkb020());
/*  78 */     kf27.setAka028("0");
/*  79 */     kf27.setAae140("30");
/*  80 */     kf27.setAae041(new Long(redto1.getAae030().substring(0, 6)));
/*  81 */     kf27.setAae042(new Long(redto1.getAae031().substring(0, 6)));
/*  82 */     kf27.setAke056(new Long(DateUtil.dateToString(HBUtil.getSysdate(), "yyyyMMdd")));
/*  83 */     kf27.setAkb094(akb094);
/*     */     
/*  85 */     kf27.setAkc264(new Double("0"));
/*  86 */     kf27.setEkb011(new Double("0"));
/*  87 */     kf27.setAka018("1");
/*     */     
/*  89 */     kf27.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/*  90 */     kf27.setAae036(HBUtil.getSysdate());
/*  91 */     kf27.setAae016("0");
/*  92 */     kf27.setEkz002(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_EKZ002"))));
/*  93 */     session.save(kf27);
/*     */   }
/*     */ 
/*     */   
/*     */   public void saveNb(MaterYearlyDTO redto1) throws AppException, SQLException {
/*  98 */     Long aae030 = DateUtil.strDateToNum(redto1.getAae030());
/*  99 */     Long aae031 = DateUtil.strDateToNum(redto1.getAae031());
/* 100 */     String eka024 = "2";
/* 101 */     String flag = "1";
/* 102 */     HBSession session = HBUtil.getHBSession();
/* 103 */     CallableStatement proc = session.connection().prepareCall(
/* 104 */         "{ call Sim_Medicare.p_Agryearcalc(?,?,?,?,?,?,?,?,?,?) }");
/* 105 */     proc.setLong(1, redto1.getAaz002().longValue());
/* 106 */     proc.setLong(2, redto1.getAaz308().longValue());
/* 107 */     proc.setLong(3, aae030.longValue());
/* 108 */     proc.setLong(4, aae031.longValue());
/* 109 */     proc.setLong(5, redto1.getAaz107().longValue());
/* 110 */     proc.setString(6, eka024);
/* 111 */     proc.setString(7, SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 112 */     proc.setString(8, flag);
/* 113 */     proc.registerOutParameter(9, 4);
/* 114 */     proc.registerOutParameter(10, 12);
/* 115 */     proc.execute();
/* 116 */     if (proc.getInt(9) < 0) {
/* 117 */       throw new AppException(proc.getString(10));
/*     */     }
/* 119 */     if (proc != null) {
/* 120 */       proc.close();
/*     */     }
/*     */   }
/*     */   
/*     */   public List allocateYearlyList(MaterYearlyDTO redto) throws AppException {
/* 125 */     HBSession sess = HBUtil.getHBSession();
/* 126 */     List<MonthSettlementDTO> return_List = new ArrayList<MonthSettlementDTO>();
/* 127 */     Long aae030 = DateUtil.strDateToNum(redto.getAae030());
/* 128 */     Long aae031 = DateUtil.strDateToNum(redto.getAae031());
/* 129 */     String sql = "  from Kf30 where eke108='40' and (SUBSTR(To_Char(aae030),1,6)>='" + aae030 + "' and SUBSTR(To_Char(aae030),1,6)<='" + aae031 + "'   or aae031 is null ) and aka018 ='2' and aaz107=" + redto.getAaz107() + " ";
/* 130 */     List<Kf30> list = sess.createQuery(sql).list();
/* 131 */     if (list.size() == 0);
/*     */ 
/*     */ 
/*     */     
/* 135 */     return list;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\maternity\bs\MaterYearlyBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
