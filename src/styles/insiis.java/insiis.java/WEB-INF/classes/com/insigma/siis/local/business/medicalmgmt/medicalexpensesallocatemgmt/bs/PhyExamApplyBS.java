/*     */ package WEB.com.insigma.siis.local.business.medicalmgmt.medicalexpensesallocatemgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalexpensesallocatemgmt.bs.PhyExamApplyDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalexpensesallocatemgmt.entity.Kct2;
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
/*     */ public class PhyExamApplyBS
/*     */ {
/*     */   public List<?> queryList(PhyExamApplyDTO peadto) {
/*  24 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/*  26 */     StringBuffer sql = new StringBuffer();
/*  27 */     sql
/*  28 */       .append("select f_getybnd(sysdate) aae001,d.aac001 aac001,d.eac001 eac001, d.aac003 aac003, d.aae135 aae135, d.aac004 aac004,e.akc021 akc021,a.aac008 aac008,c.aab019 aab019,f.aic162 aic162");
/*  29 */     sql.append(" from Ac02 a, Ac20 b, Ab01 c, Ac01 d, Kc51 e,Ic10 f ");
/*  30 */     sql
/*  31 */       .append(" where a.aaz159 = b.aaz159 and a.aac001 = b.aac001 and b.aaz001 = c.aaz001 and a.aac001 = d.aac001 and a.aac001 = e.aac001 and a.aac001 = f.aac001 and f.aae140 in ('10','11','20') and c.aab019 in ('10', '60', '90', '91', '94', '95') and e.akc021 in ('20', '21', '22') and a.aae140 = '20' and a.eac070 in ('2','4') and b.aac031 = '4' and e.eae020 = '20' and (e.aae030 < e.aae031 or e.aae031 is null) and a.aac008 = '" + 
/*  32 */         peadto.getAac008() + "'");
/*  33 */     if (peadto.getAae135() != null && !peadto.getAae135().equals("")) {
/*  34 */       sql.append(" and d.aae135 = '" + peadto.getAae135() + "'");
/*     */     }
/*  36 */     if (peadto.getAic162() != null && !peadto.getAic162().equals("")) {
/*  37 */       sql.append(" and to_char(f.aic162,'yyyymmdd') <= '" + 
/*  38 */           peadto.getAic162() + "'");
/*     */     }
/*  40 */     if (peadto.getAab019() != null && !peadto.getAab019().equals("")) {
/*  41 */       sql.append(" and c.aab019 = '" + peadto.getAab019() + "'");
/*     */     }
/*  43 */     if (peadto.getAkc021() != null && !peadto.getAkc021().equals("")) {
/*  44 */       sql.append(" and e.akc021 = '" + peadto.getAkc021() + "'");
/*     */     }
/*     */     
/*  47 */     SQLQuery sQLQuery = sess.createSQLQuery(sql.toString());
/*  48 */     List<?> queryListold = sQLQuery.list();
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
/*  76 */     return queryListold;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Long saveList(PhyExamApplyDTO peadto) throws AppException {
/*  87 */     HBSession sess = HBUtil.getHBSession();
/*  88 */     Kct2 kct2 = new Kct2();
/*  89 */     kct2.setEkz033(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_EKZ033"))));
/*  90 */     kct2.setAac001(peadto.getAac001());
/*  91 */     kct2.setAae001(peadto.getAae001());
/*  92 */     kct2.setEkz034(new Long(
/*  93 */           DateUtil.dateToString(HBUtil.getSysdate(), "yyyyMMdd")));
/*  94 */     kct2.setEkz043(new Long(0L));
/*  95 */     kct2.setEkz044(peadto.getEkz044());
/*  96 */     kct2.setAae016("0");
/*  97 */     kct2.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/*  98 */     kct2.setAae036(HBUtil.getSysdate());
/*  99 */     if (peadto.getAkb020() != null && !peadto.getAkb020().equals("")) {
/* 100 */       kct2.setAaz107(Long.valueOf(Long.parseLong(peadto.getAkb020())));
/*     */     }
/* 102 */     sess.save(kct2);
/* 103 */     return kct2.getEkz033();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit(Long ekz033) {
/* 112 */     HBSession sess = HBUtil.getHBSession();
/* 113 */     Kct2 kct2 = sess.createQuery(
/* 114 */         "from Kct2 a where a.ekz033=:ekz033").setLong("ekz033", ekz033.longValue())
/* 115 */       .list().get(0);
/* 116 */     kct2.setAae016("1");
/* 117 */     kct2.setAae014(SysUtil.getCacheCurrentUser().getUser().getUsername());
/*     */     try {
/* 119 */       kct2.setAae015(HBUtil.getSysdate());
/* 120 */     } catch (AppException e) {
/* 121 */       e.printStackTrace();
/*     */     } 
/* 123 */     sess.update(kct2);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void unAudit(Long ekz033) {
/* 132 */     HBSession sess = HBUtil.getHBSession();
/* 133 */     Kct2 kct2 = sess.createQuery(
/* 134 */         "from Kct2 a where a.ekz033=:ekz033").setLong("ekz033", ekz033.longValue())
/* 135 */       .list().get(0);
/* 136 */     kct2.setAae016("2");
/* 137 */     kct2.setAae014(SysUtil.getCacheCurrentUser().getUser().getUsername());
/*     */     try {
/* 139 */       kct2.setAae015(HBUtil.getSysdate());
/* 140 */     } catch (AppException e) {
/* 141 */       e.printStackTrace();
/*     */     } 
/* 143 */     sess.update(kct2);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<?> queryTreatment(PhyExamApplyDTO peadto) throws AppException {
/* 154 */     HBSession sess = HBUtil.getHBSession();
/* 155 */     StringBuffer sql = new StringBuffer();
/* 156 */     sql
/* 157 */       .append("select a.ekz033,a.aae016,a.aae001,a.aac001,b.eac001,b.aac003,b.aae135,b.aac004,a.ekz044,a.aae011,a.aae036 from Kct2 a,Ac01 b where 1=1 and a.aac001=b.aac001 ");
/* 158 */     if (peadto.getAae135() != null && !peadto.getAae135().equals("")) {
/* 159 */       sql.append(" and b.aae135 = '" + peadto.getAae135() + "'");
/*     */     }
/* 161 */     if (peadto.getAac003() != null && !peadto.getAac003().equals("")) {
/* 162 */       sql.append(" and b.aac003 = '" + peadto.getAac003() + "'");
/*     */     }
/* 164 */     if (peadto.getEac001() != null && !peadto.getEac001().equals("")) {
/* 165 */       sql.append(" and b.eac001 = '" + peadto.getEac001() + "'");
/*     */     }
/* 167 */     if (peadto.getAac001() != null && !peadto.getAac001().equals("")) {
/* 168 */       sql.append(" and a.aac001 = '" + peadto.getAac001() + "'");
/*     */     }
/* 170 */     if (peadto.getAke010str() != null && !peadto.getAke010str().equals("")) {
/* 171 */       Long ake010gb = DateUtil.strDateToNum1(peadto.getAke010str());
/* 172 */       sql.append(" and to_char(a.aae036,'yyyymmdd') >= '" + ake010gb + 
/* 173 */           "'");
/*     */     } 
/* 175 */     if (peadto.getAke010end() != null && !peadto.getAke010end().equals("")) {
/* 176 */       Long ake010ed = DateUtil.strDateToNum1(peadto.getAke010end());
/* 177 */       sql.append(" and to_char(a.aae036,'yyyymmdd') <= '" + ake010ed + 
/* 178 */           "'");
/*     */     } 
/* 180 */     sql.append(" and a.aae016 = '" + peadto.getAae016() + "'");
/* 181 */     Query query = sess.createQuery(sql.toString());
/* 182 */     List<?> queryList = query.list();
/* 183 */     return queryList;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\medicalexpensesallocatemgmt\bs\PhyExamApplyBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
