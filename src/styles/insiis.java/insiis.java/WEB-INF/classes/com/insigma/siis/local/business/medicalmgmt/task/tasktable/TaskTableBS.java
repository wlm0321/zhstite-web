/*     */ package WEB.com.insigma.siis.local.business.medicalmgmt.task.tasktable;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.comm.CodeManager;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.entity.Kc22;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.entity.Kc25;
/*     */ import com.insigma.siis.local.business.medicalmgmt.task.taskdto.ZF7204DTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.task.taskdto.ZFD14DTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.task.taskdto.ZFD16DTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.task.taskdto.ZFD17DTO;
/*     */ import com.insigma.siis.local.business.task.taskdto.BJ8006DTO;
/*     */ import com.insigma.siis.local.business.task.taskdto.BJ8008DTO;
/*     */ import com.insigma.siis.local.business.task.taskdto.UploadTableDTO;
/*     */ import com.insigma.siis.local.business.task.tasktable.oracle_jdbc;
/*     */ import com.insigma.siis.local.util.Arith;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.sql.CallableStatement;
/*     */ import java.sql.Connection;
/*     */ import java.sql.Date;
/*     */ import java.sql.PreparedStatement;
/*     */ import java.sql.SQLException;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Date;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ import org.hibernate.SQLQuery;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class TaskTableBS
/*     */   extends BSSupport
/*     */ {
/*     */   public Long getaaz308() throws AppException {
/*  41 */     oracle_jdbc jdbc = new oracle_jdbc();
/*  42 */     jdbc.getConnection();
/*  43 */     CallableStatement proc = null;
/*  44 */     Long aaz308 = Long.valueOf(0L);
/*     */     try {
/*  46 */       proc = jdbc.getConn().prepareCall("{call getaaz308(?)}");
/*  47 */       proc.registerOutParameter(1, 4);
/*  48 */       proc.execute();
/*  49 */       aaz308 = Long.valueOf(proc.getLong(1));
/*  50 */       if (jdbc.getConn() != null) {
/*  51 */         jdbc.getConn().close();
/*     */       }
/*  53 */       if (proc != null) {
/*  54 */         proc.close();
/*  55 */         proc = null;
/*     */       } 
/*  57 */     } catch (Exception e) {
/*     */       
/*  59 */       e.printStackTrace();
/*     */     } finally {
/*     */       try {
/*  62 */         if (jdbc.getConn() != null) {
/*  63 */           jdbc.getConn().close();
/*     */         }
/*  65 */         if (proc != null) {
/*  66 */           proc.close();
/*  67 */           proc = null;
/*     */         } 
/*  69 */       } catch (Exception e) {
/*  70 */         System.out.println(e);
/*     */       } 
/*     */     } 
/*  73 */     return aaz308;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getAab301(Long aaz001) throws AppException {
/*  80 */     HBSession sess = HBUtil.getHBSession();
/*  81 */     SQLQuery query = sess.createSQLQuery("select a.aab301 from Ae10 a where a.aaz001 = :aaz001 ");
/*  82 */     query.setLong("aaz001", aaz001.longValue());
/*  83 */     String aab301 = "";
/*  84 */     if (query.list().size() > 0) {
/*  85 */       aab301 = query.list().get(0).toString();
/*     */     } else {
/*  87 */       throw new AppException("娌℃湁鑾峰彇鍒拌浜哄憳缁熺鍖?");
/*     */     } 
/*  89 */     return aab301;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void SaveBj_8006Zhu(Long aaz308, Long aaz001) throws AppException {
/*  97 */     HBSession sess = HBUtil.getHBSession();
/*  98 */     String projid = "";
/*  99 */     SQLQuery query = sess.createSQLQuery("select aga001 from ZF_7200 where aaz308=:aaz308");
/* 100 */     query.setLong("aaz308", aaz308.longValue());
/* 101 */     Iterator ite = query.list().iterator();
/* 102 */     while (ite.hasNext()) {
/* 103 */       Object obj = ite.next();
/* 104 */       projid = obj.toString();
/*     */     } 
/*     */     
/* 107 */     List<?> list = sess.createSQLQuery("select aaz308 from BJ_8006 a where a.projid=:projid").setString("projid", projid).list();
/* 108 */     if (list.size() == 0) {
/* 109 */       Long aaz308_8006 = getaaz308();
/* 110 */       BJ8006DTO dto_8006 = new BJ8006DTO();
/* 111 */       dto_8006.setAaz308(aaz308_8006);
/* 112 */       dto_8006.setProjid(projid);
/* 113 */       dto_8006.setOperatoruid(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 114 */       dto_8006.setOperatorname(SysUtil.getCacheCurrentUser().getUser().getOperatorname());
/* 115 */       dto_8006.setDeptname("鍖讳繚鎶ラ攢澶?);
/* 116 */       String aab301 = getAab301(aaz001);
/* 117 */       if (aab301 == null || aab301.equals("")) {
/* 118 */         throw new AppException("娌℃湁鑾峰彇鍒拌浜哄憳缁熺鍖?");
/*     */       }
/* 120 */       if (aab301.equals("330411")) {
/* 121 */         dto_8006.setDeptcode("001008004002076");
/*     */       } else {
/* 123 */         dto_8006.setDeptcode("001008004001096");
/*     */       } 
/* 125 */       dto_8006.setAreacode(aab301);
/* 126 */       dto_8006.setGmtaccept(HBUtil.getSysdate());
/* 127 */       dto_8006.setPromisetime(DateUtil.addDays(HBUtil.getSysdate(), 15));
/* 128 */       dto_8006.setPROMISEVALUE("3");
/* 129 */       dto_8006.setPROMISETYPE("1");
/* 130 */       Save_Bj8006(dto_8006);
/*     */ 
/*     */       
/* 133 */       UploadTableDTO dto = new UploadTableDTO();
/* 134 */       dto.setAga001(dto_8006.getProjid());
/* 135 */       dto.setAaz308(aaz308_8006);
/* 136 */       dto.setBz("01");
/* 137 */       dto.setJyh("8006");
/* 138 */       dto.setAae014(SysUtil.getCacheCurrentUser().getUser().getOperatorname());
/* 139 */       Save_UploadTable(dto);
/*     */     } 
/*     */ 
/*     */     
/* 143 */     SQLQuery query1 = sess.createSQLQuery("select a.aaz308 from ZF_D04 a,ac01 b where a.aac002=b.aae135 and a.aac003=b.aac003 and a.aaz308=:aaz308  and not exists(select 1 from kci2 c,kci5 d where c.aaz217=d.aaz217 and c.akc190=a.akc190 and c.aac001= b.aac001)  and not exists(select 1 from kc29 c,kc25 d where c.aaz217=d.aaz217 and c.akc190=a.akc190 and c.aac001= b.aac001) ");
/*     */ 
/*     */     
/* 146 */     query1.setLong("aaz308", aaz308.longValue());
/* 147 */     List<?> list1 = query1.list();
/* 148 */     if (list1.size() == 0) {
/* 149 */       UpdateTasktable(aaz308);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void SaveZf_7204Zhu(Long aaz308, Long aaz216, String akc190) throws AppException {
/* 159 */     HBSession sess = HBUtil.getHBSession();
/* 160 */     String projid = "";
/* 161 */     SQLQuery query = sess.createSQLQuery("select aga001 from ZF_7200 where aaz308=:aaz308");
/* 162 */     query.setLong("aaz308", aaz308.longValue());
/* 163 */     Iterator ite = query.list().iterator();
/* 164 */     while (ite.hasNext()) {
/* 165 */       Object obj = ite.next();
/* 166 */       projid = obj.toString();
/*     */     } 
/*     */     
/* 169 */     Long aaz308_7204 = null;
/* 170 */     Query kc25query = sess.createQuery("from Kc25 where aaz216=:aaz216");
/* 171 */     kc25query.setLong("aaz216", aaz216.longValue());
/* 172 */     Kc25 kc25 = kc25query.list().get(0);
/* 173 */     List<?> list = sess.createSQLQuery("select aaz308 from ZF_7204 a where a.aga001=:aga001").setString("aga001", projid).list();
/* 174 */     if (list.size() == 0) {
/* 175 */       aaz308_7204 = getaaz308();
/* 176 */       ZF7204DTO dto_7204 = new ZF7204DTO();
/* 177 */       dto_7204.setAaz308(aaz308_7204);
/* 178 */       dto_7204.setAga001(projid);
/* 179 */       Query ac01query = sess.createQuery("from Ac01 where aac001=:aac001");
/* 180 */       ac01query.setLong("aac001", kc25.getAac001().longValue());
/* 181 */       Ac01 ac01 = ac01query.list().get(0);
/* 182 */       dto_7204.setAac002(ac01.getAae135());
/* 183 */       dto_7204.setAac003(ac01.getAac003());
/* 184 */       dto_7204.setAkc021(CodeManager.getValueByCode("AKC021", kc25.getAkc021()));
/* 185 */       SaveZf_7204(dto_7204);
/*     */ 
/*     */       
/* 188 */       BJ8008DTO dto_8008 = new BJ8008DTO();
/* 189 */       dto_8008.setAaz308(aaz308_7204);
/* 190 */       dto_8008.setProjid(projid);
/* 191 */       dto_8008.setOperatoruid(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 192 */       dto_8008.setOperatorname(SysUtil.getCacheCurrentUser().getUser().getOperatorname());
/* 193 */       dto_8008.setDeptname("鍖讳繚鎶ラ攢澶?);
/* 194 */       String aab301 = getAab301(kc25.getAaz001());
/* 195 */       if (aab301 == null || aab301.equals("")) {
/* 196 */         throw new AppException("娌℃湁鑾峰彇鍒拌浜哄憳缁熺鍖?");
/*     */       }
/* 198 */       if (aab301.equals("330411")) {
/* 199 */         dto_8008.setDeptcode("001008004002076");
/*     */       } else {
/* 201 */         dto_8008.setDeptcode("001008004001096");
/*     */       } 
/* 203 */       dto_8008.setAreacode(aab301);
/* 204 */       dto_8008.setGmtservice(HBUtil.getSysdate());
/* 205 */       dto_8008.setResult("10");
/* 206 */       dto_8008.setResultcode("1");
/* 207 */       dto_8008.setResultdesc("鍑嗕簣璁稿彲");
/* 208 */       dto_8008.setMemo("鍚屾剰鍔炵粨");
/* 209 */       Save_Bj8008(dto_8008);
/*     */ 
/*     */       
/* 212 */       UploadTableDTO dto = new UploadTableDTO();
/* 213 */       dto.setAga001(dto_7204.getAga001());
/* 214 */       dto.setAaz308(aaz308_7204);
/* 215 */       dto.setBz("04");
/* 216 */       dto.setJyh("7204");
/* 217 */       dto.setAae014(SysUtil.getCacheCurrentUser().getUser().getOperatorname());
/* 218 */       Save_UploadTable(dto);
/*     */     } else {
/* 220 */       aaz308_7204 = Long.valueOf(list.get(0).toString());
/*     */     } 
/*     */     
/* 223 */     String bke100 = "";
/* 224 */     SQLQuery query1 = sess.createSQLQuery("select bke100 from ZF_D04 where aaz308=:aaz308 and akc190=:akc190");
/* 225 */     query1.setLong("aaz308", aaz308.longValue());
/* 226 */     query1.setString("akc190", akc190);
/* 227 */     Iterator ite1 = query1.list().iterator();
/* 228 */     while (ite1.hasNext()) {
/* 229 */       Object obj = ite1.next();
/* 230 */       bke100 = obj.toString();
/*     */     } 
/* 232 */     ZFD17DTO dto_d17 = new ZFD17DTO();
/* 233 */     dto_d17.setAaz308(aaz308_7204);
/* 234 */     dto_d17.setBke100(bke100);
/*     */     
/* 236 */     Double akc264 = Double.valueOf(0.0D);
/* 237 */     Double bke450 = Double.valueOf(0.0D);
/* 238 */     Double bke404 = Double.valueOf(0.0D);
/* 239 */     Double bke400 = Double.valueOf(0.0D);
/* 240 */     Double ake039 = Double.valueOf(0.0D);
/* 241 */     Double ake029 = Double.valueOf(0.0D);
/* 242 */     Double ake035 = Double.valueOf(0.0D);
/* 243 */     Double ake043 = Double.valueOf(0.0D);
/* 244 */     Double bke441 = Double.valueOf(0.0D);
/* 245 */     Double bke442 = Double.valueOf(0.0D);
/* 246 */     Double bke443 = Double.valueOf(0.0D);
/* 247 */     Double bke452 = Double.valueOf(0.0D);
/*     */     
/* 249 */     Double ake032 = Double.valueOf(0.0D);
/* 250 */     Double eke045 = Double.valueOf(0.0D);
/* 251 */     List<Kc25> kc25List = sess.createQuery("from Kc25 a where a.aaz216=:aaz216").setLong("aaz216", aaz216.longValue()).list();
/* 252 */     for (int i = 0; i < kc25List.size(); i++) {
/* 253 */       Kc25 kc251 = kc25List.get(i);
/* 254 */       akc264 = Double.valueOf(akc264.doubleValue() + kc251.getAkc264().doubleValue());
/* 255 */       bke450 = Double.valueOf(bke450.doubleValue() + kc251.getElc007().doubleValue());
/* 256 */       bke404 = Double.valueOf(bke404.doubleValue() + kc251.getEke060().doubleValue());
/* 257 */       bke400 = Double.valueOf(bke400.doubleValue() + kc251.getAkc253().doubleValue());
/* 258 */       ake039 = Double.valueOf(ake039.doubleValue() + kc251.getAke039().doubleValue());
/* 259 */       ake029 = Double.valueOf(ake029.doubleValue() + kc251.getAke029().doubleValue() + kc251.getEke133().doubleValue() + kc251.getEke134().doubleValue());
/* 260 */       ake035 = Double.valueOf(ake035.doubleValue() + kc251.getAke035().doubleValue());
/* 261 */       ake043 = Double.valueOf(ake043.doubleValue() + kc251.getAke043().doubleValue());
/* 262 */       bke441 = Double.valueOf(bke441.doubleValue() + kc251.getAke034().doubleValue());
/* 263 */       bke442 = Double.valueOf(bke442.doubleValue() + kc251.getAke036().doubleValue());
/* 264 */       bke443 = Double.valueOf(bke443.doubleValue() + kc251.getAke046().doubleValue());
/* 265 */       bke452 = Double.valueOf(bke452.doubleValue() + kc251.getAkb067().doubleValue());
/*     */       
/* 267 */       ake032 = Double.valueOf(ake032.doubleValue() + kc251.getAke032().doubleValue() + kc251.getEke048().doubleValue());
/* 268 */       eke045 = Double.valueOf(eke045.doubleValue() + kc251.getEke045().doubleValue() + kc251.getEke046().doubleValue());
/*     */     } 
/* 270 */     Double bke444 = Double.valueOf(Arith.sub(bke450.doubleValue(), 
/* 271 */           Arith.add(ake039.doubleValue(), Arith.add(ake029.doubleValue(), Arith.add(ake035.doubleValue(), Arith.add(ake043.doubleValue(), Arith.add(bke441.doubleValue(), Arith.add(bke442.doubleValue(), bke443.doubleValue()))))))));
/* 272 */     dto_d17.setAkc264(akc264);
/* 273 */     dto_d17.setBke450(bke450);
/* 274 */     dto_d17.setBke404(bke404);
/* 275 */     dto_d17.setBke400(bke400);
/* 276 */     dto_d17.setAke039(ake039);
/* 277 */     dto_d17.setAke029(ake029);
/* 278 */     dto_d17.setAke035(ake035);
/* 279 */     dto_d17.setAke043(ake043);
/* 280 */     dto_d17.setBke444(bke444);
/* 281 */     dto_d17.setBke441(bke441);
/* 282 */     dto_d17.setBke442(bke442);
/* 283 */     dto_d17.setBke443(bke443);
/* 284 */     dto_d17.setBke452(bke452);
/* 285 */     dto_d17.setBke586("3");
/* 286 */     dto_d17.setAae013("");
/* 287 */     dto_d17.setAke010(kc25.getAkc194());
/* 288 */     SaveZf_D17(dto_d17);
/*     */     
/* 290 */     List<ZFD16DTO> d16List = new ArrayList<ZFD16DTO>();
/* 291 */     List<Kc22> kc22List = sess.createQuery("from Kc22 a where a.aaz216=:aaz216").setLong("aaz216", aaz216.longValue()).list();
/* 292 */     for (int j = 0; j < kc22List.size(); j++) {
/* 293 */       Kc22 kc22 = kc22List.get(j);
/* 294 */       ZFD16DTO dto_d16 = new ZFD16DTO();
/* 295 */       dto_d16.setAaz308(aaz308_7204);
/* 296 */       dto_d16.setBke100(bke100);
/*     */       
/* 298 */       SQLQuery query2 = sess.createSQLQuery("Select Aaa103 From Aa10_Ydzf a Where a.Aaa100 = 'AKA063' And Instr(Aaa102, ',' || :aka063 || ',') > 0");
/* 299 */       query2.setString("aka063", kc22.getAka063());
/* 300 */       Iterator ite2 = query2.list().iterator();
/* 301 */       while (ite2.hasNext()) {
/* 302 */         Object obj = ite2.next();
/* 303 */         dto_d16.setAka063(obj.toString());
/*     */       } 
/*     */       
/* 306 */       dto_d16.setBke472(kc22.getAae019());
/* 307 */       d16List.add(dto_d16);
/*     */     } 
/* 309 */     SaveZf_D16(d16List);
/*     */     
/* 311 */     List<ZFD14DTO> d14List = new ArrayList<ZFD14DTO>();
/* 312 */     if (kc25.getAae140().equals("20")) {
/* 313 */       ZFD14DTO zFD14DTO = new ZFD14DTO();
/* 314 */       zFD14DTO.setAaz308(aaz308_7204);
/* 315 */       zFD14DTO.setBke100(bke100);
/* 316 */       zFD14DTO.setAaa157("310100");
/* 317 */       zFD14DTO.setAaa160("50101");
/* 318 */       zFD14DTO.setAad006("鍩庨晣鑱屽伐鍩烘湰鍖荤枟淇濋櫓缁熺鍩洪噾");
/* 319 */       zFD14DTO.setAae187(ake039);
/* 320 */       d14List.add(zFD14DTO);
/*     */     } else {
/* 322 */       ZFD14DTO zFD14DTO = new ZFD14DTO();
/* 323 */       zFD14DTO.setAaz308(aaz308_7204);
/* 324 */       zFD14DTO.setBke100(bke100);
/* 325 */       zFD14DTO.setAaa157("310100");
/* 326 */       zFD14DTO.setAaa160("50101");
/* 327 */       zFD14DTO.setAad006("鍩庨晣鑱屽伐鍩烘湰鍖荤枟淇濋櫓缁熺鍩洪噾");
/* 328 */       zFD14DTO.setAae187(Double.valueOf(0.0D));
/* 329 */       d14List.add(zFD14DTO);
/*     */     } 
/*     */     
/* 332 */     ZFD14DTO dto_d14 = new ZFD14DTO();
/* 333 */     dto_d14.setAaz308(aaz308_7204);
/* 334 */     dto_d14.setBke100(bke100);
/* 335 */     dto_d14.setAaa157("310200");
/* 336 */     dto_d14.setAaa160("50201");
/* 337 */     dto_d14.setAad006("鍩庨晣鑱屽伐鍩烘湰鍖荤枟淇濋櫓涓汉璐︽埛鍩洪噾");
/* 338 */     dto_d14.setAae187(Double.valueOf(Arith.add(bke441.doubleValue(), Arith.add(bke442.doubleValue(), bke443.doubleValue()))));
/* 339 */     d14List.add(dto_d14);
/*     */     
/* 341 */     ZFD14DTO dto_d141 = new ZFD14DTO();
/* 342 */     dto_d141.setAaz308(aaz308_7204);
/* 343 */     dto_d141.setBke100(bke100);
/* 344 */     dto_d141.setAaa157("320100");
/* 345 */     dto_d141.setAaa160("50901");
/* 346 */     dto_d141.setAad006("鍏姟鍛樺尰鐤楄ˉ鍔╁熀閲?);
/* 347 */     dto_d141.setAae187(ake035);
/* 348 */     d14List.add(dto_d141);
/*     */     
/* 350 */     ZFD14DTO dto_d142 = new ZFD14DTO();
/* 351 */     dto_d142.setAaz308(aaz308_7204);
/* 352 */     dto_d142.setBke100(bke100);
/* 353 */     dto_d142.setAaa157("330100");
/* 354 */     dto_d142.setAaa160("50801");
/* 355 */     dto_d142.setAad006("澶ч鍖荤枟璐圭敤琛ュ姪鍩洪噾");
/* 356 */     dto_d142.setAae187(ake029);
/* 357 */     d14List.add(dto_d142);
/*     */     
/* 359 */     ZFD14DTO dto_d143 = new ZFD14DTO();
/* 360 */     dto_d143.setAaz308(aaz308_7204);
/* 361 */     dto_d143.setBke100(bke100);
/* 362 */     dto_d143.setAaa157("350100");
/* 363 */     dto_d143.setAaa160("50701");
/* 364 */     dto_d143.setAad006("涓€鑷冲叚绾ф畫鐤惧啗浜哄尰鐤楄ˉ鍔╁熀閲?);
/* 365 */     dto_d143.setAae187(ake032);
/* 366 */     d14List.add(dto_d143);
/*     */     
/* 368 */     if (kc25.getAae140().equals("25")) {
/* 369 */       ZFD14DTO dto_d144 = new ZFD14DTO();
/* 370 */       dto_d144.setAaz308(aaz308_7204);
/* 371 */       dto_d144.setBke100(bke100);
/* 372 */       dto_d144.setAaa157("390100");
/* 373 */       dto_d144.setAaa160("50301");
/* 374 */       dto_d144.setAad006("鍩庨晣灞呮皯鍩烘湰鍖荤枟淇濋櫓鍩洪噾");
/* 375 */       dto_d144.setAae187(ake039);
/* 376 */       d14List.add(dto_d144);
/*     */     } else {
/* 378 */       ZFD14DTO dto_d144 = new ZFD14DTO();
/* 379 */       dto_d144.setAaz308(aaz308_7204);
/* 380 */       dto_d144.setBke100(bke100);
/* 381 */       dto_d144.setAaa157("390100");
/* 382 */       dto_d144.setAaa160("50301");
/* 383 */       dto_d144.setAad006("鍩庨晣灞呮皯鍩烘湰鍖荤枟淇濋櫓鍩洪噾");
/* 384 */       dto_d144.setAae187(Double.valueOf(0.0D));
/* 385 */       d14List.add(dto_d144);
/*     */     } 
/*     */     
/* 388 */     ZFD14DTO dto_d145 = new ZFD14DTO();
/* 389 */     dto_d145.setAaz308(aaz308_7204);
/* 390 */     dto_d145.setBke100(bke100);
/* 391 */     dto_d145.setAaa157("350100");
/* 392 */     dto_d145.setAaa160("50401");
/* 393 */     dto_d145.setAad006("姘戞斂琛ュ姪");
/* 394 */     dto_d145.setAae187(eke045);
/* 395 */     d14List.add(dto_d145);
/*     */     
/* 397 */     Double qt = Double.valueOf(Arith.sub(bke450.doubleValue(), Arith.add(ake039.doubleValue(), Arith.add(bke441.doubleValue(), Arith.add(bke442.doubleValue(), Arith.add(bke443.doubleValue(), Arith.add(ake035.doubleValue(), Arith.add(ake029.doubleValue(), Arith.add(
/* 398 */                         ake032.doubleValue(), eke045.doubleValue())))))))));
/* 399 */     ZFD14DTO dto_d146 = new ZFD14DTO();
/* 400 */     dto_d146.setAaz308(aaz308_7204);
/* 401 */     dto_d146.setBke100(bke100);
/* 402 */     dto_d146.setAaa157("910100");
/* 403 */     dto_d146.setAaa160("50601");
/* 404 */     dto_d146.setAad006("鍏朵粬");
/* 405 */     dto_d146.setAae187(qt);
/* 406 */     d14List.add(dto_d146);
/*     */     
/* 408 */     SaveZf_D14(d14List);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void SendBack(Long aaz308, String aab301) throws AppException {
/*     */     String akc021;
/* 416 */     HBSession sess = HBUtil.getHBSession();
/*     */ 
/*     */     
/* 419 */     Long aaz308_8006 = getaaz308();
/* 420 */     BJ8006DTO dto_8006 = new BJ8006DTO();
/* 421 */     dto_8006.setAaz308(aaz308_8006);
/* 422 */     SQLQuery query1 = sess.createSQLQuery("select aga001 from ZF_7200 where aaz308=:aaz308");
/* 423 */     query1.setLong("aaz308", aaz308.longValue());
/* 424 */     Iterator ite1 = query1.list().iterator();
/* 425 */     while (ite1.hasNext()) {
/* 426 */       Object obj1 = ite1.next();
/* 427 */       dto_8006.setProjid(obj1.toString());
/*     */     } 
/*     */     
/* 430 */     dto_8006.setOperatoruid(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 431 */     dto_8006.setOperatorname(SysUtil.getCacheCurrentUser().getUser().getOperatorname());
/* 432 */     dto_8006.setDeptname("鍖讳繚鎶ラ攢澶?);
/* 433 */     if (aab301.equals("330411")) {
/* 434 */       dto_8006.setDeptcode("001008004002076");
/*     */     } else {
/* 436 */       dto_8006.setDeptcode("001008004001096");
/*     */     } 
/* 438 */     dto_8006.setAreacode(aab301);
/* 439 */     dto_8006.setGmtaccept(HBUtil.getSysdate());
/* 440 */     dto_8006.setPromisetime(DateUtil.addDays(HBUtil.getSysdate(), 15));
/* 441 */     dto_8006.setPROMISEVALUE("3");
/* 442 */     dto_8006.setPROMISETYPE("1");
/* 443 */     Save_Bj8006(dto_8006);
/*     */ 
/*     */     
/* 446 */     UploadTableDTO dto = new UploadTableDTO();
/* 447 */     dto.setAga001(dto_8006.getProjid());
/* 448 */     dto.setAaz308(aaz308_8006);
/* 449 */     dto.setBz("01");
/* 450 */     dto.setJyh("8006");
/* 451 */     dto.setAae014(SysUtil.getCacheCurrentUser().getUser().getOperatorname());
/* 452 */     Save_UploadTable(dto);
/*     */ 
/*     */     
/* 455 */     Long aaz308_7204 = getaaz308();
/* 456 */     ZF7204DTO dto_7204 = new ZF7204DTO();
/* 457 */     dto_7204.setAaz308(aaz308_7204);
/* 458 */     dto_7204.setAga001(dto_8006.getProjid());
/* 459 */     Long aac001 = null;
/* 460 */     Date aae031 = null;
/* 461 */     SQLQuery query2 = sess.createSQLQuery("select b.aac001,a.aae031 from zf_7200 a,ac01 b where a.aac002=b.aae135  and a.aac003=b.aac003 and a.aaz308=:aaz308 and rownum = 1");
/*     */     
/* 463 */     query2.setLong("aaz308", aaz308.longValue());
/* 464 */     Iterator<Object[]> ite2 = query2.list().iterator();
/* 465 */     while (ite2.hasNext()) {
/* 466 */       Object[] obj2 = ite2.next();
/* 467 */       aac001 = Long.valueOf(Long.parseLong(obj2[0].toString()));
/* 468 */       aae031 = DateUtil.stringToDate(obj2[1].toString(), "yyyy-MM-dd HH:mm:ss");
/*     */     } 
/* 470 */     Query ac01query = sess.createQuery("from Ac01 where aac001=:aac001");
/* 471 */     ac01query.setLong("aac001", aac001.longValue());
/* 472 */     Ac01 ac01 = ac01query.list().get(0);
/* 473 */     dto_7204.setAac002(ac01.getAae135());
/* 474 */     dto_7204.setAac003(ac01.getAac003());
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     try {
/* 480 */       Connection conn = HBUtil.getHBSession().connection();
/* 481 */       CallableStatement proc = conn.prepareCall("{ call SIM_MEDPUBLIC.P_GetQualification(?,?,?,?,?,?,?) }");
/* 482 */       proc.setLong(1, aac001.longValue());
/* 483 */       proc.setDate(2, new Date(aae031.getTime()));
/* 484 */       proc.registerOutParameter(3, 12);
/* 485 */       proc.registerOutParameter(4, 12);
/* 486 */       proc.registerOutParameter(5, 12);
/* 487 */       proc.registerOutParameter(6, 12);
/* 488 */       proc.registerOutParameter(7, 4);
/* 489 */       proc.execute();
/* 490 */       akc021 = proc.getString(5);
/* 491 */       Integer retcode = Integer.valueOf(proc.getInt(7));
/* 492 */       if (retcode.intValue() < 0) {
/* 493 */         throw new AppException(proc.getString(6));
/*     */       }
/* 495 */     } catch (Exception e) {
/* 496 */       if (e instanceof AppException) {
/* 497 */         throw (AppException)e;
/*     */       }
/* 499 */       throw new AppException("鑾峰彇浜哄憳鍖讳繚寰呴亣绫诲埆澶辫触", e);
/*     */     } 
/*     */ 
/*     */     
/* 503 */     dto_7204.setAkc021(CodeManager.getValueByCode("AKC021", akc021));
/* 504 */     SaveZf_7204(dto_7204);
/*     */ 
/*     */     
/* 507 */     SQLQuery query = sess.createSQLQuery("select bke100,akc264 from ZF_D08 a where aaz308=:aaz308  and not exists(select 1 from zf_d04 where aaz308=a.aaz308 )");
/*     */     
/* 509 */     query.setLong("aaz308", aaz308.longValue());
/* 510 */     Iterator<Object[]> ite = query.list().iterator();
/* 511 */     while (ite.hasNext()) {
/* 512 */       Object[] obj = ite.next();
/* 513 */       String bke100 = obj[0].toString();
/* 514 */       Double akc264 = Double.valueOf(Double.parseDouble(obj[1].toString()));
/*     */ 
/*     */       
/* 517 */       ZFD17DTO dto_d17 = new ZFD17DTO();
/* 518 */       dto_d17.setAaz308(aaz308_7204);
/* 519 */       dto_d17.setBke100(bke100);
/* 520 */       dto_d17.setAkc264(akc264);
/* 521 */       dto_d17.setBke450(Double.valueOf(0.0D));
/* 522 */       dto_d17.setBke404(Double.valueOf(0.0D));
/* 523 */       dto_d17.setBke400(Double.valueOf(0.0D));
/* 524 */       dto_d17.setAke039(Double.valueOf(0.0D));
/* 525 */       dto_d17.setAke029(Double.valueOf(0.0D));
/* 526 */       dto_d17.setAke035(Double.valueOf(0.0D));
/* 527 */       dto_d17.setAke043(Double.valueOf(0.0D));
/* 528 */       dto_d17.setBke444(Double.valueOf(0.0D));
/* 529 */       dto_d17.setBke441(Double.valueOf(0.0D));
/* 530 */       dto_d17.setBke442(Double.valueOf(0.0D));
/* 531 */       dto_d17.setBke443(Double.valueOf(0.0D));
/* 532 */       dto_d17.setBke452(Double.valueOf(0.0D));
/* 533 */       dto_d17.setBke586("1");
/* 534 */       dto_d17.setAae013("鏃犲氨璇婃暟鎹?);
/* 535 */       dto_d17.setAke010(HBUtil.getSysdate());
/* 536 */       SaveZf_D17(dto_d17);
/*     */     } 
/*     */ 
/*     */     
/* 540 */     BJ8008DTO dto_8008 = new BJ8008DTO();
/* 541 */     dto_8008.setAaz308(aaz308_7204);
/* 542 */     dto_8008.setProjid(dto_7204.getAga001());
/* 543 */     dto_8008.setOperatoruid(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 544 */     dto_8008.setOperatorname(SysUtil.getCacheCurrentUser().getUser().getOperatorname());
/* 545 */     dto_8008.setDeptname("鍖讳繚鎶ラ攢澶?);
/* 546 */     if (aab301.equals("330411")) {
/* 547 */       dto_8008.setDeptcode("001008004002076");
/*     */     } else {
/* 549 */       dto_8008.setDeptcode("001008004001096");
/*     */     } 
/* 551 */     dto_8008.setAreacode(aab301);
/* 552 */     dto_8008.setGmtservice(HBUtil.getSysdate());
/* 553 */     dto_8008.setResult("07");
/* 554 */     dto_8008.setResultcode("1");
/* 555 */     dto_8008.setResultdesc("涓嶄簣璁稿彲");
/* 556 */     dto_8008.setMemo("鏃犲氨璇婃暟鎹紝鏃犳硶鎶ラ攢");
/* 557 */     Save_Bj8008(dto_8008);
/*     */ 
/*     */     
/* 560 */     UploadTableDTO dto1 = new UploadTableDTO();
/* 561 */     dto1.setAga001(dto_7204.getAga001());
/* 562 */     dto1.setAaz308(aaz308_7204);
/* 563 */     dto1.setBz("04");
/* 564 */     dto1.setJyh("7204");
/* 565 */     dto1.setAae014(SysUtil.getCacheCurrentUser().getUser().getOperatorname());
/* 566 */     Save_UploadTable(dto1);
/*     */ 
/*     */     
/* 569 */     UpdateTasktable(aaz308);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void Save_Bj8006(BJ8006DTO dto) throws AppException {
/* 576 */     oracle_jdbc jdbc = new oracle_jdbc();
/* 577 */     PreparedStatement pre = null;
/* 578 */     String sql_BJ8006 = "insert into BJ_8006(aaz308,projid,operatoruid,operatorname,deptcode,deptname,areacode,gmtaccept,promisetime,memo,PROMISEVALUE,PROMISETYPE)  values (?,?,?,?,?,?,?,?,?,?,?,?) ";
/*     */     
/*     */     try {
/* 581 */       jdbc.getConnection();
/* 582 */       pre = jdbc.getConn().prepareStatement(sql_BJ8006);
/* 583 */       pre.setLong(1, dto.getAaz308().longValue());
/* 584 */       pre.setString(2, dto.getProjid());
/* 585 */       pre.setString(3, dto.getOperatoruid());
/* 586 */       pre.setString(4, dto.getOperatorname());
/* 587 */       pre.setString(5, dto.getDeptcode());
/* 588 */       pre.setString(6, dto.getDeptname());
/* 589 */       pre.setString(7, dto.getAreacode());
/* 590 */       pre.setDate(8, new Date(dto.getGmtaccept().getTime()));
/* 591 */       pre.setDate(9, new Date(dto.getPromisetime().getTime()));
/* 592 */       pre.setString(10, dto.getMemo());
/* 593 */       pre.setString(11, dto.getPROMISEVALUE());
/* 594 */       pre.setString(12, dto.getPROMISETYPE());
/* 595 */       pre.executeUpdate();
/* 596 */       pre.close();
/* 597 */     } catch (SQLException e) {
/* 598 */       e.printStackTrace();
/* 599 */       throw new AppException("淇濆瓨BJ8006鎶ラ敊!");
/*     */     } finally {
/*     */       try {
/* 602 */         if (jdbc.getConn() != null)
/* 603 */           jdbc.getConn().close(); 
/* 604 */         if (pre != null)
/* 605 */           pre.close(); 
/* 606 */       } catch (SQLException e) {
/* 607 */         e.printStackTrace();
/* 608 */         throw new AppException("淇濆瓨BJ8006鎶ラ敊!");
/*     */       } 
/*     */     } 
/*     */     
/* 612 */     if (dto.getAttname() != null && !dto.getAttname().equals("")) {
/* 613 */       String sql_attachMentVOs = "insert into attachMentVOs(aaz308,attname,attpath,memo,base64strlist)  values (?,?,?,?,?) ";
/*     */       try {
/* 615 */         jdbc.getConnection();
/* 616 */         pre = jdbc.getConn().prepareStatement(sql_attachMentVOs);
/* 617 */         pre.setLong(1, dto.getAaz308().longValue());
/* 618 */         pre.setString(2, dto.getAttname());
/* 619 */         pre.setString(3, dto.getAttpath());
/* 620 */         pre.setString(4, dto.getMemo());
/* 621 */         pre.setBlob(5, dto.getBase64strlist());
/* 622 */         pre.executeUpdate();
/* 623 */         pre.close();
/* 624 */       } catch (SQLException e) {
/* 625 */         e.printStackTrace();
/* 626 */         throw new AppException("淇濆瓨attachMentVOs鎶ラ敊!");
/*     */       } finally {
/*     */         try {
/* 629 */           if (jdbc.getConn() != null)
/* 630 */             jdbc.getConn().close(); 
/* 631 */           if (pre != null)
/* 632 */             pre.close(); 
/* 633 */         } catch (SQLException e) {
/* 634 */           e.printStackTrace();
/* 635 */           throw new AppException("淇濆瓨attachMentVOs鎶ラ敊!");
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void UpdateTasktable(Long aaz308) throws AppException {
/* 645 */     String sql_tasktable = "update task_table set aae016='1',aae015=sysdate where aaz308=?";
/* 646 */     oracle_jdbc jdbc = new oracle_jdbc();
/* 647 */     PreparedStatement pre = null;
/*     */     try {
/* 649 */       jdbc.getConnection();
/* 650 */       pre = jdbc.getConn().prepareStatement(sql_tasktable);
/* 651 */       pre.setLong(1, aaz308.longValue());
/* 652 */       pre.executeUpdate();
/* 653 */       pre.close();
/* 654 */     } catch (SQLException e) {
/* 655 */       e.printStackTrace();
/* 656 */       throw new AppException("淇敼Task_Table鎶ラ敊!");
/*     */     } finally {
/*     */       try {
/* 659 */         if (jdbc.getConn() != null)
/* 660 */           jdbc.getConn().close(); 
/* 661 */         if (pre != null)
/* 662 */           pre.close(); 
/* 663 */       } catch (SQLException e) {
/* 664 */         e.printStackTrace();
/* 665 */         throw new AppException("淇敼Task_Table鎶ラ敊!");
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void SaveZf_7204(ZF7204DTO dto) throws AppException {
/* 674 */     String sql_7204 = "insert into ZF_7204(aaz308,aga001,aac002,aac003,akc021) values (?,?,?,?,?)";
/* 675 */     oracle_jdbc jdbc = new oracle_jdbc();
/* 676 */     PreparedStatement pre = null;
/*     */     try {
/* 678 */       jdbc.getConnection();
/* 679 */       pre = jdbc.getConn().prepareStatement(sql_7204);
/* 680 */       pre.setLong(1, dto.getAaz308().longValue());
/* 681 */       pre.setString(2, dto.getAga001());
/* 682 */       pre.setString(3, dto.getAac002());
/* 683 */       pre.setString(4, dto.getAac003());
/* 684 */       pre.setString(5, dto.getAkc021());
/* 685 */       pre.executeUpdate();
/* 686 */       pre.close();
/* 687 */     } catch (SQLException e) {
/* 688 */       e.printStackTrace();
/* 689 */       throw new AppException("淇濆瓨ZF_7204鎶ラ敊!");
/*     */     } finally {
/*     */       try {
/* 692 */         if (jdbc.getConn() != null)
/* 693 */           jdbc.getConn().close(); 
/* 694 */         if (pre != null)
/* 695 */           pre.close(); 
/* 696 */       } catch (SQLException e) {
/* 697 */         e.printStackTrace();
/* 698 */         throw new AppException("淇濆瓨ZF_7204鎶ラ敊!");
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void SaveZf_D17(ZFD17DTO dto) throws AppException {
/* 707 */     String sql_D17 = "insert into ZF_D17(aaz308,bke100,akc264,bke450,bke404,bke400,ake039,ake029,ake035,ake043,bke444,bke441,bke442,bke443,bke452,bke586,aae013,ake010) values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
/* 708 */     oracle_jdbc jdbc = new oracle_jdbc();
/* 709 */     PreparedStatement pre = null;
/*     */     try {
/* 711 */       jdbc.getConnection();
/* 712 */       pre = jdbc.getConn().prepareStatement(sql_D17);
/* 713 */       pre.setLong(1, dto.getAaz308().longValue());
/* 714 */       pre.setString(2, dto.getBke100());
/* 715 */       pre.setDouble(3, dto.getAkc264().doubleValue());
/* 716 */       pre.setDouble(4, dto.getBke450().doubleValue());
/* 717 */       pre.setDouble(5, dto.getBke404().doubleValue());
/* 718 */       pre.setDouble(6, dto.getBke400().doubleValue());
/* 719 */       pre.setDouble(7, dto.getAke039().doubleValue());
/* 720 */       pre.setDouble(8, dto.getAke029().doubleValue());
/* 721 */       pre.setDouble(9, dto.getAke035().doubleValue());
/* 722 */       pre.setDouble(10, dto.getAke043().doubleValue());
/* 723 */       pre.setDouble(11, dto.getBke444().doubleValue());
/* 724 */       pre.setDouble(12, dto.getBke441().doubleValue());
/* 725 */       pre.setDouble(13, dto.getBke442().doubleValue());
/* 726 */       pre.setDouble(14, dto.getBke443().doubleValue());
/* 727 */       pre.setDouble(15, dto.getBke452().doubleValue());
/* 728 */       pre.setString(16, dto.getBke586());
/* 729 */       pre.setString(17, dto.getAae013());
/* 730 */       pre.setDate(18, new Date(dto.getAke010().getTime()));
/* 731 */       pre.executeUpdate();
/* 732 */       pre.close();
/* 733 */     } catch (SQLException e) {
/* 734 */       e.printStackTrace();
/* 735 */       throw new AppException("淇濆瓨ZF_D17鎶ラ敊!");
/*     */     } finally {
/*     */       try {
/* 738 */         if (jdbc.getConn() != null)
/* 739 */           jdbc.getConn().close(); 
/* 740 */         if (pre != null)
/* 741 */           pre.close(); 
/* 742 */       } catch (SQLException e) {
/* 743 */         e.printStackTrace();
/* 744 */         throw new AppException("淇濆瓨ZF_D17鎶ラ敊!");
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void SaveZf_D16(List<ZFD16DTO> d16List) throws AppException {
/* 753 */     for (int i = 0; i < d16List.size(); i++) {
/* 754 */       ZFD16DTO dto = d16List.get(i);
/* 755 */       String sql_D16 = "insert into ZF_D16(aaz308,bke100,aka063,bke472) values (?,?,?,?)";
/* 756 */       oracle_jdbc jdbc = new oracle_jdbc();
/* 757 */       PreparedStatement pre = null;
/*     */       try {
/* 759 */         jdbc.getConnection();
/* 760 */         pre = jdbc.getConn().prepareStatement(sql_D16);
/* 761 */         pre.setLong(1, dto.getAaz308().longValue());
/* 762 */         pre.setString(2, dto.getBke100());
/* 763 */         pre.setString(3, dto.getAka063());
/* 764 */         pre.setDouble(4, dto.getBke472().doubleValue());
/* 765 */         pre.executeUpdate();
/* 766 */         pre.close();
/* 767 */       } catch (SQLException e) {
/* 768 */         e.printStackTrace();
/* 769 */         throw new AppException("淇濆瓨ZF_D16鎶ラ敊!");
/*     */       } finally {
/*     */         try {
/* 772 */           if (jdbc.getConn() != null)
/* 773 */             jdbc.getConn().close(); 
/* 774 */           if (pre != null)
/* 775 */             pre.close(); 
/* 776 */         } catch (SQLException e) {
/* 777 */           e.printStackTrace();
/* 778 */           throw new AppException("淇濆瓨ZF_D16鎶ラ敊!");
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void SaveZf_D14(List<ZFD14DTO> d14List) throws AppException {
/* 788 */     for (int i = 0; i < d14List.size(); i++) {
/* 789 */       ZFD14DTO dto = d14List.get(i);
/* 790 */       String sql_D14 = "insert into ZF_D14(aaz308,bke100,aaa157,aaa160,aad006,aae187) values (?,?,?,?,?,?)";
/* 791 */       oracle_jdbc jdbc = new oracle_jdbc();
/* 792 */       PreparedStatement pre = null;
/*     */       try {
/* 794 */         jdbc.getConnection();
/* 795 */         pre = jdbc.getConn().prepareStatement(sql_D14);
/* 796 */         pre.setLong(1, dto.getAaz308().longValue());
/* 797 */         pre.setString(2, dto.getBke100());
/* 798 */         pre.setString(3, dto.getAaa157());
/* 799 */         pre.setString(4, dto.getAaa160());
/* 800 */         pre.setString(5, dto.getAad006());
/* 801 */         pre.setDouble(6, dto.getAae187().doubleValue());
/* 802 */         pre.executeUpdate();
/* 803 */         pre.close();
/* 804 */       } catch (SQLException e) {
/* 805 */         e.printStackTrace();
/* 806 */         throw new AppException("淇濆瓨ZF_D14鎶ラ敊!");
/*     */       } finally {
/*     */         try {
/* 809 */           if (jdbc.getConn() != null)
/* 810 */             jdbc.getConn().close(); 
/* 811 */           if (pre != null)
/* 812 */             pre.close(); 
/* 813 */         } catch (SQLException e) {
/* 814 */           e.printStackTrace();
/* 815 */           throw new AppException("淇濆瓨ZF_D14鎶ラ敊!");
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void Save_Bj8008(BJ8008DTO dto) throws AppException {
/* 825 */     oracle_jdbc jdbc = new oracle_jdbc();
/* 826 */     PreparedStatement pre = null;
/* 827 */     String sql_BJ8008 = "insert into BJ_8008(aaz308,projid,operatoruid,operatorname,deptcode,deptname,areacode,gmtservice,result,resultcode,resultdesc,memo)  values (?,?,?,?,?,?,?,?,?,?,?,?) ";
/*     */     
/*     */     try {
/* 830 */       jdbc.getConnection();
/* 831 */       pre = jdbc.getConn().prepareStatement(sql_BJ8008);
/* 832 */       pre.setLong(1, dto.getAaz308().longValue());
/* 833 */       pre.setString(2, dto.getProjid());
/* 834 */       pre.setString(3, dto.getOperatoruid());
/* 835 */       pre.setString(4, dto.getOperatorname());
/* 836 */       pre.setString(5, dto.getDeptcode());
/* 837 */       pre.setString(6, dto.getDeptname());
/* 838 */       pre.setString(7, dto.getAreacode());
/* 839 */       pre.setDate(8, new Date(dto.getGmtservice().getTime()));
/* 840 */       pre.setString(9, dto.getResult());
/* 841 */       pre.setString(10, dto.getResultcode());
/* 842 */       pre.setString(11, dto.getResultdesc());
/* 843 */       pre.setString(12, dto.getMemo());
/* 844 */       pre.executeUpdate();
/* 845 */       pre.close();
/* 846 */     } catch (SQLException e) {
/* 847 */       e.printStackTrace();
/* 848 */       throw new AppException("淇濆瓨BJ8008鎶ラ敊!");
/*     */     } finally {
/*     */       try {
/* 851 */         if (jdbc.getConn() != null)
/* 852 */           jdbc.getConn().close(); 
/* 853 */         if (pre != null)
/* 854 */           pre.close(); 
/* 855 */       } catch (SQLException e) {
/* 856 */         e.printStackTrace();
/* 857 */         throw new AppException("淇濆瓨BJ8008鎶ラ敊!");
/*     */       } 
/*     */     } 
/*     */     
/* 861 */     if (dto.getAttname() != null && !dto.getAttname().equals("")) {
/* 862 */       String sql_attachMentVOs = "insert into attachMentVOs(aaz308,attname,attpath,memo,base64strlist)  values (?,?,?,?,?) ";
/*     */       try {
/* 864 */         jdbc.getConnection();
/* 865 */         pre = jdbc.getConn().prepareStatement(sql_attachMentVOs);
/* 866 */         pre.setLong(1, dto.getAaz308().longValue());
/* 867 */         pre.setString(2, dto.getAttname());
/* 868 */         pre.setString(3, dto.getAttpath());
/* 869 */         pre.setString(4, dto.getMemo());
/* 870 */         pre.setBlob(5, dto.getBase64strlist());
/* 871 */         pre.executeUpdate();
/* 872 */         pre.close();
/* 873 */       } catch (SQLException e) {
/* 874 */         e.printStackTrace();
/* 875 */         throw new AppException("淇濆瓨attachMentVOs鎶ラ敊!");
/*     */       } finally {
/*     */         try {
/* 878 */           if (jdbc.getConn() != null)
/* 879 */             jdbc.getConn().close(); 
/* 880 */           if (pre != null)
/* 881 */             pre.close(); 
/* 882 */         } catch (SQLException e) {
/* 883 */           e.printStackTrace();
/* 884 */           throw new AppException("淇濆瓨attachMentVOs鎶ラ敊!");
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void Save_UploadTable(UploadTableDTO dto) throws AppException {
/* 894 */     String sql_uploadtable = "insert into UPLOAD_TABLE(id,aga001,aaz308,bz,jyh,aae014,aae015) values (sq_tradeid.nextval,?,?,?,?,?,sysdate)";
/* 895 */     oracle_jdbc jdbc = new oracle_jdbc();
/* 896 */     PreparedStatement pre = null;
/*     */     try {
/* 898 */       jdbc.getConnection();
/* 899 */       pre = jdbc.getConn().prepareStatement(sql_uploadtable);
/* 900 */       pre.setString(1, dto.getAga001());
/* 901 */       pre.setLong(2, dto.getAaz308().longValue());
/* 902 */       pre.setString(3, dto.getBz());
/* 903 */       pre.setString(4, dto.getJyh());
/* 904 */       pre.setString(5, dto.getAae014());
/* 905 */       pre.executeUpdate();
/* 906 */       pre.close();
/* 907 */     } catch (SQLException e) {
/* 908 */       e.printStackTrace();
/* 909 */       throw new AppException("淇濆瓨UPLOAD_TABLE鎶ラ敊!");
/*     */     } finally {
/*     */       try {
/* 912 */         if (jdbc.getConn() != null)
/* 913 */           jdbc.getConn().close(); 
/* 914 */         if (pre != null)
/* 915 */           pre.close(); 
/* 916 */       } catch (SQLException e) {
/* 917 */         e.printStackTrace();
/* 918 */         throw new AppException("淇濆瓨UPLOAD_TABLE鎶ラ敊!");
/*     */       } 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\task\tasktable\TaskTableBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
