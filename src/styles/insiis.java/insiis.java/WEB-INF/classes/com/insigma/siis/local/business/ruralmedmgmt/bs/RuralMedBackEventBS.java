/*     */ package WEB.com.insigma.siis.local.business.ruralmedmgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.accountmanage.bs.AccountJsonObjectDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac02;
/*     */ import com.insigma.siis.local.business.common.entity.Aa03;
/*     */ import com.insigma.siis.local.business.common.entity.Aa50;
/*     */ import com.insigma.siis.local.business.common.entity.Ae02;
/*     */ import com.insigma.siis.local.business.finance.bs.FinanceInterface;
/*     */ import com.insigma.siis.local.business.medicalmgmt.blacklistmgmt.entity.Kc51;
/*     */ import com.insigma.siis.local.business.medicalmgmt.common.entity.Ac58;
/*     */ import com.insigma.siis.local.business.medicalmgmt.common.entity.Kc40;
/*     */ import com.insigma.siis.local.business.ruralmedmgmt.bs.RuralMedBackDTO;
/*     */ import com.insigma.siis.local.business.ruralmedmgmt.entity.Ac46;
/*     */ import com.insigma.siis.local.business.ruralmedmgmt.entity.Ac47;
/*     */ import com.insigma.siis.local.business.ruralmedmgmt.entity.Ac48;
/*     */ import com.insigma.siis.local.common.IEvent;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.sql.CallableStatement;
/*     */ import java.sql.Date;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ public class RuralMedBackEventBS
/*     */   implements IEvent
/*     */ {
/*     */   private RuralMedBackDTO ruralmedbackDTO;
/*     */   private Ac46 ac46;
/*     */   private Ac47 ac47;
/*     */   private Ac48 ac48;
/*     */   
/*     */   public Object save() throws AppException {
/*  54 */     HBSession sess = HBUtil.getHBSession();
/*  55 */     Ac48 ac48 = new Ac48();
/*  56 */     BeanUtil.propertyCopy(this.ruralmedbackDTO, ac48);
/*  57 */     sess.save(ac48);
/*  58 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void load(Long aaz308) throws AppException {
/*  66 */     HBSession sess = HBUtil.getHBSession();
/*     */ 
/*     */     
/*  69 */     Query queryAc48 = sess.createQuery("from Ac48 a where a.aaz308=:aaz308");
/*  70 */     queryAc48.setLong("aaz308", aaz308.longValue());
/*  71 */     List<Ac48> ac48list = queryAc48.list();
/*  72 */     if (ac48list.size() <= 0) {
/*  73 */       throw new AppException("鏈壘鍒拌閫€璐逛簨浠剁殑缂磋垂鏄庣粏锛?);
/*     */     }
/*  75 */     this.ac48 = ac48list.get(0);
/*     */ 
/*     */     
/*  78 */     Query queryAc47 = sess.createQuery("from Ac47 a where a.eaz078=:eaz078");
/*  79 */     queryAc47.setLong("eaz078", this.ac48.getEaz078().longValue());
/*  80 */     if (queryAc47.list().size() <= 0) {
/*  81 */       throw new AppException("鏈壘鍒板弬淇濅俊鎭紒");
/*     */     }
/*  83 */     this.ac47 = queryAc47.list().get(0);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit() throws AppException {
/*  91 */     HBSession sess = HBUtil.getHBSession();
/*  92 */     Ac46 ac46back = new Ac46();
/*  93 */     Query queryAc46 = sess.createQuery("from Ac46 a where a.eaz078=:eaz078 and a.aac001=:aac001 and a.aae001=:aae001");
/*  94 */     queryAc46.setLong("eaz078", this.ac48.getEaz078().longValue());
/*  95 */     queryAc46.setLong("aac001", this.ac47.getAac001().longValue());
/*  96 */     queryAc46.setLong("aae001", this.ac47.getAae001().longValue());
/*  97 */     List<Ac46> listac46 = queryAc46.list();
/*  98 */     this.ac46 = listac46.get(0);
/*  99 */     BeanUtil.propertyCopy(this.ac46, ac46back);
/* 100 */     ac46back.setAae022(Double.valueOf(0.0D));
/* 101 */     ac46back.setAae024(Double.valueOf(0.0D));
/* 102 */     ac46back.setAae026(Double.valueOf(0.0D));
/* 103 */     ac46back.setAae028(Double.valueOf(0.0D));
/*     */     
/* 105 */     for (Ac46 i : listac46) {
/* 106 */       ac46back.setAae022(Double.valueOf(i.getAae022().doubleValue() + ac46back.getAae022().doubleValue()));
/* 107 */       ac46back.setAae024(Double.valueOf(i.getAae024().doubleValue() + ac46back.getAae024().doubleValue()));
/* 108 */       ac46back.setAae026(Double.valueOf(i.getAae026().doubleValue() + ac46back.getAae026().doubleValue()));
/* 109 */       ac46back.setAae028(Double.valueOf(i.getAae028().doubleValue() + ac46back.getAae028().doubleValue()));
/*     */     } 
/* 111 */     ac46back.setAae022(Double.valueOf(0.0D - ac46back.getAae022().doubleValue()));
/* 112 */     ac46back.setAae024(Double.valueOf(0.0D - ac46back.getAae024().doubleValue()));
/* 113 */     ac46back.setAae026(Double.valueOf(0.0D - ac46back.getAae026().doubleValue()));
/* 114 */     ac46back.setAae028(Double.valueOf(0.0D - ac46back.getAae028().doubleValue()));
/* 115 */     ac46back.setEac088(Double.valueOf(0.0D - ac46back.getEac088().doubleValue()));
/* 116 */     ac46back.setEac087(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_EAC087"))));
/* 117 */     sess.save(ac46back);
/*     */     
/* 119 */     Query queryAa03 = sess.createQuery("from Aa03 a where a.eaa024=:eaa024 and a.aae001=:aae001");
/* 120 */     queryAa03.setString("eaa024", "20");
/* 121 */     queryAa03.setLong("aae001", this.ac47.getAae001().longValue());
/* 122 */     List<Aa03> listAa03 = queryAa03.list();
/* 123 */     if (listAa03.size() <= 0) {
/* 124 */       throw new AppException("鏈彇鍒板勾搴﹀弬鏁?);
/*     */     }
/* 126 */     Aa03 aa03 = listAa03.get(0);
/* 127 */     Query queryAc02 = sess.createQuery("from Ac02 a where a.aac001=:aac001 and a.aae140=:aae140 and a.aae041=:aae041 and a.aae042=:aae042");
/*     */     
/* 129 */     queryAc02.setLong("aac001", this.ac47.getAac001().longValue());
/* 130 */     queryAc02.setString("aae140", this.ac47.getAae140());
/* 131 */     queryAc02.setLong("aae041", aa03.getAae041().longValue());
/* 132 */     queryAc02.setLong("aae042", aa03.getAae042().longValue());
/*     */     
/* 134 */     List<Ac02> listAc02 = queryAc02.list();
/* 135 */     if (listAc02.size() <= 0) {
/* 136 */       throw new AppException("鏈壘鍒颁汉鍛樺弬淇濅俊鎭?);
/*     */     }
/* 138 */     Ac02 ac02 = listAc02.get(0);
/* 139 */     ac02.setAac008("4");
/* 140 */     sess.update(ac02);
/*     */     
/* 142 */     String aae011 = SysUtil.getCacheCurrentUser().getUser().getUsername();
/* 143 */     Date aae036 = DateUtil.getSqlDate((new SysCal()).getSysdate());
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     try {
/* 158 */       CallableStatement proc = sess.connection().prepareCall(
/* 159 */           "{call Sim_Medicare.p_Medaccounttransfer(?,?,?,?,?,?,?,?,?,?,?)}");
/* 160 */       proc.setLong(1, this.ac47.getAac001().longValue());
/* 161 */       proc.setLong(2, ac02.getAaz159().longValue());
/* 162 */       proc.setString(3, this.ac47.getAae140());
/* 163 */       proc.setString(4, "031");
/* 164 */       proc.setDouble(5, this.ac48.getAae239().doubleValue());
/* 165 */       proc.setString(6, aae011);
/* 166 */       proc.setDate(7, aae036);
/* 167 */       proc.setLong(8, this.ac48.getAaz308().longValue());
/* 168 */       proc.setLong(9, 0L);
/* 169 */       proc.registerOutParameter(10, 4);
/* 170 */       proc.registerOutParameter(11, 12);
/* 171 */       proc.execute();
/* 172 */       int return_ret = proc.getInt(10);
/* 173 */       String return_msg = proc.getString(11);
/* 174 */       proc.close();
/* 175 */       if (return_ret == -1) {
/* 176 */         throw new AppException(return_msg);
/*     */       }
/* 178 */       sess.flush();
/*     */       
/* 180 */       proc = sess.connection().prepareCall(
/* 181 */           "{call Sim_Medicare.p_Medaccounttransfer(?,?,?,?,?,?,?,?,?,?,?)}");
/* 182 */       proc.setLong(1, this.ac47.getAac001().longValue());
/* 183 */       proc.setLong(2, ac02.getAaz159().longValue());
/* 184 */       proc.setString(3, this.ac47.getAae140());
/* 185 */       proc.setString(4, "106");
/* 186 */       proc.setDouble(5, -this.ac48.getAae241().doubleValue());
/* 187 */       proc.setString(6, aae011);
/* 188 */       proc.setDate(7, aae036);
/* 189 */       proc.setLong(8, this.ac48.getAaz308().longValue());
/* 190 */       proc.setLong(9, 0L);
/* 191 */       proc.registerOutParameter(10, 4);
/* 192 */       proc.registerOutParameter(11, 12);
/* 193 */       proc.execute();
/* 194 */       return_ret = proc.getInt(10);
/* 195 */       return_msg = proc.getString(11);
/* 196 */       proc.close();
/* 197 */       if (return_ret == -1) {
/* 198 */         throw new AppException(return_msg);
/*     */       }
/* 200 */     } catch (Exception e) {
/* 201 */       throw new AppException("璋冪敤瀛樺偍杩囩▼寮傚父", e);
/*     */     } 
/* 203 */     Query queryAc58 = sess.createQuery("from Ac58 a where a.aac001=:aac001 and a.aae140 in ('25','26') and a.aae100='1'");
/* 204 */     queryAc58.setLong("aac001", this.ac47.getAac001().longValue());
/*     */ 
/*     */     
/* 207 */     List<Ac58> listAc58 = queryAc58.list();
/* 208 */     if (listAc58.size() <= 0) {
/* 209 */       throw new AppException("鏈壘鍒拌浜哄憳鐨勫尰淇濊处鎴?);
/*     */     }
/* 211 */     Ac58 ac58 = listAc58.get(0);
/* 212 */     ac58.setAae100("0");
/* 213 */     sess.update(ac58);
/* 214 */     Long aae030 = Long.valueOf(aa03.getAae041().longValue() * 100L + 1L);
/* 215 */     Long aae031 = Long.valueOf(aa03.getAae042().longValue() * 100L + 30L);
/* 216 */     Query queryKc51 = sess.createQuery("from Kc51 a where a.aac001=:aac001 and a.eae020=:eae020 and a.aae030=:aae030 and a.aae031=:aae031");
/*     */     
/* 218 */     queryKc51.setLong("aac001", this.ac47.getAac001().longValue());
/* 219 */     queryKc51.setString("eae020", this.ac47.getAae140());
/* 220 */     queryKc51.setLong("aae030", aae030.longValue());
/* 221 */     queryKc51.setLong("aae031", aae031.longValue());
/* 222 */     List<Kc51> listKc51 = queryKc51.list();
/* 223 */     if (listKc51.size() <= 0) {
/* 224 */       throw new AppException("鏈壘鍒颁汉鍛樺緟閬囦韩鍙椾俊鎭?);
/*     */     }
/* 226 */     Kc51 kc51 = listKc51.get(0);
/* 227 */     sess.delete(kc51);
/* 228 */     Query queryKc40 = sess.createQuery("from Kc40 a where a.aaz159=:aaz159 and a.aac001=:aac001 and a.aae001=:aae001");
/*     */     
/* 230 */     queryKc40.setLong("aaz159", ac02.getAaz159().longValue());
/* 231 */     queryKc40.setLong("aac001", this.ac47.getAac001().longValue());
/* 232 */     queryKc40.setLong("aae001", this.ac47.getAae001().longValue());
/* 233 */     List<Kc40> listKc40 = queryKc40.list();
/* 234 */     if (listKc40.size() <= 0) {
/* 235 */       throw new AppException("鏈壘鍒颁汉鍛樺勾搴﹀尰鐤楃疮璁′俊鎭?);
/*     */     }
/* 237 */     for (Kc40 i : listKc40) {
/* 238 */       sess.delete(i);
/*     */     }
/*     */     
/* 241 */     this.ac47.setAae140("0");
/* 242 */     this.ac47.setEaz080("2");
/* 243 */     sess.update(this.ac47);
/*     */ 
/*     */     
/* 246 */     AccountJsonObjectDTO dto = new AccountJsonObjectDTO();
/* 247 */     dto.getClass(); AccountJsonObjectDTO.MainInfoPara mp = new AccountJsonObjectDTO.MainInfoPara(dto);
/* 248 */     mp.setAaa121("A20034");
/* 249 */     Aa50 aa50 = (Aa50)sess.load(Aa50.class, this.ac48.getAaz308());
/* 250 */     Ae02 ae02 = (Ae02)sess.load(Ae02.class, aa50.getAaz002());
/* 251 */     mp.setAaz002(aa50.getAaz002());
/* 252 */     mp.setAae002(ae02.getAae002());
/* 253 */     mp.setAae145("0");
/* 254 */     mp.setEad031(this.ac48.getAae022());
/* 255 */     mp.setAac001(this.ac47.getAac001());
/* 256 */     mp.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 257 */     List<AccountJsonObjectDTO.FinancePara> fpLst = new ArrayList<AccountJsonObjectDTO.FinancePara>();
/* 258 */     dto.getClass(); AccountJsonObjectDTO.FinancePara fp1 = new AccountJsonObjectDTO.FinancePara(dto);
/* 259 */     dto.getClass(); AccountJsonObjectDTO.FinancePara fp2 = new AccountJsonObjectDTO.FinancePara(dto);
/* 260 */     dto.getClass(); AccountJsonObjectDTO.FinancePara fp3 = new AccountJsonObjectDTO.FinancePara(dto);
/* 261 */     dto.getClass(); AccountJsonObjectDTO.FinancePara fp4 = new AccountJsonObjectDTO.FinancePara(dto);
/* 262 */     Query queryEab009 = sess.createQuery("select a.aaa105 from Aa10 a where a.aaa100='EAZ076' and a.aaa102=:eaz076");
/* 263 */     queryEab009.setString("eaz076", this.ac47.getEaz076());
/* 264 */     List<String> listEab009 = queryEab009.list();
/* 265 */     if (listEab009.size() <= 0) {
/* 266 */       throw new AppException("鏈壘鍒拌浜哄憳鎵€鍦ㄨ閬?);
/*     */     }
/* 268 */     String eab009 = listEab009.get(0);
/*     */     
/* 270 */     fp1.setAaa157("260608");
/* 271 */     fp1.setEad018(this.ac48.getAae022());
/* 272 */     fp2.setAaa157("260649");
/* 273 */     fp2.setEad018(this.ac48.getEkc001());
/* 274 */     fp3.setAaa157("260650");
/* 275 */     fp3.setEad018(this.ac48.getAae239());
/* 276 */     if (eab009.equals("330782001")) {
/* 277 */       fp4.setAaa157("260623");
/*     */     }
/* 279 */     else if (eab009.equals("330782003")) {
/* 280 */       fp4.setAaa157("260624");
/*     */     }
/* 282 */     else if (eab009.equals("330782004")) {
/* 283 */       fp4.setAaa157("260625");
/*     */     }
/* 285 */     else if (eab009.equals("330782005")) {
/* 286 */       fp4.setAaa157("260626");
/*     */     }
/* 288 */     else if (eab009.equals("330782006")) {
/* 289 */       fp4.setAaa157("260627");
/*     */     }
/* 291 */     else if (eab009.equals("330782015")) {
/* 292 */       fp4.setAaa157("260628");
/*     */     }
/* 294 */     else if (eab009.equals("330782011")) {
/* 295 */       fp4.setAaa157("260629");
/*     */     }
/* 297 */     else if (eab009.equals("330782007")) {
/* 298 */       fp4.setAaa157("260630");
/*     */     }
/* 300 */     else if (eab009.equals("330782008")) {
/* 301 */       fp4.setAaa157("260631");
/*     */     }
/* 303 */     else if (eab009.equals("330782009")) {
/* 304 */       fp4.setAaa157("260632");
/*     */     }
/* 306 */     else if (eab009.equals("330782010")) {
/* 307 */       fp4.setAaa157("260633");
/*     */     }
/* 309 */     else if (eab009.equals("330782013")) {
/* 310 */       fp4.setAaa157("260634");
/*     */     }
/* 312 */     else if (eab009.equals("330782014")) {
/* 313 */       fp4.setAaa157("260635");
/*     */     } 
/* 315 */     fp4.setEad018(Double.valueOf(0.0D - this.ac48.getAae241().doubleValue()));
/* 316 */     fpLst.add(fp1);
/* 317 */     fpLst.add(fp2);
/* 318 */     fpLst.add(fp3);
/* 319 */     fpLst.add(fp4);
/* 320 */     dto.getClass(); AccountJsonObjectDTO.BillOfDocumentPara bp = new AccountJsonObjectDTO.BillOfDocumentPara(dto);
/* 321 */     bp.setEab009(eab009);
/* 322 */     JSONObject mainInfo = JSONObject.fromObject(mp);
/* 323 */     JSONArray finance = JSONArray.fromObject(fpLst);
/* 324 */     JSONObject billOfDocument = JSONObject.fromObject(bp);
/* 325 */     FinanceInterface fi = new FinanceInterface();
/* 326 */     String paraIn = String.valueOf(mainInfo.toString()) + ";" + finance.toString() + ";" + billOfDocument.toString();
/* 327 */     String backMsg = fi.financeinterface(paraIn);
/* 328 */     JSONObject jObj = JSONObject.fromObject(backMsg);
/* 329 */     if (String.valueOf(jObj.getInt("ri_ret")).equalsIgnoreCase("-1")) {
/* 330 */       throw new AppException("璋冪敤璐㈠姟鎺ュ彛鎶ラ敊锛? + jObj.getString("rv_msg"));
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
/*     */   public RuralMedBackDTO getRuralmedbackDTO() {
/* 403 */     return this.ruralmedbackDTO;
/*     */   }
/*     */   
/*     */   public void setRuralmedbackDTO(RuralMedBackDTO ruralmedbackDTO) {
/* 407 */     this.ruralmedbackDTO = ruralmedbackDTO;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\ruralmedmgmt\bs\RuralMedBackEventBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
