/*     */ package WEB.com.insigma.siis.local.business.medicalmgmt.medicalexpenseverifymgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalexpenseverifymgmt.bs.DeductRetDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalexpenseverifymgmt.bs.MedDetListDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalexpenseverifymgmt.entity.Kc35;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalexpenseverifymgmt.entity.Kc36;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs.ExpenseMasterDTO;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.sql.CallableStatement;
/*     */ import java.sql.Connection;
/*     */ import java.sql.Date;
/*     */ import java.util.Date;
/*     */ import java.util.List;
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
/*     */ public class OutpacientVerifyBS
/*     */   extends BSSupport
/*     */ {
/*     */   public List<?> applyQuery(ExpenseMasterDTO emdto) throws AppException {
/*  36 */     String flag = emdto.getFlag();
/*  37 */     StringBuffer sql = new StringBuffer();
/*  38 */     sql.append("select a.eac001,a.aac003,a.akc021, a.aaz217,a.ekc005,a.ake010,a.akb081,a.eke060,a.ake051,a.elc007,a.ake034,a.akb067,b.aae044,a.aaz216,a.aaz107 from Kc24 a, Kb01 b where b.aaz107 = a.aaz107 ");
/*  39 */     sql.append("  and a.aka078 in('1','3') and a.aka130 in ('11','12','13','14','15','16','17','18')");
/*  40 */     if (flag.equals("1")) {
/*  41 */       sql.append(" and (a.eae020 = '25' or a.eae020 = '26')");
/*     */     }
/*  43 */     if (flag.equals("2")) {
/*  44 */       sql.append(" and a.eae020 = '20'");
/*     */     }
/*  46 */     if (emdto.getAaz107() != null && !emdto.getAaz107().equals("")) {
/*  47 */       sql.append(" and a.aaz107 = " + emdto.getAaz107());
/*     */     }
/*  49 */     if (emdto.getAac001() != null && !emdto.getAac001().equals("")) {
/*  50 */       sql.append(" and a.aac001 = " + emdto.getAac001());
/*     */     }
/*  52 */     if (emdto.getAka130() != null && !emdto.getAka130().equals("")) {
/*  53 */       sql.append(" and a.aka130 = '" + emdto.getAka130() + "'");
/*     */     }
/*  55 */     if (emdto.getAkc021() != null && !emdto.getAkc021().equals("")) {
/*  56 */       if (emdto.getAkc021().equals("1")) {
/*  57 */         sql.append(" and a.akc021 in ('31','34','35')");
/*     */       } else {
/*  59 */         sql.append(" and a.akc021 not in ('31','34','35')");
/*     */       } 
/*     */     }
/*  62 */     if (emdto.getAke010bg() != null && !emdto.getAke010bg().equals("")) {
/*  63 */       Long ake010gb = DateUtil.strDateToNum1(emdto.getAke010bg());
/*  64 */       sql.append(" and a.ake010 >= '" + ake010gb + "'");
/*     */     } 
/*  66 */     if (emdto.getAke010ed() != null && !emdto.getAke010ed().equals("")) {
/*  67 */       Long ake010ed = DateUtil.strDateToNum1(emdto.getAke010ed());
/*  68 */       sql.append(" and a.ake010 <= '" + ake010ed + "'");
/*     */     } 
/*  70 */     HBSession sess = HBUtil.getHBSession();
/*  71 */     Query query = sess.createQuery(sql.toString());
/*  72 */     query.setFirstResult(0);
/*  73 */     query.setMaxResults(50);
/*  74 */     List<?> queryList = query.list();
/*  75 */     return queryList;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<?> queryFund(MedDetListDTO mdldto) {
/*  83 */     StringBuffer hql = new StringBuffer();
/*  84 */     hql.append("select a.aaz215,a.eka014,a.aae019銆€,c.ake010,b.aaz308,d.aaz107,a.aaz217,a.aaz216,a.aae283  ,b.akc265,b.akc269, e.akb020,a.eke105 from Kc27 a,Kc35 b ,Kc25 c,Kc29 d ,Kb01 e  where    a.aaz217=b.aaz217(+) and a.aaz217=d.aaz217 and c.aaz216=a.aaz216  and e.aaz107=d.aaz107 and  a.aaz215 =b.aaz215 (+)  and a.aaz216=" + mdldto.getAaz216() + " and a.aae283=" + mdldto.getAae283());
/*  85 */     HBSession sess = HBUtil.getHBSession();
/*  86 */     SQLQuery sQLQuery = sess.createSQLQuery(hql.toString());
/*  87 */     List<?> queryList_zl = sQLQuery.list();
/*  88 */     return queryList_zl;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public MedDetListDTO queryItem(MedDetListDTO in_dto) {
/*  96 */     StringBuffer sql_yp = new StringBuffer();
/*  97 */     StringBuffer sql_zl = new StringBuffer();
/*  98 */     sql_yp.append("select a.eke057 ,a.ake001,c.ake002,c.aka061,c.aka062,a.aka067,a.aka068,a.akc226,a.aae019,a.aka069,a.akc228,a.aae283,a.aaz216,a.aaz213銆€from Kc22 a,Kc36 b,Ka02 c where a.aaz213=b.aaz213(+)  and c.ake001=a.ake001  and  a.ake003 = '1'    ");
/*  99 */     sql_yp.append(" and a.aaz216 = " + in_dto.getAaz216() + " and a.aae283=" + in_dto.getAae283());
/* 100 */     sql_zl.append("select a.eke057 ,a.ake001,c.ake002,c.aka061,c.aka062,a.aka067,a.aka068,a.akc226,a.aae019,a.aka069,a.akc228,a.aae283,a.aaz216,a.aaz213銆€from Kc22 a,Kc36 b,Ka03 c where a.aaz213=b.aaz213(+) and      c.ake001=a.ake001   and (a.ake003 = '2' or a.ake003 = '3')  ");
/* 101 */     sql_zl.append(" and a.aaz216 = " + in_dto.getAaz216() + " and a.aae283=" + in_dto.getAae283());
/* 102 */     if (in_dto.getEke010() != null && 
/* 103 */       in_dto.getEke010().equals("1")) {
/* 104 */       sql_yp.append(" and a.eke010 = '1'");
/* 105 */       sql_zl.append(" and a.eke010 = '1'");
/*     */     } 
/*     */     
/* 108 */     HBSession sess = HBUtil.getHBSession();
/* 109 */     SQLQuery sQLQuery1 = sess.createSQLQuery(sql_yp.toString());
/* 110 */     SQLQuery sQLQuery2 = sess.createSQLQuery(sql_zl.toString());
/* 111 */     List<?> queryList_yp = sQLQuery1.list();
/* 112 */     List<?> queryList_zl = sQLQuery2.list();
/* 113 */     MedDetListDTO mdldto = new MedDetListDTO();
/* 114 */     mdldto.setQueryList_yp(queryList_yp);
/* 115 */     mdldto.setQueryList_zl(queryList_zl);
/* 116 */     return mdldto;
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
/*     */   public DeductRetDTO deductSave(MedDetListDTO mdldto) throws AppException {
/* 135 */     DeductRetDTO dto = new DeductRetDTO();
/* 136 */     HBSession sess = HBUtil.getHBSession();
/*     */ 
/*     */ 
/*     */     
/* 140 */     if (mdldto.getAaz212().longValue() != 0L) {
/* 141 */       Long aaz213 = mdldto.getAaz213();
/* 142 */       StringBuffer sql = new StringBuffer();
/* 143 */       sql.append("from Kc36 a where a.aaz213 = " + aaz213);
/* 144 */       Query query = sess.createQuery(sql.toString());
/* 145 */       List<Kc36> query_list = query.list();
/* 146 */       sess.delete(query_list.get(0));
/*     */     } 
/* 148 */     Kc36 kc36 = new Kc36();
/* 149 */     CopyIgnoreProperty.copy(mdldto, kc36);
/*     */ 
/*     */ 
/*     */     
/* 153 */     kc36.setAka075("1");
/* 154 */     kc36.setAaz212(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ212"))));
/* 155 */     dto.setAaz212(kc36.getAaz212());
/* 156 */     kc36.setAae227(Long.valueOf(Long.parseLong(DateUtil.dateToString(HBUtil.getSysdate(), "yyyyMM"))));
/* 157 */     kc36.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 158 */     kc36.setAae036(HBUtil.getSysdate());
/*     */ 
/*     */     
/* 161 */     kc36.setAae016("1");
/* 162 */     sess.save(kc36);
/* 163 */     return dto;
/*     */   }
/*     */   public DeductRetDTO deductFundSave(MedDetListDTO mdldto) throws AppException {
/* 166 */     HBSession sess = HBUtil.getHBSession();
/* 167 */     DeductRetDTO dto = new DeductRetDTO();
/*     */ 
/*     */     
/* 170 */     Kc35 kc35 = new Kc35();
/* 171 */     CopyIgnoreProperty.copy(mdldto, kc35);
/*     */     
/* 173 */     kc35.setAaz308(mdldto.getAaz308());
/* 174 */     dto.setAaz308(mdldto.getAaz308());
/* 175 */     kc35.setAae227(Long.valueOf(Long.parseLong(DateUtil.dateToString(HBUtil.getSysdate(), "yyyyMM"))));
/* 176 */     kc35.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 177 */     kc35.setAae036(HBUtil.getSysdate());
/*     */     
/* 179 */     kc35.setAae016("1");
/* 180 */     sess.save(kc35);
/* 181 */     return dto;
/*     */   }
/*     */   
/*     */   public void deletefund(Long aaz308) {
/* 185 */     HBSession sess = HBUtil.getHBSession();
/* 186 */     StringBuffer sql = new StringBuffer();
/* 187 */     sql.append("from Kc35 a where a.aaz308 = " + aaz308);
/* 188 */     Query query = sess.createQuery(sql.toString());
/* 189 */     List<Kc35> query_list = query.list();
/* 190 */     sess.delete(query_list.get(0));
/*     */   }
/*     */   public void changeFund(MedDetListDTO dto) throws Exception, AppException {
/* 193 */     Connection conn = HBUtil.getHBSession().connection();
/*     */     
/* 195 */     CallableStatement proc = conn
/* 196 */       .prepareCall("{ call SIM_MEDICARE.P_DeductFund(?,?,?,?,?,?) }");
/* 197 */     proc.setLong(1, dto.getAaz216().longValue());
/* 198 */     proc.setLong(2, dto.getAae283().longValue());
/* 199 */     Date date = HBUtil.getSysdate();
/* 200 */     proc.setDate(3, new Date(date.getTime()));
/* 201 */     proc.setString(4, SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 202 */     proc.registerOutParameter(5, 4);
/* 203 */     proc.registerOutParameter(6, 12);
/*     */ 
/*     */     
/* 206 */     proc.execute();
/* 207 */     Integer retcode = Integer.valueOf(proc.getInt(5));
/* 208 */     if (retcode.intValue() < 0) {
/* 209 */       throw new AppException(proc.getString(6));
/*     */     }
/* 211 */     if (proc != null)
/* 212 */       proc.close(); 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\medicalexpenseverifymgmt\bs\OutpacientVerifyBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
