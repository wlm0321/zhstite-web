/*     */ package WEB.com.insigma.siis.local.business.medicalmgmt.medicalorganizationmgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalorganizationmgmt.bs.MedOrgMgmtDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalorganizationmgmt.entity.Kb01;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalorganizationmgmt.entity.Kf04;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalorganizationmgmt.entity.Kz01;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalorganizationmgmt.entity.Kz21;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalorganizationmgmt.entity.Kz24;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Vector;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ public class MedOrgMgmtBS
/*     */   extends BSSupport
/*     */ {
/*     */   public List<Kb01> query(MedOrgMgmtDTO momdto) {
/*  37 */     StringBuffer sql = new StringBuffer();
/*  38 */     sql.append("from Kb01 a where 1=1");
/*  39 */     if (momdto.getAkb020() != null && !momdto.getAkb020().equals("")) {
/*  40 */       sql.append(" and a.akb020 like '%" + momdto.getAkb020() + "%'");
/*     */     }
/*  42 */     if (momdto.getAae044() != null && !momdto.getAae044().equals("")) {
/*  43 */       sql.append(" and a.aae044 like '%" + momdto.getAae044() + "%'");
/*     */     }
/*  45 */     if (momdto.getAka101() != null && !momdto.getAka101().equals("")) {
/*  46 */       sql.append(" and a.aka101 = '" + momdto.getAka101() + "'");
/*     */     }
/*  48 */     if (momdto.getAkb023() != null && !momdto.getAkb023().equals("")) {
/*  49 */       sql.append(" and a.akb023 = '" + momdto.getAkb023() + "'");
/*     */     }
/*  51 */     if (momdto.getAkb022() != null && !momdto.getAkb022().equals("")) {
/*  52 */       sql.append(" and a.akb022 = '" + momdto.getAkb022() + "'");
/*     */     }
/*  54 */     if (momdto.getAkb024() != null && !momdto.getAkb024().equals("")) {
/*  55 */       sql.append(" and a.akb024 = '" + momdto.getAkb024() + "'");
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*  60 */     HBSession sess = HBUtil.getHBSession();
/*  61 */     Query query = sess.createQuery(sql.toString());
/*  62 */     List<Kb01> list = query.list();
/*  63 */     return list;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<Kf04> getPersonTypeInfo() throws AppException {
/*  71 */     HBSession sess = HBUtil.getHBSession();
/*  72 */     List<Kf04> list = sess.createQuery("select k.eae020,k.aaa138,k.ekf006,k.aae100,k.akb020,k.aae030,k.aaz109 from Kf04 k where k.aaz107 = '33040032001' and eae020 not in('24','29') order by aaa138").list();
/*  73 */     if (list.isEmpty()) {
/*  74 */       throw new AppException("鏌ヨ鏃犺褰?);
/*     */     }
/*  76 */     return list;
/*     */   }
/*     */ 
/*     */   
/*     */   public List<Kf04> findPersonTypeInfo(Long aaz107) throws AppException {
/*  81 */     HBSession sess = HBUtil.getHBSession();
/*  82 */     List<Kf04> list = sess.createQuery("select k.eae020,k.aaa138,k.ekf006,k.aae100,k.akb020,k.aae030,k.aaz109 from Kf04 k where k.aaz107 = '" + aaz107 + "' and eae020 not in('24','29') order by aaa138").list();
/*  83 */     if (list.isEmpty()) {
/*  84 */       throw new AppException("鏌ヨ鏃犺褰?);
/*     */     }
/*  86 */     return list;
/*     */   }
/*     */ 
/*     */   
/*     */   public MedOrgMgmtDTO getAaz107(String akb020) throws AppException {
/*  91 */     HBSession sess = HBUtil.getHBSession();
/*  92 */     MedOrgMgmtDTO dto = new MedOrgMgmtDTO();
/*  93 */     SQLQuery sQLQuery = sess.createSQLQuery("select nvl(count(akb020),0) from Kb01 where akb020 ='" + akb020 + "'");
/*  94 */     long max = Long.valueOf(String.valueOf(sQLQuery.list().get(0))).longValue();
/*  95 */     if (max == 0L) {
/*  96 */       dto.setFlag(String.valueOf(max));
/*  97 */       return dto;
/*     */     } 
/*  99 */     dto.setFlag("璇ュ尰闄㈢紪鐮佷互瀛樺湪锛?);
/* 100 */     return dto;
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
/*     */   public void save(MedOrgMgmtDTO momdto) throws AppException {
/* 112 */     HBSession sess = HBUtil.getHBSession();
/* 113 */     String aaz106 = HBUtil.getSequence("SQ_AAZ216");
/* 114 */     if (momdto.getAaz107() == null) {
/* 115 */       Kz21 kz21 = new Kz21();
/* 116 */       CopyIgnoreProperty.copy(momdto, kz21);
/* 117 */       kz21.setAaz107(Long.valueOf(Long.parseLong(momdto.getAkb020())));
/* 118 */       if (!momdto.getAab301().equals("") && momdto.getAab301() != null) {
/* 119 */         kz21.setAaa027(momdto.getAab301());
/*     */       } else {
/* 121 */         kz21.setAaa027(momdto.getAaa027());
/*     */       } 
/* 123 */       if (kz21.getAkf003() == null) {
/* 124 */         kz21.setAkf003(" ");
/*     */       }
/* 126 */       kz21.setEkf003("2");
/* 127 */       kz21.setAae140("20");
/* 128 */       kz21.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 129 */       kz21.setAae036(HBUtil.getSysdate());
/* 130 */       kz21.setAae016("0");
/* 131 */       kz21.setEkf001("1");
/* 132 */       kz21.setAae100(momdto.getAae100());
/* 133 */       kz21.setAaz106(Long.valueOf(Long.parseLong(aaz106)));
/* 134 */       kz21.setAke016(momdto.getAke016());
/* 135 */       kz21.setAae0131(momdto.getAae0131());
/* 136 */       sess.save(kz21);
/* 137 */       HBSession session = HBUtil.getHBSession();
/* 138 */       CommonQueryBS query_person = new CommonQueryBS();
/* 139 */       query_person.setConnection(session.connection());
/* 140 */       String sql2 = "select aaa103 from Aa10_yd where aaa100='AAZ107' and aaa103='" + kz21.getAaz107() + "'";
/* 141 */       query_person.setQuerySQL(sql2);
/* 142 */       Vector<?> vector_person = query_person.query();
/* 143 */       Iterator<?> iterator_person = vector_person.iterator();
/* 144 */       if (!iterator_person.hasNext() && kz21.getAkb022().equals("5")) {
/* 145 */         String sql = " insert into Aa10_yd(aaa100,aaa101,aaa103,aaa104) values( 'AAZ107','鍖荤枟鏈烘瀯缂栫爜','" + kz21.getAaz107() + "'" + "," + "'" + kz21.getAae044() + "'" + ")";
/* 146 */         HBUtil.executeUpdate(sql.toString());
/*     */       } 
/* 148 */       JSONArray jList = JSONArray.fromObject(momdto.getGrid1Data());
/* 149 */       for (int i = 0; i < jList.size(); i++) {
/* 150 */         JSONObject jo = jList.getJSONObject(i);
/* 151 */         Kz24 kz24 = new Kz24();
/* 152 */         kz24.setAaz106(Long.valueOf(Long.parseLong(aaz106)));
/* 153 */         kz24.setAaz109(Long.valueOf(Long.parseLong(HBUtil.getSequence("sq_aaz109"))));
/* 154 */         kz24.setEkf006(jList.getJSONObject(i).getString("ekf006"));
/* 155 */         kz24.setAkb020(momdto.getAkb020());
/* 156 */         kz24.setAaz107(Long.valueOf(momdto.getAkb020()));
/* 157 */         kz24.setAae030(Long.valueOf(jList.getJSONObject(i).getLong("aae030")));
/* 158 */         if (jo.getBoolean("check")) {
/* 159 */           kz24.setAae100("1");
/*     */         } else {
/* 161 */           kz24.setAae100("0");
/*     */         } 
/* 163 */         String eae020 = jList.getJSONObject(i).getString("eae020");
/* 164 */         String aaa138 = jList.getJSONObject(i).getString("aaa138");
/* 165 */         if ("20".equals(eae020) && !"30".equals(aaa138)) {
/*     */           
/* 167 */           kz24.setEae020(eae020);
/* 168 */           kz24.setAaa138(jList.getJSONObject(i).getString("aaa138"));
/* 169 */           sess.save(kz24);
/*     */           
/* 171 */           Kz24 kf041 = new Kz24();
/* 172 */           CopyIgnoreProperty.copy(kz24, kf041);
/* 173 */           kf041.setEae020("24");
/* 174 */           kf041.setAaz109(Long.valueOf(Long.parseLong(HBUtil.getSequence("sq_aaz109"))));
/* 175 */           sess.save(kf041);
/*     */           
/* 177 */           Kz24 kf042 = new Kz24();
/* 178 */           CopyIgnoreProperty.copy(kz24, kf042);
/* 179 */           kf042.setEae020("29");
/* 180 */           kf042.setAaa138("50");
/* 181 */           kf042.setAaz109(Long.valueOf(Long.parseLong(HBUtil.getSequence("sq_aaz109"))));
/* 182 */           sess.save(kf042);
/*     */         } else {
/*     */           
/* 185 */           kz24.setEae020(jList.getJSONObject(i).getString("eae020"));
/* 186 */           kz24.setAaa138(jList.getJSONObject(i).getString("aaa138"));
/* 187 */           sess.save(kz24);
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
/*     */         }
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
/*     */       }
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
/*     */     }
/*     */     else {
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
/* 264 */       String count = sess.createSQLQuery("select count(*) from kz21 where aaz107=" + momdto.getAaz107() + " and aae016='0' ").uniqueResult().toString();
/* 265 */       if (count.equals("1")) {
/* 266 */         throw new AppException("璇ユ満鏋勫凡鏈夋湭瀹℃牳璁板綍,璇峰厛瀹℃牳鍘熺邯褰?);
/*     */       }
/* 268 */       Kb01 kb01_new = (Kb01)sess.get(Kb01.class, momdto.getAaz107());
/* 269 */       Kz21 kz21_new = new Kz21();
/* 270 */       CopyIgnoreProperty.copy(momdto, kz21_new);
/*     */ 
/*     */       
/* 273 */       kz21_new.setAae008(kb01_new.getAae008());
/* 274 */       kz21_new.setAae009(kb01_new.getAae009());
/* 275 */       kz21_new.setAae010(kb01_new.getAae010());
/* 276 */       kz21_new.setAae140(kb01_new.getAae140());
/* 277 */       kz21_new.setEkf001(kb01_new.getEkf001());
/* 278 */       kz21_new.setEkf003(kb01_new.getEkf003());
/* 279 */       kz21_new.setAkb027(kb01_new.getAkb027());
/* 280 */       if (!momdto.getAab301().equals("") && momdto.getAab301() != null) {
/* 281 */         kz21_new.setAaa027(momdto.getAab301());
/*     */       }
/* 283 */       if (momdto.getAae013() == null || "".equals(momdto.getAae013())) {
/* 284 */         kz21_new.setAae013("");
/*     */       }
/* 286 */       if (momdto.getEkf005() == null || "".equals(momdto.getEkf005())) {
/* 287 */         kz21_new.setEkf005("");
/*     */       }
/* 289 */       kz21_new.setAaz106(Long.valueOf(Long.parseLong(aaz106)));
/* 290 */       kz21_new.setAae036(HBUtil.getSysdate());
/* 291 */       kz21_new.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 292 */       kz21_new.setAae016("0");
/* 293 */       kz21_new.setAae014("");
/* 294 */       kz21_new.setAae015(null);
/* 295 */       kz21_new.setAke016(momdto.getAke016());
/* 296 */       kz21_new.setAae0131(momdto.getAae0131());
/* 297 */       kz21_new.setGaa001(momdto.getGaa001());
/* 298 */       sess.save(kz21_new);
/*     */       
/* 300 */       String aae100 = null;
/* 301 */       JSONArray jList = JSONArray.fromObject(momdto.getGrid1Data());
/* 302 */       for (int i = 0; i < jList.size(); i++) {
/* 303 */         JSONObject jo = jList.getJSONObject(i);
/* 304 */         Kf04 kf04 = new Kf04();
/* 305 */         kf04 = (Kf04)sess.load(Kf04.class, Long.valueOf(jList.getJSONObject(i).getLong("aaz109")));
/* 306 */         Kz24 kz24 = new Kz24();
/* 307 */         List<Kf04> kf04list = null;
/* 308 */         if (jo.getBoolean("check")) {
/* 309 */           aae100 = "1";
/*     */         } else {
/* 311 */           aae100 = "0";
/*     */         } 
/* 313 */         CopyIgnoreProperty.copy(kf04, kz24);
/* 314 */         kz24.setAae100(aae100);
/* 315 */         kz24.setAaz106(Long.valueOf(Long.parseLong(aaz106)));
/* 316 */         kz24.setAaz109(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ109"))));
/* 317 */         sess.save(kz24);
/*     */         
/* 319 */         if ("20".equals(kf04.getEae020()) && !"30".equals(kf04.getAaa138())) {
/* 320 */           kf04list = sess.createQuery("from Kf04 k where k.aaz107 = " + momdto.getAaz107() + " and k.ekf006='" + kf04.getEkf006() + "' and eae020 in('24','29')").list();
/*     */           
/* 322 */           for (int j = 0; j < kf04list.size(); j++) {
/* 323 */             Kf04 kf041 = new Kf04();
/* 324 */             Kz24 kz241 = new Kz24();
/* 325 */             kf041 = kf04list.get(j);
/* 326 */             CopyIgnoreProperty.copy(kf041, kz241);
/* 327 */             kz241.setAae100(aae100);
/* 328 */             kz241.setAaz106(Long.valueOf(Long.parseLong(aaz106)));
/* 329 */             kz241.setAaz109(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ109"))));
/* 330 */             sess.save(kz241);
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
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
/*     */   public void stopMed(Long aaz107) {
/* 526 */     HBSession sess = HBUtil.getHBSession();
/* 527 */     Kb01 kb01 = (Kb01)sess.load(Kb01.class, aaz107);
/* 528 */     kb01.setAaa162("0");
/* 529 */     sess.update(kb01);
/*     */   }
/*     */   public void doNew(Long aaz107) {
/* 532 */     HBSession sess = HBUtil.getHBSession();
/* 533 */     Kb01 kb01 = (Kb01)sess.load(Kb01.class, aaz107);
/* 534 */     kb01.setAaa162("1");
/* 535 */     sess.update(kb01);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Kz01 getKz01(Long aaz107) {
/* 544 */     StringBuffer sql = new StringBuffer();
/* 545 */     sql.append("from Kz01 a where 1=1");
/* 546 */     sql.append(" and a.aaz107 = " + aaz107);
/* 547 */     HBSession sess = HBUtil.getHBSession();
/* 548 */     Query query = sess.createQuery(sql.toString());
/* 549 */     List<Kz01> list = query.list();
/* 550 */     return list.get(0);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void modifyMed(MedOrgMgmtDTO momdto) throws AppException {
/* 558 */     HBSession sess = HBUtil.getHBSession();
/* 559 */     Kb01 kb01_new = (Kb01)sess.load(Kb01.class, momdto.getAaz107());
/* 560 */     CopyIgnoreProperty.copy(momdto, kb01_new);
/* 561 */     if (momdto.getEkf005() == null || "".equals(momdto.getEkf005())) {
/* 562 */       kb01_new.setEkf005("");
/*     */     }
/* 564 */     sess.update(kb01_new);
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
/*     */   public List<Kf04> queryKf04(MedOrgMgmtDTO momdto) {
/* 692 */     StringBuffer sql = new StringBuffer();
/* 693 */     sql.append("from Kf04 a where 1=1");
/* 694 */     sql.append(" and a.aaz107 = " + momdto.getAaz107());
/* 695 */     HBSession sess = HBUtil.getHBSession();
/* 696 */     Query query = sess.createQuery(sql.toString());
/* 697 */     List<Kf04> list = query.list();
/* 698 */     return list;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\medicalorganizationmgmt\bs\MedOrgMgmtBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
