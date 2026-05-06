/*     */ package WEB.com.insigma.siis.local.business.cooperativemedicalcare.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.IdCardManageBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ab02;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac02;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20ac25;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac21;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac22;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.FindJBPeopleDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.entity.Ac30;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.entity.Ac31;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.InsuranceRelationDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessEventDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.entity.Aa10;
/*     */ import com.insigma.siis.local.business.common.entity.Ab01;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.business.common.entity.Ea31;
/*     */ import com.insigma.siis.local.business.cooperativemedicalcare.bs.HZYLBackDTO;
/*     */ import com.insigma.siis.local.business.cooperativemedicalcare.bs.HZYLSaveDTO;
/*     */ import com.insigma.siis.local.business.cooperativemedicalcare.bs.PersonHZYLDTO;
/*     */ import com.insigma.siis.local.business.cooperativemedicalcare.bs.PersonNotInsuredDTO;
/*     */ import com.insigma.siis.local.business.cooperativemedicalcare.bs.ZhenAndCunDTO;
/*     */ import com.insigma.siis.local.business.cooperativemedicalcare.entity.Acn2;
/*     */ import com.insigma.siis.local.business.cooperativemedicalcare.entity.Acn3;
/*     */ import com.insigma.siis.local.business.cooperativemedicalcare.entity.Acna;
/*     */ import com.insigma.siis.local.business.cooperativemedicalcare.entity.Acp3;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Ac43;
/*     */ import com.insigma.siis.local.business.medicalmgmt.blacklistmgmt.entity.Kc51;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class HZYLnewpeopleBS
/*     */   extends BSSupport
/*     */ {
/*     */   public ZhenAndCunDTO zhenAndCunByAaz001(Long aaz001) throws AppException {
/*  53 */     ZhenAndCunDTO dto = new ZhenAndCunDTO();
/*  54 */     HBSession sess = HBUtil.getHBSession();
/*  55 */     Query queryAb01 = sess.createQuery("from Ab01 where aaz001=:aaz001");
/*  56 */     queryAb01.setLong("aaz001", aaz001.longValue());
/*  57 */     List<Ab01> ab01List = queryAb01.list();
/*  58 */     if (ab01List.size() > 0) {
/*  59 */       Query queryAa10 = sess.createQuery("from Aa10 where aaa100='EAC131' and aaa102=:aaa102");
/*  60 */       queryAa10.setString("aaa102", ((Ab01)ab01List.get(0)).getAab001());
/*  61 */       if (queryAa10.list().size() > 0) {
/*  62 */         Query queryAa10_2 = sess.createQuery("from Aa10 where aaa100='EAC130' and aaa102=:aaa102");
/*  63 */         queryAa10_2.setString("aaa102", ((Aa10)queryAa10.list().get(0)).getAaa105());
/*  64 */         if (queryAa10_2.list().size() > 0) {
/*  65 */           dto.setEac130(((Aa10)queryAa10_2.list().get(0)).getAaa102());
/*  66 */           dto.setEac131(((Ab01)ab01List.get(0)).getAab001());
/*     */         } else {
/*  68 */           throw new AppException("璇ュ崟浣嶅唴鐮佹病鏈夊搴旂殑闀?);
/*     */         } 
/*     */       } else {
/*  71 */         throw new AppException("璇ュ崟浣嶅唴鐮佹病鏈夊搴旂殑鏉?);
/*     */       } 
/*     */     } else {
/*  74 */       throw new AppException("娌℃湁璇ュ崟浣?);
/*     */     } 
/*     */     
/*  77 */     return dto;
/*     */   }
/*     */ 
/*     */   
/*     */   public HZYLBackDTO getACN2(Long aac001) throws AppException {
/*  82 */     HZYLBackDTO dto = new HZYLBackDTO();
/*  83 */     HBSession sess = HBUtil.getHBSession();
/*  84 */     Query queryAcn2 = sess.createQuery("from Acn2 where aac001=:aac001");
/*  85 */     queryAcn2.setLong("aac001", aac001.longValue());
/*  86 */     List<Acn2> acn2Lst = queryAcn2.list();
/*  87 */     if (acn2Lst.size() > 0) {
/*  88 */       CopyIgnoreProperty.copy(acn2Lst.get(0), dto);
/*     */     } else {
/*  90 */       dto.setAac001(Long.valueOf(-1L));
/*     */     } 
/*     */     
/*  93 */     Query queryAc01 = sess.createQuery("from Ac01 where aac001=:aac001");
/*  94 */     queryAc01.setLong("aac001", aac001.longValue());
/*  95 */     List<Ac01> ac01List = queryAc01.list();
/*  96 */     if (ac01List.size() > 0) {
/*  97 */       dto.setEac001(((Ac01)ac01List.get(0)).getEac001());
/*     */     }
/*  99 */     Query queryAc20 = sess.createQuery("from Ac20 a where a.aac001=:aac001 and a.aac031='1' and a.aae140='20'");
/* 100 */     queryAc20.setLong("aac001", aac001.longValue());
/* 101 */     List<Ac20> ac20List = queryAc20.list();
/* 102 */     if (ac20List.size() > 0) {
/* 103 */       throw new AppException("璇ヤ汉鍛樺凡缁忓弬鍔犱簡鑱屼繚");
/*     */     }
/* 105 */     List<Ac20> li_ac20 = sess.createQuery("from Ac20 where aac001=" + aac001 + " and aae140='25' and aac031='1'").list();
/* 106 */     if (li_ac20.size() > 1) {
/* 107 */       throw new AppException("璇ヤ汉鍛樺凡缁忓眳姘戝尰淇濇湁璇?);
/*     */     }
/* 109 */     if (li_ac20.size() == 1) {
/* 110 */       dto.setAaz289(((Ac20)li_ac20.get(0)).getAaz289());
/*     */     }
/* 112 */     return dto;
/*     */   }
/*     */   
/*     */   public HZYLBackDTO getACN2_2(Long aac001) throws AppException {
/* 116 */     HZYLBackDTO dto = new HZYLBackDTO();
/* 117 */     HBSession sess = HBUtil.getHBSession();
/* 118 */     Query queryAcn2 = sess.createQuery("from Acn2 where aac001=:aac001");
/* 119 */     queryAcn2.setLong("aac001", aac001.longValue());
/* 120 */     List<Acn2> acn2Lst = queryAcn2.list();
/* 121 */     if (acn2Lst.size() > 0) {
/* 122 */       CopyIgnoreProperty.copy(acn2Lst.get(0), dto);
/*     */     } else {
/* 124 */       dto.setAac001(Long.valueOf(-1L));
/*     */     } 
/*     */     
/* 127 */     Query queryAc01 = sess.createQuery("from Ac01 where aac001=:aac001");
/* 128 */     queryAc01.setLong("aac001", aac001.longValue());
/* 129 */     List<Ac01> ac01List = queryAc01.list();
/* 130 */     if (ac01List.size() > 0) {
/* 131 */       dto.setEac001(((Ac01)ac01List.get(0)).getEac001());
/*     */     }
/* 133 */     return dto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean opinionHZYL(Long aaz001) throws AppException {
/* 141 */     HBSession sess = HBUtil.getHBSession();
/* 142 */     Query queryAb01 = sess.createQuery("from Ab01 where aaz001=:aaz001");
/* 143 */     queryAb01.setLong("aaz001", aaz001.longValue());
/* 144 */     List<Ab01> ab01Lst = queryAb01.list();
/* 145 */     if ("9".equals(((Ab01)ab01Lst.get(0)).getEab014())) {
/* 146 */       return true;
/*     */     }
/* 148 */     return false;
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
/*     */   public Object save(HZYLSaveDTO dto) throws AppException {
/* 162 */     HBSession sess = HBUtil.getHBSession();
/* 163 */     String name = SysUtil.getCacheCurrentUser().getUser().getUsername();
/* 164 */     SysCal syscal = new SysCal();
/* 165 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/* 166 */     eventDto.setAaz002(dto.getAaz002());
/* 167 */     InsuranceRelationDTO relationdto = new InsuranceRelationDTO();
/* 168 */     Long aaz159Ab02 = Long.valueOf(0L);
/*     */     
/* 170 */     String aae140 = "25";
/* 171 */     String eac086 = "1";
/* 172 */     String ezd001 = "00";
/* 173 */     String aac050 = "01";
/*     */ 
/*     */     
/* 176 */     Long aaz289 = Long.valueOf(0L);
/* 177 */     Query queryAb02 = sess.createQuery("from Ab02 where aaz001=:aaz001");
/* 178 */     queryAb02.setLong("aaz001", dto.getAaz001().longValue());
/* 179 */     List<Ab02> ab02List = queryAb02.list();
/* 180 */     if (ab02List.size() > 0) {
/* 181 */       aaz289 = ((Ab02)ab02List.get(0)).getAaz289();
/*     */     } else {
/* 183 */       throw new AppException("璇ュ崟浣嶆病鏈夊搴旂殑寰佺即瑙勫垯");
/*     */     } 
/*     */     
/* 186 */     if ("01".equals(dto.getEac133().trim()) || "02".equals(dto.getEac133().trim()) || "03".equals(dto.getEac133().trim()) || 
/* 187 */       "02".equals(dto.getEac134().trim()) || "04".equals(dto.getEac133().trim()) || "05".equals(dto.getEac133().trim()) || 
/* 188 */       "06".equals(dto.getEac133().trim())) {
/* 189 */       aaz289 = Long.valueOf(2504L);
/*     */     }
/* 191 */     String aab033 = "3";
/* 192 */     Double aic020 = Double.valueOf(0.0D);
/* 193 */     int flag = 0;
/*     */     
/* 195 */     HBSession session = HBUtil.getHBSession();
/* 196 */     Query query = session.createQuery("from Ac02 where aac001=:aac001 and aae140=:aae140 and aac008='1' ");
/*     */     
/* 198 */     query.setLong("aac001", dto.getAac001().longValue());
/* 199 */     query.setString("aae140", aae140);
/* 200 */     List<Ac02> ac02List = query.list();
/* 201 */     if (ac02List != null && !ac02List.isEmpty()) {
/* 202 */       flag = 1;
/* 203 */       aaz159Ab02 = ((Ac02)ac02List.get(0)).getAaz159();
/*     */     } 
/* 205 */     if (flag == 0) {
/* 206 */       eventDto.setAaz309("AC21");
/* 207 */       Long aaz308 = null;
/*     */       try {
/* 209 */         aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/* 210 */       } catch (Exception e) {
/* 211 */         throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */       } 
/* 213 */       Long aaz159 = Long.valueOf(HBUtil.getSequence("SQ_AAZ159"));
/* 214 */       Ac21 ac21 = new Ac21();
/* 215 */       ac21.setAaz159(aaz159);
/* 216 */       ac21.setAaz308(aaz308);
/* 217 */       ac21.setAac001(dto.getAac001());
/* 218 */       ac21.setAae140(aae140);
/* 219 */       ac21.setAac050("01");
/* 220 */       ac21.setEac070("0");
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 225 */       if (dto.getAaa105().equals("2")) {
/* 226 */         String aac006 = (new IdCardManageBS()).getBirthdayFromIdCard(dto.getAae135().trim());
/* 227 */         ac21.setAae030(Long.valueOf(String.valueOf(aac006.substring(0, 4)) + aac006.substring(5, 7)));
/* 228 */         ac21.setAab050(Long.valueOf(String.valueOf(aac006.substring(0, 4)) + aac006.substring(5, 7)));
/* 229 */         ac21.setAac033(Long.valueOf(Long.valueOf(String.valueOf(aac006.substring(0, 4)) + aac006.substring(5, 7)).longValue() * 100L + 1L));
/* 230 */         ac21.setAae206(Long.valueOf(String.valueOf(aac006.substring(0, 4)) + aac006.substring(5, 7)));
/*     */       } else {
/* 232 */         ac21.setAae030(Long.valueOf(dto.getAae035().trim()));
/* 233 */         ac21.setAab050(Long.valueOf(dto.getAae035().trim()));
/* 234 */         ac21.setAac033(Long.valueOf(Long.valueOf(dto.getAae035()).longValue() * 100L + 1L));
/* 235 */         ac21.setAae206(Long.valueOf(dto.getAae035().toString().substring(0, 6)));
/*     */       } 
/*     */ 
/*     */       
/* 239 */       ac21.setAic001(Long.valueOf(0L));
/* 240 */       ac21.setEac086(eac086);
/* 241 */       ac21.setAae036(HBUtil.getSysdate());
/* 242 */       ac21.setAae011(name);
/* 243 */       ac21.setAae002(syscal.getOpym());
/* 244 */       if (Long.valueOf(dto.getAae035()).longValue() > DateUtil.sysDateToNum().longValue()) {
/* 245 */         throw new AppException("鍙樺姩鏃堕棿澶т簬缁忓姙鏃堕棿锛?);
/*     */       }
/* 247 */       sess.save(ac21);
/*     */ 
/*     */       
/* 250 */       eventDto.setAaz309("AC22");
/* 251 */       Long aaz308_ac22 = null;
/*     */       try {
/* 253 */         aaz308_ac22 = BusinessLogBS.initializeBusEvent(eventDto);
/* 254 */       } catch (Exception e) {
/* 255 */         throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */       } 
/* 257 */       Ac22 ac22 = new Ac22();
/* 258 */       ac22.setAaz308(aaz308_ac22);
/* 259 */       ac22.setAaz159(aaz159);
/* 260 */       ac22.setAaz001(dto.getAaz001());
/* 261 */       ac22.setAac001(dto.getAac001());
/* 262 */       ac22.setAae140(aae140);
/*     */ 
/*     */       
/* 265 */       if (dto.getAaa105().equals("2")) {
/* 266 */         String aac006 = (new IdCardManageBS()).getBirthdayFromIdCard(dto.getAae135().trim());
/* 267 */         ac22.setAae030(Long.valueOf(String.valueOf(aac006.substring(0, 4)) + aac006.substring(5, 7)));
/*     */       } else {
/* 269 */         ac22.setAae030(Long.valueOf(dto.getAae035().trim()));
/*     */       } 
/* 271 */       ac22.setAac050(aac050);
/* 272 */       ac22.setAaz289(aaz289);
/* 273 */       ac22.setAab033(aab033);
/* 274 */       ac22.setAic020(aic020);
/* 275 */       ac22.setAaz157(Long.valueOf(HBUtil.getSequence("SQ_AAZ157")));
/* 276 */       ac22.setAae036(HBUtil.getSysdate());
/* 277 */       ac22.setAae011(name);
/* 278 */       ac22.setAac013(null);
/* 279 */       ac22.setAae002(syscal.getOpym());
/* 280 */       ac22.setEaz132("1");
/* 281 */       ac22.setEzd001(ezd001);
/* 282 */       sess.save(ac22);
/*     */       
/* 284 */       saveAcn2(dto);
/* 285 */     } else if (flag == 1) {
/*     */ 
/*     */       
/* 288 */       eventDto.setAaz309("AC22");
/* 289 */       Long aaz308_ac22 = null;
/*     */       try {
/* 291 */         aaz308_ac22 = 
/* 292 */           BusinessLogBS.initializeBusEvent(eventDto);
/* 293 */       } catch (Exception e) {
/* 294 */         throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */       } 
/* 296 */       Ac22 ac22 = new Ac22();
/* 297 */       ac22.setAaz308(aaz308_ac22);
/* 298 */       ac22.setAaz159(aaz159Ab02);
/* 299 */       ac22.setAaz001(dto.getAaz001());
/* 300 */       ac22.setAac001(dto.getAac001());
/* 301 */       ac22.setAae140(aae140);
/*     */ 
/*     */       
/* 304 */       if (dto.getAaa105().equals("2")) {
/* 305 */         String aac006 = (new IdCardManageBS()).getBirthdayFromIdCard(dto.getAae135().trim());
/* 306 */         ac22.setAae030(Long.valueOf(String.valueOf(aac006.substring(0, 4)) + aac006.substring(5, 7)));
/*     */       } else {
/* 308 */         ac22.setAae030(Long.valueOf(dto.getAae035().trim()));
/*     */       } 
/* 310 */       ac22.setAac050(aac050);
/* 311 */       ac22.setAaz289(aaz289);
/* 312 */       ac22.setAab033(aab033);
/* 313 */       ac22.setAic020(aic020);
/* 314 */       ac22.setAaz157(Long.valueOf(HBUtil.getSequence("SQ_AAZ157")));
/* 315 */       ac22.setAae036(HBUtil.getSysdate());
/* 316 */       ac22.setAae011(name);
/* 317 */       ac22.setAac013(null);
/* 318 */       ac22.setAae002(syscal.getOpym());
/* 319 */       ac22.setEaz132("1");
/* 320 */       ac22.setEzd001(ezd001);
/* 321 */       sess.save(ac22);
/*     */       
/* 323 */       saveAcn2(dto);
/*     */     } 
/*     */     
/* 326 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<FindJBPeopleDTO> queryJBMaster(FindJBPeopleDTO qemDTO) throws AppException {
/* 337 */     String sql = new String();
/*     */ 
/*     */     
/* 340 */     Long aaz002_s = Long.valueOf(0L);
/* 341 */     HBSession sess = HBUtil.getHBSession();
/* 342 */     if (!qemDTO.getaae036_str().equals("")) {
/* 343 */       sql = String.valueOf(sql) + " and to_char(c.aae036,'yyyymmdd')>=" + 
/* 344 */         DateUtil.strDateToNum(qemDTO.getaae036_str()).toString();
/*     */     }
/* 346 */     if (!qemDTO.getaae036_end().equals("")) {
/* 347 */       sql = String.valueOf(sql) + " and to_char(c.aae036,'yyyymmdd')<=" + 
/* 348 */         DateUtil.strDateToNum(qemDTO.getaae036_end()).toString();
/*     */     }
/* 350 */     sql = "from Ac56 a,Operationaudit o,SbdsUserlog s,Ac22 c,Ac01 d where s.functionid='6fa274bfb85e7ce540b9b6eaa408526e' and eae024='0' and a.aaz308=c.aaz308  and c.aac001=d.aac001 and o.opseno=s.opseno and a.flag='0' and o.seno=a.aaz002 and o.seno=a.aaz002" + sql;
/*     */     
/* 352 */     List<?> queryList = sess.createQuery(sql).list();
/* 353 */     if (queryList.isEmpty()) {
/* 354 */       throw new AppException("鎵句笉鍒扮浉鍏宠褰?);
/*     */     }
/* 356 */     List<FindJBPeopleDTO> dtolst = new ArrayList<FindJBPeopleDTO>();
/*     */     
/* 358 */     for (int i = 0; i < queryList.size(); i++) {
/* 359 */       FindJBPeopleDTO emDTO = new FindJBPeopleDTO();
/* 360 */       CopyIgnoreProperty.copy(((Object[])queryList.get(i))[0], emDTO);
/* 361 */       CopyIgnoreProperty.copy(((Object[])queryList.get(i))[1], emDTO);
/* 362 */       CopyIgnoreProperty.copy(((Object[])queryList.get(i))[2], emDTO);
/* 363 */       CopyIgnoreProperty.copy(((Object[])queryList.get(i))[3], emDTO);
/* 364 */       CopyIgnoreProperty.copy(((Object[])queryList.get(i))[4], emDTO);
/* 365 */       dtolst.add(emDTO);
/*     */     } 
/* 367 */     return dtolst;
/*     */   }
/*     */ 
/*     */   
/*     */   public List<FindJBPeopleDTO> getJBdjcx(Long aac001) throws AppException {
/* 372 */     HBSession sess = HBUtil.getHBSession();
/* 373 */     String sql = new String();
/* 374 */     List<FindJBPeopleDTO> dtoLst = new ArrayList<FindJBPeopleDTO>();
/* 375 */     sql = "from Ac56 a,Operationaudit o,SbdsUserlog s,Ac22 c,Ac01 d where s.functionid='6fa274bfb85e7ce540b9b6eaa408526e' and eae024='0' and a.aaz308=c.aaz308  and c.aac001=d.aac001 and o.opseno=s.opseno and a.flag='0' and o.seno=a.aaz002 and o.seno=a.aaz002 and d.aac001= " + aac001;
/* 376 */     List<?> queryList = sess.createQuery(sql).list();
/* 377 */     if (queryList != null && !queryList.isEmpty()) {
/* 378 */       for (int i = 0; i < queryList.size(); i++) {
/* 379 */         FindJBPeopleDTO dto = new FindJBPeopleDTO();
/* 380 */         CopyIgnoreProperty.copy(queryList.get(i), dto);
/* 381 */         dtoLst.add(dto);
/*     */       } 
/*     */     }
/* 384 */     return dtoLst;
/*     */   }
/*     */   
/*     */   public void saveAcn2(HZYLSaveDTO dto) throws AppException {
/* 388 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/* 390 */     Query queryAcn2 = sess.createQuery("from Acn2 where aac001=:aac001");
/* 391 */     queryAcn2.setLong("aac001", dto.getAac001().longValue());
/* 392 */     List<Acn2> acn2List = queryAcn2.list();
/*     */     
/* 394 */     Acn2 acn2 = new Acn2();
/* 395 */     CopyIgnoreProperty.copy(dto, acn2);
/*     */     
/* 397 */     if (acn2List.size() > 0) {
/* 398 */       Acn3 acn3 = new Acn3();
/* 399 */       CopyIgnoreProperty.copy(acn2List.get(0), acn3);
/* 400 */       Long aaz308 = BusinessLogBS.initializeBusEvent(dto.getAaz002(), "ACN3");
/* 401 */       acn3.setAaz308(aaz308);
/*     */       
/* 403 */       sess.delete(acn2List.get(0));
/* 404 */       sess.save(acn3);
/*     */     } 
/* 406 */     sess.save(acn2);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit1(Long aaz308) throws AppException {
/* 412 */     HBSession sess = HBUtil.getHBSession();
/* 413 */     Query queryAc21 = sess.createQuery("from Ac21 where aaz308=:aaz308");
/* 414 */     queryAc21.setLong("aaz308", aaz308.longValue());
/* 415 */     List<Ac21> ac21Lst = queryAc21.list();
/* 416 */     if (ac21Lst.size() > 0) {
/* 417 */       Query queryAc02 = sess.createQuery("from Ac02 where aac001=:aac001 and aae140='25'");
/* 418 */       queryAc02.setLong("aac001", ((Ac21)ac21Lst.get(0)).getAac001().longValue());
/* 419 */       List<Ac02> ac02List = queryAc02.list();
/* 420 */       if (ac02List.size() > 0) {
/* 421 */         ((Ac02)ac02List.get(0)).setAac008("1");
/* 422 */         sess.update(ac02List.get(0));
/*     */       } else {
/* 424 */         Ac02 ac02 = new Ac02();
/* 425 */         CopyIgnoreProperty.copy(ac21Lst.get(0), ac02);
/* 426 */         ac02.setEaz132("1");
/* 427 */         ac02.setAac008("1");
/* 428 */         sess.save(ac02);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit2(Long aaz308) throws AppException {
/* 436 */     HBSession sess = HBUtil.getHBSession();
/* 437 */     Query queryAc22 = sess.createQuery("from Ac22 where aaz308=:aaz308");
/* 438 */     queryAc22.setLong("aaz308", aaz308.longValue());
/* 439 */     List<Ac22> ac22Lst = queryAc22.list();
/* 440 */     if (ac22Lst.size() > 0) {
/* 441 */       Ac20 ac20 = new Ac20();
/* 442 */       CopyIgnoreProperty.copy(ac22Lst.get(0), ac20);
/*     */ 
/*     */       
/* 445 */       Query queryAc20 = sess.createQuery("from Ac20 where aaz157=:aaz157");
/* 446 */       queryAc20.setLong("aaz157", ((Ac22)ac22Lst.get(0)).getAaz157().longValue());
/* 447 */       List<Ac20> ac20Lst = queryAc20.list();
/* 448 */       if (ac20Lst.size() > 0) {
/* 449 */         sess.delete(ac20Lst.get(0));
/*     */       } else {
/* 451 */         Query queryAc202 = sess.createQuery("from Ac20 where aac001=:aac001 and aae140='25' and aac031 != '1'");
/* 452 */         queryAc202.setLong("aac001", ((Ac22)ac22Lst.get(0)).getAac001().longValue());
/* 453 */         List<Ac20> ac20List2 = queryAc202.list();
/* 454 */         if (ac20List2.size() > 0) {
/* 455 */           Ea31 ea31 = new Ea31();
/* 456 */           CopyIgnoreProperty.copy(ac20List2.get(0), ea31);
/* 457 */           sess.delete(ac20List2.get(0));
/* 458 */           ea31.setEac123(Long.valueOf(HBUtil.getSequence("SQ_EAC123")));
/* 459 */           SysCal syscal = new SysCal();
/* 460 */           ea31.setAae031(Long.valueOf(syscal.getOpym().longValue()));
/* 461 */           sess.save(ea31);
/*     */         } 
/*     */       } 
/* 464 */       queryAc20 = sess.createQuery("from Acna where aac001=:aac001 and flag='1' and ald004='1'");
/* 465 */       queryAc20.setLong("aac001", ac20.getAac001().longValue());
/* 466 */       List<Acna> acna = queryAc20.list();
/* 467 */       if (acna.size() > 0) {
/* 468 */         ac20.setAaz289(Long.valueOf(2504L));
/*     */       }
/* 470 */       ac20.setAac031("1");
/* 471 */       sess.save(ac20);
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
/*     */   public void save1(HZYLSaveDTO dto) throws AppException {
/* 483 */     Long aaz308 = null;
/*     */     try {
/* 485 */       aaz308 = BusinessLogBS.initializeBusEvent(dto.getAaz002(), "ACN2");
/*     */     }
/* 487 */     catch (Exception e) {
/* 488 */       throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */     } 
/*     */     
/* 491 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/* 493 */     Query queryAcn2 = sess.createQuery("from Acn2 where aac001=:aac001");
/* 494 */     queryAcn2.setLong("aac001", dto.getAac001().longValue());
/* 495 */     List<Acn2> acn2List = queryAcn2.list();
/*     */     
/* 497 */     Acn3 acn3 = new Acn3();
/*     */     
/* 499 */     if (acn2List.size() > 0) {
/* 500 */       CopyIgnoreProperty.copy(acn2List.get(0), acn3);
/* 501 */       acn3.setAaz308(aaz308);
/* 502 */       sess.delete(acn2List.get(0));
/* 503 */       sess.save(acn3);
/*     */ 
/*     */ 
/*     */       
/* 507 */       Query queryAc01 = sess.createQuery("from Ac01 where aac001=:aac001");
/* 508 */       queryAc01.setLong("aac001", dto.getAac001().longValue());
/* 509 */       List<Ac01> ac01List = queryAc01.list();
/* 510 */       if (ac01List.size() > 0 && 
/* 511 */         !((Ac01)ac01List.get(0)).getAac003().equals(dto.getAac003().trim())) {
/* 512 */         SysCal syscal = new SysCal();
/* 513 */         Ac30 ac30 = new Ac30();
/* 514 */         ac30.setAaz308(aaz308);
/*     */         
/* 516 */         ac30.setAae035(syscal.getOpym());
/* 517 */         ac30.setAae013("灞呮皯鍖讳繚濮撳悕淇敼");
/* 518 */         ac30.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 519 */         ac30.setAae036(syscal.getSysdate());
/* 520 */         ac30.setAac001(dto.getAac001());
/* 521 */         sess.save(ac30);
/*     */         
/* 523 */         Ac31 ac31 = new Ac31();
/* 524 */         ac31.setAaz205(Long.valueOf(HBUtil.getSequence("SQ_EAZ058")));
/* 525 */         ac31.setAaz308(aaz308);
/* 526 */         ac31.setAae122("AAC003");
/* 527 */         ac31.setAae123(((Ac01)ac01List.get(0)).getAac003());
/* 528 */         ac31.setAae124(dto.getAac003().trim());
/* 529 */         ac31.setAae121("濮撳悕");
/* 530 */         sess.save(ac31);
/*     */       } 
/*     */     } else {
/*     */       
/* 534 */       throw new AppException("璇ヤ汉鍛樹笉鏄眳姘戝尰淇濅汉鍛?);
/*     */     } 
/* 536 */     Acn2 acn2 = new Acn2();
/* 537 */     CopyIgnoreProperty.copy(dto, acn2);
/*     */     
/* 539 */     sess.save(acn2);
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
/*     */   public void save2(PersonNotInsuredDTO dto, Long aaz002) throws AppException {
/* 551 */     for (int i = 0; i < dto.getPersonList().size(); i++) {
/* 552 */       Long aaz308 = null;
/*     */       try {
/* 554 */         aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "ACN2");
/* 555 */       } catch (Exception e) {
/* 556 */         throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */       } 
/* 558 */       HBSession sess = HBUtil.getHBSession();
/* 559 */       Query queryAcn2 = sess.createQuery("from Acn2 where aac001=:aac001");
/* 560 */       queryAcn2.setLong("aac001", ((PersonHZYLDTO)dto.getPersonList().get(i)).getAac001().longValue());
/* 561 */       List<Acn2> acn2List = queryAcn2.list();
/* 562 */       if (acn2List.size() > 0) {
/* 563 */         Acn2 acn2 = acn2List.get(0);
/* 564 */         acn2.setEac136(((PersonHZYLDTO)dto.getPersonList().get(i)).getEac136());
/* 565 */         sess.update(acn2);
/*     */       } 
/*     */       
/* 568 */       Query queryAc20 = sess.createQuery("from Ac20 where aac001=:aac001 and aae140='25'");
/* 569 */       queryAc20.setLong("aac001", ((PersonHZYLDTO)dto.getPersonList().get(i)).getAac001().longValue());
/* 570 */       List<Ac20> ac20List = queryAc20.list();
/* 571 */       if (ac20List.size() > 0) {
/* 572 */         Ac20 ac20 = ac20List.get(0);
/* 573 */         ac20.setAac031("3");
/* 574 */         sess.update(ac20);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public PersonHZYLDTO getAcn2ByAcc001(Long aac001) throws AppException {
/* 582 */     PersonHZYLDTO dto = new PersonHZYLDTO();
/* 583 */     HBSession sess = HBUtil.getHBSession();
/* 584 */     Query queryAcn2 = sess.createQuery("from Acn2 where aac001=:aac001");
/* 585 */     queryAcn2.setLong("aac001", aac001.longValue());
/* 586 */     List<Acn2> acn2List = queryAcn2.list();
/* 587 */     if (acn2List.size() > 0) {
/* 588 */       CopyIgnoreProperty.copy(acn2List.get(0), dto);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 594 */       Query queryAc43 = sess.createQuery("from Ac43 ac43 where ac43.aac001=:aac001 and ac43.aae140='25' and ac43.aae017='0' and ac43.eac002='0' and substr(ac43.aae003,0,4)>=to_char(sysdate,'yyyy')");
/* 595 */       queryAc43.setLong("aac001", aac001.longValue());
/* 596 */       List<Ac43> ac43List = queryAc43.list();
/* 597 */       if (ac43List.size() > 0) {
/* 598 */         throw new AppException("璇ヤ汉鍛樺凡缁忕即璐逛簡");
/*     */       }
/*     */       
/* 601 */       Query queryAc01 = sess.createQuery("from Ac01 where aac001=:aac001");
/* 602 */       queryAc01.setLong("aac001", ((Acn2)acn2List.get(0)).getAac001().longValue());
/* 603 */       List<Ac01> ac01List = queryAc01.list();
/* 604 */       if (ac01List.size() > 0) {
/* 605 */         CopyIgnoreProperty.copy(ac01List.get(0), dto);
/*     */       
/*     */       }
/*     */     }
/*     */     else {
/*     */       
/* 611 */       dto.setAac001(Long.valueOf(-1L));
/*     */     } 
/* 613 */     return dto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean opinionOrganization(Long aaz001) throws AppException {
/* 622 */     HBSession sess = HBUtil.getHBSession();
/* 623 */     Query queryAb01 = sess.createQuery("from Ab01 where aaz001=:aaz001");
/* 624 */     queryAb01.setLong("aaz001", aaz001.longValue());
/* 625 */     List<Ab01> ab01List = queryAb01.list();
/* 626 */     if (ab01List.size() > 0) {
/* 627 */       if ("9".equals(((Ab01)ab01List.get(0)).getEab014())) {
/* 628 */         return true;
/*     */       }
/* 630 */       return false;
/*     */     } 
/*     */     
/* 633 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean judgePeopleWait(Long aac001) throws AppException {
/* 638 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/* 640 */     Query queryAc202 = sess.createQuery("from Ac20 where aac001=:aac001 and aac031='1' and aae140='25'");
/* 641 */     queryAc202.setLong("aac001", aac001.longValue());
/* 642 */     List<Ac20> ac20List2 = queryAc202.list();
/* 643 */     if (ac20List2.size() > 0) {
/* 644 */       throw new AppException("璇ヤ汉鍛樺凡缁忓弬鍔犱簡灞呮皯鍖讳繚锛屼笉闇€瑕佸啀鍋氭柊鍙備繚浜?);
/*     */     }
/* 646 */     Query queryAc20 = sess.createQuery("from Ac20ac25 where aac001=:aac001 and aac031='1' and aae140 ='20' ");
/* 647 */     queryAc20.setLong("aac001", aac001.longValue());
/* 648 */     List<Ac20ac25> ac20List = queryAc20.list();
/* 649 */     if (ac20List.size() > 0) {
/* 650 */       Query queryKc51 = sess.createQuery("from Kc51 where  aae140 ='20' and aac001=:aac001 and aae100='1' and to_number(to_char(sysdate,'yyyymmdd')) > aae030 and (aae031 is null or to_number(to_char(sysdate,'yyyymmdd')) < aae031) ");
/* 651 */       queryKc51.setLong("aac001", aac001.longValue());
/* 652 */       List<Kc51> kc51List = queryKc51.list();
/* 653 */       if (kc51List.size() > 0) {
/* 654 */         throw new AppException("璇ヤ汉鍛樻槸鑱屼繚浜哄憳鑰屼笖宸茬粡鏈夊緟閬囦韩鍙椾簡");
/*     */       }
/* 656 */       return true;
/*     */     } 
/*     */     
/* 659 */     throw new AppException("璇ヤ汉鍛樹笉鏄亴淇濅汉鍛橈紝濡傝鍋氭柊鍙備繚璇峰埌鏂板弬淇濇ā鍧楀姙鐞?);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void saveAcp3(HZYLSaveDTO dto) throws AppException {
/* 670 */     HBSession sess = HBUtil.getHBSession();
/* 671 */     Acp3 acp3 = new Acp3();
/* 672 */     Long aaz308 = null;
/*     */     try {
/* 674 */       aaz308 = BusinessLogBS.initializeBusEvent(dto.getAaz002(), "ACP3");
/* 675 */     } catch (Exception exception) {}
/*     */ 
/*     */     
/* 678 */     CopyIgnoreProperty.copy(dto, acp3);
/* 679 */     acp3.setAaz308(aaz308);
/* 680 */     acp3.setEac177("2015");
/* 681 */     acp3.setAae036(HBUtil.getSysdate());
/* 682 */     sess.save(acp3);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\cooperativemedicalcare\bs\HZYLnewpeopleBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
