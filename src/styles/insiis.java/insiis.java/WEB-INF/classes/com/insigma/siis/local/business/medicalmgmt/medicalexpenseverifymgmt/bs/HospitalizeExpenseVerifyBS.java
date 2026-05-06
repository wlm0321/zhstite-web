/*     */ package WEB.com.insigma.siis.local.business.medicalmgmt.medicalexpenseverifymgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.cardmgmt.entity.Ac90;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalexpenseverifymgmt.bs.MedDetListDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalexpenseverifymgmt.bs.VerifyEspeciallyDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalorganizationmgmt.entity.Kb01;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs.ExpenseMasterDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs.RetCodeDTO;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import java.sql.CallableStatement;
/*     */ import java.sql.Connection;
/*     */ import java.sql.SQLException;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class HospitalizeExpenseVerifyBS
/*     */   extends BSSupport
/*     */ {
/*     */   public RetCodeDTO OraTransmit(VerifyEspeciallyDTO dto) throws AppException {
/*  30 */     HBSession session = HBUtil.getHBSession();
/*  31 */     List<Kb01> kb01list = session.createQuery("from Kb01 where aaz107=" + dto.getAaz107()).list();
/*  32 */     if (kb01list.size() == 0) {
/*  33 */       throw new AppException("涓嶅瓨鍦ㄨ鍖婚櫌缂栫爜 ");
/*     */     }
/*  35 */     Kb01 kb01 = kb01list.get(0);
/*  36 */     String count = session.createSQLQuery("select count(1)from kci4 where aaz217=" + dto.getAaz217()).uniqueResult().toString();
/*     */     
/*  38 */     Connection conn = HBUtil.getHBSession().connection();
/*     */     
/*     */     try {
/*  41 */       CallableStatement proc = conn.prepareCall("{call SIM_USERPACK.OraTransmit(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?) }");
/*  42 */       proc.setInt(1, 34);
/*  43 */       proc.setString(2, kb01.getAkf003());
/*  44 */       proc.setString(3, dto.getAaz107().toString());
/*  45 */       proc.setString(4, "");
/*     */       
/*  47 */       List<Ac90> ac90List = session.createQuery("from Ac90 where eac054='2' and aac001=" + dto.getAac001()).list();
/*  48 */       Ac90 ac90 = ac90List.get(0);
/*     */       
/*  50 */       proc.setString(5, "1~" + ac90.getId().getEac051() + "~~~" + dto.getAkc190() + "~" + dto.getAaz217() + "~" + count);
/*  51 */       proc.setString(6, "");
/*  52 */       proc.setString(7, "");
/*  53 */       proc.setString(8, "");
/*  54 */       proc.setString(9, "");
/*  55 */       proc.setString(10, "");
/*  56 */       proc.setString(11, "");
/*  57 */       proc.setString(12, "");
/*  58 */       proc.setString(13, "");
/*  59 */       proc.registerOutParameter(14, 12);
/*  60 */       proc.registerOutParameter(15, 12);
/*  61 */       proc.registerOutParameter(16, 12);
/*  62 */       proc.registerOutParameter(17, 12);
/*  63 */       proc.registerOutParameter(18, 12);
/*  64 */       proc.registerOutParameter(19, 12);
/*  65 */       proc.registerOutParameter(20, 12);
/*  66 */       proc.registerOutParameter(21, 12);
/*  67 */       proc.registerOutParameter(22, 12);
/*  68 */       proc.registerOutParameter(23, 12);
/*  69 */       proc.registerOutParameter(24, 12);
/*  70 */       proc.execute();
/*  71 */       Integer retcode = Integer.valueOf(proc.getInt(24));
/*  72 */       if (retcode.intValue() < 0) {
/*  73 */         throw new AppException(proc.getString(14));
/*     */       }
/*  75 */     } catch (SQLException e) {
/*  76 */       throw new AppException(e.toString());
/*     */     } 
/*  78 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<?> applyQuery(ExpenseMasterDTO emdto) throws AppException {
/*  88 */     String flag = emdto.getFlag();
/*  89 */     StringBuffer sql = new StringBuffer();
/*  90 */     sql.append("select b.aaz217,a.eac001,a.aac003,b.aka130,b.akb020,b.akc190,b.ake023,b.ekc004,b.aae030,b.ake020,c.aaz216,b.ekz024,c.ake010,c.akc021 ");
/*  91 */     sql.append(" from Kci1 a,Kci2 b,Kci5 c");
/*  92 */     sql.append(" where a.aaz217 = b.aaz217 and a.aaz217 = c.aaz217 and c.aka030 = '2' and b.aka130 in('21','22','23','24','25','26') ");
/*  93 */     if (flag.equals("1")) {
/*  94 */       sql.append(" and (a.eae020 = '25' or a.eae020 = '26')");
/*     */     }
/*  96 */     if (flag.equals("2")) {
/*  97 */       sql.append(" and a.eae020 = '20'");
/*     */     }
/*  99 */     if (emdto.getAkc021() != null && !emdto.getAkc021().equals("")) {
/* 100 */       if (emdto.getAkc021().equals("1")) {
/* 101 */         sql.append(" and c.akc021 in ('31','34','35')");
/*     */       } else {
/* 103 */         sql.append(" and c.akc021 not in ('31','34','35')");
/*     */       } 
/*     */     }
/* 106 */     if (emdto.getAac001() != null && !emdto.getAac001().equals("")) {
/* 107 */       sql.append(" and a.aac001 = " + emdto.getAac001());
/*     */     }
/* 109 */     if (emdto.getAaz107() != null && !emdto.getAaz107().equals("")) {
/* 110 */       sql.append(" and b.aaz107 = " + emdto.getAaz107());
/*     */     }
/* 112 */     if (emdto.getAkc190() != null && !emdto.getAkc190().equals("")) {
/* 113 */       sql.append(" and b.akc190 = " + emdto.getAkc190());
/*     */     }
/* 115 */     if (emdto.getAae030bg() != null && !emdto.getAae030bg().equals("")) {
/* 116 */       Long aae030bg = DateUtil.strDateToNum1(emdto.getAae030bg());
/* 117 */       sql.append(" and a.aae030 >= " + aae030bg);
/*     */     } 
/* 119 */     if (emdto.getAae030ed() != null && !emdto.getAae030ed().equals("")) {
/* 120 */       Long aae030ed = DateUtil.strDateToNum1(emdto.getAae030ed());
/* 121 */       sql.append(" and a.aae030 <= " + aae030ed);
/*     */     } 
/* 123 */     HBSession sess = HBUtil.getHBSession();
/* 124 */     Query query = sess.createQuery(sql.toString());
/* 125 */     query.setFirstResult(0);
/* 126 */     query.setMaxResults(30);
/* 127 */     List<?> queryList = query.list();
/* 128 */     return queryList;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public MedDetListDTO queryItem(Long aaz217) {
/* 136 */     StringBuffer sql_yp = new StringBuffer();
/* 137 */     StringBuffer sql_zl = new StringBuffer();
/* 138 */     sql_yp.append("select a.eke057,b.ake001,b.ake002,a.aka067,a.aka068,a.akc226,a.aae019,a.aka069,a.akc228,a.aac001,a.aaz107,a.aaz216,a.aaz217,a.aaz213,a.aaz210,c.akc265,c.akc269,c.aka075,c.aaz212 from Kci4 a,Ka02 b,Kc36 c where a.aaz231 = b.aaz231 and a.ake003 = '1' and a.aaz213 = c.aaz213(+)");
/* 139 */     sql_yp.append(" and a.aaz217 = " + aaz217);
/* 140 */     sql_zl.append("select a.eke057,b.ake001,b.ake002,a.aka067,a.aka068,a.akc226,a.aae019,a.aka069,a.akc228,a.aac001,a.aaz107,a.aaz216,a.aaz217,a.aaz213,a.aaz210,c.akc265,c.akc269,c.aka075,c.aaz212 from Kci4 a,Ka03 b,Kc36 c where a.aaz231 = b.aaz231 and (a.ake003 = '2' or a.ake003 = '3') and a.aaz213 = c.aaz213(+)");
/* 141 */     sql_zl.append(" and a.aaz217 = " + aaz217);
/* 142 */     HBSession sess = HBUtil.getHBSession();
/* 143 */     Query query_yp = sess.createQuery(sql_yp.toString());
/* 144 */     Query query_zl = sess.createQuery(sql_zl.toString());
/* 145 */     List<?> queryList_yp = query_yp.list();
/* 146 */     List<?> queryList_zl = query_zl.list();
/* 147 */     MedDetListDTO mdldto = new MedDetListDTO();
/* 148 */     mdldto.setQueryList_yp(queryList_yp);
/* 149 */     mdldto.setQueryList_zl(queryList_zl);
/* 150 */     return mdldto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public MedDetListDTO queryItemLim(Long aaz217, String flag) {
/* 158 */     StringBuffer sql_yp = new StringBuffer();
/* 159 */     StringBuffer sql_zl = new StringBuffer();
/* 160 */     sql_yp.append("select a.eke057,b.ake001,b.ake002,a.aka067,a.aka068,a.akc226,a.aae019,a.aka069,a.akc228,a.aac001,a.aaz107,a.aaz216,a.aaz217,a.aaz213,a.aaz210,c.akc265,c.akc269,c.aka075,c.aaz212 from Kci4 a,Ka02 b,Kc36 c where a.aaz231 = b.aaz231 and a.ake003 = '1' and a.aaz213 = c.aaz213(+)");
/* 161 */     sql_yp.append(" and a.aaz217 = " + aaz217);
/* 162 */     if (flag.equals("1")) {
/* 163 */       sql_yp.append(" and a.eke010 = '1'");
/*     */     }
/* 165 */     sql_zl.append("select a.eke057,b.ake001,b.ake002,a.aka067,a.aka068,a.akc226,a.aae019,a.aka069,a.akc228,a.aac001,a.aaz107,a.aaz216,a.aaz217,a.aaz213,a.aaz210,c.akc265,c.akc269,c.aka075,c.aaz212 from Kci4 a,Ka03 b,Kc36 c where a.aaz231 = b.aaz231 and (a.ake003 = '2' or a.ake003 = '3') and a.aaz213 = c.aaz213(+)");
/* 166 */     sql_zl.append(" and a.aaz217 = " + aaz217);
/* 167 */     if (flag.equals("1")) {
/* 168 */       sql_zl.append(" and a.eke010 = '1'");
/*     */     }
/* 170 */     HBSession sess = HBUtil.getHBSession();
/* 171 */     Query query_yp = sess.createQuery(sql_yp.toString());
/* 172 */     Query query_zl = sess.createQuery(sql_zl.toString());
/* 173 */     List<?> queryList_yp = query_yp.list();
/* 174 */     List<?> queryList_zl = query_zl.list();
/* 175 */     MedDetListDTO mdldto = new MedDetListDTO();
/* 176 */     mdldto.setQueryList_yp(queryList_yp);
/* 177 */     mdldto.setQueryList_zl(queryList_zl);
/* 178 */     return mdldto;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\medicalexpenseverifymgmt\bs\HospitalizeExpenseVerifyBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
