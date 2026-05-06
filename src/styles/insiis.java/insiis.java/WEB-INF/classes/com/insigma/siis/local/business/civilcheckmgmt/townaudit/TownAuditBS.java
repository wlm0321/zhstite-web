/*     */ package WEB.com.insigma.siis.local.business.civilcheckmgmt.townaudit;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.oplog.OpLogManager;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.civilmgmt.bs.CivilUtil;
/*     */ import com.insigma.siis.local.business.civilmgmt.bs.HK25DTO;
/*     */ import com.insigma.siis.local.business.civilmgmt.bs.HKC4DTO;
/*     */ import com.insigma.siis.local.business.civilmgmt.bs.InterfaceQueryDTO;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hk05;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hk06;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hk07;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class TownAuditBS
/*     */ {
/*     */   private List<HKC2DTO> items;
/*     */   private List<HK11DTO> items2;
/*     */   private List<HK12DTO> items3;
/*     */   
/*     */   public List<TownCheckDTO> takeInfo(Long aac001) throws AppException {
/*  78 */     List<TownCheckDTO> list = new ArrayList<TownCheckDTO>();
/*     */     
/*  80 */     HBSession sess = HBUtil.getHBSession();
/*  81 */     String str = "";
/*  82 */     if (aac001 != null && aac001.intValue() != -1) {
/*  83 */       str = " and a.aac001='" + aac001 + "'";
/*     */     }
/*  85 */     CommonQueryBS query_person = new CommonQueryBS();
/*  86 */     query_person.setConnection(sess.connection());
/*     */     
/*  88 */     str = String.valueOf(str) + " and a.aae011 in (select username from sysuser where userid in(" + (new CivilUtil()).filterArea() + ")) ";
/*     */ 
/*     */     
/*  91 */     String sql = "select a.hkc001,a.aac001,d.aac003,d.aae135,f.hkc142,decode(e.hkc053,'2',e.hkc037,c.hkc037) hkc037, b.hkc051, decode(e.hkc053,'2',e.hkc052,c.hkc052) hkc052 , decode(e.hkc053,'2',e.hkc078,c.hkc078) hkc078,decode(e.hkc053,'2',e.hkc079,c.hkc079) hkc079  from hk20 a,hkc4 b,(select * from hk06 where aae100='1') c, ac01 d, (select * from hk08 where aae100='1') e,hk01 f  where a.hkc001=b.hkc001 and b.hkc001 = f.hkc001 and a.hkc001=c.hkc001(+) and a.hkc001=e.hkc001(+)  and a.hkc053='1' and a.aac001=d.aac001 and ((b.hkc051='H10002' and b.hkc184='1') or (b.hkc051='H10005' and b.hkc184='2')) " + 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*  97 */       str;
/*  98 */     query_person.setQuerySQL(sql);
/*     */     
/* 100 */     Vector<?> vector_person = query_person.query();
/* 101 */     Iterator<?> iterator_person = vector_person.iterator();
/* 102 */     while (iterator_person.hasNext()) {
/* 103 */       HashMap tmp = (HashMap)iterator_person.next();
/* 104 */       TownCheckDTO dto = new TownCheckDTO();
/* 105 */       CopyIgnoreProperty.copyHashMap(tmp, dto);
/* 106 */       list.add(dto);
/*     */     } 
/* 108 */     return list;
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
/* 120 */     Long hkc001 = dtoinfo.getHkc001();
/* 121 */     AlterInfoDTO dto = new AlterInfoDTO();
/* 122 */     String message = "";
/* 123 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/* 125 */     Hk40 hk40 = (Hk40)sess.createQuery("from Hk40 where hkc001=" + hkc001 + " and aae100='1'").uniqueResult();
/* 126 */     if (hk40 == null) {
/* 127 */       message = "浜哄憳涓嶅瓨鍦ㄤ綆淇濆緟閬囧熀纭€淇℃伅锛?;
/*     */     } else {
/* 129 */       Ac01 ac01_h = (Ac01)sess.createQuery("from Ac01 where aac001=" + hk40.getAac001()).uniqueResult();
/* 130 */       if (ac01_h == null) {
/* 131 */         throw new AppException("浜哄憳鍩烘湰淇℃伅涓嶅瓨鍦紒");
/*     */       }
/* 133 */       BeanUtil.propertyCopy(hk40, dto);
/*     */ 
/*     */       
/* 136 */       dto.setAac003(ac01_h.getAac003());
/* 137 */       dto.setAae135(ac01_h.getAae135());
/* 138 */       dto.setAac004(ac01_h.getAac004());
/* 139 */       dto.setAac006((String)ac01_h.getAac006());
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 148 */       List<Hk41> list_hk41 = sess.createQuery("from Hk41 where hkc001=" + hkc001).list();
/* 149 */       List<HKC2DTO> list = new ArrayList<HKC2DTO>();
/* 150 */       if (list_hk41 != null && list_hk41.size() > 0) {
/* 151 */         for (Hk41 hk41 : list_hk41) {
/* 152 */           HKC2DTO hk02dto = new HKC2DTO();
/* 153 */           Ac01 ac01 = (Ac01)sess.createQuery("from Ac01 where aac001=" + hk41.getId().getAac001()).uniqueResult();
/* 154 */           if (ac01 == null) {
/* 155 */             throw new AppException("浜哄憳鍩烘湰淇℃伅涓嶅瓨鍦紒");
/*     */           }
/* 157 */           BeanUtil.propertyCopy(hk41, hk02dto);
/* 158 */           BeanUtil.propertyCopy(hk41.getId(), hk02dto);
/* 159 */           hk02dto.setAac003(ac01.getAac003());
/* 160 */           hk02dto.setAae135(ac01.getAae135());
/* 161 */           hk02dto.setAac004(ac01.getAac004());
/* 162 */           hk02dto.setAac011(ac01.getAac011());
/* 163 */           hk02dto.setAac006((String)ac01.getAac006());
/* 164 */           hk02dto.setAge(Long.valueOf(Long.parseLong((String)hk41.getHkc024())));
/*     */           
/* 166 */           list.add(hk02dto);
/*     */         } 
/*     */       }
/* 169 */       dto.setHkc2Data(list);
/*     */       
/* 171 */       List<Hk44> list_hk44 = sess.createQuery("from Hk44 where hkc001=" + hk40.getHkc001()).list();
/* 172 */       List<HK11DTO> list_hk11dto = new ArrayList<HK11DTO>();
/* 173 */       if (list_hk44 != null && list_hk44.size() > 0) {
/* 174 */         for (Hk44 hk44 : list_hk44) {
/* 175 */           HK11DTO hk11dto = new HK11DTO();
/* 176 */           BeanUtil.propertyCopy(hk44, hk11dto);
/* 177 */           list_hk11dto.add(hk11dto);
/*     */         } 
/*     */       }
/* 180 */       dto.setHk11Data(list_hk11dto);
/*     */       
/* 182 */       List<Hk45> list_hk45 = sess.createQuery("from Hk45 where hkc001=" + hk40.getHkc001()).list();
/* 183 */       List<HK12DTO> list_hk12dto = new ArrayList<HK12DTO>();
/* 184 */       if (list_hk45 != null && list_hk45.size() > 0) {
/* 185 */         for (Hk45 hk45 : list_hk45) {
/* 186 */           HK12DTO hk12dto = new HK12DTO();
/* 187 */           BeanUtil.propertyCopy(hk45, hk12dto);
/* 188 */           list_hk12dto.add(hk12dto);
/*     */         } 
/*     */       }
/* 191 */       dto.setHk12Data(list_hk12dto);
/*     */       
/* 193 */       Hk42 hk42 = (Hk42)sess.createQuery("from Hk42 where hkc001=" + hkc001).uniqueResult();
/* 194 */       if (hk42 != null) {
/* 195 */         BeanUtil.propertyCopy(hk42, dto);
/*     */       }
/*     */ 
/*     */       
/* 199 */       Hk43 hk43 = (Hk43)sess.createQuery("from Hk43 where hkc001=" + hkc001).uniqueResult();
/* 200 */       if (hk43 != null) {
/* 201 */         BeanUtil.propertyCopy(hk43, dto);
/*     */       }
/*     */ 
/*     */       
/* 205 */       Hk05 hk05 = (Hk05)sess.createQuery("from Hk05 where hkc001=" + hkc001).uniqueResult();
/* 206 */       if (hk05 == null) {
/* 207 */         throw new AppException("璇ヤ汉鍛樹笉瀛樺湪姘戜富璇勮淇℃伅锛?);
/*     */       }
/* 209 */       BeanUtil.propertyCopy(hk05, dto);
/* 210 */       Hk06 hk06 = (Hk06)sess.createQuery("from Hk06 where hkc001=" + hkc001 + " and aae100='1'").uniqueResult();
/* 211 */       if (hk06 != null) {
/* 212 */         BeanUtil.propertyCopy(hk06, dto);
/*     */       }
/* 214 */       dto.setHkc078_z(SysUtil.getCacheCurrentUser().getUser().getOperatorname());
/* 215 */       dto.setHkc079_z(DateUtil.formatDate(HBUtil.getSysdate()));
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 221 */     dto.setMessage(message);
/* 222 */     return dto;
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
/*     */   public void save(DemocraticReviewFormDTO dto) throws AppException {
/* 236 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/* 238 */     dto.setOpseno(new Long(OpLogManager.getOpseno()));
/*     */     
/* 240 */     CivilUtil cu = new CivilUtil();
/* 241 */     String hkc037 = cu.takeUserArea();
/* 242 */     dto.setHkc037(hkc037);
/* 243 */     dto.setHkc051("H10004");
/* 244 */     dto.setAae100("1");
/*     */     
/* 246 */     if (dto.getHkc053().equals("2")) {
/* 247 */       Hk05 hk05 = (Hk05)sess.createQuery("from Hk05 where hkc001=" + dto.getHkc001()).uniqueResult();
/* 248 */       if (hk05 != null) {
/* 249 */         hk05.setHkc169("2");
/* 250 */         sess.update(hk05);
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 255 */     Hk07 hk07_old = (Hk07)sess.createQuery("from Hk07 where hkc001=" + dto.getHkc001() + " and aae100='1'").uniqueResult();
/* 256 */     if (hk07_old != null) {
/* 257 */       hk07_old.setAae100("0");
/* 258 */       sess.update(hk07_old);
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 264 */     Hk07 hk07 = new Hk07();
/* 265 */     dto.setAaz308(BusinessLogBS.initializeBusEvent(dto.getAaz002(), "HK07"));
/* 266 */     BeanUtil.propertyCopy(dto, hk07);
/* 267 */     hk07.setHkc052(dto.getHkc052_z());
/* 268 */     hk07.setHkc078(dto.getHkc078_z());
/* 269 */     hk07.setHkc079(dto.getHkc079_z());
/* 270 */     hk07.setHkc189(dto.getHkc189());
/* 271 */     sess.save(hk07);
/*     */ 
/*     */     
/* 274 */     if (dto.getHkc053().equals("3")) {
/* 275 */       String sql1 = "update hk01 set aae100='0' where hkc001=" + dto.getHkc001();
/* 276 */       String sql2 = "update hk40 set aae100='0' where hkc001=" + dto.getHkc001();
/*     */       
/* 278 */       PreparedStatement pstmt = null;
/* 279 */       Connection conn = sess.connection();
/*     */       try {
/* 281 */         pstmt = conn.prepareStatement(sql1);
/* 282 */         pstmt.execute();
/* 283 */         pstmt = conn.prepareStatement(sql2);
/* 284 */         pstmt.execute();
/* 285 */       } catch (SQLException e) {
/* 286 */         throw new AppException(e.getMessage());
/*     */       } finally {
/*     */         try {
/* 289 */           if (pstmt != null) {
/* 290 */             pstmt.close();
/*     */           }
/* 292 */         } catch (Exception exception) {}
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
/*     */ 
/*     */ 
/*     */     
/* 395 */     HK25DTO dto1 = new HK25DTO();
/* 396 */     dto1.setHkc001(dto.getHkc001());
/* 397 */     dto1.setAac001(dto.getAac001());
/* 398 */     dto1.setHkc310("3");
/* 399 */     dto1.setHkc037(dto.getHkc037());
/* 400 */     dto1.setHkc312("1");
/* 401 */     if (dto.getHkc053().equals("3")) {
/* 402 */       dto1.setHkc313("1");
/*     */     } else {
/* 404 */       dto1.setHkc313("0");
/*     */     } 
/* 406 */     dto1.setHkc314("1");
/* 407 */     dto1.setHkc315("鏌ョ湅:queryinfo|娴佺▼:loginfo");
/* 408 */     dto1.setHkc316("2");
/* 409 */     dto1.setHkc184(dto.getHkc053());
/*     */ 
/*     */     
/* 412 */     cu.saveHK25(dto1);
/*     */     
/* 414 */     HKC4DTO hkc4dto = new HKC4DTO();
/* 415 */     BeanUtil.propertyCopy(dto, hkc4dto);
/* 416 */     hkc4dto.setHkc184(dto.getHkc053());
/* 417 */     cu.changeHkc4(hkc4dto);
/*     */   }
/*     */ 
/*     */   
/*     */   public List<HKC2DTO> getItems() {
/* 422 */     return this.items;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setItems(List<HKC2DTO> items) {
/* 427 */     this.items = items;
/*     */   }
/*     */ 
/*     */   
/*     */   public List<HK11DTO> getItems2() {
/* 432 */     return this.items2;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setItems2(List<HK11DTO> items2) {
/* 437 */     this.items2 = items2;
/*     */   }
/*     */ 
/*     */   
/*     */   public List<HK12DTO> getItems3() {
/* 442 */     return this.items3;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setItems3(List<HK12DTO> items3) {
/* 447 */     this.items3 = items3;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\civilcheckmgmt\townaudit\TownAuditBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
