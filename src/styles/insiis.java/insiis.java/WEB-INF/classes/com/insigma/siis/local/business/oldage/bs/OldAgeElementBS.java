/*     */ package WEB.com.insigma.siis.local.business.oldage.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.Arith;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PeopleInsuranceDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac02;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20ac25;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.AlertRetireEbentBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BankAccountInfoBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.LandlessInfoDTO;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.business.common.bs.YearPolicyParaBS;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.business.common.entity.Ae10;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.PersonnelCollectBS;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Ac43;
/*     */ import com.insigma.siis.local.business.oldage.bs.OldAgeElementComparator;
/*     */ import com.insigma.siis.local.business.oldage.bs.OldAgeElementDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.OldAgeElementLoadDTO;
/*     */ import com.insigma.siis.local.business.oldage.entity.Ic10;
/*     */ import com.insigma.siis.local.business.oldage.entity.Ic13;
/*     */ import com.insigma.siis.local.business.oldage.entity.Ic13Id;
/*     */ import com.insigma.siis.local.business.oldage.entity.Ica2;
/*     */ import com.insigma.siis.local.business.oldage.entity.Ica2Id;
/*     */ import com.insigma.siis.local.common.IEvent;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.insigma.siis.local.util.KeyAndValueDTO;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import java.sql.Connection;
/*     */ import java.sql.PreparedStatement;
/*     */ import java.sql.SQLException;
/*     */ import java.sql.Timestamp;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Collections;
/*     */ import java.util.Comparator;
/*     */ import java.util.Date;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Vector;
/*     */ import org.hibernate.Query;
/*     */ import org.hibernate.SQLQuery;
/*     */ 
/*     */ public class OldAgeElementBS extends BSSupport implements IEvent {
/*     */   List<OldAgeElementDTO> elementLst;
/*     */   
/*     */   public List<OldAgeElementDTO> getElementLst() {
/*  53 */     return this.elementLst;
/*     */   }
/*     */   public void setElementLst(List<OldAgeElementDTO> elementLst) {
/*  56 */     this.elementLst = elementLst;
/*     */   }
/*     */ 
/*     */   
/*     */   public OldAgeElementLoadDTO loadAzz001Info(Long aac001) throws AppException {
/*  61 */     PeopleInsuranceDTO personelDto = (new PersonnelCollectBS()).getPersonInsureInfoByStatus1(aac001);
/*  62 */     OldAgeElementLoadDTO dto = new OldAgeElementLoadDTO();
/*  63 */     dto.setAaz001(((Ac20ac25)personelDto.getAc20List().get(0)).getAaz001().toString());
/*     */     
/*  65 */     if (personelDto.getEac070().equals("0")) {
/*  66 */       if (personelDto.getAac008().equals("4")) {
/*  67 */         dto.setAae042(personelDto.getAae030());
/*     */       } else {
/*  69 */         dto.setAae042((new SysCal()).getOpym());
/*     */       } 
/*  71 */     } else if (personelDto.getEac070().equals("1")) {
/*  72 */       Long aic162 = (new AlertRetireEbentBS()).getTueiXTime(aac001);
/*  73 */       if (aic162 == null) {
/*  74 */         dto.setAae042((new SysCal()).getPjym());
/*     */       } else {
/*  76 */         dto.setAae042(aic162);
/*     */       } 
/*     */     } else {
/*  79 */       HBSession sess = HBUtil.getHBSession();
/*  80 */       String hql = "from Ic10 a where a.id.aac001=:aac001 and a.id.aae140=:aae140";
/*  81 */       Query query = sess.createQuery(hql);
/*  82 */       query.setLong("aac001", aac001.longValue());
/*  83 */       query.setString("aae140", personelDto.getAae140());
/*  84 */       Ic10 ic10 = (Ic10)query.uniqueResult();
/*  85 */       if (ic10 == null) {
/*  86 */         throw new AppException("璇ヤ汉鍛樼殑閫€浼戞。妗堜笉瀛樺湪锛?);
/*     */       }
/*  88 */       dto.setAae042(new Long(DateUtil.getYM(ic10.getAic162()).intValue()));
/*     */     } 
/*     */     
/*  91 */     return dto;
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
/*     */   public List<OldAgeElementDTO> newElementInfo(Long aac001, Long aaz159, Long aae042) throws AppException {
/* 103 */     HBSession sess = HBUtil.getHBSession();
/* 104 */     sess.flush();
/* 105 */     boolean flag1 = false;
/* 106 */     boolean flag2 = false;
/* 107 */     boolean flag3 = false;
/* 108 */     int last_month = DateUtil.addMonths(aae042.intValue(), -2);
/* 109 */     int second_month = DateUtil.addMonths(aae042.intValue(), -1);
/* 110 */     String hql_ac20 = "from Ac20 a where a.aaz159=:aaz159";
/* 111 */     Query query_ac20 = sess.createQuery(hql_ac20);
/* 112 */     query_ac20.setLong("aaz159", aaz159.longValue());
/* 113 */     List<Ac20> ac20list = query_ac20.list();
/* 114 */     Connection connection = null;
/* 115 */     PreparedStatement statement = null;
/* 116 */     CommonQueryBS common = new CommonQueryBS();
/*     */ 
/*     */     
/* 119 */     String Sql = "update ac43 set aae078 = ?,aae079 = ? where aaz223 = ?";
/* 120 */     if (((Ac20)ac20list.get(0)).getAaz001().longValue() != 1169L && ((Ac20)ac20list.get(0)).getAaz001().longValue() != 19471L) {
/* 121 */       SQLQuery query_ac43 = sess.createSQLQuery("select t.aaz223,t.aae003 from Ac43 t where t.aac001=" + aac001 + " and t.aae140='10' and t.aae003<=" + aae042 + " and t.aae003>=" + last_month + " and t.eac002='0' and t.aab033='2' and t.aae078='0'");
/* 122 */       Iterator<Object[]> ite = query_ac43.list().iterator();
/*     */       try {
/* 124 */         connection = sess.connection();
/* 125 */         connection.setAutoCommit(false);
/* 126 */         statement = common.getPreparedStatement(connection, Sql);
/* 127 */         while (ite.hasNext()) {
/* 128 */           Date aae079; Object[] obj = ite.next();
/* 129 */           if (Integer.valueOf(obj[1].toString()).intValue() == aae042.intValue()) {
/* 130 */             flag1 = true;
/* 131 */             aae079 = DateUtil.stringToDate(aae042 + "01", "yyyyMMdd");
/* 132 */           } else if (Integer.valueOf(obj[1].toString()).intValue() == second_month) {
/* 133 */             flag2 = true;
/* 134 */             aae079 = DateUtil.stringToDate(String.valueOf(second_month) + "01", "yyyyMMdd");
/*     */           } else {
/* 136 */             flag3 = true;
/* 137 */             aae079 = DateUtil.stringToDate(String.valueOf(last_month) + "01", "yyyyMMdd");
/*     */           } 
/* 139 */           String aae078 = "1";
/* 140 */           statement.setObject(1, aae078);
/* 141 */           statement.setObject(2, new Timestamp(aae079.getTime()));
/* 142 */           statement.setObject(3, obj[0]);
/* 143 */           statement.addBatch();
/*     */         } 
/* 145 */         statement.executeBatch();
/* 146 */       } catch (SQLException e) {
/* 147 */         common.isColse();
/* 148 */         throw new AppException("", e);
/*     */       } finally {
/* 150 */         common.isColse();
/*     */       } 
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 159 */     SQLQuery sQLQuery = HBUtil.getHBSession().createSQLQuery("select aae001,sum(aic020) aic020,sum(eac003) eac003,max(eae026) eae026,sum(eic002) eic002,sum(eic003) eic003,max(aaz001) aaz001 from ( select aae001,aic020,eac003,sbp_common.F_GetYearParam('02',aae001*100+1) eae026,eic002,eic003,aaz001 from (select aae001,sum(aic020) aic020,sum(eac003) eac003,sum(eic002) eic002,sum(eic003) eic003,max(aaz001) aaz001 from ( select floor(to_number(to_char(a.aae079,'yyyyMMdd'))/10000) aae001,sum(a.aic020) aic020,sum(a.eac003) eac003, round(sum(a.aic020)/sbp_common.F_GetYearParam('02',floor(to_number(to_char(a.aae079,'yyyyMMdd'))/10000)*100+1),5) eic002, round(sum(a.aic020)/sbp_common.F_GetYearParam('02',floor(to_number(to_char(a.aae079,'yyyyMMdd'))/10000)*100+1),5) eic003,max(a.aaz001) aaz001 from ac43 a where a.aae078<>'0' and a.eac002='0' and a.aac001=:aac001 and a.aaz159=:aaz159 and a.aae017='0' and (a.aaa121 IS NULL OR (a.aaa121<>'A20079' and a.aaa121<>'A21006' and a.aaa121<>'A21009')) group by floor(to_number(to_char(a.aae079,'yyyyMMdd'))/10000) union all select aae001,aic020,eac003,decode(sign(aic020-0),1,decode(sign(eic003-0.05*eac003),1,eic003,0.05*eac003),0) eic002,eic003,aaz001 from ( select floor(a.aae003/100) aae001,sum(a.aic020) aic020,sum(a.eac003) eac003, round(sum(a.aic020)/sbp_common.F_GetYearParam('02',floor(a.aae003/100)*100+1),5) eic003,max(a.aaz001) aaz001 from ac43 a where a.aae078<>'0' and a.eac002='0' and a.aac001=:aac001 and a.aaz159=:aaz159 and a.aae017='0' and a.aaa121='A20079' group by floor(a.aae003/100))  union all select aae001,aic020,eac003,eic003 eic002,eic003,aaz001 from ( select decode(floor(to_number(to_char(a.aae079,'yyyyMMdd'))/10000),2012,(Case When Floor(To_Number(To_Char(a.Aae079, 'yyyyMMdd')) / 100)>=201210 Then 2012 Else 2011 End),floor(to_number(to_char(a.aae079,'yyyyMMdd'))/10000)) aae001, sum(a.aic020) aic020,sum(a.eac003) eac003, round(sum(a.aic020)/sbp_common.F_GetYearParam('02',decode(floor(to_number(to_char(a.aae079,'yyyyMMdd'))/10000),2012,(Case When Floor(To_Number(To_Char(a.Aae079, 'yyyyMMdd')) / 100)>=201210 Then 2012 Else 2011 End),floor(to_number(to_char(a.aae079,'yyyyMMdd'))/10000))*100+1),5) eic003, max(a.aaz001) aaz001 from ac43 a where a.aae078<>'0' and a.eac002='0' and a.aac001=:aac001 and a.aaz159=:aaz159 and a.aae017='0' and a.aaa121 in ('A21006','A21009') group by decode(floor(to_number(to_char(a.aae079,'yyyyMMdd'))/10000),2012,(Case When Floor(To_Number(To_Char(a.Aae079, 'yyyyMMdd')) / 100)>=201210 Then 2012 Else 2011 End),floor(to_number(to_char(a.aae079,'yyyyMMdd'))/10000)))) group by aae001) union all select aae001,aic080 aic020,aic079 eac003,sbp_common.F_GetYearParam('02',aae001*100+1) eae026, round(aic080/sbp_common.F_GetYearParam('02',aae001*100+1),5) eic002,round(aic080/sbp_common.F_GetYearParam('02',aae001*100+1),5) eic003,aaz001 from ica5 where aac001=:aac001 and aae140='10' and aae001<=1997) group by aae001 order by aae001");
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 183 */     sQLQuery.setLong("aac001", aac001.longValue());
/* 184 */     sQLQuery.setLong("aaz159", aaz159.longValue());
/* 185 */     List<?> queryLst = sQLQuery.list();
/* 186 */     List<OldAgeElementDTO> elementLst = new ArrayList<OldAgeElementDTO>();
/* 187 */     if (queryLst.size() == 0) {
/* 188 */       return elementLst;
/*     */     }
/* 190 */     for (int i = 0; i < queryLst.size(); i++) {
/* 191 */       OldAgeElementDTO oldAgeElementDTO = new OldAgeElementDTO();
/* 192 */       oldAgeElementDTO.setAae001(Long.valueOf(String.valueOf(((Object[])queryLst.get(i))[0])));
/* 193 */       oldAgeElementDTO.setAic020(Double.valueOf(String.valueOf(((Object[])queryLst.get(i))[1])));
/* 194 */       oldAgeElementDTO.setEac003(Long.valueOf(String.valueOf(((Object[])queryLst.get(i))[2])));
/* 195 */       oldAgeElementDTO.setEae026(Double.valueOf(String.valueOf(((Object[])queryLst.get(i))[3])));
/* 196 */       oldAgeElementDTO.setEic002(Double.valueOf(String.valueOf(((Object[])queryLst.get(i))[4])));
/* 197 */       oldAgeElementDTO.setEic003(Double.valueOf(String.valueOf(((Object[])queryLst.get(i))[5])));
/*     */       
/* 199 */       if (i == queryLst.size() - 1 && ((Ac20)ac20list.get(0)).getAaz001().longValue() == 1169L) {
/* 200 */         oldAgeElementDTO.setAaz001(Long.valueOf(1169L));
/*     */       } else {
/* 202 */         oldAgeElementDTO.setAaz001(Long.valueOf(String.valueOf(((Object[])queryLst.get(i))[6])));
/*     */       } 
/* 204 */       oldAgeElementDTO.setAac001(aac001);
/*     */       
/* 206 */       if (oldAgeElementDTO.getEic002() != oldAgeElementDTO.getEic003() && oldAgeElementDTO.getEic002().doubleValue() > Arith.mul(0.05D, oldAgeElementDTO.getEac003().longValue())) {
/* 207 */         oldAgeElementDTO.setEic002(Double.valueOf(Arith.mul(0.05D, oldAgeElementDTO.getEac003().longValue())));
/*     */       }
/*     */       
/* 210 */       if (oldAgeElementDTO.getEic002() != oldAgeElementDTO.getEic003() && oldAgeElementDTO.getEic003().doubleValue() > Arith.mul(0.05D, oldAgeElementDTO.getEac003().longValue())) {
/* 211 */         oldAgeElementDTO.setEic002(oldAgeElementDTO.getEic003());
/*     */       }
/*     */ 
/*     */ 
/*     */       
/* 216 */       elementLst.add(oldAgeElementDTO);
/*     */     } 
/*     */ 
/*     */     
/* 220 */     String hql_ac01 = "from Ac01 a where a.aac001=:aac001";
/* 221 */     Query query_ac01 = sess.createQuery(hql_ac01);
/* 222 */     query_ac01.setLong("aac001", aac001.longValue());
/* 223 */     Ac01 ac01 = (Ac01)query_ac01.uniqueResult();
/*     */     
/* 225 */     if (ac01.getAac007() == null) {
/* 226 */       throw new AppException("璇ヤ汉鍛樼殑鈥滃弬鍔犲伐浣滄椂闂粹€濅负绌猴紒");
/*     */     }
/*     */     
/* 229 */     Long aac007 = Long.valueOf(ac01.getAac007().longValue() / 100L);
/* 230 */     String hql_ac02 = "from Ac02 a where a.aaz159=:aaz159";
/* 231 */     Query query_ac02 = sess.createQuery(hql_ac02);
/* 232 */     query_ac02.setLong("aaz159", aaz159.longValue());
/* 233 */     Ac02 ac02 = (Ac02)query_ac02.uniqueResult();
/*     */     
/* 235 */     if (ac02.getAic001() == null) {
/* 236 */       throw new AppException("璇ヤ汉鍛樼殑鈥滃吇鑰佽鍚岀即璐规湀鏁扳€濅负绌猴紒");
/*     */     }
/* 238 */     Long aic001 = ac02.getAic001();
/*     */     
/* 240 */     int begin_date = DateUtil.addMonths(aac007.intValue(), aic001.intValue());
/*     */     
/* 242 */     LandlessInfoDTO dto = (new BankAccountInfoBS()).loadLandFeeList(aac001);
/* 243 */     if (dto.getEic020().longValue() > 0L && 
/* 244 */       begin_date < DateUtil.addMonths((new Integer(dto.getAae031())).intValue(), 1)) {
/* 245 */       begin_date = DateUtil.addMonths((new Integer(dto.getAae031())).intValue(), 1);
/*     */     }
/*     */ 
/*     */ 
/*     */     
/* 250 */     int begin_year = begin_date / 100;
/* 251 */     if (begin_year < 1988) {
/* 252 */       begin_year = 1988;
/*     */     }
/* 254 */     if (aae042.toString().length() < 4)
/* 255 */       throw new AppException("缁堟鏃堕棿涓嶈兘灏忎簬4浣?); 
/* 256 */     int end_year = Integer.valueOf(aae042.toString().substring(0, 4)).intValue();
/*     */ 
/*     */ 
/*     */     
/* 260 */     if (((OldAgeElementDTO)elementLst.get(elementLst.size() - 1)).getAae001().intValue() > end_year) {
/* 261 */       end_year = ((OldAgeElementDTO)elementLst.get(elementLst.size() - 1)).getAae001().intValue();
/*     */     }
/*     */ 
/*     */ 
/*     */     
/* 266 */     boolean flag = true;
/* 267 */     while (begin_year <= end_year) {
/* 268 */       for (OldAgeElementDTO o : elementLst) {
/*     */         
/* 270 */         if (o.getAae001().intValue() == begin_year) {
/* 271 */           flag = false;
/*     */           
/*     */           break;
/*     */         } 
/*     */       } 
/* 276 */       if (flag) {
/* 277 */         OldAgeElementDTO oldAgeElementDTO = new OldAgeElementDTO();
/* 278 */         oldAgeElementDTO.setAae001(new Long(begin_year));
/* 279 */         oldAgeElementDTO.setAic020(new Double(0.0D));
/* 280 */         oldAgeElementDTO.setEac003(new Long(0L));
/* 281 */         oldAgeElementDTO.setEae026(Double.valueOf((new YearPolicyParaBS()).getYearPolicyPara("02", new Long((begin_year * 100 + 1)))));
/* 282 */         oldAgeElementDTO.setEic003(new Double(0.0D));
/* 283 */         oldAgeElementDTO.setEic002(new Double(0.0D));
/* 284 */         oldAgeElementDTO.setAaz001(loadFeeList_new(aac001, new Long(begin_year)));
/* 285 */         oldAgeElementDTO.setAac001(aac001);
/* 286 */         elementLst.add(oldAgeElementDTO);
/*     */       } 
/* 288 */       flag = true;
/* 289 */       begin_year++;
/*     */     } 
/*     */     
/* 292 */     OldAgeElementComparator oldAgeElementComparator = new OldAgeElementComparator();
/* 293 */     Collections.sort(elementLst, (Comparator<? super OldAgeElementDTO>)oldAgeElementComparator);
/*     */     
/* 295 */     if (flag1 || flag2 || flag3) {
/* 296 */       SQLQuery query_ac43 = sess.createSQLQuery("select t.aaz223,t.aae003 from Ac43 t where t.aac001=" + aac001 + " and t.aae140='10' and t.aae003<=" + aae042 + " and t.aae003>=" + last_month + " and t.eac002='0' and t.aab033='2'");
/* 297 */       Iterator<Object[]> ite = query_ac43.list().iterator();
/*     */       try {
/* 299 */         connection = sess.connection();
/* 300 */         connection.setAutoCommit(false);
/* 301 */         statement = common.getPreparedStatement(connection, Sql);
/* 302 */         while (ite.hasNext()) {
/* 303 */           Date aae079; String aae078; Object[] obj = ite.next();
/* 304 */           if (Integer.valueOf(obj[1].toString()).intValue() == aae042.intValue()) {
/* 305 */             if (flag1) {
/* 306 */               aae078 = "0";
/* 307 */               aae079 = null;
/*     */             } else {
/*     */               continue;
/*     */             } 
/* 311 */           } else if (Integer.valueOf(obj[1].toString()).intValue() == second_month) {
/* 312 */             if (flag2) {
/* 313 */               aae078 = "0";
/* 314 */               aae079 = null;
/*     */             } else {
/*     */               
/*     */               continue;
/*     */             } 
/* 319 */           } else if (flag3) {
/* 320 */             aae078 = "0";
/* 321 */             aae079 = null;
/*     */           } else {
/*     */             continue;
/*     */           } 
/*     */           
/* 326 */           statement.setObject(1, aae078);
/* 327 */           statement.setObject(2, aae079);
/* 328 */           statement.setObject(3, obj[0]);
/* 329 */           statement.addBatch();
/*     */         } 
/* 331 */         statement.executeBatch();
/* 332 */       } catch (SQLException e) {
/* 333 */         common.isColse();
/* 334 */         throw new AppException("", e);
/*     */       } finally {
/* 336 */         common.isColse();
/*     */       } 
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 344 */     return elementLst;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Long loadFeeList(Long aac001, Long aae001) throws AppException {
/* 350 */     HBSession session = HBUtil.getHBSession();
/*     */     
/* 352 */     String hql_ae10 = "from Ae10 a where a.aaz001=:aaz001";
/* 353 */     Query query_ae10 = session.createQuery(hql_ae10);
/* 354 */     query_ae10.setLong("aaz001", 1169L);
/* 355 */     Ae10 ae10 = (Ae10)query_ae10.uniqueResult();
/* 356 */     Long aaz001_zd = null;
/* 357 */     if (ae10 == null) {
/* 358 */       aaz001_zd = new Long(0L);
/*     */     } else {
/* 360 */       aaz001_zd = ae10.getAaz001();
/*     */     } 
/*     */     
/* 363 */     StringBuffer sql = new StringBuffer();
/* 364 */     sql.append("select nvl(count(*),0) aae022,nvl(max(aaz001),0) aaz001 from ac43 WHERE aac001=" + aac001 + " and aae140 in ('10','11') and eac002='0' and floor(aae003/100)=" + aae001);
/* 365 */     CommonQueryBS query1 = new CommonQueryBS();
/* 366 */     query1.setConnection(session.connection());
/* 367 */     query1.setQuerySQL(sql.toString());
/* 368 */     Vector<?> vector = query1.query();
/* 369 */     Iterator<?> iterator = vector.iterator();
/* 370 */     if (iterator.hasNext()) {
/* 371 */       HashMap tmp = (HashMap)iterator.next();
/* 372 */       if (Long.valueOf(tmp.get("aae022").toString()).longValue() == 0L) {
/* 373 */         return aaz001_zd;
/*     */       }
/* 375 */       return Long.valueOf(tmp.get("aaz001").toString());
/*     */     } 
/*     */ 
/*     */     
/* 379 */     return new Long(0L);
/*     */   }
/*     */ 
/*     */   
/*     */   public Long loadFeeList_new(Long aac001, Long aae001) throws AppException {
/* 384 */     HBSession session = HBUtil.getHBSession();
/*     */     
/* 386 */     String hql_ae10 = "from Ae10 a where a.aaz001=:aaz001";
/* 387 */     Query query_ae10 = session.createQuery(hql_ae10);
/* 388 */     query_ae10.setLong("aaz001", 1169L);
/* 389 */     Ae10 ae10 = (Ae10)query_ae10.uniqueResult();
/* 390 */     Long aaz001_zd = null;
/* 391 */     if (ae10 == null) {
/* 392 */       aaz001_zd = new Long(0L);
/*     */     } else {
/* 394 */       aaz001_zd = ae10.getAaz001();
/*     */     } 
/*     */     
/* 397 */     StringBuffer sql = new StringBuffer();
/* 398 */     sql.append("select nvl(min(aaz001),0) aaz001 from ac43 where aac001=" + aac001 + " and aae140 in ('10','11') and eac002='0' and aae003=(select max(aae003) from ac43 WHERE aac001=" + aac001 + " and aae140 in ('10','11') and eac002='0' and floor(aae003/100)<=" + aae001 + ")");
/* 399 */     CommonQueryBS query1 = new CommonQueryBS();
/* 400 */     query1.setConnection(session.connection());
/* 401 */     query1.setQuerySQL(sql.toString());
/* 402 */     Vector<?> vector = query1.query();
/* 403 */     Iterator<?> iterator = vector.iterator();
/* 404 */     if (iterator.hasNext()) {
/* 405 */       HashMap tmp = (HashMap)iterator.next();
/* 406 */       return Long.valueOf(tmp.get("aaz001").toString());
/*     */     } 
/*     */ 
/*     */     
/* 410 */     return aaz001_zd;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<OldAgeElementDTO> retriveElementsInfo(Long aac001) throws AppException {
/* 420 */     List<OldAgeElementDTO> elementLst = new ArrayList<OldAgeElementDTO>();
/* 421 */     List<Ic13> ic13Lst = HBUtil.getHBSession().createQuery("from Ic13 t where t.id.aac001=:aac001").setLong("aac001", aac001.longValue()).list();
/* 422 */     for (int i = 0; i < ic13Lst.size(); i++) {
/* 423 */       OldAgeElementDTO oldAgeElementDTO = new OldAgeElementDTO();
/* 424 */       BeanUtil.propertyCopy(ic13Lst.get(i), oldAgeElementDTO);
/* 425 */       oldAgeElementDTO.setAac001(((Ic13)ic13Lst.get(i)).getId().getAac001());
/* 426 */       oldAgeElementDTO.setAae001(((Ic13)ic13Lst.get(i)).getId().getAae001());
/* 427 */       elementLst.add(oldAgeElementDTO);
/*     */     } 
/* 429 */     return elementLst;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String checkChargeOrNot(Long aac001) throws AppException {
/* 439 */     SysCal sys = new SysCal();
/* 440 */     Long aae002 = DateUtil.addMonths(sys, -2, 3);
/* 441 */     HBSession sess = HBUtil.getHBSession();
/* 442 */     Query query = sess.createQuery("from Ac43 where aac001=" + aac001 + " and aae140<'20' and aae003<=" + aae002 + " and aae078='0' and eac002='0' and aae017='0'");
/* 443 */     String str = null;
/* 444 */     List<Ac43> list = null;
/* 445 */     if (query.list().size() > 0) {
/* 446 */       list = query.list();
/* 447 */       str = "璇ヤ汉鍛樹互涓嬫湀浠藉吇鑰佸瓨鍦ㄦ瑺璐癸細" + ((Ac43)list.get(0)).getAae003();
/*     */       
/* 449 */       for (int i = 1; i < list.size(); i++) {
/* 450 */         str = String.valueOf(str) + "," + ((Ac43)list.get(i)).getAae003();
/*     */       }
/*     */     }
/*     */     else {
/*     */       
/* 455 */       str = "涓嶅瓨鍦ㄥ吇鑰佹瑺璐?;
/* 456 */     }  return str;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit() throws AppException {
/* 463 */     HBSession sess = HBUtil.getHBSession();
/* 464 */     if (this.elementLst.size() == 0) {
/*     */       return;
/*     */     }
/* 467 */     List<Ic13> ic13Lst = sess.createQuery("from Ic13 t where t.id.aac001=:aac001").setLong("aac001", ((OldAgeElementDTO)this.elementLst.get(0)).getAac001().longValue()).list();
/* 468 */     for (int j = 0; j < ic13Lst.size(); j++) {
/* 469 */       sess.delete(ic13Lst.get(j));
/*     */     }
/* 471 */     for (int i = 0; i < this.elementLst.size(); i++) {
/* 472 */       Ic13 ic13 = new Ic13();
/* 473 */       Ic13Id id = new Ic13Id();
/* 474 */       BeanUtil.propertyCopy(this.elementLst.get(i), ic13);
/* 475 */       BeanUtil.propertyCopy(this.elementLst.get(i), id);
/* 476 */       ic13.setId(id);
/* 477 */       sess.save(ic13);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void load(Long aaz308) throws AppException {
/* 487 */     List<Ica2> ica2Lst = HBUtil.getHBSession().createQuery("from Ica2 t where t.id.aaz308=:aaz308").setLong("aaz308", aaz308.longValue()).list();
/* 488 */     this.elementLst = new ArrayList<OldAgeElementDTO>();
/* 489 */     for (int i = 0; i < ica2Lst.size(); i++) {
/* 490 */       OldAgeElementDTO oldAgeElementDTO = new OldAgeElementDTO();
/* 491 */       BeanUtil.propertyCopy(ica2Lst.get(i), oldAgeElementDTO);
/* 492 */       oldAgeElementDTO.setAac001(((Ica2)ica2Lst.get(i)).getId().getAac001());
/* 493 */       oldAgeElementDTO.setAae001(((Ica2)ica2Lst.get(i)).getId().getAae001());
/* 494 */       oldAgeElementDTO.setAaz308(aaz308);
/* 495 */       this.elementLst.add(oldAgeElementDTO);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Object save() throws AppException {
/* 502 */     for (int i = 0; i < this.elementLst.size(); i++) {
/* 503 */       Ica2 ica2 = new Ica2();
/* 504 */       BeanUtil.propertyCopy(this.elementLst.get(i), ica2);
/* 505 */       Ica2Id id = new Ica2Id();
/* 506 */       id.setAac001(((OldAgeElementDTO)this.elementLst.get(i)).getAac001());
/* 507 */       id.setAae001(((OldAgeElementDTO)this.elementLst.get(i)).getAae001());
/* 508 */       id.setAaz308(((OldAgeElementDTO)this.elementLst.get(i)).getAaz308());
/* 509 */       ica2.setId(id);
/* 510 */       HBUtil.getHBSession().save(ica2);
/*     */     } 
/*     */     
/* 513 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public KeyAndValueDTO<String, String> personHjandState(Long aac001) throws AppException {
/* 522 */     HBSession sess = HBUtil.getHBSession();
/* 523 */     String sql = "select distinct nvl(a.aac010,0) aac010,b.eac070,b.aac008,c.aac031 from ac01 a,ac02 b,ac20 c where a.aac001=" + 
/* 524 */       aac001 + " and b.aac001=a.aac001 and c.aac001=a.aac001";
/* 525 */     CommonQueryBS query1 = new CommonQueryBS();
/* 526 */     query1.setConnection(sess.connection());
/* 527 */     query1.setQuerySQL(sql);
/* 528 */     Vector<?> vector = query1.query();
/* 529 */     Iterator<?> iterator = vector.iterator();
/* 530 */     String aac010 = null;
/* 531 */     String eac070 = null;
/* 532 */     String aac008 = null;
/* 533 */     String aac031 = null;
/* 534 */     String state = null;
/* 535 */     if (iterator.hasNext()) {
/* 536 */       HashMap tmp = (HashMap)iterator.next();
/* 537 */       aac010 = tmp.get("aac010").toString();
/* 538 */       eac070 = tmp.get("eac070").toString();
/* 539 */       aac008 = tmp.get("aac008").toString();
/* 540 */       aac031 = tmp.get("aac031").toString();
/*     */     } 
/* 542 */     if ("".equalsIgnoreCase(aac010) || aac010 == null) {
/* 543 */       throw new AppException("鎴峰彛鎵€鍦ㄥ湴涓虹┖,涓嶈兘鎵撳嵃");
/*     */     }
/* 545 */     if ("0".equalsIgnoreCase(eac070)) {
/*     */       
/* 547 */       if ("1".equalsIgnoreCase(aac008) && ("1".equalsIgnoreCase(aac031) || "2".equalsIgnoreCase(aac031))) {
/*     */         
/* 549 */         state = "鍦ㄨ亴";
/* 550 */         throw new AppException("鏈夊弬淇濆崟浣嶅湪淇?涓嶈兘鎵撳嵃");
/*     */       } 
/*     */ 
/*     */       
/* 554 */       state = "涓柇";
/*     */     }
/*     */     else {
/*     */       
/* 558 */       state = "闈炲湪鑱岃亴宸?;
/* 559 */     }  if ("0".equalsIgnoreCase(aac010))
/* 560 */       aac010 = ""; 
/* 561 */     KeyAndValueDTO<String, String> dto = new KeyAndValueDTO();
/* 562 */     dto.setKey(aac010);
/* 563 */     dto.setValue(state);
/* 564 */     return dto;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\oldage\bs\OldAgeElementBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
