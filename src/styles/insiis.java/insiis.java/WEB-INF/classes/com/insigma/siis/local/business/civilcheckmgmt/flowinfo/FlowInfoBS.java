/*     */ package WEB.com.insigma.siis.local.business.civilcheckmgmt.flowinfo;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.civilcheckmgmt.flowinfo.CreateTxt;
/*     */ import com.insigma.siis.local.business.civilcheckmgmt.flowinfo.Excel;
/*     */ import com.insigma.siis.local.business.civilcheckmgmt.flowinfo.ExcelDTO;
/*     */ import com.insigma.siis.local.business.civilcheckmgmt.flowinfo.Yhtoxml;
/*     */ import com.insigma.siis.local.business.civilmgmt.bs.CivilUtil;
/*     */ import com.insigma.siis.local.business.civilmgmt.bs.HK25DTO;
/*     */ import com.insigma.siis.local.business.civilmgmt.bs.InterfaceQueryDTO;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Ea51;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Ea52;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hk01;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hk02;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hk03;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hk04;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hk09;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hk11;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hk12;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hk20;
/*     */ import com.insigma.siis.local.business.civilmgmt.inforeg.HKC2DTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogDTO;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.business.shujujiaohuan.CompressBook1;
/*     */ import com.insigma.siis.local.business.shujujiaohuan.Ftp;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.entity.Hd_Jtxx;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.entity.Hd_Person;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.entity.Hd_Ztqk;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.entity.Mz_File;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.entity.Ywyxdz;
/*     */ import com.insigma.siis.local.common.BatchOplog;
/*     */ import com.insigma.siis.local.module.civilcheckmgmt.checkapply.HK11DTO;
/*     */ import com.insigma.siis.local.module.civilcheckmgmt.checkapply.HK12DTO;
/*     */ import com.insigma.siis.local.module.civilcheckmgmt.flowinfo.FlowInfoFormDTO;
/*     */ import com.insigma.siis.local.module.civilcheckmgmt.querydemocraticreview.QueryDemocraticReviewVS;
/*     */ import com.insigma.siis.local.module.civilmgmt.inforegmodify.AlterInfoDTO;
/*     */ import com.insigma.siis.local.module.civilmgmt.towncheck.TownCheckDTO;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.io.File;
/*     */ import java.text.SimpleDateFormat;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Date;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Vector;
/*     */ import org.hibernate.Query;
/*     */ import org.hibernate.SQLQuery;
/*     */ 
/*     */ public class FlowInfoBS extends BSSupport {
/*     */   private List<FlowInfoFormDTO> items;
/*     */   
/*     */   public List<TownCheckDTO> takeInfo(Long aac001) throws AppException {
/*  61 */     List<TownCheckDTO> list = new ArrayList<TownCheckDTO>();
/*  62 */     String description = SysUtil.getCacheCurrentUser().getUser().getDescription().replaceAll("\\s*", "");
/*  63 */     String userid = SysUtil.getCacheCurrentUser().getUser().getUserid();
/*     */     
/*  65 */     HBSession sess = HBUtil.getHBSession();
/*  66 */     String str = "";
/*  67 */     if (aac001 != null && aac001.intValue() != -1) {
/*  68 */       str = " and a.aac001='" + aac001 + "'";
/*     */     }
/*  70 */     CommonQueryBS query_person = new CommonQueryBS();
/*  71 */     query_person.setConnection(sess.connection());
/*     */     
/*  73 */     if (description != null && (description == "姘戞斂" || description.equals("姘戞斂")))
/*     */     {
/*     */       
/*  76 */       str = String.valueOf(str) + " and c.aab301 in  (select t.aaa102 from (select * from aa10 where aaa100 In ('AAB301') " + 
/*  77 */         " and aae100 = '1' ) t start with  t.aaa102 In " + 
/*  78 */         " (Select areaid From Sysuserarearef Where " + 
/*  79 */         " userid ='" + userid + "') " + 
/*  80 */         " connect by prior t.aaa102 = t.aaa105) ";
/*     */     }
/*     */ 
/*     */     
/*  84 */     String sql = "select a.aac001,a.hkc001,b.aac003,b.aae135,c.hkc142,a.opseno,a.functionid,a.title,a.aae011,to_char(a.aae217,'yyyy-mm-dd') aae217,a.aae012,d.ekc001 from hk25 a,ac01 b,hk01 c,ea51 d where a.aac001=b.aac001 and a.hkc001=c.hkc001 and c.hkc001 = d.hkc001(+) and hkc313='0' and a.hkc312='1' and functionid='2e0968b5f07a3dd12571bb3238b414fb'" + 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*  90 */       str;
/*  91 */     query_person.setQuerySQL(sql);
/*     */     
/*  93 */     Vector<?> vector_person = query_person.query();
/*  94 */     Iterator<?> iterator_person = vector_person.iterator();
/*  95 */     while (iterator_person.hasNext()) {
/*  96 */       HashMap tmp = (HashMap)iterator_person.next();
/*  97 */       TownCheckDTO dto = new TownCheckDTO();
/*  98 */       CopyIgnoreProperty.copyHashMap(tmp, dto);
/*  99 */       list.add(dto);
/*     */     } 
/* 101 */     return list;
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
/*     */   public AlterInfoDTO checkPerson(InterfaceQueryDTO dtoinfo) throws AppException {
/* 113 */     AlterInfoDTO dto = new AlterInfoDTO();
/* 114 */     HBSession sess = HBUtil.getHBSession();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 123 */     Ac01 ac01_c = (Ac01)sess.createQuery("from Ac01 where aac001=" + dtoinfo.getAac001()).uniqueResult();
/* 124 */     if (ac01_c == null) {
/* 125 */       throw new AppException("浜哄憳鍩烘湰淇℃伅涓嶅瓨鍦紒");
/*     */     }
/* 127 */     dto.setAac003(ac01_c.getAac003());
/* 128 */     dto.setAae135(ac01_c.getAae135());
/* 129 */     dto.setAac004(ac01_c.getAac004());
/*     */     
/* 131 */     if (dtoinfo.getHkc142().equals("8")) {
/* 132 */       Hk04 hk04 = (Hk04)sess.createQuery("from Hk04 where hkc506 = '1' and hkc001=" + dtoinfo.getHkc001()).uniqueResult();
/* 133 */       if (hk04 == null) {
/* 134 */         throw new AppException("浜哄憳鍩烘湰淇℃伅涓嶅瓨鍦紒");
/*     */       }
/* 136 */       dto.setExpsum(hk04.getHkc503());
/*     */     } 
/*     */     
/* 139 */     List<Hk20> hk20_list = sess.createQuery("from Hk20 where hkc001=" + dtoinfo.getHkc001() + " and hkc142=" + dtoinfo.getHkc142()).list();
/* 140 */     if (hk20_list == null || hk20_list.size() <= 0) {
/* 141 */       dto.setMessage("璇ヤ汉鍛樹笉瀛樺湪鏈鏍哥殑浣庢敹鍏ユ牳瀵圭敵璇蜂俊鎭紒");
/* 142 */     } else if (hk20_list.size() > 1) {
/* 143 */       dto.setMessage("璇ヤ汉鍛樺瓨鍦ㄥ鏉℃湭瀹℃牳鐨勪綆鏀跺叆鏍稿鐢宠淇℃伅锛?);
/*     */     } else {
/* 145 */       BeanUtil.propertyCopy(hk20_list.get(0), dto);
/*     */     } 
/*     */ 
/*     */     
/* 149 */     Hk01 hk01 = (Hk01)sess.createQuery("from Hk01 where hkc001=" + dtoinfo.getHkc001() + " and aae100='1'").uniqueResult();
/* 150 */     if (hk01 == null) {
/* 151 */       throw new AppException("璇ヤ汉鍛樼殑鐢宠淇℃伅涓嶅瓨鍦紒");
/*     */     }
/* 153 */     BeanUtil.propertyCopy(hk01, dto);
/* 154 */     List<Hk02> list_hkc2 = sess.createQuery("from Hk02 where hkc001=" + hk01.getHkc001()).list();
/* 155 */     List<HKC2DTO> list = new ArrayList<HKC2DTO>();
/* 156 */     if (list_hkc2 != null && list_hkc2.size() > 0) {
/* 157 */       for (Hk02 hkc2 : list_hkc2) {
/* 158 */         HKC2DTO hkc2dto = new HKC2DTO();
/* 159 */         Ac01 ac01 = (Ac01)sess.createQuery("from Ac01 where aac001=" + hkc2.getId().getAac001()).uniqueResult();
/* 160 */         if (ac01 == null) {
/* 161 */           throw new AppException("浜哄憳鍩烘湰淇℃伅涓嶅瓨鍦紒");
/*     */         }
/* 163 */         BeanUtil.propertyCopy(hkc2, hkc2dto);
/* 164 */         BeanUtil.propertyCopy(hkc2.getId(), hkc2dto);
/* 165 */         hkc2dto.setAac003(ac01.getAac003());
/* 166 */         hkc2dto.setAae135(ac01.getAae135());
/* 167 */         hkc2dto.setAac004(ac01.getAac004());
/*     */         
/* 169 */         hkc2dto.setAac006((String)ac01.getAac006());
/* 170 */         hkc2dto.setAge(Long.valueOf(Long.parseLong((String)hkc2.getHkc024())));
/* 171 */         list.add(hkc2dto);
/*     */       } 
/*     */     }
/* 174 */     dto.setHkc2Data(list);
/*     */     
/* 176 */     List<Hk11> list_hk11 = sess.createQuery("from Hk11 where hkc001=" + hk01.getHkc001()).list();
/* 177 */     List<HK11DTO> list_hk11dto = new ArrayList<HK11DTO>();
/* 178 */     if (list_hk11 != null && list_hk11.size() > 0) {
/* 179 */       for (Hk11 hk11 : list_hk11) {
/* 180 */         HK11DTO hk11dto = new HK11DTO();
/* 181 */         BeanUtil.propertyCopy(hk11, hk11dto);
/* 182 */         list_hk11dto.add(hk11dto);
/*     */       } 
/*     */     }
/* 185 */     dto.setHk11Data(list_hk11dto);
/*     */     
/* 187 */     List<Hk12> list_hk12 = sess.createQuery("from Hk12 where hkc001=" + hk01.getHkc001()).list();
/* 188 */     List<HK12DTO> list_hk12dto = new ArrayList<HK12DTO>();
/* 189 */     if (list_hk12 != null && list_hk12.size() > 0) {
/* 190 */       for (Hk12 hk12 : list_hk12) {
/* 191 */         HK12DTO hk12dto = new HK12DTO();
/* 192 */         BeanUtil.propertyCopy(hk12, hk12dto);
/* 193 */         list_hk12dto.add(hk12dto);
/*     */       } 
/*     */     }
/* 196 */     dto.setHk12Data(list_hk12dto);
/*     */     
/* 198 */     Hk03 hk03 = (Hk03)sess.createQuery("from Hk03 where hkc001=" + hk01.getHkc001()).uniqueResult();
/* 199 */     if (hk03 == null) {
/* 200 */       throw new AppException("瀹跺涵闄勫姞鏀跺叆淇℃伅涓嶅瓨鍦紒");
/*     */     }
/* 202 */     BeanUtil.propertyCopy(hk03, dto);
/*     */     
/* 204 */     Hk09 hk09 = (Hk09)sess.createQuery("from Hk09 where hkc001=" + hk01.getHkc001()).uniqueResult();
/* 205 */     BeanUtil.propertyCopy(hk09, dto);
/* 206 */     return dto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void reback(FlowInfoFormDTO dto) throws AppException {
/* 215 */     String error_aae135 = null;
/* 216 */     String error_aac003 = null;
/* 217 */     CivilUtil cu = new CivilUtil();
/* 218 */     BusinessLogDTO logDto = new BusinessLogDTO();
/* 219 */     HBSession sess = HBUtil.getHBSession();
/* 220 */     BatchOplog blog = new BatchOplog();
/*     */     try {
/* 222 */       blog.begin();
/* 223 */       Ac01 ac01 = (Ac01)sess.get(Ac01.class, dto.getAac001());
/* 224 */       error_aae135 = ac01.getAae135();
/* 225 */       error_aac003 = ac01.getAac003();
/* 226 */       Long aaz002 = null;
/*     */       try {
/* 228 */         aaz002 = BusinessLogBS.initializeBusLog("H10007", "1");
/* 229 */       } catch (Exception e) {
/* 230 */         throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!", e);
/*     */       } 
/* 232 */       logDto.setAaa121("H10007");
/*     */       
/* 234 */       HK25DTO dto1 = new HK25DTO();
/* 235 */       dto1.setHkc001(dto.getHkc001());
/* 236 */       dto1.setAac001(dto.getAac001());
/* 237 */       dto1.setHkc310("3");
/* 238 */       dto1.setHkc037(dto.getHkc037());
/* 239 */       dto1.setHkc312("1");
/* 240 */       dto1.setHkc313("0");
/* 241 */       dto1.setHkc314("1");
/* 242 */       dto1.setHkc315("鏌ョ湅:queryinfo|娴佺▼:loginfo");
/* 243 */       dto1.setHkc316("3");
/* 244 */       dto1.setHkc184("2");
/* 245 */       dto1.setHkc052(dto.getHkc052());
/* 246 */       dto1.setHkc142(dto.getHkc142());
/*     */       
/* 248 */       cu.saveHK25(dto1);
/* 249 */       blog.writeSbdsUserLog(null, dto.getAac001());
/* 250 */       blog.end();
/* 251 */     } catch (Exception e) {
/* 252 */       throw new AppException("韬唤璇侊細" + error_aae135 + ",濮撳悕锛? + 
/* 253 */           error_aac003 + ",閿欒淇℃伅锛? + e.toString());
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void save(FlowInfoFormDTO dto) throws Exception {
/* 263 */     BusinessLogDTO logDto = new BusinessLogDTO();
/* 264 */     HBSession sess = HBUtil.getHBSession();
/* 265 */     BatchOplog blog = new BatchOplog();
/*     */     
/* 267 */     CivilUtil cu = new CivilUtil();
/* 268 */     String error_aae135 = null;
/* 269 */     String error_aac003 = null;
/* 270 */     List<ExcelDTO> list = new ArrayList<ExcelDTO>();
/* 271 */     String path = "";
/* 272 */     String txtpath = "";
/* 273 */     String excelpath = "";
/* 274 */     String s = "";
/* 275 */     String aab301 = null;
/* 276 */     String pch = "";
/* 277 */     String xhdpc = "";
/*     */ 
/*     */     
/* 280 */     SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
/* 281 */     SimpleDateFormat df1 = new SimpleDateFormat("yyyyMM");
/* 282 */     SimpleDateFormat df2 = new SimpleDateFormat("yyyyMMddHHmmss");
/* 283 */     Date date = new Date(); sess.flush();
/*     */     
/* 285 */     String sys1 = df1.format(date);
/* 286 */     String sys2 = df.format(date);
/* 287 */     String sys3 = df2.format(date);
/* 288 */     String sys4 = sys1.substring(2);
/* 289 */     String sys5 = HBUtil.getSequence("SEQ_MZ_HD");
/* 290 */     int hs = 0;
/*     */     
/* 292 */     if (this.items != null) {
/* 293 */       for (FlowInfoFormDTO ffdto : this.items) {
/*     */         try {
/* 295 */           blog.begin();
/* 296 */           Ac01 ac01 = (Ac01)sess.get(Ac01.class, dto.getAac001());
/* 297 */           error_aae135 = ac01.getAae135();
/* 298 */           error_aac003 = ac01.getAac003();
/* 299 */           Long aaz002 = null;
/*     */ 
/*     */           
/* 302 */           Ea51 ea51 = (Ea51)sess.createQuery("from Ea51 a where hkc001=" + ffdto.getHkc001()).uniqueResult();
/* 303 */           if (ea51 != null) {
/* 304 */             Hk01 hk01 = (Hk01)sess.createQuery("from Hk01 a where a.aae100 = '1' and hkc001=" + ffdto.getHkc001()).uniqueResult();
/* 305 */             if (hk01 != null) {
/* 306 */               if (hk01.getAab301().equals("330402")) {
/* 307 */                 pch = "ZJ_JX_NHHD" + sys4 + sys5;
/* 308 */                 xhdpc = pch;
/* 309 */               } else if (hk01.getAab301().equals("330411")) {
/* 310 */                 pch = "ZJ_JX_XZHD" + sys4 + sys5;
/* 311 */                 xhdpc = pch;
/*     */               } else {
/* 313 */                 pch = "ZJ_JX_JKHD" + sys4 + sys5;
/* 314 */                 xhdpc = pch;
/*     */               } 
/* 316 */               Hd_Ztqk Hd_Ztqk = (Hd_Ztqk)sess.createQuery("from Hd_Ztqk a where jid=" + ffdto.getHkc001()).uniqueResult();
/* 317 */               if (Hd_Ztqk == null) {
/* 318 */                 String sql = "select a.hkc001 jid, a.aab301 || a.hkc001 id, a.hkc014 ahd010308, a.aab301 sys_xzqh, c.ekc001 d204a000002, d.aac003 d204a000003, '01' d204a000004, d.aae135 d204a000005, decode(a.hkc013,1,a.hkc182*48*a.hkc176,2,a.hkc183*48*a.hkc176,hkc182*48*a.hkc176) ckhdbz, a.hkc001 old_hcid, a.aab301||a.hkc001 old_jtid, a.aab301||a.hkc001 old_jzid, '' shtsr, to_char(sysdate, 'yyyy-mm-dd') shtsrq, sysdate shtspc,a.hkc014 jtrks,sbp_Public.f_get_codeview('AAB301',a.aab301) ahd010303, sbp_Public.f_get_codeview('EAB009',a.eab009) ahd010304, sbp_Public.f_get_codeview('EAB030',a.eab030) ahd010305, decode(b.hkc073,1,'01',2,'02','09') hkxz, a.aae006 sjjzd from hk01 a, hk02 b, ea51 c, ac01 d where a.hkc001 = b.hkc001 and a.aac001 = c.aac001 and a.aac001 = d.aac001 and a.aae100 = '1' and a.hkc001 = " + 
/*     */ 
/*     */ 
/*     */                   
/* 322 */                   ffdto.getHkc001();
/* 323 */                 SQLQuery sQLQuery = sess.createSQLQuery(sql);
/* 324 */                 Iterator<Object[]> ite1 = sQLQuery.list().iterator();
/* 325 */                 if (ite1.hasNext()) {
/* 326 */                   Object[] obj = ite1.next();
/* 327 */                   if (obj[0] != null && !obj[0].equals("")) {
/* 328 */                     Hd_Ztqk ztqk = new Hd_Ztqk();
/* 329 */                     ztqk.setJid(obj[0].toString());
/* 330 */                     ztqk.setId(obj[1].toString());
/* 331 */                     ztqk.setFk_Id(obj[1].toString());
/* 332 */                     ztqk.setSys_Xzqh(obj[3].toString());
/* 333 */                     aab301 = obj[3].toString();
/* 334 */                     ztqk.setD204a000002(obj[4].toString());
/* 335 */                     ztqk.setD204a000003(obj[5].toString());
/* 336 */                     ztqk.setD204a000004("01");
/* 337 */                     ztqk.setD204a000005(obj[7].toString());
/* 338 */                     ztqk.setCkhdbz(obj[8].toString());
/* 339 */                     ztqk.setOld_Hcid(obj[9].toString());
/* 340 */                     ztqk.setOld_Jtid(obj[10].toString());
/* 341 */                     ztqk.setOld_Jzid(obj[11].toString());
/* 342 */                     ztqk.setShtsr(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 343 */                     ztqk.setShtsrq(obj[13].toString());
/* 344 */                     ztqk.setShtspc(pch);
/* 345 */                     sess.save(ztqk);
/*     */ 
/*     */                     
/* 348 */                     Hd_Jtxx jtxx = new Hd_Jtxx();
/* 349 */                     jtxx.setJid(obj[0].toString());
/* 350 */                     jtxx.setId(obj[1].toString());
/* 351 */                     jtxx.setold_Jtid(obj[1].toString());
/* 352 */                     jtxx.setAhd010306(obj[5].toString());
/* 353 */                     jtxx.setAhd010307(obj[7].toString());
/* 354 */                     jtxx.setAhd010308(obj[15].toString());
/* 355 */                     jtxx.setsys_Xzqh(obj[3].toString());
/* 356 */                     jtxx.setHkxz(obj[19].toString());
/* 357 */                     jtxx.setHkszd(obj[18].toString());
/* 358 */                     jtxx.setSjjzd(obj[20].toString());
/* 359 */                     sess.save(jtxx);
/*     */                   } 
/*     */                 } 
/*     */                 
/* 363 */                 CommonQueryBS commonQueryBS1 = new CommonQueryBS();
/* 364 */                 commonQueryBS1.setConnection(sess.connection());
/* 365 */                 String str1 = "select c.aac001 pid,a.aab301||c.aac001 id, c.aac001 old_Psid,a.aab301||a.hkc001 old_Jtid,a.aab301||a.hkc001 old_Jzid, c.aac003 d204a010001, c.aac004 d204a010002, '01' d204a010004,c.aae135 d204a010005, decode(b.hkc072,8,'01',1,'10',2,'20',9,'30',4,'40',5,'50',6,'60',7,'70','99') d204a010023 from hk01 a,hk02 b,ac01 c where a.hkc001 = b.hkc001 and a.aae100 = '1' and b.aac001 = c.aac001 and a.hkc001 = " + 
/*     */ 
/*     */                   
/* 368 */                   ffdto.getHkc001();
/* 369 */                 commonQueryBS1.setQuerySQL(str1);
/* 370 */                 Vector<?> vector1 = commonQueryBS1.query();
/* 371 */                 Iterator<?> iterator1 = vector1.iterator();
/* 372 */                 while (iterator1.hasNext()) {
/* 373 */                   HashMap tmp = (HashMap)iterator1.next();
/*     */                   
/* 375 */                   Hd_Person person = new Hd_Person();
/* 376 */                   CopyIgnoreProperty.copyHashMap(tmp, person);
/* 377 */                   person.setPclb(pch);
/* 378 */                   sess.save(person);
/*     */                 } 
/*     */                 
/* 381 */                 CommonQueryBS query_person1 = new CommonQueryBS();
/* 382 */                 query_person1.setConnection(sess.connection());
/* 383 */                 String sql2 = "select a.aab301||mz_fid.nextval fid, mz_fid.currval old_fid, a.aab301||a.hkc001 fdbid,a.aab301||a.hkc001 old_fdbid, 'dsr_xzhc' fmodel, '闄勫姞鐓х墖' fcaption, '闄勫姞鐓х墖' fname,c.ywyx fpath,c.ywyx file_fpath, to_char(sysdate,'yyyy-mm-dd') fdatetime,1 fuserid from hk01 a,ea51 b,ywyxdz c where a.hkc001 = b.hkc001 and b.ekc001 = c.ekc001 and a.hkc001 = " + 
/*     */ 
/*     */                   
/* 386 */                   ffdto.getHkc001();
/* 387 */                 query_person1.setQuerySQL(sql2);
/* 388 */                 Vector<?> vector_person1 = query_person1.query();
/* 389 */                 Iterator<?> iterator_person1 = vector_person1.iterator();
/* 390 */                 while (iterator_person1.hasNext()) {
/* 391 */                   HashMap tmp = (HashMap)iterator_person1.next();
/*     */                   
/* 393 */                   Mz_File file = new Mz_File();
/* 394 */                   CopyIgnoreProperty.copyHashMap(tmp, file);
/* 395 */                   String[] f = file.getFpath().split(",");
/* 396 */                   String fname = "";
/* 397 */                   for (int i = 0; i < f.length; i++) {
/* 398 */                     String a = "闄勫姞鐓х墖.JPG";
/* 399 */                     if (fname == "") {
/* 400 */                       fname = String.valueOf(a) + fname;
/*     */                     } else {
/* 402 */                       fname = String.valueOf(fname) + "," + a;
/*     */                     } 
/*     */                   } 
/* 405 */                   file.setFname(fname);
/* 406 */                   sess.save(file);
/*     */                 } 
/*     */ 
/*     */                 
/* 410 */                 hs++;
/*     */               } else {
/* 412 */                 aab301 = Hd_Ztqk.getSys_Xzqh();
/* 413 */                 Hd_Ztqk.setShtspc(pch);
/* 414 */                 sess.update(Hd_Ztqk);
/*     */                 
/* 416 */                 String hql = "from Hd_Person a where a.old_jtid = " + Hd_Ztqk.getFk_Id();
/* 417 */                 Query query = sess.createQuery(hql);
/*     */                 
/* 419 */                 List<Hd_Person> hd = query.list();
/* 420 */                 for (int i = 0; i < hd.size(); i++) {
/* 421 */                   Hd_Person a = hd.get(i);
/* 422 */                   sess.delete(a);
/*     */                 } 
/*     */ 
/*     */                 
/* 426 */                 CommonQueryBS commonQueryBS = new CommonQueryBS();
/* 427 */                 commonQueryBS.setConnection(sess.connection());
/* 428 */                 String str1 = "select c.aac001 pid,a.aab301||c.aac001 id, c.aac001 old_Psid,a.aab301||a.hkc001 old_Jtid,a.aab301||a.hkc001 old_Jzid, c.aac003 d204a010001, c.aac004 d204a010002, '01' d204a010004,c.aae135 d204a010005, decode(b.hkc072,8,'01',1,'10',2,'20',9,'30',4,'40',5,'50',6,'60',7,'70','99') d204a010023 from hk01 a,hk02 b,ac01 c where a.hkc001 = b.hkc001 and a.aae100 = '1' and b.aac001 = c.aac001 and a.hkc001 = " + 
/*     */ 
/*     */                   
/* 431 */                   ffdto.getHkc001();
/* 432 */                 commonQueryBS.setQuerySQL(str1);
/* 433 */                 Vector<?> vector = commonQueryBS.query();
/* 434 */                 Iterator<?> iterator = vector.iterator();
/* 435 */                 while (iterator.hasNext()) {
/* 436 */                   HashMap tmp = (HashMap)iterator.next();
/*     */                   
/* 438 */                   Hd_Person person = new Hd_Person();
/* 439 */                   CopyIgnoreProperty.copyHashMap(tmp, person);
/* 440 */                   person.setPclb(pch);
/* 441 */                   sess.save(person);
/*     */                 } 
/*     */ 
/*     */                 
/* 445 */                 Mz_File lib = (Mz_File)sess.createQuery("from Mz_File a where fdbid=" + Hd_Ztqk.getFk_Id()).uniqueResult();
/* 446 */                 if (lib == null) {
/* 447 */                   CommonQueryBS query_person10 = new CommonQueryBS();
/* 448 */                   query_person10.setConnection(sess.connection());
/* 449 */                   String sql20 = "select a.aab301||mz_fid.nextval fid, mz_fid.currval old_fid, a.aab301||a.hkc001 fdbid,a.aab301||a.hkc001 old_fdbid, 'dsr_xzhc' fmodel, '闄勫姞鐓х墖' fcaption, '闄勫姞鐓х墖' fname,c.ywyx fpath,c.ywyx file_fpath, to_char(sysdate,'yyyy-mm-dd') fdatetime,1 fuserid from hk01 a,ea51 b,ywyxdz c where a.hkc001 = b.hkc001 and b.ekc001 = c.ekc001 and a.hkc001 = " + 
/*     */ 
/*     */                     
/* 452 */                     ffdto.getHkc001();
/* 453 */                   query_person10.setQuerySQL(sql20);
/* 454 */                   Vector<?> vector_person10 = query_person10.query();
/* 455 */                   Iterator<?> iterator_person10 = vector_person10.iterator();
/* 456 */                   while (iterator_person10.hasNext()) {
/* 457 */                     HashMap tmp = (HashMap)iterator_person10.next();
/*     */                     
/* 459 */                     Mz_File file = new Mz_File();
/* 460 */                     CopyIgnoreProperty.copyHashMap(tmp, file);
/* 461 */                     String[] f = file.getFpath().split(",");
/* 462 */                     String fname = "";
/* 463 */                     for (int j = 0; j < f.length; j++) {
/* 464 */                       String a = "闄勫姞鐓х墖.JPG";
/* 465 */                       if (fname == "") {
/* 466 */                         fname = String.valueOf(a) + fname;
/*     */                       } else {
/* 468 */                         fname = String.valueOf(fname) + "," + a;
/*     */                       } 
/*     */                     } 
/* 471 */                     file.setFname(fname);
/* 472 */                     sess.save(file);
/*     */                   } 
/*     */                 } 
/*     */               } 
/*     */ 
/*     */ 
/*     */               
/* 479 */               Hd_Ztqk lie = (Hd_Ztqk)sess.createQuery("from Hd_Ztqk a where jid=" + ffdto.getHkc001()).uniqueResult();
/* 480 */               Hd_Jtxx lia = (Hd_Jtxx)sess.createQuery("from Hd_Jtxx a where jid=" + ffdto.getHkc001()).uniqueResult();
/*     */               
/* 482 */               CommonQueryBS query_person = new CommonQueryBS();
/* 483 */               query_person.setConnection(sess.connection());
/* 484 */               Ywyxdz lic = new Ywyxdz();
/* 485 */               String sql1 = "select a.ekc001,a.ywyx,a.ywyxdz from ywyxdz a where a.ekc001 = (select b.ekc001 from ea51 b ,hk01 c where c.aae100 = '1' and b.aac001 = c.aac001 and b.hkc001 = c.hkc001 and c.hkc001 = " + ffdto.getHkc001() + ")";
/* 486 */               query_person.setQuerySQL(sql1);
/* 487 */               Vector<?> vector_person = query_person.query();
/* 488 */               Iterator<?> iterator_person = vector_person.iterator();
/* 489 */               while (iterator_person.hasNext()) {
/* 490 */                 HashMap tmp = (HashMap)iterator_person.next();
/* 491 */                 CopyIgnoreProperty.copyHashMap(tmp, lic);
/*     */               } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */               
/* 517 */               CommonQueryBS query_person2 = new CommonQueryBS();
/* 518 */               query_person2.setConnection(sess.connection());
/* 519 */               String sql3 = " select a.hkc001,a.hkc182,a.hkc183,(select c.aac003 from ac01 c where a.aac001 = c.aac001) aac003_1,sbp_public.f_Get_Codeview('AAE144', b.hkc072) hkc072,d.aac003,d.aae135,sbp_public.f_Get_Codeview('HKC073', b.hkc073) hkc073 from hk01 a,hk02 b,ac01 d where a.hkc001 = b.hkc001 and a.aae100 = '1' and b.aac001 = d.aac001 and a.hkc001 = " + 
/*     */ 
/*     */ 
/*     */                 
/* 523 */                 ffdto.getHkc001();
/* 524 */               query_person2.setQuerySQL(sql3);
/* 525 */               Vector<?> vector_person2 = query_person2.query();
/* 526 */               Iterator<?> iterator_person2 = vector_person2.iterator();
/* 527 */               while (iterator_person2.hasNext()) {
/* 528 */                 HashMap tmp = (HashMap)iterator_person2.next();
/*     */                 
/* 530 */                 ExcelDTO excelDTO = new ExcelDTO();
/* 531 */                 CopyIgnoreProperty.copyHashMap(tmp, excelDTO);
/* 532 */                 list.add(excelDTO);
/*     */               } 
/*     */ 
/*     */ 
/*     */ 
/*     */               
/* 538 */               if (lie != null && lia != null && lic != null) {
/* 539 */                 String[] arr = lic.getYwyx().split(",");
/* 540 */                 Mz_File lib = (Mz_File)sess.createQuery("from Mz_File a where fdbid=" + lie.getFk_Id()).uniqueResult();
/* 541 */                 String hql = "from Hd_Person a where a.old_jtid = " + lie.getFk_Id();
/* 542 */                 Query query = sess.createQuery(hql);
/*     */                 
/* 544 */                 List<Hd_Person> lit = query.list();
/* 545 */                 if (lib != null && lit != null) {
/*     */ 
/*     */ 
/*     */ 
/*     */                   
/* 550 */                   Yhtoxml xml = new Yhtoxml();
/* 551 */                   s = "/bea/1-hd_xc-" + aab301 + "-" + sys1 + "-1-" + sys3.substring(2);
/* 552 */                   File file = new File(s);
/* 553 */                   file.mkdirs();
/* 554 */                   path = String.valueOf(s) + "//" + lie.getFk_Id() + ".xml";
/* 555 */                   txtpath = String.valueOf(s) + "//" + xhdpc;
/* 556 */                   excelpath = String.valueOf(s) + "//" + xhdpc + ".xls";
/*     */                   
/* 558 */                   String path1 = "/bea/MZ";
/* 559 */                   File file1 = new File(path1);
/* 560 */                   file1.mkdirs();
/* 561 */                   Boolean a = xml.loadXml(lie, lia, lit, lib, arr, path);
/* 562 */                   if (!a.booleanValue()) {
/* 563 */                     throw new AppException("xml鏂囦欢鐢熸垚澶辫触!");
/*     */                   }
/* 565 */                   QueryDemocraticReviewVS vs = new QueryDemocraticReviewVS();
/* 566 */                   vs.deleteDirectory(path1);
/*     */                 } else {
/*     */                   
/* 569 */                   throw new AppException("鏁版嵁鑾峰彇澶辫触!");
/*     */                 } 
/*     */               } else {
/* 572 */                 throw new AppException("鏁版嵁鑾峰彇澶辫触!");
/*     */               } 
/*     */ 
/*     */ 
/*     */               
/* 577 */               Ea52 Ea52 = (Ea52)sess.createQuery("from Ea52 a where hkc001=" + ffdto.getHkc001()).uniqueResult();
/* 578 */               if (Ea52 == null) {
/* 579 */                 Ea52 ea52 = new Ea52();
/* 580 */                 ea52.setAab301(Long.valueOf(Long.parseLong(hk01.getAab301())));
/* 581 */                 ea52.setHkc001(hk01.getHkc001());
/* 582 */                 ea52.setHkc600(Long.valueOf(Long.parseLong(sys3.substring(2))));
/* 583 */                 ea52.setHkc602(Long.valueOf(9L));
/* 584 */                 sess.save(ea52);
/* 585 */                 sess.flush();
/*     */               } else {
/* 587 */                 Ea52.setHkc600(Long.valueOf(Long.parseLong(sys3.substring(2))));
/* 588 */                 Ea52.setHkc602(Long.valueOf(9L));
/* 589 */                 Ea52.setHkc601("");
/* 590 */                 sess.update(Ea52);
/*     */               } 
/*     */             } 
/*     */           } 
/*     */           try {
/* 595 */             aaz002 = BusinessLogBS.initializeBusLog("H10007", "1");
/* 596 */           } catch (Exception e) {
/* 597 */             throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!", e);
/*     */           } 
/* 599 */           logDto.setAaa121("H10007");
/* 600 */           HK25DTO dto1 = new HK25DTO();
/* 601 */           dto1.setHkc001(ffdto.getHkc001());
/* 602 */           dto1.setAac001(ffdto.getAac001());
/* 603 */           dto1.setHkc310("3");
/* 604 */           dto1.setHkc037(dto.getHkc037());
/* 605 */           dto1.setHkc312("1");
/* 606 */           dto1.setHkc313("0");
/* 607 */           dto1.setHkc314("1");
/* 608 */           dto1.setHkc315("鏌ョ湅:queryinfo|娴佺▼:loginfo");
/* 609 */           dto1.setHkc316("3");
/* 610 */           dto1.setHkc184("1");
/*     */           
/* 612 */           cu.saveHK25(dto1);
/*     */ 
/*     */           
/* 615 */           InterfaceQueryDTO ifdto = new InterfaceQueryDTO();
/* 616 */           BeanUtil.propertyCopy(ffdto, ifdto);
/* 617 */           ifdto.setFlag("0");
/* 618 */           cu.takeInterface(ifdto);
/*     */ 
/*     */           
/* 621 */           blog.writeSbdsUserLog(null, ffdto.getAac001());
/* 622 */           blog.end();
/* 623 */         } catch (Exception e) {
/* 624 */           throw new AppException("韬唤璇侊細" + error_aae135 + ",濮撳悕锛? + 
/* 625 */               error_aac003 + ",閿欒淇℃伅锛? + e.toString());
/*     */         } 
/*     */       } 
/* 628 */       if (txtpath != "") {
/* 629 */         Excel excel = new Excel();
/* 630 */         CreateTxt txt = new CreateTxt();
/* 631 */         Boolean b = Boolean.valueOf(txt.creatTxtFile(txtpath));
/* 632 */         if (!b.booleanValue()) {
/* 633 */           throw new AppException("txt璺緞鐢熸垚澶辫触!");
/*     */         }
/*     */ 
/*     */ 
/*     */         
/* 638 */         String txtstr = "<?xml version=\"1.0\" encoding=\"GBK\"?><request ><HD_SL_XC><SYS_XZQH>" + aab301 + "</SYS_XZQH>" + 
/* 639 */           "<XNY>" + sys1 + "</XNY><XHDFS>1</XHDFS><XHDPC>" + xhdpc + "</XHDPC><XTSR>鍢夊叴姘戞斂</XTSR>" + 
/* 640 */           "<XTSSJ>" + sys2 + "</XTSSJ><XHS_RES>" + hs + "</XHS_RES><XRS_RES>" + list.size() + "</XRS_RES><XZT>0</XZT></HD_SL_XC>" + 
/* 641 */           "<ST_HDBM><SHDPC>" + xhdpc + "</SHDPC><SBMBM>1</SBMBM><SBMFKTS>0</SBMFKTS>" + 
/* 642 */           "<SFSSJ>" + sys2 + "</SFSSJ><SBMZT>0</SBMZT></ST_HDBM></request>";
/* 643 */         Boolean e = Boolean.valueOf(txt.writeTxtFile(txtstr));
/* 644 */         if (!e.booleanValue()) {
/* 645 */           throw new AppException("txt鏂囦欢鐢熸垚澶辫触!");
/*     */         }
/* 647 */         Boolean c = excel.Excel(pch, hs, list, excelpath);
/* 648 */         if (!c.booleanValue()) {
/* 649 */           throw new AppException("excel鏂囦欢鐢熸垚澶辫触!");
/*     */         }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 658 */         CompressBook1 cb = new CompressBook1();
/* 659 */         String str2 = String.valueOf(s) + ".zip";
/* 660 */         Boolean d = cb.yasuo(s, str2);
/* 661 */         if (!d.booleanValue()) {
/* 662 */           throw new AppException("鍘嬬缉澶辫触锛?);
/*     */         }
/*     */         
/* 665 */         Ftp fu = new Ftp();
/*     */ 
/*     */ 
/*     */         
/* 669 */         fu.connectServer("172.17.13.140", 5607, aab301, "1", "/accept");
/*     */         
/* 671 */         String localfile = str2;
/* 672 */         String remotefile = str2.substring(5);
/*     */         
/*     */         try {
/* 675 */           fu.upload(localfile, remotefile);
/* 676 */           System.out.println("涓婁紶鏂囦欢鎴愬姛锛?);
/* 677 */         } catch (Exception e1) {
/* 678 */           throw new AppException("涓婁紶鏂囦欢澶辫触锛?);
/*     */         } 
/* 680 */         QueryDemocraticReviewVS vs = new QueryDemocraticReviewVS();
/*     */         
/* 682 */         vs.deleteDirectory(s);
/* 683 */         File file = new File(str2);
/* 684 */         file.delete();
/*     */       
/*     */       }
/*     */ 
/*     */     
/*     */     }
/*     */     else {
/*     */       
/* 692 */       Long aaz002 = null;
/*     */       try {
/* 694 */         aaz002 = BusinessLogBS.initializeBusLog("H10007", "1");
/* 695 */       } catch (Exception e) {
/* 696 */         throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!", e);
/*     */       } 
/* 698 */       logDto.setAaa121("H10007");
/*     */       
/* 700 */       HK25DTO dto1 = new HK25DTO();
/* 701 */       dto1.setHkc001(dto.getHkc001());
/* 702 */       dto1.setAac001(dto.getAac001());
/* 703 */       dto1.setHkc310("3");
/* 704 */       dto1.setHkc037(dto.getHkc037());
/* 705 */       dto1.setHkc312("1");
/* 706 */       dto1.setHkc313("0");
/* 707 */       dto1.setHkc314("1");
/* 708 */       dto1.setHkc315("鏌ョ湅:queryinfo|娴佺▼:loginfo");
/* 709 */       dto1.setHkc316("3");
/*     */ 
/*     */       
/* 712 */       cu.saveHK25(dto1);
/*     */ 
/*     */       
/* 715 */       InterfaceQueryDTO ifdto = new InterfaceQueryDTO();
/* 716 */       BeanUtil.propertyCopy(dto, ifdto);
/* 717 */       ifdto.setFlag("0");
/* 718 */       cu.takeInterface(ifdto);
/*     */     } 
/*     */   }
/*     */   
/*     */   public List<FlowInfoFormDTO> getItems() {
/* 723 */     return this.items;
/*     */   }
/*     */   public void setItems(List<FlowInfoFormDTO> items) {
/* 726 */     this.items = items;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\civilcheckmgmt\flowinfo\FlowInfoBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
