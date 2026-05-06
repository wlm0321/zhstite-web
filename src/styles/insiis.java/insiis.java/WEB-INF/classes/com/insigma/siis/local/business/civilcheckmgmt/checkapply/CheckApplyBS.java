/*      */ package WEB.com.insigma.siis.local.business.civilcheckmgmt.checkapply;
/*      */ 
/*      */ import com.insigma.odin.framework.AppException;
/*      */ import com.insigma.odin.framework.persistence.HBSession;
/*      */ import com.insigma.odin.framework.persistence.HBUtil;
/*      */ import com.insigma.odin.framework.util.BeanUtil;
/*      */ import com.insigma.siis.local.business.civilcheckmgmt.checkapply.ConResultDTO;
/*      */ import com.insigma.siis.local.business.civilcheckmgmt.checkapply.HK02DTO;
/*      */ import com.insigma.siis.local.business.civilmgmt.bs.CivilUtil;
/*      */ import com.insigma.siis.local.business.civilmgmt.bs.HK25DTO;
/*      */ import com.insigma.siis.local.business.civilmgmt.bs.HKC4DTO;
/*      */ import com.insigma.siis.local.business.civilmgmt.bs.InterfaceQueryDTO;
/*      */ import com.insigma.siis.local.business.civilmgmt.entity.Ea51;
/*      */ import com.insigma.siis.local.business.civilmgmt.entity.Hk01;
/*      */ import com.insigma.siis.local.business.civilmgmt.entity.Hk02;
/*      */ import com.insigma.siis.local.business.civilmgmt.entity.Hk02Id;
/*      */ import com.insigma.siis.local.business.civilmgmt.entity.Hk03;
/*      */ import com.insigma.siis.local.business.civilmgmt.entity.Hk03Id;
/*      */ import com.insigma.siis.local.business.civilmgmt.entity.Hk04;
/*      */ import com.insigma.siis.local.business.civilmgmt.entity.Hk09;
/*      */ import com.insigma.siis.local.business.civilmgmt.entity.Hk11;
/*      */ import com.insigma.siis.local.business.civilmgmt.entity.Hk12;
/*      */ import com.insigma.siis.local.business.civilmgmt.entity.Hk20;
/*      */ import com.insigma.siis.local.business.civilmgmt.entity.Hk60;
/*      */ import com.insigma.siis.local.business.civilmgmt.entity.Hkc1;
/*      */ import com.insigma.siis.local.business.civilmgmt.entity.Hkc2;
/*      */ import com.insigma.siis.local.business.civilmgmt.entity.Hkc3;
/*      */ import com.insigma.siis.local.business.civilmgmt.entity.Hkc8;
/*      */ import com.insigma.siis.local.business.civilmgmt.entity.Hkm2;
/*      */ import com.insigma.siis.local.business.civilmgmt.inforeg.HKC2DTO;
/*      */ import com.insigma.siis.local.business.civilmgmt.inforeg.personInfoDTO;
/*      */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*      */ import com.insigma.siis.local.business.common.entity.Ac01;
/*      */ import com.insigma.siis.local.business.cooperativemedicalcare.entity.Acn6t;
/*      */ import com.insigma.siis.local.business.cooperativemedicalcare.entity.Acn7t;
/*      */ import com.insigma.siis.local.module.civilcheckmgmt.checkapply.ACN6_7TDTO;
/*      */ import com.insigma.siis.local.module.civilcheckmgmt.checkapply.CheckApplyFormDTO;
/*      */ import com.insigma.siis.local.module.civilcheckmgmt.checkapply.HK11DTO;
/*      */ import com.insigma.siis.local.module.civilcheckmgmt.checkapply.HK12DTO;
/*      */ import com.insigma.siis.local.module.civilmgmt.inforeg.AlterInfoDTO;
/*      */ import com.insigma.siis.local.module.cooperativemedicalcare.civilmedreimbursed.MedExpensesDTO;
/*      */ import com.insigma.siis.local.util.DateUtil;
/*      */ import com.insigma.siis.local.util.SysCal;
/*      */ import com.lbs.leaf.cp.util.SysUtil;
/*      */ import java.text.ParseException;
/*      */ import java.text.SimpleDateFormat;
/*      */ import java.util.ArrayList;
/*      */ import java.util.Calendar;
/*      */ import java.util.Date;
/*      */ import java.util.HashMap;
/*      */ import java.util.Iterator;
/*      */ import java.util.List;
/*      */ import java.util.Vector;
/*      */ import org.hibernate.SQLQuery;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ public class CheckApplyBS
/*      */ {
/*      */   private List<HKC2DTO> items;
/*      */   private List<HK11DTO> items2;
/*      */   private List<HK12DTO> items3;
/*      */   private List<ACN6_7TDTO> items4;
/*      */   
/*      */   public List<HKC2DTO> getItems() {
/*   84 */     return this.items;
/*      */   }
/*      */   
/*      */   public void setItems(List<HKC2DTO> items) {
/*   88 */     this.items = items;
/*      */   }
/*      */   
/*      */   public List<ACN6_7TDTO> getItems4() {
/*   92 */     return this.items4;
/*      */   }
/*      */   
/*      */   public void setItems4(List<ACN6_7TDTO> items4) {
/*   96 */     this.items4 = items4;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public String produceHdpc() throws AppException {
/*  102 */     String hdpc = null;
/*  103 */     String hdpc_seq = null;
/*  104 */     HBSession sess = HBUtil.getHBSession();
/*  105 */     CommonQueryBS query = new CommonQueryBS();
/*  106 */     query.setConnection(sess.connection());
/*  107 */     String sql = "select last_number from user_sequences where sequence_name='SEQ_EKC001'";
/*      */     
/*  109 */     for (int i = 0;; i++) {
/*      */ 
/*      */       
/*      */       try {
/*  113 */         query.setQuerySQL(sql);
/*  114 */         Vector<?> vector = query.query();
/*  115 */         Iterator<?> iterator = vector.iterator();
/*  116 */         if (iterator != null)
/*      */         {
/*  118 */           while (iterator.hasNext()) {
/*      */             
/*  120 */             HashMap tmp = (HashMap)iterator.next();
/*  121 */             hdpc = tmp.get("last_number").toString();
/*      */           } 
/*      */         }
/*  124 */       } catch (Exception e) {
/*  125 */         throw new AppException("鐢熸垚鏍稿鎵规鍙峰嚭閿?", e);
/*      */       } 
/*  127 */       if (checkProHdpc(hdpc) != null) {
/*      */         break;
/*      */       }
/*  130 */       hdpc_seq = HBUtil.getSequence("SEQ_EKC001");
/*      */     } 
/*      */ 
/*      */     
/*  134 */     return hdpc;
/*      */   }
/*      */   
/*      */   public String checkProHdpc(String hdpc) throws AppException {
/*  138 */     HBSession sess = HBUtil.getHBSession();
/*  139 */     Ea51 ea51 = (Ea51)sess.createQuery("from Ea51 a where ekc001=" + hdpc).uniqueResult();
/*  140 */     if (ea51 != null) {
/*  141 */       return null;
/*      */     }
/*  143 */     return hdpc;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public personInfoDTO checkPerson(String aac001) throws AppException {
/*  157 */     personInfoDTO dto = new personInfoDTO();
/*  158 */     HBSession sess = HBUtil.getHBSession();
/*      */     
/*  160 */     Hkc1 hkc1 = (Hkc1)sess.createQuery("from Hkc1 a where aac001=" + aac001 + " and aae100='1' and (hkc320 = '' or hkc320 is null or hkc320 = '1' or hkc320 = '0')").uniqueResult();
/*  161 */     if (hkc1 != null) {
/*  162 */       dto.setMessage("璇ヤ汉鍛樺瓨鍦ㄤ綆淇濇垨鏀嚭鍨嬭传鍥颁俊鎭紝鏄惁鑾峰彇锛?);
/*      */     }
/*  164 */     Ac01 ac01 = (Ac01)sess.createQuery("from Ac01 where aac001=" + aac001).uniqueResult();
/*  165 */     if (ac01 == null) {
/*  166 */       throw new AppException("浜哄憳鍩烘湰淇℃伅涓嶅瓨鍦紒");
/*      */     }
/*  168 */     BeanUtil.propertyCopy(ac01, dto);
/*  169 */     return dto;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public ConResultDTO checkCondition(InterfaceQueryDTO dto) throws AppException {
/*  175 */     ConResultDTO redto = new ConResultDTO();
/*  176 */     HBSession sess = HBUtil.getHBSession();
/*  177 */     if (dto.getHkc142() == "1" || "1".equals(dto.getHkc142()) || dto.getHkc142() == "2" || "2".equals(dto.getHkc142())) {
/*      */       
/*      */       try {
/*  180 */         Hk01 hk01 = (Hk01)sess.createQuery("from Hk01 a where aac001=" + dto.getAac001() + " and aae100='1' and hkc142=" + dto.getHkc142()).uniqueResult();
/*  181 */         if (hk01 != null) {
/*  182 */           redto.setConRes(hk01.getHkc142());
/*      */         }
/*  184 */       } catch (Exception e) {
/*  185 */         throw new AppException("璇ヤ汉鍛樺瓨鍦ㄥ鏉″悓绫诲瀷鐨勬牳瀵规暟鎹?璇疯仈绯荤鐞嗗憳锛?);
/*      */       } 
/*  187 */     } else if (dto.getHkc142() == "8" || "8".equals(dto.getHkc142()) || dto.getHkc142() == "4" || "4".equals(dto.getHkc142()) || dto.getHkc142() == "5" || "5".equals(dto.getHkc142()) || dto.getHkc142() == "10" || "10".equals(dto.getHkc142())) {
/*      */       
/*      */       try {
/*  190 */         Hk01 hk01 = (Hk01)sess.createQuery("from Hk01 a where aac001=" + dto.getAac001() + " and aae100<>'0' and hkc142=" + dto.getHkc142()).uniqueResult();
/*  191 */         if (hk01 != null) {
/*  192 */           redto.setConRes("1");
/*      */         }
/*  194 */       } catch (Exception e) {
/*  195 */         redto.setConRes("1");
/*      */       } 
/*  197 */     } else if (dto.getHkc142() == "10" || "10".equals(dto.getHkc142())) {
/*      */       
/*      */       try {
/*  200 */         Hkm2 hkm2 = (Hkm2)sess.createQuery("from Hkm2 a where aac001=" + dto.getAac001() + " and aae100='1' and aae016 = '1' ").uniqueResult();
/*  201 */         if (hkm2 == null) {
/*  202 */           throw new AppException("璇ヤ汉鍛樹笉鏉戝瓙鏈夋晥鐨勭綍瑙佺梾鐧昏淇℃伅锛侊紒");
/*      */         }
/*  204 */       } catch (Exception e) {
/*  205 */         throw new AppException("璇ヤ汉鍛樹笉鏉戝瓙鏈夋晥鐨勭綍瑙佺梾鐧昏淇℃伅锛侊紒");
/*      */       } 
/*      */     } else {
/*      */       
/*      */       try {
/*  210 */         Hk01 hk01 = (Hk01)sess.createQuery("from Hk01 a where aac001=" + dto.getAac001() + " and aae100='1' and hkc142=" + dto.getHkc142()).uniqueResult();
/*  211 */         if (hk01 != null) {
/*  212 */           redto.setConRes(hk01.getHkc142());
/*      */         }
/*  214 */       } catch (Exception e) {
/*  215 */         throw new AppException("璇ヤ汉鍛樺瓨鍦ㄥ鏉″悓绫诲瀷鐨勬牳瀵规暟鎹?璇疯仈绯荤鐞嗗憳锛?);
/*      */       } 
/*      */     } 
/*      */ 
/*      */     
/*  220 */     return redto;
/*      */   }
/*      */ 
/*      */   
/*      */   public CheckApplyFormDTO takeMedExpenses(CheckApplyFormDTO dto) throws AppException {
/*  225 */     CheckApplyFormDTO redto = new CheckApplyFormDTO();
/*  226 */     HBSession sess = HBUtil.getHBSession();
/*  227 */     CommonQueryBS query = new CommonQueryBS();
/*  228 */     query.setConnection(sess.connection());
/*  229 */     if (dto.getHkc142().equals("5") || dto.getHkc142().equals("10")) {
/*  230 */       String sqlS = "select aac001,aaz001,aac003,eac001,aae135,aab004,aae044,ekb065,aaz308,aaz216,aae283,aaz217,akc194,expcla from (";
/*      */ 
/*      */       
/*  233 */       String sql0 = "select q.aac001,t.aaz001,q.aac003,q.eac001,q.aae135,r.aab004, s.aae044, t.ekb065, t.aaz308,t.aaz216,t.aae283,t.aaz217,t.akc194,'0' expcla,t.ake010,t.aka077 from kc25 t, kb01 s, ae10 r,ac01 q where t.aac001 = q.aac001 and t.aaz107 = s.aaz107 and t.aaz001 = r.aaz001 and t.aac001 =" + 
/*      */         
/*  235 */         dto.getAac001() + " and t.ake010>=" + 
/*  236 */         dto.getAke010ST() + " and t.ake010<=" + dto.getAke010ET() + " and t.aka077='0' " + 
/*  237 */         "and not exists (select 1 from acn7 where aaz308_kc25=t.aaz308)";
/*      */       
/*  239 */       String sql1 = "select q.aac001,t.aaz001,q.aac003,q.eac001,q.aae135,r.aab004, s.aae044, t.ekb065, t.aaz308,t.aaz216,t.aae283,t.aaz217,t.akc194,'1' expcla,t.ake010,t.aka077 from kc25 t, kb01 s, ae10 r,ac01 q where t.aac001 = q.aac001 and t.aaz107 = s.aaz107 and t.aaz001 = r.aaz001 and t.aac001 =" + 
/*      */         
/*  241 */         dto.getAac001() + " and t.ake010>=" + 
/*  242 */         dto.getAke010ST() + " and t.ake010<=" + dto.getAke010ET() + " and t.aka077='0' " + 
/*  243 */         "and exists (select 1 from acn7 where aaz308_kc25=t.aaz308)";
/*      */       
/*  245 */       String sqlE = ") where ake010>=" + dto.getAke010ST() + " and ake010<=" + dto.getAke010ET() + " and aka077='0' " + 
/*  246 */         "order by akc194 desc";
/*      */       
/*  248 */       String sql = String.valueOf(sqlS) + sql0 + " union all " + sql1 + sqlE;
/*  249 */       query.setQuerySQL(sql);
/*  250 */       Vector<?> vector = query.query();
/*  251 */       Iterator<?> iterator = vector.iterator();
/*  252 */       List<MedExpensesDTO> expData = new ArrayList<MedExpensesDTO>();
/*  253 */       if (iterator != null)
/*      */       {
/*  255 */         while (iterator.hasNext()) {
/*      */           
/*  257 */           HashMap tmp = (HashMap)iterator.next();
/*  258 */           Long aac001 = Long.valueOf(Long.parseLong(tmp.get("aac001").toString()));
/*  259 */           Long aaz001 = Long.valueOf(Long.parseLong(tmp.get("aaz001").toString()));
/*  260 */           String aac003 = tmp.get("aac003").toString();
/*  261 */           String eac001 = tmp.get("eac001").toString();
/*  262 */           String aae135 = tmp.get("aae135").toString();
/*  263 */           String aab004 = tmp.get("aab004").toString();
/*  264 */           String aae044 = tmp.get("aae044").toString();
/*  265 */           Double ekb065 = Double.valueOf(Double.parseDouble(tmp.get("ekb065").toString()));
/*  266 */           Long aaz308 = Long.valueOf(Long.parseLong(tmp.get("aaz308").toString()));
/*  267 */           Long aaz216 = Long.valueOf(Long.parseLong(tmp.get("aaz216").toString()));
/*  268 */           Long aae283 = Long.valueOf(Long.parseLong(tmp.get("aae283").toString()));
/*  269 */           Long aaz217 = Long.valueOf(Long.parseLong(tmp.get("aaz217").toString()));
/*  270 */           String expcla = tmp.get("expcla").toString();
/*  271 */           String akc194 = tmp.get("akc194").toString();
/*  272 */           MedExpensesDTO expdto = new MedExpensesDTO();
/*  273 */           expdto.setAac001(aac001);
/*  274 */           expdto.setAaz001(aaz001);
/*  275 */           expdto.setAac003(aac003);
/*  276 */           expdto.setEac001(eac001);
/*  277 */           expdto.setAae135(aae135);
/*  278 */           expdto.setAab004(aab004);
/*  279 */           expdto.setAae044(aae044);
/*  280 */           expdto.setEkb065(ekb065);
/*  281 */           expdto.setBxbl(null);
/*  282 */           expdto.setAaz308(aaz308);
/*  283 */           expdto.setAaz216(aaz216);
/*  284 */           expdto.setAae283(aae283);
/*  285 */           expdto.setAaz217(aaz217);
/*  286 */           expdto.setExpcla(expcla);
/*  287 */           expdto.setAkc194(akc194);
/*  288 */           expData.add(expdto);
/*      */         } 
/*      */       }
/*  291 */       redto.setExpData(expData);
/*      */       
/*  293 */       String sqlkc40 = "select ekb007 from kc40 where aac001 = " + dto.getAac001() + " and aae001=" + dto.getAke010ST().substring(0, 4);
/*  294 */       query.setQuerySQL(sqlkc40);
/*  295 */       Vector<?> vector1 = query.query();
/*  296 */       Iterator<?> iterator1 = vector1.iterator();
/*  297 */       Double ekb007 = null;
/*  298 */       if (iterator1 != null) {
/*  299 */         while (iterator1.hasNext()) {
/*  300 */           HashMap tmp = (HashMap)iterator1.next();
/*  301 */           ekb007 = Double.valueOf(Double.parseDouble(tmp.get("ekb007").toString()));
/*      */         } 
/*      */       }
/*  304 */       redto.setEkb007(ekb007);
/*      */ 
/*      */       
/*  307 */       CommonQueryBS queryHkc001 = new CommonQueryBS();
/*  308 */       queryHkc001.setConnection(sess.connection());
/*  309 */       String sqlHkc001 = "select * from hkc1 t where t.aae100=1 and t.hkc001 in (select hkc001 from hkc2 a where a.aac001 = " + dto.getAac001() + " and (a.hkc305 is null or a.hkc305=1))";
/*  310 */       queryHkc001.setQuerySQL(sqlHkc001);
/*  311 */       Vector<?> vectorHkc001 = queryHkc001.query();
/*  312 */       Iterator<?> iteratorH = vectorHkc001.iterator();
/*  313 */       if (iteratorH != null)
/*      */       {
/*  315 */         while (iteratorH.hasNext())
/*      */         {
/*  317 */           HashMap tmp = (HashMap)iteratorH.next();
/*  318 */           Long hkc001 = Long.valueOf(Long.parseLong(tmp.get("hkc001").toString()));
/*  319 */           String hkc009 = null;
/*  320 */           if (tmp.get("hkc009") != null) {
/*  321 */             hkc009 = tmp.get("hkc009").toString();
/*      */           }
/*  323 */           String hkc010 = null;
/*  324 */           if (tmp.get("hkc010") != null) {
/*  325 */             hkc010 = tmp.get("hkc010").toString();
/*      */           }
/*  327 */           String hkc013 = null;
/*  328 */           if (tmp.get("hkc013") != null) {
/*  329 */             hkc013 = tmp.get("hkc013").toString();
/*      */           }
/*  331 */           Double hkc014 = null;
/*  332 */           if (tmp.get("hkc014") != null) {
/*  333 */             hkc014 = Double.valueOf(Double.parseDouble(tmp.get("hkc014").toString()));
/*      */           }
/*  335 */           redto.setHkc001(hkc001);
/*  336 */           redto.setHkc009(hkc009);
/*  337 */           redto.setHkc010(hkc010);
/*  338 */           redto.setHkc013(hkc013);
/*  339 */           redto.setHkc014(hkc014.toString());
/*      */         }
/*      */       
/*      */       }
/*      */     }
/*      */     else {
/*      */       
/*  346 */       if (dto.getBxyxqBZ().equals("0")) {
/*  347 */         String sqla = "select max(aae030),max(aae031) from acn6 where aac001 =" + dto.getAac001();
/*  348 */         SQLQuery sQLQuery1 = sess.createSQLQuery(sqla);
/*  349 */         Iterator<Object[]> ite = sQLQuery1.list().iterator();
/*  350 */         if (ite.hasNext()) {
/*  351 */           Object[] obj = ite.next();
/*  352 */           if (obj[0] != null && !obj[0].equals("")) {
/*  353 */             Date d = new Date();
/*  354 */             SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd");
/*  355 */             String dateNowStr = sdf.format(d);
/*  356 */             Long a = Long.valueOf(Long.parseLong(dateNowStr));
/*  357 */             String b = obj[1].toString();
/*  358 */             Calendar c = Calendar.getInstance();
/*      */             try {
/*  360 */               Date date = sdf.parse(b);
/*  361 */               c.setTime(date);
/*  362 */               int day = c.get(5);
/*  363 */               c.set(5, day + 1);
/*  364 */               String dayAfter = sdf.format(c.getTime());
/*  365 */               if (a.longValue() - Long.parseLong(obj[1].toString()) > 300L) {
/*  366 */                 dto.setAke010S(dayAfter);
/*  367 */                 dto.setAke010E(dateNowStr);
/*  368 */                 dto.setAae030a(Long.valueOf(Long.parseLong(obj[0].toString())));
/*  369 */                 dto.setAae031a(Long.valueOf(Long.parseLong(obj[1].toString())));
/*  370 */                 redto.setAke010S(dayAfter);
/*  371 */                 redto.setAke010E(dateNowStr);
/*  372 */                 redto.setAae030a(Long.valueOf(Long.parseLong(obj[0].toString())));
/*  373 */                 redto.setAae031a(Long.valueOf(Long.parseLong(obj[1].toString())));
/*  374 */                 redto.setBxyxqBZ("1");
/*      */               } else {
/*  376 */                 dto.setAke010S(obj[0].toString());
/*  377 */                 dto.setAke010E(obj[1].toString());
/*  378 */                 dto.setAae030a(Long.valueOf(Long.parseLong(obj[0].toString())));
/*  379 */                 dto.setAae031a(Long.valueOf(Long.parseLong(obj[1].toString())));
/*  380 */                 redto.setAke010S(obj[0].toString());
/*  381 */                 redto.setAke010E(obj[1].toString());
/*  382 */                 redto.setAae030a(Long.valueOf(Long.parseLong(obj[0].toString())));
/*  383 */                 redto.setAae031a(Long.valueOf(Long.parseLong(obj[1].toString())));
/*  384 */                 redto.setBxyxqBZ("1");
/*      */               } 
/*  386 */             } catch (ParseException e) {
/*  387 */               e.printStackTrace();
/*      */             } 
/*      */           } else {
/*  390 */             redto.setAke010S(dto.getAke010S());
/*  391 */             redto.setAke010E(dto.getAke010E());
/*  392 */             redto.setAae030a(Long.valueOf(0L));
/*  393 */             redto.setAae031a(Long.valueOf(0L));
/*  394 */             redto.setBxyxqBZ("1");
/*      */           } 
/*      */         } else {
/*  397 */           redto.setAke010S(dto.getAke010S());
/*  398 */           redto.setAke010E(dto.getAke010E());
/*  399 */           redto.setAae030a(Long.valueOf(0L));
/*  400 */           redto.setAae031a(Long.valueOf(0L));
/*  401 */           redto.setBxyxqBZ("1");
/*      */         } 
/*      */       } else {
/*  404 */         redto.setAke010S(dto.getAke010S());
/*  405 */         redto.setAke010E(dto.getAke010E());
/*  406 */         String sqla = "select max(aae030),max(aae031) from acn6 where aac001 =" + dto.getAac001();
/*  407 */         SQLQuery sQLQuery1 = sess.createSQLQuery(sqla);
/*  408 */         Iterator<Object[]> ite = sQLQuery1.list().iterator();
/*  409 */         if (ite.hasNext()) {
/*  410 */           Object[] obj = ite.next();
/*  411 */           if (obj[0] != null && !obj[0].equals("")) {
/*  412 */             redto.setAae030a(Long.valueOf(Long.parseLong(obj[0].toString())));
/*  413 */             redto.setAae031a(Long.valueOf(Long.parseLong(obj[1].toString())));
/*      */           } else {
/*  415 */             redto.setAke010S(dto.getAke010S());
/*  416 */             redto.setAke010E(dto.getAke010E());
/*  417 */             redto.setAae030a(Long.valueOf(0L));
/*  418 */             redto.setAae031a(Long.valueOf(0L));
/*  419 */             redto.setBxyxqBZ("1");
/*      */           } 
/*      */         } else {
/*  422 */           redto.setAke010S(dto.getAke010S());
/*  423 */           redto.setAke010E(dto.getAke010E());
/*  424 */           redto.setAae030a(Long.valueOf(0L));
/*  425 */           redto.setAae031a(Long.valueOf(0L));
/*  426 */           redto.setBxyxqBZ("1");
/*      */         } 
/*      */       } 
/*      */       
/*  430 */       String sqlS = "select aac001,aaz001,aac003,eac001,aae135,aab004,aae044,ekb065,nvl(ekb066,0) ekb066,aaz308,aaz216,aae283,aaz217,akc194,expcla from (";
/*      */ 
/*      */       
/*  433 */       String sql0 = "select q.aac001,t.aaz001,q.aac003,q.eac001,q.aae135,r.aab004, s.aae044, t.ekb065,t.ekb066-nvl((select sum(eke022) from kc22 where aaz216=t.aaz216 and aae283=t.aae283 and ake001 in ('7000000000000001','9000000000000001') ),0)-nvl((select sum(akc268) from kc22 where aaz216=t.aaz216 and aae283=t.aae283 ),0) ekb066, t.aaz308,t.aaz216,t.aae283,t.aaz217,t.akc194,'0' expcla,t.ake010,t.aka077 from kc25 t, kb01 s, ae10 r,ac01 q where t.aac001 = q.aac001 and t.aaz107 = s.aaz107 and t.aaz001 = r.aaz001 and t.aac001 =" + 
/*      */ 
/*      */ 
/*      */         
/*  437 */         dto.getAac001() + " and t.ake010>=" + 
/*  438 */         dto.getAke010S() + " and t.ake010<=" + dto.getAke010E() + " and t.aka077='0' " + 
/*  439 */         "and not exists (select 1 from acn7 where aaz308_kc25=t.aaz308)";
/*      */       
/*  441 */       String sql1 = "select q.aac001,t.aaz001,q.aac003,q.eac001,q.aae135,r.aab004, s.aae044, t.ekb065,t.ekb066-(select sum(eke022) from kc22 where aaz216=t.aaz216 and aae283=t.aae283 and ake001 in ('7000000000000001','9000000000000001') )-(select sum(akc268) from kc22 where aaz216=t.aaz216 and aae283=t.aae283 ), t.aaz308,t.aaz216,t.aae283,t.aaz217,t.akc194,'1' expcla,t.ake010,t.aka077 from kc25 t, kb01 s, ae10 r,ac01 q where t.aac001 = q.aac001 and t.aaz107 = s.aaz107 and t.aaz001 = r.aaz001 and t.aac001 =" + 
/*      */ 
/*      */ 
/*      */         
/*  445 */         dto.getAac001() + " and t.ake010>=" + 
/*  446 */         dto.getAke010S() + " and t.ake010<=" + dto.getAke010E() + " and t.aka077='0' " + 
/*  447 */         "and exists (select 1 from acn7 where aaz308_kc25=t.aaz308)";
/*      */       
/*  449 */       String sqlE = ") where ake010>=" + dto.getAke010S() + " and ake010<=" + dto.getAke010E() + " and aka077='0' " + 
/*  450 */         "order by akc194 desc";
/*      */       
/*  452 */       String sql = String.valueOf(sqlS) + sql0 + " union all " + sql1 + sqlE;
/*  453 */       query.setQuerySQL(sql);
/*  454 */       Vector<?> vector = query.query();
/*  455 */       Iterator<?> iterator = vector.iterator();
/*  456 */       List<MedExpensesDTO> expData = new ArrayList<MedExpensesDTO>();
/*  457 */       if (iterator != null)
/*      */       {
/*  459 */         while (iterator.hasNext()) {
/*      */           
/*  461 */           HashMap tmp = (HashMap)iterator.next();
/*  462 */           Long aac001 = Long.valueOf(Long.parseLong(tmp.get("aac001").toString()));
/*  463 */           Long aaz001 = Long.valueOf(Long.parseLong(tmp.get("aaz001").toString()));
/*  464 */           String aac003 = tmp.get("aac003").toString();
/*  465 */           String eac001 = tmp.get("eac001").toString();
/*  466 */           String aae135 = tmp.get("aae135").toString();
/*  467 */           String aab004 = tmp.get("aab004").toString();
/*  468 */           String aae044 = tmp.get("aae044").toString();
/*  469 */           Double ekb065 = Double.valueOf(Double.parseDouble(tmp.get("ekb065").toString()));
/*  470 */           Double ekb066 = Double.valueOf(Double.parseDouble(tmp.get("ekb066").toString()));
/*  471 */           Long aaz308 = Long.valueOf(Long.parseLong(tmp.get("aaz308").toString()));
/*  472 */           Long aaz216 = Long.valueOf(Long.parseLong(tmp.get("aaz216").toString()));
/*  473 */           Long aae283 = Long.valueOf(Long.parseLong(tmp.get("aae283").toString()));
/*  474 */           Long aaz217 = Long.valueOf(Long.parseLong(tmp.get("aaz217").toString()));
/*  475 */           String expcla = tmp.get("expcla").toString();
/*  476 */           String akc194 = tmp.get("akc194").toString();
/*  477 */           MedExpensesDTO expdto = new MedExpensesDTO();
/*  478 */           expdto.setAac001(aac001);
/*  479 */           expdto.setAaz001(aaz001);
/*  480 */           expdto.setAac003(aac003);
/*  481 */           expdto.setEac001(eac001);
/*  482 */           expdto.setAae135(aae135);
/*  483 */           expdto.setAab004(aab004);
/*  484 */           expdto.setAae044(aae044);
/*  485 */           expdto.setEkb065(ekb065);
/*  486 */           expdto.setEkb066(ekb066);
/*  487 */           expdto.setAaz308(aaz308);
/*  488 */           expdto.setAaz216(aaz216);
/*  489 */           expdto.setAae283(aae283);
/*  490 */           expdto.setAaz217(aaz217);
/*  491 */           expdto.setExpcla(expcla);
/*  492 */           expdto.setAkc194(akc194);
/*  493 */           expData.add(expdto);
/*      */         } 
/*      */       }
/*  496 */       redto.setExpData(expData);
/*      */       
/*  498 */       String sqlyh = "select a.aae009, a.aae008, a.aae010, b.aae135 from kc54 a, ac01 b where a.aac001 = b.aac001 and a.aae100 = '1' and a.eaz050 = '1' and a.aac001 = " + 
/*      */ 
/*      */         
/*  501 */         dto.getAac001() + " and rownum = '1' order by a.EAZ050";
/*  502 */       SQLQuery sQLQuery = sess.createSQLQuery(sqlyh);
/*  503 */       Iterator<Object[]> ite1 = sQLQuery.list().iterator();
/*  504 */       if (ite1.hasNext()) {
/*  505 */         Object[] obj = ite1.next();
/*  506 */         if (obj[0] != null && !obj[0].equals("")) {
/*  507 */           redto.setHkc200(obj[0].toString());
/*  508 */           redto.setAae008(obj[1].toString());
/*  509 */           redto.setAae010(obj[2].toString());
/*  510 */           redto.setHkc301(obj[3].toString());
/*      */         } 
/*      */       } 
/*      */       
/*  514 */       CommonQueryBS queryHkc001 = new CommonQueryBS();
/*  515 */       queryHkc001.setConnection(sess.connection());
/*  516 */       String sqlHkc001 = "select * from hkc1 t where t.aae100=1 and t.hkc001 in (select hkc001 from hkc2 a where a.aac001 = " + dto.getAac001() + " and (a.hkc305 is null or a.hkc305=1))";
/*  517 */       queryHkc001.setQuerySQL(sqlHkc001);
/*  518 */       Vector<?> vectorHkc001 = queryHkc001.query();
/*  519 */       Iterator<?> iteratorH = vectorHkc001.iterator();
/*  520 */       if (iteratorH != null)
/*      */       {
/*  522 */         while (iteratorH.hasNext()) {
/*      */           
/*  524 */           HashMap tmp = (HashMap)iteratorH.next();
/*  525 */           Long hkc001 = Long.valueOf(Long.parseLong(tmp.get("hkc001").toString()));
/*  526 */           String hkc009 = null;
/*  527 */           if (tmp.get("hkc009") != null) {
/*  528 */             hkc009 = tmp.get("hkc009").toString();
/*      */           }
/*  530 */           String hkc010 = null;
/*  531 */           if (tmp.get("hkc010") != null) {
/*  532 */             hkc010 = tmp.get("hkc010").toString();
/*      */           }
/*  534 */           String hkc013 = null;
/*  535 */           if (tmp.get("hkc013") != null) {
/*  536 */             hkc013 = tmp.get("hkc013").toString();
/*      */           }
/*  538 */           Double hkc014 = null;
/*  539 */           if (tmp.get("hkc014") != null) {
/*  540 */             hkc014 = Double.valueOf(Double.parseDouble(tmp.get("hkc014").toString()));
/*      */           }
/*  542 */           redto.setHkc001(hkc001);
/*  543 */           redto.setHkc009(hkc009);
/*  544 */           redto.setHkc010(hkc010);
/*  545 */           redto.setHkc013(hkc013);
/*  546 */           redto.setHkc014(hkc014.toString());
/*      */         } 
/*      */       }
/*      */     } 
/*  550 */     return redto;
/*      */   }
/*      */ 
/*      */   
/*      */   public CheckApplyFormDTO jttakeMedExpenses(CheckApplyFormDTO dto) throws AppException {
/*  555 */     CheckApplyFormDTO redto = new CheckApplyFormDTO();
/*  556 */     HBSession sess = HBUtil.getHBSession();
/*  557 */     CommonQueryBS query = new CommonQueryBS();
/*  558 */     query.setConnection(sess.connection());
/*  559 */     String jtaac001 = dto.getJtaac001();
/*  560 */     String[] jts = jtaac001.split("a");
/*  561 */     String j = "'"; byte b; int i; String[] arrayOfString1;
/*  562 */     for (i = (arrayOfString1 = jts).length, b = 0; b < i; ) { String jt = arrayOfString1[b];
/*  563 */       j = String.valueOf(j) + jt + "','"; b++; }
/*      */     
/*  565 */     j = j.substring(3, j.length() - 2);
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  570 */     if (dto.getBxyxqBZ().equals("0")) {
/*  571 */       String sqla = "select max(aae030),max(aae031) from acn6 where aac001 =" + dto.getAac001();
/*  572 */       SQLQuery sQLQuery1 = sess.createSQLQuery(sqla);
/*  573 */       Iterator<Object[]> ite = sQLQuery1.list().iterator();
/*  574 */       if (ite.hasNext()) {
/*  575 */         Object[] obj = ite.next();
/*  576 */         if (obj[0] != null && !obj[0].equals("")) {
/*  577 */           Date d = new Date();
/*  578 */           SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd");
/*  579 */           String dateNowStr = sdf.format(d);
/*  580 */           Long a = Long.valueOf(Long.parseLong(dateNowStr));
/*  581 */           String str1 = obj[1].toString();
/*  582 */           Calendar c = Calendar.getInstance();
/*      */           try {
/*  584 */             Date date = sdf.parse(str1);
/*  585 */             c.setTime(date);
/*  586 */             int day = c.get(5);
/*  587 */             c.set(5, day + 1);
/*  588 */             String dayAfter = sdf.format(c.getTime());
/*  589 */             if (a.longValue() - Long.parseLong(obj[1].toString()) > 300L) {
/*  590 */               dto.setAke010S(dayAfter);
/*  591 */               dto.setAke010E(dateNowStr);
/*  592 */               dto.setAae030a(Long.valueOf(Long.parseLong(obj[0].toString())));
/*  593 */               dto.setAae031a(Long.valueOf(Long.parseLong(obj[1].toString())));
/*  594 */               redto.setAke010S(dayAfter);
/*  595 */               redto.setAke010E(dateNowStr);
/*  596 */               redto.setAae030a(Long.valueOf(Long.parseLong(obj[0].toString())));
/*  597 */               redto.setAae031a(Long.valueOf(Long.parseLong(obj[1].toString())));
/*  598 */               redto.setBxyxqBZ("1");
/*      */             } else {
/*  600 */               dto.setAke010S(obj[0].toString());
/*  601 */               dto.setAke010E(obj[1].toString());
/*  602 */               dto.setAae030a(Long.valueOf(Long.parseLong(obj[0].toString())));
/*  603 */               dto.setAae031a(Long.valueOf(Long.parseLong(obj[1].toString())));
/*  604 */               redto.setAke010S(obj[0].toString());
/*  605 */               redto.setAke010E(obj[1].toString());
/*  606 */               redto.setAae030a(Long.valueOf(Long.parseLong(obj[0].toString())));
/*  607 */               redto.setAae031a(Long.valueOf(Long.parseLong(obj[1].toString())));
/*  608 */               redto.setBxyxqBZ("1");
/*      */             } 
/*  610 */           } catch (ParseException e) {
/*  611 */             e.printStackTrace();
/*      */           } 
/*      */         } else {
/*  614 */           redto.setAke010S(dto.getAke010S());
/*  615 */           redto.setAke010E(dto.getAke010E());
/*  616 */           redto.setAae030a(Long.valueOf(0L));
/*  617 */           redto.setAae031a(Long.valueOf(0L));
/*  618 */           redto.setBxyxqBZ("1");
/*      */         } 
/*      */       } else {
/*  621 */         redto.setAke010S(dto.getAke010S());
/*  622 */         redto.setAke010E(dto.getAke010E());
/*  623 */         redto.setAae030a(Long.valueOf(0L));
/*  624 */         redto.setAae031a(Long.valueOf(0L));
/*  625 */         redto.setBxyxqBZ("1");
/*      */       } 
/*      */     } else {
/*  628 */       redto.setAke010S(dto.getAke010S());
/*  629 */       redto.setAke010E(dto.getAke010E());
/*  630 */       String sqla = "select max(aae030),max(aae031) from acn6 where aac001 =" + dto.getAac001();
/*  631 */       SQLQuery sQLQuery1 = sess.createSQLQuery(sqla);
/*  632 */       Iterator<Object[]> ite = sQLQuery1.list().iterator();
/*  633 */       if (ite.hasNext()) {
/*  634 */         Object[] obj = ite.next();
/*  635 */         if (obj[0] != null && !obj[0].equals("")) {
/*  636 */           redto.setAae030a(Long.valueOf(Long.parseLong(obj[0].toString())));
/*  637 */           redto.setAae031a(Long.valueOf(Long.parseLong(obj[1].toString())));
/*      */         } else {
/*  639 */           redto.setAke010S(dto.getAke010S());
/*  640 */           redto.setAke010E(dto.getAke010E());
/*  641 */           redto.setAae030a(Long.valueOf(0L));
/*  642 */           redto.setAae031a(Long.valueOf(0L));
/*  643 */           redto.setBxyxqBZ("1");
/*      */         } 
/*      */       } else {
/*  646 */         redto.setAke010S(dto.getAke010S());
/*  647 */         redto.setAke010E(dto.getAke010E());
/*  648 */         redto.setAae030a(Long.valueOf(0L));
/*  649 */         redto.setAae031a(Long.valueOf(0L));
/*  650 */         redto.setBxyxqBZ("1");
/*      */       } 
/*      */     } 
/*      */     
/*  654 */     String sqlS = "select aac001,aaz001,aac003,eac001,aae135,aab004,aae044,ekb065,nvl(ekb066,0) ekb066,aaz308,aaz216,aae283,aaz217,akc194,expcla from (";
/*      */ 
/*      */     
/*  657 */     String sql0 = "select q.aac001,t.aaz001,q.aac003,q.eac001,q.aae135,r.aab004, s.aae044, t.ekb065,t.ekb066-nvl((select sum(eke022) from kc22 where aaz216=t.aaz216 and aae283=t.aae283 and ake001='7000000000000001' ),0)-nvl((select sum(akc268) from kc22 where aaz216=t.aaz216 and aae283=t.aae283 ),0) ekb066, t.aaz308,t.aaz216,t.aae283,t.aaz217,t.akc194,'0' expcla,t.ake010,t.aka077 from kc25 t, kb01 s, ae10 r,ac01 q where t.aac001 = q.aac001 and t.aaz107 = s.aaz107 and t.aaz001 = r.aaz001 and t.aac001 in (" + 
/*      */ 
/*      */       
/*  660 */       j + ") and t.ake010>=" + 
/*  661 */       dto.getAke010S() + " and t.ake010<=" + dto.getAke010E() + " and t.aka077='0' " + 
/*  662 */       "and not exists (select 1 from acn7 where aaz308_kc25=t.aaz308)";
/*      */     
/*  664 */     String sql1 = "select q.aac001,t.aaz001,q.aac003,q.eac001,q.aae135,r.aab004, s.aae044, t.ekb065,t.ekb066-(select sum(eke022) from kc22 where aaz216=t.aaz216 and aae283=t.aae283 and ake001='7000000000000001' )-(select sum(akc268) from kc22 where aaz216=t.aaz216 and aae283=t.aae283 ), t.aaz308,t.aaz216,t.aae283,t.aaz217,t.akc194,'1' expcla,t.ake010,t.aka077 from kc25 t, kb01 s, ae10 r,ac01 q where t.aac001 = q.aac001 and t.aaz107 = s.aaz107 and t.aaz001 = r.aaz001 and t.aac001 in (" + 
/*      */ 
/*      */       
/*  667 */       j + ") and t.ake010>=" + 
/*  668 */       dto.getAke010S() + " and t.ake010<=" + dto.getAke010E() + " and t.aka077='0' " + 
/*  669 */       "and exists (select 1 from acn7 where aaz308_kc25=t.aaz308)";
/*      */     
/*  671 */     String sqlE = ") where ake010>=" + dto.getAke010S() + " and ake010<=" + dto.getAke010E() + " and aka077='0' " + 
/*  672 */       "order by akc194 desc";
/*      */     
/*  674 */     String sql = String.valueOf(sqlS) + sql0 + " union all " + sql1 + sqlE;
/*  675 */     query.setQuerySQL(sql);
/*  676 */     Vector<?> vector = query.query();
/*  677 */     Iterator<?> iterator = vector.iterator();
/*  678 */     List<MedExpensesDTO> expData = new ArrayList<MedExpensesDTO>();
/*  679 */     if (iterator != null)
/*      */     {
/*  681 */       while (iterator.hasNext()) {
/*      */         
/*  683 */         HashMap tmp = (HashMap)iterator.next();
/*  684 */         Long aac001 = Long.valueOf(Long.parseLong(tmp.get("aac001").toString()));
/*  685 */         Long aaz001 = Long.valueOf(Long.parseLong(tmp.get("aaz001").toString()));
/*  686 */         String aac003 = tmp.get("aac003").toString();
/*  687 */         String eac001 = tmp.get("eac001").toString();
/*  688 */         String aae135 = tmp.get("aae135").toString();
/*  689 */         String aab004 = tmp.get("aab004").toString();
/*  690 */         String aae044 = tmp.get("aae044").toString();
/*  691 */         Double ekb065 = Double.valueOf(Double.parseDouble(tmp.get("ekb065").toString()));
/*  692 */         Double ekb066 = Double.valueOf(Double.parseDouble(tmp.get("ekb066").toString()));
/*  693 */         Long aaz308 = Long.valueOf(Long.parseLong(tmp.get("aaz308").toString()));
/*  694 */         Long aaz216 = Long.valueOf(Long.parseLong(tmp.get("aaz216").toString()));
/*  695 */         Long aae283 = Long.valueOf(Long.parseLong(tmp.get("aae283").toString()));
/*  696 */         Long aaz217 = Long.valueOf(Long.parseLong(tmp.get("aaz217").toString()));
/*  697 */         String expcla = tmp.get("expcla").toString();
/*  698 */         String akc194 = tmp.get("akc194").toString();
/*  699 */         MedExpensesDTO expdto = new MedExpensesDTO();
/*  700 */         expdto.setAac001(aac001);
/*  701 */         expdto.setAaz001(aaz001);
/*  702 */         expdto.setAac003(aac003);
/*  703 */         expdto.setEac001(eac001);
/*  704 */         expdto.setAae135(aae135);
/*  705 */         expdto.setAab004(aab004);
/*  706 */         expdto.setAae044(aae044);
/*  707 */         expdto.setEkb065(ekb065);
/*  708 */         expdto.setEkb066(ekb066);
/*  709 */         expdto.setAaz308(aaz308);
/*  710 */         expdto.setAaz216(aaz216);
/*  711 */         expdto.setAae283(aae283);
/*  712 */         expdto.setAaz217(aaz217);
/*  713 */         expdto.setExpcla(expcla);
/*  714 */         expdto.setAkc194(akc194);
/*  715 */         expData.add(expdto);
/*      */       } 
/*      */     }
/*  718 */     redto.setExpData(expData);
/*      */     
/*  720 */     String sqlyh = "select a.aae009, a.aae008, a.aae010, b.aae135 from kc54 a, ac01 b where a.aac001 = b.aac001 and a.aae100 = '1' and a.eaz050 = '1' and a.aac001 = " + 
/*      */ 
/*      */       
/*  723 */       dto.getAac001() + " and rownum = '1' order by a.EAZ050";
/*  724 */     SQLQuery sQLQuery = sess.createSQLQuery(sqlyh);
/*  725 */     Iterator<Object[]> ite1 = sQLQuery.list().iterator();
/*  726 */     if (ite1.hasNext()) {
/*  727 */       Object[] obj = ite1.next();
/*  728 */       if (obj[0] != null && !obj[0].equals("")) {
/*  729 */         redto.setHkc200(obj[0].toString());
/*  730 */         redto.setAae008(obj[1].toString());
/*  731 */         redto.setAae010(obj[2].toString());
/*  732 */         redto.setHkc301(obj[3].toString());
/*      */       } 
/*      */     } 
/*      */     
/*  736 */     CommonQueryBS queryHkc001 = new CommonQueryBS();
/*  737 */     queryHkc001.setConnection(sess.connection());
/*  738 */     String sqlHkc001 = "select * from hkc1 t where t.aae100=1 and t.hkc001 in (select hkc001 from hkc2 a where a.aac001 = " + dto.getAac001() + " and (a.hkc305 is null or a.hkc305=1))";
/*  739 */     queryHkc001.setQuerySQL(sqlHkc001);
/*  740 */     Vector<?> vectorHkc001 = queryHkc001.query();
/*  741 */     Iterator<?> iteratorH = vectorHkc001.iterator();
/*  742 */     if (iteratorH != null)
/*      */     {
/*  744 */       while (iteratorH.hasNext()) {
/*      */         
/*  746 */         HashMap tmp = (HashMap)iteratorH.next();
/*  747 */         Long hkc001 = Long.valueOf(Long.parseLong(tmp.get("hkc001").toString()));
/*  748 */         String hkc009 = null;
/*  749 */         if (tmp.get("hkc009") != null) {
/*  750 */           hkc009 = tmp.get("hkc009").toString();
/*      */         }
/*  752 */         String hkc010 = null;
/*  753 */         if (tmp.get("hkc010") != null) {
/*  754 */           hkc010 = tmp.get("hkc010").toString();
/*      */         }
/*  756 */         String hkc013 = null;
/*  757 */         if (tmp.get("hkc013") != null) {
/*  758 */           hkc013 = tmp.get("hkc013").toString();
/*      */         }
/*  760 */         Double hkc014 = null;
/*  761 */         if (tmp.get("hkc014") != null) {
/*  762 */           hkc014 = Double.valueOf(Double.parseDouble(tmp.get("hkc014").toString()));
/*      */         }
/*  764 */         redto.setHkc001(hkc001);
/*  765 */         redto.setHkc009(hkc009);
/*  766 */         redto.setHkc010(hkc010);
/*  767 */         redto.setHkc013(hkc013);
/*  768 */         redto.setHkc014(hkc014.toString());
/*      */       } 
/*      */     }
/*      */     
/*  772 */     return redto;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public AlterInfoDTO takeInfo(String aac001) throws AppException {
/*  778 */     AlterInfoDTO dto = new AlterInfoDTO();
/*  779 */     HBSession sess = HBUtil.getHBSession();
/*      */     
/*  781 */     Hkc1 hkc1 = (Hkc1)sess.createQuery("from Hkc1 a where aac001=" + aac001 + " and aae100='1' and (hkc320 = '' or hkc320 is null or hkc320 = '1' or hkc320 = '0')").uniqueResult();
/*  782 */     if (hkc1 == null) {
/*  783 */       throw new AppException("璇ヤ汉鍛樼殑浣庝繚淇℃伅涓嶅瓨鍦紒");
/*      */     }
/*  785 */     BeanUtil.propertyCopy(hkc1, dto);
/*  786 */     List<Hkc2> list_hkc2 = sess.createQuery("from Hkc2 where hkc001=" + hkc1.getHkc001()).list();
/*  787 */     List<HK02DTO> list = new ArrayList<HK02DTO>();
/*  788 */     if (list_hkc2 != null && list_hkc2.size() > 0) {
/*  789 */       for (Hkc2 hkc2 : list_hkc2) {
/*  790 */         HK02DTO hk02dto = new HK02DTO();
/*  791 */         Ac01 ac01 = (Ac01)sess.createQuery("from Ac01 where aac001=" + hkc2.getId().getAac001()).uniqueResult();
/*  792 */         if (ac01 == null) {
/*  793 */           throw new AppException("浜哄憳鍩烘湰淇℃伅涓嶅瓨鍦紒");
/*      */         }
/*  795 */         BeanUtil.propertyCopy(hkc2, hk02dto);
/*  796 */         BeanUtil.propertyCopy(hkc2.getId(), hk02dto);
/*  797 */         hk02dto.setAac003(ac01.getAac003());
/*  798 */         hk02dto.setAae135(ac01.getAae135());
/*  799 */         hk02dto.setAac004(ac01.getAac004());
/*      */         
/*  801 */         hk02dto.setAac006((String)ac01.getAac006());
/*  802 */         hk02dto.setAge(Long.valueOf(Long.parseLong((String)hkc2.getHkc024())));
/*  803 */         list.add(hk02dto);
/*      */       } 
/*      */     }
/*  806 */     dto.setHk02Data(list);
/*      */     
/*  808 */     Hkc3 hkc3 = (Hkc3)sess.createQuery("from Hkc3 where hkc001=" + hkc1.getHkc001()).uniqueResult();
/*  809 */     if (hkc3 == null) {
/*  810 */       throw new AppException("瀹跺涵闄勫姞鏀跺叆淇℃伅涓嶅瓨鍦紒");
/*      */     }
/*  812 */     BeanUtil.propertyCopy(hkc3, dto);
/*      */     
/*  814 */     Hkc8 hkc8 = (Hkc8)sess.createQuery("from Hkc8 where hkc001=" + hkc1.getHkc001()).uniqueResult();
/*  815 */     BeanUtil.propertyCopy(hkc8, dto);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  822 */     return dto;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void save(CheckApplyFormDTO cafdto) throws AppException {
/*  832 */     HBSession sess = HBUtil.getHBSession();
/*  833 */     Long hkc001 = cafdto.getHkc001();
/*  834 */     cafdto.setHkc036(SysUtil.getCacheCurrentUser().getUser().getUsername());
/*  835 */     cafdto.setHkc001(hkc001);
/*  836 */     cafdto.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/*  837 */     cafdto.setAae012(SysUtil.getCacheCurrentUser().getUser().getOperatorname());
/*  838 */     cafdto.setAae217((new SysCal()).getSysdate());
/*  839 */     if (cafdto.getHkc142().equals("8")) {
/*      */       
/*  841 */       Hk04 hk04 = (Hk04)sess.createQuery("from Hk04 where hkc506='1' and hkc001 = " + cafdto.getHkc001()).uniqueResult();
/*  842 */       if (hk04 == null) {
/*  843 */         Hk04 hk04_1 = new Hk04();
/*  844 */         hk04_1.setHkc001(cafdto.getHkc001());
/*  845 */         hk04_1.setAac001(cafdto.getAac001());
/*  846 */         hk04_1.setHkc501(cafdto.getTsyylb());
/*  847 */         hk04_1.setHkc502(cafdto.getTsyyfy());
/*  848 */         hk04_1.setHkc503(cafdto.getGxzc());
/*  849 */         hk04_1.setHkc504(cafdto.getJxxf());
/*  850 */         hk04_1.setHkc507(cafdto.getHkc176());
/*  851 */         hk04_1.setHkc508(cafdto.getQtyl());
/*  852 */         hk04_1.setHkc509(cafdto.getQtylje());
/*  853 */         hk04_1.setHkc505(Double.valueOf(cafdto.getGxzc().doubleValue() / cafdto.getHkc176().longValue() / 12.0D));
/*  854 */         hk04_1.setHkc506("1");
/*  855 */         hk04_1.setHkc096(cafdto.getHkc096());
/*  856 */         sess.save(hk04_1);
/*      */       } 
/*      */     } 
/*  859 */     if (cafdto.getHkc142().equals("4")) {
/*      */ 
/*      */       
/*  862 */       Long aae030b = Long.valueOf(0L);
/*  863 */       if (cafdto.getAae030a() != null && !"".equals(cafdto.getAae030a())) {
/*  864 */         aae030b = cafdto.getAae030a();
/*      */       }
/*  866 */       Long aae031b = Long.valueOf(0L);
/*  867 */       if (cafdto.getAae031a() != null && !"".equals(cafdto.getAae031a())) {
/*  868 */         aae031b = cafdto.getAae031a();
/*      */       }
/*  870 */       Long ake010Sb = Long.valueOf(Long.parseLong(cafdto.getAke010S().replace("-", "")));
/*  871 */       Long ake010Eb = Long.valueOf(Long.parseLong(cafdto.getAke010E().replace("-", "")));
/*  872 */       if (aae030b.equals(ake010Sb) && aae031b.equals(ake010Eb)) {
/*  873 */         cafdto.setHkc053("1");
/*      */       } else {
/*  875 */         cafdto.setHkc053("0");
/*      */       } 
/*  877 */     } else if (cafdto.getHkc142().equals("8")) {
/*  878 */       Long aae030b = Long.valueOf(0L);
/*  879 */       if (cafdto.getAae030a() != null && !"".equals(cafdto.getAae030a())) {
/*  880 */         aae030b = cafdto.getAae030a();
/*      */       }
/*  882 */       Long aae031b = Long.valueOf(0L);
/*  883 */       if (cafdto.getAae031a() != null && !"".equals(cafdto.getAae031a())) {
/*  884 */         aae031b = cafdto.getAae031a();
/*      */       }
/*  886 */       Long ake010Sb = Long.valueOf(Long.parseLong(cafdto.getAke010SC().replace("-", "")));
/*  887 */       Long ake010Eb = Long.valueOf(Long.parseLong(cafdto.getAke010EC().replace("-", "")));
/*  888 */       if (aae030b.equals(ake010Sb) && aae031b.equals(ake010Eb)) {
/*  889 */         cafdto.setHkc053("1");
/*      */       } else {
/*  891 */         cafdto.setHkc053("0");
/*      */       } 
/*  893 */     } else if (cafdto.getHkc142().equals("5") || cafdto.getHkc142().equals("10")) {
/*  894 */       cafdto.setHkc053("1");
/*      */     } else {
/*  896 */       cafdto.setHkc053("0");
/*      */     } 
/*  898 */     if (cafdto.getHkc142().equals("4")) {
/*      */ 
/*      */       
/*  901 */       Long aae030a = Long.valueOf(0L);
/*  902 */       if (cafdto.getAae030a() != null && !"".equals(cafdto.getAae030a())) {
/*  903 */         aae030a = cafdto.getAae030a();
/*      */       }
/*  905 */       Long aae031a = Long.valueOf(0L);
/*  906 */       if (cafdto.getAae031a() != null && !"".equals(cafdto.getAae031a())) {
/*  907 */         aae031a = cafdto.getAae031a();
/*      */       }
/*  909 */       Long ake010S = Long.valueOf(Long.parseLong(cafdto.getAke010S().replace("-", "")));
/*  910 */       Long ake010E = Long.valueOf(Long.parseLong(cafdto.getAke010E().replace("-", "")));
/*  911 */       if (aae030a.equals(ake010S) && aae031a.equals(ake010E)) {
/*  912 */         cafdto.setAae100("2");
/*      */       } else {
/*  914 */         cafdto.setAae100("1");
/*      */       } 
/*  916 */     } else if (cafdto.getHkc142().equals("8")) {
/*  917 */       Long aae030a = Long.valueOf(0L);
/*  918 */       if (cafdto.getAae030a() != null && !"".equals(cafdto.getAae030a())) {
/*  919 */         aae030a = cafdto.getAae030a();
/*      */       }
/*  921 */       Long aae031a = Long.valueOf(0L);
/*  922 */       if (cafdto.getAae031a() != null && !"".equals(cafdto.getAae031a())) {
/*  923 */         aae031a = cafdto.getAae031a();
/*      */       }
/*  925 */       Long ake010S = Long.valueOf(Long.parseLong(cafdto.getAke010SC().replace("-", "")));
/*  926 */       Long ake010E = Long.valueOf(Long.parseLong(cafdto.getAke010EC().replace("-", "")));
/*  927 */       if (aae030a.equals(ake010S) && aae031a.equals(ake010E)) {
/*  928 */         cafdto.setAae100("2");
/*      */       } else {
/*  930 */         cafdto.setAae100("1");
/*      */       } 
/*  932 */     } else if (cafdto.getHkc142().equals("5") || cafdto.getHkc142().equals("10")) {
/*  933 */       cafdto.setAae100("2");
/*      */     } else {
/*  935 */       cafdto.setAae100("1");
/*      */     } 
/*  937 */     Hk20 hk20 = new Hk20();
/*  938 */     BeanUtil.propertyCopy(cafdto, hk20);
/*  939 */     sess.save(hk20);
/*      */     
/*  941 */     Hk01 hk01 = new Hk01();
/*  942 */     BeanUtil.propertyCopy(cafdto, hk01);
/*      */ 
/*      */ 
/*      */     
/*  946 */     sess.save(hk01);
/*      */ 
/*      */ 
/*      */     
/*  950 */     if (this.items != null && this.items.size() > 0) {
/*  951 */       int hkc072 = 0;
/*  952 */       for (int i = 0; i < this.items.size(); i++) {
/*  953 */         HKC2DTO hkc2dto = this.items.get(i);
/*  954 */         if (hkc2dto.getHkc072().equals("8")) {
/*  955 */           hkc072++;
/*      */         }
/*  957 */         Hk02 hk02 = new Hk02();
/*  958 */         Hk02Id hk02Id = new Hk02Id();
/*  959 */         hk02Id.setAac001(hkc2dto.getAac001());
/*  960 */         hk02Id.setHkc001(cafdto.getHkc001());
/*  961 */         BeanUtil.propertyCopy(hkc2dto, hk02);
/*  962 */         hk02.setId(hk02Id);
/*  963 */         hk02.setHkc035(HBUtil.getSysdate());
/*  964 */         hk02.setHkc036(SysUtil.getCacheCurrentUser().getUser().getUsername());
/*      */         
/*  966 */         sess.save(hk02);
/*      */         
/*  968 */         sess.flush();
/*      */       } 
/*  970 */       if (hkc072 > 1) {
/*  971 */         throw new AppException("瀹跺涵鎴愬憳涓瓨鍦ㄥ涓埛涓伙紒锛?);
/*      */       }
/*      */     } 
/*      */     
/*  975 */     if (this.items2 != null && this.items2.size() > 0) {
/*  976 */       for (int i = 0; i < this.items2.size(); i++) {
/*  977 */         HK11DTO hk11dto = this.items2.get(i);
/*  978 */         Hk11 hk11 = new Hk11();
/*  979 */         BeanUtil.propertyCopy(hk11dto, hk11);
/*  980 */         sess.save(hk11);
/*      */ 
/*      */ 
/*      */         
/*  984 */         sess.flush();
/*      */       } 
/*      */     }
/*      */     
/*  988 */     if (this.items3 != null && this.items3.size() > 0) {
/*  989 */       for (int i = 0; i < this.items3.size(); i++) {
/*  990 */         HK12DTO hk12dto = this.items3.get(i);
/*  991 */         Hk12 hk12 = new Hk12();
/*  992 */         BeanUtil.propertyCopy(hk12dto, hk12);
/*  993 */         sess.save(hk12);
/*  994 */         sess.flush();
/*      */       } 
/*      */     }
/*      */ 
/*      */     
/*  999 */     Hk03 hk03 = new Hk03();
/* 1000 */     Hk03Id id = new Hk03Id();
/* 1001 */     id.setAac001(cafdto.getAac001());
/* 1002 */     id.setHkc001(cafdto.getHkc001());
/* 1003 */     BeanUtil.propertyCopy(cafdto, hk03);
/* 1004 */     hk03.setId(id);
/* 1005 */     sess.save(hk03);
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1010 */     Hk09 hk09 = new Hk09();
/* 1011 */     BeanUtil.propertyCopy(cafdto, hk09);
/* 1012 */     sess.save(hk09);
/*      */ 
/*      */ 
/*      */     
/* 1016 */     List<Hkm2> hkm2 = sess.createQuery("from Hkm2 where aae100 = '1' and aae016 = '1' and aac001 = " + cafdto.getAac001()).list();
/* 1017 */     if (hkm2.size() >= 1 && 
/* 1018 */       this.items4 != null && this.items4.size() > 0) {
/* 1019 */       for (int i = 0; i < this.items4.size(); i++) {
/* 1020 */         Hk60 hk60 = new Hk60();
/* 1021 */         ACN6_7TDTO acn7tdto = this.items4.get(i);
/* 1022 */         hk60.setAac001(cafdto.getAac001());
/* 1023 */         hk60.setAaz001(acn7tdto.getAaz001());
/* 1024 */         hk60.setAac003(cafdto.getAac003());
/* 1025 */         hk60.setEac001(cafdto.getEac001());
/* 1026 */         hk60.setAae135(cafdto.getAae135());
/* 1027 */         hk60.setAab004(acn7tdto.getAab004());
/* 1028 */         hk60.setAae044(acn7tdto.getAae044());
/* 1029 */         hk60.setEkb065(acn7tdto.getEkb065());
/* 1030 */         hk60.setBxbl(acn7tdto.getBxbl());
/* 1031 */         hk60.setAaz308(acn7tdto.getAaz308_hk25());
/* 1032 */         hk60.setAaz216(acn7tdto.getAaz216());
/* 1033 */         hk60.setAaz283(Long.valueOf(0L));
/* 1034 */         hk60.setAaz217(acn7tdto.getAaz217());
/* 1035 */         hk60.setExpcla("0");
/* 1036 */         hk60.setAkc194(acn7tdto.getAkc194());
/* 1037 */         hk60.setHkc335(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_HKC335"))));
/* 1038 */         hk60.setHkc001(cafdto.getHkc001());
/* 1039 */         sess.save(hk60);
/* 1040 */         sess.flush();
/*      */       } 
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1047 */     List<Hkc2> hkc2 = sess.createQuery("from Hkc2 where hkc033 = '9' and (hkc305 = '1' or hkc305 is null) and aac001 = " + cafdto.getAac001()).list();
/* 1048 */     if (hkc2.size() >= 1) {
/* 1049 */       if (this.items4 != null && this.items4.size() > 0) {
/* 1050 */         for (int i = 0; i < this.items4.size(); i++) {
/* 1051 */           Hk60 hk60 = new Hk60();
/* 1052 */           ACN6_7TDTO acn7tdto = this.items4.get(i);
/* 1053 */           hk60.setAac001(cafdto.getAac001());
/* 1054 */           hk60.setAaz001(acn7tdto.getAaz001());
/* 1055 */           hk60.setAac003(cafdto.getAac003());
/* 1056 */           hk60.setEac001(cafdto.getEac001());
/* 1057 */           hk60.setAae135(cafdto.getAae135());
/* 1058 */           hk60.setAab004(acn7tdto.getAab004());
/* 1059 */           hk60.setAae044(acn7tdto.getAae044());
/* 1060 */           hk60.setEkb065(acn7tdto.getEkb065());
/* 1061 */           hk60.setBxbl(acn7tdto.getBxbl());
/* 1062 */           hk60.setAaz308(acn7tdto.getAaz308_hk25());
/* 1063 */           hk60.setAaz216(acn7tdto.getAaz216());
/* 1064 */           hk60.setAaz283(Long.valueOf(0L));
/* 1065 */           hk60.setAaz217(acn7tdto.getAaz217());
/* 1066 */           hk60.setExpcla("0");
/* 1067 */           hk60.setAkc194(acn7tdto.getAkc194());
/* 1068 */           hk60.setHkc335(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_HKC335"))));
/* 1069 */           hk60.setHkc001(cafdto.getHkc001());
/* 1070 */           sess.save(hk60);
/* 1071 */           sess.flush();
/*      */         }
/*      */       
/*      */       }
/* 1075 */     } else if (this.items4 != null && this.items4.size() > 0) {
/* 1076 */       for (int i = 0; i < this.items4.size(); i++) {
/* 1077 */         ACN6_7TDTO acn7tdto = this.items4.get(i);
/* 1078 */         Acn7t acn7t = new Acn7t();
/* 1079 */         BeanUtil.propertyCopy(acn7tdto, acn7t);
/* 1080 */         sess.save(acn7t);
/* 1081 */         sess.flush();
/*      */       } 
/* 1083 */       if (cafdto.getHkc142().equals("4")) {
/* 1084 */         Acn6t acn6t = new Acn6t();
/* 1085 */         acn6t.setAaz308(cafdto.getAaz308_hk25());
/* 1086 */         acn6t.setAac001(cafdto.getAac001());
/*      */         
/* 1088 */         acn6t.setHkc001(cafdto.getHkc001());
/* 1089 */         acn6t.setAae030(DateUtil.strDateToNum(cafdto.getAke010S()));
/* 1090 */         acn6t.setAae031(DateUtil.strDateToNum(cafdto.getAke010E()));
/* 1091 */         acn6t.setHkc050("0");
/* 1092 */         sess.save(acn6t);
/* 1093 */         sess.flush();
/*      */       }
/* 1095 */       else if (cafdto.getHkc142().equals("8")) {
/* 1096 */         Acn6t acn6t = new Acn6t();
/* 1097 */         acn6t.setAaz308(cafdto.getAaz308_hk25());
/* 1098 */         acn6t.setAac001(cafdto.getAac001());
/*      */         
/* 1100 */         acn6t.setHkc001(cafdto.getHkc001());
/* 1101 */         acn6t.setAae030(DateUtil.strDateToNum(cafdto.getAke010SC()));
/* 1102 */         acn6t.setAae031(DateUtil.strDateToNum(cafdto.getAke010EC()));
/* 1103 */         acn6t.setHkc050("0");
/* 1104 */         sess.save(acn6t);
/* 1105 */         sess.flush();
/*      */       } 
/*      */     } 
/*      */ 
/*      */ 
/*      */     
/* 1111 */     CivilUtil cu = new CivilUtil();
/*      */ 
/*      */     
/* 1114 */     HK25DTO dto = new HK25DTO();
/* 1115 */     dto.setAac001(cafdto.getAac001());
/* 1116 */     dto.setHkc001(hkc001);
/* 1117 */     dto.setHkc310("3");
/* 1118 */     dto.setHkc311(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_HKC311"))));
/* 1119 */     dto.setHkc037(cafdto.getHkc037());
/* 1120 */     dto.setHkc312("1");
/* 1121 */     if (cafdto.getHkc142().equals("4")) {
/* 1122 */       Long aae030a = Long.valueOf(0L);
/* 1123 */       if (cafdto.getAae030a() != null && !"".equals(cafdto.getAae030a())) {
/* 1124 */         aae030a = cafdto.getAae030a();
/*      */       }
/* 1126 */       Long aae031a = Long.valueOf(0L);
/* 1127 */       if (cafdto.getAae031a() != null && !"".equals(cafdto.getAae031a())) {
/* 1128 */         aae031a = cafdto.getAae031a();
/*      */       }
/* 1130 */       Long ake010S = Long.valueOf(Long.parseLong(cafdto.getAke010S().replace("-", "")));
/* 1131 */       Long ake010E = Long.valueOf(Long.parseLong(cafdto.getAke010E().replace("-", "")));
/* 1132 */       if (aae030a.equals(ake010S) && aae031a.equals(ake010E)) {
/* 1133 */         dto.setHkc313("1");
/*      */       } else {
/* 1135 */         dto.setHkc313("0");
/*      */       } 
/* 1137 */     } else if (cafdto.getHkc142().equals("8")) {
/* 1138 */       Long aae030a = Long.valueOf(0L);
/* 1139 */       if (cafdto.getAae030a() != null && !"".equals(cafdto.getAae030a())) {
/* 1140 */         aae030a = cafdto.getAae030a();
/*      */       }
/* 1142 */       Long aae031a = Long.valueOf(0L);
/* 1143 */       if (cafdto.getAae031a() != null && !"".equals(cafdto.getAae031a())) {
/* 1144 */         aae031a = cafdto.getAae031a();
/*      */       }
/* 1146 */       Long ake010S = Long.valueOf(Long.parseLong(cafdto.getAke010SC().replace("-", "")));
/* 1147 */       Long ake010E = Long.valueOf(Long.parseLong(cafdto.getAke010EC().replace("-", "")));
/* 1148 */       if (aae030a.equals(ake010S) && aae031a.equals(ake010E)) {
/* 1149 */         dto.setHkc313("1");
/*      */       } else {
/* 1151 */         dto.setHkc313("0");
/*      */       } 
/* 1153 */     } else if (cafdto.getHkc142().equals("5") || cafdto.getHkc142().equals("10")) {
/* 1154 */       dto.setHkc313("1");
/*      */     } else {
/* 1156 */       dto.setHkc313("0");
/*      */     } 
/* 1158 */     dto.setHkc314("1");
/* 1159 */     if (cafdto.getHkc142().equals("4") || cafdto.getHkc142().equals("8")) {
/* 1160 */       dto.setAaz308(cafdto.getAaz308_hk25());
/*      */     }
/* 1162 */     dto.setHkc315("鏌ョ湅:queryinfo|淇敼:modifyinfo|鎻愪氦:auditinfo|娴佺▼:loginfo");
/* 1163 */     dto.setHkc316("1");
/* 1164 */     cu.saveHK25(dto);
/*      */ 
/*      */     
/* 1167 */     HKC4DTO hkc4DTO = new HKC4DTO();
/* 1168 */     BeanUtil.propertyCopy(cafdto, hkc4DTO);
/* 1169 */     hkc4DTO.setHkc051(cafdto.getAaa121());
/* 1170 */     hkc4DTO.setHkc184("0");
/* 1171 */     cu.changeHkc4(hkc4DTO);
/*      */   }
/*      */   
/*      */   public List<HK11DTO> getItems2() {
/* 1175 */     return this.items2;
/*      */   }
/*      */   
/*      */   public void setItems2(List<HK11DTO> items2) {
/* 1179 */     this.items2 = items2;
/*      */   }
/*      */   
/*      */   public List<HK12DTO> getItems3() {
/* 1183 */     return this.items3;
/*      */   }
/*      */   
/*      */   public void setItems3(List<HK12DTO> items3) {
/* 1187 */     this.items3 = items3;
/*      */   }
/*      */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\civilcheckmgmt\checkapply\CheckApplyBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
