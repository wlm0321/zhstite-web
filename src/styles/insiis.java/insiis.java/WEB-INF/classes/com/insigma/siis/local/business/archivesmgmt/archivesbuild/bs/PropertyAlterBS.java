/*     */ package WEB.com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.comm.CodeManager;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ArchiveQueryDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PeopertyDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonnelInsuranceDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PropertyAlterDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac02;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac05;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.entity.Ac24;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.entity.Ac30;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.entity.Ac31;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.business.common.entity.Aa50;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.business.common.entity.Ae02;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Ac43;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import java.util.ArrayList;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Vector;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ public class PropertyAlterBS
/*     */   extends BSSupport {
/*     */   public PropertyAlterDTO getPersonInfo(Long aac001) throws AppException {
/*  35 */     HBSession sess = HBUtil.getHBSession();
/*  36 */     PropertyAlterDTO dto = new PropertyAlterDTO();
/*  37 */     Query query_ac01 = sess.createQuery("from Ac01 a where a.aac001=:aac001");
/*  38 */     query_ac01.setLong("aac001", aac001.longValue());
/*  39 */     List<Ac01> ac01Lst = query_ac01.list();
/*  40 */     Ac01 ac01 = new Ac01();
/*  41 */     if (ac01Lst.size() > 0) {
/*  42 */       ac01 = ac01Lst.get(0);
/*     */     } else {
/*  44 */       throw new AppException("娌¤浜哄憳淇℃伅锛?);
/*     */     } 
/*  46 */     CopyIgnoreProperty.copy(ac01, dto);
/*  47 */     return dto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getTel(Long aac001) throws AppException {
/*  58 */     HBSession sess = HBUtil.getHBSession();
/*  59 */     PeopertyDTO dto = new PeopertyDTO();
/*  60 */     Query query_ac01 = sess
/*  61 */       .createQuery("from Ac01 a where a.aac001=:aac001");
/*  62 */     query_ac01.setLong("aac001", aac001.longValue());
/*  63 */     List<Ac01> ac01Lst = query_ac01.list();
/*  64 */     Ac01 ac01 = new Ac01();
/*  65 */     if (ac01Lst.size() > 0) {
/*  66 */       CopyIgnoreProperty.copy(ac01Lst.get(0), ac01);
/*     */     } else {
/*  68 */       throw new AppException("鍩烘湰淇℃伅鏈櫥璁?);
/*     */     } 
/*  70 */     String mobile_no = null;
/*  71 */     String sql = " select mobile_no  from sb_qzsr_card_mobile where  clbz = '1' and cert_no = '" + ac01.getAae135() + "' ";
/*  72 */     CommonQueryBS query = new CommonQueryBS();
/*  73 */     query.setConnection(sess.connection());
/*  74 */     query.setQuerySQL(sql.toString());
/*  75 */     Vector<?> vector = query.query();
/*  76 */     Iterator<?> iterator = vector.iterator();
/*  77 */     if (iterator.hasNext()) {
/*  78 */       while (iterator.hasNext()) {
/*  79 */         HashMap tmp = (HashMap)iterator.next();
/*  80 */         if (tmp.get("mobile_no") != null && !tmp.get("mobile_no").toString().equals("")) {
/*  81 */           mobile_no = tmp.get("mobile_no").toString(); continue;
/*     */         } 
/*  83 */         mobile_no = "";
/*     */       } 
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*  89 */     return mobile_no;
/*     */   }
/*     */ 
/*     */   
/*     */   public String checkEac165(Long aac001) throws AppException {
/*  94 */     String eac165 = null;
/*  95 */     HBSession sess = HBUtil.getHBSession();
/*  96 */     PersonPublicBS bs = new PersonPublicBS();
/*  97 */     PropertyAlterDTO dto = new PropertyAlterDTO();
/*  98 */     Query query_ac01 = sess.createQuery("from Ac01 a where a.aac001=:aac001");
/*  99 */     query_ac01.setLong("aac001", aac001.longValue());
/* 100 */     List<Ac01> ac01Lst = query_ac01.list();
/* 101 */     Ac01 ac01 = new Ac01();
/* 102 */     if (ac01Lst.size() > 0) {
/* 103 */       ac01 = ac01Lst.get(0);
/*     */     } else {
/* 105 */       throw new AppException("娌¤浜哄憳淇℃伅锛?);
/*     */     } 
/* 107 */     eac165 = ac01.getEac165();
/*     */     
/* 109 */     Long aac033 = Long.valueOf(0L);
/* 110 */     Long aae003_ac43 = Long.valueOf(0L);
/* 111 */     Query query_ac43 = sess.createQuery("from Ac43 a where a.aac001=:aac001 and a.aae140 in (10) order by a.aae003");
/* 112 */     query_ac43.setLong("aac001", aac001.longValue());
/* 113 */     List<Ac43> ac43Lst = query_ac43.list();
/* 114 */     if (ac43Lst != null && !ac43Lst.isEmpty()) {
/* 115 */       aae003_ac43 = ((Ac43)ac43Lst.get(0)).getAae003();
/*     */     }
/*     */     
/* 118 */     Query query_ac02 = sess.createQuery("from Ac02 a where a.aac001=:aac001 and a.aae140 in (10)");
/* 119 */     query_ac02.setLong("aac001", aac001.longValue());
/* 120 */     List<Ac02> ac02Lst = query_ac02.list();
/* 121 */     if (ac02Lst != null && !ac02Lst.isEmpty()) {
/* 122 */       Long aac034 = Long.valueOf(((Ac02)ac02Lst.get(0)).getAac033().toString().substring(0, 6));
/* 123 */       if (aae003_ac43.longValue() != 0L) {
/* 124 */         if (aac034.longValue() > aae003_ac43.longValue()) {
/* 125 */           aac033 = aae003_ac43;
/*     */         } else {
/* 127 */           aac033 = aac034;
/*     */         } 
/*     */       }
/*     */     } 
/* 131 */     if (aac033.longValue() >= 201001L && 
/* 132 */       bs.getProvisionalPersonnel(dto.getAac004(), dto.getAac009(), dto.getAac006()) == '1' && (
/* 133 */       dto.getAac009().equalsIgnoreCase("31") || dto.getAac009().equalsIgnoreCase("32"))) {
/* 134 */       eac165 = "1";
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 141 */     return eac165;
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
/*     */   public List<PersonnelInsuranceDTO> getPersonnelInsuranceInfoFromAc02AndAc20(Long aac001, String eac070, String queryFlag) throws AppException {
/* 158 */     List<PersonnelInsuranceDTO> list = new ArrayList<PersonnelInsuranceDTO>();
/* 159 */     HBSession sess = HBUtil.getHBSession();
/* 160 */     CommonQueryBS query = new CommonQueryBS();
/* 161 */     query.setConnection(sess.connection());
/*     */     
/* 163 */     StringBuffer sql1 = new StringBuffer();
/* 164 */     StringBuffer sql2 = new StringBuffer();
/* 165 */     StringBuffer sql3 = new StringBuffer();
/* 166 */     StringBuffer sql4 = new StringBuffer();
/*     */     
/* 168 */     sql1.append("select a.aae140,a.aaz159,a.aaz308,a.eaz132,a.aaa027,a.aac001,a.aae030,a.aic001,a.aac033,a.aae206,a.eac070,a.aac008,a.aab050,a.eac086,b.aaz157,b.aaz001,b.eac066,b.aac013,b.aaz289,b.aab033,b.aic020,b.aae300,b.ezd001,decode(b.aac031,null,'3',b.aac031) aac031,d.aab004,max(c.aae003) aae003 from ac02 a,ac20 b,ac43 c,ae10 d  where a.aaz159=b.aaz159(+) and b.aaz001=d.aaz001(+) and a.aaz159=c.aaz159(+)  and  (b.aaz157 is null or b.aaz157=(select max(e.aaz157)  from ac20 e where e.aaz159=a.aaz159 and e.aaz001=b.aaz001 ) )  and a.aac001=" + 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 175 */         aac001 + " and a.eac070 not in('2','4','5','6') and a.aac008='1' " + 
/* 176 */         " group by a.aae140,a.aaz159,a.aaz308,a.eaz132,a.aaa027,a.aac001,a.aae030,a.aic001,a.aac033,a.aae206,a.eac070,a.aac008,a.aab050,a.eac086,b.aaz157,b.aaz001,b.eac066,b.aac013,b.aaz289,b.aab033,b.aic020,b.aae300,b.ezd001,aac031,d.aab004 ");
/*     */     
/* 178 */     sql2.append("select a.aae140,a.aaz159,a.aaz308,a.eaz132,a.aaa027,a.aac001,a.aae030,a.aic001,a.aac033,a.aae206,a.eac070,a.aac008,a.aab050,b.aaz157,b.aaz001,b.eac066,b.aac013,b.aaz289,b.aab033,b.aic020,b.aae300,b.ezd001,decode(b.aac031,null,'3',b.aac031) aac031,d.aab004,max(c.aae003) aae003 from V_AC02 a,V_AC20 b,ac43 c,ae10 d where a.aaz159=b.aaz159(+) and b.aaz001=d.aaz001(+) and a.aaz159=c.aaz159(+) and a.aac008 in('1','2') and a.aaz159=c.aaz159(+) and a.aac001=" + 
/*     */ 
/*     */ 
/*     */         
/* 182 */         aac001 + " and a.eac070 in('1','3') " + 
/* 183 */         "group by a.aae140,a.aaz159,a.aaz308,a.eaz132,a.aaa027,a.aac001,a.aae030,a.aic001,a.aac033,a.aae206,a.eac070,a.aac008,a.aab050,b.aaz157,b.aaz001,b.eac066,b.aac013,b.aaz289,b.aab033,b.aic020,b.aae300,b.ezd001,aac031,d.aab004 ");
/*     */     
/* 185 */     sql3.append("select a.aae140,a.aaz159,a.aaz308,a.eaz132,a.aaa027,a.aac001,a.aae030,a.aic001,a.aac033,a.aae206,a.eac070,a.aac008,a.aab050,a.eac086,b.aaz157,b.aaz001,b.eac066,b.aac013,b.aaz289,b.aab033,b.aic020,b.aae300,b.ezd001,decode(b.aac031,null,'3',b.aac031) aac031,d.aab004,max(c.aae003) aae003 from ac02 a,ac20 b,ac43 c,ae10 d where a.aaz159=b.aaz159(+) and b.aaz001=d.aaz001(+) and a.aaz159=c.aaz159(+) and a.aac008='1' and a.aaz159=c.aaz159(+) and a.eac070 in('2','4','5','6') and a.aac001=" + 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 190 */         aac001 + " " + 
/* 191 */         "group by a.aae140,a.aaz159,a.aaz308,a.eaz132,a.aaa027,a.aac001,a.aae030,a.aic001,a.aac033,a.aae206,a.eac070,a.aac008,a.aab050,a.eac086,b.aaz157,b.aaz001,b.eac066,b.aac013,b.aaz289,b.aab033,b.aic020,b.aae300,b.ezd001,aac031,d.aab004 ");
/*     */     
/* 193 */     sql4.append("select a.aae140,a.aaz159,a.aaz308,a.eaz132,a.aaa027,a.aac001,a.aae030,a.aic001,a.aac033,a.aae206,a.eac070,a.aac008,a.aab050,b.aaz157,b.aaz001,b.eac066,b.aac013,b.aaz289,b.aab033,b.aic020,b.aae300,b.ezd001,decode(b.aac031,null,'3',b.aac031) aac031,d.aab004,max(c.aae003) aae003 from V_AC02 a,V_AC20 b,ac43 c,ae10 d where a.aaz159=b.aaz159(+) and b.aaz001=d.aaz001(+) and a.aaz159=c.aaz159(+) and a.aaz159=c.aaz159(+) and a.aac001=" + 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 198 */         aac001 + " " + 
/* 199 */         "group by a.aae140,a.aaz159,a.aaz308,a.eaz132,a.aaa027,a.aac001,a.aae030,a.aic001,a.aac033,a.aae206,a.eac070,a.aac008,a.aab050,b.aaz157,b.aaz001,b.eac066,b.aac013,b.aaz289,b.aab033,b.aic020,b.aae300,b.ezd001,aac031,d.aab004  ");
/*     */     
/* 201 */     if (eac070.equalsIgnoreCase("") && queryFlag.equalsIgnoreCase("currentInsure")) {
/* 202 */       System.out.println(sql1.toString());
/* 203 */       query.setQuerySQL(sql1.toString());
/* 204 */       Vector<?> vector = query.query();
/* 205 */       Iterator<?> iterator = vector.iterator();
/* 206 */       while (iterator.hasNext()) {
/* 207 */         HashMap tmp = (HashMap)iterator.next();
/* 208 */         PersonnelInsuranceDTO dto = new PersonnelInsuranceDTO();
/* 209 */         CopyIgnoreProperty.copyHashMap(tmp, dto);
/* 210 */         list.add(dto);
/*     */       } 
/*     */     } 
/* 213 */     if (!eac070.equalsIgnoreCase("") && queryFlag.equalsIgnoreCase("currentAndHistoryInsure")) {
/* 214 */       System.out.println(sql2.toString());
/* 215 */       query.setQuerySQL(sql2.toString());
/* 216 */       Vector<?> vector = query.query();
/* 217 */       Iterator<?> iterator = vector.iterator();
/* 218 */       while (iterator.hasNext()) {
/* 219 */         HashMap tmp = (HashMap)iterator.next();
/* 220 */         PersonnelInsuranceDTO dto = new PersonnelInsuranceDTO();
/* 221 */         CopyIgnoreProperty.copyHashMap(tmp, dto);
/* 222 */         list.add(dto);
/*     */       } 
/*     */     } 
/* 225 */     if (eac070.equalsIgnoreCase("") && queryFlag.equalsIgnoreCase("retireInsure")) {
/* 226 */       System.out.println(sql3.toString());
/* 227 */       query.setQuerySQL(sql3.toString());
/* 228 */       Vector<?> vector = query.query();
/* 229 */       Iterator<?> iterator = vector.iterator();
/* 230 */       while (iterator.hasNext()) {
/* 231 */         HashMap tmp = (HashMap)iterator.next();
/* 232 */         PersonnelInsuranceDTO dto = new PersonnelInsuranceDTO();
/* 233 */         CopyIgnoreProperty.copyHashMap(tmp, dto);
/* 234 */         list.add(dto);
/*     */       } 
/*     */     } 
/* 237 */     if (eac070.equalsIgnoreCase("") && queryFlag.equalsIgnoreCase("allInsure")) {
/* 238 */       System.out.println(sql4.toString());
/* 239 */       query.setQuerySQL(sql4.toString());
/* 240 */       Vector<?> vector = query.query();
/* 241 */       Iterator<?> iterator = vector.iterator();
/* 242 */       while (iterator.hasNext()) {
/* 243 */         HashMap tmp = (HashMap)iterator.next();
/* 244 */         PersonnelInsuranceDTO dto = new PersonnelInsuranceDTO();
/* 245 */         CopyIgnoreProperty.copyHashMap(tmp, dto);
/* 246 */         list.add(dto);
/*     */       } 
/*     */     } 
/* 249 */     return list;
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
/*     */   public ArchiveQueryDTO getPersonArchiveQuery(Long aac001, String flag) throws AppException {
/* 272 */     HBSession sess = HBUtil.getHBSession();
/* 273 */     ArchiveQueryDTO archiveQueryDTO = new ArchiveQueryDTO();
/*     */     
/* 275 */     if (flag.equalsIgnoreCase("change")) {
/* 276 */       List<ArchiveQueryDTO.ArchiveQueryInsurePara> queryLst = new ArrayList<ArchiveQueryDTO.ArchiveQueryInsurePara>();
/* 277 */       CommonQueryBS query_person = new CommonQueryBS();
/* 278 */       query_person.setConnection(sess.connection());
/* 279 */       query_person.setQuerySQL("select /*+rule*/s.opseno,s.aae002,a.aae284,s.aac001,(select t.operatorname from sysuser t where lower(username)=lower(s.aae011)) aae011,(select t.operatorname from sysuser t where lower(username)=lower(a.aae014)) aae014,to_char(a.aae217,'yyyy-mm-dd hh24:mi:ss') as aae217,to_char(a.aae218,'yyyy-mm-dd hh24:mi:ss') as aae218,a.aaz002,a.aaa121,f.title,s.functionid, to_char(s.aae036,'yyyy-mm-dd hh24:mi:ss') as aae036 from operationaudit o,sbds_userlog s,Ae02 a,sysfunction f where o.opseno(+)=s.opseno and s.aac001='" + 
/*     */ 
/*     */ 
/*     */           
/* 283 */           aac001 + "' and o.seno=a.aaz002(+) and s.functionid=f.functionid(+) and s.eae024='0' order by s.opseno desc");
/* 284 */       Vector<?> vector_person = query_person.query();
/* 285 */       Iterator<?> iterator_person = vector_person.iterator();
/* 286 */       ArchiveQueryDTO dto = new ArchiveQueryDTO();
/* 287 */       while (iterator_person.hasNext()) {
/*     */         
/* 289 */         HashMap tmp = (HashMap)iterator_person.next();
/* 290 */         dto.getClass(); ArchiveQueryDTO.ArchiveQueryInsurePara p = new ArchiveQueryDTO.ArchiveQueryInsurePara(dto);
/* 291 */         CopyIgnoreProperty.copyHashMap(tmp, p);
/* 292 */         p.setAae217(DateUtil.parseDateTime((String)tmp.get("aae217")));
/* 293 */         p.setAae218(DateUtil.parseDateTime((String)tmp.get("aae218")));
/* 294 */         p.setAae036(DateUtil.parseDateTime((String)tmp.get("aae036")));
/* 295 */         if (p.getAaz002() != null) {
/* 296 */           Query query_ae02_A20005 = sess.createQuery("from Ae02 a where a.aaz002=:aaz002 and a.aaa121=:aaa121");
/* 297 */           query_ae02_A20005.setLong("aaz002", p.getAaz002().longValue());
/* 298 */           query_ae02_A20005.setString("aaa121", "A20005");
/* 299 */           if (query_ae02_A20005.list().size() > 0) {
/* 300 */             Ae02 ae02 = query_ae02_A20005.list().get(0);
/* 301 */             ArchiveQueryDTO queryDto = getPersonChangeInfo(ae02.getAaz002(), Boolean.valueOf(true), Boolean.valueOf(false), Boolean.valueOf(false));
/* 302 */             if (queryDto.getAc24Lst().size() > 0) {
/* 303 */               p.setChangeFlag(true);
/*     */             }
/*     */           } 
/* 306 */           Query query_ae02_A20010 = sess.createQuery("from Ae02 a where a.aaz002=:aaz002 and (a.aaa121=:aaa121 or a.aaa121=:aaa121_2)");
/* 307 */           query_ae02_A20010.setLong("aaz002", p.getAaz002().longValue());
/* 308 */           query_ae02_A20010.setString("aaa121", "A20010");
/* 309 */           query_ae02_A20010.setString("aaa121_2", "A40002");
/* 310 */           if (query_ae02_A20010.list().size() > 0) {
/* 311 */             Ae02 ae02 = query_ae02_A20010.list().get(0);
/* 312 */             ArchiveQueryDTO queryDto = getPersonChangeInfo(ae02.getAaz002(), Boolean.valueOf(false), Boolean.valueOf(true), Boolean.valueOf(false));
/* 313 */             if (queryDto.getAc31Lst().size() > 0) {
/* 314 */               p.setArchiveFlag(true);
/*     */             }
/*     */           } 
/*     */           
/* 318 */           Query query_ae02_A20055 = sess.createQuery("from Ae02 a where a.aaz002=:aaz002 and a.aaa121=:aaa121");
/* 319 */           query_ae02_A20055.setLong("aaz002", p.getAaz002().longValue());
/* 320 */           query_ae02_A20055.setString("aaa121", "A20055");
/* 321 */           if (query_ae02_A20055.list().size() > 0) {
/* 322 */             Ae02 ae02 = query_ae02_A20055.list().get(0);
/* 323 */             ArchiveQueryDTO queryDto = getPersonChangeInfo(ae02.getAaz002(), Boolean.valueOf(false), Boolean.valueOf(false), Boolean.valueOf(true));
/* 324 */             if (queryDto.getAc31Lst().size() > 0) {
/* 325 */               p.setPropertyFlag(true);
/*     */             }
/*     */           } 
/*     */         } else {
/* 329 */           p.setAaa121(p.getTitle());
/* 330 */           p.setAae014(p.getAae011());
/* 331 */           p.setAae217(p.getAae036());
/* 332 */           p.setAae218(p.getAae036());
/* 333 */           if (p.getFunctionid().equalsIgnoreCase("batchInsure")) {
/* 334 */             p.setAaa121("A20052");
/*     */           }
/* 336 */           if (p.getFunctionid().equalsIgnoreCase("batchInsureadd")) {
/* 337 */             p.setAaa121("A20100");
/*     */           }
/* 339 */           if (p.getFunctionid().equalsIgnoreCase("batchterminate")) {
/* 340 */             p.setAaa121("A20053");
/*     */           }
/* 342 */           if (p.getFunctionid().equalsIgnoreCase("batchinsureterminate")) {
/* 343 */             p.setAaa121("A20101");
/*     */           }
/*     */         } 
/* 346 */         queryLst.add(p);
/*     */       } 
/* 348 */       archiveQueryDTO.setPersonInsureChangeLst(queryLst);
/*     */     } 
/*     */ 
/*     */     
/* 352 */     return archiveQueryDTO;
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
/*     */   public ArchiveQueryDTO getPersonChangeInfo(Long aaz002, Boolean changeFlag, Boolean archiveFlag, Boolean propertyFlag) throws AppException {
/* 383 */     HBSession sess = HBUtil.getHBSession();
/* 384 */     ArchiveQueryDTO dto = new ArchiveQueryDTO();
/* 385 */     if (changeFlag.booleanValue()) {
/* 386 */       Query query_aa50 = sess.createQuery("from Aa50 a where a.aaz002=:aaz002 and a.aaz309=:aaz309");
/* 387 */       query_aa50.setLong("aaz002", aaz002.longValue());
/* 388 */       query_aa50.setString("aaz309", "AC05");
/* 389 */       List<Aa50> aa50Lst = query_aa50.list();
/* 390 */       List<ArchiveQueryDTO.ArchiveQueryInsureChangePara> pLst = new ArrayList<ArchiveQueryDTO.ArchiveQueryInsureChangePara>();
/*     */       
/* 392 */       for (int i = 0; i < aa50Lst.size(); i++) {
/* 393 */         Aa50 aa50 = aa50Lst.get(i);
/* 394 */         Query query_ac05 = sess.createQuery("from Ac05 a where a.aaz308=:aaz308 and a.aae160=:aae160");
/* 395 */         query_ac05.setLong("aaz308", aa50.getAaz308().longValue());
/* 396 */         query_ac05.setString("aae160", "332");
/* 397 */         List<Ac05> ac05Lst = query_ac05.list();
/* 398 */         if (ac05Lst.size() > 0) {
/* 399 */           Ac05 ac05 = ac05Lst.get(0);
/* 400 */           Query query_ac24 = sess.createQuery("from Ac24 a where a.aaz308=:aaz308");
/* 401 */           query_ac24.setLong("aaz308", ac05.getAaz308().longValue());
/* 402 */           List<Ac24> ac24Lst = query_ac24.list();
/* 403 */           for (int j = 0; j < ac24Lst.size(); j++) {
/* 404 */             dto.getClass(); ArchiveQueryDTO.ArchiveQueryInsureChangePara p = new ArchiveQueryDTO.ArchiveQueryInsureChangePara(dto);
/* 405 */             Ac24 ac24 = ac24Lst.get(j);
/* 406 */             p.setAae123(ac24.getAae123());
/* 407 */             p.setAae124(ac24.getAae124());
/* 408 */             if (ac24.getAae122().equalsIgnoreCase("AAC013")) {
/* 409 */               p.setAae123(CodeManager.getValueByCode("AAC013", ac24.getAae123()));
/* 410 */               p.setAae124(CodeManager.getValueByCode("AAC013", ac24.getAae124()));
/*     */             } 
/* 412 */             if (ac24.getAae122().equalsIgnoreCase("AAZ289")) {
/* 413 */               p.setAae123(CodeManager.getValueByCode("AAZ289", ac24.getAae123()));
/* 414 */               p.setAae124(CodeManager.getValueByCode("AAZ289", ac24.getAae124()));
/*     */             } 
/* 416 */             if (ac24.getAae122().equalsIgnoreCase("AAB033")) {
/* 417 */               p.setAae123(CodeManager.getValueByCode("AAB033", ac24.getAae123()));
/* 418 */               p.setAae124(CodeManager.getValueByCode("AAB033", ac24.getAae124()));
/*     */             } 
/* 420 */             if (ac24.getAae122().equalsIgnoreCase("EAC066")) {
/* 421 */               p.setAae123(CodeManager.getValueByCode("EAC066", ac24.getAae123()));
/* 422 */               p.setAae124(CodeManager.getValueByCode("EAC066", ac24.getAae124()));
/*     */             } 
/* 424 */             p.setAae121(ac24.getAae121());
/* 425 */             pLst.add(p);
/*     */           } 
/*     */         } 
/*     */       } 
/* 429 */       dto.setAc24Lst(pLst);
/*     */     } 
/* 431 */     if (archiveFlag.booleanValue()) {
/* 432 */       Query query_aa50 = sess.createQuery("from Aa50 a where a.aaz002=:aaz002 and a.aaz309=:aaz309");
/* 433 */       query_aa50.setLong("aaz002", aaz002.longValue());
/* 434 */       query_aa50.setString("aaz309", "AC30");
/* 435 */       List<Aa50> aa50Lst = query_aa50.list();
/* 436 */       List<ArchiveQueryDTO.ArchiveQueryInsureChangePara> pLst = new ArrayList<ArchiveQueryDTO.ArchiveQueryInsureChangePara>();
/*     */       
/* 438 */       for (int i = 0; i < aa50Lst.size(); i++) {
/* 439 */         Aa50 aa50 = aa50Lst.get(i);
/* 440 */         Query query_ac30 = sess.createQuery("from Ac30 a where a.aaz308=:aaz308");
/* 441 */         query_ac30.setLong("aaz308", aa50.getAaz308().longValue());
/* 442 */         List<Ac30> ac30Lst = query_ac30.list();
/* 443 */         if (ac30Lst.size() > 0) {
/* 444 */           Ac30 ac30 = ac30Lst.get(0);
/* 445 */           Query query_ac31 = sess.createQuery("from Ac31 a where a.aaz308=:aaz308");
/* 446 */           query_ac31.setLong("aaz308", ac30.getAaz308().longValue());
/* 447 */           List<Ac31> ac31Lst = query_ac31.list();
/* 448 */           for (int j = 0; j < ac31Lst.size(); j++) {
/* 449 */             dto.getClass(); ArchiveQueryDTO.ArchiveQueryInsureChangePara p = new ArchiveQueryDTO.ArchiveQueryInsureChangePara(dto);
/* 450 */             Ac31 ac31 = ac31Lst.get(j);
/* 451 */             p.setAae123(ac31.getAae123());
/* 452 */             p.setAae124(ac31.getAae124());
/* 453 */             if (ac31.getAae122().toUpperCase().equalsIgnoreCase("AAA029")) {
/* 454 */               p.setAae123(CodeManager.getValueByCode("AAA029", ac31.getAae123()));
/* 455 */               p.setAae124(CodeManager.getValueByCode("AAA029", ac31.getAae124()));
/*     */             } 
/* 457 */             if (ac31.getAae122().toUpperCase().equalsIgnoreCase("AAA130")) {
/* 458 */               p.setAae123(CodeManager.getValueByCode("AAA130", ac31.getAae123()));
/* 459 */               p.setAae124(CodeManager.getValueByCode("AAA130", ac31.getAae124()));
/*     */             } 
/* 461 */             if (ac31.getAae122().toUpperCase().equalsIgnoreCase("AAC004")) {
/* 462 */               p.setAae123(CodeManager.getValueByCode("AAC004", ac31.getAae123()));
/* 463 */               p.setAae124(CodeManager.getValueByCode("AAC004", ac31.getAae124()));
/*     */             } 
/* 465 */             if (ac31.getAae122().toUpperCase().equalsIgnoreCase("AAC009")) {
/* 466 */               p.setAae123(CodeManager.getValueByCode("AAC009", ac31.getAae123()));
/* 467 */               p.setAae124(CodeManager.getValueByCode("AAC009", ac31.getAae124()));
/*     */             } 
/* 469 */             if (ac31.getAae122().toUpperCase().equalsIgnoreCase("AAC012")) {
/* 470 */               p.setAae123(CodeManager.getValueByCode("AAC012", ac31.getAae123()));
/* 471 */               p.setAae124(CodeManager.getValueByCode("AAC012", ac31.getAae124()));
/*     */             } 
/* 473 */             if (ac31.getAae122().toUpperCase().equalsIgnoreCase("AAC014")) {
/* 474 */               p.setAae123(CodeManager.getValueByCode("AAC014", ac31.getAae123()));
/* 475 */               p.setAae124(CodeManager.getValueByCode("AAC014", ac31.getAae124()));
/*     */             } 
/* 477 */             if (ac31.getAae122().toUpperCase().equalsIgnoreCase("AAC015")) {
/* 478 */               p.setAae123(CodeManager.getValueByCode("AAC015", ac31.getAae123()));
/* 479 */               p.setAae124(CodeManager.getValueByCode("AAC015", ac31.getAae124()));
/*     */             } 
/* 481 */             if (ac31.getAae122().toUpperCase().equalsIgnoreCase("AAC017")) {
/* 482 */               p.setAae123(CodeManager.getValueByCode("AAC017", ac31.getAae123()));
/* 483 */               p.setAae124(CodeManager.getValueByCode("AAC017", ac31.getAae124()));
/*     */             } 
/* 485 */             if (ac31.getAae122().toUpperCase().equalsIgnoreCase("AAC020")) {
/* 486 */               p.setAae123(CodeManager.getValueByCode("AAC020", ac31.getAae123()));
/* 487 */               p.setAae124(CodeManager.getValueByCode("AAC020", ac31.getAae124()));
/*     */             } 
/* 489 */             if (ac31.getAae122().toUpperCase().equalsIgnoreCase("AAC011")) {
/* 490 */               p.setAae123(CodeManager.getValueByCode("AAC011", ac31.getAae123()));
/* 491 */               p.setAae124(CodeManager.getValueByCode("AAC011", ac31.getAae124()));
/*     */             } 
/* 493 */             p.setAae121(ac31.getAae121());
/* 494 */             pLst.add(p);
/*     */           } 
/*     */         } 
/*     */       } 
/* 498 */       dto.setAc31Lst(pLst);
/*     */     } 
/* 500 */     if (propertyFlag.booleanValue()) {
/* 501 */       Query query_aa50_2 = sess.createQuery("from Aa50 a where a.aaz002=:aaz002 and a.aaz309=:aaz309");
/* 502 */       query_aa50_2.setLong("aaz002", aaz002.longValue());
/* 503 */       query_aa50_2.setString("aaz309", "AC30");
/* 504 */       List<Aa50> aa50_2Lst = query_aa50_2.list();
/* 505 */       List<ArchiveQueryDTO.ArchiveQueryInsureChangePara> p2Lst = new ArrayList<ArchiveQueryDTO.ArchiveQueryInsureChangePara>();
/*     */       
/* 507 */       for (int i = 0; i < aa50_2Lst.size(); i++) {
/* 508 */         Aa50 aa50 = aa50_2Lst.get(i);
/* 509 */         Query query_ac30 = sess.createQuery("from Ac30 a where a.aaz308=:aaz308");
/* 510 */         query_ac30.setLong("aaz308", aa50.getAaz308().longValue());
/* 511 */         List<Ac30> ac30Lst = query_ac30.list();
/* 512 */         if (ac30Lst.size() > 0) {
/* 513 */           Ac30 ac30 = ac30Lst.get(0);
/* 514 */           Query query_ac31 = sess.createQuery("from Ac31 a where a.aaz308=:aaz308");
/* 515 */           query_ac31.setLong("aaz308", ac30.getAaz308().longValue());
/* 516 */           List<Ac31> ac31Lst = query_ac31.list();
/* 517 */           for (int j = 0; j < ac31Lst.size(); j++) {
/* 518 */             dto.getClass(); ArchiveQueryDTO.ArchiveQueryInsureChangePara p = new ArchiveQueryDTO.ArchiveQueryInsureChangePara(dto);
/* 519 */             Ac31 ac31 = ac31Lst.get(j);
/* 520 */             p.setAae123(ac31.getAae123());
/* 521 */             p.setAae124(ac31.getAae124());
/* 522 */             if (ac31.getAae122().toUpperCase().equalsIgnoreCase("AAC019")) {
/* 523 */               p.setAae123(CodeManager.getValueByCode("AAC019", ac31.getAae123()));
/* 524 */               p.setAae124(CodeManager.getValueByCode("AAC019", ac31.getAae124()));
/*     */             } 
/* 526 */             if (ac31.getAae122().toUpperCase().equalsIgnoreCase("EAC076")) {
/* 527 */               p.setAae123(CodeManager.getValueByCode("EAC076", ac31.getAae123()));
/* 528 */               p.setAae124(CodeManager.getValueByCode("EAC076", ac31.getAae124()));
/*     */             } 
/* 530 */             if (ac31.getAae122().toUpperCase().equalsIgnoreCase("AAC013")) {
/* 531 */               p.setAae123(CodeManager.getValueByCode("AAC013", ac31.getAae123()));
/* 532 */               p.setAae124(CodeManager.getValueByCode("AAC013", ac31.getAae124()));
/*     */             } 
/* 534 */             if (ac31.getAae122().toUpperCase().equalsIgnoreCase("AAA152")) {
/* 535 */               p.setAae123(CodeManager.getValueByCode("AAA152", ac31.getAae123()));
/* 536 */               p.setAae124(CodeManager.getValueByCode("AAA152", ac31.getAae124()));
/*     */             } 
/* 538 */             if (ac31.getAae122().toUpperCase().equalsIgnoreCase("AAA154")) {
/* 539 */               p.setAae123(CodeManager.getValueByCode("AAA154", ac31.getAae123()));
/* 540 */               p.setAae124(CodeManager.getValueByCode("AAA154", ac31.getAae124()));
/*     */             } 
/* 542 */             if (ac31.getAae122().toUpperCase().equalsIgnoreCase("EAC075")) {
/* 543 */               p.setAae123(CodeManager.getValueByCode("EAC075", ac31.getAae123()));
/* 544 */               p.setAae124(CodeManager.getValueByCode("EAC075", ac31.getAae124()));
/*     */             } 
/* 546 */             if (ac31.getAae122().toUpperCase().equalsIgnoreCase("EAC078")) {
/* 547 */               p.setAae123(CodeManager.getValueByCode("EAC078", ac31.getAae123()));
/* 548 */               p.setAae124(CodeManager.getValueByCode("EAC078", ac31.getAae124()));
/*     */             } 
/* 550 */             if (ac31.getAae122().toUpperCase().equalsIgnoreCase("EAC077")) {
/* 551 */               p.setAae123(CodeManager.getValueByCode("EAC077", ac31.getAae123()));
/* 552 */               p.setAae124(CodeManager.getValueByCode("EAC077", ac31.getAae124()));
/*     */             } 
/* 554 */             if (ac31.getAae122().toUpperCase().equalsIgnoreCase("AKC021")) {
/* 555 */               p.setAae123(CodeManager.getValueByCode("AKC021", ac31.getAae123()));
/* 556 */               p.setAae124(CodeManager.getValueByCode("AKC021", ac31.getAae124()));
/*     */             } 
/* 558 */             if (ac31.getAae122().toUpperCase().equalsIgnoreCase("AAA179")) {
/* 559 */               p.setAae123(CodeManager.getValueByCode("AAA179", ac31.getAae123()));
/* 560 */               p.setAae124(CodeManager.getValueByCode("AAA179", ac31.getAae124()));
/*     */             } 
/* 562 */             p.setAae121(ac31.getAae121());
/* 563 */             p2Lst.add(p);
/*     */           } 
/*     */         } 
/*     */       } 
/* 567 */       dto.setAc31Lst(p2Lst);
/*     */     } 
/* 569 */     return dto;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\archivesmgmt\archivesbuild\bs\PropertyAlterBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
