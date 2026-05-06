/*     */ package WEB.com.insigma.siis.local.module.task.flexible;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PeopertyDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PropertyAlterDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ShuXingAlterBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.UnitsPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac02;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessEventDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogDTO;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.business.common.entity.Ab01;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.business.common.entity.Ae02;
/*     */ import com.insigma.siis.local.business.finance.entity.Zw8043;
/*     */ import com.insigma.siis.local.business.finance.entity.ZwD28;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Ac13;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Ac14;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Ac43;
/*     */ import com.insigma.siis.local.business.medicalmgmt.common.bs.MedicalCommonBS;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insurereg.Ac20DTO;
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
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class FlexibleStopBS
/*     */   extends BSSupport
/*     */ {
/*     */   public void fiexible(ZwD28 zwD28) throws AppException {
/*  46 */     HBSession session = HBUtil.getHBSession();
/*  47 */     SysCal syscal = new SysCal();
/*  48 */     List<Ac20DTO> list_ac20 = new ArrayList<Ac20DTO>();
/*  49 */     Query query = session.createQuery("from Ac01 a where a.aae135=:aae135");
/*  50 */     query.setString("aae135", zwD28.getAac002());
/*  51 */     List<Ac01> acList1 = query.list();
/*     */     
/*  53 */     Long aae002 = Long.valueOf(0L);
/*  54 */     Long aaz308 = Long.valueOf(0L);
/*  55 */     Long aaz002 = Long.valueOf(0L);
/*     */     
/*  57 */     if (!acList1.isEmpty()) {
/*  58 */       Ac01 ac01 = acList1.get(0);
/*     */       
/*  60 */       Query query_ac20 = session.createQuery("from Ac20 a where a.aac001=:aac001 and aae140 in (20,21,22,23,27,40)");
/*     */       
/*  62 */       query_ac20.setLong("aac001", ac01.getAac001().longValue());
/*  63 */       List<Ac20> ac20Lst = query_ac20.list();
/*     */       
/*  65 */       if (!ac20Lst.isEmpty()) {
/*     */         
/*  67 */         Ac20 ac20L = ac20Lst.get(0);
/*  68 */         aae002 = ac20L.getAae002();
/*  69 */         for (Ac20 ac20 : ac20Lst) {
/*  70 */           ac20.setAac031("3");
/*  71 */           session.update(ac20);
/*     */         } 
/*     */       } 
/*     */ 
/*     */       
/*     */       try {
/*  77 */         BusinessLogDTO busLogDTO = new BusinessLogDTO();
/*  78 */         busLogDTO.setAaa121("A20148");
/*  79 */         busLogDTO.setBusType("1");
/*     */         
/*  81 */         if (busLogDTO.getAaa121() == null || busLogDTO.getBusType() == null) {
/*  82 */           throw new AppException("涓氬姟绫诲瀷缂栫爜銆佷笟鍔＄被鍨嬮敊璇?");
/*     */         }
/*     */         
/*  85 */         Ae02 ae02 = new Ae02();
/*     */ 
/*     */         
/*  88 */         Long id = Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ002")));
/*  89 */         ae02.setAaz002(id);
/*  90 */         ae02.setAaa121(busLogDTO.getAaa121());
/*  91 */         if (busLogDTO.getAae002() != null) {
/*  92 */           ae02.setAae002(busLogDTO.getAae002());
/*     */         } else {
/*  94 */           ae02.setAae002(getBusinessPeriod(busLogDTO.getBusType()));
/*     */         } 
/*  96 */         ae02.setAae216(DateUtil.sysDateToNum());
/*     */         
/*  98 */         if (busLogDTO.getAae217() == null) {
/*  99 */           busLogDTO.setAae217(HBUtil.getSysdate());
/*     */         }
/*     */         
/* 102 */         ae02.setAae217(busLogDTO.getAae217());
/*     */ 
/*     */         
/* 105 */         ae02.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 106 */         ae02.setAae016("0");
/* 107 */         aaz002 = ae02.getAaz002();
/*     */         
/* 109 */         session.save(ae02);
/*     */         
/* 111 */         session.flush();
/*     */         
/* 113 */         BusinessEventDTO eventDto = new BusinessEventDTO();
/* 114 */         eventDto.setAaz002(ae02.getAaz002());
/* 115 */         eventDto.setAaz309("AC13");
/* 116 */         List<Ac02> ab02List = queryAb02List(ac01.getAac001());
/* 117 */         ShuXingAlterBS ppbs = new ShuXingAlterBS();
/* 118 */         UnitsPublicBS upbs = new UnitsPublicBS();
/* 119 */         Long aaz001 = queryAaz001(zwD28.getBab010());
/*     */         
/* 121 */         for (Ac02 ac02 : ab02List) {
/* 122 */           Long begintime = getBegintime();
/* 123 */           List<Ac43> ac43Lst = checkac43two(ac01.getAac001(), 
/* 124 */               begintime, syscal.getOpym(), ac02.getAae140());
/* 125 */           if (ac43Lst != null && !ac43Lst.isEmpty()) {
/* 126 */             PropertyAlterDTO propertydto = ppbs.getPersonInfotoo(ac01.getAac001(), aaz001);
/* 127 */             Ac13 ac13 = new Ac13();
/* 128 */             aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/* 129 */             ac13.setAab033("2");
/* 130 */             ac13.setAaz308(aaz308);
/* 131 */             ac13.setEaa035("2");
/* 132 */             ac13.setEaz040("鐏垫椿灏变笟鍋滀繚閫€璐癸紒");
/* 133 */             ac13.setEaz133("2");
/* 134 */             session.save(ac13);
/*     */             
/* 136 */             for (int i = 0; i < ac43Lst.size(); i++) {
/* 137 */               Ac14 ac14 = new Ac14();
/* 138 */               ac14.setAaz223(((Ac43)ac43Lst.get(i)).getAaz223());
/* 139 */               ac14.setAaz308(ac13.getAaz308());
/* 140 */               ac14.setEaz039(Long.valueOf(HBUtil.getSequence("SQ_EAZ039")));
/*     */               
/* 142 */               session.save(ac14);
/*     */             } 
/*     */           } 
/*     */         } 
/*     */ 
/*     */         
/* 148 */         CallableStatement proc = session.connection().prepareCall(
/* 149 */             "{call SBP_FUNDCOLLECT.p_Personmedaccounthandle(?,?,?,?,?,?)}");
/* 150 */         proc.setLong(1, ae02.getAaz002().longValue());
/* 151 */         proc.setLong(2, (new SysCal()).getOpym().longValue());
/* 152 */         proc.setString(3, "0");
/* 153 */         proc.setString(4, SysUtil.getCacheCurrentUser().getUser().getOperatorname());
/* 154 */         proc.registerOutParameter(5, 4);
/* 155 */         proc.registerOutParameter(6, 12);
/* 156 */         proc.execute();
/*     */         
/* 158 */         int return_ret = proc.getInt(5);
/* 159 */         String return_msg = proc.getString(6);
/* 160 */         proc.close();
/* 161 */         if (return_ret == -1) {
/* 162 */           throw new AppException(return_msg);
/*     */         }
/* 164 */       } catch (Exception e) {
/* 165 */         throw new AppException("璋冪敤鍖讳繚涓笎棰勫垝娓呴€€瀛樺偍杩囩▼寮傚父", e);
/*     */       } 
/*     */       
/* 168 */       session.flush();
/*     */       
/* 170 */       String aaa121 = "A20148";
/* 171 */       aae002 = syscal.getOpym();
/*     */       try {
/* 173 */         CallableStatement proc = session.connection().prepareCall(
/* 174 */             "{call SBP_FUNDCOLLECT.p_Backfee(?,?,?,?,?,?)}");
/* 175 */         proc.setLong(1, aaz308.longValue());
/* 176 */         proc.setLong(2, aae002.longValue());
/* 177 */         proc.setString(3, aaa121);
/* 178 */         proc.setString(4, SysUtil.getCacheCurrentUser().getUser().getOperatorname());
/* 179 */         proc.registerOutParameter(5, 4);
/* 180 */         proc.registerOutParameter(6, 12);
/* 181 */         proc.execute();
/*     */         
/* 183 */         int return_ret = proc.getInt(5);
/* 184 */         String return_msg = proc.getString(6);
/* 185 */         proc.close();
/*     */         
/* 187 */         if (return_ret == -1) {
/* 188 */           throw new AppException(return_msg);
/*     */         }
/* 190 */       } catch (Exception e) {
/* 191 */         throw new AppException("璋冪敤鍩洪噾閫€杩樺瓨鍌ㄨ繃绋嬪紓甯?, e);
/*     */       } 
/*     */       
/* 194 */       Date aae035 = DateUtil.compactStringToDate(String.valueOf(syscal.getOpym() + "01"));
/* 195 */       ShuXingAlterBS sxAlter = new ShuXingAlterBS();
/* 196 */       Long aac001 = ((Ac01)acList1.get(0)).getAac001();
/* 197 */       PeopertyDTO dto_old = sxAlter.getPeopertyDTO(aac001);
/*     */       try {
/* 199 */         MedicalCommonBS.getChangeQualification(String.valueOf(aac001), "2", dto_old.getEac076(), dto_old.getEac078(), dto_old.getEac077(), "0", aae035, SysUtil.getCacheCurrentUser().getUser().getUsername(), Long.valueOf(0L));
/* 200 */       } catch (Exception e) {
/* 201 */         throw new AppException("鑾峰彇鍖荤枟绫诲埆鍑洪敊锛屼汉鍛業D锛? + String.valueOf(aac001), e);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public List<Ac02> queryAb02List(Long aac001) {
/* 208 */     HBSession session = HBUtil.getHBSession();
/* 209 */     Query query = session.createQuery("from Ac02 a where a.aac001=:aac001 and a.aae140 in (20,21,22,23,40)");
/* 210 */     query.setLong("aac001", aac001.longValue());
/* 211 */     List<Ac02> acList1 = query.list();
/*     */     
/* 213 */     return acList1;
/*     */   }
/*     */ 
/*     */   
/*     */   public List<Ac43> queryAc43List(Long aac001, Long aaz001) throws AppException {
/* 218 */     HBSession session = HBUtil.getHBSession();
/* 219 */     Query query = session.createQuery("from Ac43  a where a.aaz001=:aaz001 and a.aac001=:aac001");
/* 220 */     query.setLong("aac001", aac001.longValue());
/* 221 */     query.setLong("aaz001", aaz001.longValue());
/* 222 */     List<Ac43> ac43Lst = query.list();
/*     */     
/* 224 */     if (ac43Lst == null || ac43Lst.isEmpty()) {
/* 225 */       return null;
/*     */     }
/* 227 */     return ac43Lst;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Long queryAaz001(String bab010) {
/* 233 */     HBSession session = HBUtil.getHBSession();
/* 234 */     Query query = session.createQuery("from Ab01 t where t.aab002 = :aab002");
/* 235 */     query.setString("aab002", bab010);
/* 236 */     List<Ab01> ab01Lst = query.list();
/*     */     
/* 238 */     if (ab01Lst == null || ab01Lst.isEmpty()) {
/* 239 */       return null;
/*     */     }
/* 241 */     return ((Ab01)ab01Lst.get(0)).getAaz001();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Long getBegintime() throws AppException {
/* 247 */     SysCal syscal = new SysCal();
/* 248 */     Long begintime = Long.valueOf(0L);
/* 249 */     Long time = Long.valueOf(syscal.getOpym().substring(4));
/* 250 */     if (time.longValue() != 1L) {
/* 251 */       begintime = Long.valueOf(String.valueOf(syscal.getOpym().longValue() / 100L) + "01");
/*     */     } else {
/* 253 */       begintime = Long.valueOf(String.valueOf(syscal.getOpym().longValue() / 100L - 1L) + "01");
/*     */     } 
/* 255 */     return begintime;
/*     */   }
/*     */ 
/*     */   
/*     */   private static Long getBusinessPeriod(String busType) throws AppException {
/* 260 */     SysCal sysCal = new SysCal();
/* 261 */     if (busType.equals("1"))
/* 262 */       return sysCal.getOpym(); 
/* 263 */     if (busType.equals("2")) {
/* 264 */       return sysCal.getPyym();
/*     */     }
/* 266 */     throw new AppException("涓氬姟绫诲瀷閿欒");
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public List<ZwD28> projidQuery() throws AppException {
/* 272 */     List<ZwD28> zdList = new ArrayList<ZwD28>();
/* 273 */     HBSession sess = HBUtil.getHBSession();
/* 274 */     String sql = "select a.ls_ds3,a.PROJID,a.AAB301,a.BAB010,a.BAC133,a.BAC134,a.BAE040,a.BAE041,a.AAC003,a.AAc002,a.AAC058,a.AAE005,a.BAC130 from task.zw_d28 a,ZW_8043 b where a.projid =b.projid and bac134=2 and bac133=2 and b.mattercode='鍏叡鏈嶅姟-49891-002' and b.bjzt = '0'";
/* 275 */     CommonQueryBS query = new CommonQueryBS();
/* 276 */     query.setConnection(sess.connection());
/* 277 */     query.setQuerySQL(sql);
/* 278 */     Vector<?> vector = query.query();
/* 279 */     Iterator<?> iterator = vector.iterator();
/* 280 */     if (iterator.hasNext()) {
/* 281 */       while (iterator.hasNext()) {
/*     */         
/* 283 */         HashMap map = (HashMap)iterator.next();
/* 284 */         ZwD28 zd28 = new ZwD28();
/* 285 */         if (!"".equals(map.get("projid")) && map.get("projid") != null) {
/* 286 */           zd28.setProjid(map.get("projid").toString());
/*     */         }
/* 288 */         if (!"".equals(map.get("aab301")) && map.get("aab301") != null) {
/* 289 */           zd28.setAab301(map.get("aab301").toString());
/*     */         }
/* 291 */         if (!"".equals(map.get("bab010")) && map.get("bab010") != null) {
/* 292 */           zd28.setBab010(map.get("bab010").toString());
/*     */         }
/* 294 */         if (!"".equals(map.get("bac133")) && map.get("bac133") != null) {
/* 295 */           zd28.setBac133(map.get("bac133").toString());
/*     */         }
/* 297 */         if (!"".equals(map.get("bac134")) && map.get("bac134") != null) {
/* 298 */           zd28.setBac134(map.get("bac134").toString());
/*     */         }
/* 300 */         if (!"".equals(map.get("bae040")) && map.get("bae040") != null) {
/* 301 */           zd28.setBae040(map.get("bae040").toString());
/*     */         }
/* 303 */         if (!"".equals(map.get("bae041")) && map.get("bae041") != null) {
/* 304 */           zd28.setBae041(map.get("bae041").toString());
/*     */         }
/* 306 */         if (!"".equals(map.get("aac003")) && map.get("aac003") != null) {
/* 307 */           zd28.setAac003(map.get("aac003").toString());
/*     */         }
/* 309 */         if (!"".equals(map.get("aac002")) && map.get("aac002") != null) {
/* 310 */           zd28.setAac002(map.get("aac002").toString());
/*     */         }
/* 312 */         if (!"".equals(map.get("aac058")) && map.get("aac058") != null) {
/* 313 */           zd28.setAac058(map.get("aac058").toString());
/*     */         }
/* 315 */         if (!"".equals(map.get("aae005")) && map.get("aae005") != null) {
/* 316 */           zd28.setAae005(map.get("aae005").toString());
/*     */         }
/* 318 */         if (!"".equals(map.get("bac130")) && map.get("bac130") != null) {
/* 319 */           zd28.setBac130(map.get("bac130").toString());
/*     */         }
/* 321 */         if (!"".equals(map.get("ls_ds3")) && map.get("ls_ds3") != null) {
/* 322 */           zd28.setLs_ds3(map.get("ls_ds3").toString());
/*     */         }
/* 324 */         if ("".equals(zd28.getLs_ds3()) || zd28.getLs_ds3() == null) {
/* 325 */           zdList.add(zd28);
/*     */         }
/*     */       } 
/*     */     }
/* 329 */     return zdList;
/*     */   }
/*     */ 
/*     */   
/*     */   public ZwD28 projidlQuery(String projid) throws AppException {
/* 334 */     ZwD28 zd28 = new ZwD28();
/* 335 */     List list = new ArrayList();
/* 336 */     HBSession sess = HBUtil.getHBSession();
/* 337 */     String sql = "select * from task.zw_d28 where projid = '" + projid + "'";
/* 338 */     CommonQueryBS query = new CommonQueryBS();
/* 339 */     query.setConnection(sess.connection());
/* 340 */     query.setQuerySQL(sql);
/* 341 */     Vector<?> vector = query.query();
/* 342 */     Iterator<?> vectoriterator = vector.iterator();
/* 343 */     if (vectoriterator.hasNext()) {
/*     */       
/* 345 */       HashMap map = (HashMap)vectoriterator.next();
/*     */       
/* 347 */       if (!"".equals(map.get("aab301")) && map.get("aab301") != null) {
/* 348 */         zd28.setAab301(map.get("aab301").toString());
/*     */       }
/* 350 */       if (!"".equals(map.get("bab010")) && map.get("bab010") != null) {
/* 351 */         zd28.setBab010(map.get("bab010").toString());
/*     */       }
/* 353 */       if (!"".equals(map.get("bac133")) && map.get("bac133") != null) {
/* 354 */         zd28.setBac133(map.get("bac133").toString());
/*     */       }
/* 356 */       if (!"".equals(map.get("bac134")) && map.get("bac134") != null) {
/* 357 */         zd28.setBac134(map.get("bac134").toString());
/*     */       }
/* 359 */       if (!"".equals(map.get("bac161")) && map.get("bac161") != null) {
/* 360 */         zd28.setBac161(map.get("bac161").toString());
/*     */       }
/* 362 */       if (!"".equals(map.get("bae040")) && map.get("bae040") != null) {
/* 363 */         zd28.setBae040(map.get("bae040").toString());
/*     */       }
/* 365 */       if (!"".equals(map.get("bae041")) && map.get("bae041") != null) {
/* 366 */         zd28.setBae041(map.get("bae041").toString());
/*     */       }
/* 368 */       if (!"".equals(map.get("bae042")) && map.get("bae042") != null) {
/* 369 */         zd28.setBae042(map.get("bae042").toString());
/*     */       }
/* 371 */       if (!"".equals(map.get("bke330")) && map.get("bke330") != null) {
/* 372 */         zd28.setBke330(map.get("bke330").toString());
/*     */       }
/* 374 */       if (!"".equals(map.get("aac002")) && map.get("aac002") != null) {
/* 375 */         zd28.setAac002(map.get("aac002").toString());
/*     */       }
/* 377 */       if (!"".equals(map.get("aac003")) && map.get("aac003") != null) {
/* 378 */         zd28.setAac003(map.get("aac003").toString());
/*     */       }
/* 380 */       if (!"".equals(map.get("aac058")) && map.get("aac058") != null) {
/* 381 */         zd28.setAac058(map.get("aac058").toString());
/*     */       }
/* 383 */       if (!"".equals(map.get("aae005")) && map.get("aae005") != null) {
/* 384 */         zd28.setAae005(map.get("aae005").toString());
/*     */       }
/*     */     } 
/* 387 */     return zd28;
/*     */   }
/*     */   
/*     */   public List<Ac43> checkac43two(Long aac001, Long begintime, Long endtime, String aae140) throws AppException {
/* 391 */     HBSession sess = HBUtil.getHBSession();
/* 392 */     String sql = "SELECT a.aaz223 FROM ( SELECT a.aaz223 FROM ac43 a WHERE a.aac001=" + aac001 + " and a.aae003>=" + begintime + " and a.aae140 = " + aae140 + " ORDER BY aae003 DESC ) a WHERE ROWNUM = 1";
/* 393 */     CommonQueryBS query = new CommonQueryBS();
/* 394 */     query.setConnection(sess.connection());
/* 395 */     query.setQuerySQL(sql);
/* 396 */     Vector<?> vector = query.query();
/* 397 */     Iterator<?> iterator = vector.iterator();
/* 398 */     List<Ac43> ac43Lst = new ArrayList<Ac43>();
/*     */     
/* 400 */     if (iterator.hasNext()) {
/* 401 */       while (iterator.hasNext()) {
/* 402 */         HashMap map = (HashMap)iterator.next();
/* 403 */         Ac43 ac43 = new Ac43();
/*     */         
/* 405 */         if (!"".equals(map.get("aaz223")) && map.get("aaz223") != null) {
/* 406 */           ac43.setAaz223(Long.valueOf(map.get("aaz223").toString()));
/*     */         }
/* 408 */         if (ac43.getAaz223() != null) {
/* 409 */           ac43Lst.add(ac43);
/*     */         }
/*     */       } 
/*     */     }
/* 413 */     if (ac43Lst == null || ac43Lst.isEmpty()) {
/* 414 */       return null;
/*     */     }
/* 416 */     return ac43Lst;
/*     */   }
/*     */ 
/*     */   
/*     */   public void save8008(ZwD28 zwd28) throws AppException {
/* 421 */     HBSession sess = HBUtil.getHBSession();
/*     */ 
/*     */     
/* 424 */     Query query4 = sess.createQuery("from Zw8043 where projid = :projid");
/* 425 */     query4.setString("projid", zwd28.getProjid());
/* 426 */     List<Zw8043> zwList = query4.list();
/*     */     
/* 428 */     if (!zwList.isEmpty()) {
/* 429 */       Zw8043 zw8043 = zwList.get(0);
/* 430 */       zw8043.setBjzt("2");
/* 431 */       sess.save(zw8043);
/*     */     } else {
/* 433 */       throw new AppException("缁熶竴鍔炰欢缂栫爜涓嶈兘涓虹┖");
/*     */     } 
/*     */ 
/*     */     
/*     */     try {
/* 438 */       CallableStatement proc = sess.connection().prepareCall(
/* 439 */           "{call task.pkg_callback_zw20.pro_bjzw8006(?,?,?,?)}");
/* 440 */       proc.setString(1, SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 441 */       proc.setString(2, zwd28.getProjid());
/* 442 */       proc.registerOutParameter(3, 4);
/* 443 */       proc.registerOutParameter(4, 12);
/* 444 */       proc.execute();
/* 445 */       int return_ret = proc.getInt(3);
/* 446 */       String return_msg = proc.getString(4);
/* 447 */       proc.close();
/* 448 */       if (return_ret == -1) {
/* 449 */         throw new AppException(return_msg);
/*     */       }
/* 451 */     } catch (Exception e) {
/* 452 */       throw new AppException("璋冪敤淇濆瓨鍙楃悊閫氳繃淇℃伅瀛樺偍杩囩▼寮傚父", e);
/*     */     } 
/*     */     
/*     */     try {
/* 456 */       sess.flush();
/*     */ 
/*     */       
/* 459 */       CallableStatement proc = sess.connection().prepareCall(
/* 460 */           "{call task.pkg_callback_zw20.Pro_Bjzw8008(?,?,?,?,?)}");
/* 461 */       proc.setString(1, SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 462 */       proc.setString(2, zwd28.getProjid());
/* 463 */       proc.setString(3, zwd28.getBjjg());
/* 464 */       proc.registerOutParameter(4, 4);
/* 465 */       proc.registerOutParameter(5, 12);
/* 466 */       proc.execute();
/* 467 */       int return_ret = proc.getInt(4);
/* 468 */       String return_msg = proc.getString(5);
/* 469 */       proc.close();
/* 470 */       if (return_ret == -1) {
/* 471 */         throw new AppException(return_msg);
/*     */       }
/* 473 */     } catch (Exception e) {
/* 474 */       throw new AppException("璋冪敤淇濆瓨鍔炵粨閫氳繃淇℃伅瀛樺偍杩囩▼寮傚父", e);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\task\flexible\FlexibleStopBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
