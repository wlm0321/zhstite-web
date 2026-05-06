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
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Ac43;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Ac45;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalorganizationmgmt.entity.Kc54;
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
/*     */ public class HZYLSingleFundCalcSpecialBS
/*     */   extends BSSupport
/*     */ {
/*     */   private Long aaz002;
/*     */   
/*     */   public Long getAaz002() {
/*  45 */     return this.aaz002;
/*     */   }
/*     */   
/*     */   public void setAaz002(Long aaz002) {
/*  49 */     this.aaz002 = aaz002;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public PageQueryData searchPersonInfo(SearchDTO searchDTO) throws AppException {
/*  59 */     String sql = searchDTO.getSearchText();
/*     */     
/*  61 */     CommQueryBS bs = new CommQueryBS();
/*  62 */     return bs.query(sql, "SQL", (Integer.valueOf(searchDTO.getStart()) == null) ? 0 : searchDTO.getStart(), searchDTO.getLimit());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String checkPersonNowCollect(Long aac001, String nd) throws AppException {
/*  71 */     nd = nd.trim();
/*  72 */     HBSession sess = HBUtil.getHBSession();
/*  73 */     Query query = sess.createQuery("from Ac43 a where a.aac001=:aac001 and a.aae140='25' and substr(a.aae003,0,4)=:nd and a.eac002='0' and a.aae017='0' and a.aae078='1' and a.aae022>=0");
/*  74 */     query.setLong("aac001", aac001.longValue());
/*  75 */     query.setString("nd", nd);
/*     */ 
/*     */     
/*  78 */     Query queryac20 = sess.createQuery("from Ac20 a where a.aac001=:aac001 and a.aae140='25' and a.aac031='1' and a.aaz289=2504 ");
/*  79 */     queryac20.setLong("aac001", aac001.longValue());
/*  80 */     List<Ac20> list2 = queryac20.list();
/*     */     
/*  82 */     if (list2.size() != 1)
/*     */     {
/*     */       
/*  85 */       throw new AppException("璇ヤ汉鍛樹笉鏄壒娈婁汉鍛樻垨鑰呭緛鏀舵暟鎹湁璇?);
/*     */     }
/*     */ 
/*     */     
/*  89 */     List<Ac43> list = query.list();
/*     */     
/*  91 */     if (list.size() == 1) {
/*  92 */       return "1";
/*     */     }
/*  94 */     return "0";
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void save(Long aac001, String nd, String jflx) throws AppException {
/* 100 */     HBSession sess = HBUtil.getHBSession();
/* 101 */     StringBuffer sql = new StringBuffer("select c.eaz088,b.eac001,b.aac003,b.aae135,a.aac001, a.aaz159,a.aaz157,a.aaz289,c.eac132,a.aaz001 from ac20 a, ac01 b, acn2 c  where a.aac001 = b.aac001 and a.aac001 = c.aac001(+)  and a.aae140 = '25' and a.aac031 = '1'");
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 106 */     if (aac001 != null && aac001.longValue() != 0L) {
/* 107 */       sql.append(" and a.aac001=");
/* 108 */       sql.append(aac001);
/*     */     } 
/* 110 */     sql.append(" order by c.eaz088, b.aae006");
/*     */     
/* 112 */     SQLQuery sQLQuery = sess.createSQLQuery(sql.toString());
/* 113 */     Iterator<Object[]> ite = sQLQuery.list().iterator();
/* 114 */     int temp = 0;
/* 115 */     CooperativeMedFundCalcDTO dto = new CooperativeMedFundCalcDTO();
/* 116 */     while (ite.hasNext()) {
/* 117 */       temp++;
/* 118 */       Object[] obj = ite.next();
/* 119 */       if (obj[0] != null)
/* 120 */         dto.setEaz088(obj[0].toString()); 
/* 121 */       if (obj[1] != null)
/* 122 */         dto.setEac001(obj[1].toString()); 
/* 123 */       if (obj[2] != null)
/* 124 */         dto.setAac003(obj[2].toString()); 
/* 125 */       if (obj[3] != null)
/* 126 */         dto.setAae135(obj[3].toString()); 
/* 127 */       if (obj[4] != null)
/* 128 */         dto.setAac001(Long.valueOf(obj[4].toString())); 
/* 129 */       if (obj[5] != null)
/* 130 */         dto.setAaz159(Long.valueOf(obj[5].toString())); 
/* 131 */       if (obj[6] != null)
/* 132 */         dto.setAaz157(Long.valueOf(obj[6].toString())); 
/* 133 */       if (obj[7] != null)
/* 134 */         dto.setAaz289(Long.valueOf(obj[7].toString())); 
/* 135 */       if (obj[8] != null)
/* 136 */         dto.setEac132(obj[8].toString()); 
/* 137 */       if (obj[9] != null) {
/* 138 */         dto.setAaz001(Long.valueOf(obj[9].toString()));
/*     */       }
/*     */     } 
/*     */     
/* 142 */     if (temp != 1) {
/* 143 */       throw new AppException("鏍稿畾淇℃伅鏈夎");
/*     */     }
/*     */ 
/*     */     
/* 147 */     if (nd.equals("2014")) {
/* 148 */       Long aae002 = (new SysCal()).getOpym();
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 153 */       Long begin = Long.valueOf(String.valueOf(nd.trim()) + "01");
/* 154 */       Long end = Long.valueOf(String.valueOf(nd.trim()) + "12");
/* 155 */       Ac45 ac45 = new Ac45();
/* 156 */       ac45.setAaz308(BusinessLogBS.initializeBusEvent(this.aaz002, "AC45"));
/* 157 */       ac45.setAaa121("N20004");
/* 158 */       ac45.setAaz157(dto.getAaz157());
/* 159 */       ac45.setAaz159(dto.getAaz159());
/* 160 */       ac45.setAaz001(dto.getAaz001());
/* 161 */       ac45.setAac001(dto.getAac001());
/* 162 */       ac45.setAae140("25");
/* 163 */       ac45.setAab033("3");
/* 164 */       ac45.setEaa035("2");
/* 165 */       ac45.setEaz133("1");
/* 166 */       ac45.setAaa115("1");
/* 167 */       ac45.setEaz036(begin);
/* 168 */       ac45.setEaz037(end);
/* 169 */       ac45.setEac003(Long.valueOf(12L));
/* 170 */       ac45.setAic020(Double.valueOf(0.0D));
/* 171 */       ac45.setEaa048(Double.valueOf(0.0D));
/* 172 */       Query query1 = sess
/* 173 */         .createQuery("from Aa05 a where a.aaz289=:aaz289 and a.aae100='1' and :begin between a.aae041 and a.aae042");
/* 174 */       query1.setLong("aaz289", dto.getAaz289().longValue());
/* 175 */       query1.setLong("begin", begin.longValue());
/* 176 */       Aa05 aa05 = (Aa05)query1.uniqueResult();
/* 177 */       ac45.setAae020(aa05.getEaa010());
/* 178 */       ac45.setAae021(Double.valueOf(0.0D));
/* 179 */       ac45.setAae022(aa05.getEaa007());
/* 180 */       ac45.setAae023(Double.valueOf(0.0D));
/* 181 */       ac45.setAae024(aa05.getEaa013());
/* 182 */       ac45.setAae025(Double.valueOf(0.0D));
/* 183 */       ac45.setAae026(Double.valueOf(0.0D));
/* 184 */       ac45.setAae027(Double.valueOf(0.0D));
/* 185 */       ac45.setAae028(Double.valueOf(0.0D));
/* 186 */       ac45.setAae029(Double.valueOf(0.0D));
/* 187 */       sess.save(ac45);
/*     */     
/*     */     }
/* 190 */     else if (!nd.equals("2014")) {
/*     */ 
/*     */       
/* 193 */       Long aae002 = (new SysCal()).getOpym();
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 198 */       Long begin = Long.valueOf(String.valueOf(nd.trim()) + "01");
/* 199 */       Long end = Long.valueOf(String.valueOf(nd.trim()) + "12");
/* 200 */       Ac45 ac45 = new Ac45();
/* 201 */       ac45.setAaz308(BusinessLogBS.initializeBusEvent(this.aaz002, "AC45"));
/* 202 */       ac45.setAaa121("N20004");
/* 203 */       ac45.setAaz157(dto.getAaz157());
/* 204 */       ac45.setAaz159(dto.getAaz159());
/* 205 */       ac45.setAaz001(dto.getAaz001());
/* 206 */       ac45.setAac001(dto.getAac001());
/* 207 */       ac45.setAae140("25");
/* 208 */       ac45.setAab033("3");
/* 209 */       ac45.setEaa035("2");
/* 210 */       ac45.setEaz133("1");
/* 211 */       ac45.setAaa115("1");
/* 212 */       ac45.setEaz036(begin);
/* 213 */       ac45.setEaz037(end);
/* 214 */       ac45.setEac003(Long.valueOf(12L));
/* 215 */       ac45.setAic020(Double.valueOf(0.0D));
/* 216 */       ac45.setEaa048(Double.valueOf(0.0D));
/* 217 */       Query query1 = sess
/* 218 */         .createQuery("from Aa05 a where a.aaz289=:aaz289 and :begin between a.aae041 and a.aae042");
/* 219 */       query1.setLong("aaz289", dto.getAaz289().longValue());
/* 220 */       query1.setLong("begin", begin.longValue());
/* 221 */       Aa05 aa05 = (Aa05)query1.uniqueResult();
/* 222 */       ac45.setAae020(aa05.getEaa010());
/* 223 */       ac45.setAae021(Double.valueOf(0.0D));
/* 224 */       ac45.setAae022(aa05.getEaa007());
/* 225 */       ac45.setAae023(Double.valueOf(0.0D));
/* 226 */       ac45.setAae024(aa05.getEaa013());
/* 227 */       ac45.setAae025(Double.valueOf(0.0D));
/* 228 */       ac45.setAae026(Double.valueOf(0.0D));
/* 229 */       ac45.setAae027(Double.valueOf(0.0D));
/* 230 */       ac45.setAae028(Double.valueOf(0.0D));
/* 231 */       ac45.setAae029(Double.valueOf(0.0D));
/* 232 */       sess.save(ac45);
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
/*     */   public void audit(Long aaz002) throws AppException {
/* 313 */     HBSession sess = HBUtil.getHBSession();
/* 314 */     CallableStatement proc = null;
/* 315 */     Long opseno = new Long(OpLogManager.getOpseno());
/*     */     try {
/* 317 */       proc = sess
/* 318 */         .connection()
/* 319 */         .prepareCall(
/* 320 */           "{ call Sbp_Denizenmedicaremgmt.p_HZYLfundAudit(?,?,?,?,?,?) }");
/* 321 */       proc.setLong(1, aaz002.longValue());
/* 322 */       proc.setLong(2, opseno.longValue());
/* 323 */       proc.setString(3, "2");
/* 324 */       proc.setString(4, 
/* 325 */           SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 326 */       proc.registerOutParameter(5, 4);
/* 327 */       proc.registerOutParameter(6, 12);
/* 328 */       proc.execute();
/* 329 */       Integer ret = Integer.valueOf(proc.getInt(5));
/* 330 */       String msg = proc.getString(6);
/* 331 */       if (ret.intValue() == -1) {
/* 332 */         throw new AppException(msg);
/*     */       }
/* 334 */       sess.flush();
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
/* 351 */     catch (SQLException e) {
/* 352 */       throw new AppException("缂磋垂鏍稿畾澶辫触", e);
/*     */     } finally {
/*     */       try {
/* 355 */         if (proc != null)
/* 356 */           proc.close(); 
/* 357 */       } catch (SQLException ex) {
/* 358 */         throw new AppException("", ex);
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
/*     */   public String checkBank(Long aac001) throws AppException {
/* 371 */     HBSession sess = HBUtil.getHBSession();
/* 372 */     Query query = sess.createQuery("from Ac90 a where a.eac054='2' and a.id.aac001=:aac001 ");
/* 373 */     query.setLong("aac001", aac001.longValue());
/* 374 */     List<Ac90> ac90List = query.list();
/* 375 */     if (ac90List.size() <= 0) {
/* 376 */       return "1";
/*     */     }
/* 378 */     Query queryKc54 = sess.createQuery("from Kc54 a where a.aac001=:aac001 and a.aae145 in ('11','51') and a.eaz050='1' and a.aae100='1' ");
/* 379 */     queryKc54.setLong("aac001", aac001.longValue());
/* 380 */     List<Kc54> kc54List = queryKc54.list();
/* 381 */     if (kc54List.size() <= 0) {
/* 382 */       return "2";
/*     */     }
/* 384 */     return "0";
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\cooperativemedicalcare\bs\HZYLSingleFundCalcSpecialBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
