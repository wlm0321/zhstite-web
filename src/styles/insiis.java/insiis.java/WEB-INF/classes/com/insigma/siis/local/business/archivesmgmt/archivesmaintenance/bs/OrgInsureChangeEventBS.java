/*     */ package WEB.com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.InsureDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.OrgArchiveregEventBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ab02;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ab31;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac05;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac25;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.InsureAlterDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.OrgInsureInfoDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.entity.Ab32;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.entity.Ab34;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.entity.Ac24;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insurereg.Ac20DTO;
/*     */ import com.insigma.siis.local.util.CopyEventBeanExtends;
/*     */ import com.insigma.siis.local.util.CopyEventBeanInterfaceTwo;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.sql.CallableStatement;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Date;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Vector;
/*     */ import net.sf.json.JSONArray;
/*     */ import net.sf.json.JSONObject;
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
/*     */ public class OrgInsureChangeEventBS
/*     */   extends BSSupport
/*     */ {
/*     */   public void save(OrgInsureInfoDTO dto) throws AppException {
/*  55 */     OrgArchiveregEventBS bs = new OrgArchiveregEventBS();
/*  56 */     HBSession sess = HBUtil.getHBSession();
/*  57 */     List<InsureDTO> dtolst = new ArrayList<InsureDTO>();
/*  58 */     String aab050 = "9999";
/*  59 */     JSONArray jList = JSONArray.fromObject(dto.getAb02Data());
/*  60 */     for (int m = 0; m < jList.size(); m++) {
/*  61 */       JSONObject jObj = jList.getJSONObject(m);
/*  62 */       boolean checked = jObj.getBoolean("check");
/*  63 */       if (checked) {
/*  64 */         String aae140 = jObj.getString("aae140");
/*  65 */         Long aaz289 = Long.valueOf(jObj.getLong("aaz289"));
/*  66 */         if ("30".equals(aae140) && aaz289.longValue() != 3004L) {
/*  67 */           aab050 = jObj.getString("aab050");
/*     */         }
/*     */       } 
/*     */     } 
/*  71 */     dtolst = bs.getInsureInfo(jList, dto.getAaz002(), "AB31", dto.getEab014(), dto.getAab019());
/*  72 */     Long aae002 = (new SysCal()).getOpym();
/*  73 */     String aae002_1 = aae002.toString().substring(0, 4);
/*  74 */     List<InsureDTO> list_del = new ArrayList<InsureDTO>();
/*  75 */     JSONArray jList_del = JSONArray.fromObject(dto.getAb02_Data());
/*  76 */     list_del = getTerminateInsure(jList_del, dto.getAaz002());
/*     */     
/*  78 */     if (dtolst.size() <= 0 && list_del.size() <= 0)
/*  79 */       throw new AppException("鍗曚綅闄╃鍏崇郴鏈綔鏇存敼"); 
/*  80 */     Query query = sess.createQuery(
/*  81 */         "from Ab02 a where a.aaz001='" + dto.getAaz001() + 
/*  82 */         "'");
/*  83 */     List<Ab02> ab02List = query.list();
/*     */     
/*  85 */     for (int i = 0; i < dtolst.size(); i++) {
/*     */       
/*  87 */       if (((InsureDTO)dtolst.get(i)).getAaz001().longValue() == 0L) {
/*     */ 
/*     */ 
/*     */ 
/*     */         
/*  92 */         ((InsureDTO)dtolst.get(i)).setAaz001(dto.getAaz001());
/*  93 */         bs.checkInsure(dtolst.get(i));
/*  94 */         Ab31 ab31 = new Ab31();
/*  95 */         CopyEventBeanExtends.copy(dtolst.get(i), ab31);
/*  96 */         ab31.setAab050(((InsureDTO)dtolst.get(i)).getAae035());
/*  97 */         sess.save(ab31);
/*     */       
/*     */       }
/* 100 */       else if (((InsureDTO)dtolst.get(i)).getAab051().equalsIgnoreCase("3")) {
/* 101 */         list_del.add(dtolst.get(i));
/*     */       } 
/*     */     } 
/*     */     
/* 105 */     if (list_del.size() > 0)
/*     */     {
/*     */       
/* 108 */       if (ab02List.size() > 0) {
/* 109 */         saveChangedInsure(list_del, ab02List, dto.getAaz002());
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
/*     */   public List<InsureDTO> getTerminateInsure(JSONArray jList, Long aaz002) throws AppException {
/* 121 */     List<InsureDTO> list_dto = new ArrayList<InsureDTO>();
/* 122 */     for (int i = 0; i < jList.size(); i++) {
/* 123 */       JSONObject jObj = jList.getJSONObject(i);
/* 124 */       InsureDTO dto = new InsureDTO();
/* 125 */       dto.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/*     */ 
/*     */ 
/*     */       
/* 129 */       dto.setAae036(DateUtil.getSqlDate(HBUtil.getSysdate()));
/* 130 */       dto.setAaz040(Long.valueOf(jObj.getLong("aaz040_")));
/* 131 */       dto.setAaa027(jObj.getString("aaa027_"));
/* 132 */       dto.setEaz132(jObj.getString("eaz132_"));
/* 133 */       dto.setAaz001(Long.valueOf(jObj.getLong("aaz001_")));
/* 134 */       dto.setAae140(jObj.getString("aae140_"));
/* 135 */       dto.setAab033(jObj.getString("aab033_"));
/* 136 */       String date = jObj.getString("aab050_");
/* 137 */       dto.setAab050(Long.valueOf(Long.parseLong(date.replace("-", "").trim())));
/* 138 */       String date1 = jObj.getString("aae030_");
/* 139 */       dto.setAae030(Long.valueOf(Long.parseLong(date1.replace("-", "").trim())));
/* 140 */       dto.setAaz289(Long.valueOf(jObj.getLong("aaz289_")));
/* 141 */       dto.setEzd001(jObj.getString("ezd001_"));
/* 142 */       dto.setEaa018(jObj.getString("eaa018_"));
/* 143 */       dto.setEac086(jObj.getString("eac086_"));
/* 144 */       dto.setAab051("3");
/* 145 */       String date2 = jObj.getString("aae035_");
/* 146 */       dto.setAae035(Long.valueOf(Long.parseLong(date2.replace("-", "").trim())));
/* 147 */       dto.setAae030(dto.getAae035());
/* 148 */       dto.setAae160(jObj.getString("aae160_"));
/* 149 */       list_dto.add(dto);
/*     */     } 
/* 151 */     return list_dto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void saveChangedInsure(List<InsureDTO> list_new, List<Ab02> list_ab02, Long aaz002) throws AppException {
/* 162 */     OrgArchiveregEventBS bs = new OrgArchiveregEventBS();
/*     */     
/* 164 */     for (int i = 0; i < list_new.size(); i++) {
/*     */       
/* 166 */       for (int j = 0; j < list_ab02.size(); j++) {
/*     */         
/* 168 */         if (((InsureDTO)list_new.get(i)).getAaz040().toString().equalsIgnoreCase(((Ab02)list_ab02.get(j)).getAaz040().toString())) {
/*     */           
/*     */           try {
/* 171 */             ((InsureDTO)list_new.get(i)).setAaz308(bs.getAaz308(aaz002, "AB32"));
/* 172 */           } catch (Exception e) {
/* 173 */             throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */           } 
/* 175 */           save_ab34(list_ab02.get(j), list_new.get(i));
/* 176 */           save_ab32(list_new.get(i));
/*     */           break;
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void save_ab32(InsureDTO dto) throws AppException {
/* 186 */     HBSession sess = HBUtil.getHBSession();
/* 187 */     Ab32 ab32 = new Ab32();
/* 188 */     ab32.setAab100("7");
/* 189 */     ab32.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 190 */     ab32.setAae036(HBUtil.getSysdate());
/* 191 */     CopyEventBeanExtends.copy(dto, ab32);
/* 192 */     sess.save(ab32);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void save_ab34(Ab02 ab02, InsureDTO dto) throws AppException {
/* 198 */     HBSession sess = HBUtil.getHBSession();
/* 199 */     List<Ab34> ab34Lst = CopyEventBeanExtends.sidelongToLongitudinals(true, ab02, dto, Ab34.class, (CopyEventBeanInterfaceTwo)new Object(this));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 210 */     for (int i = 0; i < ab34Lst.size(); i++) {
/* 211 */       ((Ab34)ab34Lst.get(i)).setAaz308(dto.getAaz308());
/* 212 */       ((Ab34)ab34Lst.get(i)).setAaz045(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ045"))));
/* 213 */       sess.save(ab34Lst.get(i));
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
/*     */   public void saveChangePersonInsure(List<InsureDTO> list_change, Long aaz002, String eaz132, String aac031, String aac031_s) throws AppException {
/* 227 */     HBSession sess = HBUtil.getHBSession();
/* 228 */     CommonQueryBS query = new CommonQueryBS();
/* 229 */     query.setConnection(sess.connection());
/* 230 */     Long aaz001 = ((InsureDTO)list_change.get(0)).getAaz001();
/* 231 */     Long aae035 = ((InsureDTO)list_change.get(0)).getAae035();
/* 232 */     String s = "where aaz289 in(";
/* 233 */     for (int i = 0; i < list_change.size(); i++) {
/*     */       
/* 235 */       InsureDTO insdto = list_change.get(i);
/* 236 */       s = String.valueOf(s) + insdto.getAaz289();
/* 237 */       if (i == list_change.size() - 1) {
/* 238 */         s = String.valueOf(s) + ")";
/*     */       } else {
/* 240 */         s = String.valueOf(s) + ",";
/*     */       } 
/* 242 */     }  s = String.valueOf(s) + " and aaz001=" + aaz001 + " and aac031 in (" + aac031_s + ") and aae140<>'21'";
/* 243 */     String sql = "With aa As (select * from ac20 " + s + " Union All select * from ac25 " + s + ")";
/* 244 */     sql = String.valueOf(sql) + " Select * From aa Union All Select b.* From (select * from ac20 where aac001>0 and aae140 = '21' and aaz001 =" + 
/*     */       
/* 246 */       aaz001 + " and aac031 in (" + aac031_s + ")" + 
/* 247 */       " Union All " + 
/* 248 */       " select * from ac25 where aac001>0 and aae140 = '21' and aaz001 =" + aaz001 + " and aac031 in (" + aac031_s + "))" + 
/* 249 */       " b Where Exists (Select * From aa Where aaz001=b.aaz001 and aac001 = b.aac001 and aae140='20')";
/* 250 */     query.setQuerySQL(sql);
/* 251 */     Vector<?> vector = query.query();
/* 252 */     Iterator<?> iterator = vector.iterator();
/* 253 */     List<Ac20> list_old = null;
/* 254 */     if (iterator.hasNext()) {
/* 255 */       list_old = new ArrayList<Ac20>();
/* 256 */       while (iterator.hasNext()) {
/* 257 */         HashMap tmp = (HashMap)iterator.next();
/* 258 */         Ac20 ac20_old = new Ac20();
/* 259 */         CopyEventBeanExtends.copyHashMap(tmp, ac20_old);
/* 260 */         list_old.add(ac20_old);
/*     */       } 
/*     */     } 
/* 263 */     if (list_old != null && list_old.size() > 0) {
/* 264 */       savePersonInsureChanged(list_old, aaz002, eaz132, aac031, aae035);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void savePersonInsureChanged(List<Ac20> list_old, Long aaz002, String eaz132, String aac031, Long aae035) throws AppException {
/* 273 */     HBSession sess = HBUtil.getHBSession();
/* 274 */     OrgArchiveregEventBS bs = new OrgArchiveregEventBS();
/* 275 */     for (int k = 0; k < list_old.size(); k++) {
/*     */       
/* 277 */       Ac20 ac20_old = list_old.get(k);
/* 278 */       Ac20DTO ac20_new = new Ac20DTO();
/* 279 */       CopyEventBeanExtends.copy(ac20_old, ac20_new);
/*     */       try {
/* 281 */         ac20_new.setAaz308(bs.getAaz308(aaz002, "AC05"));
/* 282 */       } catch (Exception e) {
/* 283 */         throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */       } 
/* 285 */       ac20_new.setEaz132(eaz132);
/* 286 */       ac20_new.setAac031(aac031);
/* 287 */       ac20_new.setAae030(aae035);
/*     */       
/* 289 */       Ac05 ac05 = new Ac05();
/* 290 */       ac05.setAaz308(ac20_new.getAaz308());
/* 291 */       ac05.setAae035(ac20_new.getAae030());
/* 292 */       ac05.setAae160("鍗曚綅闄╃鍙樻洿");
/* 293 */       if ("3".equalsIgnoreCase(ac20_new.getAac031())) {
/* 294 */         ac05.setAac050("7");
/*     */       } else {
/* 296 */         ac05.setAac050("10");
/* 297 */       }  ac05.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 298 */       ac05.setAae036(HBUtil.getSysdate());
/* 299 */       CopyEventBeanExtends.copy(ac20_new, ac05);
/* 300 */       sess.save(ac05);
/*     */       
/* 302 */       List<Ac24> ac24Lst = CopyEventBeanExtends.sidelongToLongitudinals(true, ac20_old, ac20_new, Ac24.class, (CopyEventBeanInterfaceTwo)new Object(this));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 312 */       for (int i = 0; i < ac24Lst.size(); i++) {
/* 313 */         ((Ac24)ac24Lst.get(i)).setAaz308(ac20_new.getAaz308());
/* 314 */         ((Ac24)ac24Lst.get(i)).setAaz162(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ162"))));
/* 315 */         sess.save(ac24Lst.get(i));
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public InsureAlterDTO terminateInsure(Long aaz308) throws AppException {
/* 325 */     HBSession sess = HBUtil.getHBSession();
/* 326 */     Ab32 ab32 = new Ab32();
/* 327 */     Query query_ab32 = sess.createQuery("from Ab32 a where a.aaz308=:aaz308");
/* 328 */     query_ab32.setLong("aaz308", aaz308.longValue());
/* 329 */     if (query_ab32.list().size() <= 0)
/* 330 */       throw new AppException("鑾峰彇鍗曚綅闄╃鏇存柊淇℃伅鍑洪敊"); 
/* 331 */     ab32 = query_ab32.list().get(0);
/* 332 */     Ab02 ab02 = (Ab02)sess.get(Ab02.class, ab32.getAaz040());
/* 333 */     InsureAlterDTO dto = new InsureAlterDTO();
/* 334 */     CopyEventBeanExtends.copy(ab02, dto);
/* 335 */     Query query_ab34 = sess.createQuery("from Ab34 a where a.aaz308=:aaz308");
/* 336 */     query_ab34.setLong("aaz308", aaz308.longValue());
/* 337 */     List<Ab34> list_ab34 = query_ab34.list();
/* 338 */     dto = (InsureAlterDTO)CopyEventBeanExtends.longitudinalsToSidelongTo(list_ab34, dto, "aae122", "aae124");
/* 339 */     String aae035 = ab32.getAae035().toString();
/* 340 */     aae035.replace("[-]", "");
/* 341 */     aae035 = aae035.substring(0, 6);
/* 342 */     dto.setAae035(Long.valueOf(aae035));
/* 343 */     dto.setAae030(Long.valueOf(aae035));
/* 344 */     return dto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Ac20DTO changeStaffInsured(Long aaz308) throws AppException {
/* 353 */     HBSession sess = HBUtil.getHBSession();
/* 354 */     Ac05 ac05 = new Ac05();
/* 355 */     Query query_ac05 = sess.createQuery("from Ac05 a where a.aaz308=:aaz308");
/* 356 */     query_ac05.setLong("aaz308", aaz308.longValue());
/* 357 */     if (query_ac05.list().size() <= 0)
/* 358 */       throw new AppException("鑾峰彇浜哄憳闄╃鏇存柊淇℃伅鍑洪敊"); 
/* 359 */     ac05 = query_ac05.list().get(0);
/* 360 */     Ac20 ac20 = (Ac20)sess.get(Ac20.class, ac05.getAaz157());
/* 361 */     Ac20DTO dto = new Ac20DTO();
/* 362 */     if (ac20 != null) {
/* 363 */       CopyEventBeanExtends.copy(ac20, dto);
/*     */     } else {
/*     */       
/* 366 */       Ac25 ac25 = (Ac25)sess.get(Ac25.class, ac05.getAaz157());
/* 367 */       CopyEventBeanExtends.copy(ac25, dto);
/*     */     } 
/* 369 */     Query query_ac24 = sess.createQuery("from Ac24 a where a.aaz308=:aaz308");
/* 370 */     query_ac24.setLong("aaz308", aaz308.longValue());
/* 371 */     List<Ac24> list_ac24 = query_ac24.list();
/* 372 */     dto = (Ac20DTO)CopyEventBeanExtends.longitudinalsToSidelongTo(list_ac24, dto, "aae122", "aae124");
/* 373 */     String aae031 = ac05.getAae035().toString();
/* 374 */     aae031.replace("[-]", "");
/* 375 */     aae031 = aae031.substring(0, 6);
/* 376 */     dto.setAae031(Long.valueOf(aae031));
/* 377 */     return dto;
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
/*     */   public void clearmedaccount(List<Ac20DTO> list_ac20) throws AppException {
/* 446 */     List<Ac20DTO> list = savetotemporarytable(list_ac20);
/* 447 */     if (list != null) {
/*     */       
/* 449 */       HBSession sess = HBUtil.getHBSession();
/*     */ 
/*     */       
/* 452 */       String aae011 = SysUtil.getCacheCurrentUser().getUser().getUsername();
/* 453 */       Date aae036 = HBUtil.getSysdate();
/* 454 */       Long aae035 = Long.valueOf(DateUtil.sysDateToNum().toString().substring(0, 6));
/* 455 */       for (int i = 0; i < list.size(); i++) {
/*     */         
/* 457 */         Ac20DTO dto = list.get(i);
/*     */         
/*     */         try {
/* 460 */           CallableStatement proc = sess.connection().prepareCall(
/* 461 */               "{call SBP_ACCOUNT.p_Clearmedaccount(?,?,?,?,?,?)}");
/* 462 */           proc.setLong(1, dto.getAac001().longValue());
/* 463 */           proc.setLong(2, aae035.longValue());
/* 464 */           proc.setString(3, aae011);
/* 465 */           proc.setDate(4, DateUtil.getSqlDate(aae036));
/*     */           
/* 467 */           proc.registerOutParameter(5, 4);
/* 468 */           proc.registerOutParameter(6, 12);
/* 469 */           proc.execute();
/* 470 */           int return_ret = proc.getInt(5);
/* 471 */           String return_msg = proc.getString(6);
/* 472 */           proc.close();
/* 473 */           if (return_ret == -1) {
/* 474 */             throw new AppException(return_msg);
/*     */           }
/* 476 */         } catch (Exception e) {
/* 477 */           throw new AppException("璋冪敤鍖讳繚璐︽埛娓呴€€杩囩▼寮傚父", e);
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
/*     */   public void fillmedaccount(List<Ac20DTO> list_ac20) throws AppException {
/* 489 */     List<Ac20DTO> list = savetotemporarytable(list_ac20);
/* 490 */     if (list != null) {
/*     */       
/* 492 */       HBSession sess = HBUtil.getHBSession();
/*     */ 
/*     */       
/* 495 */       String aae011 = SysUtil.getCacheCurrentUser().getUser().getUsername();
/* 496 */       Date aae036 = HBUtil.getSysdate();
/* 497 */       Long aae035 = Long.valueOf(DateUtil.sysDateToNum().toString().substring(0, 6));
/* 498 */       Long aae002 = aae035;
/* 499 */       for (int i = 0; i < list.size(); i++) {
/*     */         
/* 501 */         Ac20DTO dto = list.get(i);
/*     */         
/*     */         try {
/* 504 */           CallableStatement proc = sess.connection().prepareCall(
/* 505 */               "{call SBP_ACCOUNT.p_Fillmedaccount(?,?,?,?,?,?,?)}");
/* 506 */           proc.setLong(1, dto.getAac001().longValue());
/* 507 */           proc.setLong(2, aae035.longValue());
/* 508 */           proc.setLong(3, aae002.longValue());
/* 509 */           proc.setString(4, aae011);
/* 510 */           proc.setDate(5, DateUtil.getSqlDate(aae036));
/*     */           
/* 512 */           proc.registerOutParameter(6, 4);
/* 513 */           proc.registerOutParameter(7, 12);
/* 514 */           proc.execute();
/* 515 */           int return_ret = proc.getInt(6);
/* 516 */           String return_msg = proc.getString(7);
/* 517 */           proc.close();
/* 518 */           if (return_ret == -1) {
/* 519 */             throw new AppException(return_msg);
/*     */           }
/* 521 */         } catch (Exception e) {
/* 522 */           throw new AppException("璋冪敤鍖讳繚璐︽埛琛ュ垝杩囩▼寮傚父", e);
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public List<Ac20DTO> savetotemporarytable(List<Ac20DTO> list_ac20) throws AppException {
/* 531 */     List<Ac20DTO> list = null;
/* 532 */     if (list_ac20.size() > 0) {
/*     */       
/* 534 */       list = new ArrayList<Ac20DTO>();
/* 535 */       list.add(list_ac20.get(0));
/* 536 */       for (int i = 1; i < list_ac20.size(); i++) {
/*     */         
/* 538 */         Ac20DTO dto = list_ac20.get(i);
/* 539 */         for (int j = 0; j < list.size(); j++) {
/*     */           
/* 541 */           Ac20DTO ac20dto = list.get(j);
/* 542 */           if (ac20dto.getAac001().toString().equalsIgnoreCase(dto.getAac001().toString())) {
/* 543 */             j = list.size();
/*     */           }
/* 545 */           else if (j == list.size() - 1) {
/* 546 */             list.add(dto);
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/* 552 */     return list;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\archivesmgmt\archivesmaintenance\bs\OrgInsureChangeEventBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
