/*     */ package WEB.com.insigma.siis.local.business.medicalmgmt.medicalquery;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.cardmgmt.entity.Ac90;
/*     */ import com.insigma.siis.local.business.civilmedical.entity.Hkm1;
/*     */ import com.insigma.siis.local.business.medicalmgmt.blacklistmgmt.entity.Kc51;
/*     */ import com.insigma.siis.local.business.medicalmgmt.blacklistmgmt.entity.Kc53;
/*     */ import com.insigma.siis.local.business.medicalmgmt.common.entity.Ac58;
/*     */ import com.insigma.siis.local.business.medicalmgmt.common.entity.Ac59;
/*     */ import com.insigma.siis.local.business.medicalmgmt.common.entity.Kc40;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalquery.Ac58DTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalquery.AccountCardDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalquery.AccountDetailInfoDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalquery.Kc40DTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalquery.Kc51DTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalquery.MedicalFreeDTO;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import java.text.SimpleDateFormat;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Date;
/*     */ import java.util.Iterator;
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
/*     */ public class MedicalQueryBS
/*     */   extends BSSupport
/*     */ {
/*     */   public Kc40DTO queryByYear(Long aac001, String year, String eae020) throws AppException {
/*  43 */     HBSession sess = HBUtil.getHBSession();
/*  44 */     String akc021 = null;
/*  45 */     Kc40DTO dto = new Kc40DTO();
/*  46 */     Kc40 kc40 = new Kc40();
/*  47 */     StringBuffer sql = new StringBuffer();
/*  48 */     sql.append("from Kc40 k");
/*  49 */     if (!aac001.equals("")) {
/*  50 */       sql.append(" where k.aac001 = " + aac001);
/*     */     }
/*  52 */     if (!year.equals("")) {
/*  53 */       sql.append(" and k.aae001 = '" + year + "'");
/*     */     }
/*  55 */     Query query = null;
/*  56 */     SQLQuery sQLQuery = sess.createSQLQuery(
/*  57 */         "select akc021  from kc51 where akc021='31' and to_number(substr( aae030 ,1,4 ))<=" + 
/*  58 */         year + " and aae100='1' and to_number(substr(nvl( aae031,'99999999') ,1,4 )) >= " + year + " and aac001=" + aac001);
/*     */ 
/*     */     
/*  61 */     if (sQLQuery.list().size() > 0) {
/*  62 */       akc021 = sQLQuery.list().get(0).toString();
/*     */     }
/*  64 */     String sqlzh = "select sum(ekb030+ekb031) zhzc  from ac58 k  where   1=1 ";
/*     */     
/*  66 */     if (!aac001.equals("")) {
/*  67 */       sqlzh = String.valueOf(sqlzh) + " and k.aac001 = " + aac001;
/*     */     }
/*  69 */     if (!year.equals("")) {
/*  70 */       sqlzh = String.valueOf(sqlzh) + " and k.aae001 = '" + year + "'";
/*     */     }
/*  72 */     sQLQuery = sess.createSQLQuery(
/*  73 */         sqlzh);
/*     */ 
/*     */     
/*  76 */     if (sQLQuery.list().size() > 0) {
/*  77 */       dto.setZhzc(new Double(sQLQuery.list().get(0).toString()));
/*     */     }
/*  79 */     if (!eae020.equals(""))
/*     */     {
/*     */       
/*  82 */       if (eae020.equals("20")) {
/*  83 */         sql.append(" and (k.eae020 = '20' or k.eae020 = '24')");
/*     */       } else {
/*  85 */         sql.append(" and k.eae020 = '" + eae020 + "'");
/*     */       } 
/*     */     }
/*  88 */     Query query1 = sess.createQuery(sql.toString());
/*  89 */     List<Kc40> list = query1.list();
/*  90 */     if (list.size() <= 0) {
/*  91 */       throw new AppException("鏌ヨ鏃犺褰曪紒");
/*     */     }
/*  93 */     kc40 = list.get(0);
/*     */     
/*  95 */     CopyIgnoreProperty.copy(kc40, dto);
/*  96 */     if ("31".equals(akc021)) {
/*  97 */       dto.setEae020("31");
/*     */     }
/*  99 */     return dto;
/*     */   }
/*     */ 
/*     */   
/*     */   public List<Kc51DTO> getMedicalInfo(Long aac001) throws AppException {
/* 104 */     HBSession sess = HBUtil.getHBSession();
/* 105 */     List<Kc51> list = sess.createQuery("from Kc51 k where k.aac001 = '" + aac001 + "' order by aae030 desc").list();
/* 106 */     List<Kc51DTO> ls = new ArrayList<Kc51DTO>();
/* 107 */     if (list.size() <= 0) {
/* 108 */       throw new AppException("鏌ヨ鏃犺褰?");
/*     */     }
/* 110 */     Iterator<Kc51> it = list.iterator();
/* 111 */     while (it.hasNext()) {
/* 112 */       Kc51 kc51 = new Kc51();
/* 113 */       Kc51DTO dto = new Kc51DTO();
/* 114 */       kc51 = it.next();
/* 115 */       CopyIgnoreProperty.copy(kc51, dto);
/* 116 */       kc51.getAae036();
/* 117 */       if (kc51.getAae036() != null) {
/* 118 */         dto.setAae036(DateUtil.dateToString(kc51.getAae036(), "yyyy-MM-dd"));
/*     */       }
/* 120 */       ls.add(dto);
/*     */     } 
/* 122 */     return ls;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public AccountCardDTO getAccountInfo(Long aac001) throws AppException {
/* 128 */     HBSession sess = HBUtil.getHBSession();
/* 129 */     AccountCardDTO dto = new AccountCardDTO();
/* 130 */     List<Ac90> ls = sess.createQuery("from Ac90 t where t.aac001 = '" + aac001 + "'").list();
/* 131 */     if (ls.size() <= 0 || ls.size() > 1) {
/* 132 */       throw new AppException("鏌ヨ鏃犺褰曪紒");
/*     */     }
/* 134 */     Iterator<Ac90> it = ls.iterator();
/* 135 */     while (it.hasNext()) {
/* 136 */       Ac90 ac90 = new Ac90();
/* 137 */       ac90 = it.next();
/* 138 */       CopyIgnoreProperty.copy(ac90, dto);
/*     */     } 
/*     */     
/* 141 */     return dto;
/*     */   }
/*     */   
/*     */   public Hkm1 getRescueObject(Long aac001) throws AppException {
/* 145 */     HBSession sess = HBUtil.getHBSession();
/* 146 */     Query queryhkm1 = sess.createQuery("from Hkm1 where aac001=:aac001 and AAE031>=:nowtime");
/* 147 */     SimpleDateFormat df = new SimpleDateFormat("yyyyMMdd");
/* 148 */     String str = df.format(new Date());
/* 149 */     Long nt = Long.valueOf(Long.parseLong(str));
/* 150 */     queryhkm1.setLong("nowtime", nt.longValue());
/* 151 */     queryhkm1.setLong("aac001", aac001.longValue());
/* 152 */     List<Hkm1> li_Hkm1 = queryhkm1.list();
/* 153 */     if (li_Hkm1.size() > 0)
/* 154 */       return li_Hkm1.get(0); 
/* 155 */     return null;
/*     */   }
/*     */   
/*     */   public List<Ac58> getPersonAccountInfo(Long aac001, String aae001) throws AppException {
/* 159 */     HBSession sess = HBUtil.getHBSession();
/* 160 */     StringBuffer sql = new StringBuffer();
/* 161 */     sql.append(
/* 162 */         "select\n\t\t\t    aae001 ,\n\t\t\t    eae020 ,\n\n\n\t\t\t    EKB029 -    (select   nvl( sum(nvl( EKE078,0)) ,0)  from ac59  where  aaz116=b.aaz116 and aaa097='009'  and aae001=b.aae001  )    ,\n\t\t\t    EKB028    ,\n\t\t\t    nvl((select  sum( eac144) from acn4 n where  n.aac001=b.aac001 and  substr(n.AAE030,1,4)=b.aae001 ),0)         mzyf    ,\n\t\t\t    (select  nvl( sum(nvl( aae019 ,0)) ,0)  from ac59  where  aaz116=b.aaz116 and aaa097='061'  and aae001=b.aae001 )                      sjzh     ,\n\n\t\t\t    (select   nvl( sum(nvl( EKE078,0)) ,0)  from ac59  where  aaz116=b.aaz116 and aaa097='009'  and aae001=b.aae001  )                  ydzrje  ,\n\t\t\t    EKB030   ,\n\t\t\t    EKB031   ,\n\t\t\t    EKB028   -   EKB030 dnzhye ,\n\t\t\t    EKB029  -   EKB031  lnzhye ,\n\t\t      (select   sum(nvl( ekb028+ (select   nvl( sum(nvl( EKE078,0)) ,0)  from ac59  where  aaz116=b.aaz116 and aaa097='009'  and aae001=b.aae001  ) ,0))  from ac58  a where  a.aaz116=b.aaz116  and aae001<=b.aae001   )   hjhr,\n\t\t\t    (select   sum(nvl( ekb030+ekb031 ,0))  from ac58  a where  a.aaz116=b.aaz116  and aae001<=b.aae001    )    hjzf      ,\n\n\t\t\t   EKB028+EKB029-EKB030-EKB031    aaaaaa ,  (select   nvl( sum(nvl( EKE078,0)) ,0)  from ac59  where  aaz116=b.aaz116 and aaa097='019'  and aae001=b.aae001  )  zczhje ,  (select   nvl( sum(nvl( EKE078,0)) ,0)  from ac59  where  aaz116=b.aaz116 and aaa097='107'  and aae001=b.aae001  )  qtzhje ,  b.aae140 ,EKE132    from ac58 b where aae100='1' ");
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
/* 187 */     if (!aac001.equals("")) {
/* 188 */       sql.append("  and  b.aac001 = '" + aac001 + "'");
/*     */     }
/* 190 */     if (!aae001.equals("")) {
/* 191 */       sql.append(" and b.aae001 = '" + aae001 + "'");
/*     */     }
/*     */     
/* 194 */     sql.append("  order by    aaz116 ");
/* 195 */     SQLQuery sQLQuery = sess.createSQLQuery(sql.toString());
/* 196 */     List<Ac58> queryList = sQLQuery.list();
/* 197 */     if (queryList.size() <= 0) {
/* 198 */       throw new AppException("鏌ヨ鏃犺褰曪紒");
/*     */     }
/* 200 */     return queryList;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public List<Ac59> getAccountDetailInfo(AccountDetailInfoDTO dto) throws AppException {
/* 206 */     HBSession sess = HBUtil.getHBSession();
/* 207 */     StringBuffer sql = new StringBuffer();
/* 208 */     sql.append("select t.aac001,t.aae001,t.aae140,t.aaa097,t.aae019,t.eke078,t.eke011,t.eke012,t.eke076,t.eke077,t.aae011,to_char(t.aae036,'yyyy-MM-dd hh24:mi:ss'),t.aae013 from ac59 t ");
/*     */     
/* 210 */     if (!dto.getAac001().equals("")) {
/* 211 */       sql.append(" where t.aac001 = '" + dto.getAac001() + "'");
/*     */     }
/* 213 */     if (!dto.getAae001().equals("")) {
/* 214 */       sql.append(" and t.aae001 = '" + dto.getAae001() + "'");
/*     */     }
/* 216 */     if (dto.getAae036beg() != null) {
/* 217 */       sql.append(" and to_char(t.aae036,'yyyymmdd') >= '" + dto.getAae036beg() + "'");
/*     */     }
/* 219 */     if (dto.getAae036end() != null) {
/* 220 */       sql.append(" and to_char(t.aae036,'yyyymmdd') <= '" + dto.getAae036end() + "' ");
/*     */     }
/* 222 */     sql.append(" order by aae036 desc ");
/* 223 */     SQLQuery sQLQuery = sess.createSQLQuery(sql.toString());
/* 224 */     List<Ac59> queryList = sQLQuery.list();
/* 225 */     if (queryList.size() <= 0) {
/* 226 */       throw new AppException("鏌ヨ鏃犺褰曪紒");
/*     */     }
/* 228 */     return queryList;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public List<Kc53> getBlacklistInfo(Long aac001) throws AppException {
/* 234 */     HBSession sess = HBUtil.getHBSession();
/* 235 */     StringBuffer sql = new StringBuffer();
/* 236 */     sql.append("select t.eae020,t.eaz025,to_char(t.eaa033,'yyyy-MM-dd'),to_char(t.eaa034,'yyyy-MM-dd'),t.eaz026,t.aae011,to_char(t.aae036,'yyyy-MM-dd hh:mm:ss'),t.aae014,t.aae015,t.aae016 from kc53 t ");
/*     */     
/* 238 */     if (!aac001.equals("")) {
/* 239 */       sql.append(" where t.aac001 = '" + aac001 + "'");
/*     */     }
/* 241 */     sql.append(" order by aae036 desc");
/* 242 */     SQLQuery sQLQuery = sess.createSQLQuery(sql.toString());
/* 243 */     List<Kc53> queryList = sQLQuery.list();
/* 244 */     if (queryList.size() <= 0) {
/* 245 */       throw new AppException("鏌ヨ鏃犺褰曪紒");
/*     */     }
/* 247 */     return queryList;
/*     */   }
/*     */ 
/*     */   
/*     */   public List<?> getMedicalFreeInfo(MedicalFreeDTO dto) throws AppException {
/* 252 */     HBSession sess = HBUtil.getHBSession();
/* 253 */     StringBuffer sql = new StringBuffer();
/* 254 */     sql.append("select b.aae044,a.aka030,a.aka130,a.aaz216,a.aae030,a.aae031,b.ekc005,a.akc264,a.elc007,a.ekb065,a.ekb066,a.akb067,a.ake038,a.ake039,a.ake029,ake035,a.ake026,a.eke024,a.ake043,a.ake032,a.aae283 from Kc25 a,kc29 b where a.aaz217=b.aaz217");
/*     */     
/* 256 */     if (!dto.getAac001().equals("")) {
/* 257 */       sql.append(" and a.aac001 = '" + dto.getAac001() + "'");
/*     */     }
/* 259 */     if (!dto.getEke054().equals("")) {
/* 260 */       sql.append(" and a.eke054 = '" + dto.getEke054() + "'");
/*     */     }
/* 262 */     if (dto.getAke010end() != null) {
/* 263 */       sql.append(" and a.ake010 <= '" + dto.getAke010end() + "'");
/*     */     }
/* 265 */     if (dto.getAke010beg() != null) {
/* 266 */       sql.append(" and '" + dto.getAke010beg() + "' >=a.ake010");
/*     */     }
/* 268 */     if (!dto.getAka078().equals("")) {
/* 269 */       sql.append(" and b.aka078 = '" + dto.getAka078() + "'");
/*     */     }
/* 271 */     if (!dto.getAka030().equals("")) {
/* 272 */       sql.append(" and a.aka030 = '" + dto.getAka030() + "'");
/*     */     }
/* 274 */     if (!dto.getEke0201().equals("")) {
/* 275 */       sql.append(" and a.eae020 = '" + dto.getEke0201() + "'");
/*     */     }
/* 277 */     sql.append(" order by a.akc194 desc");
/* 278 */     SQLQuery sQLQuery = sess.createSQLQuery(sql.toString());
/* 279 */     List<?> queryList = sQLQuery.list();
/* 280 */     return queryList;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Ac58DTO getAccountSum(Long aac001) throws AppException {
/* 291 */     Ac58DTO dto = new Ac58DTO();
/* 292 */     double sum = 0.0D;
/* 293 */     HBSession sess = HBUtil.getHBSession();
/* 294 */     StringBuffer sql = new StringBuffer();
/* 295 */     sql.append("from Ac58 where  aae100='1' and aac001=" + aac001 + " and aae001='" + DateUtil.sysDateToNum().toString().substring(0, 4) + "' ");
/* 296 */     List<Ac58> list = sess.createQuery(sql.toString()).list();
/* 297 */     Ac58 ac58 = null;
/* 298 */     for (int j = 0; j < list.size(); j++) {
/* 299 */       ac58 = list.get(j);
/* 300 */       sum = sum + ac58.getEkb028().doubleValue() + ac58.getEkb029().doubleValue() - ac58.getEkb030().doubleValue() - ac58.getEkb031().doubleValue();
/*     */     } 
/* 302 */     dto.setSum(Double.valueOf(sum));
/* 303 */     return dto;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\medicalquery\MedicalQueryBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
