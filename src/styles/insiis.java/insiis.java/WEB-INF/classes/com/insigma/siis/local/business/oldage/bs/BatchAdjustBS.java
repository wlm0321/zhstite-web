/*     */ package WEB.com.insigma.siis.local.business.oldage.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.comm.CommQueryBS;
/*     */ import com.insigma.odin.framework.comm.query.PageQueryData;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.odin.framework.util.DateUtil;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitItemDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Aa17;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ace1;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ace2;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ace4;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.business.common.search.SearchDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.BatchAdjustDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.BatchAdjustDataTypeDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.BatchAdjustQueryDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.BatchAdjustSaveDTO;
/*     */ import com.insigma.siis.local.common.IEvent;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import java.sql.CallableStatement;
/*     */ import java.sql.Connection;
/*     */ import java.util.ArrayList;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Vector;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ public class BatchAdjustBS
/*     */   extends BSSupport implements IEvent {
/*     */   public BatchAdjustSaveDTO getBatchAdjustSaveDTO() {
/*  37 */     return this.batchAdjustSaveDTO;
/*     */   }
/*     */   private BatchAdjustSaveDTO batchAdjustSaveDTO;
/*     */   public void setBatchAdjustSaveDTO(BatchAdjustSaveDTO batchAdjustSaveDTO) {
/*  41 */     this.batchAdjustSaveDTO = batchAdjustSaveDTO;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public PageQueryData intelligentSearchOrgInfo(SearchDTO searchDTO) throws AppException {
/*  52 */     String sql = "select a.eae022,a.eae023,a.eae024,a.eae025 from Ace1 a order by a.eae022 desc";
/*     */     
/*  54 */     CommQueryBS bs = new CommQueryBS();
/*  55 */     return bs.query(sql, "SQL", (Integer.valueOf(searchDTO.getStart()) == null) ? 0 : searchDTO.getStart(), searchDTO.getLimit());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<BenefitItemDTO> loadAllBenefitItem(BenefitItemDTO benefitItemDTO) throws AppException {
/*  66 */     SysCal syscal = new SysCal();
/*     */     
/*  68 */     int temp_date = DateUtil.addMonths(syscal.getPjym().intValue(), 1);
/*  69 */     HBSession sess = HBUtil.getHBSession();
/*  70 */     List<BenefitItemDTO> items = new ArrayList<BenefitItemDTO>();
/*  71 */     if (benefitItemDTO.getEae003().equals("999")) {
/*     */       
/*  73 */       CommonQueryBS query = new CommonQueryBS();
/*  74 */       query.setConnection(sess.connection());
/*  75 */       query.setQuerySQL("select  distinct a.aaa036 aaa036 ,a.aaa037 aaa037 ,b.aaa103 eae003 from ACE2 t,AA17 a ,aa10 b where t.eae003 in ('10','11','13','16')  and b.aaa100='EAE003'  AND T.EAE003=B.AAA102 and t.aaa036=a.aaa036  and t.aae002= " + temp_date);
/*  76 */       Vector<?> vector = query.query();
/*  77 */       Iterator<?> iterator = vector.iterator();
/*     */ 
/*     */       
/*  80 */       while (iterator.hasNext()) {
/*  81 */         BenefitItemDTO aa17 = new BenefitItemDTO();
/*  82 */         HashMap tmp = (HashMap)iterator.next();
/*  83 */         CopyIgnoreProperty.copyHashMap(tmp, aa17);
/*  84 */         items.add(aa17);
/*     */       } 
/*     */       
/*  87 */       if (items == null || items.isEmpty()) {
/*  88 */         throw new AppException("璇ヤ笟鍔℃湡鍐呮湭鎵惧埌璋冭祫椤圭洰锛岃鍏堝仛濂借皟璧勶紝鍐嶇粨绠楋紒");
/*     */       }
/*     */     }
/*  91 */     else if (benefitItemDTO.getEae003().equals("12")) {
/*     */ 
/*     */       
/*  94 */       StringBuffer hql_str = new StringBuffer("from Aa17 a where 1=1");
/*  95 */       if (benefitItemDTO.getAaa037() != null && !benefitItemDTO.getAaa037().equals("")) {
/*  96 */         hql_str.append(" and a.aaa037=:aaa037");
/*     */       }
/*  98 */       if (benefitItemDTO.getAaa036() != null && !benefitItemDTO.getAaa036().equals("")) {
/*  99 */         hql_str.append(" and a.aaa036=:aaa036");
/*     */       }
/* 101 */       if (benefitItemDTO.getEae003() != null && !benefitItemDTO.getEae003().equals("")) {
/* 102 */         hql_str.append(" and a.eae003=:eae003");
/*     */       }
/* 104 */       if (benefitItemDTO.getEae060() != null && !benefitItemDTO.getEae060().equals("")) {
/* 105 */         hql_str.append(" and a.eae060=:eae060");
/*     */       }
/*     */       
/* 108 */       hql_str.append(" order by a.aaa036");
/*     */       
/* 110 */       String hql = hql_str.toString();
/* 111 */       Query query = sess.createQuery(hql);
/*     */       
/* 113 */       if (benefitItemDTO.getAaa037() != null && !benefitItemDTO.getAaa037().equals("")) {
/* 114 */         query.setString("aaa037", benefitItemDTO.getAaa037());
/*     */       }
/* 116 */       if (benefitItemDTO.getAaa036() != null && !benefitItemDTO.getAaa036().equals("")) {
/* 117 */         query.setString("aaa036", benefitItemDTO.getAaa036());
/*     */       }
/* 119 */       if (benefitItemDTO.getEae003() != null && !benefitItemDTO.getEae003().equals("")) {
/* 120 */         query.setString("eae003", benefitItemDTO.getEae003());
/*     */       }
/* 122 */       if (benefitItemDTO.getEae060() != null && !benefitItemDTO.getEae060().equals("")) {
/* 123 */         query.setString("eae060", benefitItemDTO.getEae060());
/*     */       }
/*     */       
/* 126 */       List<Aa17> list = query.list();
/*     */       
/* 128 */       if (list == null || list.isEmpty()) {
/*     */ 
/*     */         
/* 131 */         hql_str = new StringBuffer("from Aa17 a where 1=1");
/*     */         
/* 133 */         if (benefitItemDTO.getAaa037() != null && !benefitItemDTO.getAaa037().equals("")) {
/* 134 */           hql_str.append(" and a.aaa037=:aaa037");
/*     */         }
/* 136 */         if (benefitItemDTO.getAaa036() != null && !benefitItemDTO.getAaa036().equals("")) {
/* 137 */           hql_str.append(" and a.aaa036=:aaa036");
/*     */         }
/* 139 */         if (benefitItemDTO.getEae003() != null && !benefitItemDTO.getEae003().equals("")) {
/* 140 */           hql_str.append(" and a.eae003=:eae003");
/*     */         }
/* 142 */         if (benefitItemDTO.getEae060() != null && !benefitItemDTO.getEae060().equals("")) {
/* 143 */           hql_str.append(" and a.eae060=:eae060");
/*     */         }
/* 145 */         hql_str.append(" order by a.aaa036");
/*     */         
/* 147 */         query = sess.createQuery(hql_str.toString());
/*     */         
/* 149 */         if (benefitItemDTO.getAaa037() != null && !benefitItemDTO.getAaa037().equals("")) {
/* 150 */           query.setString("aaa037", benefitItemDTO.getAaa037());
/*     */         }
/* 152 */         if (benefitItemDTO.getAaa036() != null && !benefitItemDTO.getAaa036().equals("")) {
/* 153 */           query.setString("aaa036", benefitItemDTO.getAaa036());
/*     */         }
/* 155 */         if (benefitItemDTO.getEae003() != null && !benefitItemDTO.getEae003().equals("")) {
/* 156 */           query.setString("eae003", benefitItemDTO.getEae003());
/*     */         }
/* 158 */         if (benefitItemDTO.getEae060() != null && !benefitItemDTO.getEae060().equals("")) {
/* 159 */           query.setString("eae060", benefitItemDTO.getEae060());
/*     */         }
/* 161 */         list = query.list();
/*     */         
/* 163 */         if (list == null || list.isEmpty()) {
/* 164 */           throw new AppException("娌℃湁鎵€闇€鐨勫緟閬囬」鐩紒");
/*     */         }
/*     */       } 
/*     */ 
/*     */       
/* 169 */       BenefitItemDTO dto = null;
/* 170 */       for (Aa17 a : list) {
/* 171 */         dto = new BenefitItemDTO();
/* 172 */         BeanUtil.propertyCopy(a, dto);
/* 173 */         items.add(dto);
/*     */       }
/*     */     
/* 176 */     } else if (benefitItemDTO.getEae003().equals("90") || benefitItemDTO.getEae003().equals("91") || benefitItemDTO.getEae003().equals("91") || benefitItemDTO.getEae003().equals("91")) {
/*     */ 
/*     */       
/* 179 */       StringBuffer hql_str = new StringBuffer("from Aa17 a where 1=1");
/* 180 */       if (benefitItemDTO.getAaa037() != null && !benefitItemDTO.getAaa037().equals("")) {
/* 181 */         hql_str.append(" and a.aaa037=:aaa037");
/*     */       }
/* 183 */       if (benefitItemDTO.getAaa036() != null && !benefitItemDTO.getAaa036().equals("")) {
/* 184 */         hql_str.append(" and a.aaa036=:aaa036");
/*     */       }
/* 186 */       if (benefitItemDTO.getEae003() != null && !benefitItemDTO.getEae003().equals("")) {
/* 187 */         hql_str.append(" and a.eae003=:eae003");
/*     */       }
/* 189 */       if (benefitItemDTO.getEae060() != null && !benefitItemDTO.getEae060().equals("")) {
/* 190 */         hql_str.append(" and a.eae060=:eae060");
/*     */       }
/*     */       
/* 193 */       hql_str.append(" order by a.aaa036");
/*     */       
/* 195 */       String hql = hql_str.toString();
/* 196 */       Query query = sess.createQuery(hql);
/*     */       
/* 198 */       if (benefitItemDTO.getAaa037() != null && !benefitItemDTO.getAaa037().equals("")) {
/* 199 */         query.setString("aaa037", benefitItemDTO.getAaa037());
/*     */       }
/* 201 */       if (benefitItemDTO.getAaa036() != null && !benefitItemDTO.getAaa036().equals("")) {
/* 202 */         query.setString("aaa036", benefitItemDTO.getAaa036());
/*     */       }
/* 204 */       if (benefitItemDTO.getEae003() != null && !benefitItemDTO.getEae003().equals("")) {
/* 205 */         query.setString("eae003", benefitItemDTO.getEae003());
/*     */       }
/* 207 */       if (benefitItemDTO.getEae060() != null && !benefitItemDTO.getEae060().equals("")) {
/* 208 */         query.setString("eae060", benefitItemDTO.getEae060());
/*     */       }
/*     */       
/* 211 */       List<Aa17> list = query.list();
/*     */       
/* 213 */       if (list == null || list.isEmpty()) {
/*     */ 
/*     */         
/* 216 */         hql_str = new StringBuffer("from Aa17 a where 1=1");
/*     */         
/* 218 */         if (benefitItemDTO.getAaa037() != null && !benefitItemDTO.getAaa037().equals("")) {
/* 219 */           hql_str.append(" and a.aaa037=:aaa037");
/*     */         }
/* 221 */         if (benefitItemDTO.getAaa036() != null && !benefitItemDTO.getAaa036().equals("")) {
/* 222 */           hql_str.append(" and a.aaa036=:aaa036");
/*     */         }
/* 224 */         if (benefitItemDTO.getEae003() != null && !benefitItemDTO.getEae003().equals("")) {
/* 225 */           hql_str.append(" and a.eae003=:eae003");
/*     */         }
/* 227 */         if (benefitItemDTO.getEae060() != null && !benefitItemDTO.getEae060().equals("")) {
/* 228 */           hql_str.append(" and a.eae060=:eae060");
/*     */         }
/* 230 */         hql_str.append(" order by a.aaa036");
/*     */         
/* 232 */         query = sess.createQuery(hql_str.toString());
/*     */         
/* 234 */         if (benefitItemDTO.getAaa037() != null && !benefitItemDTO.getAaa037().equals("")) {
/* 235 */           query.setString("aaa037", benefitItemDTO.getAaa037());
/*     */         }
/* 237 */         if (benefitItemDTO.getAaa036() != null && !benefitItemDTO.getAaa036().equals("")) {
/* 238 */           query.setString("aaa036", benefitItemDTO.getAaa036());
/*     */         }
/* 240 */         if (benefitItemDTO.getEae003() != null && !benefitItemDTO.getEae003().equals("")) {
/* 241 */           query.setString("eae003", benefitItemDTO.getEae003());
/*     */         }
/* 243 */         if (benefitItemDTO.getEae060() != null && !benefitItemDTO.getEae060().equals("")) {
/* 244 */           query.setString("eae060", benefitItemDTO.getEae060());
/*     */         }
/* 246 */         list = query.list();
/*     */         
/* 248 */         if (list == null || list.isEmpty()) {
/* 249 */           throw new AppException("娌℃湁鎵€闇€鐨勫緟閬囬」鐩紒");
/*     */         }
/*     */       } 
/*     */ 
/*     */       
/* 254 */       BenefitItemDTO dto = null;
/* 255 */       for (Aa17 a : list) {
/* 256 */         dto = new BenefitItemDTO();
/* 257 */         BeanUtil.propertyCopy(a, dto);
/* 258 */         items.add(dto);
/*     */       } 
/*     */     } else {
/*     */       
/* 262 */       StringBuffer hql_str = new StringBuffer("from Aa17 a where 1=1");
/* 263 */       if (benefitItemDTO.getAaa037() != null && !benefitItemDTO.getAaa037().equals("")) {
/* 264 */         hql_str.append(" and a.aaa037=:aaa037");
/*     */       }
/* 266 */       if (benefitItemDTO.getAaa036() != null && !benefitItemDTO.getAaa036().equals("")) {
/* 267 */         hql_str.append(" and a.aaa036=:aaa036");
/*     */       }
/* 269 */       if (benefitItemDTO.getEae003() != null && !benefitItemDTO.getEae003().equals("")) {
/* 270 */         hql_str.append(" and a.eae003=:eae003");
/*     */       }
/* 272 */       if (benefitItemDTO.getAaa157() != null && !benefitItemDTO.getAaa157().equals("")) {
/* 273 */         hql_str.append(" and a.eae060=:eae060");
/*     */       }
/*     */       
/* 276 */       hql_str.append(" order by a.aaa036");
/*     */       
/* 278 */       String hql = hql_str.toString();
/* 279 */       Query query = sess.createQuery(hql);
/*     */       
/* 281 */       if (benefitItemDTO.getAaa037() != null && !benefitItemDTO.getAaa037().equals("")) {
/* 282 */         query.setString("aaa037", benefitItemDTO.getAaa037());
/*     */       }
/* 284 */       if (benefitItemDTO.getAaa036() != null && !benefitItemDTO.getAaa036().equals("")) {
/* 285 */         query.setString("aaa036", benefitItemDTO.getAaa036());
/*     */       }
/* 287 */       if (benefitItemDTO.getEae003() != null && !benefitItemDTO.getEae003().equals("")) {
/* 288 */         query.setString("eae003", benefitItemDTO.getEae003());
/*     */       }
/* 290 */       if (benefitItemDTO.getAaa157() != null && !benefitItemDTO.getAaa157().equals("")) {
/* 291 */         query.setString("eae060", benefitItemDTO.getAaa157());
/*     */       }
/*     */       
/* 294 */       List<Aa17> list = query.list();
/*     */       
/* 296 */       if (list == null || list.isEmpty()) {
/*     */ 
/*     */         
/* 299 */         hql_str = new StringBuffer("from Aa17 a where 1=1");
/*     */         
/* 301 */         if (benefitItemDTO.getAaa037() != null && !benefitItemDTO.getAaa037().equals("")) {
/* 302 */           hql_str.append(" and a.aaa037=:aaa037");
/*     */         }
/* 304 */         if (benefitItemDTO.getAaa036() != null && !benefitItemDTO.getAaa036().equals("")) {
/* 305 */           hql_str.append(" and a.aaa036=:aaa036");
/*     */         }
/* 307 */         if (benefitItemDTO.getEae003() != null && !benefitItemDTO.getEae003().equals("")) {
/* 308 */           hql_str.append(" and a.eae003=:eae003");
/*     */         }
/*     */         
/* 311 */         hql_str.append(" order by a.aaa036");
/*     */         
/* 313 */         query = sess.createQuery(hql_str.toString());
/*     */         
/* 315 */         if (benefitItemDTO.getAaa037() != null && !benefitItemDTO.getAaa037().equals("")) {
/* 316 */           query.setString("aaa037", benefitItemDTO.getAaa037());
/*     */         }
/* 318 */         if (benefitItemDTO.getAaa036() != null && !benefitItemDTO.getAaa036().equals("")) {
/* 319 */           query.setString("aaa036", benefitItemDTO.getAaa036());
/*     */         }
/* 321 */         if (benefitItemDTO.getEae003() != null && !benefitItemDTO.getEae003().equals("")) {
/* 322 */           query.setString("eae003", benefitItemDTO.getEae003());
/*     */         }
/*     */         
/* 325 */         list = query.list();
/*     */         
/* 327 */         if (list == null || list.isEmpty()) {
/* 328 */           throw new AppException("娌℃湁鎵€闇€鐨勫緟閬囬」鐩紒");
/*     */         }
/*     */       } 
/*     */ 
/*     */       
/* 333 */       BenefitItemDTO dto = null;
/* 334 */       for (Aa17 a : list) {
/* 335 */         dto = new BenefitItemDTO();
/* 336 */         BeanUtil.propertyCopy(a, dto);
/* 337 */         items.add(dto);
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 342 */     return items;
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
/*     */   public BatchAdjustDTO loadPolicy(BatchAdjustDTO batchAdjustDTO) throws AppException {
/* 354 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/* 356 */     String hql = "from Ace1 ac where ac.eae022=:eae022";
/* 357 */     Query query = sess.createQuery(hql);
/* 358 */     query.setLong("eae022", batchAdjustDTO.getEae022().longValue());
/* 359 */     Ace1 ace1 = (Ace1)query.uniqueResult();
/*     */     
/* 361 */     if (ace1 == null) {
/* 362 */       throw new AppException("娌℃湁ID涓衡€? + batchAdjustDTO.getEae022() + "鈥濈殑鏀跨瓥锛?);
/*     */     }
/*     */     
/* 365 */     BeanUtil.propertyCopy(ace1, batchAdjustDTO);
/*     */     
/* 367 */     return batchAdjustDTO;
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
/*     */   public BatchAdjustDataTypeDTO loadDataType(BatchAdjustDataTypeDTO dataTypeDTO) throws AppException {
/* 379 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/* 381 */     String hql = "from Ace4 ac where ac.id.eae003=:eae003 and ac.id.eae015=:eae015";
/* 382 */     Query query = sess.createQuery(hql);
/* 383 */     query.setString("eae003", dataTypeDTO.getEae003());
/* 384 */     query.setString("eae015", dataTypeDTO.getEae015());
/* 385 */     Ace4 ace4 = (Ace4)query.uniqueResult();
/*     */     
/* 387 */     if (ace4 == null) {
/* 388 */       throw new AppException("娌℃湁鍖归厤鐨勬暟鎹被鍨嬶紒");
/*     */     }
/*     */     
/* 391 */     BeanUtil.propertyCopy(ace4, dataTypeDTO);
/*     */     
/* 393 */     return dataTypeDTO;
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
/*     */   public PageQueryData intelligentSearchPersonInfo(SearchDTO searchDTO) throws AppException {
/* 405 */     String sql = searchDTO.getSearchText();
/*     */     
/* 407 */     CommQueryBS bs = new CommQueryBS();
/* 408 */     return bs.query(sql, "SQL", (Integer.valueOf(searchDTO.getStart()) == null) ? 0 : searchDTO.getStart(), searchDTO.getLimit());
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static BatchAdjustQueryDTO getSignFromString(String str, int postion) throws AppException {
/* 414 */     BatchAdjustQueryDTO dto = new BatchAdjustQueryDTO();
/*     */     
/* 416 */     int pos1 = str.indexOf("ac61.a", postion);
/* 417 */     int pos2 = str.indexOf("tz", postion + 1);
/*     */ 
/*     */     
/* 420 */     if (pos1 >= 0 && pos2 >= 0 && pos2 > pos1) {
/* 421 */       String sign = str.substring(pos1 + 6, pos2);
/* 422 */       dto.setStr(sign);
/* 423 */       dto.setPos(pos2);
/*     */     } 
/* 425 */     return dto;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Object save() throws AppException {
/* 431 */     SysCal syscal = new SysCal();
/*     */     
/* 433 */     int temp_date = DateUtil.addMonths(syscal.getPjym().intValue(), 1);
/*     */     
/* 435 */     HBSession session = HBUtil.getHBSession();
/* 436 */     Ace2 ace2 = new Ace2();
/* 437 */     BeanUtil.propertyCopy(this.batchAdjustSaveDTO, ace2);
/* 438 */     session.save(ace2);
/*     */     
/* 440 */     StringBuffer sb = new StringBuffer();
/* 441 */     sb.append("insert into Ace3(aaz308,aac001,eae034) ");
/*     */     
/* 443 */     if (this.batchAdjustSaveDTO.getEae029().equals("0")) {
/* 444 */       sb.append("select " + this.batchAdjustSaveDTO.getAaz308() + ",ac01.aac001," + this.batchAdjustSaveDTO.getEae030() + " from Ac01 ac01,Ac60 ac60,Ab01 ab01,Ae10 ae10,");
/*     */     } else {
/* 446 */       sb.append("select " + this.batchAdjustSaveDTO.getAaz308() + ",ac01.aac001,0 from Ac01 ac01,Ac60 ac60,Ab01 ab01,Ae10 ae10,");
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 451 */     sb.append("(select c.aac001,c.eae003,sum(a.aae019) txgz,sum(decode(b.eae005,'0',a.aae019,0)) tcn,");
/* 452 */     sb.append("sum(decode(b.aaa036,'101131',0,'101132',0,'101334',0,'102064',0,'102065',0,'105042',0,'101345',0,a.aae019)) yjbylj");
/*     */ 
/*     */ 
/*     */     
/* 456 */     BatchAdjustQueryDTO dto = getSignFromString(this.batchAdjustSaveDTO.getEae031(), 0);
/* 457 */     while (dto.getStr() != null) {
/* 458 */       sb.append(",sum(decode(a.aaa036,'" + dto.getStr() + "',a.aae019,0)) a" + dto.getStr() + "tz");
/* 459 */       int pos = dto.getPos();
/* 460 */       dto = getSignFromString(this.batchAdjustSaveDTO.getEae031(), pos);
/*     */     } 
/* 462 */     sb.append(" from Ac61 a,aa17 b,ac60 c where a.aaa036=b.aaa036 and a.aac001=c.aac001 and b.eae003=c.eae003 and c.eae003='" + this.batchAdjustSaveDTO.getEae003() + "' and " + temp_date + ">=a.aae041 and (" + temp_date + "<=a.aae042 or a.aae042 is null) group by c.aac001,c.eae003) ac61,");
/*     */ 
/*     */     
/* 465 */     if (this.batchAdjustSaveDTO.getEae003().equals("30")) {
/* 466 */       sb.append("Lc01 lc01 where ");
/* 467 */       sb.append("ac01.aac001=ac60.aac001 and ac60.aac001=lc01.aac001 and ac60.eae003='");
/* 468 */       sb.append(this.batchAdjustSaveDTO.getEae003());
/* 469 */       sb.append("' and ac60.aac001=ac61.aac001(+) and ac60.eae003=ac61.eae003(+) and ac60.aae116='0' and ac60.aaz001=ab01.aaz001 and ab01.aaz001=ae10.aaz001 ");
/*     */     }
/* 471 */     else if (this.batchAdjustSaveDTO.getEae003().equals("10") || this.batchAdjustSaveDTO.getEae003().equals("11") || this.batchAdjustSaveDTO.getEae003().equals("13") || this.batchAdjustSaveDTO.getEae003().equals("16")) {
/* 472 */       sb.append("Ic10 ic10 where ");
/*     */       
/* 474 */       sb.append("ac01.aac001=ac60.aac001 and ac60.aac001=ic10.aac001 and ic10.aae140='");
/* 475 */       sb.append(this.batchAdjustSaveDTO.getEae003());
/* 476 */       sb.append("' and ac60.eae003='");
/* 477 */       sb.append(this.batchAdjustSaveDTO.getEae003());
/* 478 */       sb.append("' and ac60.aac001=ac61.aac001(+) and ac60.eae003=ac61.eae003(+) and ac60.aae116='0' and ac60.aaz001=ab01.aaz001 and ab01.aaz001=ae10.aaz001 ");
/* 479 */     } else if (this.batchAdjustSaveDTO.getEae003().equals("12")) {
/* 480 */       sb.append("Icn2 icn2 where ");
/* 481 */       sb.append("ac01.aac001=ac60.aac001 and ac60.aac001=icn2.aac001 and ac60.eae003='");
/* 482 */       sb.append(this.batchAdjustSaveDTO.getEae003());
/* 483 */       sb.append("' and ac60.aac001=ac61.aac001(+) and ac60.eae003=ac61.eae003(+) and ac60.aae116='0' and ac60.aaz001=ab01.aaz001 and ab01.aaz001=ae10.aaz001 ");
/*     */     } else {
/* 485 */       sb.append("Ac62 ac62 where ");
/* 486 */       sb.append("ac01.aac001=ac60.aac001 and ac60.aac001=ac62.aac001 and ac60.eae003='");
/* 487 */       sb.append(this.batchAdjustSaveDTO.getEae003());
/* 488 */       sb.append("' and ac60.aac001=ac61.aac001(+) and ac60.eae003=ac61.eae003(+) and ac60.aae116='0' and ac60.aaz001=ab01.aaz001 and ab01.aaz001=ae10.aaz001 ");
/*     */     } 
/* 490 */     if (this.batchAdjustSaveDTO.getEae031() != null && !this.batchAdjustSaveDTO.getEae031().trim().equals("")) {
/* 491 */       sb.append("and ");
/* 492 */       sb.append(this.batchAdjustSaveDTO.getEae031());
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 497 */     HBUtil.executeUpdate(sb.toString());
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
/* 510 */     return null;
/*     */   }
/*     */   
/*     */   public void load(Long aaz308) throws AppException {
/* 514 */     this.batchAdjustSaveDTO = new BatchAdjustSaveDTO();
/* 515 */     this.batchAdjustSaveDTO.setAaz308(aaz308);
/*     */   }
/*     */ 
/*     */   
/*     */   public void audit() throws AppException {
/* 520 */     Connection conn = HBUtil.getHBSession().connection();
/*     */     try {
/* 522 */       CallableStatement proc = conn.prepareCall("{ call SBP_BENEFITPAY.P_BenefitAdj(?) }");
/* 523 */       proc.setLong(1, this.batchAdjustSaveDTO.getAaz308().longValue());
/* 524 */       proc.execute();
/* 525 */     } catch (Exception e) {
/* 526 */       throw new AppException("寰呴亣璋冩暣琛ュ彂澶辫触", e);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\oldage\bs\BatchAdjustBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
