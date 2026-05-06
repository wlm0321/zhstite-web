/*     */ package WEB.com.insigma.siis.local.business.accountmanage.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.Arith;
/*     */ import com.insigma.siis.local.business.accountmanage.bs.OldAccountAdjustDTO;
/*     */ import com.insigma.siis.local.business.accountmanage.entity.Aca1;
/*     */ import com.insigma.siis.local.business.accountmanage.entity.Ic53;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.OrgArchiveregEventBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessEventDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.entity.CommonAudit;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Ac43;
/*     */ import com.insigma.siis.local.common.IEvent;
/*     */ import com.insigma.siis.local.util.CopyEventBeanExtends;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.sql.CallableStatement;
/*     */ import java.util.Date;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class OldAccountAdjustEventBS
/*     */   implements IEvent
/*     */ {
/*     */   private OldAccountAdjustDTO OldAccAdjDTO;
/*     */   private Aca1 aca1;
/*     */   
/*     */   public List<Ic53> findpersonoldinfo(Long aac001) throws AppException {
/*  47 */     HBSession sess = HBUtil.getHBSession();
/*  48 */     Query query = sess.createQuery("from Ic53 where aac001=:aac001 order by aae003 desc");
/*  49 */     query.setLong("aac001", aac001.longValue());
/*  50 */     if (query.list().size() < 0)
/*  51 */       throw new AppException("姝や汉涓嶅瓨鍦ㄥ吇鑰佽处鎴蜂俊鎭?); 
/*  52 */     List<Ic53> list_ic53 = query.list();
/*  53 */     return list_ic53;
/*     */   }
/*     */   
/*     */   public Object save() throws AppException {
/*  57 */     Long aac001 = this.OldAccAdjDTO.getAac001();
/*     */     
/*  59 */     if ("".equalsIgnoreCase(this.OldAccAdjDTO.getAae140()) || this.OldAccAdjDTO.getAae140() == null) {
/*  60 */       saveoldevent();
/*     */     } else {
/*     */       
/*  63 */       HBSession sess = HBUtil.getHBSession();
/*  64 */       Query queryAc20_Ac02 = sess.createQuery("select a.aaz001, b.aaz159 from Ac20ac25 a, Ac02 b where a.aac001 = b.aac001 and a.aaz159 = b.aaz159 and b.aac001=:aac001 and a.aae140=:aae140");
/*     */ 
/*     */       
/*  67 */       queryAc20_Ac02.setLong("aac001", aac001.longValue());
/*  68 */       queryAc20_Ac02.setString("aae140", this.OldAccAdjDTO.getAae140());
/*     */ 
/*     */       
/*  71 */       Iterator<?> iterator = queryAc20_Ac02.iterate();
/*  72 */       if (iterator.hasNext()) {
/*     */         
/*  74 */         Object[] obj = (Object[])iterator.next();
/*  75 */         this.OldAccAdjDTO.setAaz001((Long)obj[0]);
/*  76 */         this.OldAccAdjDTO.setAaz159((Long)obj[1]);
/*     */       } else {
/*     */         
/*  79 */         if (Integer.valueOf(this.OldAccAdjDTO.getAae140()).intValue() < 20) {
/*  80 */           throw new AppException("鏈壘鍒拌浜哄憳鍏昏€佺殑姝ｅ父鍙備繚淇℃伅锛?);
/*     */         }
/*  82 */         throw new AppException("鏈壘鍒拌浜哄憳鍖荤枟鐨勬甯稿弬淇濅俊鎭紒");
/*     */       } 
/*     */       
/*  85 */       this.aca1 = new Aca1();
/*  86 */       OrgArchiveregEventBS orgbs = new OrgArchiveregEventBS();
/*  87 */       this.aca1.setAaz308(orgbs.getAaz308(this.OldAccAdjDTO.getAaz002(), "ACA1"));
/*  88 */       CopyEventBeanExtends.copy(this.OldAccAdjDTO, this.aca1);
/*  89 */       this.aca1.setAae002(Long.valueOf(this.aca1.getAae001().longValue() * 100L + 1L));
/*  90 */       sess.save(this.aca1);
/*     */     } 
/*  92 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void saveoldevent() throws AppException {
/*  99 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/* 100 */     eventDto.setAaz002(this.OldAccAdjDTO.getAaz002());
/* 101 */     eventDto.setAaz309("CAudit");
/*     */     
/* 103 */     Double length = Double.valueOf(Arith.div(Double.parseDouble(this.OldAccAdjDTO.getIc53Data().length()), 2400.0D));
/* 104 */     length = Double.valueOf(Math.ceil(length.doubleValue()));
/* 105 */     int length1 = this.OldAccAdjDTO.getIc53Data().length();
/* 106 */     for (int i = 0; i < length.doubleValue(); i++) {
/*     */       Long aaz308;
/*     */       try {
/* 109 */         aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/* 110 */       } catch (Exception e) {
/* 111 */         throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */       } 
/* 113 */       HBSession sess = HBUtil.getHBSession();
/* 114 */       CommonAudit audit = new CommonAudit();
/* 115 */       audit.setAaz308(aaz308);
/* 116 */       audit.setAac001(this.OldAccAdjDTO.getAac001());
/* 117 */       if (length1 - i * 2400 > 2400) {
/* 118 */         audit.setJsonchan(this.OldAccAdjDTO.getIc53Data().substring(i * 2400, (i + 1) * 2400));
/*     */       } else {
/* 120 */         audit.setJsonchan(this.OldAccAdjDTO.getIc53Data().substring(i * 2400, length1));
/*     */       } 
/* 122 */       sess.save(audit);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void saveold(Long aaz002) throws AppException {
/* 130 */     HBSession sess = HBUtil.getHBSession();
/* 131 */     Query query_aa50 = sess.createQuery("from CommonAudit b where b.aaz308 in (select a.aaz308 from Aa50 a where a.aaz002 =:aaz002 and a.aaz309='CAudit') order by b.aaz308 asc");
/* 132 */     query_aa50.setLong("aaz002", aaz002.longValue());
/* 133 */     List<CommonAudit> auditLst = query_aa50.list();
/* 134 */     String jsonchan = "";
/* 135 */     for (int i = 0; i < auditLst.size(); i++) {
/* 136 */       CommonAudit audit = auditLst.get(i);
/* 137 */       jsonchan = String.valueOf(jsonchan) + audit.getJsonchan();
/*     */     } 
/* 139 */     if (!"".equalsIgnoreCase(jsonchan)) {
/*     */       
/* 141 */       JSONArray jList = JSONArray.fromObject(jsonchan);
/* 142 */       for (int j = 0; j < jList.size(); j++) {
/* 143 */         JSONObject jObj = jList.getJSONObject(j);
/* 144 */         boolean checked = jObj.getBoolean("check");
/* 145 */         OrgArchiveregEventBS oaebs = new OrgArchiveregEventBS();
/* 146 */         Long aaz308 = null;
/* 147 */         if (checked && jObj.containsKey("flag") && jObj.getString("flag").equalsIgnoreCase("update")) {
/* 148 */           aaz308 = oaebs.getAaz308(aaz002, "CAudit");
/*     */           
/* 150 */           Ic53 ic53 = new Ic53();
/* 151 */           ic53.setEzd001(jObj.getString("ezd001"));
/* 152 */           ic53.setAaa119(jObj.getString("aaa119"));
/* 153 */           ic53.setAaz117(Long.valueOf(0L));
/* 154 */           ic53.setAaz159(Long.valueOf(jObj.getLong("aaz159")));
/* 155 */           ic53.setAac001(Long.valueOf(jObj.getLong("aac001")));
/* 156 */           ic53.setAic020(Double.valueOf(jObj.getDouble("aic020")));
/* 157 */           ic53.setAae058(Double.valueOf(jObj.getDouble("aae058")));
/* 158 */           ic53.setAae021(Double.valueOf(jObj.getDouble("aae021")));
/* 159 */           ic53.setAae023(Double.valueOf(jObj.getDouble("aae023")));
/* 160 */           ic53.setAae025(Double.valueOf(jObj.getDouble("aae025")));
/* 161 */           ic53.setAae027(Double.valueOf(jObj.getDouble("aae027")));
/* 162 */           ic53.setAae029(Double.valueOf(jObj.getDouble("aae029")));
/* 163 */           String aae228 = jObj.getString("aae228");
/* 164 */           if (aae228 != null && !"".equalsIgnoreCase(aae228)) {
/* 165 */             ic53.setAae228(Long.valueOf(aae228));
/*     */           } else {
/* 167 */             ic53.setAae228(Long.valueOf(0L));
/* 168 */           }  ic53.setAaz223(Long.valueOf(jObj.getLong("aaz223")));
/* 169 */           ic53.setEaz058(Long.valueOf(jObj.getLong("eaz058")));
/* 170 */           ic53.setAae003(Long.valueOf(jObj.getLong("aae003")));
/* 171 */           ic53.setAic020(Double.valueOf(jObj.getDouble("aic020")));
/* 172 */           ic53.setEac003(Long.valueOf(jObj.getLong("eac003")));
/* 173 */           ic53.setEic004(Double.valueOf(jObj.getDouble("eic004")));
/* 174 */           ic53.setAaa097(jObj.getString("aaa097"));
/* 175 */           ic53.setAaz002(aaz002);
/* 176 */           ic53.setEac074(jObj.getString("eac074"));
/* 177 */           ic53.setAaz118(Long.valueOf(jObj.getLong("aaz118")));
/* 178 */           sess.update(ic53);
/*     */           
/* 180 */           Ac43 ac43 = (Ac43)sess.get(Ac43.class, ic53.getAaz223());
/* 181 */           ac43.setAaz308(aaz308);
/* 182 */           ac43.setAaa121("A20063");
/* 183 */           ac43.setAae003(ic53.getAae003());
/* 184 */           ac43.setAic020(ic53.getAic020());
/* 185 */           ac43.setAic020(ic53.getAic020());
/* 186 */           ac43.setAae021(ic53.getAae021());
/* 187 */           ac43.setAae023(ic53.getAae023());
/* 188 */           ac43.setAae025(ic53.getAae025());
/* 189 */           ac43.setAae027(ic53.getAae027());
/* 190 */           ac43.setAae029(ic53.getAae029());
/* 191 */           ac43.setAae078(ic53.getEac074());
/* 192 */           if (ic53.getAae228().longValue() > 0L) {
/* 193 */             ac43.setAae079(DateUtil.compactStringToDate(ic53.getAae228().toString()));
/*     */           }
/* 195 */           else if ("0".equalsIgnoreCase(ic53.getAae228().toString())) {
/* 196 */             ac43.setAae079(null);
/* 197 */           }  sess.update(ac43);
/*     */         } 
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void load(Long aaz308) {
/* 281 */     HBSession sess = HBUtil.getHBSession();
/* 282 */     this.aca1 = (Aca1)sess.get(Aca1.class, aaz308);
/*     */   }
/*     */   
/*     */   public void audit() throws AppException {
/* 286 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/* 288 */     String aae011 = SysUtil.getCacheCurrentUser().getUser().getUsername();
/* 289 */     Date aae036 = HBUtil.getSysdate();
/* 290 */     Double aae019 = Double.valueOf(this.aca1.getAae021().doubleValue() + this.aca1.getAae023().doubleValue() + this.aca1.getAae025().doubleValue() + this.aca1.getAae027().doubleValue() + this.aca1.getAae029().doubleValue());
/*     */     try {
/* 292 */       CallableStatement proc = sess.connection().prepareCall(
/* 293 */           "{call SIM_MEDICARE.P_Medaccounttransfer(?,?,?,?,?,?,?,?,?,?,?,?)}");
/* 294 */       proc.setLong(1, this.aca1.getAac001().longValue());
/* 295 */       proc.setLong(2, this.aca1.getAaz159().longValue());
/* 296 */       proc.setString(3, this.aca1.getAae140());
/* 297 */       proc.setString(4, this.aca1.getEzd001());
/* 298 */       proc.setString(5, "004");
/* 299 */       proc.setDouble(6, aae019.doubleValue());
/* 300 */       proc.setString(7, aae011);
/* 301 */       proc.setDate(8, DateUtil.getSqlDate(aae036));
/* 302 */       proc.setLong(9, this.aca1.getAaz308().longValue());
/* 303 */       proc.setLong(10, this.aca1.getEac003().longValue());
/* 304 */       proc.registerOutParameter(11, 4);
/* 305 */       proc.registerOutParameter(12, 12);
/* 306 */       proc.execute();
/* 307 */       int return_ret = proc.getInt(11);
/* 308 */       String return_msg = proc.getString(12);
/* 309 */       proc.close();
/* 310 */       if (return_ret == -1) {
/* 311 */         throw new AppException(return_msg);
/*     */       }
/* 313 */     } catch (Exception e) {
/* 314 */       throw new AppException("璋冪敤鍖讳繚瀛樺偍杩囩▼寮傚父", e);
/*     */     } 
/*     */   }
/*     */   
/*     */   public void audit1() throws AppException {
/* 319 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/* 321 */     String aae011 = SysUtil.getCacheCurrentUser().getUser().getUsername();
/* 322 */     Date aae036 = HBUtil.getSysdate();
/* 323 */     Double aae019 = Double.valueOf(this.aca1.getAae021().doubleValue() + this.aca1.getAae023().doubleValue() + this.aca1.getAae025().doubleValue() + this.aca1.getAae027().doubleValue() + this.aca1.getAae029().doubleValue());
/*     */     try {
/* 325 */       CallableStatement proc = sess.connection().prepareCall(
/* 326 */           "{call SIM_MEDICARE.p_Medaccounttransferln(?,?,?,?,?,?,?,?,?,?,?,?)}");
/* 327 */       proc.setLong(1, this.aca1.getAac001().longValue());
/* 328 */       proc.setLong(2, this.aca1.getAaz159().longValue());
/* 329 */       proc.setString(3, this.aca1.getAae140());
/* 330 */       proc.setString(4, this.aca1.getEzd001());
/* 331 */       proc.setString(5, "004");
/* 332 */       proc.setDouble(6, aae019.doubleValue());
/* 333 */       proc.setString(7, aae011);
/* 334 */       proc.setDate(8, DateUtil.getSqlDate(aae036));
/* 335 */       proc.setLong(9, this.aca1.getAaz308().longValue());
/* 336 */       proc.setLong(10, this.aca1.getEac003().longValue());
/* 337 */       proc.registerOutParameter(11, 4);
/* 338 */       proc.registerOutParameter(12, 12);
/* 339 */       proc.execute();
/* 340 */       int return_ret = proc.getInt(11);
/* 341 */       String return_msg = proc.getString(12);
/* 342 */       proc.close();
/* 343 */       if (return_ret == -1) {
/* 344 */         throw new AppException(return_msg);
/*     */       }
/* 346 */     } catch (Exception e) {
/* 347 */       throw new AppException("璋冪敤鍖讳繚瀛樺偍杩囩▼寮傚父", e);
/*     */     } 
/*     */   }
/*     */   public OldAccountAdjustDTO getOldAccAdjDTO() {
/* 351 */     return this.OldAccAdjDTO;
/*     */   }
/*     */   public void setOldAccAdjDTO(OldAccountAdjustDTO oldAccAdjDTO) {
/* 354 */     this.OldAccAdjDTO = oldAccAdjDTO;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\accountmanage\bs\OldAccountAdjustEventBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
