/*     */ package WEB.com.insigma.siis.local.business.civilcheckmgmt.districtaudit;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.oplog.OpLogManager;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.civilmgmt.bs.CivilUtil;
/*     */ import com.insigma.siis.local.business.civilmgmt.bs.HK25DTO;
/*     */ import com.insigma.siis.local.business.civilmgmt.bs.HKC4DTO;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Ea52;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hk01;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hk05;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hk06;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hk07;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hk08;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hk40;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hk41;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hk42;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hk43;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hk44;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hk45;
/*     */ import com.insigma.siis.local.business.civilmgmt.inforeg.HKC2DTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.module.civilcheckmgmt.checkapply.HK11DTO;
/*     */ import com.insigma.siis.local.module.civilcheckmgmt.checkapply.HK12DTO;
/*     */ import com.insigma.siis.local.module.civilcheckmgmt.democraticreview.DemocraticReviewFormDTO;
/*     */ import com.insigma.siis.local.module.civilmgmt.inforegmodify.AlterInfoDTO;
/*     */ import com.insigma.siis.local.module.civilmgmt.inforegmodify.Ea52DTO;
/*     */ import com.insigma.siis.local.module.civilmgmt.towncheck.TownCheckDTO;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.sql.Connection;
/*     */ import java.sql.PreparedStatement;
/*     */ import java.sql.SQLException;
/*     */ import java.util.ArrayList;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Vector;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class DistrictAuditBS
/*     */ {
/*     */   private List<HKC2DTO> items;
/*     */   private List<HK11DTO> items2;
/*     */   private List<HK12DTO> items3;
/*     */   
/*     */   public List<HKC2DTO> getItems() {
/*  73 */     return this.items;
/*     */   }
/*     */   
/*     */   public void setItems(List<HKC2DTO> items) {
/*  77 */     this.items = items;
/*     */   }
/*     */   
/*     */   public List<HK11DTO> getItems2() {
/*  81 */     return this.items2;
/*     */   }
/*     */   
/*     */   public void setItems2(List<HK11DTO> items2) {
/*  85 */     this.items2 = items2;
/*     */   }
/*     */   
/*     */   public List<HK12DTO> getItems3() {
/*  89 */     return this.items3;
/*     */   }
/*     */   
/*     */   public void setItems3(List<HK12DTO> items3) {
/*  93 */     this.items3 = items3;
/*     */   }
/*     */ 
/*     */   
/*     */   public List<TownCheckDTO> takeInfo(Long aac001) throws AppException {
/*  98 */     List<TownCheckDTO> list = new ArrayList<TownCheckDTO>();
/*     */     
/* 100 */     HBSession sess = HBUtil.getHBSession();
/* 101 */     String str = "";
/* 102 */     if (aac001 != null && aac001.intValue() != -1) {
/* 103 */       str = " and a.aac001='" + aac001 + "'";
/*     */     }
/* 105 */     CommonQueryBS query_person = new CommonQueryBS();
/* 106 */     query_person.setConnection(sess.connection());
/*     */     
/* 108 */     str = String.valueOf(str) + " and a.aae011 in (select username from sysuser where userid in(" + (new CivilUtil()).filterArea() + ")) ";
/*     */ 
/*     */     
/* 111 */     String sql = "select a.hkc001,a.aac001,d.aac003,d.aae135,e.hkc142,c.hkc037, b.hkc051,c.hkc052, c.hkc078,c.hkc079  from hk20 a,hkc4 b,(select * from hk07 where aae100='1') c,ac01 d ,hk01 e where a.hkc001=b.hkc001 and b.hkc001 = e.hkc001 and a.hkc001=c.hkc001(+)   and a.hkc053='1' and c.hkc053='1' and a.aac001=d.aac001 and b.hkc051 ='H10004' " + 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 116 */       str;
/* 117 */     query_person.setQuerySQL(sql);
/*     */     
/* 119 */     Vector<?> vector_person = query_person.query();
/* 120 */     Iterator<?> iterator_person = vector_person.iterator();
/* 121 */     while (iterator_person.hasNext()) {
/* 122 */       HashMap tmp = (HashMap)iterator_person.next();
/* 123 */       TownCheckDTO dto = new TownCheckDTO();
/* 124 */       CopyIgnoreProperty.copyHashMap(tmp, dto);
/* 125 */       list.add(dto);
/*     */     } 
/* 127 */     return list;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public AlterInfoDTO checkPerson(Long hkc001) throws AppException {
/* 138 */     AlterInfoDTO dto = new AlterInfoDTO();
/* 139 */     String message = "";
/* 140 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/* 142 */     Hk40 hk40 = (Hk40)sess.createQuery("from Hk40 where hkc001=" + hkc001 + " and aae100='1'").uniqueResult();
/* 143 */     if (hk40 == null) {
/* 144 */       message = "浜哄憳涓嶅瓨鍦ㄤ綆淇濆緟閬囧熀纭€淇℃伅锛?;
/*     */     } else {
/* 146 */       Ac01 ac01_h = (Ac01)sess.createQuery("from Ac01 where aac001=" + hk40.getAac001()).uniqueResult();
/* 147 */       if (ac01_h == null) {
/* 148 */         throw new AppException("浜哄憳鍩烘湰淇℃伅涓嶅瓨鍦紒");
/*     */       }
/* 150 */       BeanUtil.propertyCopy(hk40, dto);
/*     */ 
/*     */       
/* 153 */       dto.setAac003(ac01_h.getAac003());
/* 154 */       dto.setAae135(ac01_h.getAae135());
/* 155 */       dto.setAac004(ac01_h.getAac004());
/* 156 */       dto.setAac006((String)ac01_h.getAac006());
/*     */ 
/*     */ 
/*     */       
/* 160 */       List<Hk41> list_hk41 = sess.createQuery("from Hk41 where hkc001=" + hkc001).list();
/* 161 */       List<HKC2DTO> list = new ArrayList<HKC2DTO>();
/* 162 */       if (list_hk41 != null && list_hk41.size() > 0) {
/* 163 */         for (Hk41 hk41 : list_hk41) {
/* 164 */           HKC2DTO hk02dto = new HKC2DTO();
/* 165 */           Ac01 ac01 = (Ac01)sess.createQuery("from Ac01 where aac001=" + hk41.getId().getAac001()).uniqueResult();
/* 166 */           if (ac01 == null) {
/* 167 */             throw new AppException("浜哄憳鍩烘湰淇℃伅涓嶅瓨鍦紒");
/*     */           }
/* 169 */           BeanUtil.propertyCopy(hk41, hk02dto);
/* 170 */           BeanUtil.propertyCopy(hk41.getId(), hk02dto);
/* 171 */           hk02dto.setAac003(ac01.getAac003());
/* 172 */           hk02dto.setAae135(ac01.getAae135());
/* 173 */           hk02dto.setAac004(ac01.getAac004());
/* 174 */           hk02dto.setAac011(ac01.getAac011());
/* 175 */           hk02dto.setAac006((String)ac01.getAac006());
/* 176 */           hk02dto.setAge(Long.valueOf(Long.parseLong((String)hk41.getHkc024())));
/*     */           
/* 178 */           list.add(hk02dto);
/*     */         } 
/*     */       }
/* 181 */       dto.setHkc2Data(list);
/*     */       
/* 183 */       List<Hk44> list_hk44 = sess.createQuery("from Hk44 where hkc001=" + hk40.getHkc001()).list();
/* 184 */       List<HK11DTO> list_hk11dto = new ArrayList<HK11DTO>();
/* 185 */       if (list_hk44 != null && list_hk44.size() > 0) {
/* 186 */         for (Hk44 hk44 : list_hk44) {
/* 187 */           HK11DTO hk11dto = new HK11DTO();
/* 188 */           BeanUtil.propertyCopy(hk44, hk11dto);
/* 189 */           list_hk11dto.add(hk11dto);
/*     */         } 
/*     */       }
/* 192 */       dto.setHk11Data(list_hk11dto);
/*     */       
/* 194 */       List<Hk45> list_hk45 = sess.createQuery("from Hk45 where hkc001=" + hk40.getHkc001()).list();
/* 195 */       List<HK12DTO> list_hk12dto = new ArrayList<HK12DTO>();
/* 196 */       if (list_hk45 != null && list_hk45.size() > 0) {
/* 197 */         for (Hk45 hk45 : list_hk45) {
/* 198 */           HK12DTO hk12dto = new HK12DTO();
/* 199 */           BeanUtil.propertyCopy(hk45, hk12dto);
/* 200 */           list_hk12dto.add(hk12dto);
/*     */         } 
/*     */       }
/* 203 */       dto.setHk12Data(list_hk12dto);
/*     */ 
/*     */       
/* 206 */       Hk42 hk42 = (Hk42)sess.createQuery("from Hk42 where hkc001=" + hkc001).uniqueResult();
/* 207 */       if (hk42 != null) {
/* 208 */         BeanUtil.propertyCopy(hk42, dto);
/*     */       }
/*     */ 
/*     */       
/* 212 */       Hk43 hk43 = (Hk43)sess.createQuery("from Hk43 where hkc001=" + hkc001).uniqueResult();
/* 213 */       if (hk43 != null) {
/* 214 */         BeanUtil.propertyCopy(hk43, dto);
/*     */       }
/*     */ 
/*     */       
/* 218 */       Hk05 hk05 = (Hk05)sess.createQuery("from Hk05 where hkc001=" + hkc001).uniqueResult();
/* 219 */       if (hk05 == null) {
/* 220 */         throw new AppException("璇ヤ汉鍛樹笉瀛樺湪姘戜富璇勮淇℃伅锛?);
/*     */       }
/* 222 */       BeanUtil.propertyCopy(hk05, dto);
/*     */       
/* 224 */       Hk06 hk06 = (Hk06)sess.createQuery("from Hk06 where hkc001=" + hkc001 + " and aae100='1'").uniqueResult();
/* 225 */       if (hk06 == null) {
/* 226 */         throw new AppException("璇ヤ汉鍛樹笉瀛樺湪鏉戞牳瀵逛俊鎭紒");
/*     */       }
/* 228 */       BeanUtil.propertyCopy(hk06, dto);
/*     */       
/* 230 */       Hk07 hk07 = (Hk07)sess.createQuery("from Hk07 where hkc001=" + hkc001 + " and aae100='1'").uniqueResult();
/* 231 */       if (hk07 == null) {
/* 232 */         throw new AppException("璇ヤ汉鍛樹笉瀛樺湪闀囪閬撳鏍镐俊鎭紒");
/*     */       }
/* 234 */       dto.setHkc052_z(hk07.getHkc052());
/* 235 */       dto.setHkc078_z(hk07.getHkc078());
/* 236 */       dto.setHkc079_z(hk07.getHkc079());
/* 237 */       dto.setHkc189(hk07.getHkc189());
/* 238 */       dto.setHkc078_q(SysUtil.getCacheCurrentUser().getUser().getOperatorname());
/* 239 */       dto.setHkc079_q(DateUtil.formatDate(HBUtil.getSysdate()));
/*     */     } 
/*     */     
/* 242 */     List<Ea52> ea52list = sess.createQuery("from Ea52 where hkc001=" + hkc001).list();
/*     */     
/* 244 */     List<Ea52DTO> ea52_list = new ArrayList<Ea52DTO>();
/* 245 */     if (ea52list.size() > 0) {
/* 246 */       Ea52 ea52_1 = (Ea52)sess.createQuery("from Ea52 where hkc001=" + hkc001 + " and hkc602 <> '5'").uniqueResult();
/* 247 */       if (ea52_1 == null) {
/* 248 */         throw new AppException("璇ュ搴瓨鍦ㄦ湭杩斿洖鐨勯摱琛屽崗鏌ヤ俊鎭紒");
/*     */       }
/* 250 */       for (Ea52 ea52 : ea52list) {
/* 251 */         Ea52DTO ea52dto = new Ea52DTO();
/* 252 */         BeanUtil.propertyCopy(ea52, ea52dto);
/* 253 */         ea52_list.add(ea52dto);
/*     */       } 
/* 255 */       dto.setEa52Data(ea52_list);
/*     */     } 
/* 257 */     dto.setMessage(message);
/* 258 */     return dto;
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
/*     */   public void save(DemocraticReviewFormDTO dto) throws AppException {
/* 271 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/* 273 */     dto.setOpseno(new Long(OpLogManager.getOpseno()));
/*     */     
/* 275 */     CivilUtil cu = new CivilUtil();
/* 276 */     String hkc037 = cu.takeUserArea();
/* 277 */     dto.setHkc037(hkc037);
/* 278 */     dto.setHkc051("H10005");
/* 279 */     dto.setAae100("1");
/*     */ 
/*     */     
/* 282 */     Hk08 hk08_old = (Hk08)sess.createQuery("from Hk08 where hkc001=" + dto.getHkc001() + " and aae100='1'").uniqueResult();
/* 283 */     if (hk08_old != null) {
/* 284 */       hk08_old.setAae100("0");
/* 285 */       sess.update(hk08_old);
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 290 */     Hk08 hk08 = new Hk08();
/* 291 */     dto.setAaz308(BusinessLogBS.initializeBusEvent(dto.getAaz002(), "HK08"));
/* 292 */     BeanUtil.propertyCopy(dto, hk08);
/* 293 */     hk08.setHkc052(dto.getHkc052_q());
/* 294 */     hk08.setHkc078(dto.getHkc078_q());
/* 295 */     hk08.setHkc079(dto.getHkc079_q());
/* 296 */     sess.save(hk08);
/*     */ 
/*     */ 
/*     */     
/* 300 */     if (dto.getHkc053().equals("3")) {
/* 301 */       String sql1 = "update hk01 set aae100='0' where hkc001=" + dto.getHkc001();
/* 302 */       String sql2 = "update hk40 set aae100='0' where hkc001=" + dto.getHkc001();
/*     */       
/* 304 */       PreparedStatement pstmt = null;
/* 305 */       Connection conn = sess.connection();
/*     */       try {
/* 307 */         pstmt = conn.prepareStatement(sql1);
/* 308 */         pstmt.execute();
/* 309 */         pstmt = conn.prepareStatement(sql2);
/* 310 */         pstmt.execute();
/* 311 */       } catch (SQLException e) {
/* 312 */         throw new AppException(e.getMessage());
/*     */       } finally {
/*     */         try {
/* 315 */           if (pstmt != null) {
/* 316 */             pstmt.close();
/*     */           }
/* 318 */         } catch (Exception exception) {}
/*     */       } 
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 418 */     if (dto.getHkc053().equals("3")) {
/* 419 */       Hk01 hk01 = (Hk01)sess.createQuery("from Hk01 where hkc001=" + dto.getHkc001()).uniqueResult();
/* 420 */       hk01.setAae100("0");
/* 421 */       sess.update(hk01);
/*     */       
/* 423 */       Hk40 hk40 = (Hk40)sess.createQuery("from Hk40 where hkc001=" + dto.getHkc001()).uniqueResult();
/* 424 */       hk40.setAae100("0");
/* 425 */       sess.update(hk40);
/*     */     } 
/*     */     
/* 428 */     HK25DTO dto1 = new HK25DTO();
/* 429 */     dto1.setHkc001(dto.getHkc001());
/* 430 */     dto1.setAac001(dto.getAac001());
/* 431 */     dto1.setHkc310("3");
/* 432 */     dto1.setHkc037(dto.getHkc037());
/* 433 */     dto1.setHkc312("1");
/* 434 */     if (dto.getHkc053().equals("1") || dto.getHkc053().equals("3")) {
/* 435 */       dto1.setHkc313("1");
/*     */     } else {
/* 437 */       dto1.setHkc313("0");
/*     */     } 
/* 439 */     dto1.setHkc314("1");
/* 440 */     dto1.setHkc315("鏌ョ湅:queryinfo|娴佺▼:loginfo");
/* 441 */     dto1.setHkc316("3");
/* 442 */     dto1.setHkc184(dto.getHkc053());
/*     */ 
/*     */     
/* 445 */     cu.saveHK25(dto1);
/*     */     
/* 447 */     HKC4DTO hkc4dto = new HKC4DTO();
/* 448 */     BeanUtil.propertyCopy(dto, hkc4dto);
/* 449 */     hkc4dto.setHkc184(dto.getHkc053());
/* 450 */     cu.changeHkc4(hkc4dto);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\civilcheckmgmt\districtaudit\DistrictAuditBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
