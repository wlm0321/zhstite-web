/*     */ package WEB.com.insigma.siis.local.business.fundcollect.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.comm.CommQueryBS;
/*     */ import com.insigma.odin.framework.comm.query.PageQueryData;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.Arith;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.OrgArchiveregEventBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonInsuranceDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac02;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac04;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.ArchivesCommonBS;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.business.common.search.SearchDTO;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.PaymentWageDeclareDTO;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Aa20;
/*     */ import com.insigma.siis.local.common.IEvent;
/*     */ import com.insigma.siis.local.module.fundcollection.paymentwageimport.PaymentWageImportDTO;
/*     */ import com.insigma.siis.local.module.fundcollection.paymentwageparamaintain.PaymentWageParaMaiatainDTO;
/*     */ import com.insigma.siis.local.module.fundcollection.paymentwagequery.PaymentWageQueryDTO;
/*     */ import com.insigma.siis.local.util.CopyEventBeanExtends;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import java.sql.CallableStatement;
/*     */ import java.text.SimpleDateFormat;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Date;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Vector;
/*     */ import net.sf.json.JSONObject;
/*     */ import org.hibernate.Criteria;
/*     */ import org.hibernate.Query;
/*     */ import org.hibernate.criterion.Criterion;
/*     */ import org.hibernate.criterion.Restrictions;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class PaymentWageDeclareEventBS
/*     */   implements IEvent
/*     */ {
/*     */   public void audit() throws AppException {}
/*     */   
/*     */   public void load(Long aaz308) throws AppException {}
/*     */   
/*     */   public Object save() throws AppException {
/*  64 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public List<PaymentWageImportDTO> getOrgPerson(Long aaz001, String aae140) throws AppException {
/*  70 */     HBSession sess = HBUtil.getHBSession();
/*  71 */     SysCal syscal = new SysCal();
/*  72 */     Integer year = Integer.valueOf(Integer.parseInt(syscal.getOpym().toString().substring(0, 4)) - 1);
/*  73 */     Long aae003 = Long.valueOf(String.valueOf(year.toString()) + "12");
/*  74 */     String sql = "select rownum num,aac001,eac001,aac003,aae135 from ( select  distinct a.aac001,b.eac001,b.aac003,b.aae135 from ac43 a,ac01 b  where b.aac001=a.aac001 and a.aaz001=" + 
/*  75 */       aaz001 + " and a.aae003=" + aae003 + " and a.eac002='0' and a.aaa115='1'";
/*  76 */     if (aae140 != null && !"".equalsIgnoreCase(aae140)) {
/*  77 */       sql = String.valueOf(sql) + " and a.aae140='" + aae140 + "'";
/*     */     } else {
/*  79 */       sql = String.valueOf(sql) + " and a.aae140 in('10','11')";
/*  80 */     }  sql = String.valueOf(sql) + " order by b.eac001 )";
/*  81 */     if (aaz001.longValue() == 241749L && (new SimpleDateFormat("yyyy")).format(new Date()).equals("2019")) {
/*  82 */       sql = "select rownum num,aac001,eac001,aac003,aae135 from ( select  distinct a.aac001,b.eac001,b.aac003,b.aae135 from ac20 a,ac01 b where b.aac001=a.aac001 and a.aaz001=241749 and a.aae140='10' and aac031='1' order by eac001)";
/*     */     }
/*     */     
/*  85 */     List<PaymentWageImportDTO> dtoLst = new ArrayList<PaymentWageImportDTO>();
/*  86 */     List<HashMap> hpLst = ArchivesCommonBS.getQueryInfoByManulSQL(sql);
/*  87 */     for (int i = 0; i < hpLst.size(); i++) {
/*  88 */       PaymentWageImportDTO toObj = new PaymentWageImportDTO();
/*  89 */       HashMap hp = hpLst.get(i);
/*  90 */       CopyIgnoreProperty.copyHashMap(hp, toObj);
/*  91 */       dtoLst.add(toObj);
/*     */     } 
/*  93 */     return dtoLst;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public PaymentWageDeclareDTO getPersonPaymentInfo(Long aac001) throws AppException {
/* 102 */     HBSession sess = HBUtil.getHBSession();
/* 103 */     Query query = sess.createQuery("select sum(a.eac003),a.aae180 from Ac43 a where a.aaz159=(select b.aaz159 from Ac02 b where b.aac001=:aac001 and b.aac008='1' and b.aae140<>'21' and rownum=1) and to_char(a.aae079,'yyyy')=:year group by a.aae180 order by a.aae180 desc");
/*     */ 
/*     */     
/* 106 */     query.setLong("aac001", aac001.longValue());
/* 107 */     SysCal syscal = new SysCal();
/* 108 */     query.setString("year", DateUtil.addMonths(syscal, -12, 3).toString().substring(0, 4));
/* 109 */     Iterator<?> iterator = query.iterate();
/* 110 */     PaymentWageDeclareDTO dto = new PaymentWageDeclareDTO();
/* 111 */     if (iterator.hasNext()) {
/* 112 */       Object[] tmp = (Object[])iterator.next();
/* 113 */       dto.setEac003_lastyear((Long)tmp[0]);
/* 114 */       dto.setAac040_lastyear((Double)tmp[1]);
/* 115 */       dto.setAae180_lastyear(Double.valueOf(Arith.mul(dto.getAac040_lastyear().doubleValue(), Double.parseDouble(tmp[0].toString()))));
/*     */     } 
/* 117 */     Query query_ac04 = sess.createQuery("from Ac04 a where a.aac001=:aac001 and a.aae001=:aae001");
/* 118 */     query_ac04.setLong("aac001", aac001.longValue());
/* 119 */     query_ac04.setLong("aae001", Long.valueOf(syscal.getOpym().toString().substring(0, 4)).longValue());
/* 120 */     Ac04 ac04 = (Ac04)query_ac04.uniqueResult();
/* 121 */     dto.setAac040(ac04.getAac040());
/*     */     
/* 123 */     dto.setAic020(ac04.getAic020());
/* 124 */     return dto;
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
/*     */   public List<PaymentWageParaMaiatainDTO> getPaymentWageParaInfo(String aab019, String eaz002) throws AppException {
/* 136 */     HBSession sess = HBUtil.getHBSession();
/* 137 */     Criteria cr = sess.getSession().createCriteria(Aa20.class);
/* 138 */     cr.add((Criterion)Restrictions.eq("aab019", aab019));
/* 139 */     cr.add((Criterion)Restrictions.eq("eaz002", eaz002));
/* 140 */     List<Aa20> aa20Lst = cr.list();
/* 141 */     List<PaymentWageParaMaiatainDTO> paraLst = new ArrayList<PaymentWageParaMaiatainDTO>();
/* 142 */     for (int i = 0; i < aa20Lst.size(); i++) {
/* 143 */       Aa20 aa20 = aa20Lst.get(i);
/* 144 */       PaymentWageParaMaiatainDTO dto = new PaymentWageParaMaiatainDTO();
/* 145 */       dto.setAab019(aab019);
/* 146 */       dto.setAae013(aa20.getAae013());
/* 147 */       dto.setAae140(aa20.getAae140());
/* 148 */       dto.setEaz001(aa20.getEaz001());
/* 149 */       dto.setEaz002(eaz002);
/* 150 */       paraLst.add(dto);
/*     */     } 
/* 152 */     return paraLst;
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
/*     */   public void savePaymentWagePara(JSONObject jObj, String aab019, String eaz002) throws AppException {
/* 164 */     HBSession sess = HBUtil.getHBSession();
/* 165 */     String aae140 = jObj.getString("aae140");
/* 166 */     String eaz001 = jObj.getString("eaz001");
/* 167 */     String aae013 = jObj.getString("aae013");
/* 168 */     Query query = sess.createQuery("from Aa20 a where a.aab019=:aab019 and a.aae140=:aae140 and a.eaz002=:eaz002");
/* 169 */     query.setString("aab019", aab019);
/* 170 */     query.setString("aae140", aae140);
/* 171 */     query.setString("eaz002", eaz002);
/* 172 */     List<Aa20> aa20Lst = query.list();
/* 173 */     if (aa20Lst.size() > 0) {
/* 174 */       for (int i = 0; i < aa20Lst.size(); i++) {
/* 175 */         Aa20 aa20 = aa20Lst.get(i);
/* 176 */         aa20.setAae013(aae013);
/* 177 */         aa20.setEaz001(eaz001);
/* 178 */         sess.update(aa20);
/*     */       } 
/*     */     } else {
/* 181 */       Long aaz308 = Long.valueOf(HBUtil.getSequence("SQ_AAZ308"));
/* 182 */       Aa20 aa20 = new Aa20();
/* 183 */       aa20.setAab019(aab019);
/* 184 */       aa20.setAae013(aae013);
/* 185 */       aa20.setAae140(aae140);
/* 186 */       aa20.setAaz308(aaz308);
/* 187 */       aa20.setEaz001(eaz001);
/* 188 */       aa20.setEaz002(eaz002);
/* 189 */       sess.save(aa20);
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
/*     */   public PageQueryData getOrgPaymentWageParaInfo(Long aaz001, SearchDTO searchDTO) throws AppException {
/* 202 */     SysCal syscal = new SysCal();
/* 203 */     String aae001 = syscal.getOpym().toString().substring(0, 4);
/* 204 */     Long aae003 = Long.valueOf(String.valueOf(syscal.getOpym().toString().substring(0, 4)) + "00");
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 212 */     String sql = "select b.aaz001,e.aab004,b.aab001,count(distinct c.aac001) allperson,count(distinct a.aac001) havedeclareperson, count(distinct c.aac001)-count(distinct a.aac001) nodeclareperson,'鍗曚綅鐢虫姤浜哄憳鏌ヨ' query from ac04 a,ab01 b,ae10 e,ac43 c where a.aaz001=b.aaz001 and b.aaz001=e.aaz001 and c.aaz001=e.aaz001 and a.aae012>" + 
/*     */ 
/*     */ 
/*     */       
/* 216 */       aae003 + " and substr(c.aae003,0,4)='" + aae001 + "' and c.eac002='0' and c.aaa115='1' and c.aae140 in('10','11')";
/* 217 */     if (aaz001 != null && aaz001.longValue() > 0L) {
/* 218 */       sql = String.valueOf(sql) + " and a.aaz001=" + aaz001;
/*     */     }
/* 220 */     sql = String.valueOf(sql) + " group by b.aaz001,b.aab001,e.aab004 order by b.aab001";
/* 221 */     CommQueryBS bs = new CommQueryBS();
/* 222 */     return bs.query(sql, "SQL", (Integer.valueOf(searchDTO.getStart()) == null) ? 0 : searchDTO.getStart(), searchDTO.getLimit());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public PageQueryData getPaymentDelclareInfo(Long aaz001, SearchDTO searchDTO) throws AppException {
/* 233 */     SysCal syscal = new SysCal();
/* 234 */     Long aae001 = Long.valueOf(syscal.getOpym().toString().substring(0, 4));
/* 235 */     String sql = "select distinct b.aac001,b.aac003,b.aac004,b.eac001,b.aae135,d.aae180,d.eac003,d.aac040,'鏄庣粏' lastyear,d.eac108 from ac04 d,ac01 b  where  d.aac001=b.aac001 and d.aae001=" + 
/* 236 */       aae001;
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 241 */     CommQueryBS bs = new CommQueryBS();
/* 242 */     return bs.query(sql, "SQL", (Integer.valueOf(searchDTO.getStart()) == null) ? 0 : searchDTO.getStart(), searchDTO.getLimit());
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
/*     */   public List<PaymentWageQueryDTO> getPaymentWageParaInfoByAaz001(Long aaz001, String declareFlag) throws AppException {
/* 254 */     SysCal syscal = new SysCal();
/* 255 */     Long aae001 = Long.valueOf(syscal.getOpym().toString().substring(0, 4));
/* 256 */     List<PaymentWageQueryDTO> dtoLst = new ArrayList<PaymentWageQueryDTO>();
/* 257 */     if (declareFlag.equalsIgnoreCase("1")) {
/* 258 */       String sql = "select /*+rule*/distinct a.aac001,b.aac003,b.eac001,b.aae135,d.aae180,d.eac003,d.aac040 from ac20 a, ac01 b,ac02 c,ac04 d where  a.aac001=b.aac001 and a.aaz159=c.aaz159 and c.aac001=d.aac001 and a.aaz001=d.aaz001 and d.aae001=" + 
/* 259 */         aae001;
/* 260 */       if (aaz001 != null && aaz001.longValue() > 0L) {
/* 261 */         sql = String.valueOf(sql) + "and a.aaz001=" + aaz001;
/*     */       }
/* 263 */       sql = String.valueOf(sql) + " and (c.eac070='0' or c.eac070 is null) and c.aac008='1' and a.aac031='1'";
/* 264 */       List<HashMap> hpLst = ArchivesCommonBS.getQueryInfoByManulSQL(sql);
/* 265 */       for (int i = 0; i < hpLst.size(); i++) {
/* 266 */         PaymentWageQueryDTO toObj = new PaymentWageQueryDTO();
/* 267 */         HashMap hp = hpLst.get(i);
/* 268 */         CopyIgnoreProperty.copyHashMap(hp, toObj);
/* 269 */         dtoLst.add(toObj);
/*     */       } 
/*     */     } else {
/* 272 */       String sql = "select /*+rule*/distinct a.aac001,b.aac003,b.eac001,b.aae135 from ac20 a, ac01 b,ac02 c where  a.aac001=b.aac001 and a.aaz159=c.aaz159  and a.aaz001=" + 
/* 273 */         aaz001 + " and (c.eac070='0' or c.eac070 is null) and c.aac008='1' and a.aac031='1' and a.aae140 in ('10','11','20') " + 
/* 274 */         " and c.aac001 not in (select distinct aac001 from ac04 where aaz001=" + aaz001 + " and aae001=" + aae001 + ")";
/* 275 */       List<HashMap> hpLst = ArchivesCommonBS.getQueryInfoByManulSQL(sql);
/* 276 */       for (int i = 0; i < hpLst.size(); i++) {
/* 277 */         PaymentWageQueryDTO toObj = new PaymentWageQueryDTO();
/* 278 */         HashMap hp = hpLst.get(i);
/* 279 */         CopyIgnoreProperty.copyHashMap(hp, toObj);
/* 280 */         dtoLst.add(toObj);
/*     */       } 
/*     */     } 
/* 283 */     return dtoLst;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void savePaymentWageImport(PaymentWageImportDTO dto) throws AppException {
/* 293 */     HBSession sess = HBUtil.getHBSession();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 309 */     OrgArchiveregEventBS bs = new OrgArchiveregEventBS();
/* 310 */     SysCal syscal = new SysCal();
/* 311 */     Long aae012 = Long.valueOf(String.valueOf(Long.valueOf(syscal.getOpym().toString().substring(0, 4)).longValue() - 1L) + "12");
/* 312 */     Query query = sess.createQuery("from Ac04 a where a.aaz001=:aaz001 and a.aac001=:aac001 and a.aae012>=:aae012 and a.aae140=:aae140");
/* 313 */     query.setLong("aaz001", dto.getAaz001().longValue());
/* 314 */     query.setLong("aac001", dto.getAac001().longValue());
/* 315 */     query.setString("aae140", dto.getAae140());
/* 316 */     query.setLong("aae012", aae012.longValue());
/* 317 */     List<Ac04> ac04Lst = query.list();
/* 318 */     if (ac04Lst != null && !ac04Lst.isEmpty()) {
/* 319 */       Ac04 ac04_1 = ac04Lst.get(0);
/* 320 */       ac04_1.setAic020(Double.valueOf(dto.getAic020()));
/* 321 */       ac04_1.setAae012(syscal.getOpym());
/* 322 */       ac04_1.setEac108("0");
/* 323 */       sess.update(ac04_1);
/*     */     } else {
/* 325 */       Ac04 ac04_2 = new Ac04();
/*     */       try {
/* 327 */         ac04_2.setAaz308(bs.getAaz308(dto.getAaz002(), "AC04"));
/* 328 */       } catch (Exception e) {
/* 329 */         throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!");
/*     */       } 
/* 331 */       ac04_2.setAae012(Long.valueOf(DateUtil.sysDateToNum().toString().substring(0, 6)));
/* 332 */       ac04_2.setEac108("0");
/* 333 */       CopyEventBeanExtends.copy(dto, ac04_2);
/* 334 */       sess.save(ac04_2);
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
/*     */   public String checkPersonHaveIsInsureOrNot(Long aac001) throws AppException {
/* 348 */     HBSession sess = HBUtil.getHBSession();
/* 349 */     String hql = "from Ac02 a where a.eac070 in ('1','2') and a.aae140 in ('10','11','20') and a.aac001=" + aac001;
/* 350 */     List<Ac02> ac02Lst = ArchivesCommonBS.getQueryInfoByManulHQL(hql);
/* 351 */     if (ac02Lst.size() > 0) {
/* 352 */       return "1";
/*     */     }
/* 354 */     Query query = sess.createQuery("from Ac20 a where a.aac001=:aac001 and a.aae140 in ('10','11','20') and a.aac031 in ('1','4')");
/* 355 */     query.setLong("aac001", aac001.longValue());
/* 356 */     List<Ac20> ac20Lst = query.list();
/* 357 */     if (ac20Lst.size() == 0) {
/* 358 */       return "2";
/*     */     }
/* 360 */     return "0";
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void savePaymentWageDeclare() throws AppException {
/*     */     try {
/* 369 */       HBSession sess = HBUtil.getHBSession();
/* 370 */       SysCal sysCal = new SysCal();
/* 371 */       CallableStatement proc = sess.connection().prepareCall("{ call Netp_Netdeclareverify.Contrbasetakeeffect(?,?,?) }");
/* 372 */       proc.setLong(1, Long.valueOf(sysCal.getOpym().toString().substring(0, 4)).longValue());
/* 373 */       proc.registerOutParameter(2, 4);
/* 374 */       proc.registerOutParameter(3, 12);
/* 375 */       proc.execute();
/* 376 */       if (proc.getInt(2) < 0) {
/* 377 */         throw new AppException("鐢虫姤鍚敤鍑洪敊:" + proc.getString(3));
/*     */       }
/* 379 */       if (proc != null) {
/* 380 */         proc.close();
/*     */       }
/* 382 */     } catch (Exception e) {
/* 383 */       if (e instanceof AppException) {
/* 384 */         throw (AppException)e;
/*     */       }
/* 386 */       throw new AppException("鐢虫姤鍚敤鍑洪敊", e);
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
/*     */   public boolean checkOrgPerson(Long aaz001, String aae140) throws AppException {
/* 401 */     StringBuffer sql = new StringBuffer();
/* 402 */     sql.append("select * from ac04 where substr(aae012,0,4)=to_char(sysdate,'yyyy') and aaz001=" + aaz001 + " and aae140 = '" + aae140 + "'");
/* 403 */     HBSession sess = HBUtil.getHBSession();
/* 404 */     CommonQueryBS query = new CommonQueryBS();
/* 405 */     query.setConnection(sess.connection());
/* 406 */     query.setQuerySQL(sql.toString());
/* 407 */     Vector<?> vector = query.query();
/* 408 */     Iterator<?> iterator = vector.iterator();
/* 409 */     List<PersonInsuranceDTO> list = new ArrayList<PersonInsuranceDTO>();
/* 410 */     if (iterator.hasNext()) {
/* 411 */       return false;
/*     */     }
/* 413 */     return true;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\fundcollect\bs\PaymentWageDeclareEventBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
