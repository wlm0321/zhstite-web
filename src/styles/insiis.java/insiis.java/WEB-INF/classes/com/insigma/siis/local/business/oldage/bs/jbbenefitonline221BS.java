/*     */ package WEB.com.insigma.siis.local.business.oldage.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.comm.CodeManager;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.accountmanage.bs.OldageTransoutApplyEventBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac02;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac05;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac38;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.entity.Ac24;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessEventDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogDTO;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.business.common.entity.Ea30;
/*     */ import com.insigma.siis.local.business.common.entity.Ea31;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Ac43;
/*     */ import com.insigma.siis.local.business.oldage.bs.BenefitDTO;
/*     */ import com.insigma.siis.local.business.oldage.entity.Ac70;
/*     */ import com.insigma.siis.local.business.oldage.entity.Ic05;
/*     */ import com.insigma.siis.local.module.oldagemgmt.jbbenefitonline221.jbbenefitonline221DTO;
/*     */ import com.insigma.siis.local.util.CopyEventBeanExtends;
/*     */ import com.insigma.siis.local.util.KeyAndValueDTO;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Iterator;
/*     */ import java.util.LinkedList;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ import org.hibernate.SQLQuery;
/*     */ 
/*     */ public class jbbenefitonline221BS
/*     */   extends BSSupport {
/*     */   private Long aaz002;
/*     */   private jbbenefitonline221DTO jbbenefitonline221DTO;
/*     */   
/*     */   public Long getAaz002() {
/*  42 */     return this.aaz002;
/*     */   }
/*     */ 
/*     */   
/*     */   public jbbenefitonline221BS() {}
/*     */ 
/*     */   
/*     */   public jbbenefitonline221BS(Long aaz002) {
/*  50 */     this.aaz002 = aaz002;
/*     */   }
/*     */   
/*     */   public jbbenefitonline221BS(Long aaz002, jbbenefitonline221DTO jbbenefitonline221DTO1) {
/*  54 */     this.aaz002 = aaz002;
/*  55 */     this.jbbenefitonline221DTO = jbbenefitonline221DTO1;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<KeyAndValueDTO<String, String>> getCheckPerson(Long aac001) throws AppException {
/*  65 */     LinkedList<KeyAndValueDTO<String, String>> dto = null;
/*  66 */     List<Long> list_aaz159 = null;
/*  67 */     HBSession session = HBUtil.getHBSession();
/*  68 */     Query query = session.createQuery("from Ac02 where aac001 =:aac001   and eac070 in ('0','1') and aae140 ='12' ");
/*  69 */     query.setLong("aac001", aac001.longValue());
/*  70 */     List<Ac02> list = query.list();
/*  71 */     if (list == null || list.isEmpty())
/*  72 */       throw new AppException("1銆佽浜哄憳娌℃湁鍙敮浠樼殑鍦ㄨ亴鍏昏€侀櫓绉嶏紝璇锋牳鏌ヨ浜哄憳鐨勫弬淇濅俊鎭紒"); 
/*  73 */     list_aaz159 = new ArrayList<Long>();
/*  74 */     for (int i = 0; i < list.size(); i++) {
/*  75 */       list_aaz159.add(((Ac02)list.get(i)).getAaz159());
/*     */     }
/*     */     
/*  78 */     Query query_ac70 = session.createQuery("from Ac70 where aac001 =:aac001   ");
/*  79 */     query_ac70.setLong("aac001", aac001.longValue());
/*     */     
/*  81 */     List<Ac70> list_ac70 = query_ac70.list();
/*  82 */     if (list_ac70 != null && !list_ac70.isEmpty()) {
/*  83 */       throw new AppException("璇ヤ汉鍛樺凡鍋氳繃杞Щ鎶樼畻涓氬姟,涓嶈兘鍋?21鎶垫墸");
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  90 */     List<Ac43> ac43_list = session.createQuery("from Ac43 Where aac001=" + aac001 + " And aae140 In ('12','17') and aae017='0' And aae078='0'").list();
/*  91 */     if (ac43_list != null && ac43_list.size() > 0) {
/*  92 */       throw new AppException("璇ヤ汉鍛樺瓨鍦ㄥ煄涔″眳淇濇垨鍩庝埂灞呬繚璐㈡斂琛ヨ创缂磋垂鏈埌璐﹁褰曪紒");
/*     */     }
/*     */     
/*  95 */     SQLQuery sqlquery = session.createSQLQuery("Select a.aae140,sbp_public.f_Get_Codeview('AAE140',a.aae140) From ac02 a Where Not exists(Select 1 From ic03 b Where a.aaz159 = b.aaz159 and b.aae160 in ('60','62')) And Not exists(Select 1 From ic05 c Where a.aaz159 = c.aaz159) And a.aaz159 in (:aaz159)");
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 100 */     sqlquery.setParameterList("aaz159", list_aaz159);
/* 101 */     Iterator<Object[]> ite = sqlquery.list().iterator();
/* 102 */     if (!ite.hasNext())
/* 103 */       throw new AppException("2銆佽浜哄憳娌℃湁鍙敮浠樼殑鍦ㄨ亴闄╃锛岃鏍告煡璇ヤ汉鍛樼殑鍙備繚淇℃伅锛?); 
/* 104 */     dto = new LinkedList<KeyAndValueDTO<String, String>>();
/* 105 */     while (ite.hasNext()) {
/* 106 */       KeyAndValueDTO<String, String> dto_aae140 = new KeyAndValueDTO();
/* 107 */       Object[] obj = ite.next();
/* 108 */       dto_aae140.setKey(obj[0].toString());
/* 109 */       dto_aae140.setValue(obj[1].toString());
/* 110 */       dto.add(dto_aae140);
/*     */     } 
/* 112 */     if (dto.size() > 1)
/* 113 */       dto.addFirst(new KeyAndValueDTO("-1", "鎵€鏈?)); 
/* 114 */     return dto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getac01(Long aac001) throws AppException {
/* 124 */     HBSession sess = HBUtil.getHBSession();
/* 125 */     Query query_ac01 = sess.createQuery(" from Ac01 where eac068 ='3' and aac001= :aac001 ");
/* 126 */     query_ac01.setLong("aac001", aac001.longValue());
/* 127 */     List<Ac01> ac01Lst = query_ac01.list();
/* 128 */     if (ac01Lst == null || ac01Lst.isEmpty()) {
/* 129 */       return 1;
/*     */     }
/* 131 */     return 2;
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
/*     */   public Long checkPersonInsure(Long aac001, String aae140, String eac070) throws AppException {
/* 145 */     HBSession session = HBUtil.getHBSession();
/* 146 */     Query query = session.createQuery("from Ac02 where aac001 = :aac001 and aac001 ='1' and aae140 =:aae140");
/* 147 */     query.setLong("aac001", aac001.longValue());
/* 148 */     query.setString("aae140", aae140);
/* 149 */     List<Ac02> list_ac02 = query.list();
/* 150 */     if (list_ac02 == null || list_ac02.isEmpty())
/* 151 */       throw new AppException("璇ヤ汉鍛樹笉瀛樺湪" + CodeManager.getValueByCode("AAE140", aae140) + "鍙備繚璁板綍"); 
/* 152 */     if (list_ac02.size() > 1)
/* 153 */       throw new AppException("璇ヤ汉鍛? + CodeManager.getValueByCode("AAE140", aae140) + "瀛樺湪澶氭潯鍙備繚璁板綍"); 
/* 154 */     Ac02 ac02 = list_ac02.get(0);
/* 155 */     if (!"4".equals(ac02.getAac008()))
/* 156 */       throw new AppException("璇ヤ汉鍛? + CodeManager.getValueByCode("AAE140", aae140) + "鏈粓姝?); 
/* 157 */     if ("0".equals(eac070)) {
/* 158 */       if (!"0".equals(ac02.getEac070()) && !"1".equals(ac02.getEac070())) {
/* 159 */         throw new AppException("璇ヤ汉鍛? + CodeManager.getValueByCode("AAE140", aae140) + "闈炲湪鑱?);
/*     */       }
/* 161 */     } else if ("1".equals(eac070) && (
/* 162 */       "0".equals(ac02.getEac070()) || "1".equals(ac02.getEac070()))) {
/* 163 */       throw new AppException("璇ヤ汉鍛? + CodeManager.getValueByCode("AAE140", aae140) + "闈為€€浼?);
/*     */     } 
/* 165 */     SQLQuery sqlquery = session.createSQLQuery("select c.aaa121,c.aae016 from ic03 a,aa50 b,ae02 c where a.aaz308 = b.aaz308 and b.aaz002 = c.aaz002 and a.aaz159 = :aaz159 and a.aae160 in ('60','62')");
/*     */     
/* 167 */     sqlquery.setLong("aaz159", ac02.getAaz159().longValue());
/* 168 */     Iterator<Object[]> ite = sqlquery.list().iterator();
/* 169 */     if (ite.hasNext()) {
/* 170 */       Object[] obj = ite.next();
/* 171 */       String aaa121 = obj[0].toString();
/* 172 */       String aae016 = obj[1].toString();
/* 173 */       if (!"0".equals(aae016)) {
/* 174 */         throw new AppException("璇ヤ汉鍛? + CodeManager.getValueByCode("AAE140", aae140) + "宸茬粡鍔炵悊杩? + CodeManager.getValueByCode("AAA121", aaa121) + "涓氬姟锛?);
/*     */       }
/* 176 */       throw new AppException("璇ヤ汉鍛? + CodeManager.getValueByCode("AAE140", aae140) + "宸茬粡鐢宠鍔炵悊" + CodeManager.getValueByCode("AAA121", aaa121) + "涓氬姟锛屼絾鏈鏍革紒");
/*     */     } 
/*     */     
/* 179 */     sqlquery = session.createSQLQuery("select c.aaa121,c.aae016 from ic05 a,aa50 b,ae02 c where a.aaz308 = b.aaz308 and b.aaz002 = c.aaz002 and a.aaz159 = :aaz159");
/*     */     
/* 181 */     sqlquery.setLong("aaz159", ac02.getAaz159().longValue());
/* 182 */     ite = sqlquery.list().iterator();
/* 183 */     if (ite.hasNext()) {
/* 184 */       Object[] obj = ite.next();
/* 185 */       String aaa121 = obj[0].toString();
/* 186 */       String aae016 = obj[1].toString();
/* 187 */       if (!"0".equals(aae016)) {
/* 188 */         throw new AppException("璇ヤ汉鍛? + CodeManager.getValueByCode("AAE140", aae140) + "宸茬粡鍔炵悊杩? + CodeManager.getValueByCode("AAA121", aaa121) + "涓氬姟锛?);
/*     */       }
/* 190 */       throw new AppException("璇ヤ汉鍛? + CodeManager.getValueByCode("AAE140", aae140) + "宸茬粡鐢宠鍔炵悊" + CodeManager.getValueByCode("AAA121", aaa121) + "涓氬姟锛屼絾鏈鏍革紒");
/*     */     } 
/*     */     
/* 193 */     return ac02.getAaz159();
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
/*     */   public List<BenefitDTO> calculateBenefitOnline(Long aac001, String aae140) throws AppException {
/* 205 */     HBSession session = HBUtil.getHBSession();
/* 206 */     SQLQuery sqlquery = null;
/* 207 */     List<BenefitDTO> list_aaz159 = null;
/* 208 */     if ("-1".equals(aae140)) {
/* 209 */       sqlquery = session.createSQLQuery("select a.aaz159,a.aae140,nvl(a.aic001,0) aic001 from ac02 a where a.aac001 = :aac001 and a.aae140 like '1%' and a.eac070 in ('0','1')  /*and a.aac008 = '1'*/ and not exists(Select 1 From ic03 b Where a.aaz159 = b.aaz159 and b.aae160 in ('60','62')) and not exists(Select 1 From ic05 c Where a.aaz159 = c.aaz159)");
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 214 */       sqlquery.setLong("aac001", aac001.longValue());
/*     */     } else {
/* 216 */       sqlquery = session.createSQLQuery("select a.aaz159,a.aae140,nvl(a.aic001,0) aic001 from ac02 a where a.aac001 = :aac001 and a.aae140 =:aae140 and a.eac070 in ('0','1')  /*and a.aac008 = '1'*/ and not exists(Select 1 From ic03 b Where a.aaz159 = b.aaz159 and b.aae160 in ('60','62')) and not exists(Select 1 From ic05 c Where a.aaz159 = c.aaz159)");
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 221 */       sqlquery.setLong("aac001", aac001.longValue());
/* 222 */       sqlquery.setString("aae140", aae140);
/*     */     } 
/* 224 */     Iterator<Object[]> ite = sqlquery.list().iterator();
/* 225 */     if (!ite.hasNext())
/* 226 */       throw new AppException("3銆佽浜哄憳娌℃湁鍙敮浠樼殑鍦ㄨ亴鍏昏€侀櫓绉嶏紝璇锋牳鏌ヨ浜哄憳鐨勫弬淇濅俊鎭紒"); 
/* 227 */     list_aaz159 = new ArrayList<BenefitDTO>();
/* 228 */     while (ite.hasNext()) {
/* 229 */       Object[] obj = ite.next();
/* 230 */       Long aaz159_temp = Long.valueOf(obj[0].toString());
/* 231 */       String aae140_temp = obj[1].toString();
/* 232 */       Long aic001_temp = Long.valueOf(obj[2].toString());
/* 233 */       list_aaz159.add(new BenefitDTO(aaz159_temp, aae140_temp, Double.valueOf(0.0D), Double.valueOf(0.0D), Long.valueOf(0L), aic001_temp));
/*     */     } 
/* 235 */     return list_aaz159;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public KeyAndValueDTO<Double, Double> getIncumbencyPersonnelAccount(List<BenefitDTO> list_aaz159) throws AppException {
/* 245 */     List<Long> list = null;
/* 246 */     KeyAndValueDTO<Double, Double> dto = new KeyAndValueDTO(Double.valueOf(0.0D), Double.valueOf(0.0D));
/* 247 */     if (list_aaz159 == null || list_aaz159.isEmpty())
/* 248 */       return dto; 
/* 249 */     list = new ArrayList<Long>();
/* 250 */     for (int i = 0; i < list_aaz159.size(); i++) {
/* 251 */       if (!"13".equals(((BenefitDTO)list_aaz159.get(i)).getAae140()))
/*     */       {
/* 253 */         list.add(((BenefitDTO)list_aaz159.get(i)).getAaz159()); } 
/*     */     } 
/* 255 */     if (list.isEmpty())
/* 256 */       return dto; 
/* 257 */     HBSession session = HBUtil.getHBSession();
/* 258 */     SQLQuery sqlquery = session.createSQLQuery("Select nvl(sum(a.eac027+a.eac028+a.eac029+a.eac030),0) eic005,nvl(Sum(a.eac028+a.eac030),0) eic006  From Ic02 a,(Select Max(a.aae001) aae001,a.aaz159 From ic02 a Where a.aaz159 In (:aaz159) Group By a.aaz159) b Where a.aaz159 = b.aaz159 And a.aae001 = b.aae001 ");
/*     */ 
/*     */ 
/*     */     
/* 262 */     sqlquery.setParameterList("aaz159", list);
/* 263 */     Object[] obj = (Object[])sqlquery.uniqueResult();
/* 264 */     if (obj != null) {
/* 265 */       dto.setKey(Double.valueOf(obj[0].toString()));
/* 266 */       dto.setValue(Double.valueOf(obj[1].toString()));
/*     */     } 
/* 268 */     return dto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<BenefitDTO> getIncumbencyPersonnelAccountByAae140(List<BenefitDTO> list_aaz159) throws AppException {
/* 279 */     List<BenefitDTO> list_ic02 = new ArrayList<BenefitDTO>();
/* 280 */     List<Long> list_temp = new ArrayList<Long>();
/* 281 */     List<Long> list = null;
/* 282 */     if (list_aaz159 == null || list_aaz159.isEmpty())
/* 283 */       return null; 
/* 284 */     list = new ArrayList<Long>();
/* 285 */     for (int i = 0; i < list_aaz159.size(); i++) {
/* 286 */       list.add(((BenefitDTO)list_aaz159.get(i)).getAaz159());
/*     */     }
/* 288 */     if (list.isEmpty())
/* 289 */       return null; 
/* 290 */     HBSession session = HBUtil.getHBSession();
/* 291 */     SQLQuery sqlquery = session.createSQLQuery("Select a.aaz159,c.aae140, decode(c.aae140,'13',0,nvl(sum(a.eac027+a.eac028+a.eac029+a.eac030),0)) eic005,decode(c.aae140,'13',0,nvl(Sum(a.eac028+a.eac030),0)) eic006,decode(c.aae140,'13',0,nvl(Sum(a.eac058),0)) aic079,decode(c.aae140,'13','0',nvl(sum(c.aic001),0)) aic001 From Ic02 a, (Select Max(a.aae001) aae001,a.aaz159 From ic02 a Where a.aaz159 In (:aaz159)  Group By a.aaz159) b,Ac02 c Where a.aaz159 = b.aaz159 and a.aaz159 = c.aaz159 And a.aae001 = b.aae001 group by a.aaz159,c.aae140 order by c.aae140");
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 301 */     sqlquery.setParameterList("aaz159", list);
/* 302 */     Iterator<Object[]> ite = sqlquery.list().iterator();
/* 303 */     while (ite.hasNext()) {
/* 304 */       Object[] obj = ite.next();
/* 305 */       BenefitDTO dto = new BenefitDTO();
/* 306 */       dto.setAaz159(Long.valueOf(obj[0].toString()));
/* 307 */       dto.setAae140(obj[1].toString());
/* 308 */       dto.setEic005(Double.valueOf(obj[2].toString()));
/* 309 */       dto.setEic006(Double.valueOf(obj[3].toString()));
/* 310 */       dto.setAic079(Long.valueOf(obj[4].toString()));
/* 311 */       dto.setAic001(Long.valueOf(obj[5].toString()));
/* 312 */       list_ic02.add(dto);
/* 313 */       list_temp.add(Long.valueOf(obj[0].toString()));
/*     */     } 
/* 315 */     if (list_temp.isEmpty()) {
/* 316 */       for (int k = 0; k < list_aaz159.size(); k++)
/* 317 */         list_ic02.add(new BenefitDTO(((BenefitDTO)list_aaz159.get(k)).getAaz159(), ((BenefitDTO)list_aaz159.get(k)).getAae140(), Double.valueOf(0.0D), Double.valueOf(0.0D), Long.valueOf(0L), ((BenefitDTO)list_aaz159.get(k)).getAic001())); 
/* 318 */       return list_ic02;
/*     */     } 
/* 320 */     if (!list_temp.isEmpty() && list_temp.containsAll(list))
/* 321 */       return list_ic02; 
/* 322 */     for (int j = 0; j < list_aaz159.size(); j++) {
/* 323 */       if (!list_temp.contains(((BenefitDTO)list_aaz159.get(j)).getAaz159()))
/*     */       {
/* 325 */         list_ic02.add(new BenefitDTO(((BenefitDTO)list_aaz159.get(j)).getAaz159(), ((BenefitDTO)list_aaz159.get(j)).getAae140(), Double.valueOf(0.0D), Double.valueOf(0.0D), Long.valueOf(0L), ((BenefitDTO)list_aaz159.get(j)).getAic001())); } 
/*     */     } 
/* 327 */     return list_ic02;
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
/*     */   public Long getAae041(List<BenefitDTO> list_aaz159, Long aac001, String eac040) throws AppException {
/* 340 */     Long aae041 = null;
/* 341 */     List<Long> list = new ArrayList<Long>();
/* 342 */     List<String> list_aae140 = new ArrayList<String>();
/* 343 */     if (list_aaz159 == null || list_aaz159.isEmpty())
/* 344 */       return null; 
/* 345 */     for (int i = 0; i < list_aaz159.size(); i++) {
/* 346 */       list.add(((BenefitDTO)list_aaz159.get(i)).getAaz159());
/* 347 */       list_aae140.add(((BenefitDTO)list_aaz159.get(i)).getAae140());
/*     */     } 
/* 349 */     if (list.isEmpty())
/* 350 */       return null; 
/* 351 */     HBSession session = HBUtil.getHBSession();
/* 352 */     List<Long> list_aaz223 = new ArrayList<Long>();
/* 353 */     List<Ac43> list_ac43 = null;
/* 354 */     if ("2".equals(eac040) || "3".equals(eac040) || "4".equals(eac040) || "6".equals(eac040)) {
/* 355 */       SQLQuery query = session.createSQLQuery("Select aaz223 From ac43 Where Aaz159 in (:aaz159) And aae078 = '0' and eac002 = '0' and aae017 = '0' And aae140 in ('10','11') And  Aae003 >=Sbp_Public.f_Add_Month(Sbp_Public.f_Get_Yearmonth(Sysdate, 1),-1 *Sbp_Public.f_Get_Policypara('JFDZZHYS'))");
/*     */ 
/*     */ 
/*     */       
/* 359 */       query.setParameterList("aaz159", list);
/* 360 */       Iterator ite = query.list().iterator();
/* 361 */       while (ite.hasNext()) {
/* 362 */         Object aaz223 = ite.next();
/* 363 */         list_aaz223.add(Long.valueOf(aaz223.toString()));
/*     */       } 
/* 365 */       if (list_aaz223 != null && !list_aaz223.isEmpty()) {
/* 366 */         Query query_ac43 = session.createQuery("select a from Ac43 a where a.aaz223 in (:aaz223)");
/* 367 */         query_ac43.setParameterList("aaz223", list_aaz223);
/* 368 */         list_ac43 = query_ac43.list();
/* 369 */         if (list_ac43 != null && !list_ac43.isEmpty()) {
/* 370 */           for (int j = 0; j < list_ac43.size(); j++) {
/* 371 */             ((Ac43)list_ac43.get(j)).setAae078("3");
/* 372 */             session.update(list_ac43.get(j));
/*     */           } 
/*     */         }
/*     */       } 
/* 376 */       session.flush();
/*     */     } 
/* 378 */     SQLQuery sqlquery = session.createSQLQuery(" Select Max(aae003) From  (select max(aae003) aae003 from Ac43 where aaz159 in (:aaz159)  and aae017 = '0' and aae078<>'0' and eac002 = '0' Union All  Select max(to_number(aae001||Lpad(aic079,2,'0'))) aae003 From  ica5 Where aac001 = :aac001 And aae140 in (:aae140) and aae001<1998 And aic079<>0)");
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 383 */     sqlquery.setParameterList("aaz159", list);
/* 384 */     sqlquery.setParameterList("aae140", list_aae140);
/* 385 */     sqlquery.setLong("aac001", aac001.longValue());
/* 386 */     Object obj = sqlquery.uniqueResult();
/* 387 */     if (obj != null)
/* 388 */       aae041 = Long.valueOf(obj.toString()); 
/* 389 */     if (list_ac43 != null && !list_ac43.isEmpty()) {
/* 390 */       for (int j = 0; j < list_ac43.size(); j++) {
/* 391 */         ((Ac43)list_ac43.get(j)).setAae078("0");
/* 392 */         session.update(list_ac43.get(j));
/*     */       } 
/*     */     }
/* 395 */     session.flush();
/* 396 */     return aae041;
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
/*     */   public void OldAccountAccrual(List<BenefitDTO> list, String eac040, Long aae030) throws AppException {
/* 408 */     OldageTransoutApplyEventBS bs = new OldageTransoutApplyEventBS();
/* 409 */     if (list == null || list.isEmpty())
/*     */       return; 
/* 411 */     for (int i = 0; i < list.size(); i++) {
/* 412 */       if (!"13".equals(((BenefitDTO)list.get(i)).getAae140()))
/*     */       {
/* 414 */         bs.OldAccountCalculate(((BenefitDTO)list.get(i)).getAaz159(), aae030, eac040);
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
/*     */   private Long getUnitId(List<BenefitDTO> list_aaz159, Long aac001) throws AppException {
/* 427 */     HBSession session = HBUtil.getHBSession();
/* 428 */     Long aaz001 = Long.valueOf(0L);
/* 429 */     if (list_aaz159 == null || list_aaz159.isEmpty())
/* 430 */       return aaz001; 
/* 431 */     List<Long> list = new ArrayList<Long>();
/* 432 */     List<String> list_aae140 = new ArrayList<String>();
/* 433 */     for (int i = 0; i < list_aaz159.size(); i++) {
/* 434 */       list.add(((BenefitDTO)list_aaz159.get(i)).getAaz159());
/* 435 */       list_aae140.add(((BenefitDTO)list_aaz159.get(i)).getAae140());
/*     */     } 
/* 437 */     SQLQuery sqlquery = session.createSQLQuery("Select distinct a.aaz001,a.aae140 From ac43 a  Where a.aaz159 In (:aaz159) And a.aae140 In ('10','11','12') And  a.aae003 = (Select Max(aae003) From ac43  Where aaz159 In (:aaz159) And aae140  In ('10','11','12') and eac002 = '0' and aae017 = '0' and aae078<>'0' ) and  a.eac002 = '0' and a.aae017 = '0' and a.aae078<>'0' Order By a.aae140 Desc");
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 442 */     sqlquery.setParameterList("aaz159", list);
/* 443 */     Iterator<Object[]> ite = sqlquery.list().iterator();
/* 444 */     if (ite.hasNext()) {
/* 445 */       Object[] arrayOfObject = ite.next();
/* 446 */       aaz001 = Long.valueOf(arrayOfObject[0].toString());
/* 447 */       return aaz001;
/*     */     } 
/* 449 */     sqlquery = session.createSQLQuery("Select distinct a.aaz001,a.aae140 From ac43 a  Where a.aaz159 In (:aaz159) And a.aae140 not In ('10','11','12') And  a.aae003 = (Select Max(aae003) From ac43  Where aaz159 In (:aaz159) And aae140 not In ('10','11','12') and eac002 = '0' and aae017 = '0' and aae078<>'0' ) and  a.eac002 = '0' and a.aae017 = '0' and a.aae078<>'0' Order By a.aae140 Desc");
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 454 */     sqlquery.setParameterList("aaz159", list);
/* 455 */     ite = sqlquery.list().iterator();
/* 456 */     if (ite.hasNext()) {
/* 457 */       Object[] arrayOfObject = ite.next();
/* 458 */       aaz001 = Long.valueOf(arrayOfObject[0].toString());
/* 459 */       return aaz001;
/*     */     } 
/* 461 */     sqlquery = session.createSQLQuery("Select a.aaz001 From ica5 a Where a.aac001 = :aac001 And  a.aae001 = (Select Max(aae001) From ica5  Where aac001 = :aac001 And  aae001 <1998 And aae140 in (:aae140) and aic079<>0) and a.aae140 in (:aae140)");
/*     */ 
/*     */ 
/*     */     
/* 465 */     sqlquery.setLong("aac001", aac001.longValue());
/* 466 */     sqlquery.setParameterList("aae140", list_aae140);
/* 467 */     Object obj = sqlquery.uniqueResult();
/* 468 */     if (obj != null)
/* 469 */       return Long.valueOf(obj.toString()); 
/* 470 */     return aaz001;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void endinsure(Long aac001) throws AppException {
/* 481 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/* 483 */     List<Ac20> ac20Lst = new ArrayList<Ac20>();
/* 484 */     Query query_ac02 = sess.createQuery(" from Ac02 where aae140 in('12','17')  and aac008='1' and aac001= :aac001 order by aae140");
/* 485 */     query_ac02.setLong("aac001", aac001.longValue());
/* 486 */     List<Ac02> ac02Lst = query_ac02.list();
/* 487 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/* 488 */     BusinessLogDTO logDto = new BusinessLogDTO();
/* 489 */     logDto.setAaa121("A20085");
/* 490 */     Long aaz002 = null;
/* 491 */     Long aaz308 = null;
/*     */     
/*     */     try {
/* 494 */       aaz002 = BusinessLogBS.initializeBusLog("A20085", "1");
/* 495 */     } catch (Exception e) {
/* 496 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!", e);
/*     */     } 
/* 498 */     SysCal syscal = new SysCal();
/* 499 */     for (int h = 0; h < ac02Lst.size(); h++) {
/* 500 */       Long aaz159 = Long.valueOf(((Ac02)ac02Lst.get(h)).getAaz159().longValue());
/* 501 */       eventDto.setAaz002(aaz002);
/* 502 */       eventDto.setAaz309("AC05");
/*     */       try {
/* 504 */         aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/* 505 */       } catch (Exception e) {
/* 506 */         throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */       } 
/* 508 */       Query query_ac20 = sess.createQuery("from Ac20 a where a.aaz159=:aaz159");
/* 509 */       query_ac20.setLong("aaz159", aaz159.longValue());
/* 510 */       ac20Lst = query_ac20.list();
/* 511 */       Ac05 ac05 = new Ac05();
/* 512 */       ac05.setAaz308(aaz308);
/* 513 */       ac05.setAac050("07");
/* 514 */       ac05.setAaz157(((Ac20)ac20Lst.get(0)).getAaz157());
/* 515 */       ac05.setAaz159(aaz159);
/* 516 */       ac05.setAae035(syscal.getOpym());
/* 517 */       ac05.setAae160("鏍规嵁221鍙锋枃浠堕€€淇?);
/* 518 */       ac05.setAae036(HBUtil.getSysdate());
/* 519 */       ac05.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 520 */       sess.save(ac05);
/*     */       
/* 522 */       Ac24 ac24_n = new Ac24();
/* 523 */       ac24_n.setAaz162(Long.valueOf(HBUtil.getSequence("SQ_AAZ162")));
/* 524 */       ac24_n.setAaz308(aaz308);
/* 525 */       ac24_n.setEae001("AC02");
/* 526 */       ac24_n.setAae122("AAC008");
/* 527 */       ac24_n.setAae123(((Ac02)ac02Lst.get(h)).getAac008());
/* 528 */       ac24_n.setAae124("4");
/* 529 */       ac24_n.setAae121("浜哄憳鍙備繚鐘舵€?);
/* 530 */       sess.save(ac24_n);
/*     */       
/* 532 */       if (ac20Lst != null && !ac20Lst.isEmpty()) {
/* 533 */         for (int k = 0; k < ac20Lst.size(); k++) {
/* 534 */           Ac24 ac24 = new Ac24();
/* 535 */           ac24.setAaz308(aaz308);
/* 536 */           ac24.setEae001("AC20");
/* 537 */           ac24.setAaz162(Long.valueOf(HBUtil.getSequence("SQ_AAZ162")));
/* 538 */           ac24.setAae122("AAC031");
/* 539 */           ac24.setAae123(((Ac20)ac20Lst.get(k)).getAac031());
/* 540 */           ac24.setAae124("3");
/* 541 */           ac24.setAae121("涓汉缂磋垂鐘舵€?);
/* 542 */           sess.save(ac24);
/*     */         } 
/*     */       }
/*     */ 
/*     */       
/* 547 */       Ac02 ac02 = ac02Lst.get(h);
/* 548 */       ac02.setAac008("4");
/* 549 */       sess.update(ac02);
/*     */       
/* 551 */       Ea30 ea30 = new Ea30();
/* 552 */       CopyEventBeanExtends.copy(ac02, ea30);
/* 553 */       ea30.setEac124(Long.valueOf(HBUtil.getSequence("SQ_EAC124")));
/* 554 */       ea30.setAac008("4");
/* 555 */       ea30.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 556 */       ea30.setAae031(syscal.getOpym());
/* 557 */       ea30.setAae002(syscal.getOpym());
/* 558 */       sess.save(ea30);
/*     */       
/* 560 */       Ac20 ac20 = ac20Lst.get(0);
/* 561 */       ac20.setAac031("3");
/* 562 */       sess.update(ac20);
/*     */       
/* 564 */       Ea31 ea31 = new Ea31();
/* 565 */       CopyEventBeanExtends.copy(ac20, ea31);
/* 566 */       ea31.setEac123(Long.valueOf(HBUtil.getSequence("SQ_EAC123")));
/* 567 */       ea31.setAac031("3");
/* 568 */       ea31.setAae031(syscal.getOpym());
/* 569 */       ea31.setAae002(syscal.getOpym());
/* 570 */       ea31.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 571 */       sess.save(ea31);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object save() throws AppException {
/* 581 */     HBSession session = HBUtil.getHBSession();
/* 582 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/* 583 */     eventDto.setAaz002(this.aaz002);
/* 584 */     eventDto.setAaz309("Ic05");
/*     */     
/* 586 */     Long aae002 = (new SysCal()).getOpym();
/* 587 */     List<BenefitDTO> list_aaz159 = calculateBenefitOnline(this.jbbenefitonline221DTO.getAac001(), this.jbbenefitonline221DTO.getAae140());
/* 588 */     List<BenefitDTO> list1_aaz159 = calculateBenefitOnline(this.jbbenefitonline221DTO.getAac001(), "17");
/* 589 */     Long aaz001 = getUnitId(list_aaz159, this.jbbenefitonline221DTO.getAac001());
/* 590 */     List<BenefitDTO> list_ic02 = getIncumbencyPersonnelAccountByAae140(list_aaz159);
/* 591 */     List<BenefitDTO> list1_ic02 = getIncumbencyPersonnelAccountByAae140(list1_aaz159);
/* 592 */     for (int i = 0; i < 2; i++) {
/* 593 */       Long aaz308; Ic05 ic05 = new Ic05();
/*     */ 
/*     */       
/*     */       try {
/* 597 */         aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/* 598 */       } catch (Exception e) {
/* 599 */         throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!!");
/*     */       } 
/* 601 */       ic05.setAaz001(aaz001);
/* 602 */       ic05.setAaz308(aaz308);
/* 603 */       ic05.setAaz002(this.aaz002);
/* 604 */       ic05.setAae002(aae002);
/* 605 */       ic05.setAac001(this.jbbenefitonline221DTO.getAac001());
/* 606 */       if (i == 0) {
/* 607 */         ic05.setAaz159(((BenefitDTO)list_ic02.get(0)).getAaz159());
/* 608 */         ic05.setAae140(((BenefitDTO)list_ic02.get(0)).getAae140());
/* 609 */         ic05.setAae201(((BenefitDTO)list_ic02.get(0)).getAic079());
/* 610 */         ic05.setEic005(this.jbbenefitonline221DTO.getAae020());
/* 611 */         ic05.setEic006(this.jbbenefitonline221DTO.getAae020());
/* 612 */         ic05.setEic007(this.jbbenefitonline221DTO.getAae020());
/* 613 */         ic05.setEac046(this.jbbenefitonline221DTO.getAae020());
/*     */       } else {
/* 615 */         ic05.setAaz159(((BenefitDTO)list1_ic02.get(0)).getAaz159());
/* 616 */         ic05.setAae140(((BenefitDTO)list1_ic02.get(0)).getAae140());
/* 617 */         ic05.setAae201(((BenefitDTO)list1_ic02.get(0)).getAic079());
/* 618 */         ic05.setEic005(this.jbbenefitonline221DTO.getAae022());
/* 619 */         ic05.setEic006(this.jbbenefitonline221DTO.getAae022());
/* 620 */         ic05.setEic007(this.jbbenefitonline221DTO.getAae022());
/* 621 */         ic05.setEac046(this.jbbenefitonline221DTO.getAae022());
/*     */       } 
/* 623 */       ic05.setEac044(this.jbbenefitonline221DTO.getEac044());
/* 624 */       ic05.setAae042(this.jbbenefitonline221DTO.getAae042());
/* 625 */       ic05.setAae013(this.jbbenefitonline221DTO.getAae013());
/* 626 */       ic05.setEae009(Long.valueOf(0L));
/*     */       
/* 628 */       ic05.setAae200(Long.valueOf(0L));
/* 629 */       ic05.setEic008(Double.valueOf(0.0D));
/* 630 */       ic05.setAic249(Double.valueOf(0.0D));
/* 631 */       ic05.setAic250(Double.valueOf(0.0D));
/* 632 */       ic05.setAic281(Long.valueOf(0L));
/* 633 */       ic05.setAic282(Double.valueOf(0.0D));
/* 634 */       ic05.setEic014(Double.valueOf(0.0D));
/* 635 */       ic05.setEic015(Double.valueOf(0.0D));
/* 636 */       session.save(ic05);
/* 637 */       session.flush();
/*     */     } 
/*     */     
/* 640 */     Ac38 ac38 = new Ac38();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 647 */     Double aaa088 = Double.valueOf(this.jbbenefitonline221DTO.getAae022().doubleValue() + this.jbbenefitonline221DTO.getAae020().doubleValue());
/* 648 */     if (aaa088.doubleValue() != 0.0D) {
/* 649 */       ac38.setAaa121("T20022");
/* 650 */       ac38.setAac001(this.jbbenefitonline221DTO.getAac001());
/* 651 */       ac38.setAae002(aae002);
/* 652 */       ac38.setAae020(this.jbbenefitonline221DTO.getAae022());
/* 653 */       ac38.setAae022(this.jbbenefitonline221DTO.getAae020());
/* 654 */       ac38.setAaz308(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ308"))));
/* 655 */       ac38.setAaz001(aaz001);
/* 656 */       ac38.setEaz035(Long.valueOf(0L));
/* 657 */       ac38.setAae078("0");
/* 658 */       ac38.setEac070("0");
/* 659 */       ac38.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 660 */       ac38.setAae036(HBUtil.getSysdate());
/* 661 */       ac38.setAaz002(this.aaz002);
/* 662 */       ac38.setAae010(this.jbbenefitonline221DTO.getAae010());
/* 663 */       ac38.setAae008(this.jbbenefitonline221DTO.getAae008());
/* 664 */       session.save(ac38);
/* 665 */       session.flush();
/*     */     } 
/* 667 */     return this.aaz002;
/*     */   }
/*     */   
/*     */   public void load(Long aaz308) throws AppException {}
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\oldage\bs\jbbenefitonline221BS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
