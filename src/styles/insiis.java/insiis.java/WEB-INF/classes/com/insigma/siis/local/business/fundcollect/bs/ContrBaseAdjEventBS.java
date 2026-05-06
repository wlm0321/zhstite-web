/*     */ package WEB.com.insigma.siis.local.business.fundcollect.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.UnitsPublicBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessEventDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.Ac43InfoDTO;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Ac36;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Ac37;
/*     */ import com.insigma.siis.local.module.fundcollection.contrbaseadjapply.Ac20DataDTO;
/*     */ import com.insigma.siis.local.module.fundcollection.contrbaseadjapply.ContrBaseAdjDTO;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.sql.CallableStatement;
/*     */ import java.sql.SQLException;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ContrBaseAdjEventBS
/*     */   extends BSSupport
/*     */ {
/*     */   public void audit(Long aaz308) throws AppException {
/*  33 */     SysCal syscal = new SysCal();
/*  34 */     Long aae002 = syscal.getOpym();
/*  35 */     String name = SysUtil.getCacheCurrentUser().getUser().getUsername();
/*  36 */     HBSession session = HBUtil.getHBSession();
/*  37 */     CallableStatement proc = null;
/*  38 */     String msg = "";
/*     */     try {
/*  40 */       proc = session
/*  41 */         .connection()
/*  42 */         .prepareCall(
/*  43 */           "{ call SBP_FUNDCOLLECT.p_Contrbaseadj(?,?,?,?,?,?)}");
/*  44 */       proc.setLong(1, aaz308.longValue());
/*  45 */       proc.setLong(2, aae002.longValue());
/*  46 */       proc.setString(3, "A20013");
/*  47 */       proc.setString(4, name);
/*  48 */       proc.registerOutParameter(5, 4);
/*  49 */       proc.registerOutParameter(6, 12);
/*  50 */       proc.execute();
/*  51 */       Integer ret = Integer.valueOf(proc.getInt(5));
/*  52 */       msg = proc.getString(6);
/*  53 */       if (ret.intValue() == -1) {
/*  54 */         throw new AppException(msg);
/*     */       }
/*  56 */       session.flush();
/*  57 */     } catch (Exception e) {
/*  58 */       throw new AppException(msg, e);
/*     */     } finally {
/*     */       try {
/*  61 */         if (proc != null)
/*  62 */           proc.close(); 
/*  63 */       } catch (SQLException ex) {
/*  64 */         throw new AppException("", ex);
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
/*     */   public Object save(ContrBaseAdjDTO dto) throws AppException {
/*  78 */     HBSession sess = HBUtil.getHBSession();
/*  79 */     UnitsPublicBS bs = new UnitsPublicBS();
/*     */     
/*  81 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/*  82 */     eventDto.setAaz002(dto.getAaz002());
/*  83 */     if (!dto.getEae013().equals("1") && dto.getEac156().equals("1")) {
/*  84 */       List<Ac20DataDTO> ac20List = dto.getAc20DataList();
/*  85 */       for (int i = 0; i < ac20List.size(); i++) {
/*  86 */         String aae140 = ((Ac20DataDTO)ac20List.get(i)).getAae140();
/*  87 */         String ezd001 = ((Ac20DataDTO)ac20List.get(i)).getEzd001();
/*  88 */         eventDto.setAaz309("AC36");
/*  89 */         Long aaz308 = null;
/*     */         try {
/*  91 */           aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/*  92 */         } catch (Exception e) {
/*  93 */           throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */         } 
/*  95 */         Ac36 ac36 = new Ac36();
/*  96 */         ac36.setAaz308(aaz308);
/*  97 */         ac36.setAaz001(dto.getAaz001());
/*  98 */         ac36.setAac001(dto.getAac001());
/*  99 */         ac36.setAaz159(((Ac20DataDTO)dto.getAc20DataList().get(i)).getAaz159());
/* 100 */         ac36.setAaz157(((Ac20DataDTO)dto.getAc20DataList().get(i)).getAaz157());
/* 101 */         ac36.setAae140(aae140);
/* 102 */         ac36.setEzd001(ezd001);
/* 103 */         ac36.setEac084(Double.valueOf(((Ac20DataDTO)dto.getAc20DataList().get(i)).getAic020().doubleValue()));
/* 104 */         ac36.setAab033(dto.getAab033());
/* 105 */         ac36.setEaa035(dto.getEaa035());
/* 106 */         ac36.setEaz133(dto.getEaz133());
/* 107 */         ac36.setEae013(dto.getEae013());
/* 108 */         ac36.setEac156(dto.getEac156());
/* 109 */         sess.save(ac36);
/*     */       } 
/* 111 */     } else if (dto.getEae013().equals("1") && dto.getEac156().equals("1")) {
/* 112 */       List<Ac20DataDTO> ac20List = dto.getAc20DataList();
/* 113 */       List<Long> timeList = dto.getTimeDataList();
/* 114 */       for (int i = 0; i < ac20List.size(); i++) {
/* 115 */         String aae140 = ((Ac20DataDTO)ac20List.get(i)).getAae140();
/* 116 */         String ezd001 = ((Ac20DataDTO)ac20List.get(i)).getEzd001();
/*     */         
/* 118 */         if (aae140.equals("11") || aae140.equals("20") || aae140.equals("40")) {
/* 119 */           List<Ac43InfoDTO> ac43List = bs.checkAc43Info(dto.getAac001(), timeList, aae140, ezd001, dto.getAaz001());
/* 120 */           if (ac43List != null && !ac43List.isEmpty()) {
/* 121 */             eventDto.setAaz309("AC36");
/* 122 */             Long aaz308 = null;
/*     */             try {
/* 124 */               aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/* 125 */             } catch (Exception e) {
/* 126 */               throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */             } 
/* 128 */             Ac36 ac36 = new Ac36();
/* 129 */             ac36.setAaz308(aaz308);
/* 130 */             ac36.setAaz001(dto.getAaz001());
/* 131 */             ac36.setAac001(dto.getAac001());
/* 132 */             ac36.setAaz159(((Ac20DataDTO)dto.getAc20DataList().get(i)).getAaz159());
/* 133 */             ac36.setAaz157(((Ac20DataDTO)dto.getAc20DataList().get(i)).getAaz157());
/* 134 */             ac36.setAae140(aae140);
/* 135 */             ac36.setEzd001(ezd001);
/* 136 */             ac36.setEac084(Double.valueOf(((Ac20DataDTO)dto.getAc20DataList().get(i)).getAic020().doubleValue()));
/* 137 */             ac36.setAab033(dto.getAab033());
/* 138 */             ac36.setEaa035(dto.getEaa035());
/* 139 */             ac36.setEaz133(dto.getEaz133());
/* 140 */             ac36.setEae013(dto.getEae013());
/* 141 */             ac36.setEac156(dto.getEac156());
/* 142 */             sess.save(ac36);
/* 143 */             for (int j = 0; j < ac43List.size(); j++) {
/* 144 */               Double eac085 = Double.valueOf(((Ac20DataDTO)dto.getAc20DataList().get(i)).getAic020().doubleValue() - ((Ac43InfoDTO)ac43List.get(j)).getAic020().doubleValue());
/* 145 */               Ac37 ac37 = new Ac37();
/* 146 */               ac37.setAaz183(Long.valueOf(HBUtil.getSequence("SQ_AAZ183")));
/* 147 */               ac37.setAaz308(aaz308);
/* 148 */               ac37.setAaa027(((Ac20DataDTO)dto.getAc20DataList().get(i)).getAaa027());
/* 149 */               ac37.setAae003(((Ac43InfoDTO)ac43List.get(j)).getAae003());
/* 150 */               ac37.setAae140(aae140);
/* 151 */               ac37.setEzd001(ezd001);
/* 152 */               ac37.setEac085(eac085);
/* 153 */               sess.save(ac37);
/*     */             } 
/*     */           } else {
/* 156 */             eventDto.setAaz309("AC36");
/* 157 */             Long aaz308 = null;
/*     */             try {
/* 159 */               aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/* 160 */             } catch (Exception e) {
/* 161 */               throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */             } 
/* 163 */             Ac36 ac36 = new Ac36();
/* 164 */             ac36.setAaz308(aaz308);
/* 165 */             ac36.setAaz001(dto.getAaz001());
/* 166 */             ac36.setAac001(dto.getAac001());
/* 167 */             ac36.setAaz159(((Ac20DataDTO)dto.getAc20DataList().get(i)).getAaz159());
/* 168 */             ac36.setAaz157(((Ac20DataDTO)dto.getAc20DataList().get(i)).getAaz157());
/* 169 */             ac36.setAae140(aae140);
/* 170 */             ac36.setEzd001(ezd001);
/* 171 */             ac36.setEac084(Double.valueOf(((Ac20DataDTO)dto.getAc20DataList().get(i)).getAic020().doubleValue()));
/* 172 */             ac36.setAab033(dto.getAab033());
/* 173 */             ac36.setEaa035(dto.getEaa035());
/* 174 */             ac36.setEaz133(dto.getEaz133());
/* 175 */             ac36.setEae013(dto.getEae013());
/* 176 */             ac36.setEac156(dto.getEac156());
/* 177 */             sess.save(ac36);
/*     */           } 
/*     */         } else {
/* 180 */           eventDto.setAaz309("AC36");
/* 181 */           Long aaz308 = null;
/*     */           try {
/* 183 */             aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/* 184 */           } catch (Exception e) {
/* 185 */             throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */           } 
/* 187 */           Ac36 ac36 = new Ac36();
/* 188 */           ac36.setAaz308(aaz308);
/* 189 */           ac36.setAaz001(dto.getAaz001());
/* 190 */           ac36.setAac001(dto.getAac001());
/* 191 */           ac36.setAaz159(((Ac20DataDTO)dto.getAc20DataList().get(i)).getAaz159());
/* 192 */           ac36.setAaz157(((Ac20DataDTO)dto.getAc20DataList().get(i)).getAaz157());
/* 193 */           ac36.setAae140(aae140);
/* 194 */           ac36.setEzd001(ezd001);
/* 195 */           ac36.setEac084(Double.valueOf(((Ac20DataDTO)dto.getAc20DataList().get(i)).getAic020().doubleValue()));
/* 196 */           ac36.setAab033(dto.getAab033());
/* 197 */           ac36.setEaa035(dto.getEaa035());
/* 198 */           ac36.setEaz133(dto.getEaz133());
/* 199 */           ac36.setEae013(dto.getEae013());
/* 200 */           ac36.setEac156(dto.getEac156());
/* 201 */           sess.save(ac36);
/*     */         }
/*     */       
/*     */       } 
/* 205 */     } else if (dto.getEae013().equals("1") && !dto.getEac156().equals("1")) {
/* 206 */       List<Ac20DataDTO> ac20List = dto.getAc20DataList();
/* 207 */       List<Long> timeList = dto.getTimeDataList();
/* 208 */       for (int i = 0; i < ac20List.size(); i++) {
/* 209 */         String aae140 = ((Ac20DataDTO)ac20List.get(i)).getAae140();
/* 210 */         String ezd001 = ((Ac20DataDTO)ac20List.get(i)).getEzd001();
/*     */         
/* 212 */         if (aae140.equals("11") || aae140.equals("20") || aae140.equals("40")) {
/* 213 */           List<Ac43InfoDTO> ac43List = bs.checkAc43Info(dto.getAac001(), timeList, aae140, ezd001, dto.getAaz001());
/* 214 */           if (ac43List != null && !ac43List.isEmpty()) {
/* 215 */             eventDto.setAaz309("AC36");
/* 216 */             Long aaz308 = null;
/*     */             try {
/* 218 */               aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/* 219 */             } catch (Exception e) {
/* 220 */               throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */             } 
/* 222 */             Ac36 ac36 = new Ac36();
/* 223 */             ac36.setAaz308(aaz308);
/* 224 */             ac36.setAaz001(dto.getAaz001());
/* 225 */             ac36.setAac001(dto.getAac001());
/* 226 */             ac36.setAaz159(((Ac20DataDTO)dto.getAc20DataList().get(i)).getAaz159());
/* 227 */             ac36.setAaz157(((Ac20DataDTO)dto.getAc20DataList().get(i)).getAaz157());
/* 228 */             ac36.setAae140(aae140);
/* 229 */             ac36.setEzd001(ezd001);
/* 230 */             ac36.setEac084(Double.valueOf(((Ac20DataDTO)dto.getAc20DataList().get(i)).getAic020().doubleValue()));
/* 231 */             ac36.setAab033(dto.getAab033());
/* 232 */             ac36.setEaa035(dto.getEaa035());
/* 233 */             ac36.setEaz133(dto.getEaz133());
/* 234 */             ac36.setEae013(dto.getEae013());
/* 235 */             ac36.setEac156(dto.getEac156());
/* 236 */             sess.save(ac36);
/* 237 */             for (int j = 0; j < ac43List.size(); j++) {
/* 238 */               Double eac085 = Double.valueOf(((Ac20DataDTO)dto.getAc20DataList().get(i)).getAic020().doubleValue() - ((Ac43InfoDTO)ac43List.get(j)).getAic020().doubleValue());
/* 239 */               Ac37 ac37 = new Ac37();
/* 240 */               ac37.setAaz183(Long.valueOf(HBUtil.getSequence("SQ_AAZ183")));
/* 241 */               ac37.setAaz308(aaz308);
/* 242 */               ac37.setAaa027(((Ac20DataDTO)dto.getAc20DataList().get(i)).getAaa027());
/* 243 */               ac37.setAae003(((Ac43InfoDTO)ac43List.get(j)).getAae003());
/* 244 */               ac37.setAae140(aae140);
/* 245 */               ac37.setEzd001(ezd001);
/* 246 */               ac37.setEac085(eac085);
/* 247 */               sess.save(ac37);
/*     */             } 
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/* 253 */     return null;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\fundcollect\bs\ContrBaseAdjEventBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
