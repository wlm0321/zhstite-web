/*     */ package WEB.com.insigma.siis.local.business.fundcollect.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.CollectRuleDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.UnitsPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessEventDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.Ac43InfoDTO;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Ac36;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Ac37;
/*     */ import com.insigma.siis.local.module.fundcollection.contrbaseadjapply.Ab02DataDTO;
/*     */ import com.insigma.siis.local.module.fundcollection.contrbaseadjapply.Ac01DataDTO;
/*     */ import com.insigma.siis.local.module.fundcollection.contrbaseadjapply.ContrBaseAdjBathApplDTO;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.sql.CallableStatement;
/*     */ import java.sql.SQLException;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ContrBaseAdjBathApplEventBS
/*     */   extends BSSupport
/*     */ {
/*     */   public void audit(Long aaz308) throws AppException {
/*  31 */     SysCal syscal = new SysCal();
/*  32 */     Long aae002 = syscal.getOpym();
/*  33 */     String name = SysUtil.getCacheCurrentUser().getUser().getUsername();
/*  34 */     HBSession session = HBUtil.getHBSession();
/*  35 */     CallableStatement proc = null;
/*  36 */     String msg = "";
/*     */     try {
/*  38 */       proc = session
/*  39 */         .connection()
/*  40 */         .prepareCall(
/*  41 */           "{ call SBP_FUNDCOLLECT.p_Contrbaseadj(?,?,?,?,?,?)}");
/*  42 */       proc.setLong(1, aaz308.longValue());
/*  43 */       proc.setLong(2, aae002.longValue());
/*  44 */       proc.setString(3, "A20013");
/*  45 */       proc.setString(4, name);
/*  46 */       proc.registerOutParameter(5, 4);
/*  47 */       proc.registerOutParameter(6, 12);
/*  48 */       proc.execute();
/*  49 */       Integer ret = Integer.valueOf(proc.getInt(5));
/*  50 */       msg = proc.getString(6);
/*  51 */       if (ret.intValue() == -1) {
/*  52 */         throw new AppException(msg);
/*     */       }
/*  54 */       session.flush();
/*  55 */     } catch (Exception e) {
/*  56 */       throw new AppException(msg, e);
/*     */     } finally {
/*     */       try {
/*  59 */         if (proc != null)
/*  60 */           proc.close(); 
/*  61 */       } catch (SQLException ex) {
/*  62 */         throw new AppException("", ex);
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
/*     */   public Object save(ContrBaseAdjBathApplDTO dto) throws AppException {
/*  76 */     HBSession sess = HBUtil.getHBSession();
/*  77 */     UnitsPublicBS bs = new UnitsPublicBS();
/*  78 */     SysCal syscal = new SysCal();
/*     */     
/*  80 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/*  81 */     eventDto.setAaz002(dto.getAaz002());
/*  82 */     if (!dto.getEae013().equals("1") && dto.getEac156().equals("1")) {
/*  83 */       List<Ac01DataDTO> ac01List = dto.getAc01DataList();
/*  84 */       List<Ab02DataDTO> ab02List = dto.getAb02DataList();
/*  85 */       for (int i = 0; i < ac01List.size(); i++) {
/*  86 */         Double aic020 = ((Ac01DataDTO)ac01List.get(i)).getAic020();
/*  87 */         for (int j = 0; j < ab02List.size(); j++) {
/*  88 */           String aae140 = ((Ab02DataDTO)ab02List.get(j)).getAae140();
/*  89 */           Ac20 ac20 = bs.checkInsure(((Ac01DataDTO)ac01List.get(i)).getAac001(), aae140, dto.getAaz001());
/*  90 */           if (ac20 != null) {
/*  91 */             CollectRuleDTO ruledto = bs.getAic020ByPayBaseControl(ac20.getAaz289(), syscal.getOpym());
/*  92 */             eventDto.setAaz309("AC36");
/*  93 */             Long aaz308 = null;
/*     */             try {
/*  95 */               aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/*  96 */             } catch (Exception e) {
/*  97 */               throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */             } 
/*  99 */             Ac36 ac36 = new Ac36();
/* 100 */             ac36.setAaz308(aaz308);
/* 101 */             ac36.setAaz001(ac20.getAaz001());
/* 102 */             ac36.setAac001(ac20.getAac001());
/* 103 */             ac36.setAaz159(ac20.getAaz159());
/* 104 */             ac36.setAaz157(ac20.getAaz157());
/* 105 */             ac36.setAae140(ac20.getAae140());
/* 106 */             ac36.setEzd001(ac20.getEzd001());
/*     */             
/* 108 */             if (ruledto.getAae180_lower().doubleValue() < aic020.doubleValue() && aic020.doubleValue() < ruledto.getAae180_upper().doubleValue()) {
/* 109 */               ac36.setEac084(aic020);
/* 110 */             } else if (ruledto.getAae180_lower().doubleValue() >= aic020.doubleValue()) {
/* 111 */               ac36.setEac084(ruledto.getAae180_lower());
/* 112 */             } else if (ruledto.getAae180_upper().doubleValue() <= aic020.doubleValue()) {
/* 113 */               ac36.setEac084(ruledto.getAae180_upper());
/*     */             } 
/* 115 */             ac36.setAab033(dto.getAab033());
/* 116 */             ac36.setEaa035(dto.getEaa035());
/* 117 */             ac36.setEaz133(dto.getEaz133());
/* 118 */             ac36.setEae013(dto.getEae013());
/* 119 */             ac36.setEac156(dto.getEac156());
/* 120 */             sess.save(ac36);
/*     */           } 
/*     */         } 
/*     */       } 
/* 124 */     } else if (dto.getEae013().equals("1") && dto.getEac156().equals("1")) {
/* 125 */       List<Ac01DataDTO> ac01List = dto.getAc01DataList();
/* 126 */       List<Long> timeList = dto.getTimeList();
/* 127 */       List<Ab02DataDTO> ab02List = dto.getAb02DataList();
/* 128 */       for (int j = 0; j < ab02List.size(); j++) {
/* 129 */         String aae140 = ((Ab02DataDTO)ab02List.get(j)).getAae140();
/* 130 */         for (int k = 0; k < ac01List.size(); k++) {
/* 131 */           Double aic020 = ((Ac01DataDTO)ac01List.get(k)).getAic020();
/* 132 */           Ac20 ac20 = bs.checkInsure(((Ac01DataDTO)ac01List.get(k)).getAac001(), aae140, dto.getAaz001());
/* 133 */           if (ac20 != null) {
/* 134 */             CollectRuleDTO ruledto = bs.getAic020ByPayBaseControl(ac20.getAaz289(), syscal.getOpym());
/* 135 */             if (aae140.equals("10") || aae140.equals("11") || aae140.equals("50")) {
/* 136 */               List<Ac43InfoDTO> ac43List = bs.checkAc43(((Ac01DataDTO)ac01List.get(k)).getAac001(), timeList, aae140, dto.getAaz001());
/* 137 */               if (ac43List == null || ac43List.isEmpty()) {
/* 138 */                 eventDto.setAaz309("AC36");
/* 139 */                 Long aaz308 = null;
/*     */                 try {
/* 141 */                   aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/* 142 */                 } catch (Exception e) {
/* 143 */                   throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */                 } 
/* 145 */                 Ac36 ac36 = new Ac36();
/* 146 */                 ac36.setAaz308(aaz308);
/* 147 */                 ac36.setAaz001(ac20.getAaz001());
/* 148 */                 ac36.setAac001(ac20.getAac001());
/* 149 */                 ac36.setAaz159(ac20.getAaz159());
/* 150 */                 ac36.setAaz157(ac20.getAaz157());
/* 151 */                 ac36.setAae140(ac20.getAae140());
/* 152 */                 ac36.setEzd001(ac20.getEzd001());
/*     */                 
/* 154 */                 if (ruledto.getAae180_lower().doubleValue() < aic020.doubleValue() && aic020.doubleValue() < ruledto.getAae180_upper().doubleValue()) {
/* 155 */                   ac36.setEac084(aic020);
/* 156 */                 } else if (ruledto.getAae180_lower().doubleValue() >= aic020.doubleValue()) {
/* 157 */                   ac36.setEac084(ruledto.getAae180_lower());
/* 158 */                 } else if (ruledto.getAae180_upper().doubleValue() <= aic020.doubleValue()) {
/* 159 */                   ac36.setEac084(ruledto.getAae180_upper());
/*     */                 } 
/* 161 */                 ac36.setAab033(dto.getAab033());
/* 162 */                 ac36.setEaa035(dto.getEaa035());
/* 163 */                 ac36.setEaz133(dto.getEaz133());
/* 164 */                 ac36.setEae013(dto.getEae013());
/* 165 */                 ac36.setEac156(dto.getEac156());
/* 166 */                 sess.save(ac36);
/*     */               } else {
/*     */                 
/* 169 */                 eventDto.setAaz309("AC36");
/* 170 */                 Long aaz308 = null;
/*     */                 try {
/* 172 */                   aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/* 173 */                 } catch (Exception e) {
/* 174 */                   throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */                 } 
/* 176 */                 Ac36 ac36 = new Ac36();
/* 177 */                 ac36.setAaz308(aaz308);
/* 178 */                 ac36.setAaz001(ac20.getAaz001());
/* 179 */                 ac36.setAac001(ac20.getAac001());
/* 180 */                 ac36.setAaz159(ac20.getAaz159());
/* 181 */                 ac36.setAaz157(ac20.getAaz157());
/* 182 */                 ac36.setAae140(ac20.getAae140());
/* 183 */                 ac36.setEzd001(ac20.getEzd001());
/*     */                 
/* 185 */                 if (ruledto.getAae180_lower().doubleValue() < aic020.doubleValue() && aic020.doubleValue() < ruledto.getAae180_upper().doubleValue()) {
/* 186 */                   ac36.setEac084(aic020);
/* 187 */                 } else if (ruledto.getAae180_lower().doubleValue() >= aic020.doubleValue()) {
/* 188 */                   ac36.setEac084(ruledto.getAae180_lower());
/* 189 */                 } else if (ruledto.getAae180_upper().doubleValue() <= aic020.doubleValue()) {
/* 190 */                   ac36.setEac084(ruledto.getAae180_upper());
/*     */                 } 
/*     */                 
/* 193 */                 ac36.setAab033(dto.getAab033());
/* 194 */                 ac36.setEaa035(dto.getEaa035());
/* 195 */                 ac36.setEaz133(dto.getEaz133());
/* 196 */                 ac36.setEae013(dto.getEae013());
/* 197 */                 ac36.setEac156(dto.getEac156());
/* 198 */                 sess.save(ac36);
/*     */                 
/* 200 */                 for (int l = 0; l < ac43List.size(); l++) {
/* 201 */                   Double eac085 = Double.valueOf(ac36.getEac084().doubleValue() - ((Ac43InfoDTO)ac43List.get(l)).getAic020().doubleValue());
/* 202 */                   Ac37 ac37 = new Ac37();
/* 203 */                   ac37.setAaz183(Long.valueOf(HBUtil.getSequence("SQ_AAZ183")));
/* 204 */                   ac37.setAaz308(aaz308);
/* 205 */                   ac37.setAaa027(ac20.getAaa027());
/* 206 */                   ac37.setAae003(((Ac43InfoDTO)ac43List.get(l)).getAae003());
/* 207 */                   ac37.setAae140(aae140);
/* 208 */                   ac37.setEzd001(((Ac43InfoDTO)ac43List.get(l)).getEzd001());
/* 209 */                   ac37.setEac085(eac085);
/* 210 */                   sess.save(ac37);
/*     */                 } 
/*     */               } 
/*     */             } else {
/* 214 */               eventDto.setAaz309("AC36");
/* 215 */               Long aaz308 = null;
/*     */               try {
/* 217 */                 aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/* 218 */               } catch (Exception e) {
/* 219 */                 throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */               } 
/* 221 */               Ac36 ac36 = new Ac36();
/* 222 */               ac36.setAaz308(aaz308);
/* 223 */               ac36.setAaz001(ac20.getAaz001());
/* 224 */               ac36.setAac001(ac20.getAac001());
/* 225 */               ac36.setAaz159(ac20.getAaz159());
/* 226 */               ac36.setAaz157(ac20.getAaz157());
/* 227 */               ac36.setAae140(ac20.getAae140());
/* 228 */               ac36.setEzd001(ac20.getEzd001());
/*     */               
/* 230 */               if (ruledto.getAae180_lower().doubleValue() < aic020.doubleValue() && aic020.doubleValue() < ruledto.getAae180_upper().doubleValue()) {
/* 231 */                 ac36.setEac084(aic020);
/* 232 */               } else if (ruledto.getAae180_lower().doubleValue() >= aic020.doubleValue()) {
/* 233 */                 ac36.setEac084(ruledto.getAae180_lower());
/* 234 */               } else if (ruledto.getAae180_upper().doubleValue() <= aic020.doubleValue()) {
/* 235 */                 ac36.setEac084(ruledto.getAae180_upper());
/*     */               } 
/* 237 */               ac36.setAab033(dto.getAab033());
/* 238 */               ac36.setEaa035(dto.getEaa035());
/* 239 */               ac36.setEaz133(dto.getEaz133());
/* 240 */               ac36.setEae013(dto.getEae013());
/* 241 */               ac36.setEac156(dto.getEac156());
/* 242 */               sess.save(ac36);
/*     */             } 
/*     */           } 
/*     */         } 
/*     */       } 
/* 247 */     } else if (dto.getEae013().equals("1") && !dto.getEac156().equals("1")) {
/* 248 */       List<Ac01DataDTO> ac01List = dto.getAc01DataList();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 254 */       List<Long> timeList = dto.getTimeList();
/* 255 */       List<Ab02DataDTO> ab02List = dto.getAb02DataList();
/* 256 */       for (int j = 0; j < ab02List.size(); j++) {
/* 257 */         String aae140 = ((Ab02DataDTO)ab02List.get(j)).getAae140();
/* 258 */         if (aae140.equals("10") || aae140.equals("11") || aae140.equals("50")) {
/* 259 */           for (int k = 0; k < ac01List.size(); k++) {
/* 260 */             Double aic020 = ((Ac01DataDTO)ac01List.get(k)).getAic020();
/* 261 */             Ac20 ac20 = bs.checkInsure(((Ac01DataDTO)ac01List.get(k)).getAac001(), aae140, dto.getAaz001());
/* 262 */             if (ac20 != null) {
/* 263 */               CollectRuleDTO ruledto = bs.getAic020ByPayBaseControl(ac20.getAaz289(), syscal.getOpym());
/* 264 */               List<Ac43InfoDTO> ac43List = bs.checkAc43(((Ac01DataDTO)ac01List.get(k)).getAac001(), timeList, aae140, dto.getAaz001());
/* 265 */               if (ac43List != null && !ac43List.isEmpty()) {
/* 266 */                 eventDto.setAaz309("AC36");
/* 267 */                 Long aaz308 = null;
/*     */                 try {
/* 269 */                   aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/* 270 */                 } catch (Exception e) {
/* 271 */                   throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */                 } 
/* 273 */                 Ac36 ac36 = new Ac36();
/* 274 */                 ac36.setAaz308(aaz308);
/* 275 */                 ac36.setAaz001(ac20.getAaz001());
/* 276 */                 ac36.setAac001(ac20.getAac001());
/* 277 */                 ac36.setAaz159(ac20.getAaz159());
/* 278 */                 ac36.setAaz157(ac20.getAaz157());
/* 279 */                 ac36.setAae140(ac20.getAae140());
/* 280 */                 ac36.setEzd001(ac20.getEzd001());
/* 281 */                 if (ruledto.getAae180_lower().doubleValue() < aic020.doubleValue() && aic020.doubleValue() < ruledto.getAae180_upper().doubleValue()) {
/* 282 */                   ac36.setEac084(aic020);
/* 283 */                 } else if (ruledto.getAae180_lower().doubleValue() >= aic020.doubleValue()) {
/* 284 */                   ac36.setEac084(ruledto.getAae180_lower());
/* 285 */                 } else if (ruledto.getAae180_upper().doubleValue() <= aic020.doubleValue()) {
/* 286 */                   ac36.setEac084(ruledto.getAae180_upper());
/*     */                 } 
/* 288 */                 ac36.setAab033(dto.getAab033());
/* 289 */                 ac36.setEaa035(dto.getEaa035());
/* 290 */                 ac36.setEaz133(dto.getEaz133());
/* 291 */                 ac36.setEae013(dto.getEae013());
/* 292 */                 ac36.setEac156(dto.getEac156());
/* 293 */                 sess.save(ac36);
/*     */                 
/* 295 */                 for (int l = 0; l < ac43List.size(); l++) {
/* 296 */                   Double eac085 = Double.valueOf(ac36.getEac084().doubleValue() - ((Ac43InfoDTO)ac43List.get(l)).getAic020().doubleValue());
/* 297 */                   Ac37 ac37 = new Ac37();
/* 298 */                   ac37.setAaz183(Long.valueOf(HBUtil.getSequence("SQ_AAZ183")));
/* 299 */                   ac37.setAaz308(aaz308);
/* 300 */                   ac37.setAaa027(ac20.getAaa027());
/* 301 */                   ac37.setAae003(((Ac43InfoDTO)ac43List.get(l)).getAae003());
/* 302 */                   ac37.setAae140(aae140);
/* 303 */                   ac37.setEzd001(((Ac43InfoDTO)ac43List.get(l)).getEzd001());
/* 304 */                   ac37.setEac085(eac085);
/* 305 */                   sess.save(ac37);
/*     */                 } 
/*     */               } 
/*     */             } 
/*     */           } 
/*     */         }
/*     */       } 
/*     */     } 
/* 313 */     return null;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\fundcollect\bs\ContrBaseAdjBathApplEventBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
