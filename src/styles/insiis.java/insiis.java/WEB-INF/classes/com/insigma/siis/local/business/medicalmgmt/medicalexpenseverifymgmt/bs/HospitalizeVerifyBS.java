/*     */ package WEB.com.insigma.siis.local.business.medicalmgmt.medicalexpenseverifymgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalexpenseverifymgmt.bs.MedDetListDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalexpenseverifymgmt.entity.Kc36;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs.ExpenseMasterDTO;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.util.List;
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
/*     */ public class HospitalizeVerifyBS
/*     */   extends BSSupport
/*     */ {
/*     */   public List<?> applyQuery(ExpenseMasterDTO emdto) throws AppException {
/*  33 */     String flag = emdto.getFlag();
/*  34 */     StringBuffer sql = new StringBuffer();
/*  35 */     sql.append("select a.eac001,a.aac003,a.akc021, a.aaz217,a.ekc005,a.ake010,a.akb081,a.eke060,a.ake051,a.elc007,a.ake034,a.akb067,b.aae044,a.aaz216,a.aaz107,a.akc190,a.ake023,a.aae030,a.aae031,a.aka151,a.ake039,a.ake029,a.eke024,a.ekz024 from Kc24 a, Kb01 b where b.aaz107 = a.aaz107 ");
/*  36 */     sql.append("  and a.aka078 in('2') and a.aka130 in ('21','22','23','26')");
/*  37 */     if (emdto.getAaz107() != null && !emdto.getAaz107().equals("")) {
/*  38 */       sql.append(" and a.aaz107 = " + emdto.getAaz107());
/*     */     }
/*  40 */     if (flag.equals("1")) {
/*  41 */       sql.append(" and (a.eae020 = '25' or a.eae020 = '26')");
/*     */     }
/*  43 */     if (flag.equals("2")) {
/*  44 */       sql.append(" and a.eae020 = '20'");
/*     */     }
/*  46 */     if (emdto.getAkc021() != null && !emdto.getAkc021().equals("")) {
/*  47 */       if (emdto.getAkc021().equals("1")) {
/*  48 */         sql.append(" and a.akc021 in ('31','34','35')");
/*     */       } else {
/*  50 */         sql.append(" and a.akc021 not in ('31','34','35')");
/*     */       } 
/*     */     }
/*  53 */     if (emdto.getAac001() != null && !emdto.getAac001().equals("")) {
/*  54 */       sql.append(" and a.aac001 = " + emdto.getAac001());
/*     */     }
/*  56 */     if (emdto.getAkc190() != null && !emdto.getAkc190().equals("")) {
/*  57 */       sql.append(" and b.akc190 = " + emdto.getAkc190());
/*     */     }
/*  59 */     if (emdto.getAke010bg() != null && !emdto.getAke010bg().equals("")) {
/*  60 */       Long ake010gb = DateUtil.strDateToNum1(emdto.getAke010bg());
/*  61 */       sql.append(" and a.ake010 >= '" + ake010gb + "'");
/*     */     } 
/*  63 */     if (emdto.getAke010ed() != null && !emdto.getAke010ed().equals("")) {
/*  64 */       Long ake010ed = DateUtil.strDateToNum1(emdto.getAke010ed());
/*  65 */       sql.append(" and a.ake010 < '" + ake010ed + "'");
/*     */     } 
/*  67 */     HBSession sess = HBUtil.getHBSession();
/*  68 */     Query query = sess.createQuery(sql.toString());
/*  69 */     query.setFirstResult(0);
/*  70 */     query.setMaxResults(50);
/*  71 */     List<?> queryList = query.list();
/*  72 */     return queryList;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public MedDetListDTO queryItem(Long aaz216) {
/*  80 */     StringBuffer sql_yp = new StringBuffer();
/*  81 */     StringBuffer sql_zl = new StringBuffer();
/*  82 */     sql_yp.append("select a.eke057,b.ake001,b.ake002,a.aka067,a.aka068,a.akc226,a.aae019,a.aka069,a.akc228,a.aac001,a.aaz107,a.aaz216,a.aaz217,a.aaz213,a.aaz210,c.akc265,c.akc269,c.aka075,c.aaz212,b.aka061 from Kc22 a,Ka02 b,Kc36 c where a.aaz231 = b.aaz231 and a.ake003 = '1' and a.aaz213 = c.aaz213(+)");
/*  83 */     sql_yp.append(" and a.aaz216 = " + aaz216);
/*  84 */     sql_zl.append("select a.eke057,b.ake001,b.ake002,a.aka067,a.aka068,a.akc226,a.aae019,a.aka069,a.akc228,a.aac001,a.aaz107,a.aaz216,a.aaz217,a.aaz213,a.aaz210,c.akc265,c.akc269,c.aka075,c.aaz212,b.aka061 from Kc22 a,Ka03 b,Kc36 c where a.aaz231 = b.aaz231 and (a.ake003 = '2' or a.ake003 = '3') and a.aaz213 = c.aaz213(+)");
/*  85 */     sql_zl.append(" and a.aaz216 = " + aaz216);
/*  86 */     HBSession sess = HBUtil.getHBSession();
/*  87 */     Query query_yp = sess.createQuery(sql_yp.toString());
/*  88 */     Query query_zl = sess.createQuery(sql_zl.toString());
/*  89 */     List<?> queryList_yp = query_yp.list();
/*  90 */     List<?> queryList_zl = query_zl.list();
/*  91 */     MedDetListDTO mdldto = new MedDetListDTO();
/*  92 */     mdldto.setQueryList_yp(queryList_yp);
/*  93 */     mdldto.setQueryList_zl(queryList_zl);
/*  94 */     return mdldto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void save(MedDetListDTO mdl) throws AppException {
/* 103 */     HBSession sess = HBUtil.getHBSession();
/* 104 */     if (mdl.getAaz212().longValue() != 0L) {
/* 105 */       Long aaz212 = mdl.getAaz212();
/* 106 */       StringBuffer sql = new StringBuffer();
/* 107 */       sql.append("from Kc36 a where a.aaz212 = " + aaz212);
/* 108 */       Query query = sess.createQuery(sql.toString());
/* 109 */       List<Kc36> query_list = query.list();
/* 110 */       sess.delete(query_list.get(0));
/*     */     } 
/* 112 */     Kc36 kc36 = new Kc36();
/* 113 */     CopyIgnoreProperty.copy(mdl, kc36);
/* 114 */     kc36.setAaz212(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ212"))));
/* 115 */     kc36.setAae227(Long.valueOf(Long.parseLong(DateUtil.dateToString(HBUtil.getSysdate(), "yyyyMM"))));
/* 116 */     kc36.setAae011(SysUtil.getCacheCurrentUser().getUser().getOperatorname());
/*     */ 
/*     */     
/* 119 */     kc36.setAae016("1");
/* 120 */     sess.save(kc36);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public MedDetListDTO queryItemLim(Long aaz216, String flag) {
/* 129 */     StringBuffer sql_yp = new StringBuffer();
/* 130 */     StringBuffer sql_zl = new StringBuffer();
/* 131 */     sql_yp.append("select a.eke057,b.ake001,b.ake002,a.aka067,a.aka068,a.akc226,a.aae019,a.aka069,a.akc228,a.aac001,a.aaz107,a.aaz216,a.aaz217,a.aaz213,a.aaz210,c.akc265,c.akc269,c.aka075,c.aaz212,b.aka061 from Kc22 a,Ka02 b,Kc36 c where a.aaz231 = b.aaz231 and a.ake003 = '1' and a.aaz213 = c.aaz213(+)");
/* 132 */     sql_yp.append(" and a.aaz216 = " + aaz216);
/* 133 */     if (flag.equals("1")) {
/* 134 */       sql_yp.append(" and a.eke010 = '1'");
/*     */     }
/* 136 */     sql_zl.append("select a.eke057,b.ake001,b.ake002,a.aka067,a.aka068,a.akc226,a.aae019,a.aka069,a.akc228,a.aac001,a.aaz107,a.aaz216,a.aaz217,a.aaz213,a.aaz210,c.akc265,c.akc269,c.aka075,c.aaz212,b.aka061 from Kc22 a,Ka03 b,Kc36 c where a.aaz231 = b.aaz231 and (a.ake003 = '2' or a.ake003 = '3') and a.aaz213 = c.aaz213(+)");
/* 137 */     sql_zl.append(" and a.aaz216 = " + aaz216);
/* 138 */     if (flag.equals("1")) {
/* 139 */       sql_yp.append(" and a.eke010 = '1'");
/*     */     }
/* 141 */     HBSession sess = HBUtil.getHBSession();
/* 142 */     Query query_yp = sess.createQuery(sql_yp.toString());
/* 143 */     Query query_zl = sess.createQuery(sql_zl.toString());
/* 144 */     List<?> queryList_yp = query_yp.list();
/* 145 */     List<?> queryList_zl = query_zl.list();
/* 146 */     MedDetListDTO mdldto = new MedDetListDTO();
/* 147 */     mdldto.setQueryList_yp(queryList_yp);
/* 148 */     mdldto.setQueryList_zl(queryList_zl);
/* 149 */     return mdldto;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\medicalexpenseverifymgmt\bs\HospitalizeVerifyBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
