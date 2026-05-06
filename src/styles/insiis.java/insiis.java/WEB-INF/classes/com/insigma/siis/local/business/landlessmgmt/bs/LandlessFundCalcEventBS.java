/*     */ package WEB.com.insigma.siis.local.business.landlessmgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ArchiveQueryDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonnelInsuranceBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.ShuXingAlterEventBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessEventDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.business.common.entity.Aa50;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.Ac64DTO;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Ac63;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Ac64;
/*     */ import com.insigma.siis.local.business.landlessmgmt.bs.LandlessInsureRegDTO;
/*     */ import com.insigma.siis.local.business.ygzwutil.bs.YgBS;
/*     */ import com.insigma.siis.local.business.ygzwutil.bs.YgDTO;
/*     */ import com.insigma.siis.local.module.landlessmgmt.landlessfundcalc.LandLessFundSeeDTO;
/*     */ import com.insigma.siis.local.module.landlessmgmt.landlessfundcalc.LandlessFundCalcDTO;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import java.sql.CallableStatement;
/*     */ import java.sql.SQLException;
/*     */ import java.util.ArrayList;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.LinkedList;
/*     */ import java.util.List;
/*     */ import java.util.Vector;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ public class LandlessFundCalcEventBS
/*     */   extends BSSupport {
/*     */   public Object save(LandlessFundCalcDTO dto) throws AppException {
/*  39 */     String ybbj = dto.getYbbj();
/*  40 */     HBSession sess = HBUtil.getHBSession();
/*  41 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/*  42 */     PersonnelInsuranceBS bs = new PersonnelInsuranceBS();
/*  43 */     ShuXingAlterEventBS sxbs = new ShuXingAlterEventBS();
/*  44 */     eventDto.setAaz002(dto.getAaz002());
/*  45 */     eventDto.setAaz309("AC63");
/*  46 */     for (int i = 0; i < dto.getGridDataList().size(); i++) {
/*  47 */       ArchiveQueryDTO aqdto = bs.getInsureCollectInfo(((Ac64DTO)dto.getGridDataList().get(i)).getAac001(), "13", null, null, null, null, "0");
/*  48 */       if (aqdto.getAc43Lst() != null && !aqdto.getAc43Lst().isEmpty()) {
/*  49 */         throw new AppException("韬唤璇佸彿锛? + ((Ac64DTO)dto.getGridDataList().get(i)).getAae135() + "濮撳悕锛? + ((Ac64DTO)dto.getGridDataList().get(i)).getAac003() + "琚緛鍦扮即璐瑰凡缁忕即杩囷紒");
/*     */       }
/*  51 */       Long aaz308 = null;
/*     */       try {
/*  53 */         aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/*  54 */       } catch (Exception e) {
/*  55 */         throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */       } 
/*  57 */       Ac63 ac63 = new Ac63();
/*  58 */       ac63.setAab033(dto.getAab033());
/*  59 */       ac63.setAaz308(aaz308);
/*  60 */       ac63.setEaz133(dto.getEaz133());
/*  61 */       ac63.setEaa035(dto.getEaa035());
/*  62 */       sess.save(ac63);
/*  63 */       if ("1".equals(ybbj)) {
/*  64 */         dto.setAae140("20");
/*  65 */         Long long_1 = ((Ac64DTO)dto.getGridDataList().get(i)).getAac001();
/*  66 */         String aae140 = dto.getAae140();
/*  67 */         Long aaz001 = ((Ac64DTO)dto.getGridDataList().get(i)).getAaz001();
/*  68 */         String sql = " from Ac20 t  where t.aac001=" + long_1 + " and t.aae140='" + aae140 + "' and t.aaz001=" + aaz001;
/*  69 */         Ac20 a = new Ac20();
/*  70 */         a.setAac001(long_1);
/*  71 */         a.setAae140(aae140);
/*  72 */         a.setAaz001(aaz001);
/*  73 */         List<Ac20> list = sess.createQuery(sql).list();
/*  74 */         for (int j = 0; j < list.size(); j++) {
/*  75 */           Ac64 a64 = new Ac64();
/*  76 */           Ac20 ac = list.get(j);
/*  77 */           a64.setAac001(long_1);
/*  78 */           a64.setAae035(((Ac64DTO)dto.getGridDataList().get(i)).getAae035());
/*  79 */           a64.setAaz001(aaz001);
/*  80 */           a64.setAaz157(ac.getAaz157());
/*  81 */           a64.setAaz159(ac.getAaz159());
/*  82 */           a64.setAaz289(ac.getAaz289());
/*  83 */           a64.setAaz308(aaz308);
/*  84 */           a64.setEaa082(((Ac64DTO)dto.getGridDataList().get(i)).getEaa082());
/*  85 */           a64.setEaa083(((Ac64DTO)dto.getGridDataList().get(i)).getEaa083());
/*  86 */           a64.setEad206(Long.valueOf(HBUtil.getSequence("SQ_EAD206")));
/*  87 */           a64.setAae002(dto.getAae002());
/*  88 */           sess.save(a64);
/*     */         } 
/*     */       } 
/*  91 */       Ac64 ac64 = new Ac64();
/*  92 */       ac64.setAac001(((Ac64DTO)dto.getGridDataList().get(i)).getAac001());
/*  93 */       ac64.setAaz157(((Ac64DTO)dto.getGridDataList().get(i)).getAaz157());
/*  94 */       ac64.setAaz159(((Ac64DTO)dto.getGridDataList().get(i)).getAaz159());
/*  95 */       ac64.setAaz289(((Ac64DTO)dto.getGridDataList().get(i)).getAaz289());
/*  96 */       ac64.setAaz001(((Ac64DTO)dto.getGridDataList().get(i)).getAaz001());
/*  97 */       ac64.setEaa082(((Ac64DTO)dto.getGridDataList().get(i)).getEaa082());
/*  98 */       ac64.setEaa083(((Ac64DTO)dto.getGridDataList().get(i)).getEaa083());
/*  99 */       ac64.setAaz308(aaz308);
/* 100 */       ac64.setAae035(((Ac64DTO)dto.getGridDataList().get(i)).getAae035());
/* 101 */       ac64.setEad206(Long.valueOf(HBUtil.getSequence("SQ_EAD206")));
/* 102 */       ac64.setAae002(dto.getAae002());
/* 103 */       sess.save(ac64);
/*     */ 
/*     */       
/* 106 */       Ac20 ac20 = (Ac20)sess.load(Ac20.class, ((Ac64DTO)dto.getGridDataList().get(i)).getAaz157());
/* 107 */       if (ac20.getAaz289().intValue() != ((Ac64DTO)dto.getGridDataList().get(i)).getAaz289().intValue() || ac20.getAic020().doubleValue() != ((Ac64DTO)dto.getGridDataList().get(i)).getAic020().doubleValue()) {
/* 108 */         ac20.setAaz308(aaz308);
/* 109 */         ac20.setAaz289(((Ac64DTO)dto.getGridDataList().get(i)).getAaz289());
/* 110 */         ac20.setAic020(((Ac64DTO)dto.getGridDataList().get(i)).getAic020());
/* 111 */         sess.update(ac20);
/*     */       } 
/*     */       
/* 114 */       Long eaa082 = ((Ac64DTO)dto.getGridDataList().get(i)).getEaa082();
/* 115 */       Long eaa083 = ((Ac64DTO)dto.getGridDataList().get(i)).getEaa083();
/* 116 */       Long aac001 = ((Ac64DTO)dto.getGridDataList().get(i)).getAac001();
/* 117 */       sxbs.audit3(aac001, eaa082, eaa083);
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 124 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit(Aa50 aa50) throws AppException {
/* 132 */     HBSession sess = HBUtil.getHBSession();
/* 133 */     Query query = sess.createQuery("from Ac64 where aaz308=:aaz308");
/* 134 */     query.setLong("aaz308", aa50.getAaz308().longValue());
/* 135 */     Ac64 ac64 = query.list().get(0);
/* 136 */     if (ac64.getEaa082().longValue() > ac64.getEaa083().longValue()) {
/* 137 */       Ac01 ac01 = (Ac01)sess.get(Ac01.class, ac64.getAac001());
/* 138 */       throw new AppException("濮撳悕锛? + ac01.getAac003() + "韬唤璇佸彿鐮侊細" + ac01.getAae135() + "寮€濮嬫椂闂村ぇ浜庣粨鏉熸椂闂达紒");
/*     */     } 
/*     */ 
/*     */     
/* 142 */     YgDTO dto = new YgDTO();
/* 143 */     dto.setAaa121("A1903");
/* 144 */     dto.setAac001(ac64.getAac001().toString());
/* 145 */     dto.setFunctionid("A1903");
/* 146 */     dto.setSyncStatus("I");
/* 147 */     dto.setSystemid("003");
/* 148 */     dto.setFromdata("0");
/* 149 */     dto.setEae024("0");
/* 150 */     YgBS ygbs = new YgBS();
/*     */     try {
/* 152 */       ygbs.banli(dto);
/* 153 */     } catch (Exception e) {
/*     */       
/* 155 */       e.printStackTrace();
/*     */     } 
/*     */     
/*     */     try {
/* 159 */       Thread.sleep(2000L);
/* 160 */     } catch (InterruptedException e1) {
/*     */       
/* 162 */       e1.printStackTrace();
/*     */     } 
/*     */ 
/*     */     
/* 166 */     YgDTO dto2 = new YgDTO();
/* 167 */     dto2.setAaa121("A1904");
/* 168 */     dto2.setAac001(ac64.getAac001().toString());
/* 169 */     dto2.setFunctionid("A1904");
/* 170 */     dto2.setSyncStatus("I");
/* 171 */     dto2.setSystemid("003");
/* 172 */     dto2.setFromdata("0");
/* 173 */     dto2.setEae024("0");
/* 174 */     YgBS ygbs2 = new YgBS();
/*     */     try {
/* 176 */       ygbs2.banjie(dto2);
/* 177 */     } catch (Exception e) {
/*     */       
/* 179 */       e.printStackTrace();
/*     */     } 
/*     */     
/*     */     try {
/* 183 */       Thread.sleep(2000L);
/* 184 */     } catch (InterruptedException e1) {
/*     */       
/* 186 */       e1.printStackTrace();
/*     */     } 
/*     */ 
/*     */     
/* 190 */     YgDTO dto3 = new YgDTO();
/* 191 */     dto3.setAaa121("A1905");
/* 192 */     dto3.setAac001(ac64.getAac001().toString());
/* 193 */     dto3.setFunctionid("A1905");
/* 194 */     dto3.setSyncStatus("I");
/* 195 */     dto3.setSystemid("003");
/* 196 */     dto3.setFromdata("0");
/* 197 */     dto3.setEae024("0");
/* 198 */     YgBS ygbs3 = new YgBS();
/*     */     try {
/* 200 */       ygbs3.songda(dto3);
/* 201 */     } catch (Exception e) {
/*     */       
/* 203 */       e.printStackTrace();
/*     */     } 
/*     */ 
/*     */     
/* 207 */     SysCal syscal = new SysCal();
/* 208 */     CallableStatement proc = null;
/* 209 */     String msg = "";
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     try {
/* 216 */       proc = sess
/* 217 */         .connection()
/* 218 */         .prepareCall(
/* 219 */           "{ call SBP_FUNDCOLLECT.p_Unitappropriatedlandpayment(?,?,?,?,?,?,?)}");
/* 220 */       proc.setLong(1, aa50.getAaz308().longValue());
/* 221 */       proc.setString(2, "A20078");
/* 222 */       proc.setLong(3, syscal.getOpym().longValue());
/* 223 */       proc.setString(4, aa50.getAae011());
/* 224 */       proc.setLong(5, ac64.getAae035().longValue());
/* 225 */       proc.registerOutParameter(6, 4);
/* 226 */       proc.registerOutParameter(7, 12);
/* 227 */       proc.execute();
/* 228 */       Integer ret = Integer.valueOf(proc.getInt(6));
/* 229 */       msg = proc.getString(7);
/* 230 */       if (ret.intValue() == -1) {
/* 231 */         throw new AppException(msg);
/*     */       }
/* 233 */       sess.flush();
/* 234 */     } catch (Exception e) {
/* 235 */       throw new AppException(msg, e);
/*     */     } finally {
/*     */       try {
/* 238 */         if (proc != null)
/* 239 */           proc.close(); 
/* 240 */       } catch (SQLException ex) {
/* 241 */         throw new AppException("", ex);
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
/*     */   public List<LandlessInsureRegDTO> getPersonInfo(Long aac001, Long aaz001, String aae140, Long aae030) throws AppException {
/* 259 */     StringBuffer sb = new StringBuffer();
/* 260 */     sb.append("select ac01.aac001,ac01.eac001,ac01.aae135,ac01.aac003,ac01.aac004,ac01.aac006,ac20.aaz001,ac20.aaz157,ac20.aic020,ac20.aaz289,ac02.aaz159 from Ac01 ac01,Ac02 ac02,Ac20 ac20 where ac02.aaz159=ac20.aaz159 and ac20.aae140='");
/*     */     
/* 262 */     sb.append(aae140);
/* 263 */     sb.append("' and ac02.aac001=ac01.aac001 and ac20.aaz289>0");
/* 264 */     if (aac001 != null && aac001.longValue() != 0L) {
/* 265 */       sb.append(" and ac01.aac001=" + aac001);
/* 266 */       sb.append(" and ac01.aac001 not in (select ac43.aac001 from Ac43 ac43 where ac43.aac001=");
/* 267 */       sb.append(aac001);
/* 268 */       sb.append(" and ac43.aae017 = '0' and ac43.eac002 = '0' and ac43.aae140='" + aae140 + "')");
/*     */     } 
/* 270 */     if (aaz001 != null && aaz001.longValue() != 0L) {
/* 271 */       sb.append(" and ac20.aaz001=" + aaz001);
/* 272 */       sb.append(" and ac01.aac001 not in (select ac43.aac001 from Ac43 ac43 where ac43.aaz001=");
/* 273 */       sb.append(aaz001);
/* 274 */       sb.append(" and ac43.aae017 = '0' and ac43.eac002 = '0' and ac43.aae140='" + aae140 + "')");
/*     */     } 
/* 276 */     if (aae030 != null && aae030.longValue() != 0L) {
/* 277 */       sb.append(" and to_char(ac20.aae036,'yyyymm')='" + aae030 + "'");
/*     */     }
/*     */     
/* 280 */     HBSession session = HBUtil.getHBSession();
/* 281 */     CommonQueryBS query = new CommonQueryBS();
/* 282 */     query.setConnection(session.connection());
/* 283 */     query.setQuerySQL(sb.toString());
/* 284 */     List<LandlessInsureRegDTO> list = null;
/* 285 */     Vector<?> vector = query.query();
/* 286 */     Iterator<?> iterator = vector.iterator();
/* 287 */     if (iterator.hasNext()) {
/* 288 */       list = new LinkedList<LandlessInsureRegDTO>();
/* 289 */       while (iterator.hasNext()) {
/* 290 */         LandlessInsureRegDTO dto = new LandlessInsureRegDTO();
/* 291 */         HashMap tmp = (HashMap)iterator.next();
/* 292 */         CopyIgnoreProperty.copyHashMap(tmp, dto);
/* 293 */         dto.getAac001();
/* 294 */         list.add(dto);
/*     */       } 
/*     */     } 
/* 297 */     return list;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public LandLessFundSeeDTO load(Long aaz308) throws AppException {
/* 307 */     HBSession sess = HBUtil.getHBSession();
/* 308 */     StringBuffer sb = new StringBuffer();
/* 309 */     sb.append("select a.aae135,a.aac003,c.aac001,b.aic020,c.aaz289,sum(c.aae058) aae058, sum(c.aae021+c.aae023+c.aae025+c.aae027+c.aae029) aae021,sum(c.eac003) eac003    from ac43 c,ac01 a,ac20 b  where c.aac001 = (select aac001 from  ac64  where  aaz308 = " + 
/*     */         
/* 311 */         aaz308 + ")" + 
/* 312 */         " and b.aac001=c.aac001 and b.aae140 ='13' and c.aac001=a.aac001 and c.aae140 ='13' and c.eac002 = '0' and c.aae017 = '0'" + 
/* 313 */         " and c.aae078 <> '0'  group by a.aae135,a.aac003,c.aac001,b.aic020,c.aaz289,aae058,aae021,eac003");
/* 314 */     CommonQueryBS query = new CommonQueryBS();
/* 315 */     query.setConnection(sess.connection());
/* 316 */     query.setQuerySQL(sb.toString());
/* 317 */     Vector<?> vector = query.query();
/* 318 */     Iterator<?> iterator = vector.iterator();
/* 319 */     List<LandLessFundSeeDTO> list = new ArrayList<LandLessFundSeeDTO>();
/* 320 */     if (iterator.hasNext()) {
/* 321 */       while (iterator.hasNext()) {
/* 322 */         HashMap tmp = (HashMap)iterator.next();
/* 323 */         LandLessFundSeeDTO dto = new LandLessFundSeeDTO();
/* 324 */         CopyIgnoreProperty.copyHashMap(tmp, dto);
/* 325 */         dto.setGrzhje(Double.valueOf(tmp.get("aae021").toString()));
/* 326 */         list.add(dto);
/*     */       } 
/*     */     } else {
/* 329 */       return null;
/*     */     } 
/* 331 */     LandLessFundSeeDTO dto1 = new LandLessFundSeeDTO();
/* 332 */     Double aae058 = Double.valueOf(0.0D);
/* 333 */     Double grzhje = Double.valueOf(0.0D);
/* 334 */     Long eac003 = Long.valueOf(0L);
/* 335 */     for (int i = 0; i < list.size(); i++) {
/* 336 */       aae058 = Double.valueOf(aae058.doubleValue() + ((LandLessFundSeeDTO)list.get(i)).getAae058().doubleValue());
/* 337 */       grzhje = Double.valueOf(grzhje.doubleValue() + ((LandLessFundSeeDTO)list.get(i)).getGrzhje().doubleValue());
/* 338 */       eac003 = Long.valueOf(eac003.longValue() + ((LandLessFundSeeDTO)list.get(i)).getEac003().longValue());
/*     */     } 
/* 340 */     dto1.setAac001(((LandLessFundSeeDTO)list.get(0)).getAac001());
/* 341 */     dto1.setAac003(((LandLessFundSeeDTO)list.get(0)).getAac003());
/* 342 */     dto1.setAae135(((LandLessFundSeeDTO)list.get(0)).getAae135());
/* 343 */     dto1.setGrzhje(grzhje);
/* 344 */     dto1.setAic020(((LandLessFundSeeDTO)list.get(0)).getAic020());
/* 345 */     dto1.setAae058(aae058);
/* 346 */     dto1.setEac003(eac003);
/* 347 */     dto1.setAaz289(Long.valueOf(((LandLessFundSeeDTO)list.get(0)).getAaz289().longValue()));
/* 348 */     dto1.setZdzh(Double.valueOf(dto1.getAae058().doubleValue() * 0.3D));
/* 349 */     return dto1;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\landlessmgmt\bs\LandlessFundCalcEventBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
