/*     */ package WEB.com.insigma.siis.local.business.ruralmedmgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.accountmanage.bs.AccountJsonObjectDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac02;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessEventDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.entity.Aa03;
/*     */ import com.insigma.siis.local.business.common.entity.Aa50;
/*     */ import com.insigma.siis.local.business.common.entity.Ae02;
/*     */ import com.insigma.siis.local.business.finance.bs.FinanceInterface;
/*     */ import com.insigma.siis.local.business.medicalmgmt.blacklistmgmt.entity.Kc51;
/*     */ import com.insigma.siis.local.business.ruralmedmgmt.bs.RuralMedBackDTO;
/*     */ import com.insigma.siis.local.business.ruralmedmgmt.bs.RuralMedInsureDTO;
/*     */ import com.insigma.siis.local.business.ruralmedmgmt.entity.Ac06;
/*     */ import com.insigma.siis.local.business.ruralmedmgmt.entity.Ac47;
/*     */ import com.insigma.siis.local.business.ruralmedmgmt.entity.Ac48;
/*     */ import com.insigma.siis.local.common.IEvent;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class RuralMedAccountPayEventBS
/*     */   implements IEvent
/*     */ {
/*     */   private RuralMedBackDTO ruralmedbackDTO;
/*     */   private Ac48 ac48;
/*     */   
/*     */   public RuralMedInsureDTO getInsinfo(Long aac001, Long aae001) throws AppException {
/*  58 */     HBSession sess = HBUtil.getHBSession();
/*     */ 
/*     */     
/*  61 */     Query query = sess.createQuery("from Ac47 a where a.aac001=:aac001 and a.aae001=:aae001");
/*  62 */     query.setLong("aac001", aac001.longValue());
/*  63 */     query.setLong("aae001", aae001.longValue());
/*  64 */     if (query.list().size() <= 0) {
/*  65 */       throw new AppException("鏈壘鍒拌浜哄憳鍙備繚淇℃伅");
/*     */     }
/*  67 */     List<Ac47> Ac47list = query.list();
/*  68 */     RuralMedInsureDTO ruralmedInsureDTO = new RuralMedInsureDTO();
/*  69 */     CopyIgnoreProperty.copy(Ac47list.get(0), ruralmedInsureDTO);
/*  70 */     Query queryEab009 = sess.createQuery("select a.aaa105 from Aa10 a where a.aaa100='EAZ076' and a.aaa102=:aaa102");
/*  71 */     queryEab009.setString("aaa102", ruralmedInsureDTO.getEaz076());
/*  72 */     List<String> listEab009 = queryEab009.list();
/*  73 */     if (listEab009.size() <= 0) {
/*  74 */       throw new AppException("鏈壘鍒扮浉鍏抽晣琛椾俊鎭紒");
/*     */     }
/*  76 */     ruralmedInsureDTO.setEab009(listEab009.get(0));
/*  77 */     Query queryAc06 = sess.createQuery("from Ac06 a where a.aae135 = (select b.aae135 from Ac01 b where b.aac001=:aac001) and a.aae001=:aae001");
/*  78 */     queryAc06.setLong("aac001", aac001.longValue());
/*  79 */     queryAc06.setLong("aae001", aae001.longValue());
/*  80 */     List<Ac06> listAc06 = queryAc06.list();
/*  81 */     if (listAc06.size() <= 0) {
/*  82 */       throw new AppException("鏈壘鍒拌浜哄憳鐨勫叕瀹夋暟鎹?);
/*     */     }
/*  84 */     Ac06 ac06 = listAc06.get(0);
/*  85 */     ruralmedInsureDTO.setAaa156(ac06.getAaa156());
/*  86 */     ruralmedInsureDTO.setEaz088(ac06.getEaz088());
/*  87 */     ruralmedInsureDTO.setEaz079(ac06.getEaz079());
/*     */     
/*  89 */     Query queryAae022 = sess.createQuery("select sum(a.aae022) from Ac46 a where a.eaz078=:eaz078");
/*  90 */     queryAae022.setLong("eaz078", ruralmedInsureDTO.getEaz078().longValue());
/*  91 */     List<Double> aae022list = queryAae022.list();
/*  92 */     if (aae022list.size() <= 0) {
/*  93 */       throw new AppException("鏈壘鍒拌浜哄憳鐨勭即璐逛俊鎭?);
/*     */     }
/*  95 */     ruralmedInsureDTO.setAae022(aae022list.get(0));
/*     */     
/*  97 */     Double ekc001 = Double.valueOf(0.0D);
/*  98 */     Double lx = Double.valueOf(0.0D);
/*     */     try {
/* 100 */       CallableStatement proc = sess.connection().prepareCall(
/* 101 */           "{call Sim_Medicare.p_Computemedaccount(?,?,?,?,?,?)}");
/* 102 */       proc.setLong(1, aac001.longValue());
/* 103 */       proc.setString(2, ruralmedInsureDTO.getAae140());
/* 104 */       proc.registerOutParameter(3, 8);
/* 105 */       proc.registerOutParameter(4, 8);
/* 106 */       proc.registerOutParameter(5, 4);
/* 107 */       proc.registerOutParameter(6, 12);
/* 108 */       proc.execute();
/* 109 */       ekc001 = Double.valueOf(proc.getDouble(3));
/* 110 */       lx = Double.valueOf(proc.getDouble(4));
/* 111 */       int return_ret = proc.getInt(5);
/* 112 */       String return_msg = proc.getString(6);
/* 113 */       proc.close();
/* 114 */       if (return_ret == -1) {
/* 115 */         throw new AppException(return_msg);
/*     */       }
/* 117 */     } catch (Exception e) {
/* 118 */       throw new AppException("璋冪敤瀛樺偍杩囩▼寮傚父", e);
/*     */     } 
/* 120 */     ruralmedInsureDTO.setEkc001(ekc001);
/* 121 */     ruralmedInsureDTO.setAae239(lx);
/* 122 */     return ruralmedInsureDTO;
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
/*     */   public Object save() throws AppException {
/* 153 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/* 154 */     eventDto.setAaz002(this.ruralmedbackDTO.getAaz002());
/* 155 */     eventDto.setAaz309("AC48");
/* 156 */     Long aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/* 157 */     Ac48 ac48 = new Ac48();
/* 158 */     ac48.setEaz078(this.ruralmedbackDTO.getEaz078());
/* 159 */     ac48.setEaz040(this.ruralmedbackDTO.getEaz040());
/* 160 */     ac48.setAlc040(this.ruralmedbackDTO.getAlc040());
/* 161 */     ac48.setAae022(this.ruralmedbackDTO.getAae022());
/* 162 */     ac48.setEkc001(this.ruralmedbackDTO.getEkc001());
/* 163 */     ac48.setAae239(this.ruralmedbackDTO.getAae239());
/* 164 */     ac48.setAae241(this.ruralmedbackDTO.getAae241());
/* 165 */     ac48.setAaz308(aaz308);
/* 166 */     HBSession sess = HBUtil.getHBSession();
/* 167 */     sess.save(ac48);
/* 168 */     return null;
/*     */   }
/*     */   
/*     */   public void load(Long aaz308) throws AppException {
/* 172 */     this.ac48 = (Ac48)HBUtil.getHBSession().load(Ac48.class, aaz308);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit() throws AppException {
/* 180 */     HBSession sess = HBUtil.getHBSession();
/* 181 */     Ac47 ac47 = (Ac47)sess.load(Ac47.class, this.ac48.getEaz078());
/* 182 */     if (ac47 == null) {
/* 183 */       throw new AppException("鏈壘鍒拌浜哄憳鐨勫勾搴﹀弬淇濅俊鎭?);
/*     */     }
/*     */     
/* 186 */     Query queryAa03 = sess.createQuery("from Aa03 a where a.eaa024=:eaa024 and a.aae001=:aae001");
/* 187 */     queryAa03.setString("eaa024", "20");
/* 188 */     queryAa03.setLong("aae001", ac47.getAae001().longValue());
/* 189 */     List<Aa03> listAa03 = queryAa03.list();
/* 190 */     if (listAa03.size() <= 0) {
/* 191 */       throw new AppException("鏈彇鍒板勾搴﹀弬鏁?);
/*     */     }
/* 193 */     Aa03 aa03 = listAa03.get(0);
/* 194 */     Query queryAc02 = sess.createQuery("from Ac02 a where a.aac001=:aac001 and a.aae140=:aae140 and a.aae041=:aae041 and a.aae042=:aae042 ");
/*     */     
/* 196 */     queryAc02.setLong("aac001", ac47.getAac001().longValue());
/* 197 */     queryAc02.setString("aae140", ac47.getAae140());
/* 198 */     queryAc02.setLong("aae041", aa03.getAae041().longValue());
/* 199 */     queryAc02.setLong("aae042", aa03.getAae042().longValue());
/*     */     
/* 201 */     List<Ac02> ac02list = queryAc02.list();
/* 202 */     if (ac02list.size() <= 0) {
/* 203 */       throw new AppException("鏈壘鍒拌浜哄憳鐨勫弬淇濅俊鎭?);
/*     */     }
/* 205 */     Ac02 ac02 = ac02list.get(0);
/* 206 */     aa03.getAae042().longValue(); DateUtil.sysDateToNum().longValue() / 100L;
/*     */ 
/*     */     
/* 209 */     ac02.setAac008("4");
/* 210 */     sess.update(ac02);
/* 211 */     String aae011 = SysUtil.getCacheCurrentUser().getUser().getUsername();
/* 212 */     Date aae036 = DateUtil.getSqlDate((new SysCal()).getSysdate());
/*     */     try {
/* 214 */       CallableStatement proc = sess.connection().prepareCall(
/* 215 */           "{call Sim_Medicare.p_Medaccountdraw(?,?,?,?,?,?,?,?,?,?)}");
/* 216 */       proc.setLong(1, ac47.getAac001().longValue());
/* 217 */       proc.setString(2, ac47.getAae140());
/* 218 */       proc.setString(3, "011");
/* 219 */       proc.setDouble(4, this.ac48.getEkc001().doubleValue());
/* 220 */       proc.setDouble(5, this.ac48.getAae239().doubleValue());
/* 221 */       proc.setString(6, aae011);
/* 222 */       proc.setDate(7, aae036);
/* 223 */       proc.setLong(8, this.ac48.getAaz308().longValue());
/* 224 */       proc.registerOutParameter(9, 4);
/* 225 */       proc.registerOutParameter(10, 12);
/* 226 */       proc.execute();
/* 227 */       int return_ret = proc.getInt(9);
/* 228 */       String return_msg = proc.getString(10);
/* 229 */       proc.close();
/* 230 */       if (return_ret == -1) {
/* 231 */         throw new AppException(return_msg);
/*     */       }
/* 233 */     } catch (Exception e) {
/* 234 */       throw new AppException("璋冪敤瀛樺偍杩囩▼寮傚父", e);
/*     */     } 
/*     */     
/* 237 */     Long aae030 = Long.valueOf(aa03.getAae041().longValue() * 100L + 1L);
/* 238 */     Long aae031 = Long.valueOf(aa03.getAae042().longValue() * 100L + 30L);
/* 239 */     Query queryKc51 = sess.createQuery("from Kc51 a where a.aac001=:aac001 and a.eae020=:eae020 and a.aae030=:aae030 and a.aae031=:aae031");
/*     */     
/* 241 */     queryKc51.setLong("aac001", ac47.getAac001().longValue());
/* 242 */     queryKc51.setString("eae020", ac47.getAae140());
/* 243 */     queryKc51.setLong("aae030", aae030.longValue());
/* 244 */     queryKc51.setLong("aae031", aae031.longValue());
/* 245 */     List<Kc51> listKc51 = queryKc51.list();
/* 246 */     if (listKc51.size() <= 0) {
/* 247 */       throw new AppException("鏈壘鍒颁汉鍛樺緟閬囦韩鍙椾俊鎭?);
/*     */     }
/* 249 */     Kc51 kc51 = listKc51.get(0);
/* 250 */     kc51.setAae031(DateUtil.sysDateToNum());
/* 251 */     kc51.setAae100("0");
/* 252 */     sess.update(kc51);
/*     */     
/* 254 */     AccountJsonObjectDTO dto = new AccountJsonObjectDTO();
/* 255 */     dto.getClass(); AccountJsonObjectDTO.MainInfoPara mp = new AccountJsonObjectDTO.MainInfoPara(dto);
/* 256 */     mp.setAaa121("A20068");
/* 257 */     Aa50 aa50 = (Aa50)sess.load(Aa50.class, this.ac48.getAaz308());
/* 258 */     Ae02 ae02 = (Ae02)sess.load(Ae02.class, aa50.getAaz002());
/* 259 */     mp.setAaz002(aa50.getAaz002());
/* 260 */     mp.setAae002(ae02.getAae002());
/* 261 */     mp.setAae145("0");
/* 262 */     mp.setEad031(Double.valueOf(this.ac48.getAae239().doubleValue() + this.ac48.getEkc001().doubleValue()));
/* 263 */     mp.setAac001(ac47.getAac001());
/* 264 */     mp.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 265 */     List<AccountJsonObjectDTO.FinancePara> fpLst = new ArrayList<AccountJsonObjectDTO.FinancePara>();
/* 266 */     dto.getClass(); AccountJsonObjectDTO.FinancePara fp1 = new AccountJsonObjectDTO.FinancePara(dto);
/* 267 */     dto.getClass(); AccountJsonObjectDTO.FinancePara fp2 = new AccountJsonObjectDTO.FinancePara(dto);
/* 268 */     Query queryEab009 = sess.createQuery("select a.aaa105 from Aa10 a where a.aaa100='EAZ076' and a.aaa102=:eaz076");
/* 269 */     queryEab009.setString("eaz076", ac47.getEaz076());
/* 270 */     List<String> listEab009 = queryEab009.list();
/* 271 */     if (listEab009.size() <= 0) {
/* 272 */       throw new AppException("鏈壘鍒拌浜哄憳鎵€鍦ㄨ閬?);
/*     */     }
/* 274 */     String eab009 = listEab009.get(0);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 315 */     fp1.setAaa157("260649");
/* 316 */     fp1.setEad018(this.ac48.getEkc001());
/* 317 */     fp2.setAaa157("260650");
/* 318 */     fp2.setEad018(this.ac48.getAae239());
/* 319 */     fpLst.add(fp1);
/* 320 */     fpLst.add(fp2);
/* 321 */     dto.getClass(); AccountJsonObjectDTO.BillOfDocumentPara bp = new AccountJsonObjectDTO.BillOfDocumentPara(dto);
/* 322 */     bp.setEab009(eab009);
/* 323 */     JSONObject mainInfo = JSONObject.fromObject(mp);
/* 324 */     JSONArray finance = JSONArray.fromObject(fpLst);
/* 325 */     JSONObject billOfDocument = JSONObject.fromObject(bp);
/* 326 */     FinanceInterface fi = new FinanceInterface();
/* 327 */     String paraIn = String.valueOf(mainInfo.toString()) + ";" + finance.toString() + ";" + billOfDocument.toString();
/* 328 */     String backMsg = fi.financeinterface(paraIn);
/* 329 */     JSONObject jObj = JSONObject.fromObject(backMsg);
/* 330 */     if (String.valueOf(jObj.getInt("ri_ret")).equalsIgnoreCase("-1"))
/* 331 */       throw new AppException("璋冪敤璐㈠姟鎺ュ彛鎶ラ敊锛? + jObj.getString("rv_msg")); 
/*     */   }
/*     */   
/*     */   public RuralMedBackDTO getRuralmedbackDTO() {
/* 335 */     return this.ruralmedbackDTO;
/*     */   }
/*     */   public void setRuralmedbackDTO(RuralMedBackDTO ruralmedbackDTO) {
/* 338 */     this.ruralmedbackDTO = ruralmedbackDTO;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\ruralmedmgmt\bs\RuralMedAccountPayEventBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
