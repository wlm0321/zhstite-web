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
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac04YB;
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
/*     */ public class PaymentWageDeclareEventJBYLBS
/*     */   implements IEvent
/*     */ {
/*     */   public void audit() throws AppException {}
/*     */   
/*     */   public void load(Long aaz308) throws AppException {}
/*     */   
/*     */   public Object save() throws AppException {
/*  65 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public List<PaymentWageImportDTO> getOrgPerson(Long aaz001, String aae140) throws AppException {
/*  71 */     HBSession sess = HBUtil.getHBSession();
/*  72 */     SysCal syscal = new SysCal();
/*  73 */     Integer year = Integer.valueOf(Integer.parseInt(syscal.getOpym().toString().substring(0, 4)) - 1);
/*  74 */     Long aae003 = Long.valueOf(String.valueOf(year.toString()) + "12");
/*  75 */     String sql = "select rownum num,aac001,eac001,aac003,aae135 from ( select  distinct a.aac001,b.eac001,b.aac003,b.aae135 from ac43 a,ac01 b  where b.aac001=a.aac001 and a.aaz001=" + 
/*  76 */       aaz001 + " and a.aae003=" + aae003 + " and a.eac002='0' and a.aaa115='1'";
/*  77 */     if (aae140 != null && !"".equalsIgnoreCase(aae140)) {
/*  78 */       sql = String.valueOf(sql) + " and a.aae140='" + aae140 + "'";
/*     */     } else {
/*  80 */       sql = String.valueOf(sql) + " and a.aae140 ='20'  ";
/*  81 */     }  sql = String.valueOf(sql) + " order by b.eac001 )";
/*  82 */     if (aaz001.longValue() == 241749L && (new SimpleDateFormat("yyyy")).format(new Date()).equals("2019")) {
/*  83 */       sql = "select rownum num,aac001,eac001,aac003,aae135 from ( select  distinct a.aac001,b.eac001,b.aac003,b.aae135 from ac20 a,ac01 b where b.aac001=a.aac001 and a.aaz001=241749 and a.aae140='10' and aac031='1' order by eac001)";
/*     */     }
/*     */     
/*  86 */     List<PaymentWageImportDTO> dtoLst = new ArrayList<PaymentWageImportDTO>();
/*  87 */     List<HashMap> hpLst = ArchivesCommonBS.getQueryInfoByManulSQL(sql);
/*  88 */     for (int i = 0; i < hpLst.size(); i++) {
/*  89 */       PaymentWageImportDTO toObj = new PaymentWageImportDTO();
/*  90 */       HashMap hp = hpLst.get(i);
/*  91 */       CopyIgnoreProperty.copyHashMap(hp, toObj);
/*  92 */       dtoLst.add(toObj);
/*     */     } 
/*  94 */     return dtoLst;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public PaymentWageDeclareDTO getPersonPaymentInfo(Long aac001) throws AppException {
/* 103 */     HBSession sess = HBUtil.getHBSession();
/* 104 */     Query query = sess.createQuery("select sum(a.eac003),a.aae180 from Ac43 a where a.aaz159=(select b.aaz159 from Ac02 b where b.aac001=:aac001 and b.aac008='1' and b.aae140<>'21' and rownum=1) and to_char(a.aae079,' yyyy')=:year group by a.aae180 order by a.aae180 desc");
/*     */ 
/*     */     
/* 107 */     query.setLong("aac001", aac001.longValue());
/* 108 */     SysCal syscal = new SysCal();
/* 109 */     query.setString("year", DateUtil.addMonths(syscal, -12, 3).toString().substring(0, 4));
/* 110 */     Iterator<?> iterator = query.iterate();
/* 111 */     PaymentWageDeclareDTO dto = new PaymentWageDeclareDTO();
/* 112 */     if (iterator.hasNext()) {
/* 113 */       Object[] tmp = (Object[])iterator.next();
/* 114 */       dto.setEac003_lastyear((Long)tmp[0]);
/* 115 */       dto.setAac040_lastyear((Double)tmp[1]);
/* 116 */       dto.setAae180_lastyear(Double.valueOf(Arith.mul(dto.getAac040_lastyear().doubleValue(), Double.parseDouble(tmp[0].toString()))));
/*     */     } 
/* 118 */     Query query_ac04 = sess.createQuery("from Ac04YB a where a.aac001=:aac001 and a.aae001=:aae001");
/* 119 */     query_ac04.setLong("aac001", aac001.longValue());
/* 120 */     query_ac04.setLong("aae001", Long.valueOf(syscal.getOpym().toString().substring(0, 4)).longValue());
/* 121 */     Ac04 ac04 = (Ac04)query_ac04.uniqueResult();
/* 122 */     dto.setAac040(ac04.getAac040());
/*     */     
/* 124 */     dto.setAic020(ac04.getAic020());
/* 125 */     return dto;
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
/* 137 */     HBSession sess = HBUtil.getHBSession();
/* 138 */     Criteria cr = sess.getSession().createCriteria(Aa20.class);
/* 139 */     cr.add((Criterion)Restrictions.eq("aab019", aab019));
/* 140 */     cr.add((Criterion)Restrictions.eq("eaz002", eaz002));
/* 141 */     List<Aa20> aa20Lst = cr.list();
/* 142 */     List<PaymentWageParaMaiatainDTO> paraLst = new ArrayList<PaymentWageParaMaiatainDTO>();
/* 143 */     for (int i = 0; i < aa20Lst.size(); i++) {
/* 144 */       Aa20 aa20 = aa20Lst.get(i);
/* 145 */       PaymentWageParaMaiatainDTO dto = new PaymentWageParaMaiatainDTO();
/* 146 */       dto.setAab019(aab019);
/* 147 */       dto.setAae013(aa20.getAae013());
/* 148 */       dto.setAae140(aa20.getAae140());
/* 149 */       dto.setEaz001(aa20.getEaz001());
/* 150 */       dto.setEaz002(eaz002);
/* 151 */       paraLst.add(dto);
/*     */     } 
/* 153 */     return paraLst;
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
/* 165 */     HBSession sess = HBUtil.getHBSession();
/* 166 */     String aae140 = jObj.getString("aae140");
/* 167 */     String eaz001 = jObj.getString("eaz001");
/* 168 */     String aae013 = jObj.getString("aae013");
/* 169 */     Query query = sess.createQuery("from Aa20 a where a.aab019=:aab019 and a.aae140=:aae140 and a.eaz002=:eaz002");
/* 170 */     query.setString("aab019", aab019);
/* 171 */     query.setString("aae140", aae140);
/* 172 */     query.setString("eaz002", eaz002);
/* 173 */     List<Aa20> aa20Lst = query.list();
/* 174 */     if (aa20Lst.size() > 0) {
/* 175 */       for (int i = 0; i < aa20Lst.size(); i++) {
/* 176 */         Aa20 aa20 = aa20Lst.get(i);
/* 177 */         aa20.setAae013(aae013);
/* 178 */         aa20.setEaz001(eaz001);
/* 179 */         sess.update(aa20);
/*     */       } 
/*     */     } else {
/* 182 */       Long aaz308 = Long.valueOf(HBUtil.getSequence("SQ_AAZ308"));
/* 183 */       Aa20 aa20 = new Aa20();
/* 184 */       aa20.setAab019(aab019);
/* 185 */       aa20.setAae013(aae013);
/* 186 */       aa20.setAae140(aae140);
/* 187 */       aa20.setAaz308(aaz308);
/* 188 */       aa20.setEaz001(eaz001);
/* 189 */       aa20.setEaz002(eaz002);
/* 190 */       sess.save(aa20);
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
/* 203 */     SysCal syscal = new SysCal();
/* 204 */     String aae001 = syscal.getOpym().toString().substring(0, 4);
/* 205 */     Long aae003 = Long.valueOf(String.valueOf(syscal.getOpym().toString().substring(0, 4)) + "00");
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 213 */     String sql = "select b.aaz001,e.aab004,b.aab001,count(distinct c.aac001) allperson,count(distinct a.aac001) havedeclareperson, count(distinct c.aac001)-count(distinct a.aac001) nodeclareperson,'鍗曚綅鐢虫姤浜哄憳鏌ヨ' query from ac04 a,ab01 b,ae10 e,ac43 c where a.aaz001=b.aaz001 and b.aaz001=e.aaz001 and c.aaz001=e.aaz001 and a.aae012>" + 
/*     */ 
/*     */ 
/*     */       
/* 217 */       aae003 + " and substr(c.aae003,0,4)='" + aae001 + "' and c.eac002='0' and c.aaa115='1' and c.aae140 in('10','11')";
/* 218 */     if (aaz001 != null && aaz001.longValue() > 0L) {
/* 219 */       sql = String.valueOf(sql) + " and a.aaz001=" + aaz001;
/*     */     }
/* 221 */     sql = String.valueOf(sql) + " group by b.aaz001,b.aab001,e.aab004 order by b.aab001";
/* 222 */     CommQueryBS bs = new CommQueryBS();
/* 223 */     return bs.query(sql, "SQL", (Integer.valueOf(searchDTO.getStart()) == null) ? 0 : searchDTO.getStart(), searchDTO.getLimit());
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
/* 234 */     SysCal syscal = new SysCal();
/* 235 */     Long aae001 = Long.valueOf(syscal.getOpym().toString().substring(0, 4));
/* 236 */     String sql = "select distinct b.aac001,b.aac003,b.aac004,b.eac001,b.aae135,d.aae180,d.eac003,d.aac040,'鏄庣粏' lastyear,d.eac108 from ac04 d,ac01 b  where  d.aac001=b.aac001 and d.aae001=" + 
/* 237 */       aae001;
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 242 */     CommQueryBS bs = new CommQueryBS();
/* 243 */     return bs.query(sql, "SQL", (Integer.valueOf(searchDTO.getStart()) == null) ? 0 : searchDTO.getStart(), searchDTO.getLimit());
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
/* 255 */     SysCal syscal = new SysCal();
/* 256 */     Long aae001 = Long.valueOf(syscal.getOpym().toString().substring(0, 4));
/* 257 */     List<PaymentWageQueryDTO> dtoLst = new ArrayList<PaymentWageQueryDTO>();
/* 258 */     if (declareFlag.equalsIgnoreCase("1")) {
/* 259 */       String sql = "select /*+rule*/distinct a.aac001,b.aac003,b.eac001,b.aae135,d.aae180,d.eac003,d.aac040 from ac20 a, ac01 b,ac02 c,ac04 d where  a.aac001=b.aac001 and a.aaz159=c.aaz159 and c.aac001=d.aac001 and a.aaz001=d.aaz001 and d.aae001=" + 
/* 260 */         aae001;
/* 261 */       if (aaz001 != null && aaz001.longValue() > 0L) {
/* 262 */         sql = String.valueOf(sql) + "and a.aaz001=" + aaz001;
/*     */       }
/* 264 */       sql = String.valueOf(sql) + " and (c.eac070='0' or c.eac070 is null) and c.aac008='1' and a.aac031='1'";
/* 265 */       List<HashMap> hpLst = ArchivesCommonBS.getQueryInfoByManulSQL(sql);
/* 266 */       for (int i = 0; i < hpLst.size(); i++) {
/* 267 */         PaymentWageQueryDTO toObj = new PaymentWageQueryDTO();
/* 268 */         HashMap hp = hpLst.get(i);
/* 269 */         CopyIgnoreProperty.copyHashMap(hp, toObj);
/* 270 */         dtoLst.add(toObj);
/*     */       } 
/*     */     } else {
/* 273 */       String sql = "select /*+rule*/distinct a.aac001,b.aac003,b.eac001,b.aae135 from ac20 a, ac01 b,ac02 c where  a.aac001=b.aac001 and a.aaz159=c.aaz159  and a.aaz001=" + 
/* 274 */         aaz001 + " and (c.eac070='0' or c.eac070 is null) and c.aac008='1' and a.aac031='1' and a.aae140 in ('10','11','20') " + 
/* 275 */         " and c.aac001 not in (select distinct aac001 from ac04 where aaz001=" + aaz001 + " and aae001=" + aae001 + ")";
/* 276 */       List<HashMap> hpLst = ArchivesCommonBS.getQueryInfoByManulSQL(sql);
/* 277 */       for (int i = 0; i < hpLst.size(); i++) {
/* 278 */         PaymentWageQueryDTO toObj = new PaymentWageQueryDTO();
/* 279 */         HashMap hp = hpLst.get(i);
/* 280 */         CopyIgnoreProperty.copyHashMap(hp, toObj);
/* 281 */         dtoLst.add(toObj);
/*     */       } 
/*     */     } 
/* 284 */     return dtoLst;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void savePaymentWageImport(PaymentWageImportDTO dto) throws AppException {
/* 294 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/* 296 */     OrgArchiveregEventBS bs = new OrgArchiveregEventBS();
/* 297 */     SysCal syscal = new SysCal();
/* 298 */     Long aae012 = Long.valueOf(String.valueOf(Long.valueOf(syscal.getOpym().toString().substring(0, 4)).longValue() - 1L) + "12");
/* 299 */     Query query = sess.createQuery("from Ac04YB a where a.aac001=:aac001 and a.aae140=:aae140");
/* 300 */     query.setLong("aac001", dto.getAac001().longValue());
/* 301 */     query.setString("aae140", dto.getAae140());
/* 302 */     List<Ac04YB> ac04Lst = query.list();
/* 303 */     if (ac04Lst != null && !ac04Lst.isEmpty()) {
/* 304 */       Ac04YB ac04_1 = ac04Lst.get(0);
/* 305 */       ac04_1.setAic020(Double.valueOf(dto.getAic020()));
/* 306 */       ac04_1.setAae012(syscal.getOpym());
/* 307 */       sess.update(ac04_1);
/*     */     } else {
/* 309 */       Ac04YB ac04_2 = new Ac04YB();
/*     */       try {
/* 311 */         ac04_2.setAaz308(bs.getAaz308(dto.getAaz002(), "AC04YB"));
/* 312 */       } catch (Exception e) {
/* 313 */         throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!");
/*     */       } 
/* 315 */       ac04_2.setAae012(Long.valueOf(DateUtil.sysDateToNum().toString().substring(0, 6)));
/* 316 */       CopyEventBeanExtends.copy(dto, ac04_2);
/* 317 */       sess.save(ac04_2);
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
/* 331 */     HBSession sess = HBUtil.getHBSession();
/* 332 */     String hql = "from Ac02 a where a.eac070 in ('1','2') and a.aae140 in ('10','11','20') and a.aac001=" + aac001;
/* 333 */     List<Ac02> ac02Lst = ArchivesCommonBS.getQueryInfoByManulHQL(hql);
/* 334 */     if (ac02Lst.size() > 0) {
/* 335 */       return "1";
/*     */     }
/* 337 */     Query query = sess.createQuery("from Ac20 a where a.aac001=:aac001 and a.aae140 in ('10','11','20') and a.aac031 in ('1','4')");
/* 338 */     query.setLong("aac001", aac001.longValue());
/* 339 */     List<Ac20> ac20Lst = query.list();
/* 340 */     if (ac20Lst.size() == 0) {
/* 341 */       return "2";
/*     */     }
/* 343 */     return "0";
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void savePaymentWageDeclare() throws AppException {
/*     */     try {
/* 352 */       HBSession sess = HBUtil.getHBSession();
/* 353 */       SysCal sysCal = new SysCal();
/* 354 */       CallableStatement proc = sess.connection().prepareCall("{ call Netp_Netdeclareverify.Contrbasetakeeffect(?,?,?) }");
/* 355 */       proc.setLong(1, Long.valueOf(sysCal.getOpym().toString().substring(0, 4)).longValue());
/* 356 */       proc.registerOutParameter(2, 4);
/* 357 */       proc.registerOutParameter(3, 12);
/* 358 */       proc.execute();
/* 359 */       if (proc.getInt(2) < 0) {
/* 360 */         throw new AppException("鐢虫姤鍚敤鍑洪敊:" + proc.getString(3));
/*     */       }
/* 362 */       if (proc != null) {
/* 363 */         proc.close();
/*     */       }
/* 365 */     } catch (Exception e) {
/* 366 */       if (e instanceof AppException) {
/* 367 */         throw (AppException)e;
/*     */       }
/* 369 */       throw new AppException("鐢虫姤鍚敤鍑洪敊", e);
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
/* 384 */     StringBuffer sql = new StringBuffer();
/* 385 */     sql.append("select * from ac04YB where substr(aae012,0,4)=to_char(sysdate,'yyyy') and aaz001=" + aaz001 + " and aae140 = '" + aae140 + "'");
/* 386 */     HBSession sess = HBUtil.getHBSession();
/* 387 */     CommonQueryBS query = new CommonQueryBS();
/* 388 */     query.setConnection(sess.connection());
/* 389 */     query.setQuerySQL(sql.toString());
/* 390 */     Vector<?> vector = query.query();
/* 391 */     Iterator<?> iterator = vector.iterator();
/* 392 */     List<PersonInsuranceDTO> list = new ArrayList<PersonInsuranceDTO>();
/* 393 */     if (iterator.hasNext()) {
/* 394 */       return false;
/*     */     }
/* 396 */     return true;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\fundcollect\bs\PaymentWageDeclareEventJBYLBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
