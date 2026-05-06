/*     */ package WEB.com.insigma.siis.local.business.injury.bs;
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
/*  32 */     String flag = emdto.getFlag();
/*  33 */     StringBuffer sql = new StringBuffer();
/*  34 */     sql.append("select a.eac001,a.aac003,a.akc021, a.aaz217,a.ekc005,a.ake010,a.akb081,a.eke060,a.ake051,a.elc007,a.ake034,a.akb067,b.aae044,a.aaz216,a.aaz107 from Kc24 a, Kb01 b where b.aaz107 = a.aaz107 ");
/*  35 */     sql.append("  and a.aka078 in('1','3') and a.aka130 in ('11','12','13','14','15','16','17','18')");
/*  36 */     if (flag.equals("1")) {
/*  37 */       sql.append(" and (a.eae020 = '25' or a.eae020 = '26')");
/*     */     }
/*  39 */     if (flag.equals("2")) {
/*  40 */       sql.append(" and a.eae020 = '20'");
/*     */     }
/*  42 */     if (emdto.getAaz107() != null && !emdto.getAaz107().equals("")) {
/*  43 */       sql.append(" and a.aaz107 = " + emdto.getAaz107());
/*     */     }
/*  45 */     if (emdto.getAac001() != null && !emdto.getAac001().equals("")) {
/*  46 */       sql.append(" and a.aac001 = " + emdto.getAac001());
/*     */     }
/*  48 */     if (emdto.getAka130() != null && !emdto.getAka130().equals("")) {
/*  49 */       sql.append(" and a.aka130 = '" + emdto.getAka130() + "'");
/*     */     }
/*  51 */     if (emdto.getAkc021() != null && !emdto.getAkc021().equals("")) {
/*  52 */       if (emdto.getAkc021().equals("1")) {
/*  53 */         sql.append(" and a.akc021 in ('31','34','35')");
/*     */       } else {
/*  55 */         sql.append(" and a.akc021 not in ('31','34','35')");
/*     */       } 
/*     */     }
/*  58 */     if (emdto.getAke010bg() != null && !emdto.getAke010bg().equals("")) {
/*  59 */       Long ake010gb = DateUtil.strDateToNum1(emdto.getAke010bg());
/*  60 */       sql.append(" and a.ake010 >= '" + ake010gb + "'");
/*     */     } 
/*  62 */     if (emdto.getAke010ed() != null && !emdto.getAke010ed().equals("")) {
/*  63 */       Long ake010ed = DateUtil.strDateToNum1(emdto.getAke010ed());
/*  64 */       sql.append(" and a.ake010 <= '" + ake010ed + "'");
/*     */     } 
/*  66 */     HBSession sess = HBUtil.getHBSession();
/*  67 */     Query query = sess.createQuery(sql.toString());
/*  68 */     query.setFirstResult(0);
/*  69 */     query.setMaxResults(50);
/*  70 */     List<?> queryList = query.list();
/*  71 */     return queryList;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<?> queryFund(MedDetListDTO mdldto) {
/*  79 */     StringBuffer hql = new StringBuffer();
/*  80 */     hql.append("select a.aaz215,a.eka014,a.aae019銆€,c.ake010,b.aaz308,d.aaz107,a.aaz217,a.aaz216,a.aae283  ,b.akc265,b.akc269, e.akb020 from Kc27 a,Kc35 b ,Kc25 c,Kc29 d ,Kb01 e  where    a.aaz217=b.aaz217(+) and a.aaz217=d.aaz217 and c.aaz216=a.aaz216  and e.aaz107=d.aaz107 and  a.aaz215 =b.aaz215 (+)  and a.aaz216=" + mdldto.getAaz216() + " and a.aae283=" + mdldto.getAae283());
/*  81 */     HBSession sess = HBUtil.getHBSession();
/*  82 */     SQLQuery sQLQuery = sess.createSQLQuery(hql.toString());
/*  83 */     List<?> queryList_zl = sQLQuery.list();
/*  84 */     return queryList_zl;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public MedDetListDTO queryItem(MedDetListDTO in_dto) {
/*  92 */     StringBuffer sql_yp = new StringBuffer();
/*  93 */     StringBuffer sql_zl = new StringBuffer();
/*  94 */     sql_yp.append("select a.eke057 ,a.ake001,c.ake002,c.aka061,c.aka062,a.aka067,a.aka068,a.akc226,a.aae019,a.aka069,a.akc228,a.aae283,a.aaz216,a.aaz213銆€from Kc22 a,Kc36 b,Ka02 c where a.aaz213=b.aaz213(+)  and c.ake001=a.ake001  and  a.ake003 = '1'    ");
/*  95 */     sql_yp.append(" and a.aaz216 = " + in_dto.getAaz216() + " and a.aae283=" + in_dto.getAae283());
/*  96 */     sql_zl.append("select a.eke057 ,a.ake001,c.ake002,c.aka061,c.aka062,a.aka067,a.aka068,a.akc226,a.aae019,a.aka069,a.akc228,a.aae283,a.aaz216,a.aaz213銆€from Kc22 a,Kc36 b,Ka03 c where a.aaz213=b.aaz213(+) and      c.ake001=a.ake001   and (a.ake003 = '2' or a.ake003 = '3')  ");
/*  97 */     sql_zl.append(" and a.aaz216 = " + in_dto.getAaz216() + " and a.aae283=" + in_dto.getAae283());
/*  98 */     if (in_dto.getEke010() != null && 
/*  99 */       in_dto.getEke010().equals("1")) {
/* 100 */       sql_yp.append(" and a.eke010 = '1'");
/* 101 */       sql_zl.append(" and a.eke010 = '1'");
/*     */     } 
/*     */     
/* 104 */     HBSession sess = HBUtil.getHBSession();
/* 105 */     SQLQuery sQLQuery1 = sess.createSQLQuery(sql_yp.toString());
/* 106 */     SQLQuery sQLQuery2 = sess.createSQLQuery(sql_zl.toString());
/* 107 */     List<?> queryList_yp = sQLQuery1.list();
/* 108 */     List<?> queryList_zl = sQLQuery2.list();
/* 109 */     MedDetListDTO mdldto = new MedDetListDTO();
/* 110 */     mdldto.setQueryList_yp(queryList_yp);
/* 111 */     mdldto.setQueryList_zl(queryList_zl);
/* 112 */     return mdldto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public DeductRetDTO deductSave(MedDetListDTO mdldto) throws AppException {
/* 123 */     DeductRetDTO dto = new DeductRetDTO();
/* 124 */     HBSession sess = HBUtil.getHBSession();
/* 125 */     if (mdldto.getAaz212().longValue() != 0L) {
/* 126 */       Long aaz213 = mdldto.getAaz213();
/* 127 */       StringBuffer sql = new StringBuffer();
/* 128 */       sql.append("from Kc36 a where a.aaz213 = " + aaz213);
/* 129 */       Query query = sess.createQuery(sql.toString());
/* 130 */       List<Kc36> query_list = query.list();
/* 131 */       sess.delete(query_list.get(0));
/*     */     } 
/* 133 */     Kc36 kc36 = new Kc36();
/* 134 */     CopyIgnoreProperty.copy(mdldto, kc36);
/*     */ 
/*     */ 
/*     */     
/* 138 */     kc36.setAka075("1");
/* 139 */     kc36.setAaz212(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ212"))));
/* 140 */     dto.setAaz212(kc36.getAaz212());
/* 141 */     kc36.setAae227(Long.valueOf(Long.parseLong(DateUtil.dateToString(HBUtil.getSysdate(), "yyyyMM"))));
/* 142 */     kc36.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 143 */     kc36.setAae036(HBUtil.getSysdate());
/*     */ 
/*     */     
/* 146 */     kc36.setAae016("1");
/* 147 */     sess.save(kc36);
/* 148 */     return dto;
/*     */   }
/*     */   public DeductRetDTO deductFundSave(MedDetListDTO mdldto) throws AppException {
/* 151 */     HBSession sess = HBUtil.getHBSession();
/* 152 */     DeductRetDTO dto = new DeductRetDTO();
/* 153 */     Kc35 kc35 = new Kc35();
/* 154 */     CopyIgnoreProperty.copy(mdldto, kc35);
/*     */     
/* 156 */     kc35.setAaz308(mdldto.getAaz308());
/* 157 */     dto.setAaz308(mdldto.getAaz308());
/* 158 */     kc35.setAae227(Long.valueOf(Long.parseLong(DateUtil.dateToString(HBUtil.getSysdate(), "yyyyMM"))));
/* 159 */     kc35.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 160 */     kc35.setAae036(HBUtil.getSysdate());
/*     */     
/* 162 */     kc35.setAae016("1");
/* 163 */     sess.save(kc35);
/* 164 */     return dto;
/*     */   }
/*     */   
/*     */   public void deletefund(Long aaz308) {
/* 168 */     HBSession sess = HBUtil.getHBSession();
/* 169 */     StringBuffer sql = new StringBuffer();
/* 170 */     sql.append("from Kc35 a where a.aaz308 = " + aaz308);
/* 171 */     Query query = sess.createQuery(sql.toString());
/* 172 */     List<Kc36> query_list = query.list();
/* 173 */     sess.delete(query_list.get(0));
/*     */   }
/*     */   public void changeFund(MedDetListDTO dto) throws Exception, AppException {
/* 176 */     HBSession sess = HBUtil.getHBSession();
/* 177 */     StringBuffer sql = new StringBuffer();
/* 178 */     sql.append("from Kc35 a where a.aaz216 = " + dto.getAaz216() + " and a.aae283=" + dto.getAae283());
/* 179 */     Query query = sess.createQuery(sql.toString());
/* 180 */     List<Kc35> query_list = query.list();
/* 181 */     sess.delete(query_list.get(0));
/*     */     
/* 183 */     String sql1 = "select sum(a.akc265) from kc36 a where a.aaz216=" + dto.getAaz216() + " and a.aae283=" + dto.getAae283();
/* 184 */     SQLQuery sQLQuery1 = sess.createSQLQuery(sql1);
/* 185 */     Kc35 kc35 = new Kc35();
/* 186 */     kc35.setAkc265(Double.valueOf(sQLQuery1.list().get(0).toString()));
/* 187 */     kc35.setAaz216(dto.getAaz216());
/* 188 */     kc35.setAae283(dto.getAae283());
/* 189 */     String hql = "select a.aaz107,a.aaz217,a.ake010,b.akb020,c.aaz215 from kc25 a,kb01 b,kc27 c where a.aaz107=b.aaz107 and a.aaz216=" + dto.getAaz216() + " and a.aae283=" + dto.getAae283() + " and a.aaz216=c.aaz216 and a.aae283=c.aae283";
/* 190 */     SQLQuery sQLQuery2 = sess.createSQLQuery(hql);
/* 191 */     List list = sQLQuery2.list();
/* 192 */     kc35.setAaz308(dto.getAaz308());
/* 193 */     kc35.setAaz107(Long.valueOf(String.valueOf(((Object[])list.get(0))[0])));
/* 194 */     kc35.setAaz217(Long.valueOf(String.valueOf(((Object[])list.get(0))[1])));
/* 195 */     kc35.setAke010(Long.valueOf(String.valueOf(((Object[])list.get(0))[2])));
/* 196 */     kc35.setAkb020(String.valueOf(((Object[])list.get(0))[3]));
/* 197 */     kc35.setEae020("30");
/* 198 */     kc35.setAaz215(Long.valueOf(String.valueOf(((Object[])list.get(0))[4])));
/* 199 */     kc35.setAaz002(dto.getAaz002());
/* 200 */     sess.save(kc35);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\injury\bs\OutpacientVerifyBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
