/*     */ package WEB.com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.entity.Kc34;
/*     */ import com.insigma.siis.local.module.medicalmgmt.lxporescue.LxpoRescueDTO;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.math.BigDecimal;
/*     */ import java.sql.CallableStatement;
/*     */ import java.sql.Connection;
/*     */ import java.util.ArrayList;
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
/*     */ public class LxpoRescueBS
/*     */   extends BSSupport
/*     */ {
/*     */   public List<LxpoRescueDTO> getlxpoInfo(LxpoRescueDTO dto) throws AppException {
/*     */     List<Object[]> it;
/*  36 */     HBSession sess = HBUtil.getHBSession();
/*  37 */     String sql = "select distinct(select b.aac001 from ac01 b where b.aac001 = a.aac001) as aac001,(select b.aac003 from ac01 b where b.aac001 = a.aac001) as aac003,(select b.eac001 from ac01 b where b.aac001 = a.aac001) as eac001,(select b.aae135 from ac01 b where b.aac001 = a.aac001) as aae135,(select nvl(sum(c.ekb065),0) from kc25 c where c.aac001 = a.aac001 and c.aae140 = '20' and c.ake010>='" + 
/*     */ 
/*     */ 
/*     */       
/*  41 */       dto.getAae036bg() + "' and c.ake010<='" + dto.getAae036ed() + "') as ekb065," + 
/*  42 */       "(select d.aab004 from ae10 d where d.aaz001 = a.aaz001) as aab004," + 
/*  43 */       "(select d.aaz001 from ae10 d where d.aaz001 = a.aaz001) as aaz001," + 
/*  44 */       "to_char(a.aae036,'yyyy-mm-dd hh24:mm:ss') aae036,a.aae011,(select to_char(e.aae036,'yyyy-mm-dd hh24:mm:ss') from kc34 e where e.aac001 = a.aac001 and to_char(e.aae036,'yyyy')=" + dto.getEke054() + "+1)  jbsj " + 
/*  45 */       "from ac25 a,ac01 b,kc25 c,ae10 d where a.aac001 = b.aac001 and a.aac001 = c.aac001 and a.aaz001 = d.aaz001 and a.aae140 = '20' and a.aaz001 in (77242, 77241, 106641)";
/*     */ 
/*     */ 
/*     */     
/*  49 */     if (dto.getEac001() != null && !"".equals(dto.getEac001())) {
/*  50 */       sql = String.valueOf(sql) + " and b.eac001='" + dto.getEac001() + "' ";
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  58 */     if (dto.getAae036bg() != null && !"".equals(dto.getAae036bg())) {
/*  59 */       sql = String.valueOf(sql) + " and c.ake010>='" + dto.getAae036bg() + "' ";
/*     */     }
/*  61 */     if (dto.getAae036ed() != null && !"".equals(dto.getAae036ed())) {
/*  62 */       sql = String.valueOf(sql) + " and c.ake010<='" + dto.getAae036ed() + "' ";
/*     */     }
/*     */     
/*     */     try {
/*  66 */       it = sess.createSQLQuery(sql).list();
/*  67 */     } catch (Exception e) {
/*  68 */       if (e instanceof AppException) {
/*  69 */         throw (AppException)e;
/*     */       }
/*  71 */       throw new AppException("鏌ヨ寮傚父,璇锋煡鐪嬫槸鍚︽湁鐢熸垚鏁版嵁!", e);
/*     */     } 
/*     */     
/*  74 */     List<LxpoRescueDTO> lists = new ArrayList<LxpoRescueDTO>();
/*  75 */     if (it.size() > 0) {
/*  76 */       for (int i = 0; i < it.size(); i++) {
/*  77 */         Object[] obj = it.get(i);
/*  78 */         if (obj != null) {
/*  79 */           LxpoRescueDTO lxdto = new LxpoRescueDTO();
/*  80 */           lxdto.setAac001(Long.valueOf(obj[0].toString()));
/*  81 */           lxdto.setAac003((String)obj[1]);
/*  82 */           lxdto.setEac001((String)obj[2]);
/*  83 */           lxdto.setAae135((String)obj[3]);
/*  84 */           lxdto.setEkb065(new Double(obj[4].toString()));
/*  85 */           if ((new Double(obj[4].toString())).doubleValue() <= 2000.0D) {
/*  86 */             lxdto.setEke032(Double.valueOf(0.0D));
/*  87 */           } else if ((new Double(obj[4].toString())).doubleValue() > 2000.0D && (new Double(obj[4].toString())).doubleValue() <= 20000.0D) {
/*  88 */             BigDecimal bg = new BigDecimal(((new Double(obj[4].toString())).doubleValue() - 2000.0D) * 0.6D);
/*  89 */             double bg1 = bg.setScale(2, 4).doubleValue();
/*  90 */             lxdto.setEke032(Double.valueOf(bg1));
/*     */           } else {
/*  92 */             BigDecimal bg = new BigDecimal(((new Double(obj[4].toString())).doubleValue() - 20000.0D) * 0.8D + 10800.0D);
/*  93 */             double bg2 = bg.setScale(2, 4).doubleValue();
/*  94 */             lxdto.setEke032(Double.valueOf(bg2));
/*     */           } 
/*  96 */           lxdto.setAab004((String)obj[5]);
/*  97 */           lxdto.setAaz001(Long.valueOf(obj[6].toString()));
/*  98 */           lxdto.setAae036(DateUtil.parseDateTime((String)obj[7]));
/*  99 */           lxdto.setAae011((String)obj[8]);
/* 100 */           lxdto.setJbsj((String)obj[9]);
/* 101 */           lxdto.setAaz216(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ216"))));
/* 102 */           if (lxdto.getEke032().doubleValue() != 0.0D)
/*     */           {
/* 104 */             lists.add(lxdto);
/*     */           }
/*     */         } 
/*     */       } 
/*     */     }
/* 109 */     return lists;
/*     */   }
/*     */   public List<LxpoRescueDTO> getlxpoInfosh(LxpoRescueDTO dto) throws AppException {
/* 112 */     HBSession sess = HBUtil.getHBSession();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 137 */     String sql = "select distinct decode(e.aae016,0,'鏈鏍?,1,'澶嶆牳閫氳繃',2,'澶嶆牳鏈€氳繃',3,'璐㈠姟閫€鍥?,'鏈鏍?) as aae016, e.aac001, (select b.aac003 from ac01 b where b.aac001 = e.aac001) as aac003, (select b.eac001 from ac01 b where b.aac001 = e.aac001) as eac001, (select b.aae135 from ac01 b where b.aac001 = e.aac001) as aae135, e.ekb065, e.eke032, (select d.aab004 from ae10 d where d.aaz001 = a.aaz001) as aab004, e.aaz001, to_char(e.aae036, 'yyyy-mm-dd hh24:mm:ss') aae036, e.aae011, e.aaz216, decode(f.eaz050,1,'缁戝畾',2,'鑷畾涔?,'鑷畾涔?), decode(aae008,null,eaz049,(select eaz073 from ab52 where aae008 = f.aae008)) eaz049, f.aae010, f.aae009, e.aaz002 from ac25 a, ac01 b, kc25 c, ae10 d, kc34 e,kc54 f where a.aac001 = b.aac001 and a.aac001 = c.aac001 and a.aaz001 = d.aaz001 and a.aac001 = f.aac001 and a.aac001 = e.aac001  and a.aae140 = '20' and f.aae100 = '1' and f.eaz050 = '2' and a.aaz001 in (77242, 77241, 106641) ";
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 157 */     if (dto.getEac001() != null && !"".equals(dto.getEac001())) {
/* 158 */       sql = String.valueOf(sql) + " and b.eac001='" + dto.getEac001() + "' ";
/*     */     }
/* 160 */     if (!"".equals(dto.getAae016()) && !"null".equals(dto.getAae016())) {
/* 161 */       sql = String.valueOf(sql) + " and e.aae016='" + dto.getAae016() + "' ";
/*     */     }
/* 163 */     if (dto.getAae036bg() != null && !"".equals(dto.getAae036bg())) {
/* 164 */       sql = String.valueOf(sql) + " and c.ake010>='" + dto.getAae036bg() + "' ";
/*     */     }
/* 166 */     if (dto.getAae036ed() != null && !"".equals(dto.getAae036ed())) {
/* 167 */       sql = String.valueOf(sql) + " and c.ake010<='" + dto.getAae036ed() + "' ";
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 203 */     List<Object[]> it = sess.createSQLQuery(sql).list();
/* 204 */     List<LxpoRescueDTO> lists = new ArrayList<LxpoRescueDTO>();
/* 205 */     if (it.size() > 0) {
/* 206 */       for (int i = 0; i < it.size(); i++) {
/* 207 */         Object[] obj = it.get(i);
/* 208 */         if (obj != null) {
/* 209 */           LxpoRescueDTO lxdto = new LxpoRescueDTO();
/* 210 */           lxdto.setAae016((String)obj[0]);
/* 211 */           lxdto.setAac001(Long.valueOf(obj[1].toString()));
/* 212 */           lxdto.setAac003((String)obj[2]);
/* 213 */           lxdto.setEac001((String)obj[3]);
/* 214 */           lxdto.setAae135((String)obj[4]);
/* 215 */           lxdto.setEkb065(new Double(obj[5].toString()));
/* 216 */           lxdto.setEke032(new Double(obj[6].toString()));
/* 217 */           lxdto.setAab004((String)obj[7]);
/* 218 */           lxdto.setAaz001(Long.valueOf(obj[8].toString()));
/* 219 */           lxdto.setAae036(DateUtil.parseDateTime((String)obj[9]));
/* 220 */           lxdto.setAae011((String)obj[10]);
/* 221 */           lxdto.setAaz216(Long.valueOf(obj[11].toString()));
/* 222 */           lxdto.setEaz050((String)obj[12]);
/* 223 */           lxdto.setEaz049((String)obj[13]);
/* 224 */           lxdto.setAae010((String)obj[14]);
/* 225 */           lxdto.setAae009((String)obj[15]);
/* 226 */           lxdto.setAaz002(Long.valueOf(obj[16].toString()));
/* 227 */           lists.add(lxdto);
/*     */         } 
/*     */       } 
/*     */     }
/* 231 */     return lists;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void save(LxpoRescueDTO dto) throws AppException {
/* 240 */     HBSession session = HBUtil.getHBSession();
/* 241 */     StringBuffer sql = new StringBuffer();
/* 242 */     sql.append("from Kc34 a where to_char(a.aae036,'yyyy')=" + dto.getEke054() + "+1");
/* 243 */     Query query = session.createQuery(sql.toString());
/* 244 */     List<?> queryList = query.list();
/* 245 */     if (queryList.size() > 0) {
/* 246 */       throw new AppException("宸插仛杩? + dto.getEke054() + "骞村害鐨勪笟鍔?\n璇峰洖閫€鍚庨噸鍋?");
/*     */     }
/* 248 */     JSONArray jList = JSONArray.fromObject(dto.getGridData());
/* 249 */     for (int i = 0; i < jList.size(); i++) {
/* 250 */       JSONObject jObj = jList.getJSONObject(i);
/* 251 */       Kc34 kc34 = new Kc34();
/* 252 */       Long aaz002 = null;
/* 253 */       aaz002 = BusinessLogBS.initializeBusLog("K10073", "2");
/* 254 */       kc34.setAaz216(Long.valueOf(jObj.getLong("aaz216")));
/* 255 */       kc34.setAac001(Long.valueOf(jObj.getLong("aac001")));
/* 256 */       kc34.setEke032(Double.valueOf(jObj.getDouble("eke032")));
/* 257 */       kc34.setEke027(Double.valueOf(9.999999999999998E13D));
/* 258 */       kc34.setEkb065(Double.valueOf(jObj.getDouble("ekb065")));
/* 259 */       kc34.setAae013(jObj.getString("aae013"));
/* 260 */       kc34.setEke084(dto.getEke084());
/* 261 */       kc34.setLx(jObj.getString("lx"));
/* 262 */       kc34.setAae036(HBUtil.getSysdate());
/*     */       
/* 264 */       kc34.setAae011(jObj.getString("aae011"));
/* 265 */       kc34.setAae016("0");
/* 266 */       kc34.setEke054(dto.getEke054());
/*     */ 
/*     */       
/* 269 */       kc34.setAaz001(Long.valueOf(jObj.getLong("aaz001")));
/* 270 */       kc34.setAaz002(aaz002);
/* 271 */       session.save(kc34);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit(Long aaz216, Long aaz002, String aae016) throws AppException {
/* 280 */     HBSession sess = HBUtil.getHBSession();
/* 281 */     Kc34 kc34 = (Kc34)sess.get(Kc34.class, aaz216);
/* 282 */     kc34.setAae016(aae016);
/* 283 */     kc34.setAae014(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 284 */     kc34.setAae015(HBUtil.getSysdate());
/* 285 */     sess.update(kc34);
/* 286 */     Connection conn = HBUtil.getHBSession().connection();
/*     */     try {
/* 288 */       sess.flush();
/* 289 */       CallableStatement proc = conn.prepareCall("{ call TEST_ZHANG.P_FUNDPAY(?,?,?,?,?) }");
/* 290 */       proc.setLong(1, aaz216.longValue());
/* 291 */       proc.setLong(2, aaz002.longValue());
/* 292 */       proc.registerOutParameter(3, 4);
/* 293 */       proc.registerOutParameter(4, 4);
/* 294 */       proc.registerOutParameter(5, 12);
/* 295 */       proc.execute();
/* 296 */       Integer retcode = Integer.valueOf(proc.getInt(4));
/* 297 */       String errmsg = proc.getString(5);
/* 298 */       if (retcode.intValue() != 0) {
/* 299 */         throw new AppException(errmsg);
/*     */       }
/* 301 */       conn.commit();
/* 302 */     } catch (Exception e) {
/* 303 */       if (e instanceof AppException) {
/* 304 */         throw (AppException)e;
/*     */       }
/* 306 */       throw new AppException("鍙戞斁璐㈠姟澶辫触", e);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\medicalbenefitapplymgmt\bs\LxpoRescueBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
