/*     */ package WEB.com.insigma.siis.local.module.insuredmgmt.medicareaddereg;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.accountmanage.bs.AB02DTO;
/*     */ import com.insigma.siis.local.business.accountmanage.bs.AC01DTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonBatchInsureDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ShuXingAlterBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac02;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac05;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac21;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac22;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac25;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.entity.Ac24;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessEventDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogDTO;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.business.common.entity.Ea31;
/*     */ import com.insigma.siis.local.common.BatchOplog;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.sql.CallableStatement;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class MedicareAdderegEvenBS
/*     */   extends BSSupport
/*     */ {
/*     */   public Object save(AC01DTO ac01dto, PersonBatchInsureDTO dto, BatchOplog blog) throws AppException {
/*  41 */     ShuXingAlterBS bs = new ShuXingAlterBS();
/*  42 */     HBSession sess = HBUtil.getHBSession();
/*  43 */     SysCal syscal = new SysCal();
/*  44 */     String name = SysUtil.getCacheCurrentUser().getUser().getUsername();
/*  45 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/*  46 */     eventDto.setAaz002(dto.getAaz002());
/*  47 */     List<AB02DTO> ab02Lst = dto.getAb02List();
/*  48 */     String aae135 = ac01dto.getAae135();
/*  49 */     List<Ac01> ac01InfoList = bs.findAc01(aae135);
/*  50 */     Long aac001 = ((Ac01)ac01InfoList.get(0)).getAac001();
/*  51 */     List<Ac20> ac20Lst = bs.findInsureInfotwo(aac001);
/*  52 */     if (ac20Lst != null && !ac20Lst.isEmpty()) {
/*  53 */       updateAc20Ea31(aac001);
/*     */       
/*     */       try {
/*  56 */         CallableStatement proc = sess.connection().prepareCall(
/*  57 */             "{call SBP_FUNDCOLLECT.p_Personmedaccounthand(?,?,?,?,?)}");
/*  58 */         proc.setLong(1, aac001.longValue());
/*  59 */         proc.setLong(2, syscal.getOpym().longValue());
/*  60 */         proc.setString(3, name);
/*  61 */         proc.registerOutParameter(4, 4);
/*  62 */         proc.registerOutParameter(5, 12);
/*  63 */         proc.execute();
/*  64 */         int return_ret = proc.getInt(4);
/*  65 */         String return_msg = proc.getString(5);
/*  66 */         proc.close();
/*  67 */         if (return_ret == -1) {
/*  68 */           throw new AppException(return_msg);
/*     */         }
/*  70 */       } catch (Exception e) {
/*  71 */         throw new AppException("璋冪敤鍖讳繚涓笎棰勫垝娓呴€€瀛樺偍杩囩▼寮傚父", e);
/*     */       } 
/*     */       
/*  74 */       sess.flush();
/*     */       
/*  76 */       for (int j = 0; j < ab02Lst.size(); j++) {
/*  77 */         List<Ac02> ac02InfoList = bs.findAc02(aac001, ((AB02DTO)ab02Lst.get(j)).getAae140());
/*  78 */         if (ac02InfoList != null && !ac02InfoList.isEmpty()) {
/*  79 */           eventDto.setAaz309("AC22");
/*  80 */           Long aaz308_ac22 = null;
/*     */           try {
/*  82 */             aaz308_ac22 = 
/*  83 */               BusinessLogBS.initializeBusEvent(eventDto);
/*  84 */           } catch (Exception e) {
/*  85 */             throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */           } 
/*  87 */           Ac22 ac22 = new Ac22();
/*  88 */           ac22.setAaa027(((AB02DTO)ab02Lst.get(j)).getAaa027());
/*  89 */           ac22.setAaz001(dto.getAaz001());
/*  90 */           ac22.setAac001(((Ac01)ac01InfoList.get(0)).getAac001());
/*  91 */           ac22.setAae140(((AB02DTO)ab02Lst.get(j)).getAae140());
/*  92 */           ac22.setEzd001(((AB02DTO)ab02Lst.get(j)).getEzd001());
/*  93 */           ac22.setEac066(dto.getEac066());
/*  94 */           ac22.setAac050(dto.getAac050());
/*  95 */           ac22.setAac013(ac01dto.getAac013());
/*  96 */           ac22.setAaz289(Long.valueOf(((AB02DTO)ab02Lst.get(j)).getAaz289()));
/*  97 */           ac22.setAab033(((AB02DTO)ab02Lst.get(j)).getAab033());
/*  98 */           if (((AB02DTO)ab02Lst.get(j)).getAae140().equals("10") || ((AB02DTO)ab02Lst.get(j)).getAae140().equals("11") || (dto.getAaz001().toString().equalsIgnoreCase("1169") && (((AB02DTO)ab02Lst.get(j)).getAae140().equals("20") || ((AB02DTO)ab02Lst.get(j)).getAae140().equals("21")))) {
/*  99 */             ac22.setAae030(Long.valueOf(ac01dto.getAlerttime().longValue()));
/*     */           } else {
/* 101 */             ac22.setAae030(Long.valueOf(dto.getAae030()));
/*     */           } 
/* 103 */           Double aic020 = Double.valueOf(ac01dto.getAic020().doubleValue());
/* 104 */           if (((AB02DTO)dto.getAb02List().get(j)).getAae180_lower().doubleValue() < aic020.doubleValue() && aic020.doubleValue() < ((AB02DTO)dto.getAb02List().get(j)).getAae180_upper().doubleValue()) {
/* 105 */             ac22.setAic020(aic020);
/* 106 */           } else if (((AB02DTO)dto.getAb02List().get(j)).getAae180_lower().doubleValue() > aic020.doubleValue() || ((AB02DTO)dto.getAb02List().get(j)).getAae180_lower().doubleValue() == aic020.doubleValue()) {
/* 107 */             ac22.setAic020(((AB02DTO)dto.getAb02List().get(j)).getAae180_lower());
/* 108 */           } else if (((AB02DTO)dto.getAb02List().get(j)).getAae180_upper().doubleValue() < aic020.doubleValue() || ((AB02DTO)dto.getAb02List().get(j)).getAae180_upper().doubleValue() == aic020.doubleValue()) {
/* 109 */             ac22.setAic020(((AB02DTO)dto.getAb02List().get(j)).getAae180_upper());
/*     */           } 
/* 111 */           ac22.setAaz308(aaz308_ac22);
/* 112 */           ac22.setAaz159(((Ac02)ac02InfoList.get(0)).getAaz159());
/* 113 */           ac22.setAaz157(Long.valueOf(HBUtil.getSequence("SQ_AAZ157")));
/* 114 */           ac22.setAae036(HBUtil.getSysdate());
/* 115 */           ac22.setAae011(name);
/* 116 */           sess.save(ac22);
/*     */         } else {
/* 118 */           eventDto.setAaz309("AC21");
/* 119 */           Long aaz308 = null;
/*     */           try {
/* 121 */             aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/* 122 */           } catch (Exception e) {
/* 123 */             throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */           } 
/* 125 */           Ac21 ac21 = new Ac21();
/* 126 */           ac21.setAaa027(((AB02DTO)ab02Lst.get(j)).getAaa027());
/* 127 */           ac21.setAac001(((Ac01)ac01InfoList.get(0)).getAac001());
/* 128 */           ac21.setAae140(((AB02DTO)ab02Lst.get(j)).getAae140());
/* 129 */           ac21.setAac050(dto.getAac050());
/* 130 */           ac21.setAae030(Long.valueOf(dto.getAae030()));
/* 131 */           ac21.setAab050(Long.valueOf(dto.getAae030()));
/* 132 */           ac21.setAic001(Long.valueOf(0L));
/* 133 */           ac21.setAac033(Long.valueOf(dto.getAae030()));
/* 134 */           ac21.setEac086("0");
/* 135 */           ac21.setAae206(Long.valueOf(dto.getAae030().substring(0, 6)));
/* 136 */           Long aaz159 = Long.valueOf(HBUtil.getSequence("SQ_AAZ159"));
/* 137 */           ac21.setAaz159(aaz159);
/* 138 */           ac21.setAaz308(aaz308);
/* 139 */           ac21.setAae036(HBUtil.getSysdate());
/* 140 */           ac21.setAae011(name);
/* 141 */           if (Long.valueOf(dto.getAae030()).longValue() > DateUtil.sysDateToNum().longValue()) {
/* 142 */             throw new AppException("鍙樺姩鏃堕棿澶т簬缁忓姙鏃堕棿锛?);
/*     */           }
/* 144 */           ac21.setEac070("0");
/* 145 */           sess.save(ac21);
/*     */           
/* 147 */           eventDto.setAaz309("AC22");
/* 148 */           Long aaz308_ac22 = null;
/*     */           try {
/* 150 */             aaz308_ac22 = 
/* 151 */               BusinessLogBS.initializeBusEvent(eventDto);
/* 152 */           } catch (Exception e) {
/* 153 */             throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */           } 
/* 155 */           Ac22 ac22 = new Ac22();
/* 156 */           ac22.setAaa027(((AB02DTO)ab02Lst.get(j)).getAaa027());
/* 157 */           ac22.setAaz001(dto.getAaz001());
/* 158 */           ac22.setAac001(((Ac01)ac01InfoList.get(0)).getAac001());
/* 159 */           ac22.setAae140(((AB02DTO)ab02Lst.get(j)).getAae140());
/* 160 */           ac22.setEzd001(((AB02DTO)ab02Lst.get(j)).getEzd001());
/* 161 */           ac22.setEac066(dto.getEac066());
/* 162 */           ac22.setAac050(dto.getAac050());
/* 163 */           ac22.setAac013(ac01dto.getAac013());
/* 164 */           ac22.setAaz289(Long.valueOf(((AB02DTO)ab02Lst.get(j)).getAaz289()));
/* 165 */           ac22.setAab033(((AB02DTO)ab02Lst.get(j)).getAab033());
/* 166 */           ac22.setAae030(Long.valueOf(dto.getAae030()));
/* 167 */           Double aic020 = Double.valueOf(ac01dto.getAic020().doubleValue());
/* 168 */           if (((AB02DTO)dto.getAb02List().get(j)).getAae180_lower().doubleValue() < aic020.doubleValue() && aic020.doubleValue() < ((AB02DTO)dto.getAb02List().get(j)).getAae180_upper().doubleValue()) {
/* 169 */             ac22.setAic020(aic020);
/* 170 */           } else if (((AB02DTO)dto.getAb02List().get(j)).getAae180_lower().doubleValue() > aic020.doubleValue() || ((AB02DTO)dto.getAb02List().get(j)).getAae180_lower().doubleValue() == aic020.doubleValue()) {
/* 171 */             ac22.setAic020(((AB02DTO)dto.getAb02List().get(j)).getAae180_lower());
/* 172 */           } else if (((AB02DTO)dto.getAb02List().get(j)).getAae180_upper().doubleValue() < aic020.doubleValue() || ((AB02DTO)dto.getAb02List().get(j)).getAae180_upper().doubleValue() == aic020.doubleValue()) {
/* 173 */             ac22.setAic020(((AB02DTO)dto.getAb02List().get(j)).getAae180_upper());
/*     */           } 
/* 175 */           ac22.setAaz308(aaz308_ac22);
/* 176 */           ac22.setAaz159(aaz159);
/* 177 */           ac22.setAaz157(Long.valueOf(HBUtil.getSequence("SQ_AAZ157")));
/* 178 */           ac22.setAae036(HBUtil.getSysdate());
/* 179 */           ac22.setAae011(name);
/* 180 */           sess.save(ac22);
/*     */         } 
/*     */       } 
/*     */       
/* 184 */       blog.writeSbdsUserLog(dto.getAaz001(), aac001);
/*     */     } else {
/* 186 */       for (int j = 0; j < ab02Lst.size(); j++) {
/* 187 */         List<Ac02> ac02InfoList = bs.findAc02(aac001, ((AB02DTO)ab02Lst.get(j)).getAae140());
/* 188 */         if (ac02InfoList != null && !ac02InfoList.isEmpty()) {
/* 189 */           eventDto.setAaz309("AC22");
/* 190 */           Long aaz308_ac22 = null;
/*     */           try {
/* 192 */             aaz308_ac22 = 
/* 193 */               BusinessLogBS.initializeBusEvent(eventDto);
/* 194 */           } catch (Exception e) {
/* 195 */             throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */           } 
/* 197 */           Ac22 ac22 = new Ac22();
/* 198 */           ac22.setAaa027(((AB02DTO)ab02Lst.get(j)).getAaa027());
/* 199 */           ac22.setAaz001(dto.getAaz001());
/* 200 */           ac22.setAac001(((Ac01)ac01InfoList.get(0)).getAac001());
/* 201 */           ac22.setAae140(((AB02DTO)ab02Lst.get(j)).getAae140());
/* 202 */           ac22.setEzd001(((AB02DTO)ab02Lst.get(j)).getEzd001());
/* 203 */           ac22.setEac066(dto.getEac066());
/* 204 */           ac22.setAac050(dto.getAac050());
/* 205 */           ac22.setAac013(ac01dto.getAac013());
/* 206 */           ac22.setAaz289(Long.valueOf(((AB02DTO)ab02Lst.get(j)).getAaz289()));
/* 207 */           ac22.setAab033(((AB02DTO)ab02Lst.get(j)).getAab033());
/* 208 */           if (((AB02DTO)ab02Lst.get(j)).getAae140().equals("10") || ((AB02DTO)ab02Lst.get(j)).getAae140().equals("11") || (dto.getAaz001().toString().equalsIgnoreCase("1169") && (((AB02DTO)ab02Lst.get(j)).getAae140().equals("20") || ((AB02DTO)ab02Lst.get(j)).getAae140().equals("21")))) {
/* 209 */             ac22.setAae030(Long.valueOf(ac01dto.getAlerttime().longValue()));
/*     */           } else {
/* 211 */             ac22.setAae030(Long.valueOf(dto.getAae030()));
/*     */           } 
/* 213 */           Double aic020 = Double.valueOf(ac01dto.getAic020().doubleValue());
/* 214 */           if (((AB02DTO)dto.getAb02List().get(j)).getAae180_lower().doubleValue() < aic020.doubleValue() && aic020.doubleValue() < ((AB02DTO)dto.getAb02List().get(j)).getAae180_upper().doubleValue()) {
/* 215 */             ac22.setAic020(aic020);
/* 216 */           } else if (((AB02DTO)dto.getAb02List().get(j)).getAae180_lower().doubleValue() > aic020.doubleValue() || ((AB02DTO)dto.getAb02List().get(j)).getAae180_lower().doubleValue() == aic020.doubleValue()) {
/* 217 */             ac22.setAic020(((AB02DTO)dto.getAb02List().get(j)).getAae180_lower());
/* 218 */           } else if (((AB02DTO)dto.getAb02List().get(j)).getAae180_upper().doubleValue() < aic020.doubleValue() || ((AB02DTO)dto.getAb02List().get(j)).getAae180_upper().doubleValue() == aic020.doubleValue()) {
/* 219 */             ac22.setAic020(((AB02DTO)dto.getAb02List().get(j)).getAae180_upper());
/*     */           } 
/* 221 */           ac22.setAaz308(aaz308_ac22);
/* 222 */           ac22.setAaz159(((Ac02)ac02InfoList.get(0)).getAaz159());
/* 223 */           ac22.setAaz157(Long.valueOf(HBUtil.getSequence("SQ_AAZ157")));
/* 224 */           ac22.setAae036(HBUtil.getSysdate());
/* 225 */           ac22.setAae011(name);
/* 226 */           sess.save(ac22);
/*     */         } else {
/* 228 */           eventDto.setAaz309("AC21");
/* 229 */           Long aaz308 = null;
/*     */           try {
/* 231 */             aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/* 232 */           } catch (Exception e) {
/* 233 */             throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */           } 
/* 235 */           Ac21 ac21 = new Ac21();
/* 236 */           ac21.setAaa027(((AB02DTO)ab02Lst.get(j)).getAaa027());
/* 237 */           ac21.setAac001(((Ac01)ac01InfoList.get(0)).getAac001());
/* 238 */           ac21.setAae140(((AB02DTO)ab02Lst.get(j)).getAae140());
/* 239 */           ac21.setAac050(dto.getAac050());
/* 240 */           ac21.setAae030(Long.valueOf(dto.getAae030()));
/* 241 */           ac21.setAab050(Long.valueOf(dto.getAae030()));
/* 242 */           ac21.setAic001(Long.valueOf(0L));
/* 243 */           ac21.setAac033(Long.valueOf(dto.getAae030()));
/* 244 */           ac21.setEac086("0");
/* 245 */           ac21.setAae206(Long.valueOf(dto.getAae030().substring(0, 6)));
/* 246 */           Long aaz159 = Long.valueOf(HBUtil.getSequence("SQ_AAZ159"));
/* 247 */           ac21.setAaz159(aaz159);
/* 248 */           ac21.setAaz308(aaz308);
/* 249 */           ac21.setEac070("0");
/* 250 */           ac21.setAae036(HBUtil.getSysdate());
/* 251 */           ac21.setAae011(name);
/* 252 */           if (Long.valueOf(dto.getAae030()).longValue() > DateUtil.sysDateToNum().longValue()) {
/* 253 */             throw new AppException("鍙樺姩鏃堕棿澶т簬缁忓姙鏃堕棿锛?);
/*     */           }
/* 255 */           ac21.setEac070(dto.getEac070());
/* 256 */           sess.save(ac21);
/*     */           
/* 258 */           eventDto.setAaz309("AC22");
/* 259 */           Long aaz308_ac22 = null;
/*     */           try {
/* 261 */             aaz308_ac22 = 
/* 262 */               BusinessLogBS.initializeBusEvent(eventDto);
/* 263 */           } catch (Exception e) {
/* 264 */             throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */           } 
/* 266 */           Ac22 ac22 = new Ac22();
/* 267 */           ac22.setAaa027(((AB02DTO)ab02Lst.get(j)).getAaa027());
/* 268 */           ac22.setAaz001(dto.getAaz001());
/* 269 */           ac22.setAac001(((Ac01)ac01InfoList.get(0)).getAac001());
/* 270 */           ac22.setAae140(((AB02DTO)ab02Lst.get(j)).getAae140());
/* 271 */           ac22.setEzd001(((AB02DTO)ab02Lst.get(j)).getEzd001());
/* 272 */           ac22.setEac066(dto.getEac066());
/* 273 */           ac22.setAac050(dto.getAac050());
/* 274 */           ac22.setAac013(ac01dto.getAac013());
/* 275 */           ac22.setAaz289(Long.valueOf(((AB02DTO)ab02Lst.get(j)).getAaz289()));
/* 276 */           ac22.setAab033(((AB02DTO)ab02Lst.get(j)).getAab033());
/* 277 */           ac22.setAae030(Long.valueOf(dto.getAae030()));
/* 278 */           Double aic020 = Double.valueOf(ac01dto.getAic020().doubleValue());
/* 279 */           if (((AB02DTO)dto.getAb02List().get(j)).getAae180_lower().doubleValue() < aic020.doubleValue() && aic020.doubleValue() < ((AB02DTO)dto.getAb02List().get(j)).getAae180_upper().doubleValue()) {
/* 280 */             ac22.setAic020(aic020);
/* 281 */           } else if (((AB02DTO)dto.getAb02List().get(j)).getAae180_lower().doubleValue() > aic020.doubleValue() || ((AB02DTO)dto.getAb02List().get(j)).getAae180_lower().doubleValue() == aic020.doubleValue()) {
/* 282 */             ac22.setAic020(((AB02DTO)dto.getAb02List().get(j)).getAae180_lower());
/* 283 */           } else if (((AB02DTO)dto.getAb02List().get(j)).getAae180_upper().doubleValue() < aic020.doubleValue() || ((AB02DTO)dto.getAb02List().get(j)).getAae180_upper().doubleValue() == aic020.doubleValue()) {
/* 284 */             ac22.setAic020(((AB02DTO)dto.getAb02List().get(j)).getAae180_upper());
/*     */           } 
/* 286 */           ac22.setAaz308(aaz308_ac22);
/* 287 */           ac22.setAaz159(aaz159);
/* 288 */           ac22.setAaz157(Long.valueOf(HBUtil.getSequence("SQ_AAZ157")));
/* 289 */           ac22.setAae036(HBUtil.getSysdate());
/* 290 */           ac22.setAae011(name);
/* 291 */           sess.save(ac22);
/*     */         } 
/*     */       } 
/* 294 */       blog.writeSbdsUserLog(dto.getAaz001(), aac001);
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 299 */     return null;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void updateAc20Ea31(Long aac001) throws AppException {
/* 581 */     HBSession sess = HBUtil.getHBSession();
/* 582 */     SysCal syscal = new SysCal();
/* 583 */     String name = SysUtil.getCacheCurrentUser().getUser().getUsername();
/* 584 */     BusinessLogDTO logDto = new BusinessLogDTO();
/* 585 */     logDto.setAaa121("A21053");
/* 586 */     Long aaz002 = null;
/*     */     try {
/* 588 */       aaz002 = BusinessLogBS.initializeBusLog("A21053", "1");
/* 589 */     } catch (Exception e) {
/* 590 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!", e);
/*     */     } 
/* 592 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/* 593 */     eventDto.setAaz002(aaz002);
/* 594 */     eventDto.setAaz309("AC05");
/* 595 */     Long aaz308 = null;
/* 596 */     Query query = sess.createQuery("from Ac20 a where a.aac001=:aac001 and a.aae140 in ('20','21') and a.aac031='1'");
/* 597 */     query.setLong("aac001", aac001.longValue());
/* 598 */     List<Ac20> acLst = query.list();
/* 599 */     if (acLst != null && !acLst.isEmpty()) {
/* 600 */       for (int i = 0; i < acLst.size(); i++) {
/* 601 */         Ac20 ac20 = acLst.get(i);
/*     */         try {
/* 603 */           aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/* 604 */         } catch (Exception e) {
/* 605 */           throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */         } 
/* 607 */         Ac05 ac05 = new Ac05();
/* 608 */         ac05.setAaz308(aaz308);
/* 609 */         ac05.setAac050("31");
/* 610 */         ac05.setAaz159(ac20.getAaz159());
/* 611 */         ac05.setAaz157(ac20.getAaz157());
/* 612 */         ac05.setAae035(syscal.getOpym());
/* 613 */         ac05.setAae160("100");
/* 614 */         ac05.setAae036(HBUtil.getSysdate());
/* 615 */         ac05.setAae011(name);
/* 616 */         sess.save(ac05);
/*     */         
/* 618 */         Ac24 ac24 = new Ac24();
/* 619 */         ac24.setAaz308(aaz308);
/* 620 */         ac24.setEae001("AC20");
/* 621 */         ac24.setAaz162(Long.valueOf(HBUtil.getSequence("SQ_AAZ162")));
/* 622 */         ac24.setAae122("AAC031");
/* 623 */         ac24.setAae123("1");
/* 624 */         ac24.setAae124("3");
/* 625 */         ac24.setAae121("涓汉缂磋垂鐘舵€?);
/* 626 */         sess.save(ac24);
/*     */         
/* 628 */         Ea31 ea31 = new Ea31();
/* 629 */         CopyIgnoreProperty.copy(ac20, ea31);
/* 630 */         ac20.setAac031("3");
/* 631 */         ac20.setAaz308(aaz308);
/* 632 */         ac20.setAae002(syscal.getOpym());
/* 633 */         ac20.setAae036(syscal.getSysdate());
/* 634 */         sess.update(ac20);
/* 635 */         ea31.setAaz308(aaz308);
/* 636 */         ea31.setEac123(Long.valueOf(HBUtil.getSequence("SQ_EAC123")));
/* 637 */         ea31.setAae031(syscal.getOpym());
/* 638 */         ea31.setAae002(syscal.getOpym());
/* 639 */         ea31.setAae036(syscal.getSysdate());
/* 640 */         sess.save(ea31);
/*     */       } 
/*     */     } else {
/* 643 */       Query query_ac25 = sess.createQuery("from Ac25 a where a.aac001=:aac001 and a.aae140 in ('20','21') and a.aac031='1'");
/* 644 */       query_ac25.setLong("aac001", aac001.longValue());
/* 645 */       List<Ac25> acLsts = query.list();
/* 646 */       if (acLsts != null && !acLsts.isEmpty()) {
/* 647 */         for (int i = 0; i < acLsts.size(); i++) {
/* 648 */           Ac25 ac25 = acLsts.get(i);
/*     */           try {
/* 650 */             aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/* 651 */           } catch (Exception e) {
/* 652 */             throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */           } 
/* 654 */           Ac05 ac05 = new Ac05();
/* 655 */           ac05.setAaz308(aaz308);
/* 656 */           ac05.setAac050("31");
/* 657 */           ac05.setAaz159(ac25.getAaz159());
/* 658 */           ac05.setAaz157(ac25.getAaz157());
/* 659 */           ac05.setAae035(syscal.getOpym());
/* 660 */           ac05.setAae160("100");
/* 661 */           ac05.setAae036(HBUtil.getSysdate());
/* 662 */           ac05.setAae011(name);
/* 663 */           sess.save(ac05);
/*     */           
/* 665 */           Ac24 ac24 = new Ac24();
/* 666 */           ac24.setAaz308(aaz308);
/* 667 */           ac24.setEae001("AC20");
/* 668 */           ac24.setAaz162(Long.valueOf(HBUtil.getSequence("SQ_AAZ162")));
/* 669 */           ac24.setAae122("AAC031");
/* 670 */           ac24.setAae123("1");
/* 671 */           ac24.setAae124("3");
/* 672 */           ac24.setAae121("涓汉缂磋垂鐘舵€?);
/* 673 */           sess.save(ac24);
/*     */           
/* 675 */           Ea31 ea31 = new Ea31();
/* 676 */           CopyIgnoreProperty.copy(ac25, ea31);
/* 677 */           ac25.setAac031("3");
/* 678 */           ac25.setAae002(syscal.getOpym());
/* 679 */           ac25.setAaz308(aaz308);
/* 680 */           sess.update(ac25);
/* 681 */           ea31.setAaz308(aaz308);
/* 682 */           ea31.setEac123(Long.valueOf(HBUtil.getSequence("SQ_EAC123")));
/* 683 */           ea31.setAae031(syscal.getOpym());
/* 684 */           ea31.setAae002(syscal.getOpym());
/* 685 */           sess.save(ea31);
/*     */         } 
/*     */       }
/* 688 */       sess.flush();
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\insuredmgmt\medicareaddereg\MedicareAdderegEvenBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
