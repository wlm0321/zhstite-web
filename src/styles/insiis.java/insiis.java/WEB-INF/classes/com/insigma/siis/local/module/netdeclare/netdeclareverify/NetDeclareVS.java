/*     */ package WEB.com.insigma.siis.local.module.netdeclare.netdeclareverify;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.comm.CodeManager;
/*     */ import com.insigma.odin.framework.comm.query.PageQueryData;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBTransaction;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ArchiveregDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.OrgInfoPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonInsureCheckBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonnelInsuranceBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.FindOrgInfoRtnDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.PersonInfoDTO;
/*     */ import com.insigma.siis.local.business.common.entity.Aa10;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.business.common.search.SearchDTO;
/*     */ import com.insigma.siis.local.business.netdeclare.bs.NetDeclareBS;
/*     */ import com.insigma.siis.local.business.netdeclare.bs.NetDeclareDTO;
/*     */ import com.insigma.siis.local.module.netdeclare.netdeclareverify.InsureAlterVS;
/*     */ import com.insigma.siis.local.module.netdeclare.netdeclareverify.InsureRegVS;
/*     */ import com.insigma.siis.local.module.netdeclare.netdeclareverify.TerminateRegVS;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.sql.CallableStatement;
/*     */ import java.util.Date;
/*     */ import java.util.List;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class NetDeclareVS
/*     */   extends VSSupport
/*     */ {
/*     */   public PageQueryData getPersonAlterInfo(int start, int limit, String cae002, String cae003, String cae005) throws AppException {
/*  57 */     NetDeclareBS bs = new NetDeclareBS();
/*  58 */     SearchDTO searchDTO = new SearchDTO();
/*  59 */     searchDTO.setStart(start);
/*  60 */     searchDTO.setLimit(limit);
/*  61 */     return bs.getPersonAlterInfo(searchDTO, cae002, cae003, cae005);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setNetDeclareState(Long cae001, String cae006, String cae009) throws AppException {
/*  72 */     NetDeclareBS bs = new NetDeclareBS();
/*  73 */     bs.setNetDeclareState(cae001, cae006, cae009);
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
/*     */   public void save(int count, String cae002, String cae003, String cae005) throws AppException {
/*  97 */     if ("43".equalsIgnoreCase(cae002) || "49".equalsIgnoreCase(cae002) || 
/*  98 */       "44".equalsIgnoreCase(cae002)) {
/*     */       try {
/* 100 */         HBSession sess = HBUtil.getHBSession();
/* 101 */         CallableStatement proc = sess.connection().prepareCall("{ call Netp_Netdeclareverify.Injurynetdeclareverify(?,?) }");
/* 102 */         proc.registerOutParameter(1, 4);
/* 103 */         proc.registerOutParameter(2, 12);
/* 104 */         proc.execute();
/* 105 */         if (proc.getInt(1) < 0) {
/* 106 */           throw new AppException("缃戜笂鐢虫姤:" + proc.getString(2));
/*     */         }
/* 108 */         if (proc != null) {
/* 109 */           proc.close();
/*     */         }
/* 111 */       } catch (Exception e) {
/* 112 */         if (e instanceof AppException) {
/* 113 */           throw (AppException)e;
/*     */         }
/* 115 */         throw new AppException("缃戜笂鐢虫姤!", e);
/*     */       } 
/*     */     }
/* 118 */     if ("45".equalsIgnoreCase(cae002)) {
/*     */       try {
/* 120 */         HBSession sess = HBUtil.getHBSession();
/* 121 */         CallableStatement proc = sess.connection().prepareCall("{ call Netp_Netdeclareverify.Injuryterminatenetdeclare(?,?) }");
/* 122 */         proc.registerOutParameter(1, 4);
/* 123 */         proc.registerOutParameter(2, 12);
/* 124 */         proc.execute();
/* 125 */         if (proc.getInt(1) < 0) {
/* 126 */           throw new AppException("缃戜笂鐢虫姤:" + proc.getString(2));
/*     */         }
/* 128 */         if (proc != null) {
/* 129 */           proc.close();
/*     */         }
/* 131 */       } catch (Exception e) {
/* 132 */         if (e instanceof AppException) {
/* 133 */           throw (AppException)e;
/*     */         }
/* 135 */         throw new AppException("缃戜笂鐢虫姤!", e);
/*     */       } 
/*     */     }
/* 138 */     if ("46".equalsIgnoreCase(cae002)) {
/*     */       try {
/* 140 */         HBSession sess = HBUtil.getHBSession();
/* 141 */         CallableStatement proc = sess.connection().prepareCall("{ call Netp_Netdeclareverify.paybasedeclare(?,?) }");
/* 142 */         proc.registerOutParameter(1, 4);
/* 143 */         proc.registerOutParameter(2, 12);
/* 144 */         proc.execute();
/* 145 */         if (proc.getInt(1) < 0) {
/* 146 */           throw new AppException("缃戜笂鐢虫姤:" + proc.getString(2));
/*     */         }
/* 148 */         if (proc != null) {
/* 149 */           proc.close();
/*     */         }
/* 151 */       } catch (Exception e) {
/* 152 */         if (e instanceof AppException) {
/* 153 */           throw (AppException)e;
/*     */         }
/* 155 */         throw new AppException("缃戜笂鐢虫姤!", e);
/*     */       } 
/*     */     }
/* 158 */     if ("".equalsIgnoreCase(cae002)) {
/*     */       try {
/* 160 */         HBSession sess = HBUtil.getHBSession();
/* 161 */         CallableStatement proc = sess.connection().prepareCall("{ call Netp_Netdeclareverify.Netdeclareverify }");
/* 162 */         proc.execute();
/* 163 */         if (proc != null) {
/* 164 */           proc.close();
/*     */         }
/* 166 */       } catch (Exception e) {
/* 167 */         if (e instanceof AppException) {
/* 168 */           throw (AppException)e;
/*     */         }
/* 170 */         throw new AppException("缃戜笂鐢虫姤!", e);
/*     */       } 
/*     */     }
/* 173 */     NetDeclareBS bs = new NetDeclareBS();
/* 174 */     OrgInfoPublicBS orgInfoPublicBS = new OrgInfoPublicBS();
/* 175 */     PersonInsureCheckBS checkBs = new PersonInsureCheckBS();
/* 176 */     PersonnelInsuranceBS insuereBs = new PersonnelInsuranceBS();
/* 177 */     PersonPublicBS personBs = new PersonPublicBS();
/* 178 */     List<NetDeclareDTO> lst = bs.getPersonAlterInfo(count, cae002, cae003, cae005);
/* 179 */     for (int i = 0; i < lst.size(); i++) {
/* 180 */       HBSession sess = HBUtil.getHBSession();
/* 181 */       HBTransaction trans = sess.beginTransaction();
/* 182 */       NetDeclareDTO dto = lst.get(i);
/* 183 */       Long cae001 = dto.getCae001();
/* 184 */       Date cae005_query = dto.getCae005();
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
/*     */       try {
/* 198 */         if (dto.getCae002().equalsIgnoreCase("41")) {
/* 199 */           NetDeclareDTO netDeclareDto = bs.getNetDeclareInfoByCae001(cae001, "41");
/* 200 */           NetDeclareDTO.Net_Ab04 ab04 = netDeclareDto.getAb04();
/* 201 */           FindOrgInfoRtnDTO findOrgInfoRtnDTO = new FindOrgInfoRtnDTO();
/*     */ 
/*     */ 
/*     */           
/* 205 */           findOrgInfoRtnDTO.setAaz001(ab04.getAab001());
/* 206 */           findOrgInfoRtnDTO.setAae006(ab04.getAae006());
/* 207 */           findOrgInfoRtnDTO.setAae159(ab04.getAae285());
/* 208 */           findOrgInfoRtnDTO.setAab019(ab04.getAab019().trim());
/* 209 */           findOrgInfoRtnDTO.setAab022(ab04.getAab031().trim());
/* 210 */           findOrgInfoRtnDTO.setAab021(ab04.getAab032().trim());
/* 211 */           findOrgInfoRtnDTO.setAae045(ab04.getAae045());
/* 212 */           findOrgInfoRtnDTO.setAae004(ab04.getAae004());
/*     */           
/* 214 */           findOrgInfoRtnDTO.setAae007(ab04.getAac047());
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
/* 226 */           bs.setNetDeclareState(cae001, "41", "瀹℃牳鎴愬姛");
/*     */         } 
/* 228 */         if (dto.getCae002().equalsIgnoreCase("42")) {
/* 229 */           NetDeclareDTO netDeclareDto = bs.getNetDeclareInfoByCae001(cae001, "42");
/* 230 */           PersonInfoDTO personInfoDto = new PersonInfoDTO();
/* 231 */           CopyIgnoreProperty.copy(netDeclareDto.getAc20(), personInfoDto);
/* 232 */           bs.updatePersonBaseInfo(personInfoDto);
/* 233 */           bs.setNetDeclareState(cae001, "41", "瀹℃牳鎴愬姛");
/*     */         } 
/* 235 */         if (dto.getCae002().equalsIgnoreCase("43") || dto.getCae002().equalsIgnoreCase("49")) {
/* 236 */           NetDeclareDTO netDeclareDto = bs.getNetDeclareInfoByCae001(cae001, "49");
/* 237 */           ArchiveregDTO archiveregDto = new ArchiveregDTO();
/* 238 */           JSONArray ab02Data = JSONArray.fromObject(netDeclareDto.getAc22Lst());
/* 239 */           archiveregDto.setAb02Data(ab02Data.toString());
/* 240 */           archiveregDto.setAac019("0");
/* 241 */           archiveregDto.setEac076("00");
/* 242 */           archiveregDto.setEac065("0");
/* 243 */           archiveregDto.setAac013(netDeclareDto.getAc21().getAac013());
/* 244 */           archiveregDto.setAaa152("00");
/* 245 */           archiveregDto.setAac022("0");
/* 246 */           archiveregDto.setAaa154("000");
/* 247 */           archiveregDto.setAaa054("1900-01");
/* 248 */           archiveregDto.setEac075("0");
/* 249 */           archiveregDto.setEac078("0");
/* 250 */           archiveregDto.setEac077("0");
/* 251 */           archiveregDto.setAaa179("2");
/* 252 */           archiveregDto.setEaa035("1");
/* 253 */           archiveregDto.setAaz001(netDeclareDto.getAc21().getAab001().toString());
/* 254 */           Long aac001 = null;
/*     */           try {
/* 256 */             aac001 = personBs.getAac001ByIdCard(netDeclareDto.getAc21().getAac157().trim());
/* 257 */           } catch (Exception exception) {}
/*     */ 
/*     */           
/* 260 */           if (netDeclareDto.getAc21().getAac001() == null && aac001 == null) {
/*     */             try {
/* 262 */               aac001 = personBs.getAac001ByIdCard(netDeclareDto.getAc21().getAac157().trim());
/* 263 */             } catch (Exception exception) {}
/*     */             
/* 265 */             if (aac001 != null && !aac001.toString().equalsIgnoreCase("")) {
/*     */               continue;
/*     */             }
/* 268 */             Ac01 ac01 = new Ac01();
/* 269 */             aac001 = Long.valueOf(HBUtil.getSequence("SQ_AAC001"));
/* 270 */             String eac001 = HBUtil.getSequence("SQ_EAC001");
/* 271 */             ac01.setAac001(aac001);
/* 272 */             ac01.setEac001(eac001);
/* 273 */             ac01.setAaa029("1");
/* 274 */             ac01.setAae135(netDeclareDto.getAc21().getAac157());
/* 275 */             ac01.setAac012("0");
/* 276 */             CopyIgnoreProperty.copy(netDeclareDto.getAc21(), ac01);
/* 277 */             ac01.setAac007(DateUtil.strDateToNum(DateUtil.dateToNormalString(cae005_query)));
/* 278 */             sess.save(ac01);
/* 279 */             sess.flush();
/* 280 */             Query query = sess.createQuery("from Aa10 a where a.aaa100='ZYK'");
/* 281 */             Aa10 aa10 = (Aa10)query.uniqueResult();
/* 282 */             if (aa10 != null && aa10.getAaa102().equalsIgnoreCase("1")) {
/*     */               try {
/* 284 */                 sess.flush();
/* 285 */                 CallableStatement proc = sess.connection().prepareCall("{ call Sbp_Ywzyk.Archivereg(?,?,?,?,?,?) }");
/* 286 */                 proc.setLong(1, ac01.getAac001().longValue());
/* 287 */                 proc.setLong(2, 0L);
/* 288 */                 proc.setString(3, SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 289 */                 proc.setString(4, "");
/* 290 */                 proc.registerOutParameter(5, 4);
/* 291 */                 proc.registerOutParameter(6, 12);
/* 292 */                 proc.execute();
/* 293 */                 if (proc.getInt(5) < 0) {
/* 294 */                   throw new AppException("璧勬簮搴撶櫥璁颁汉鍛樹俊鎭け璐?" + proc.getString(6));
/*     */                 }
/* 296 */                 if (proc != null) {
/* 297 */                   proc.close();
/*     */                 }
/* 299 */               } catch (Exception e) {
/* 300 */                 if (e instanceof AppException) {
/* 301 */                   throw (AppException)e;
/*     */                 }
/* 303 */                 throw new AppException("璧勬簮搴撶櫥璁颁汉鍛樹俊鎭け璐?, e);
/*     */               } 
/*     */             }
/* 306 */             netDeclareDto.getAc21().setAac001(aac001);
/*     */           } 
/* 308 */           if (checkBs.checkPersonAndOrgInsureState(netDeclareDto.getAc21().getAac001(), "1", "1")) {
/* 309 */             bs.setNetDeclareState(cae001, "42", "瀹℃牳涓嶆垚鍔燂紝璇ヤ汉宸茬粡鍜屽叾瀹冨崟浣嶅缓绔嬪鎵樻棤娉曞仛鏂板弬淇?);
/*     */             continue;
/*     */           } 
/* 312 */           archiveregDto.setAac001(netDeclareDto.getAc21().getAac001().toString());
/* 313 */           archiveregDto.setAac050("11");
/* 314 */           archiveregDto.setAae160("111");
/* 315 */           archiveregDto.setAae036(cae005_query);
/* 316 */           archiveregDto.setAae035(DateUtil.dateToString(cae005_query, "yyyyMMdd"));
/* 317 */           (new InsureRegVS()).save(archiveregDto);
/* 318 */           bs.setNetDeclareState(cae001, "41", "瀹℃牳鎴愬姛");
/*     */         } 
/* 320 */         if (dto.getCae002().equalsIgnoreCase("44")) {
/* 321 */           NetDeclareDTO netDeclareDto = bs.getNetDeclareInfoByCae001(cae001, "43");
/* 322 */           ArchiveregDTO archiveregDto = new ArchiveregDTO();
/* 323 */           JSONArray ab02Data = JSONArray.fromObject(netDeclareDto.getAc22Lst());
/* 324 */           archiveregDto.setAb02Data(ab02Data.toString());
/* 325 */           archiveregDto.setAac019("0");
/* 326 */           archiveregDto.setEac076("00");
/* 327 */           archiveregDto.setEac065("0");
/* 328 */           archiveregDto.setAac013(netDeclareDto.getAc21().getAac013());
/* 329 */           archiveregDto.setAaa152("00");
/* 330 */           archiveregDto.setAac022("0");
/* 331 */           archiveregDto.setAaa154("000");
/* 332 */           archiveregDto.setAaa054("1900-01");
/* 333 */           archiveregDto.setEac075("0");
/* 334 */           archiveregDto.setEac078("0");
/* 335 */           archiveregDto.setEac077("0");
/* 336 */           archiveregDto.setAaa179("2");
/* 337 */           archiveregDto.setEaa035("1");
/* 338 */           archiveregDto.setAaz001(netDeclareDto.getAc21().getAab001().toString());
/* 339 */           Long aac001 = null;
/*     */           try {
/* 341 */             aac001 = personBs.getAac001ByIdCard(netDeclareDto.getAc21().getAac157());
/* 342 */           } catch (Exception exception) {}
/*     */ 
/*     */           
/* 345 */           if (netDeclareDto.getAc21().getAac001() == null && aac001 == null) {
/* 346 */             Ac01 ac01 = new Ac01();
/* 347 */             aac001 = Long.valueOf(HBUtil.getSequence("SQ_AAC001"));
/* 348 */             String eac001 = HBUtil.getSequence("SQ_EAC001");
/* 349 */             ac01.setAac001(aac001);
/* 350 */             ac01.setEac001(eac001);
/* 351 */             ac01.setAaa029("1");
/* 352 */             ac01.setAae135(netDeclareDto.getAc21().getAac157());
/* 353 */             ac01.setAac012("0");
/* 354 */             CopyIgnoreProperty.copy(netDeclareDto.getAc21(), ac01);
/* 355 */             sess.save(ac01);
/* 356 */             sess.flush();
/* 357 */             netDeclareDto.getAc21().setAac001(aac001);
/*     */           } 
/* 359 */           if (checkBs.checkPersonAndOrgInsureState(netDeclareDto.getAc21().getAac001(), "1", "1")) {
/* 360 */             bs.setNetDeclareState(cae001, "42", "瀹℃牳涓嶆垚鍔燂紝璇ヤ汉宸茬粡鍜屽叾瀹冨崟浣嶅缓绔嬪鎵樻棤娉曞仛缁繚锛岃纭畾鏄惁鍏ㄩ儴闄╃閮藉凡缁忎腑鏂?);
/*     */             continue;
/*     */           } 
/* 363 */           archiveregDto.setAac001(netDeclareDto.getAc21().getAac001().toString());
/* 364 */           archiveregDto.setAac050("12");
/* 365 */           archiveregDto.setAae160("121");
/* 366 */           archiveregDto.setAae036(cae005_query);
/* 367 */           archiveregDto.setAae035(DateUtil.dateToString(cae005_query, "yyyyMMdd"));
/* 368 */           (new InsureRegVS()).save(archiveregDto);
/* 369 */           bs.setNetDeclareState(cae001, "41", "瀹℃牳鎴愬姛");
/*     */         } 
/* 371 */         if (dto.getCae002().equalsIgnoreCase("45")) {
/* 372 */           NetDeclareDTO netDeclareDto = bs.getNetDeclareInfoByCae001(cae001, "45");
/* 373 */           ArchiveregDTO archiveregDto = new ArchiveregDTO();
/* 374 */           archiveregDto.setAac001(netDeclareDto.getAc23().getAac001().toString());
/* 375 */           archiveregDto.setAac050("22");
/* 376 */           archiveregDto.setAae035(netDeclareDto.getAc23().getAaz316().toString());
/* 377 */           archiveregDto.setAae160(netDeclareDto.getAc23().getAaz317());
/* 378 */           archiveregDto.setAaz001(netDeclareDto.getAc23().getAab001().toString());
/* 379 */           archiveregDto.setAae036(cae005_query);
/* 380 */           if (netDeclareDto.getInsureLst().size() == 0) {
/* 381 */             bs.setNetDeclareState(cae001, "42", "瀹℃牳涓嶆垚鍔燂紝璇ヤ汉娌℃湁涓柇鐨勯櫓绉?);
/*     */             continue;
/*     */           } 
/* 384 */           List<ArchiveregDTO.ArchiveInsurePara> pLst = insuereBs.getPersonnelInsuranceInfo(netDeclareDto.getAc23().getAac001(), "1", "1", null);
/* 385 */           if (pLst.size() > 1) {
/* 386 */             bs.setNetDeclareState(cae001, "42", "瀹℃牳涓嶆垚鍔燂紝璇ヤ汉鍛樻湁澶氭潯缂磋垂闄╃锛屼笉鑳藉崟鐙腑鏂伐浼ら櫓绉?);
/*     */             continue;
/*     */           } 
/* 389 */           JSONArray ab02Data = JSONArray.fromObject(netDeclareDto.getInsureLst());
/* 390 */           archiveregDto.setAb02Data(ab02Data.toString());
/* 391 */           (new TerminateRegVS()).save(archiveregDto);
/* 392 */           bs.setNetDeclareState(cae001, "41", "瀹℃牳鎴愬姛");
/*     */         } 
/* 394 */         if (dto.getCae002().equalsIgnoreCase("46")) {
/* 395 */           NetDeclareDTO netDeclareDto = bs.getNetDeclareInfoByCae001(cae001, "46");
/*     */           try {
/* 397 */             (new NetDeclareBS()).paybasedeclare(netDeclareDto);
/* 398 */             bs.setNetDeclareState(cae001, "41", "瀹℃牳鎴愬姛");
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*     */           }
/* 409 */           catch (Exception e) {
/* 410 */             bs.setNetDeclareState(cae001, "42", "瀹℃牳涓嶆垚鍔燂紝鍗曚綅缂磋垂鍩烘暟鐢虫姤寮傚父");
/*     */             
/*     */             continue;
/*     */           } 
/*     */         } 
/* 415 */         if (dto.getCae002().equalsIgnoreCase("47")) {
/* 416 */           NetDeclareDTO netDeclareDto = bs.getNetDeclareInfoByCae001(cae001, "47");
/* 417 */           ArchiveregDTO archiveregDto = new ArchiveregDTO();
/* 418 */           JSONArray ab02Data = JSONArray.fromObject(netDeclareDto.getAc22Lst());
/* 419 */           archiveregDto.setAb02Data(ab02Data.toString());
/* 420 */           JSONArray jList = JSONArray.fromObject(archiveregDto.getAb02Data());
/* 421 */           for (int j = 0; j < jList.size(); j++) {
/* 422 */             JSONObject jObj = jList.getJSONObject(j);
/* 423 */             String aae140 = null;
/* 424 */             if (jObj.containsKey("aae140")) {
/* 425 */               aae140 = jObj.getString("aae140");
/* 426 */               List<ArchiveregDTO.ArchiveInsurePara> pLst = insuereBs.getPersonnelInsuranceInfo(netDeclareDto.getAc24().getAac001(), "1", "1", aae140);
/* 427 */               if (pLst.size() > 0) {
/* 428 */                 bs.setNetDeclareState(cae001, "42", "瀹℃牳涓嶆垚鍔燂紝璇ヤ汉宸茬粡鍙備繚" + CodeManager.getValueByCode("AAE140", aae140));
/*     */               }
/*     */             } 
/*     */           } 
/*     */           
/* 433 */           archiveregDto.setAac001(netDeclareDto.getAc24().getAac001().toString());
/* 434 */           archiveregDto.setAaz001(netDeclareDto.getAc24().getAab001().toString());
/* 435 */           archiveregDto.setAae035(DateUtil.dateToString(cae005_query, "yyyyMMdd"));
/* 436 */           (new InsureAlterVS()).save(archiveregDto, "A40005");
/* 437 */           bs.setNetDeclareState(cae001, "41", "瀹℃牳鎴愬姛");
/*     */         } 
/* 439 */         if (dto.getCae002().equalsIgnoreCase("48"))
/* 440 */         { NetDeclareDTO netDeclareDto = bs.getNetDeclareInfoByCae001(cae001, "48");
/* 441 */           ArchiveregDTO archiveregDto = new ArchiveregDTO();
/* 442 */           JSONArray ab02Data = JSONArray.fromObject(netDeclareDto.getAc22_2Lst());
/* 443 */           archiveregDto.setAb02Data(ab02Data.toString());
/* 444 */           archiveregDto.setAac001(netDeclareDto.getAc24().getAac001().toString());
/* 445 */           archiveregDto.setAaz001(netDeclareDto.getAc24().getAab001().toString());
/* 446 */           List<ArchiveregDTO.ArchiveInsurePara> pLst = insuereBs.getPersonnelInsuranceInfo(netDeclareDto.getAc23().getAac001(), "1", "1", null);
/* 447 */           if (pLst.size() > 1)
/* 448 */           { bs.setNetDeclareState(cae001, "42", "瀹℃牳涓嶆垚鍔燂紝璇ヤ汉鍛樻湁澶氭潯缂磋垂闄╃锛屼笉鑳藉崟鐙腑鏂伐浼ら櫓绉?); }
/*     */           else
/*     */           
/* 451 */           { (new InsureAlterVS()).save(archiveregDto, "A40006");
/* 452 */             bs.setNetDeclareState(cae001, "41", "瀹℃牳鎴愬姛");
/*     */ 
/*     */             
/* 455 */             trans.commit();
/* 456 */             sess.closeSession(); }  continue; }  trans.commit(); sess.closeSession();
/* 457 */       } catch (Exception e) {
/* 458 */         if (trans != null) {
/* 459 */           trans.rollback();
/*     */         }
/* 461 */         sess.closeSession();
/* 462 */         bs.setNetDeclareState(cae001, "42", "瀹℃牳涓嶆垚鍔燂紝鐢虫姤淇℃伅閿欒锛屽鑷寸郴缁熷紓甯?);
/* 463 */         throw new AppException("搴忓垪鍙蜂负锛? + cae001 + "瀹℃牳寮傚父(" + e.getMessage() + "),璇烽噸鏂扮偣鍑诲鏍?);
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
/*     */   
/*     */   public NetDeclareDTO getNetDeclareAlterInfo(Long cae001, String cae002) throws AppException {
/* 477 */     NetDeclareBS bs = new NetDeclareBS();
/* 478 */     OrgInfoPublicBS orgInfoPublicBS = new OrgInfoPublicBS();
/* 479 */     NetDeclareDTO netDeclareDto = null;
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
/* 492 */     if (cae002.equalsIgnoreCase("41")) {
/* 493 */       netDeclareDto = bs.getNetDeclareInfoByCae001(cae001, "41");
/* 494 */       NetDeclareDTO.Net_Ab04 ab04 = netDeclareDto.getAb04();
/*     */ 
/*     */       
/* 497 */       ab04.setAab031(ab04.getAab031().trim());
/* 498 */       ab04.setAab019(ab04.getAab019().trim());
/* 499 */       ab04.setAab032(ab04.getAab032().trim());
/* 500 */       netDeclareDto.setAb04(ab04);
/*     */     } 
/* 502 */     if (cae002.equalsIgnoreCase("42")) {
/* 503 */       netDeclareDto = bs.getNetDeclareInfoByCae001(cae001, "42");
/*     */     }
/* 505 */     if (cae002.equalsIgnoreCase("43")) {
/* 506 */       netDeclareDto = bs.getNetDeclareInfoByCae001(cae001, "43");
/*     */     }
/* 508 */     if (cae002.equalsIgnoreCase("44")) {
/* 509 */       netDeclareDto = bs.getNetDeclareInfoByCae001(cae001, "43");
/*     */     }
/* 511 */     if (cae002.equalsIgnoreCase("45")) {
/* 512 */       netDeclareDto = bs.getNetDeclareInfoByCae001(cae001, "45");
/*     */     }
/* 514 */     if (cae002.equalsIgnoreCase("47")) {
/* 515 */       netDeclareDto = bs.getNetDeclareInfoByCae001(cae001, "47");
/*     */     }
/* 517 */     if (cae002.equalsIgnoreCase("48")) {
/* 518 */       netDeclareDto = bs.getNetDeclareInfoByCae001(cae001, "48");
/*     */     }
/* 520 */     if (cae002.equalsIgnoreCase("49")) {
/* 521 */       netDeclareDto = bs.getNetDeclareInfoByCae001(cae001, "49");
/*     */     }
/* 523 */     return netDeclareDto;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\netdeclare\netdeclareverify\NetDeclareVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
