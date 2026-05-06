/*     */ package WEB.com.insigma.siis.local.business.fundcollect.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.business.common.entity.Aa50;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Ab10;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Ac13;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Ac14;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Ac43;
/*     */ import com.insigma.siis.local.module.fundcollection.doublelowback.DoubleLowBackDTO;
/*     */ import com.insigma.siis.local.module.fundcollection.doublelowback.QueryDTO;
/*     */ import com.insigma.siis.local.module.fundcollection.doublelowback.QueryItem;
/*     */ import com.insigma.siis.local.util.CopyEventBeanExtends;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.sql.CallableStatement;
/*     */ import java.sql.SQLException;
/*     */ import java.util.ArrayList;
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
/*     */ public class DoubleLowBackBS
/*     */   extends BSSupport
/*     */ {
/*     */   public int check(Long aac001) throws AppException {
/*  38 */     HBSession sess = HBUtil.getHBSession();
/*  39 */     Query query = sess.createQuery("from SbdsUserlog a where a.aac001=:aac001 and a.eae024='0' and a.functionid='1ec113480bbc419c65b2e1095e461425'").setLong("aac001", aac001.longValue());
/*  40 */     return query.list().size();
/*     */   }
/*     */   
/*     */   public QueryDTO getAb10Info(Long aac001, Long aae041, Long aae042, String ezd001, Long aaz001, String aae140) throws AppException {
/*  44 */     HBSession sess = HBUtil.getHBSession();
/*  45 */     QueryDTO dto = new QueryDTO();
/*  46 */     String sql = " Select aa.*,c.aab001,d.aab004 From (select distinct a.*  from ab10 a, ac43 b,ab01 c where a.aaa121 = 'A20098'  and b.aae140 = '10'  and a.aaa121 = b.aaa121  and a.eaz035 = b.eaz035  and a.aac001 = b.aac001  and a.aaz001 = c.aaz001  and a.aae002 between " + 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*  54 */       aae041 + " and " + aae042;
/*     */     
/*  56 */     if (aac001.longValue() != 0L && aac001 != null)
/*     */     {
/*  58 */       sql = String.valueOf(sql) + " and a.aac001=" + aac001;
/*     */     }
/*  60 */     if (!"".equalsIgnoreCase(ezd001) && ezd001 != null)
/*     */     {
/*  62 */       sql = String.valueOf(sql) + " and a.ezd001='" + ezd001 + "'";
/*     */     }
/*  64 */     if (aaz001.longValue() != 0L && aaz001 != null)
/*     */     {
/*  66 */       sql = String.valueOf(sql) + " and a.aaz001=" + aaz001;
/*     */     }
/*     */     
/*  69 */     sql = String.valueOf(sql) + " order by a.aae002 desc ) aa,ab01 c,ae10 d Where aa.aaz001=c.aaz001 And aa.aaz001=d.aaz001";
/*     */ 
/*     */     
/*  72 */     List<QueryItem> list = new ArrayList<QueryItem>();
/*     */     
/*  74 */     CommonQueryBS ab10Query = new CommonQueryBS();
/*  75 */     ab10Query.setConnection(sess.connection());
/*  76 */     ab10Query.setQuerySQL(sql);
/*  77 */     Vector<?> vector = ab10Query.query();
/*  78 */     Iterator<?> iterator = vector.iterator();
/*  79 */     while (iterator.hasNext()) {
/*     */       
/*  81 */       HashMap tmp = (HashMap)iterator.next();
/*     */       
/*  83 */       QueryItem it = new QueryItem();
/*     */       
/*  85 */       if (tmp.get("aae002") != null) {
/*  86 */         it.setAae002(Long.valueOf(tmp.get("aae002").toString()));
/*     */       }
/*  88 */       if (tmp.get("aae140") != null) {
/*  89 */         it.setAae140(tmp.get("aae140").toString());
/*     */       }
/*  91 */       if (tmp.get("aae020") != null) {
/*  92 */         it.setAae020(Double.valueOf(tmp.get("aae020").toString()));
/*     */       }
/*  94 */       if (tmp.get("aae022") != null) {
/*  95 */         it.setAae022(Double.valueOf(tmp.get("aae022").toString()));
/*     */       }
/*  97 */       if (tmp.get("aae024") != null) {
/*  98 */         it.setAae024(Double.valueOf(tmp.get("aae024").toString()));
/*     */       }
/* 100 */       if (tmp.get("ezd001") != null) {
/* 101 */         it.setEzd001(tmp.get("ezd001").toString());
/*     */       }
/* 103 */       if (tmp.get("aae078") != null) {
/* 104 */         it.setAae078(tmp.get("aae078").toString());
/*     */       }
/* 106 */       if (tmp.get("eaz035") != null) {
/* 107 */         it.setEaz035(Long.valueOf(tmp.get("eaz035").toString()));
/*     */       }
/* 109 */       if (tmp.get("eaz058") != null) {
/* 110 */         it.setEaz058(Long.valueOf(tmp.get("eaz058").toString()));
/*     */       }
/* 112 */       if (tmp.get("aab001") != null) {
/* 113 */         it.setAab001(tmp.get("aab001").toString());
/*     */       }
/* 115 */       if (tmp.get("aab004") != null) {
/* 116 */         it.setAab004(tmp.get("aab004").toString());
/*     */       }
/* 118 */       list.add(it);
/*     */     } 
/*     */ 
/*     */     
/* 122 */     dto.setItemList(list);
/*     */     
/* 124 */     return dto;
/*     */   }
/*     */   
/*     */   public QueryDTO getAc43Info(Long eaz035) throws AppException {
/* 128 */     HBSession sess = HBUtil.getHBSession();
/* 129 */     QueryDTO dto = new QueryDTO();
/* 130 */     String sql = " select distinct b.*  from ab10 a, ac43 b  where a.aaa121 = 'A20098'  and b.aae140 = '10'  and a.aaa121 = b.aaa121  and a.eaz035 = b.eaz035  and a.aac001 = b.aac001 ";
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 139 */     if (eaz035.longValue() != 0L && eaz035 != null)
/*     */     {
/* 141 */       sql = String.valueOf(sql) + " and a.eaz035=" + eaz035;
/*     */     }
/*     */     
/* 144 */     sql = String.valueOf(sql) + " order by b.aae003 desc";
/*     */     
/* 146 */     CommonQueryBS query = new CommonQueryBS();
/* 147 */     query.setConnection(sess.connection());
/* 148 */     query.setQuerySQL(sql);
/* 149 */     Vector<?> vector = query.query();
/* 150 */     Iterator<?> iterator = vector.iterator();
/* 151 */     List<Ac43> ac43List = new ArrayList<Ac43>();
/* 152 */     while (iterator.hasNext()) {
/*     */       
/* 154 */       HashMap tmp = (HashMap)iterator.next();
/*     */       
/* 156 */       Ac43 ac43 = new Ac43();
/*     */       
/* 158 */       if (tmp.get("aae002") != null) {
/* 159 */         ac43.setAae002(Long.valueOf(tmp.get("aae002").toString()));
/*     */       }
/* 161 */       if (tmp.get("aae003") != null) {
/* 162 */         ac43.setAae003(Long.valueOf(tmp.get("aae003").toString()));
/*     */       }
/* 164 */       if (tmp.get("aae140") != null) {
/* 165 */         ac43.setAae140(tmp.get("aae140").toString());
/*     */       }
/* 167 */       if (tmp.get("aae058") != null) {
/* 168 */         ac43.setAae058(Double.valueOf(tmp.get("aae058").toString()));
/*     */       }
/* 170 */       if (tmp.get("aae020") != null) {
/* 171 */         ac43.setAae020(Double.valueOf(tmp.get("aae020").toString()));
/*     */       }
/* 173 */       if (tmp.get("aae022") != null) {
/* 174 */         ac43.setAae022(Double.valueOf(tmp.get("aae022").toString()));
/*     */       }
/* 176 */       if (tmp.get("aae024") != null) {
/* 177 */         ac43.setAae024(Double.valueOf(tmp.get("aae024").toString()));
/*     */       }
/* 179 */       if (tmp.get("ezd001") != null) {
/* 180 */         ac43.setEzd001(tmp.get("ezd001").toString());
/*     */       }
/* 182 */       if (tmp.get("aae078") != null) {
/* 183 */         ac43.setAae078(tmp.get("aae078").toString());
/*     */       }
/* 185 */       if (tmp.get("eaz035") != null) {
/* 186 */         ac43.setEaz035(Long.valueOf(tmp.get("eaz035").toString()));
/*     */       }
/*     */ 
/*     */       
/* 190 */       ac43List.add(ac43);
/*     */     } 
/* 192 */     dto.setAc43List(ac43List);
/*     */     
/* 194 */     return dto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void save(DoubleLowBackDTO dto) throws AppException {
/* 203 */     HBSession sess = HBUtil.getHBSession();
/* 204 */     if (dto.getAb10Data() != null && dto.getAb10Data() != "") {
/* 205 */       Ac13 ac13 = new Ac13();
/* 206 */       CopyEventBeanExtends.copy(dto, ac13);
/* 207 */       sess.save(ac13);
/* 208 */       JSONArray jList = JSONArray.fromObject(dto.getAb10Data());
/* 209 */       for (int i = 0; i < jList.size(); i++) {
/*     */         
/* 211 */         JSONObject jObj = jList.getJSONObject(i);
/* 212 */         boolean checked = jObj.getBoolean("check");
/* 213 */         if (checked) {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 221 */           Long eaz058 = Long.valueOf(jObj.getLong("eaz058"));
/* 222 */           Query ab10Query = sess.createQuery(" from Ab10 where eaz058=:eaz058");
/* 223 */           ab10Query.setLong("eaz058", eaz058.longValue());
/* 224 */           List<Ab10> ab10List = ab10Query.list();
/* 225 */           if (ab10List.size() > 0) {
/* 226 */             Query ac43Query = sess.createQuery("from Ac43 where eaz035=:eaz035");
/* 227 */             ac43Query.setLong("eaz035", ((Ab10)ab10List.get(0)).getEaz035().longValue());
/* 228 */             List<Ac43> ac43List = ac43Query.list();
/* 229 */             if (ac43List.size() > 0) {
/* 230 */               for (int j = 0; j < ac43List.size(); j++) {
/* 231 */                 Ac14 ac14 = new Ac14();
/* 232 */                 ac14.setAaz223(((Ac43)ac43List.get(j)).getAaz223());
/* 233 */                 ac14.setAaz308(ac13.getAaz308());
/* 234 */                 ac14.setEaz039(Long.valueOf(HBUtil.getSequence("SQ_EAZ039")));
/* 235 */                 sess.save(ac14);
/*     */               } 
/*     */             } else {
/* 238 */               throw new AppException("娌℃湁瀵瑰簲鐨勭即璐硅褰?);
/*     */             } 
/*     */           } else {
/* 241 */             throw new AppException("鍦ㄧ即璐圭粨绠楀崟涓病鏈夎璁板綍");
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/* 249 */     HBSession session = HBUtil.getHBSession();
/*     */     
/* 251 */     Aa50 aa50 = null;
/* 252 */     SysCal syscal = new SysCal();
/*     */ 
/*     */     
/* 255 */     Query aa50Query = session.createQuery("from Aa50 where aaz002=:aaz002");
/* 256 */     aa50Query.setLong("aaz002", aaz002.longValue());
/* 257 */     List<Aa50> aa50List = aa50Query.list();
/* 258 */     if (aa50List.size() > 0) {
/* 259 */       aa50 = aa50List.get(0);
/*     */     } else {
/* 261 */       throw new AppException("鑾峰彇涓氬姟鏃ュ織鍑洪敊");
/*     */     } 
/*     */     
/* 264 */     Ac13 ac13 = (Ac13)session.load(Ac13.class, aa50.getAaz308());
/* 265 */     CallableStatement proc = null;
/*     */     try {
/* 267 */       proc = session
/* 268 */         .connection()
/* 269 */         .prepareCall(
/* 270 */           "{ call Sbp_Fundcollect.P_DOUBLELOWBACK(?,?,?,?,?,?,?,?,?) }");
/* 271 */       proc.setLong(1, aa50.getAaz308().longValue());
/* 272 */       proc.setLong(2, syscal.getOpym().longValue());
/* 273 */       proc.setString(3, "A20022");
/* 274 */       proc.setString(4, ac13.getAab033());
/* 275 */       proc.setString(5, ac13.getEaa035());
/* 276 */       proc.setString(6, ac13.getEaz133());
/* 277 */       proc.setString(7, 
/* 278 */           SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 279 */       proc.registerOutParameter(8, 4);
/* 280 */       proc.registerOutParameter(9, 12);
/* 281 */       proc.execute();
/* 282 */       Integer ret = Integer.valueOf(proc.getInt(8));
/* 283 */       String msg = proc.getString(9);
/*     */       
/* 285 */       System.out.println("ret " + ret + " msg " + msg);
/* 286 */       if (ret.intValue() == -1) {
/* 287 */         throw new AppException(msg);
/*     */       }
/* 289 */       session.flush();
/* 290 */     } catch (SQLException e) {
/* 291 */       throw new AppException("閫€璐瑰け璐?, e);
/*     */     } finally {
/*     */       try {
/* 294 */         if (proc != null)
/* 295 */           proc.close(); 
/* 296 */       } catch (SQLException ex) {
/* 297 */         throw new AppException("", ex);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\fundcollect\bs\DoubleLowBackBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
