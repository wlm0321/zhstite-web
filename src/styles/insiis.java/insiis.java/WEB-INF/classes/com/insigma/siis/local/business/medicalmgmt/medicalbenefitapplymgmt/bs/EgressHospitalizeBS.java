/*     */ package WEB.com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.medicalmgmt.common.bs.MedicalCommonBS;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.bs.CheckRegDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.bs.EgDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.bs.EgressHospitalizeDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.bs.RetCodeDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.entity.Kc41;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.entity.Kc42;
/*     */ import com.insigma.siis.local.common.IEvent;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.sql.SQLException;
/*     */ import java.util.HashMap;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ 
/*     */ public class EgressHospitalizeBS
/*     */   extends BSSupport
/*     */   implements IEvent
/*     */ {
/*     */   private Long aaz308;
/*     */   private List<Kc41> kc41List;
/*     */   
/*     */   public void goBack(EgressHospitalizeDTO eBS) throws AppException {
/*  32 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/*  34 */     Query query = sess.createQuery("from Kc41 a where a.aaz308=:aaz308 and aae016='1'");
/*  35 */     query.setLong("aaz308", eBS.getAaz308().longValue());
/*  36 */     List<Kc41> kc41Lst = query.list();
/*  37 */     if (kc41Lst.size() > 0) {
/*  38 */       Kc41 kc41 = kc41Lst.get(0);
/*  39 */       kc41.setAae016("2");
/*  40 */       kc41.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/*  41 */       kc41.setAae036(HBUtil.getSysdate());
/*  42 */       sess.update(kc41);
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
/*     */   public void goBack1(EgressHospitalizeDTO eBS) throws AppException {
/*  54 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/*  56 */     Query query = sess.createQuery("from Kc41 a where a.aaz308=:aaz308 and aae016='1'");
/*  57 */     query.setLong("aaz308", eBS.getAaz308().longValue());
/*  58 */     List<Kc41> kc41Lst = query.list();
/*  59 */     if (kc41Lst.size() > 0) {
/*  60 */       Kc41 kc41 = kc41Lst.get(0);
/*  61 */       kc41.setAae016("6");
/*  62 */       kc41.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/*  63 */       kc41.setAae036(HBUtil.getSysdate());
/*  64 */       sess.update(kc41);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void go_Back(EgressHospitalizeDTO eBS) throws AppException {
/*  75 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/*  77 */     Query query = sess.createQuery("from Kc41 a where a.aaz308=:aaz308 and aae016='1'");
/*  78 */     query.setLong("aaz308", eBS.getAaz308().longValue());
/*  79 */     List<Kc41> kc41Lst = query.list();
/*  80 */     if (kc41Lst.size() > 0) {
/*  81 */       Kc41 kc41 = kc41Lst.get(0);
/*  82 */       kc41.setAae016("5");
/*  83 */       kc41.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/*  84 */       kc41.setAae036(HBUtil.getSysdate());
/*  85 */       sess.update(kc41);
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
/*     */   public Long saveInfo1(EgressHospitalizeDTO ehDTO) throws NumberFormatException, AppException {
/*  99 */     HBSession sess = HBUtil.getHBSession();
/* 100 */     Long aaz267 = null;
/*     */     
/* 102 */     Kc41 kc41 = new Kc41();
/* 103 */     CopyIgnoreProperty.copy(ehDTO, kc41);
/* 104 */     if (kc41.getAae031() == null) {
/* 105 */       kc41.setAae031(new Long(99999999L));
/*     */     }
/* 107 */     kc41.setAka083(ehDTO.getAka083());
/* 108 */     kc41.setAka084("0");
/* 109 */     HashMap<Object, Object> tmp = new HashMap<Object, Object>();
/* 110 */     if (!ehDTO.getAae140().equals("40") && !ehDTO.getAae140().equals("30")) {
/*     */       try {
/* 112 */         tmp = MedicalCommonBS.getQualification1(ehDTO.getAac001(), DateUtil.stringToDate(ehDTO.getAae030(), "yyyy-MM-dd"));
/* 113 */       } catch (Exception e) {
/* 114 */         throw new AppException("娌℃湁鎵惧埌鍖讳繚寰呴亣淇℃伅~璇锋牳瀹烇紒");
/*     */       } 
/* 116 */       kc41.setAae140((String)tmp.get(Integer.valueOf(1)));
/* 117 */       kc41.setEae020((String)tmp.get(Integer.valueOf(2)));
/*     */     } 
/*     */     
/* 120 */     kc41.setAaa027("330400");
/* 121 */     kc41.setAae127(DateUtil.sysDateToNum());
/* 122 */     kc41.setAae011(
/* 123 */         SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 124 */     kc41.setAae036(HBUtil.getSysdate());
/* 125 */     if (ehDTO.getAaz267() != null) {
/* 126 */       kc41.setAae016("4");
/*     */     } else {
/* 128 */       kc41.setAae016("0");
/*     */     } 
/* 130 */     kc41.setAae030(DateUtil.strDateToNum(ehDTO.getAae030()));
/*     */     
/* 132 */     kc41.setAae127(DateUtil.sysDateToNum());
/* 133 */     this.aaz308 = kc41.getAaz308();
/* 134 */     kc41.setAaz267(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ267"))));
/* 135 */     aaz267 = kc41.getAaz267();
/* 136 */     sess.save(kc41);
/*     */     
/* 138 */     Kc42 kc42 = new Kc42();
/* 139 */     kc42.setAaz286(ehDTO.getAaz286());
/* 140 */     kc42.setAac001(ehDTO.getAac001());
/*     */     
/* 142 */     kc42.setAka120(ehDTO.getAka120());
/* 143 */     kc42.setAka121(ehDTO.getAka121());
/* 144 */     kc42.setAae140(kc41.getAae140());
/* 145 */     kc42.setAaz267(kc41.getAaz267());
/* 146 */     kc42.setEke072(ehDTO.getEke072());
/* 147 */     kc42.setAac001(ehDTO.getAac001());
/* 148 */     kc42.setAke014(DateUtil.strDateToNum(ehDTO.getAae030()));
/* 149 */     kc42.setAae190(ehDTO.getAae190());
/*     */     
/* 151 */     kc42.setAaz294(ehDTO.getAaz294());
/* 152 */     kc42.setAkc172(ehDTO.getAkc172());
/*     */     
/* 154 */     if (ehDTO.getAaz286() != null) {
/* 155 */       kc42.setAkb041(ehDTO.getAaz286().toString());
/*     */     }
/* 157 */     kc42.setAke017(ehDTO.getAkb020());
/* 158 */     kc42.setAkf001(ehDTO.getAkf001());
/*     */     
/* 160 */     kc42.setAaa130(ehDTO.getAaa130());
/*     */     
/* 162 */     kc42.setAae013(ehDTO.getAae013());
/*     */     
/* 164 */     if (ehDTO.getAae013() != null && ehDTO.getAae013() != "" && ehDTO.getAae013().equals("1")) {
/* 165 */       kc42.setAae013("棣栬瘖");
/*     */     }
/* 167 */     if (ehDTO.getAae013() != null && ehDTO.getAae013() != "" && ehDTO.getAae013().equals("2")) {
/* 168 */       kc42.setAae013("澶嶈瘖");
/*     */     }
/*     */     
/* 171 */     sess.save(kc42);
/* 172 */     return aaz267;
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
/*     */   public void audit() throws AppException {
/* 192 */     HBSession sess = HBUtil.getHBSession();
/* 193 */     if (this.kc41List.size() <= 0) {
/* 194 */       throw new AppException("鏃犳帰浜插嚭宸簨浠?");
/*     */     }
/* 196 */     Kc41 kc41 = this.kc41List.get(0);
/* 197 */     kc41.setAae014(
/* 198 */         SysUtil.getCacheCurrentUser().getUser().getOperatorname());
/* 199 */     kc41.setAae015(HBUtil.getSysdate());
/* 200 */     kc41.setAae016("1");
/* 201 */     sess.update(kc41);
/*     */   }
/*     */   
/*     */   public List<Kc41> getKc41List() {
/* 205 */     return this.kc41List;
/*     */   }
/*     */   
/*     */   public void setKc41List(List<Kc41> kc41List) {
/* 209 */     this.kc41List = kc41List;
/*     */   }
/*     */   
/*     */   public Long getAaz308() {
/* 213 */     return this.aaz308;
/*     */   }
/*     */   
/*     */   public void setAaz308(Long aaz308) {
/* 217 */     this.aaz308 = aaz308;
/*     */   }
/*     */ 
/*     */   
/*     */   public EgDTO isTheBody(Long aac001, String aae140) throws AppException, SQLException {
/* 222 */     EgDTO dto = new EgDTO();
/*     */     try {
/* 224 */       MedicalCommonBS.getQualification1(aac001, HBUtil.getSysdate());
/* 225 */     } catch (Exception e) {
/* 226 */       if (e instanceof AppException) {
/* 227 */         dto.setFlag(-1);
/*     */       }
/*     */     } 
/*     */     
/* 231 */     HBSession sess = HBUtil.getHBSession();
/* 232 */     StringBuffer sql = new StringBuffer();
/*     */     
/* 234 */     sql.append(" select b.aka084,b.aaz267,b.aka084 ,b.aaz308,b.aae030 ,nvl(b.aae031,99999999) aae031,c.aae044,a.aaz286,a.akb041, a.aaz294,a.ake017,a.akc172 , a.aka120,a.aka121,a.akf001 ,a.aae190,a.eke072,b.aae016,b.aka083,nvl(eka010,0),b.aae011,c.akb020,  (select akb022 from kb01 where aaz107=a.aaz286),(select akb022 from kb01 where aaz107=a.aaz294),a.aae013,  (select operatorname from Sysuser where username(+)=b.aae011),to_char(b.aae036,'yyyy-mm-dd')  from Kc42 a,Kc41 b,Kb01 c where a.aaz286=c.aaz107(+) and a.aac001=b.aac001 and a.aaz267=b.aaz267  and b.aae016='1' and b.aae140 in('20','25') and b.aka083 in('32','35','39') and a.aac001 = " + 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 239 */         aac001);
/* 240 */     List<?> kc42List = sess.createSQLQuery(sql.toString()).list();
/* 241 */     dto.setKc20List(kc42List);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 259 */     return dto;
/*     */   }
/*     */ 
/*     */   
/*     */   public EgDTO isTheBodys(Long aac001, String aae140) throws AppException, SQLException {
/* 264 */     EgDTO dto = new EgDTO();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 273 */     HBSession sess = HBUtil.getHBSession();
/* 274 */     StringBuffer sql = new StringBuffer();
/* 275 */     if (aac001.longValue() == -1L) {
/* 276 */       sql.append(" select b.aka084,b.aaz267,b.aka084 ,b.aaz308,b.aae030 ,nvl(b.aae031,99999999) aae031,c.aae044,a.aaz286,a.akb041, a.aaz294,a.ake017,a.akc172 , a.aka120,a.aka121,a.akf001 ,a.aae190,a.eke072,b.aae016,b.aka083,nvl(eka010,0),b.aae011,c.akb020,  (select akb022 from kb01 where aaz107=a.aaz286),(select akb022 from kb01 where aaz107=a.aaz294),a.aae013,  (select operatorname from Sysuser where username(+)=b.aae011),to_char(b.aae036,'yyyy-mm-dd')  from Kc42 a,Kc41 b,Kb01 c where a.aaz286=c.aaz107(+) and a.aac001=b.aac001 and a.aaz267=b.aaz267  and b.aae016 in ('0','4','5') and b.aae140 in('20','25') and b.aka083 in('32','35','39') ");
/*     */ 
/*     */     
/*     */     }
/*     */     else {
/*     */ 
/*     */       
/* 283 */       sql.append(" select b.aka084,b.aaz267,b.aka084 ,b.aaz308,b.aae030 ,nvl(b.aae031,99999999) aae031,c.aae044,a.aaz286,a.akb041, a.aaz294,a.ake017,a.akc172 , a.aka120,a.aka121,a.akf001 ,a.aae190,a.eke072,b.aae016,b.aka083,nvl(eka010,0),b.aae011,c.akb020,  (select akb022 from kb01 where aaz107=a.aaz286),(select akb022 from kb01 where aaz107=a.aaz294),a.aae013,  (select operatorname from Sysuser where username(+)=b.aae011),to_char(b.aae036,'yyyy-mm-dd')  from Kc42 a,Kc41 b,Kb01 c where a.aaz286=c.aaz107(+) and a.aac001=b.aac001 and a.aaz267=b.aaz267  and b.aae016 in ('0','4','5') and b.aae140 in('20','25') and b.aka083 in('32','35','39') and a.aac001 = " + 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 288 */           aac001);
/*     */     } 
/* 290 */     List<?> kc42List = sess.createSQLQuery(sql.toString()).list();
/* 291 */     dto.setKc20List(kc42List);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 309 */     return dto;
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
/*     */   public void load(Long aaz308) throws AppException {
/* 321 */     Query query = HBUtil.getHBSession().createQuery(
/* 322 */         "from Kc41 a where a.aaz308=:aaz308");
/* 323 */     query.setLong("aaz308", aaz308.longValue());
/* 324 */     this.kc41List = query.list();
/*     */   }
/*     */   
/*     */   public Kc42 getKc20(Long aaz267) {
/* 328 */     Query query = HBUtil.getHBSession().createQuery(
/* 329 */         "from Kc42 a where a.aaz267=:aaz267");
/* 330 */     query.setLong("aaz267", aaz267.longValue());
/* 331 */     return query.list().get(0);
/*     */   }
/*     */ 
/*     */   
/*     */   public Object save() throws AppException {
/* 336 */     return null;
/*     */   }
/*     */   public RetCodeDTO checkPatRelReg(CheckRegDTO chrDTO) throws AppException {
/* 339 */     HBSession sess = HBUtil.getHBSession();
/* 340 */     RetCodeDTO dto = new RetCodeDTO();
/* 341 */     dto.setL1(new Long(0L));
/*     */     
/* 343 */     String sql = new String();
/* 344 */     if (chrDTO.getAka083().equals("32")) {
/* 345 */       if (chrDTO.getAaz267() != null && !chrDTO.getAaz267().equals(""))
/*     */       {
/* 347 */         sql = " and a.aaz267<>" + chrDTO.getAaz267() + " ";
/*     */       }
/* 349 */       Query queryList1 = sess.createQuery("select count(*)from Kc41 a where a.aka083='32' and aka084='0' and a.aae016='1' and a.aae140 in (20,24) and aac001=" + chrDTO.getAac001() + sql);
/* 350 */       long l1 = ((Long)queryList1.uniqueResult()).longValue();
/* 351 */       dto.setL1(Long.valueOf(l1));
/*     */     } 
/* 353 */     return dto;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\medicalbenefitapplymgmt\bs\EgressHospitalizeBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
