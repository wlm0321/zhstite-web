/*     */ package WEB.com.insigma.siis.local.module.fundcollection.medicareback;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.UnitsPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac38;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac39;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessEventDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.entity.Ab01;
/*     */ import com.insigma.siis.local.business.finance.entity.Ad10;
/*     */ import com.insigma.siis.local.business.finance.entity.Ad12;
/*     */ import com.insigma.siis.local.business.finance.entity.Ad18;
/*     */ import com.insigma.siis.local.business.zerobalance.FinanceTradeInterface;
/*     */ import com.insigma.siis.local.business.zerobalance.FinanceTradeInterfaceDTO;
/*     */ import com.insigma.siis.local.common.BatchOplog;
/*     */ import com.insigma.siis.local.module.fundcollection.medicareback.MedicareBackDTO;
/*     */ import com.insigma.siis.local.module.fundcollection.medicareback.MedicareBackSaveDTO;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ public class MedicareBackBS
/*     */   extends BSSupport
/*     */ {
/*     */   public void save(MedicareBackSaveDTO dto) throws AppException {
/*  32 */     HBSession session = HBUtil.getHBSession();
/*  33 */     String name = SysUtil.getCacheCurrentUser().getUser().getUsername();
/*  34 */     UnitsPublicBS bs = new UnitsPublicBS();
/*  35 */     SysCal syscal = new SysCal();
/*  36 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/*  37 */     eventDto.setAaz002(dto.getAaz002());
/*  38 */     eventDto.setAaz309("AC39");
/*  39 */     Long ead001 = Long.valueOf(HBUtil.getSequence("SQ_EAD001"));
/*  40 */     Long aaz308 = null;
/*  41 */     List<MedicareBackDTO> list = dto.getAc01Lst();
/*  42 */     Double aic010s = Double.valueOf(0.0D);
/*  43 */     Double aic011s = Double.valueOf(0.0D);
/*  44 */     Double aic012s = Double.valueOf(0.0D);
/*  45 */     Double aic013s = Double.valueOf(0.0D);
/*  46 */     for (int i = 0; i < list.size(); i++) {
/*  47 */       MedicareBackDTO ac01dto = list.get(i);
/*     */       try {
/*  49 */         aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/*  50 */       } catch (Exception e) {
/*  51 */         throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */       } 
/*  53 */       Ac39 ac39 = new Ac39();
/*  54 */       ac39.setAaz308(aaz308);
/*  55 */       ac39.setAaa121(dto.getAaa121());
/*  56 */       ac39.setAac001(ac01dto.getAac001());
/*  57 */       ac39.setAae002(ac01dto.getAae002());
/*  58 */       ac39.setAaz002(dto.getAaz002());
/*  59 */       ac39.setEac070(ac01dto.getEac070());
/*  60 */       ac39.setAic162(ac01dto.getAic162());
/*  61 */       ac39.setAic005(ac01dto.getAic001());
/*  62 */       ac39.setAic002(ac01dto.getAic002());
/*  63 */       ac39.setAic010(ac01dto.getAic010());
/*  64 */       ac39.setAic003(ac01dto.getAic003());
/*  65 */       ac39.setAaa122(dto.getAaa122());
/*  66 */       ac39.setAic011(ac01dto.getAic011());
/*  67 */       ac39.setAic004(ac01dto.getAic004());
/*  68 */       ac39.setAaa123(dto.getAaa123());
/*  69 */       ac39.setAic012(ac01dto.getAic012());
/*  70 */       ac39.setAic020(dto.getAic020());
/*  71 */       ac39.setAae140("20");
/*  72 */       ac39.setEzd001("20");
/*  73 */       ac39.setAae011(name);
/*  74 */       ac39.setAae036(HBUtil.getSysdate());
/*  75 */       ac39.setAic013(ac01dto.getAic013());
/*  76 */       ac39.setAaz001(dto.getAaz001());
/*  77 */       ac39.setEab009(dto.getEab009());
/*  78 */       ac39.setEad001(ead001);
/*  79 */       ac39.setEaa125(dto.getEaa125());
/*  80 */       session.save(ac39);
/*  81 */       session.flush();
/*  82 */       aic010s = Double.valueOf(aic010s.doubleValue() + ac39.getAic010().doubleValue());
/*  83 */       aic011s = Double.valueOf(aic011s.doubleValue() + ac39.getAic011().doubleValue());
/*  84 */       aic012s = Double.valueOf(aic012s.doubleValue() + ac39.getAic012().doubleValue());
/*  85 */       aic013s = Double.valueOf(aic013s.doubleValue() + ac39.getAic013().doubleValue());
/*     */     } 
/*  87 */     Ad10 ad10 = new Ad10();
/*  88 */     ad10.setEad001(ead001);
/*  89 */     ad10.setAae002(syscal.getOpym());
/*  90 */     ad10.setAaz001(dto.getAaz001());
/*  91 */     if (dto.getAaz001().longValue() == 47578L || dto.getAaz001().longValue() == 55170L || dto.getAaz001().longValue() == 59361L || dto.getAaz001().longValue() == 120401L || dto.getAaz001().longValue() == 178861L || dto.getAaz001().longValue() == 206962L) {
/*  92 */       ad10.setAac001(((MedicareBackDTO)dto.getAc01Lst().get(0)).getAac001());
/*     */     } else {
/*  94 */       ad10.setAac001(Long.valueOf(0L));
/*     */     } 
/*  96 */     ad10.setAae140("20");
/*  97 */     ad10.setAaa121(dto.getAaa121());
/*  98 */     ad10.setAab033("3");
/*  99 */     ad10.setAae020(Double.valueOf(0.0D));
/* 100 */     ad10.setAae022(Double.valueOf(aic010s.doubleValue() + aic011s.doubleValue() + aic012s.doubleValue() + aic013s.doubleValue()));
/* 101 */     ad10.setAae024(Double.valueOf(0.0D));
/* 102 */     ad10.setAae026(Double.valueOf(0.0D));
/* 103 */     ad10.setAae028(Double.valueOf(0.0D));
/* 104 */     ad10.setEad168(Double.valueOf(aic010s.doubleValue() + aic011s.doubleValue() + aic012s.doubleValue() + aic013s.doubleValue()));
/* 105 */     ad10.setEad169(Double.valueOf(0.0D));
/* 106 */     ad10.setEad136("0");
/* 107 */     ad10.setAae011(name);
/* 108 */     ad10.setAae036(HBUtil.getSysdate());
/* 109 */     ad10.setAae017("0");
/* 110 */     ad10.setAab084(Double.valueOf(0.0D));
/* 111 */     ad10.setEab024(Double.valueOf(0.0D));
/* 112 */     ad10.setEae054(Double.valueOf(0.0D));
/* 113 */     ad10.setEae055(Double.valueOf(0.0D));
/* 114 */     ad10.setEzd001("20");
/* 115 */     ad10.setEzd401("1");
/* 116 */     ad10.setEzd407(DateUtil.compactStringToDate(dto.getAae003().toString()));
/* 117 */     session.save(ad10);
/* 118 */     Ad12 ad12 = new Ad12();
/* 119 */     ad12.setEad027(Long.valueOf(HBUtil.getSequence("SQ_EAD027")));
/* 120 */     ad12.setEad001(ead001);
/* 121 */     ad12.setAaa157("2F0001");
/* 122 */     ad12.setEad018(aic010s);
/* 123 */     ad12.setEad130("0");
/* 124 */     ad12.setEad167("0");
/* 125 */     session.save(ad12);
/* 126 */     if (aic011s.doubleValue() != 0.0D) {
/* 127 */       Ad12 ad12_1 = new Ad12();
/* 128 */       ad12_1.setEad027(Long.valueOf(HBUtil.getSequence("SQ_EAD027")));
/* 129 */       ad12_1.setEad001(ead001);
/* 130 */       ad12_1.setAaa157("2F0002");
/* 131 */       ad12_1.setEad018(aic011s);
/* 132 */       ad12_1.setEad130("0");
/* 133 */       ad12_1.setEad167("0");
/* 134 */       session.save(ad12_1);
/*     */     } 
/* 136 */     if (aic012s.doubleValue() != 0.0D) {
/* 137 */       Ad12 ad12_2 = new Ad12();
/* 138 */       ad12_2.setEad027(Long.valueOf(HBUtil.getSequence("SQ_EAD027")));
/* 139 */       ad12_2.setEad001(ead001);
/* 140 */       ad12_2.setAaa157("2F0003");
/* 141 */       ad12_2.setEad018(aic012s);
/* 142 */       ad12_2.setEad130("0");
/* 143 */       ad12_2.setEad167("0");
/* 144 */       session.save(ad12_2);
/*     */     } 
/* 146 */     if (aic013s.doubleValue() != 0.0D) {
/* 147 */       Ad12 ad12_3 = new Ad12();
/* 148 */       ad12_3.setEad027(Long.valueOf(HBUtil.getSequence("SQ_EAD027")));
/* 149 */       ad12_3.setEad001(ead001);
/* 150 */       ad12_3.setAaa157("2F0004");
/* 151 */       ad12_3.setEad018(aic013s);
/* 152 */       ad12_3.setEad130("0");
/* 153 */       ad12_3.setEad167("0");
/* 154 */       session.save(ad12_3);
/*     */     } 
/* 156 */     Ad18 ad18 = new Ad18();
/* 157 */     ad18.setEad132(Long.valueOf(HBUtil.getSequence("SQ_EAD132")));
/* 158 */     ad18.setEad001(ead001);
/* 159 */     ad18.setAaz312("AAB019");
/* 160 */     Ab01 ab01 = bs.checkaaz001(dto.getAaz001());
/* 161 */     ad18.setAaz313(ab01.getAab019());
/* 162 */     session.save(ad18);
/* 163 */     session.flush();
/*     */ 
/*     */     
/* 166 */     if (dto.getAaz001().longValue() != 47578L && dto.getAaz001().longValue() != 55170L && dto.getAaz001().longValue() != 59361L) {
/* 167 */       List<FinanceTradeInterfaceDTO> ftdtolist = new ArrayList<FinanceTradeInterfaceDTO>();
/*     */       
/* 169 */       FinanceTradeInterfaceDTO dto6 = new FinanceTradeInterfaceDTO();
/* 170 */       dto6.setEad001(ead001);
/* 171 */       dto6.setFlag("0");
/* 172 */       ftdtolist.add(dto6);
/*     */       
/* 174 */       (new FinanceTradeInterface()).FinanceCZ615Trade(Long.valueOf(0L), dto.getAaz001(), ftdtolist, dto.getEab009());
/*     */     } else {
/*     */       
/* 177 */       Ac38 ac38 = new Ac38();
/* 178 */       ac38.setAaz308(Long.valueOf(HBUtil.getSequence("SQ_AAZ205")));
/* 179 */       ac38.setAaa121("A20062");
/* 180 */       ac38.setAac001(((MedicareBackDTO)dto.getAc01Lst().get(0)).getAac001());
/* 181 */       ac38.setAae020(Double.valueOf(0.0D));
/* 182 */       ac38.setAae022(Double.valueOf(aic010s.doubleValue() + aic011s.doubleValue() + aic012s.doubleValue() + aic013s.doubleValue()));
/* 183 */       ac38.setEaz035(Long.valueOf(0L));
/* 184 */       ac38.setAaz001(dto.getAaz001());
/* 185 */       ac38.setAae002(syscal.getOpym());
/* 186 */       ac38.setAae078("0");
/* 187 */       ac38.setAae011(name);
/* 188 */       ac38.setEad001(ead001);
/* 189 */       ac38.setAae036(HBUtil.getSysdate());
/* 190 */       session.save(ac38);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void savenew(MedicareBackDTO ac01dto, MedicareBackSaveDTO dto, BatchOplog blog) throws AppException {
/* 200 */     HBSession session = HBUtil.getHBSession();
/* 201 */     String name = SysUtil.getCacheCurrentUser().getUser().getUsername();
/* 202 */     UnitsPublicBS bs = new UnitsPublicBS();
/* 203 */     SysCal syscal = new SysCal();
/* 204 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/* 205 */     eventDto.setAaz002(dto.getAaz002());
/* 206 */     eventDto.setAaz309("AC39");
/* 207 */     Long ead001 = Long.valueOf(HBUtil.getSequence("SQ_EAD001"));
/* 208 */     Long aaz308 = null;
/* 209 */     Double aic010s = Double.valueOf(0.0D);
/* 210 */     Double aic011s = Double.valueOf(0.0D);
/* 211 */     Double aic012s = Double.valueOf(0.0D);
/* 212 */     Double aic013s = Double.valueOf(0.0D);
/*     */ 
/*     */     
/*     */     try {
/* 216 */       aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/* 217 */     } catch (Exception e) {
/* 218 */       throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */     } 
/* 220 */     Ac39 ac39 = new Ac39();
/* 221 */     ac39.setAaz308(aaz308);
/* 222 */     ac39.setAaa121(dto.getAaa121());
/* 223 */     ac39.setAac001(ac01dto.getAac001());
/* 224 */     ac39.setAae002(ac01dto.getAae002());
/* 225 */     ac39.setAaz002(dto.getAaz002());
/* 226 */     ac39.setEac070(ac01dto.getEac070());
/* 227 */     ac39.setAic162(ac01dto.getAic162());
/* 228 */     ac39.setAic005(ac01dto.getAic001());
/* 229 */     ac39.setAic002(ac01dto.getAic002());
/* 230 */     ac39.setAic010(ac01dto.getAic010());
/* 231 */     ac39.setAic003(ac01dto.getAic003());
/* 232 */     ac39.setAaa122(dto.getAaa122());
/* 233 */     ac39.setAic011(ac01dto.getAic011());
/* 234 */     ac39.setAic004(ac01dto.getAic004());
/* 235 */     ac39.setAaa123(dto.getAaa123());
/* 236 */     ac39.setAic012(ac01dto.getAic012());
/* 237 */     ac39.setAic020(dto.getAic020());
/* 238 */     ac39.setAae140("20");
/* 239 */     ac39.setEzd001("20");
/* 240 */     ac39.setAae011(name);
/* 241 */     ac39.setAae036(HBUtil.getSysdate());
/* 242 */     ac39.setAic013(ac01dto.getAic013());
/* 243 */     ac39.setAaz001(dto.getAaz001());
/* 244 */     ac39.setEad001(ead001);
/* 245 */     ac39.setEab009(dto.getEab009());
/* 246 */     ac39.setEaa125(dto.getEaa125());
/* 247 */     session.save(ac39);
/*     */     
/* 249 */     aic010s = Double.valueOf(aic010s.doubleValue() + ac39.getAic010().doubleValue());
/* 250 */     aic011s = Double.valueOf(aic011s.doubleValue() + ac39.getAic011().doubleValue());
/* 251 */     aic012s = Double.valueOf(aic012s.doubleValue() + ac39.getAic012().doubleValue());
/* 252 */     aic013s = Double.valueOf(aic013s.doubleValue() + ac39.getAic013().doubleValue());
/*     */     
/* 254 */     Ad10 ad10 = new Ad10();
/* 255 */     ad10.setEad001(ead001);
/* 256 */     ad10.setAae002(syscal.getOpym());
/* 257 */     ad10.setAaz001(dto.getAaz001());
/* 258 */     if (dto.getAaz001().longValue() == 47578L || dto.getAaz001().longValue() == 55170L || dto.getAaz001().longValue() == 59361L || dto.getAaz001().longValue() == 120401L || dto.getAaz001().longValue() == 178861L || dto.getAaz001().longValue() == 206962L) {
/* 259 */       ad10.setAac001(ac01dto.getAac001());
/*     */     } else {
/* 261 */       ad10.setAac001(Long.valueOf(0L));
/*     */     } 
/* 263 */     ad10.setAae140("20");
/* 264 */     ad10.setAaa121(dto.getAaa121());
/* 265 */     ad10.setAab033("3");
/* 266 */     ad10.setAae020(Double.valueOf(0.0D));
/* 267 */     ad10.setAae022(Double.valueOf(aic010s.doubleValue() + aic011s.doubleValue() + aic012s.doubleValue() + aic013s.doubleValue()));
/* 268 */     ad10.setAae024(Double.valueOf(0.0D));
/* 269 */     ad10.setAae026(Double.valueOf(0.0D));
/* 270 */     ad10.setAae028(Double.valueOf(0.0D));
/* 271 */     ad10.setEad168(Double.valueOf(aic010s.doubleValue() + aic011s.doubleValue() + aic012s.doubleValue() + aic013s.doubleValue()));
/* 272 */     ad10.setEad169(Double.valueOf(0.0D));
/* 273 */     ad10.setEad136("0");
/* 274 */     ad10.setAae011(name);
/* 275 */     ad10.setAae036(HBUtil.getSysdate());
/* 276 */     ad10.setAae017("0");
/* 277 */     ad10.setAab084(Double.valueOf(0.0D));
/* 278 */     ad10.setEab024(Double.valueOf(0.0D));
/* 279 */     ad10.setEae054(Double.valueOf(0.0D));
/* 280 */     ad10.setEae055(Double.valueOf(0.0D));
/* 281 */     ad10.setEzd001("20");
/* 282 */     ad10.setEzd401("1");
/* 283 */     ad10.setEzd407(DateUtil.compactStringToDate(dto.getAae003().toString()));
/* 284 */     session.save(ad10);
/* 285 */     Ad12 ad12 = new Ad12();
/* 286 */     ad12.setEad027(Long.valueOf(HBUtil.getSequence("SQ_EAD027")));
/* 287 */     ad12.setEad001(ead001);
/* 288 */     ad12.setAaa157("2F0001");
/* 289 */     ad12.setEad018(aic010s);
/* 290 */     ad12.setEad130("0");
/* 291 */     ad12.setEad167("0");
/* 292 */     session.save(ad12);
/* 293 */     if (aic011s.doubleValue() != 0.0D) {
/* 294 */       Ad12 ad12_1 = new Ad12();
/* 295 */       ad12_1.setEad027(Long.valueOf(HBUtil.getSequence("SQ_EAD027")));
/* 296 */       ad12_1.setEad001(ead001);
/* 297 */       ad12_1.setAaa157("2F0002");
/* 298 */       ad12_1.setEad018(aic011s);
/* 299 */       ad12_1.setEad130("0");
/* 300 */       ad12_1.setEad167("0");
/* 301 */       session.save(ad12_1);
/*     */     } 
/* 303 */     if (aic012s.doubleValue() != 0.0D) {
/* 304 */       Ad12 ad12_2 = new Ad12();
/* 305 */       ad12_2.setEad027(Long.valueOf(HBUtil.getSequence("SQ_EAD027")));
/* 306 */       ad12_2.setEad001(ead001);
/* 307 */       ad12_2.setAaa157("2F0003");
/* 308 */       ad12_2.setEad018(aic012s);
/* 309 */       ad12_2.setEad130("0");
/* 310 */       ad12_2.setEad167("0");
/* 311 */       session.save(ad12_2);
/*     */     } 
/* 313 */     if (aic013s.doubleValue() != 0.0D) {
/* 314 */       Ad12 ad12_3 = new Ad12();
/* 315 */       ad12_3.setEad027(Long.valueOf(HBUtil.getSequence("SQ_EAD027")));
/* 316 */       ad12_3.setEad001(ead001);
/* 317 */       ad12_3.setAaa157("2F0004");
/* 318 */       ad12_3.setEad018(aic013s);
/* 319 */       ad12_3.setEad130("0");
/* 320 */       ad12_3.setEad167("0");
/* 321 */       session.save(ad12_3);
/*     */     } 
/* 323 */     Ad18 ad18 = new Ad18();
/* 324 */     ad18.setEad132(Long.valueOf(HBUtil.getSequence("SQ_EAD132")));
/* 325 */     ad18.setEad001(ead001);
/* 326 */     ad18.setAaz312("AAB019");
/* 327 */     Ab01 ab01 = bs.checkaaz001(dto.getAaz001());
/* 328 */     ad18.setAaz313(ab01.getAab019());
/* 329 */     session.save(ad18);
/* 330 */     session.flush();
/*     */     
/* 332 */     Ac38 ac38 = new Ac38();
/* 333 */     ac38.setAaz308(Long.valueOf(HBUtil.getSequence("SQ_AAZ205")));
/* 334 */     ac38.setAaa121("A20062");
/* 335 */     ac38.setAac001(ac01dto.getAac001());
/* 336 */     ac38.setAae020(Double.valueOf(0.0D));
/* 337 */     ac38.setAae022(Double.valueOf(aic010s.doubleValue() + aic011s.doubleValue() + aic012s.doubleValue() + aic013s.doubleValue()));
/* 338 */     ac38.setEaz035(Long.valueOf(0L));
/* 339 */     ac38.setAaz001(Long.valueOf(47578L));
/* 340 */     ac38.setAae002(syscal.getOpym());
/* 341 */     ac38.setAae078("0");
/* 342 */     ac38.setAae011(name);
/* 343 */     ac38.setEad001(ead001);
/* 344 */     ac38.setAae036(HBUtil.getSysdate());
/* 345 */     session.save(ac38);
/*     */     
/* 347 */     session.flush();
/*     */     
/* 349 */     List<FinanceTradeInterfaceDTO> list = new ArrayList<FinanceTradeInterfaceDTO>();
/* 350 */     FinanceTradeInterfaceDTO financeDTO = new FinanceTradeInterfaceDTO();
/* 351 */     financeDTO.setEad001(ad10.getEad001());
/* 352 */     financeDTO.setFlag("0");
/* 353 */     list.add(financeDTO);
/* 354 */     FinanceTradeInterface trade = new FinanceTradeInterface();
/* 355 */     trade.FinanceCZ615Trade(ac39.getAac001(), Long.valueOf(0L), list, ac39.getEab009());
/*     */     
/* 357 */     blog.writeSbdsUserLog(dto.getAaz001(), ac01dto.getAac001());
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\fundcollection\medicareback\MedicareBackBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
