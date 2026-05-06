/*     */ package WEB.com.insigma.siis.local.business.archivesmgmt.comm.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.comm.CodeManager;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.accountmanage.bs.AccountBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ab02;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac02;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac25;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.InsuranceRelationDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.InsuranceRelationInterFace;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.entity.Eb02;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.business.common.bs.YearCal;
/*     */ import com.insigma.siis.local.business.common.entity.Ea30;
/*     */ import com.insigma.siis.local.business.common.entity.Ea31;
/*     */ import com.insigma.siis.local.business.medicalmgmt.common.bs.MedicalAccountBS;
/*     */ import com.insigma.siis.local.business.unemployment.bs.UnemploymentBS;
/*     */ import com.insigma.siis.local.module.fundcollection.FillMedYear.FillMedDTO;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insurereg.Ac02DTO;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insurereg.Ac20DTO;
/*     */ import com.insigma.siis.local.util.CopyEventBeanExtends;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.insigma.siis.local.util.KeyAndValueDTO;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import java.sql.Connection;
/*     */ import java.sql.Date;
/*     */ import java.sql.PreparedStatement;
/*     */ import java.sql.SQLException;
/*     */ import java.sql.Timestamp;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Date;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Vector;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ArchivesPublicBS
/*     */   extends BSSupport
/*     */ {
/*     */   public final void insuredRelationMaintain(List<? super Ac02DTO> list, String eac066, InsuranceRelationInterFace face) throws AppException {
/*  65 */     if (list == null || list.size() < 1)
/*     */       return; 
/*  67 */     InsuranceRelationDTO dto = new InsuranceRelationDTO();
/*  68 */     dto.setAc02(list);
/*  69 */     KeyAndValueDTO<List<Ac02DTO>, List<Ac20DTO>> kandvdto = face.Relation(dto, eac066);
/*  70 */     List<Ac02DTO> list_old = (List<Ac02DTO>)kandvdto.getKey();
/*  71 */     HBSession session = HBUtil.getHBSession();
/*  72 */     Connection connection = null;
/*  73 */     PreparedStatement statementdelete = null;
/*  74 */     PreparedStatement statementinsert = null;
/*  75 */     String deleteSql = "delete from Ac02 where aaz159 = ?";
/*  76 */     String insertSql = "insert into Ac02(aaz159,aaz308,eaz132,aaa027,aac001,aae140,aae030,aic001,aac033,aae206,eac070,aac008,aab050,eac115,aae011,aae036,prseno,eac086,aae002) values(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
/*     */ 
/*     */ 
/*     */     
/*  80 */     CommonQueryBS common = new CommonQueryBS();
/*     */     try {
/*  82 */       connection = session.connection();
/*  83 */       connection.setAutoCommit(false);
/*  84 */       statementdelete = common.getPreparedStatement(connection, deleteSql);
/*  85 */       statementinsert = common.getPreparedStatement(connection, insertSql);
/*  86 */       if (list_old != null && list_old.size() > 0) {
/*  87 */         for (int j = 0; j < list_old.size(); j++) {
/*  88 */           Ea30 ea30 = new Ea30();
/*  89 */           CopyEventBeanExtends.copy(list_old.get(j), ea30);
/*  90 */           ea30.setEac124(Long.valueOf(HBUtil.getSequence("SQ_EAC124")));
/*  91 */           ea30.setAae031(((Ac02DTO)list_old.get(j)).getAae031());
/*  92 */           session.save(ea30);
/*  93 */           statementdelete.setLong(1, ((Ac02DTO)list_old.get(j)).getAaz159().longValue());
/*  94 */           statementdelete.addBatch();
/*     */         } 
/*     */       }
/*  97 */       session.flush();
/*  98 */       Long aae206 = (new SysCal()).getOpym();
/*  99 */       for (int i = 0; i < list.size(); i++) {
/* 100 */         Ac02DTO ac02 = list.get(i);
/* 101 */         statementinsert.setObject(1, ac02.getAaz159());
/* 102 */         statementinsert.setObject(2, ac02.getAaz308());
/* 103 */         statementinsert.setObject(3, ac02.getEaz132());
/* 104 */         statementinsert.setObject(4, ac02.getAaa027());
/* 105 */         statementinsert.setObject(5, ac02.getAac001());
/* 106 */         statementinsert.setObject(6, ac02.getAae140());
/* 107 */         statementinsert.setObject(7, ac02.getAae031());
/* 108 */         statementinsert.setObject(8, ac02.getAic001());
/* 109 */         statementinsert.setObject(9, ac02.getAac033());
/* 110 */         statementinsert.setObject(10, ac02.getAae206());
/* 111 */         statementinsert.setObject(11, ac02.getEac070());
/* 112 */         statementinsert.setObject(12, ac02.getAac008());
/* 113 */         statementinsert.setObject(13, ac02.getAab050());
/* 114 */         if (ac02.getEac115() == null) {
/* 115 */           statementinsert.setDate(14, (Date)null);
/*     */         } else {
/* 117 */           statementinsert.setDate(14, DateUtil.getSqlDate(ac02.getEac115()));
/*     */         } 
/* 119 */         statementinsert.setObject(15, ac02.getAae011());
/* 120 */         statementinsert.setTimestamp(16, new Timestamp(ac02.getAae036().getTime()));
/* 121 */         statementinsert.setObject(17, Long.valueOf(0L));
/* 122 */         statementinsert.setObject(18, ac02.getEac086());
/* 123 */         statementinsert.setObject(19, aae206);
/* 124 */         statementinsert.addBatch();
/* 125 */         if ("1".equalsIgnoreCase(ac02.getEaz132()) && 
/* 126 */           "1".equalsIgnoreCase(ac02.getEac086()) && 
/* 127 */           "1".equalsIgnoreCase(ac02.getAac008()) && !"21".equalsIgnoreCase(ac02.getAae140())) {
/* 128 */           if (ac02.getAae206() == null)
/* 129 */             ac02.setAae206(aae206); 
/* 130 */           AccountBS.createAccount((Ac02)ac02);
/*     */         } 
/* 132 */         if (("1".equalsIgnoreCase(ac02.getEaz132()) && 
/* 133 */           "4".equalsIgnoreCase(ac02.getAac008()) && ac02.getAae140().startsWith("1") && "1".equalsIgnoreCase(ac02.getEac086())) || ("4".equalsIgnoreCase(ac02.getEaz132()) && "1".equalsIgnoreCase(ac02.getEac070()) && ac02.getAae140().startsWith("1") && "1".equalsIgnoreCase(ac02.getEac086())))
/* 134 */           AccountBS.accountBalanceacCrual(ac02.getAaz159(), Long.valueOf(String.valueOf(ac02.getAae031()).substring(0, 6)), ((Ac02DTO)list.get(i)).getEac040()); 
/*     */       } 
/* 136 */       session.flush();
/* 137 */       statementdelete.executeBatch();
/* 138 */       statementinsert.executeBatch();
/* 139 */     } catch (SQLException e) {
/* 140 */       common.isColse();
/* 141 */       throw new AppException("", e);
/*     */     } finally {
/* 143 */       common.isColse();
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
/*     */   public final void entrustRelationMaintain(List<? super Ac20DTO> list, String eac066, InsuranceRelationInterFace face) throws AppException {
/* 158 */     if (list == null || list.size() < 1)
/*     */       return; 
/* 160 */     InsuranceRelationDTO dto = new InsuranceRelationDTO();
/* 161 */     dto.setAc20(list);
/* 162 */     KeyAndValueDTO<List<Ac02DTO>, List<Ac20DTO>> kandvdto = face.Relation(dto, eac066);
/* 163 */     List<Ac20DTO> list_old = (List<Ac20DTO>)kandvdto.getValue();
/* 164 */     HBSession session = HBUtil.getHBSession();
/* 165 */     Connection connection = null;
/* 166 */     PreparedStatement statementdelete = null;
/* 167 */     PreparedStatement statementinsert = null;
/* 168 */     String deleteSql = "delete from Ac20 where aaz157 = ?";
/* 169 */     String insertSql = "insert into Ac20(aaz157,aaz159,aaz308,eaz132,aaa027,aaz001,aac001,aae140,eac066,aac013,aaz289,aab033,aae030,aic020,aae300,aac031,aae011,aae036,prseno,ezd001,aae002) values(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
/*     */ 
/*     */ 
/*     */     
/* 173 */     CommonQueryBS common = new CommonQueryBS();
/*     */     try {
/* 175 */       connection = session.connection();
/* 176 */       connection.setAutoCommit(false);
/* 177 */       statementdelete = common.getPreparedStatement(connection, deleteSql);
/* 178 */       statementinsert = common.getPreparedStatement(connection, insertSql);
/* 179 */       if (list_old != null && list_old.size() > 0) {
/* 180 */         for (int j = 0; j < list_old.size(); j++) {
/* 181 */           Ea31 ea31 = new Ea31();
/* 182 */           CopyEventBeanExtends.copy(list_old.get(j), ea31);
/* 183 */           ea31.setEac123(Long.valueOf(HBUtil.getSequence("SQ_EAC123")));
/* 184 */           ea31.setAae031(((Ac20DTO)list_old.get(j)).getAae031());
/* 185 */           if (ea31.getAae031() == null || ea31.getAae031().toString().equals("")) {
/* 186 */             ea31.setAae031(Long.valueOf(Long.parseLong(DateUtil.dateToCompactString(new Date()))));
/*     */           }
/* 188 */           session.save(ea31);
/* 189 */           statementdelete.setLong(1, ((Ac20DTO)list_old.get(j)).getAaz157().longValue());
/* 190 */           statementdelete.addBatch();
/* 191 */           statementdelete.executeBatch();
/* 192 */           session.flush();
/*     */         } 
/*     */       }
/*     */ 
/*     */       
/* 197 */       session.flush();
/* 198 */       UnemploymentBS ubs = new UnemploymentBS();
/* 199 */       Long aae206 = (new SysCal()).getOpym();
/* 200 */       for (int i = 0; i < list.size(); i++) {
/* 201 */         Ac20DTO ac20 = list.get(i);
/* 202 */         statementinsert.setObject(1, ac20.getAaz157());
/* 203 */         statementinsert.setObject(2, ac20.getAaz159());
/* 204 */         statementinsert.setObject(3, ac20.getAaz308());
/* 205 */         statementinsert.setObject(4, ac20.getEaz132());
/* 206 */         statementinsert.setObject(5, ac20.getAaa027());
/* 207 */         statementinsert.setObject(6, ac20.getAaz001());
/* 208 */         statementinsert.setObject(7, ac20.getAac001());
/* 209 */         statementinsert.setObject(8, ac20.getAae140());
/* 210 */         statementinsert.setObject(9, ac20.getEac066());
/* 211 */         statementinsert.setObject(10, ac20.getAac013());
/* 212 */         statementinsert.setObject(11, ac20.getAaz289());
/* 213 */         statementinsert.setObject(12, ac20.getAab033());
/* 214 */         statementinsert.setObject(13, (ac20.getAae031() == null) ? aae206 : ac20.getAae031());
/* 215 */         statementinsert.setObject(14, ac20.getAic020());
/* 216 */         statementinsert.setObject(15, ac20.getAae300());
/* 217 */         statementinsert.setObject(16, ac20.getAac031());
/* 218 */         statementinsert.setObject(17, ac20.getAae011());
/* 219 */         statementinsert.setTimestamp(18, new Timestamp(ac20.getAae036().getTime()));
/* 220 */         statementinsert.setObject(19, Long.valueOf(0L));
/* 221 */         statementinsert.setObject(20, ac20.getEzd001());
/* 222 */         statementinsert.setObject(21, aae206);
/* 223 */         statementinsert.setObject(21, aae206);
/* 224 */         statementinsert.addBatch();
/* 225 */         if ("1".equalsIgnoreCase(ac20.getEaz132()) && ac20.getAae140().equalsIgnoreCase("20") && 
/* 226 */           "1".equalsIgnoreCase(ac20.getAac031())) {
/* 227 */           YearCal year = new YearCal();
/* 228 */           Long aae001 = year.getYear("20", (new SysCal()).getOpym());
/* 229 */           MedicalAccountBS.initMeAccuInfo(aae001, ac20.getAac001(), ac20.getAaz159(), ac20.getEzd001());
/*     */         } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 236 */         if (ac20.getAae140().equalsIgnoreCase("20")) {
/* 237 */           getchanghu(ac20.getAac001().toString(), ac20.getAaz001(), ac20.getAac031());
/*     */         }
/* 239 */         statementinsert.executeBatch();
/* 240 */         session.flush();
/*     */ 
/*     */       
/*     */       }
/*     */ 
/*     */     
/*     */     }
/* 247 */     catch (SQLException e) {
/* 248 */       common.isColse();
/* 249 */       throw new AppException("", e);
/*     */     } finally {
/* 251 */       common.isColse();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private KeyAndValueDTO<List<? super Ab02>, List<? super Ab02>> getHistoryUnit(List<? super Ab02> list, HBSession session) throws AppException {
/* 261 */     List<Long> list_aaz001 = new ArrayList<Long>();
/* 262 */     List<String> list_aae140 = new ArrayList<String>();
/* 263 */     List<String> list_ezd001 = new ArrayList<String>();
/* 264 */     for (int i = 0; i < list.size(); i++) {
/* 265 */       Ab02 ab02 = new Ab02();
/* 266 */       ab02 = list.get(i);
/* 267 */       if (!list_aaz001.contains(ab02.getAaz001()))
/* 268 */         list_aaz001.add(ab02.getAaz001()); 
/* 269 */       if (!list_aae140.contains(ab02.getAae140()))
/* 270 */         list_aae140.add(ab02.getAae140()); 
/* 271 */       if (!list_ezd001.contains(ab02.getEzd001()))
/* 272 */         list_ezd001.add(ab02.getEzd001()); 
/*     */     } 
/* 274 */     Query query = session.createQuery("from Ab02 where aaz001 in (:aaz001) and aae140 in (:aae140) and ezd001 in (:ezd001)");
/* 275 */     query.setParameterList("aaz001", list_aaz001);
/* 276 */     query.setParameterList("aae140", list_aae140);
/* 277 */     query.setParameterList("ezd001", list_ezd001);
/* 278 */     List<Ab02> list_temp = query.list();
/* 279 */     return checkUnit(list, list_temp);
/*     */   }
/*     */   
/*     */   private KeyAndValueDTO<List<? super Ab02>, List<? super Ab02>> checkUnit(List<? super Ab02> list, List<? super Ab02> old_list) throws AppException {
/* 283 */     KeyAndValueDTO<List<? super Ab02>, List<? super Ab02>> dto = new KeyAndValueDTO();
/* 284 */     List<Ab02> list_old = new ArrayList<Ab02>();
/* 285 */     if (old_list == null || old_list.size() < 0) {
/* 286 */       dto.setKey(list);
/* 287 */       dto.setValue(list_old);
/* 288 */       return dto;
/*     */     } 
/* 290 */     for (int i = 0; i < list.size(); i++) {
/* 291 */       Ab02 ab02 = list.get(i);
/* 292 */       for (int j = 0; j < old_list.size(); j++) {
/* 293 */         Ab02 ab02_old = new Ab02();
/* 294 */         ab02_old = old_list.get(j);
/* 295 */         if (ab02_old.getAaz001().longValue() == ab02.getAaz001().longValue() && 
/* 296 */           ab02_old.getAae140().equalsIgnoreCase(ab02.getAae140()) && 
/* 297 */           ab02_old.getEzd001().equalsIgnoreCase(ab02.getEzd001()) && 
/* 298 */           ab02_old.getAab033().equalsIgnoreCase(ab02.getAab033()) && 
/* 299 */           ab02_old.getAaz289().longValue() == ab02.getAaz289().longValue() && 
/* 300 */           ab02_old.getEac086().equalsIgnoreCase(ab02.getEac086())) {
/* 301 */           if ("1".equalsIgnoreCase(ab02.getEaz132()) && 
/* 302 */             ab02.getAab051().equalsIgnoreCase(ab02_old.getAab051()))
/* 303 */             throw new AppException("璇ュ崟浣嶅凡瀛樺湪璇ュ弬淇濆叧绯伙紝鏃犻渶澧炲姞锛佸崟浣嶅唴鐮侊細" + ab02_old.getAaz001() + "闄╃绫诲瀷锛? + CodeManager.getValueByCode("AAE140", ab02_old.getAae140()) + "锛? + CodeManager.getValueByCode("EZD001", ab02_old.getEzd001()) + "锛夊弬淇濈姸鎬侊細" + CodeManager.getValueByCode("AAB051", ab02_old.getAab051())); 
/* 304 */           list_old.add(ab02_old);
/*     */         } 
/*     */       } 
/*     */     } 
/* 308 */     dto.setKey(list);
/* 309 */     dto.setValue(list_old);
/* 310 */     return dto;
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
/*     */   public final void unitInsuredRelationMaintain(List<? super Ab02> list, long aae031) throws AppException {
/* 322 */     HBSession session = HBUtil.getHBSession();
/* 323 */     if (list != null && list.size() > 0) {
/* 324 */       KeyAndValueDTO<List<? super Ab02>, List<? super Ab02>> dto = getHistoryUnit(list, session);
/* 325 */       List<? super Ab02> list_old = (List<? super Ab02>)dto.getValue();
/* 326 */       List<? super Ab02> list_new = (List<? super Ab02>)dto.getKey();
/* 327 */       if (list_old != null && list_old.size() > 0) {
/* 328 */         for (int i = 0; i < list_old.size(); i++) {
/* 329 */           Ab02 ab02 = new Ab02();
/* 330 */           Ab02 ab02_temp = list_old.get(i);
/* 331 */           if (ab02_temp.getClass().getName().startsWith(Ab02.class.getName())) {
/* 332 */             ab02 = ab02_temp;
/*     */           } else {
/* 334 */             CopyEventBeanExtends.copy(list_old.get(i), ab02);
/* 335 */           }  Eb02 eb02 = new Eb02();
/* 336 */           CopyEventBeanExtends.copy(ab02, eb02);
/* 337 */           eb02.setEab080(Long.valueOf(HBUtil.getSequence("SQ_EAB080")));
/* 338 */           eb02.setAae031(Long.valueOf(aae031));
/* 339 */           session.save(eb02);
/* 340 */           session.delete(ab02);
/*     */         } 
/*     */       }
/* 343 */       session.flush();
/* 344 */       if (list_new != null && list_new.size() > 0) {
/* 345 */         for (int i = 0; i < list_new.size(); i++) {
/* 346 */           Ab02 ab02 = new Ab02();
/* 347 */           Ab02 ab02_temp = list_new.get(i);
/* 348 */           if (ab02_temp.getClass().getName().startsWith(Ab02.class.getName())) {
/* 349 */             ab02 = ab02_temp;
/*     */           } else {
/* 351 */             CopyEventBeanExtends.copy(list_new.get(i), ab02);
/* 352 */           }  ab02.setAae030(Long.valueOf(aae031));
/* 353 */           session.saveOrUpdate(ab02);
/*     */         } 
/*     */       }
/* 356 */       session.flush();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<KeyAndValueDTO<String, String>> personnelSpecialProperty(Long aaz308) throws AppException {
/* 367 */     StringBuffer sql = new StringBuffer();
/* 368 */     sql.append("Select a.Aae122 aae122,a.Aae124 aae124 From ac31 a,aa10 b Where b.Aaa100='AAC155' and b.aae100='1' And   Lower(a.Aae122) =  Lower(b.Aaa102) ");
/*     */     
/* 370 */     sql.append(" and a.Aaz308 = " + aaz308);
/* 371 */     HBSession sess = HBUtil.getHBSession();
/* 372 */     CommonQueryBS query = new CommonQueryBS();
/* 373 */     query.setConnection(sess.connection());
/* 374 */     query.setQuerySQL(sql.toString());
/* 375 */     Vector<?> vector = query.query();
/* 376 */     Iterator<?> iterator = vector.iterator();
/* 377 */     List<KeyAndValueDTO<String, String>> list = new ArrayList<KeyAndValueDTO<String, String>>();
/* 378 */     if (iterator.hasNext()) {
/* 379 */       while (iterator.hasNext()) {
/*     */         
/* 381 */         HashMap tmp = (HashMap)iterator.next();
/* 382 */         KeyAndValueDTO<String, String> dto = new KeyAndValueDTO();
/* 383 */         if (tmp.containsKey("aae122")) {
/* 384 */           dto.setKey(tmp.get("aae122").toString());
/*     */         }
/* 386 */         if (tmp.get("aae122").toString().equalsIgnoreCase("EAC151")) {
/* 387 */           if (tmp.get("aae124") == null) {
/* 388 */             dto.setValue("");
/* 389 */             list.add(dto); continue;
/*     */           } 
/* 391 */           dto.setValue(tmp.get("aae124").toString());
/* 392 */           list.add(dto);
/*     */           continue;
/*     */         } 
/* 395 */         if (tmp.containsKey("aae124") && tmp.get("aae124") != null) {
/* 396 */           dto.setValue(tmp.get("aae124").toString());
/* 397 */           list.add(dto);
/*     */         }
/*     */       
/*     */       } 
/*     */     } else {
/*     */       
/* 403 */       return null;
/*     */     } 
/* 405 */     return list;
/*     */   }
/*     */ 
/*     */   
/*     */   public List<KeyAndValueDTO<Long, String>> getPersonnelInsuranceCompany(Long aac001) throws AppException {
/* 410 */     HBSession session = HBUtil.getHBSession();
/* 411 */     CommonQueryBS query = new CommonQueryBS();
/* 412 */     StringBuffer buffer = new StringBuffer();
/* 413 */     buffer.append("select distinct a.aaz001 aaz001,a.aab004 aab004 from Ae10 a,Ab01 b,(select * from Ac20 union all select * from Ac25) c where a.aaz001 = b.aaz001 and b.aaz001 = c.aaz001 and c.aac001= ");
/* 414 */     buffer.append(aac001);
/* 415 */     buffer.append(" and c.aac031 = '1'");
/* 416 */     query.setConnection(session.connection());
/* 417 */     query.setQuerySQL(buffer.toString());
/* 418 */     Vector<?> vector = query.query();
/* 419 */     Iterator<?> iterator = vector.iterator();
/* 420 */     List<KeyAndValueDTO<Long, String>> list = null;
/* 421 */     if (iterator.hasNext()) {
/* 422 */       list = new ArrayList<KeyAndValueDTO<Long, String>>();
/* 423 */       while (iterator.hasNext()) {
/*     */         
/* 425 */         HashMap tmp = (HashMap)iterator.next();
/* 426 */         KeyAndValueDTO<Long, String> dto = new KeyAndValueDTO();
/* 427 */         if (tmp.containsKey("aaz001"))
/* 428 */           dto.setKey(Long.valueOf(tmp.get("aaz001").toString())); 
/* 429 */         if (tmp.containsKey("aab004"))
/* 430 */           dto.setValue(tmp.get("aab004").toString()); 
/* 431 */         list.add(dto);
/*     */       } 
/*     */     } 
/* 434 */     return list;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public List<KeyAndValueDTO<Long, String>> getMedInsuranceCompany(Long aac001) throws AppException {
/* 440 */     HBSession session = HBUtil.getHBSession();
/* 441 */     CommonQueryBS query = new CommonQueryBS();
/* 442 */     StringBuffer buffer = new StringBuffer();
/* 443 */     buffer.append("select distinct a.aaz001 aaz001,a.aab004 aab004 from Ae10 a,Ab01 b,(select * from Ac20 union all select * from Ac25) c where a.aaz001 = b.aaz001 and b.aaz001 = c.aaz001 and c.aac001=");
/* 444 */     buffer.append(aac001);
/* 445 */     query.setConnection(session.connection());
/* 446 */     query.setQuerySQL(buffer.toString());
/* 447 */     Vector<?> vector = query.query();
/* 448 */     Iterator<?> iterator = vector.iterator();
/* 449 */     List<KeyAndValueDTO<Long, String>> list = null;
/* 450 */     if (iterator.hasNext()) {
/* 451 */       list = new ArrayList<KeyAndValueDTO<Long, String>>();
/* 452 */       while (iterator.hasNext()) {
/*     */         
/* 454 */         HashMap tmp = (HashMap)iterator.next();
/* 455 */         KeyAndValueDTO<Long, String> dto = new KeyAndValueDTO();
/* 456 */         if (tmp.containsKey("aaz001"))
/* 457 */           dto.setKey(Long.valueOf(tmp.get("aaz001").toString())); 
/* 458 */         if (tmp.containsKey("aab004"))
/* 459 */           dto.setValue(tmp.get("aab004").toString()); 
/* 460 */         list.add(dto);
/*     */       } 
/*     */     } 
/* 463 */     return list;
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
/*     */   public List<KeyAndValueDTO<Long, String>> getFillInsuranceCompany(Long aac001) throws AppException {
/* 475 */     HBSession session = HBUtil.getHBSession();
/* 476 */     CommonQueryBS query = new CommonQueryBS();
/* 477 */     StringBuffer buffer = new StringBuffer();
/* 478 */     buffer.append("Select Distinct s.Aaz001,s.Aab004 From (Select  a.aaz001 aaz001,a.aab004 aab004 from Ae10 a,Ab01 b,Ac20 c where a.aaz001 = b.aaz001 and b.aaz001 = c.aaz001 And c.Aae140 Not Like '2%' And  c.aac031 = '1' And  c.aac001=");
/*     */ 
/*     */ 
/*     */     
/* 482 */     buffer.append(aac001);
/* 483 */     buffer.append(" Union All Select  a.aaz001 aaz001,a.aab004 aab004 from Ae10 a,Ab01 b,Ac20 c where a.aaz001 = b.aaz001 and b.aaz001 = c.aaz001 And c.Aae140  Like '2%'  And  c.aac001=");
/*     */ 
/*     */     
/* 486 */     buffer.append(aac001);
/* 487 */     buffer.append(") s");
/* 488 */     query.setConnection(session.connection());
/* 489 */     query.setQuerySQL(buffer.toString());
/* 490 */     Vector<?> vector = query.query();
/* 491 */     Iterator<?> iterator = vector.iterator();
/* 492 */     List<KeyAndValueDTO<Long, String>> list = null;
/* 493 */     if (iterator.hasNext()) {
/* 494 */       list = new ArrayList<KeyAndValueDTO<Long, String>>();
/* 495 */       while (iterator.hasNext()) {
/*     */         
/* 497 */         HashMap tmp = (HashMap)iterator.next();
/* 498 */         KeyAndValueDTO<Long, String> dto = new KeyAndValueDTO();
/* 499 */         if (tmp.containsKey("aaz001"))
/* 500 */           dto.setKey(Long.valueOf(tmp.get("aaz001").toString())); 
/* 501 */         if (tmp.containsKey("aab004"))
/* 502 */           dto.setValue(tmp.get("aab004").toString()); 
/* 503 */         list.add(dto);
/*     */       } 
/*     */     } 
/* 506 */     return list;
/*     */   }
/*     */ 
/*     */   
/*     */   public List<Ac20DTO> getPersonnelInsuranceInfo(Long aac001, Long aaz001, String... aac031) throws AppException {
/* 511 */     HBSession session = HBUtil.getHBSession();
/* 512 */     List<Ac20DTO> list_ac20 = null;
/* 513 */     Query query = session.createQuery("from Ac20 where aac001=:aac001 and aaz001=:aaz001 and aac031 in (:aac031)");
/* 514 */     query.setLong("aac001", aac001.longValue());
/* 515 */     query.setLong("aaz001", aaz001.longValue());
/* 516 */     query.setParameterList("aac031", (Object[])aac031);
/* 517 */     List<Ac20> list = query.list();
/* 518 */     if (list == null || list.size() < 1)
/* 519 */       return list_ac20; 
/* 520 */     list_ac20 = new ArrayList<Ac20DTO>();
/* 521 */     for (int i = 0; i < list.size(); i++) {
/* 522 */       Ac20DTO dto = new Ac20DTO();
/* 523 */       CopyEventBeanExtends.copy(list.get(i), dto);
/* 524 */       list_ac20.add(dto);
/*     */     } 
/* 526 */     return list_ac20;
/*     */   }
/*     */ 
/*     */   
/*     */   public List<Ac20DTO> getPersonnelInsuranceInfo(Long aac001, Long aaz001, String aae140) throws AppException {
/* 531 */     HBSession session = HBUtil.getHBSession();
/* 532 */     List<Ac20DTO> list_ac20 = null;
/* 533 */     Query query = session.createQuery("from Ac20 where aac001=:aac001 and aaz001=:aaz001 and aae140=:aae140 and aac031 in ('1','2')");
/* 534 */     query.setLong("aac001", aac001.longValue());
/* 535 */     query.setLong("aaz001", aaz001.longValue());
/* 536 */     query.setString("aae140", aae140);
/* 537 */     List<Ac20> list = query.list();
/* 538 */     if (list == null || list.size() < 1)
/* 539 */       return list_ac20; 
/* 540 */     list_ac20 = new ArrayList<Ac20DTO>();
/* 541 */     for (int i = 0; i < list.size(); i++) {
/* 542 */       Ac20DTO dto = new Ac20DTO();
/* 543 */       CopyEventBeanExtends.copy(list.get(i), dto);
/* 544 */       list_ac20.add(dto);
/*     */     } 
/* 546 */     return list_ac20;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public FillMedDTO getMedInsuranceInfo(Long aac001, Long aaz001, String aae140) throws AppException {
/* 552 */     HBSession session = HBUtil.getHBSession();
/* 553 */     CommonQueryBS query = new CommonQueryBS();
/* 554 */     query.setConnection(session.connection());
/* 555 */     String sql = "select a.aaz159,a.aaz157,a.aac001,a.ezd001,a.aac031,b.eac070 from (select * from Ac20 union all select * from Ac25) a,Ac02 b where a.aaz159=b.aaz159 and a.aac001=" + aac001 + " and a.aaz001=" + aaz001 + " and a.aae140='" + aae140 + "'";
/* 556 */     query.setQuerySQL(sql);
/* 557 */     Vector<?> vector = query.query();
/* 558 */     Iterator<?> iterator = vector.iterator();
/* 559 */     FillMedDTO dto = new FillMedDTO();
/* 560 */     if (iterator.hasNext()) {
/* 561 */       while (iterator.hasNext()) {
/* 562 */         HashMap tmp = (HashMap)iterator.next();
/* 563 */         CopyIgnoreProperty.copyHashMap(tmp, dto);
/*     */       } 
/*     */     }
/* 566 */     return dto;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public List<Ac20DTO> getInsuranceInfo(Long aac001, Long aaz001, String aac031) throws AppException {
/* 572 */     HBSession session = HBUtil.getHBSession();
/* 573 */     List<Ac20DTO> list_ac20 = null;
/* 574 */     Query query = session.createQuery("from Ac20 where aac001=:aac001 and aaz001=:aaz001 and aac031=:aac031");
/* 575 */     query.setLong("aac001", aac001.longValue());
/* 576 */     query.setLong("aaz001", aaz001.longValue());
/* 577 */     query.setString("aac031", aac031);
/* 578 */     List<Ac20> list = query.list();
/* 579 */     list_ac20 = new ArrayList<Ac20DTO>();
/* 580 */     if (list != null && !list.isEmpty()) {
/* 581 */       for (int i = 0; i < list.size(); i++) {
/* 582 */         Ac20DTO dto = new Ac20DTO();
/* 583 */         CopyEventBeanExtends.copy(list.get(i), dto);
/* 584 */         list_ac20.add(dto);
/*     */       } 
/*     */     }
/* 587 */     Query query1 = session.createQuery("from Ac25 where aac001=:aac001 and aaz001=:aaz001 and aac031=:aac031");
/* 588 */     query1.setLong("aac001", aac001.longValue());
/* 589 */     query1.setLong("aaz001", aaz001.longValue());
/* 590 */     query1.setString("aac031", aac031);
/* 591 */     List<Ac25> list1 = query1.list();
/* 592 */     if (list1 != null && !list1.isEmpty()) {
/* 593 */       for (int i = 0; i < list1.size(); i++) {
/* 594 */         Ac20DTO dto = new Ac20DTO();
/* 595 */         CopyEventBeanExtends.copy(list1.get(i), dto);
/* 596 */         list_ac20.add(dto);
/*     */       } 
/*     */     }
/* 599 */     return list_ac20;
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
/*     */   public List<Ac20DTO> getFillInsuranceInfo(Long aac001, Long aaz001, String aac031) throws AppException {
/* 613 */     HBSession session = HBUtil.getHBSession();
/* 614 */     String sql = "Select a.Aaz159,Decode(b.aaz157,Null,0,b.aaz157) aaz157,a.aae140,Decode(b.ezd001,Null,decode(a.aae140,'10','00','20','20','21','20','00'),b.ezd001) ezd001, Decode(b.aic020,Null,0,b.aic020) aic020,a.aac001,Decode(b.aaz001,Null," + 
/* 615 */       aaz001 + ",b.aaz001) aaz001,Decode(b.aaz289,Null,0,b.aaz289) aaz289,Decode(b.aab033,Null,'',b.aab033) aab033 From ac02 a, " + 
/* 616 */       " (Select * From Ac20ac25 Where aac001 =" + aac001 + " And aaz001= " + aaz001 + " and aac031 ='1' ) b Where a.Aaz159 = b.Aaz159(+) And a.aac001 =" + aac001 + "  and a.aac008='1'" + 
/* 617 */       " order by a.aae140";
/* 618 */     CommonQueryBS query = new CommonQueryBS();
/* 619 */     query.setConnection(session.connection());
/* 620 */     query.setQuerySQL(sql);
/* 621 */     Vector<?> vector = query.query();
/* 622 */     Iterator<?> iterator = vector.iterator();
/* 623 */     List<Ac20DTO> list = null;
/* 624 */     if (iterator.hasNext()) {
/* 625 */       list = new ArrayList<Ac20DTO>();
/* 626 */       while (iterator.hasNext()) {
/* 627 */         Ac20DTO dto = new Ac20DTO();
/* 628 */         HashMap tmp = (HashMap)iterator.next();
/* 629 */         CopyIgnoreProperty.copyHashMap(tmp, dto);
/* 630 */         list.add(dto);
/*     */       } 
/*     */     } 
/* 633 */     return list;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void getchanghu(String aac001, Long aaz001, String aac031) throws AppException {
/* 642 */     HBSession session = HBUtil.getHBSession();
/* 643 */     SysCal syscal = new SysCal();
/*     */ 
/*     */     
/* 646 */     List<Ac20> ac20List = session.createQuery("from Ac20 where aae140='27' and aac001='" + aac001 + "'").list();
/* 647 */     if (ac20List.size() > 0) {
/* 648 */       Ac20 ac20 = ac20List.get(0);
/* 649 */       ac20.setAac031(aac031);
/* 650 */       ac20.setAaz001(aaz001);
/* 651 */       session.update(ac20);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\archivesmgmt\comm\bs\ArchivesPublicBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
