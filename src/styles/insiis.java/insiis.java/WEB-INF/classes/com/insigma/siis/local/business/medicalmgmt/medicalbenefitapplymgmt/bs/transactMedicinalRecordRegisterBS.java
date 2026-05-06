/*     */ package WEB.com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.business.medicalmgmt.common.bs.MedicalCommonBS;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.bs.CheckRegDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.bs.transactMedicinalRecordRegisterDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.entity.Kc41;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.entity.Kc56;
/*     */ import com.insigma.siis.local.module.medicalmgmt.transactMedicinalRecordRegister.transactMedicinalRecordRegisterForm;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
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
/*     */ public class transactMedicinalRecordRegisterBS
/*     */ {
/*     */   public void goBack(transactMedicinalRecordRegisterForm edrDTO) throws AppException {
/*  32 */     HBSession sess = HBUtil.getHBSession();
/*  33 */     Query query = sess.createQuery("from Kc41 a  where a.aka083='45' and a.aaz267=:aaz267");
/*  34 */     query.setLong("aaz267", edrDTO.getAaz267().longValue());
/*  35 */     List<Kc41> kc41Lst = query.list();
/*  36 */     Kc41 kc41 = kc41Lst.get(0);
/*  37 */     kc41.setAae016("2");
/*  38 */     kc41.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/*  39 */     kc41.setAae036(HBUtil.getSysdate());
/*  40 */     sess.update(kc41);
/*     */   }
/*     */ 
/*     */   
/*     */   public void save(transactMedicinalRecordRegisterForm dto) throws AppException {
/*  45 */     com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.bs.transactMedicinalRecordRegisterBS tb = new com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.bs.transactMedicinalRecordRegisterBS();
/*  46 */     HBSession sess = HBUtil.getHBSession();
/*  47 */     Kc41 kc41 = new Kc41();
/*  48 */     HashMap<Object, Object> tmp = new HashMap<Object, Object>();
/*     */     try {
/*  50 */       tmp = MedicalCommonBS.getQualification1(dto.getAac001(), DateUtil.stringToDate(dto.getAae030(), "yyyy-MM-dd"));
/*  51 */     } catch (Exception e) {
/*  52 */       throw (AppException)e;
/*     */     } 
/*  54 */     kc41.setAka083("45");
/*  55 */     kc41.setAac001(dto.getAac001());
/*  56 */     kc41.setAaa027("330400");
/*  57 */     kc41.setEka010("0");
/*  58 */     kc41.setAae016("1");
/*  59 */     kc41.setAae127(new Long(DateUtil.dateToString(HBUtil.getSysdate(), "yyyyMMdd")));
/*  60 */     kc41.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/*  61 */     kc41.setAae036(HBUtil.getSysdate());
/*  62 */     Long aaz002 = BusinessLogBS.initializeBusLog("K10101", "1");
/*  63 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "KC41");
/*  64 */     kc41.setAaz002(aaz002);
/*  65 */     kc41.setAaz308(aaz308);
/*  66 */     kc41.setAaz267(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ267"))));
/*  67 */     kc41.setAae140((String)tmp.get(Integer.valueOf(1)));
/*  68 */     kc41.setEae020((String)tmp.get(Integer.valueOf(2)));
/*  69 */     kc41.setAae030(Long.valueOf(Long.parseLong(dto.getAae030().replaceAll("-", ""))));
/*  70 */     if (kc41.getAae031() == null) {
/*  71 */       kc41.setAae031(new Long(99999999L));
/*     */     }
/*  73 */     sess.save(kc41);
/*  74 */     if (dto.getAke001a() != null && !dto.getAae030a().equals("")) {
/*  75 */       Kc56 kc56 = new Kc56();
/*  76 */       kc56.setEkz006(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_EKZ006"))));
/*  77 */       kc56.setAaz267(kc41.getAaz267());
/*  78 */       kc56.setAac001(dto.getAac001());
/*  79 */       if (tb.formateAka120(dto.getSaka120a()) == null) {
/*  80 */         kc56.setAka120(tb.formateAka121(dto.getSaka120a()));
/*     */       } else {
/*  82 */         kc56.setAka120(dto.getSaka120a());
/*     */       } 
/*  84 */       if (tb.formateAka120(dto.getSaka120a()) != null) {
/*  85 */         kc56.setAka121(tb.formateAka120(dto.getSaka120a()));
/*     */       } else {
/*  87 */         kc56.setAka121(dto.getSaka120a());
/*     */       } 
/*     */       
/*  90 */       kc56.setAke001(dto.getAke001a());
/*  91 */       kc56.setAae030(Long.valueOf(Long.parseLong(dto.getAae030a().replaceAll("-", ""))));
/*  92 */       if (!dto.getAae031a().equals("")) {
/*  93 */         kc56.setAae031(Long.valueOf(Long.parseLong(dto.getAae031a().replaceAll("-", ""))));
/*     */       }
/*  95 */       kc56.setAka074(dto.getAka074a());
/*  96 */       kc56.setAae013(dto.getAae013());
/*  97 */       sess.save(kc56);
/*     */     } 
/*  99 */     if (dto.getAke001b() != null && !dto.getAae030b().equals("")) {
/* 100 */       Kc56 kc562 = new Kc56();
/* 101 */       kc562.setEkz006(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_EKZ006"))));
/* 102 */       kc562.setAaz267(kc41.getAaz267());
/* 103 */       kc562.setAac001(dto.getAac001());
/* 104 */       if (tb.formateAka120(dto.getSaka120b()) == null) {
/* 105 */         kc562.setAka120(tb.formateAka121(dto.getSaka120b()));
/*     */       } else {
/* 107 */         kc562.setAka120(dto.getSaka120b());
/*     */       } 
/*     */       
/* 110 */       if (tb.formateAka120(dto.getSaka120b()) != null) {
/* 111 */         kc562.setAka121(tb.formateAka120(dto.getSaka120b()));
/*     */       } else {
/* 113 */         kc562.setAka121(dto.getSaka120b());
/*     */       } 
/*     */       
/* 116 */       kc562.setAke001(dto.getAke001b());
/* 117 */       kc562.setAae030(Long.valueOf(Long.parseLong(dto.getAae030b().replaceAll("-", ""))));
/* 118 */       if (!dto.getAae031b().equals("")) {
/* 119 */         kc562.setAae031(Long.valueOf(Long.parseLong(dto.getAae031b().replaceAll("-", ""))));
/*     */       }
/* 121 */       kc562.setAka074(dto.getAka074b());
/* 122 */       kc562.setAae013(dto.getAae013());
/* 123 */       sess.save(kc562);
/*     */     } 
/* 125 */     if (dto.getAke001c() != null && !dto.getAae030c().equals("")) {
/* 126 */       Kc56 kc563 = new Kc56();
/* 127 */       kc563.setEkz006(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_EKZ006"))));
/* 128 */       kc563.setAaz267(kc41.getAaz267());
/* 129 */       kc563.setAac001(dto.getAac001());
/* 130 */       if (tb.formateAka120(dto.getSaka120c()) == null) {
/* 131 */         kc563.setAka120(tb.formateAka121(dto.getSaka120c()));
/*     */       } else {
/* 133 */         kc563.setAka120(dto.getSaka120c());
/*     */       } 
/*     */       
/* 136 */       if (tb.formateAka120(dto.getSaka120c()) != null) {
/* 137 */         kc563.setAka121(tb.formateAka120(dto.getSaka120c()));
/*     */       } else {
/* 139 */         kc563.setAka121(dto.getSaka120c());
/*     */       } 
/*     */       
/* 142 */       kc563.setAke001(dto.getAke001c());
/* 143 */       kc563.setAae030(Long.valueOf(Long.parseLong(dto.getAae030c().replaceAll("-", ""))));
/* 144 */       if (!dto.getAae031c().equals("")) {
/* 145 */         kc563.setAae031(Long.valueOf(Long.parseLong(dto.getAae031c().replaceAll("-", ""))));
/*     */       }
/* 147 */       kc563.setAka074(dto.getAka074c());
/* 148 */       kc563.setAae013(dto.getAae013());
/* 149 */       sess.save(kc563);
/*     */     } 
/* 151 */     if (dto.getAke001d() != null && !dto.getAae030d().equals("")) {
/* 152 */       Kc56 kc564 = new Kc56();
/* 153 */       kc564.setEkz006(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_EKZ006"))));
/* 154 */       kc564.setAaz267(kc41.getAaz267());
/* 155 */       kc564.setAac001(dto.getAac001());
/* 156 */       if (tb.formateAka120(dto.getSaka120d()) == null) {
/* 157 */         kc564.setAka120(tb.formateAka121(dto.getSaka120d()));
/*     */       } else {
/* 159 */         kc564.setAka120(dto.getSaka120d());
/*     */       } 
/*     */       
/* 162 */       if (tb.formateAka120(dto.getSaka120d()) != null) {
/* 163 */         kc564.setAka121(tb.formateAka120(dto.getSaka120d()));
/*     */       } else {
/* 165 */         kc564.setAka121(dto.getSaka120d());
/*     */       } 
/* 167 */       kc564.setAke001(dto.getAke001d());
/* 168 */       kc564.setAae030(Long.valueOf(Long.parseLong(dto.getAae030d().replaceAll("-", ""))));
/* 169 */       if (!dto.getAae031d().equals("")) {
/* 170 */         kc564.setAae031(Long.valueOf(Long.parseLong(dto.getAae031d().replaceAll("-", ""))));
/*     */       }
/* 172 */       kc564.setAka074(dto.getAka074d());
/* 173 */       kc564.setAae013(dto.getAae013());
/* 174 */       sess.save(kc564);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public String formateAka120(String aka120) throws AppException {
/* 181 */     HBSession session = HBUtil.getHBSession();
/* 182 */     CommonQueryBS query_person = new CommonQueryBS();
/* 183 */     query_person.setConnection(session.connection());
/* 184 */     String sql = "select aaa103 aka121 from v_aa10 where aaa100='AKA120' and aaa102= '" + aka120 + "'";
/* 185 */     query_person.setQuerySQL(sql);
/* 186 */     Vector<?> vector_person = query_person.query();
/* 187 */     Iterator<?> iterator_person = vector_person.iterator();
/* 188 */     transactMedicinalRecordRegisterDTO dto1 = new transactMedicinalRecordRegisterDTO();
/* 189 */     while (iterator_person.hasNext()) {
/* 190 */       HashMap tmp = (HashMap)iterator_person.next();
/* 191 */       CopyIgnoreProperty.copyHashMap(tmp, dto1);
/*     */     } 
/* 193 */     return dto1.getAka121();
/*     */   }
/*     */ 
/*     */   
/*     */   public String formateAka121(String aka121) throws AppException {
/* 198 */     HBSession session = HBUtil.getHBSession();
/* 199 */     CommonQueryBS query_person = new CommonQueryBS();
/* 200 */     query_person.setConnection(session.connection());
/* 201 */     String sql = "select aka120 from ka06 a where aae100='1' and aaz164=(Select Max(Aaz164) From Ka06 Where Aka121 = a.Aka121) and aka121= '" + aka121 + "'";
/* 202 */     query_person.setQuerySQL(sql);
/* 203 */     Vector<?> vector_person = query_person.query();
/* 204 */     Iterator<?> iterator_person = vector_person.iterator();
/* 205 */     transactMedicinalRecordRegisterDTO dto1 = new transactMedicinalRecordRegisterDTO();
/* 206 */     while (iterator_person.hasNext()) {
/* 207 */       HashMap tmp = (HashMap)iterator_person.next();
/* 208 */       CopyIgnoreProperty.copyHashMap(tmp, dto1);
/*     */     } 
/* 210 */     return dto1.getAka120();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public transactMedicinalRecordRegisterDTO getTMRRInfo(CheckRegDTO chrDTO) {
/* 219 */     transactMedicinalRecordRegisterDTO dto = new transactMedicinalRecordRegisterDTO();
/* 220 */     StringBuffer sql = new StringBuffer();
/*     */     try {
/* 222 */       MedicalCommonBS.getQualification1(chrDTO.getAac001(), HBUtil.getSysdate());
/* 223 */     } catch (Exception e) {
/* 224 */       if (e instanceof AppException) {
/* 225 */         dto.setFlag("-1");
/*     */       }
/*     */     } 
/* 228 */     sql.append(" from Kc41 a where a.aka083='45' and a.aae016='1' and a.aac001 =" + chrDTO.getAac001());
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 237 */     HBSession sess = HBUtil.getHBSession();
/* 238 */     Query query = sess.createQuery(sql.toString());
/* 239 */     List<?> queryList = query.list();
/* 240 */     if (queryList.size() != 0)
/*     */     {
/*     */       
/* 243 */       dto.setTransactMedicinalRecordRegisterList(queryList);
/*     */     }
/* 245 */     return dto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public transactMedicinalRecordRegisterDTO getKc56(transactMedicinalRecordRegisterDTO prrdto) throws AppException {
/* 256 */     transactMedicinalRecordRegisterDTO dto = new transactMedicinalRecordRegisterDTO();
/* 257 */     StringBuffer sql = new StringBuffer();
/* 258 */     sql.append("from Kc56 a where a.aaz267 = " + prrdto.getAaz267());
/* 259 */     HBSession sess = HBUtil.getHBSession();
/* 260 */     Query query = sess.createQuery(sql.toString());
/* 261 */     List<?> queryList = query.list();
/* 262 */     if (queryList.size() != 0)
/*     */     {
/*     */       
/* 265 */       dto.setTransactMedicinalRecordRegisterList(queryList);
/*     */     }
/* 267 */     return dto;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\medicalbenefitapplymgmt\bs\transactMedicinalRecordRegisterBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
