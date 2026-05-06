/*     */ package WEB.com.insigma.siis.local.business.cooperativemedicalcare.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.FinanacePayAssistantDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.FinancePayDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.FinancePayItemDTO;
/*     */ import com.insigma.siis.local.business.common.entity.Aa50;
/*     */ import com.insigma.siis.local.business.common.entity.Ab01;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.business.common.entity.Ae10;
/*     */ import com.insigma.siis.local.business.cooperativemedicalcare.bs.ReturnPremiumBackDTO;
/*     */ import com.insigma.siis.local.business.cooperativemedicalcare.entity.Acn2;
/*     */ import com.insigma.siis.local.business.finance.bs.FinanceInterface;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Ab10;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Ac13;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Ac14;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Ac43;
/*     */ import com.insigma.siis.local.business.medicalmgmt.blacklistmgmt.entity.Kc51;
/*     */ import com.insigma.siis.local.module.cooperativemedicalcare.returnpremium.ReturnPremiumDTO;
/*     */ import com.insigma.siis.local.util.CopyEventBeanExtends;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.math.BigDecimal;
/*     */ import java.sql.CallableStatement;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Iterator;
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
/*     */ public class ReturnPremiumBS
/*     */   extends VSSupport
/*     */ {
/*     */   public List<ReturnPremiumBackDTO> getAcn2AndAc43ByAcc001(Long aac001) throws AppException {
/*  48 */     List<ReturnPremiumBackDTO> lists = new ArrayList<ReturnPremiumBackDTO>();
/*     */     
/*  50 */     HBSession sess = HBUtil.getHBSession();
/*  51 */     Query queryAc01 = sess.createQuery("from Ac01 where aac001=:aac001");
/*  52 */     queryAc01.setLong("aac001", aac001.longValue());
/*  53 */     List<Ac01> ac01List = queryAc01.list();
/*  54 */     if (ac01List.size() > 0) {
/*     */ 
/*     */       
/*  57 */       Query queryAcn2 = sess.createQuery("from Acn2 where aac001=:aac001");
/*  58 */       queryAcn2.setLong("aac001", aac001.longValue());
/*  59 */       List<Acn2> acn2List = queryAcn2.list();
/*  60 */       if (acn2List.size() > 0) {
/*     */ 
/*     */         
/*  63 */         Query queryAc43 = sess.createQuery("From Ac43 a where (a.aae140 = '25' or (a.aae140='27' and a.aaz289 in (2702,2703))) And  a.eac002='0' and a.aae017='0' and a.aae022> 0 and a.aae078='1' and a.aac001=:aac001 ");
/*  64 */         queryAc43.setLong("aac001", aac001.longValue());
/*  65 */         List<Ac43> ac43List = queryAc43.list();
/*  66 */         if (ac43List.size() > 0) {
/*  67 */           for (int i = 0; i < ac43List.size(); i++) {
/*  68 */             ReturnPremiumBackDTO dto = new ReturnPremiumBackDTO();
/*  69 */             CopyIgnoreProperty.copy(ac01List.get(0), dto);
/*  70 */             CopyIgnoreProperty.copy(acn2List.get(0), dto);
/*  71 */             CopyIgnoreProperty.copy(ac43List.get(i), dto);
/*  72 */             lists.add(dto);
/*     */           } 
/*     */         } else {
/*  75 */           throw new AppException("娌℃湁璇ヤ汉鍛樼殑搴斿緛鏄庣粏");
/*     */         } 
/*     */       } else {
/*  78 */         throw new AppException("娌℃湁璇ヤ汉鍛樼殑淇℃伅");
/*     */       } 
/*     */     } else {
/*  81 */       throw new AppException("娌℃湁璇ヤ汉鍛樼殑鍩烘湰淇℃伅");
/*     */     } 
/*     */     
/*  84 */     return lists;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void save(ReturnPremiumDTO dto) throws AppException {
/*  90 */     HBSession sess = HBUtil.getHBSession();
/*  91 */     if (dto.getListData() != null && dto.getListData() != "") {
/*  92 */       Ac13 ac13 = new Ac13();
/*  93 */       CopyEventBeanExtends.copy(dto, ac13);
/*  94 */       if ("1".equals(String.valueOf(dto.getEaz040()).trim())) {
/*  95 */         ac13.setEaz040("閲嶅鍙備繚");
/*  96 */       } else if ("2".equals(String.valueOf(dto.getEaz040()).trim())) {
/*  97 */         ac13.setEaz040("姝讳骸");
/*  98 */       } else if ("3".equals(String.valueOf(dto.getEaz040()).trim())) {
/*  99 */         ac13.setEaz040("鍏朵粬");
/* 100 */       } else if ("4".equals(String.valueOf(dto.getEaz040()).trim())) {
/* 101 */         ac13.setEaz040("涓氬姟鎿嶄綔閿欒");
/*     */       } 
/* 103 */       sess.save(ac13);
/* 104 */       JSONArray jList = JSONArray.fromObject(dto.getListData());
/* 105 */       for (int i = 0; i < jList.size(); i++) {
/*     */         
/* 107 */         JSONObject jObj = jList.getJSONObject(i);
/* 108 */         boolean checked = jObj.getBoolean("check");
/* 109 */         if (checked) {
/*     */ 
/*     */           
/* 112 */           Query queryAc14 = sess.createQuery("select a from Ac14 a,Aa50 b where a.aaz308=b.aaz308 and b.aae016='0' and aaz223=:aaz223");
/* 113 */           queryAc14.setLong("aaz223", jObj.getLong("aaz223"));
/* 114 */           List<Ac14> ac14List = queryAc14.list();
/* 115 */           if (ac14List.size() > 0) {
/* 116 */             String str = "寰佹敹骞存湀涓? + jObj.getLong("aae003") + "鐨勭即璐硅褰曞凡閫€璐硅繕鏈鏍革紝璇峰姞蹇鏍?;
/* 117 */             throw new AppException(str);
/*     */           } 
/*     */           
/* 120 */           Ac14 ac14 = new Ac14();
/* 121 */           ac14.setAaz223(Long.valueOf(jObj.getLong("aaz223")));
/* 122 */           ac14.setAaz308(ac13.getAaz308());
/* 123 */           ac14.setEaz039(Long.valueOf(HBUtil.getSequence("SQ_EAZ039")));
/* 124 */           sess.save(ac14);
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/* 135 */     HBSession sess = HBUtil.getHBSession();
/* 136 */     Query queryAa50 = sess.createQuery("from Aa50 where aaz002=:aaz002");
/* 137 */     queryAa50.setLong("aaz002", aaz002.longValue());
/* 138 */     List<Aa50> aa50List = queryAa50.list();
/* 139 */     if (aa50List.size() > 0) {
/* 140 */       Query queryAc14 = sess.createQuery("from Ac14 where aaz308=:aaz308");
/* 141 */       queryAc14.setLong("aaz308", ((Aa50)aa50List.get(0)).getAaz308().longValue());
/* 142 */       List<Ac14> ac14List = queryAc14.list();
/*     */       
/* 144 */       Query queryAc13 = sess.createQuery("from Ac13 where aaz308=:aaz308");
/* 145 */       queryAc13.setLong("aaz308", ((Aa50)aa50List.get(0)).getAaz308().longValue());
/* 146 */       List<Ac13> ac13List = queryAc13.list();
/* 147 */       if (ac14List.size() > 0) {
/* 148 */         for (int i = 0; i < ac14List.size(); i++) {
/* 149 */           Query queryAc43 = sess.createQuery("from Ac43 where aaz223=:aaz223");
/* 150 */           queryAc43.setLong("aaz223", ((Ac14)ac14List.get(i)).getAaz223().longValue());
/* 151 */           List<Ac43> ac43List = queryAc43.list();
/* 152 */           if (ac43List.size() > 0) {
/* 153 */             Ac43 ac43 = new Ac43();
/* 154 */             CopyIgnoreProperty.copy(ac43List.get(0), ac43);
/* 155 */             ac43.setAaz223(Long.valueOf(HBUtil.getSequence("SQ_AAZ223")));
/* 156 */             ac43.setEaz058(Long.valueOf(0L));
/* 157 */             ac43.setEaz035(Long.valueOf(HBUtil.getSequence("SQ_EAZ035")));
/* 158 */             ac43.setEac002("0");
/* 159 */             if (ac43.getAae022().doubleValue() > 0.0D) {
/* 160 */               double aae022 = ac43.getAae022().doubleValue();
/* 161 */               ac43.setAae022(Double.valueOf(0.0D - aae022));
/*     */             } 
/* 163 */             if (ac43.getAae024().doubleValue() > 0.0D) {
/* 164 */               double aae024 = ac43.getAae024().doubleValue();
/* 165 */               ac43.setAae024(Double.valueOf(0.0D - aae024));
/*     */             } 
/* 167 */             if (ac43.getAae058().doubleValue() > 0.0D) {
/* 168 */               double aae058 = ac43.getAae058().doubleValue();
/* 169 */               ac43.setAae058(Double.valueOf(0.0D - aae058));
/*     */             } 
/* 171 */             ac43.setAaa121("N20007");
/* 172 */             SysCal syscal = new SysCal();
/* 173 */             ac43.setAae002(syscal.getOpym());
/*     */             
/* 175 */             ac43.setEac002("2");
/* 176 */             ac43.setAaz308(((Aa50)aa50List.get(0)).getAaz308());
/* 177 */             ac43.setAae078("0");
/* 178 */             ac43.setAae079(null);
/* 179 */             sess.save(ac43);
/* 180 */             ((Ac43)ac43List.get(0)).setEac002("1");
/* 181 */             if (((Ac43)ac43List.get(0)).getAae140().equals("27")) {
/* 182 */               ((Ac43)ac43List.get(0)).setAae017("1");
/* 183 */               ac43.setAae140("25");
/*     */             } 
/* 185 */             sess.update(ac43List.get(0));
/*     */             
/* 187 */             sess.flush();
/*     */ 
/*     */             
/*     */             try {
/* 191 */               CallableStatement proc = sess.connection().prepareCall(
/* 192 */                   "{call sbp_denizenmedicaremgmt.p_HZYLcollection(?,?,?,?,?,?,?)}");
/* 193 */               proc.setLong(1, ac43.getEaz035().longValue());
/* 194 */               proc.setLong(2, ac43.getAae002().longValue());
/* 195 */               proc.setString(3, ac43.getAaa121());
/*     */               
/* 197 */               String eac133 = null;
/* 198 */               if (ac13List.size() > 0) {
/* 199 */                 eac133 = ((Ac13)ac13List.get(0)).getEaz133();
/*     */               }
/* 201 */               proc.setString(4, eac133);
/* 202 */               proc.setString(5, SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 203 */               proc.registerOutParameter(6, 4);
/* 204 */               proc.registerOutParameter(7, 12);
/* 205 */               proc.execute();
/* 206 */               int return_ret = proc.getInt(6);
/* 207 */               String return_msg = proc.getString(7);
/* 208 */               proc.close();
/* 209 */               if (return_ret == -1) {
/* 210 */                 throw new AppException(return_msg);
/*     */               }
/* 212 */             } catch (Exception e) {
/* 213 */               throw new AppException("璋冪敤瀛樺偍杩囩▼寮傚父", e);
/*     */             } 
/* 215 */             sess.flush();
/* 216 */             Double eac046 = Double.valueOf(0.0D);
/* 217 */             Long eaz058 = Long.valueOf(0L);
/* 218 */             Iterator<Object[]> it = sess.createSQLQuery("Select eaz058,Sum(a.Aae022)*-1 Aae022  from Ab10 a, Ab01 b, Ae10 c Where a.ead001=0 and a.Aaz001 = b.Aaz001 And b.Aaz001 = c.Aaz001 And a.Aae078 = '0'  And a.Aae017 = '0' And a.Eaz035 = :eaz035 group by eaz058 ")
/*     */ 
/*     */               
/* 221 */               .setLong("eaz035", ac43.getEaz035().longValue()).list().iterator();
/* 222 */             ArrayList<FinancePayItemDTO> fundList = new ArrayList<FinancePayItemDTO>();
/* 223 */             while (it.hasNext()) {
/* 224 */               Object[] obj = it.next();
/* 225 */               eaz058 = Long.valueOf((new BigDecimal(obj[0].toString())).longValue());
/* 226 */               eac046 = Double.valueOf((new BigDecimal(obj[1].toString())).doubleValue());
/*     */             } 
/* 228 */             FinancePayDTO fp = new FinancePayDTO();
/* 229 */             Ae10 ae10 = (Ae10)sess.load(Ae10.class, ac43.getAaz001());
/* 230 */             Ab01 ab01 = (Ab01)sess.load(Ab01.class, ac43.getAaz001());
/* 231 */             Ac01 ac01 = (Ac01)sess.load(Ac01.class, ac43.getAac001());
/* 232 */             fp.setAaa121("N20007");
/* 233 */             fp.setAaz002(aaz002);
/* 234 */             fp.setAae002(syscal.getPyym());
/* 235 */             fp.setAae145("11");
/* 236 */             fp.setEad031(eac046);
/* 237 */             fp.setAaz001(ac43.getAaz001());
/*     */             
/* 239 */             fp.setAac001(ac43.getAac001());
/* 240 */             fp.setAae008(((Ac13)ac13List.get(0)).getAae008());
/* 241 */             fp.setAae009(((Ac13)ac13List.get(0)).getAae009());
/* 242 */             fp.setAae010(((Ac13)ac13List.get(0)).getAae010());
/* 243 */             fp.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 244 */             FinanacePayAssistantDTO fpa = new FinanacePayAssistantDTO();
/* 245 */             fpa.setAaz159(ac43.getAaz159());
/* 246 */             fpa.setAab001(ab01.getAab001());
/* 247 */             fpa.setAab004(ae10.getAab004());
/* 248 */             fpa.setEac001(ac01.getEac001());
/* 249 */             fpa.setAac003(ac01.getAac003());
/* 250 */             fpa.setAab019(ab01.getAab019());
/* 251 */             fpa.setAab020(ab01.getAab020());
/*     */ 
/*     */             
/* 254 */             FinancePayItemDTO item = new FinancePayItemDTO();
/* 255 */             item.setAaa157("251010");
/* 256 */             item.setEad018(eac046);
/* 257 */             fundList.add(item);
/*     */             
/* 259 */             StringBuffer sb = new StringBuffer();
/* 260 */             JSONObject jsonin = JSONObject.fromObject(fp);
/* 261 */             sb.append(jsonin.toString());
/* 262 */             sb.append(";");
/* 263 */             JSONArray jsonarr = JSONArray.fromObject(fundList);
/* 264 */             sb.append(jsonarr.toString());
/* 265 */             sb.append(";");
/* 266 */             jsonin = JSONObject.fromObject(fpa);
/* 267 */             sb.append(jsonin.toString());
/*     */ 
/*     */             
/* 270 */             String jsonout = (new FinanceInterface()).financeinterface(sb.toString());
/* 271 */             JSONObject jsonobj = JSONObject.fromObject(jsonout);
/* 272 */             if (jsonobj.getInt("ri_ret") != 0) {
/* 273 */               throw new AppException("璋冪敤璐㈠姟鎺ュ彛澶辫触锛? + jsonobj.getString("rv_msg"));
/*     */             }
/* 275 */             Long ead001 = Long.valueOf(jsonobj.getLong("ead001"));
/*     */             
/* 277 */             Query queryAb10 = sess.createQuery("from Ab10 where eaz058=:eaz058");
/* 278 */             queryAb10.setLong("eaz058", eaz058.longValue());
/* 279 */             List<Ab10> ab10Lst = queryAb10.list();
/* 280 */             if (ab10Lst.size() > 0) {
/* 281 */               Ab10 ab10 = new Ab10();
/* 282 */               ab10 = ab10Lst.get(0);
/* 283 */               ab10.setEad001(ead001);
/* 284 */               sess.update(ab10);
/*     */             } 
/* 286 */             sess.flush();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */             
/* 308 */             Query queryKc51 = sess.createQuery("from Kc51 a where a.aae140='25' and a.aae100='1' and a.aac001=:aac001 and a.aae030<to_number(to_char(sysdate,'yyyymmdd')) and a.aae031>to_number(to_char(sysdate,'yyyymmdd'))");
/* 309 */             queryKc51.setLong("aac001", ac43.getAac001().longValue());
/* 310 */             List<Kc51> kc51List = queryKc51.list();
/* 311 */             if (kc51List.size() > 0) {
/* 312 */               ((Kc51)kc51List.get(0)).setAae100("0");
/* 313 */               sess.update(kc51List.get(0));
/*     */             } 
/*     */           } else {
/* 316 */             throw new AppException("鑾峰彇浜哄憳搴斿緛鏄庣粏鍑洪敊");
/*     */           } 
/*     */         } 
/*     */       } else {
/*     */         
/* 321 */         throw new AppException("鑾峰彇浜嬩欢淇℃伅鍑洪敊");
/*     */       } 
/*     */     } else {
/*     */       
/* 325 */       throw new AppException("鑾峰彇鏃ュ織淇℃伅鍑洪敊");
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\cooperativemedicalcare\bs\ReturnPremiumBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
