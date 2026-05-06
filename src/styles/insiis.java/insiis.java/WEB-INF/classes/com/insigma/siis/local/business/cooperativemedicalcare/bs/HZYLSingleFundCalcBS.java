/*     */ package WEB.com.insigma.siis.local.business.cooperativemedicalcare.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.comm.CommQueryBS;
/*     */ import com.insigma.odin.framework.comm.query.PageQueryData;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.oplog.OpLogManager;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*     */ import com.insigma.siis.local.business.archivesmgmt.cardmgmt.entity.Ac90;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.entity.Aa05;
/*     */ import com.insigma.siis.local.business.common.search.SearchDTO;
/*     */ import com.insigma.siis.local.business.cooperativemedicalcare.bs.CooperativeMedFundCalcDTO;
/*     */ import com.insigma.siis.local.business.finance.entity.Adf2;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Ac43;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Ac45;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalorganizationmgmt.entity.Kc54;
/*     */ import com.insigma.siis.local.business.zerobalance.RequestMessage;
/*     */ import com.insigma.siis.local.business.zerobalance.ResponseMessage;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.sql.CallableStatement;
/*     */ import java.sql.SQLException;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ import org.hibernate.SQLQuery;
/*     */ 
/*     */ 
/*     */ public class HZYLSingleFundCalcBS
/*     */   extends BSSupport
/*     */ {
/*     */   private Long aaz002;
/*     */   
/*     */   public Long getAaz002() {
/*  39 */     return this.aaz002;
/*     */   }
/*     */   
/*     */   public void setAaz002(Long aaz002) {
/*  43 */     this.aaz002 = aaz002;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public PageQueryData searchPersonInfo(SearchDTO searchDTO) throws AppException {
/*  53 */     String sql = searchDTO.getSearchText();
/*     */     
/*  55 */     CommQueryBS bs = new CommQueryBS();
/*  56 */     return bs.query(sql, "SQL", (Integer.valueOf(searchDTO.getStart()) == null) ? 0 : searchDTO.getStart(), searchDTO.getLimit());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String checkPersonNowCollect(Long aac001, String nd) throws AppException {
/*  65 */     nd = nd.trim();
/*  66 */     HBSession sess = HBUtil.getHBSession();
/*  67 */     Query query = sess.createQuery("from Ac43 a where a.aac001=:aac001 and a.aae140='25' and substr(a.aae003,0,4)=:nd and a.eac002='0' and a.aae017='0' and a.aae058>=0 ");
/*  68 */     query.setLong("aac001", aac001.longValue());
/*  69 */     query.setString("nd", nd);
/*  70 */     List<Ac43> list = query.list();
/*     */     
/*  72 */     if (list.size() == 1) {
/*  73 */       return "1";
/*     */     }
/*  75 */     return "0";
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void save(Long aac001, String nd, String jflx) throws AppException {
/*  82 */     HBSession sess = HBUtil.getHBSession();
/*  83 */     StringBuffer sql = new StringBuffer("select c.eaz088,b.eac001,b.aac003,b.aae135,a.aac001, a.aaz159,a.aaz157,a.aaz289,c.eac132,a.aaz001 from ac20 a, ac01 b, acn2 c  where a.aac001 = b.aac001 and a.aac001 = c.aac001(+)  and a.aae140 = '25' and a.aac031 = '1' ");
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  88 */     if (aac001 != null && aac001.longValue() != 0L) {
/*  89 */       sql.append(" and a.aac001=");
/*  90 */       sql.append(aac001);
/*     */     } 
/*  92 */     sql.append(" order by c.eaz088, b.aae006");
/*     */     
/*  94 */     SQLQuery sQLQuery = sess.createSQLQuery(sql.toString());
/*  95 */     Iterator<Object[]> ite = sQLQuery.list().iterator();
/*  96 */     int temp = 0;
/*  97 */     CooperativeMedFundCalcDTO dto = new CooperativeMedFundCalcDTO();
/*  98 */     while (ite.hasNext()) {
/*  99 */       temp++;
/* 100 */       Object[] obj = ite.next();
/* 101 */       if (obj[0] != null)
/* 102 */         dto.setEaz088(obj[0].toString()); 
/* 103 */       if (obj[1] != null)
/* 104 */         dto.setEac001(obj[1].toString()); 
/* 105 */       if (obj[2] != null)
/* 106 */         dto.setAac003(obj[2].toString()); 
/* 107 */       if (obj[3] != null)
/* 108 */         dto.setAae135(obj[3].toString()); 
/* 109 */       if (obj[4] != null)
/* 110 */         dto.setAac001(Long.valueOf(obj[4].toString())); 
/* 111 */       if (obj[5] != null)
/* 112 */         dto.setAaz159(Long.valueOf(obj[5].toString())); 
/* 113 */       if (obj[6] != null)
/* 114 */         dto.setAaz157(Long.valueOf(obj[6].toString())); 
/* 115 */       if (obj[7] != null)
/* 116 */         dto.setAaz289(Long.valueOf(obj[7].toString())); 
/* 117 */       if (obj[8] != null)
/* 118 */         dto.setEac132(obj[8].toString()); 
/* 119 */       if (obj[9] != null) {
/* 120 */         dto.setAaz001(Long.valueOf(obj[9].toString()));
/*     */       }
/*     */     } 
/*     */     
/* 124 */     if (temp != 1) {
/* 125 */       throw new AppException("鏍稿畾淇℃伅鏈夎");
/*     */     }
/*     */ 
/*     */     
/* 129 */     if (nd.equals("2014")) {
/* 130 */       Long aae002 = (new SysCal()).getOpym();
/* 131 */       Long begin = Long.valueOf(String.valueOf(nd.trim()) + "01");
/* 132 */       Long end = Long.valueOf(String.valueOf(nd.trim()) + "12");
/* 133 */       Ac45 ac45 = new Ac45();
/* 134 */       ac45.setAaz308(BusinessLogBS.initializeBusEvent(this.aaz002, "AC45"));
/* 135 */       ac45.setAaa121("N20004");
/* 136 */       ac45.setAaz157(dto.getAaz157());
/* 137 */       ac45.setAaz159(dto.getAaz159());
/* 138 */       ac45.setAaz001(dto.getAaz001());
/* 139 */       ac45.setAac001(dto.getAac001());
/* 140 */       ac45.setAae140("25");
/* 141 */       ac45.setAab033("3");
/* 142 */       ac45.setEaa035("2");
/* 143 */       ac45.setEaz133("1");
/* 144 */       ac45.setAaa115("1");
/* 145 */       ac45.setEaz036(begin);
/* 146 */       ac45.setEaz037(end);
/* 147 */       ac45.setEac003(Long.valueOf(12L));
/* 148 */       ac45.setAic020(Double.valueOf(0.0D));
/* 149 */       ac45.setEaa048(Double.valueOf(0.0D));
/* 150 */       Query query1 = sess
/* 151 */         .createQuery("from Aa05 a where a.aaz289=:aaz289  and :begin between a.aae041 and a.aae042");
/* 152 */       query1.setLong("aaz289", dto.getAaz289().longValue());
/* 153 */       query1.setLong("begin", begin.longValue());
/* 154 */       Aa05 aa05 = (Aa05)query1.uniqueResult();
/* 155 */       ac45.setAae020(aa05.getEaa010());
/* 156 */       ac45.setAae021(Double.valueOf(0.0D));
/* 157 */       ac45.setAae022(aa05.getEaa007());
/* 158 */       ac45.setAae023(Double.valueOf(0.0D));
/* 159 */       ac45.setAae024(aa05.getEaa013());
/* 160 */       ac45.setAae025(Double.valueOf(0.0D));
/* 161 */       ac45.setAae026(Double.valueOf(0.0D));
/* 162 */       ac45.setAae027(Double.valueOf(0.0D));
/* 163 */       ac45.setAae028(Double.valueOf(0.0D));
/* 164 */       ac45.setAae029(Double.valueOf(0.0D));
/* 165 */       sess.save(ac45);
/*     */       
/* 167 */       CallableStatement proc = null;
/* 168 */       Long opseno = new Long(OpLogManager.getOpseno());
/*     */       try {
/* 170 */         proc = sess
/* 171 */           .connection()
/* 172 */           .prepareCall(
/* 173 */             "{ call Sbp_Denizenmedicaremgmt.p_HZYLfundAudit(?,?,?,?,?,?) }");
/* 174 */         proc.setLong(1, this.aaz002.longValue());
/* 175 */         proc.setLong(2, opseno.longValue());
/* 176 */         proc.setString(3, "2");
/* 177 */         proc.setString(4, 
/* 178 */             SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 179 */         proc.registerOutParameter(5, 4);
/* 180 */         proc.registerOutParameter(6, 12);
/* 181 */         proc.execute();
/* 182 */         Integer ret = Integer.valueOf(proc.getInt(5));
/* 183 */         String msg = proc.getString(6);
/* 184 */         if (ret.intValue() == -1) {
/* 185 */           throw new AppException(msg);
/*     */         }
/* 187 */         sess.flush();
/* 188 */         Adf2 adf2 = (Adf2)sess.createQuery("from Adf2 a where a.opseno=:opseno").setLong("opseno", opseno.longValue()).uniqueResult();
/* 189 */         String CZ615CTRL = HBUtil.getValueFromTab("aaa005", "aa01", "aaa001='CZ615CTRL'");
/* 190 */         if (CZ615CTRL.equals("1")) {
/* 191 */           String xml = (new RequestMessage()).CZ615(adf2.getEzd001());
/* 192 */           ResponseMessage rms = new ResponseMessage();
/* 193 */           rms.setXml(xml);
/* 194 */           String ezd404 = rms.fromXmlByPayr();
/* 195 */           if (ezd404 == null || ezd404 == "") {
/* 196 */             throw new AppException("鏁版嵁浼犺緭閿欒!");
/*     */           }
/* 198 */           adf2.setEzd404(ezd404);
/* 199 */           sess.update(adf2);
/*     */         }
/*     */       
/* 202 */       } catch (SQLException e) {
/* 203 */         throw new AppException("缂磋垂鏍稿畾澶辫触", e);
/*     */       } finally {
/*     */         try {
/* 206 */           if (proc != null)
/* 207 */             proc.close(); 
/* 208 */         } catch (SQLException ex) {
/* 209 */           throw new AppException("", ex);
/*     */         }
/*     */       
/*     */       } 
/* 213 */     } else if (!nd.equals("2014") && jflx.equals("0")) {
/*     */       
/* 215 */       Long aae002 = (new SysCal()).getOpym();
/* 216 */       Long begin = Long.valueOf(String.valueOf(nd.trim()) + "01");
/* 217 */       Long end = Long.valueOf(String.valueOf(nd.trim()) + "12");
/* 218 */       Ac45 ac45 = new Ac45();
/* 219 */       ac45.setAaz308(BusinessLogBS.initializeBusEvent(this.aaz002, "AC45"));
/* 220 */       ac45.setAaa121("N20004");
/* 221 */       ac45.setAaz157(dto.getAaz157());
/* 222 */       ac45.setAaz159(dto.getAaz159());
/* 223 */       ac45.setAaz001(dto.getAaz001());
/* 224 */       ac45.setAac001(dto.getAac001());
/* 225 */       ac45.setAae140("25");
/* 226 */       ac45.setAab033("3");
/* 227 */       ac45.setEaa035("2");
/* 228 */       ac45.setEaz133("1");
/* 229 */       ac45.setAaa115("1");
/* 230 */       ac45.setEaz036(begin);
/* 231 */       ac45.setEaz037(end);
/* 232 */       ac45.setEac003(Long.valueOf(12L));
/* 233 */       ac45.setAic020(Double.valueOf(0.0D));
/* 234 */       ac45.setEaa048(Double.valueOf(0.0D));
/* 235 */       Query query1 = sess
/* 236 */         .createQuery("from Aa05 a where a.aaz289=:aaz289  and :begin between a.aae041 and a.aae042");
/* 237 */       query1.setLong("aaz289", dto.getAaz289().longValue());
/* 238 */       query1.setLong("begin", begin.longValue());
/* 239 */       Aa05 aa05 = (Aa05)query1.uniqueResult();
/* 240 */       ac45.setAae020(aa05.getEaa010());
/* 241 */       ac45.setAae021(Double.valueOf(0.0D));
/* 242 */       ac45.setAae022(aa05.getEaa007());
/* 243 */       ac45.setAae023(Double.valueOf(0.0D));
/* 244 */       ac45.setAae024(aa05.getEaa013());
/* 245 */       ac45.setAae025(Double.valueOf(0.0D));
/* 246 */       ac45.setAae026(Double.valueOf(0.0D));
/* 247 */       ac45.setAae027(Double.valueOf(0.0D));
/* 248 */       ac45.setAae028(Double.valueOf(0.0D));
/* 249 */       ac45.setAae029(Double.valueOf(0.0D));
/* 250 */       sess.save(ac45);
/*     */       
/* 252 */       CallableStatement proc = null;
/* 253 */       Long opseno = new Long(OpLogManager.getOpseno());
/*     */       try {
/* 255 */         proc = sess
/* 256 */           .connection()
/* 257 */           .prepareCall(
/* 258 */             "{ call Sbp_Denizenmedicaremgmt.p_HZYLfundAudit(?,?,?,?,?,?) }");
/* 259 */         proc.setLong(1, this.aaz002.longValue());
/* 260 */         proc.setLong(2, opseno.longValue());
/* 261 */         proc.setString(3, "2");
/* 262 */         proc.setString(4, 
/* 263 */             SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 264 */         proc.registerOutParameter(5, 4);
/* 265 */         proc.registerOutParameter(6, 12);
/* 266 */         proc.execute();
/* 267 */         Integer ret = Integer.valueOf(proc.getInt(5));
/* 268 */         String msg = proc.getString(6);
/* 269 */         if (ret.intValue() == -1) {
/* 270 */           throw new AppException(msg);
/*     */         }
/* 272 */         sess.flush();
/* 273 */         Adf2 adf2 = (Adf2)sess.createQuery("from Adf2 a where a.opseno=:opseno").setLong("opseno", opseno.longValue()).uniqueResult();
/* 274 */         String CZ615CTRL = HBUtil.getValueFromTab("aaa005", "aa01", "aaa001='CZ615CTRL'");
/* 275 */         if (CZ615CTRL.equals("1")) {
/* 276 */           String xml = (new RequestMessage()).CZ615(adf2.getEzd001());
/* 277 */           ResponseMessage rms = new ResponseMessage();
/* 278 */           rms.setXml(xml);
/* 279 */           String ezd404 = rms.fromXmlByPayr();
/* 280 */           if (ezd404 == null || ezd404 == "") {
/* 281 */             throw new AppException("鏁版嵁浼犺緭閿欒!");
/*     */           }
/* 283 */           adf2.setEzd404(ezd404);
/* 284 */           sess.update(adf2);
/*     */         }
/*     */       
/* 287 */       } catch (SQLException e) {
/* 288 */         throw new AppException("缂磋垂鏍稿畾澶辫触", e);
/*     */       } finally {
/*     */         try {
/* 291 */           if (proc != null)
/* 292 */             proc.close(); 
/* 293 */         } catch (SQLException ex) {
/* 294 */           throw new AppException("", ex);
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
/*     */         }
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
/*     */       }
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
/*     */     }
/* 412 */     else if (!nd.equals("2014") && jflx.equals("1")) {
/* 413 */       Long aae002 = (new SysCal()).getOpym();
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 418 */       Long begin = Long.valueOf(String.valueOf(nd.trim()) + "01");
/* 419 */       Long end = Long.valueOf(String.valueOf(nd.trim()) + "12");
/* 420 */       Ac45 ac45 = new Ac45();
/* 421 */       ac45.setAaz308(BusinessLogBS.initializeBusEvent(this.aaz002, "AC45"));
/* 422 */       ac45.setAaa121("N20004");
/* 423 */       ac45.setAaz157(dto.getAaz157());
/* 424 */       ac45.setAaz159(dto.getAaz159());
/* 425 */       ac45.setAaz001(dto.getAaz001());
/* 426 */       ac45.setAac001(dto.getAac001());
/* 427 */       ac45.setAae140("25");
/* 428 */       ac45.setAab033("3");
/* 429 */       ac45.setEaa035("2");
/* 430 */       ac45.setEaz133("1");
/* 431 */       ac45.setAaa115("1");
/* 432 */       ac45.setEaz036(begin);
/* 433 */       ac45.setEaz037(end);
/* 434 */       ac45.setEac003(Long.valueOf(12L));
/* 435 */       ac45.setAic020(Double.valueOf(0.0D));
/* 436 */       ac45.setEaa048(Double.valueOf(0.0D));
/* 437 */       Query query1 = sess
/* 438 */         .createQuery("from Aa05 a where a.aaz289=:aaz289 and a.aae100='0' and :begin between a.aae041 and a.aae042");
/* 439 */       query1.setLong("aaz289", dto.getAaz289().longValue());
/* 440 */       query1.setLong("begin", begin.longValue());
/* 441 */       Aa05 aa05 = (Aa05)query1.uniqueResult();
/* 442 */       ac45.setAae020(aa05.getEaa010());
/* 443 */       ac45.setAae021(Double.valueOf(0.0D));
/* 444 */       ac45.setAae022(aa05.getEaa007());
/* 445 */       ac45.setAae023(Double.valueOf(0.0D));
/* 446 */       ac45.setAae024(aa05.getEaa013());
/* 447 */       ac45.setAae025(Double.valueOf(0.0D));
/* 448 */       ac45.setAae026(Double.valueOf(0.0D));
/* 449 */       ac45.setAae027(Double.valueOf(0.0D));
/* 450 */       ac45.setAae028(Double.valueOf(0.0D));
/* 451 */       ac45.setAae029(Double.valueOf(0.0D));
/* 452 */       sess.save(ac45);
/*     */       
/* 454 */       Ac20 ac20 = new Ac20();
/* 455 */       Query ac20Query = sess.createQuery("from Ac20 where aac001=:aac001 and aae140='25'");
/* 456 */       ac20Query.setLong("aac001", aac001.longValue());
/* 457 */       List<Ac20> ac20List = ac20Query.list();
/* 458 */       if (ac20List.size() > 0) {
/* 459 */         ac20 = ac20List.get(0);
/*     */       } else {
/* 461 */         throw new AppException("鑾峰彇闄╃鍑洪敊");
/*     */       } 
/* 463 */       Ac43 ac43 = new Ac43();
/* 464 */       CopyIgnoreProperty.copy(ac45, ac43);
/* 465 */       ac43.setAaz223(Long.valueOf(HBUtil.getSequence("SQ_AAZ223").toString()));
/* 466 */       ac43.setEaz058(Long.valueOf(0L));
/* 467 */       ac43.setEaz035(Long.valueOf(HBUtil.getSequence("SQ_EAZ035").toString()));
/* 468 */       ac43.setAaa027(ac20.getAaa027());
/* 469 */       SysCal syscal = new SysCal();
/* 470 */       ac43.setAae002(syscal.getOpym());
/* 471 */       ac43.setAae003(syscal.getOpym());
/* 472 */       ac43.setAaa115("1");
/* 473 */       ac43.setAab033("3");
/* 474 */       ac43.setEac002("0");
/* 475 */       ac43.setAae058(Double.valueOf(ac45.getAae020().doubleValue() + ac45.getAae022().doubleValue()));
/* 476 */       ac43.setAae017("0");
/* 477 */       if (ac20.getEzd001() == null || ac20.getEzd001().equals("")) {
/* 478 */         ac43.setEzd001(ac20.getEzd001());
/*     */       } else {
/* 480 */         ac43.setEzd001("");
/*     */       } 
/* 482 */       ac43.setAae078("0");
/* 483 */       ac43.setAae079(null);
/* 484 */       ac43.setAae300("0");
/* 485 */       ac43.setAaa121("N20008");
/* 486 */       ac43.setEaz137(null);
/* 487 */       ac43.setAaz289(dto.getAaz289());
/* 488 */       ac43.setEzd001("00");
/* 489 */       sess.save(ac43);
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
/*     */   public void audit(Long aaz002) throws AppException {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String checkBank(Long aac001) throws AppException {
/* 510 */     HBSession sess = HBUtil.getHBSession();
/* 511 */     Query query = sess.createQuery("from Ac90 a where a.eac054='2' and a.id.aac001=:aac001 ");
/* 512 */     query.setLong("aac001", aac001.longValue());
/* 513 */     List<Ac90> ac90List = query.list();
/* 514 */     if (ac90List.size() <= 0) {
/* 515 */       return "1";
/*     */     }
/* 517 */     Query queryKc54 = sess.createQuery("from Kc54 a where a.aac001=:aac001 and a.aae145 in ('11','51') and a.eaz050='1' and a.aae100='1' ");
/* 518 */     queryKc54.setLong("aac001", aac001.longValue());
/* 519 */     List<Kc54> kc54List = queryKc54.list();
/* 520 */     if (kc54List.size() <= 0) {
/* 521 */       return "2";
/*     */     }
/* 523 */     return "0";
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\cooperativemedicalcare\bs\HZYLSingleFundCalcBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
