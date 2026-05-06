/*     */ package WEB.com.insigma.siis.local.business.civilmgmt.townedgealteraudit;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.civilmgmt.bs.CivilUtil;
/*     */ import com.insigma.siis.local.business.civilmgmt.bs.HK25DTO;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hkc1;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hkc3;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hkc8;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hkc9;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hkcc;
/*     */ import com.insigma.siis.local.business.civilmgmt.inforeg.HKC2DTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.module.civilmgmt.districtcheck.DistrictCheckDTO;
/*     */ import com.insigma.siis.local.module.civilmgmt.inforeg.AlterInfoDTO;
/*     */ import com.insigma.siis.local.module.civilmgmt.towncheck.TownCheckDTO;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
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
/*     */ public class TownEdgeAlterAuditBS
/*     */ {
/*     */   public List<TownCheckDTO> checkPerson(String aac001) throws AppException {
/*  42 */     List<TownCheckDTO> list = new ArrayList<TownCheckDTO>();
/*     */     
/*  44 */     HBSession sess = HBUtil.getHBSession();
/*  45 */     String str = "";
/*  46 */     if (aac001 != null && !aac001.equals("")) {
/*  47 */       str = " and a.aac001='" + aac001 + "'";
/*     */     }
/*  49 */     CommonQueryBS query_person = new CommonQueryBS();
/*  50 */     query_person.setConnection(sess.connection());
/*     */     
/*  52 */     String sql = "select a.aaz002,a.aaz308,a.hkc001,d.aac001,d.aac003,d.aae135,a.hkc037, b.aaa121 hkc051,a.eac060 hkc052, e.operatorname hkc078,to_char(b.aae217,'yyyy-mm-dd') hkc079,a.hkc303  from hkc9 a,Ae02 b,ac01 d,sysuser e,hkc1 f  where a.aaz002=b.aaz002 and a.hkc001=f.hkc001  and e.userid in(" + (
/*     */ 
/*     */ 
/*     */       
/*  56 */       new CivilUtil()).filterArea() + ")" + 
/*  57 */       " and  a.hkc050='1' and a.eae003='81' and b.aaa121='H00025' and f.aac001=d.aac001  and b.aae011=e.username" + 
/*  58 */       str;
/*  59 */     query_person.setQuerySQL(sql);
/*  60 */     Vector<?> vector_person = query_person.query();
/*  61 */     Iterator<?> iterator_person = vector_person.iterator();
/*  62 */     while (iterator_person.hasNext()) {
/*  63 */       HashMap tmp = (HashMap)iterator_person.next();
/*  64 */       TownCheckDTO dto = new TownCheckDTO();
/*  65 */       CopyIgnoreProperty.copyHashMap(tmp, dto);
/*  66 */       list.add(dto);
/*     */     } 
/*  68 */     return list;
/*     */   }
/*     */ 
/*     */   
/*     */   public AlterInfoDTO takeInfo(String aac001, String aaz002, String aaz308) throws AppException {
/*  73 */     AlterInfoDTO dto = new AlterInfoDTO();
/*  74 */     HBSession sess = HBUtil.getHBSession();
/*  75 */     Hkc9 hkc9 = (Hkc9)sess.createQuery("from Hkc9 where aaz308=" + aaz308).uniqueResult();
/*  76 */     if (hkc9 == null) {
/*  77 */       throw new AppException("涓嶅瓨鍦ㄤ慨鏀逛簨浠朵俊鎭紒");
/*     */     }
/*  79 */     dto.setEac060(hkc9.getEac060());
/*  80 */     dto.setEac061(hkc9.getEac061());
/*  81 */     dto.setHkc303(hkc9.getHkc303());
/*     */     
/*  83 */     Hkc1 hkc1 = (Hkc1)sess.createQuery(
/*  84 */         "from Hkc1 where aac001=" + aac001 + " and aae100='1'")
/*  85 */       .uniqueResult();
/*  86 */     if (hkc1 == null) {
/*  87 */       throw new AppException("璇ヤ汉鍛樼殑鐢宠淇℃伅涓嶅瓨鍦紒");
/*     */     }
/*  89 */     CivilUtil cu = new CivilUtil();
/*  90 */     cu.load(Long.valueOf(Long.parseLong(aaz308)));
/*  91 */     cu.setNewValue(hkc1, "HKC1");
/*  92 */     BeanUtil.propertyCopy(hkc1, dto);
/*     */ 
/*     */     
/*  95 */     Ac01 ac = (Ac01)sess.createQuery("from Ac01 where aac001=" + aac001).uniqueResult();
/*  96 */     if (ac == null) {
/*  97 */       throw new AppException("浜哄憳鍩烘湰淇℃伅涓嶅瓨鍦紒");
/*     */     }
/*  99 */     dto.setAac003(ac.getAac003());
/* 100 */     dto.setAac004(ac.getAac004());
/* 101 */     dto.setAae135(ac.getAae135());
/* 102 */     dto.setAac006((String)ac.getAac006());
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 107 */     List<Hkcc> list_hkc2 = sess.createQuery(
/* 108 */         "from Hkcc where aaz002=" + aaz002 + " and aae100='1'").list();
/* 109 */     List<HKC2DTO> list = new ArrayList<HKC2DTO>();
/* 110 */     if (list_hkc2 != null && list_hkc2.size() > 0) {
/* 111 */       for (Hkcc hkcc : list_hkc2) {
/* 112 */         HKC2DTO hkc2dto = new HKC2DTO();
/* 113 */         Ac01 ac01 = (Ac01)sess.createQuery(
/* 114 */             "from Ac01 where aac001=" + hkcc.getAac001())
/* 115 */           .uniqueResult();
/* 116 */         if (ac01 == null) {
/* 117 */           throw new AppException("浜哄憳鍩烘湰淇℃伅涓嶅瓨鍦紒");
/*     */         }
/* 119 */         BeanUtil.propertyCopy(hkcc, hkc2dto);
/* 120 */         hkc2dto.setAac003(ac01.getAac003());
/* 121 */         hkc2dto.setAae135(ac01.getAae135());
/* 122 */         hkc2dto.setAac004(ac01.getAac004());
/*     */         
/* 124 */         hkc2dto.setAac006((String)ac01.getAac006());
/* 125 */         hkc2dto.setAge(Long.valueOf(Long.parseLong((String)hkcc.getHkc024())));
/* 126 */         list.add(hkc2dto);
/*     */       } 
/*     */     }
/* 129 */     dto.setHkc2Data(list);
/*     */ 
/*     */     
/* 132 */     Hkc3 hkc3 = (Hkc3)sess.createQuery(
/* 133 */         "from Hkc3 where hkc001=" + hkc1.getHkc001()).uniqueResult();
/* 134 */     if (hkc3 == null) {
/* 135 */       throw new AppException("瀹跺涵闄勫姞鏀跺叆淇℃伅涓嶅瓨鍦紒");
/*     */     }
/* 137 */     cu.setNewValue(hkc3, "HKC3");
/* 138 */     BeanUtil.propertyCopy(hkc3, dto);
/*     */ 
/*     */     
/* 141 */     Hkc8 hkc8 = (Hkc8)sess.createQuery("from Hkc8 where hkc001=" + hkc1.getHkc001()).uniqueResult();
/* 142 */     if (hkc8 != null) {
/* 143 */       cu.setNewValue(hkc8, "HKC8");
/* 144 */       BeanUtil.propertyCopy(hkc8, dto);
/*     */     } 
/* 146 */     dto.setHkc078_q(SysUtil.getCacheCurrentUser().getUser().getOperatorname());
/* 147 */     dto.setHkc079_q(DateUtil.dateToString(HBUtil.getSysdate(), "yyyy-MM-dd"));
/* 148 */     return dto;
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
/*     */   public void save(DistrictCheckDTO dto) throws AppException {
/* 160 */     HBSession sess = HBUtil.getHBSession();
/* 161 */     Hkc9 hkc9 = (Hkc9)sess.createQuery("from Hkc9 where aaz308=" + dto.getAaz308()).uniqueResult();
/* 162 */     if (hkc9 == null) {
/* 163 */       throw new AppException("涓嶅瓨鍦ㄤ慨鏀逛簨浠朵俊鎭紒");
/*     */     }
/* 165 */     if (!hkc9.getHkc050().equals("1")) {
/* 166 */       throw new AppException("璇ヤ俊鎭凡缁忓鏍革紒");
/*     */     }
/* 168 */     if (dto.getHkc053().equals("1")) {
/* 169 */       hkc9.setHkc050("4");
/*     */     } else {
/* 171 */       hkc9.setHkc050("5");
/*     */     } 
/* 173 */     hkc9.setHkc304(dto.getAae013());
/* 174 */     dto.setHkc001(hkc9.getHkc001());
/* 175 */     dto.setAac001(hkc9.getAac001());
/* 176 */     hkc9.setHkc037(dto.getHkc037());
/* 177 */     sess.update(hkc9);
/*     */ 
/*     */     
/* 180 */     HK25DTO dto1 = new HK25DTO();
/* 181 */     dto1.setHkc001(dto.getHkc001());
/* 182 */     dto1.setAac001(dto.getAac001());
/* 183 */     dto1.setAaz308(hkc9.getAaz308());
/* 184 */     dto1.setHkc310("6");
/* 185 */     dto1.setHkc037(dto.getHkc037());
/* 186 */     dto1.setHkc312("1");
/* 187 */     if (dto.getHkc053().equals("3")) {
/* 188 */       dto1.setHkc313("1");
/*     */     } else {
/* 190 */       dto1.setHkc313("0");
/*     */     } 
/* 192 */     dto1.setHkc314("1");
/* 193 */     dto1.setHkc315("鏌ョ湅:queryinfo|娴佺▼:loginfo");
/* 194 */     dto1.setHkc316("2");
/* 195 */     dto1.setHkc184(dto.getHkc053());
/*     */ 
/*     */     
/* 198 */     (new CivilUtil()).saveHK25(dto1);
/* 199 */     BusinessLogBS.auditBusLog(dto.getAaz002(), "1", "2");
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\civilmgmt\townedgealteraudit\TownEdgeAlterAuditBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
