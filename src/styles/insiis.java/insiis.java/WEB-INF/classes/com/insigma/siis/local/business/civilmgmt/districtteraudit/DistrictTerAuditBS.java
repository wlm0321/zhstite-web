/*     */ package WEB.com.insigma.siis.local.business.civilmgmt.districtteraudit;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac60;
/*     */ import com.insigma.siis.local.business.civilmgmt.bs.CivilUtil;
/*     */ import com.insigma.siis.local.business.civilmgmt.bs.HK25DTO;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hkc1;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hkc8;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hkc9;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hkcp;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.module.civilmgmt.districtcheck.DistrictCheckDTO;
/*     */ import com.insigma.siis.local.module.civilmgmt.inforeg.AlterInfoDTO;
/*     */ import com.insigma.siis.local.module.civilmgmt.towncheck.TownCheckDTO;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.insigma.siis.local.util.SysCal;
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
/*     */ public class DistrictTerAuditBS
/*     */ {
/*     */   public List<TownCheckDTO> checkPerson(String aac001) throws AppException {
/*  40 */     List<TownCheckDTO> list = new ArrayList<TownCheckDTO>();
/*     */     
/*  42 */     HBSession sess = HBUtil.getHBSession();
/*  43 */     String str = "";
/*  44 */     if (aac001 != null && !aac001.equals("")) {
/*  45 */       str = " and a.aac001='" + aac001 + "'";
/*     */     }
/*  47 */     CommonQueryBS query_person = new CommonQueryBS();
/*  48 */     query_person.setConnection(sess.connection());
/*     */     
/*  50 */     String sql = "select a.aaz002,a.aaz308,a.hkc001,a.aac001,d.aac003,d.aae135,a.hkc037, b.aaa121 hkc051,a.eac060 hkc052, e.operatorname hkc078,to_char(b.aae217,'yyyy-mm-dd') hkc079,a.hkc303  from hkc9 a,Ae02 b,ac01 d,sysuser e  where a.aaz002=b.aaz002  and e.userid in(" + (
/*     */ 
/*     */ 
/*     */       
/*  54 */       new CivilUtil()).filterArea() + ")" + 
/*  55 */       " and  a.hkc050='4' and a.eae003='80' and b.aaa121='H00005' and a.aac001=d.aac001  and b.aae011=e.username" + 
/*  56 */       str;
/*  57 */     query_person.setQuerySQL(sql);
/*  58 */     Vector<?> vector_person = query_person.query();
/*  59 */     Iterator<?> iterator_person = vector_person.iterator();
/*  60 */     while (iterator_person.hasNext()) {
/*  61 */       HashMap tmp = (HashMap)iterator_person.next();
/*  62 */       TownCheckDTO dto = new TownCheckDTO();
/*  63 */       CopyIgnoreProperty.copyHashMap(tmp, dto);
/*  64 */       list.add(dto);
/*     */     } 
/*  66 */     return list;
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
/*     */   public AlterInfoDTO takeInfo(String aac001, String aaz002, String aaz308) throws AppException {
/*  79 */     AlterInfoDTO dto = new AlterInfoDTO();
/*  80 */     HBSession sess = HBUtil.getHBSession();
/*  81 */     Hkc9 hkc9 = (Hkc9)sess.createQuery("from Hkc9 where aaz308=" + aaz308).uniqueResult();
/*  82 */     if (hkc9 == null) {
/*  83 */       throw new AppException("涓嶅瓨鍦ㄤ慨鏀逛簨浠朵俊鎭紒");
/*     */     }
/*  85 */     dto.setEac060(hkc9.getEac060());
/*  86 */     dto.setEac061(hkc9.getEac061());
/*  87 */     dto.setHkc303(hkc9.getHkc303());
/*  88 */     dto.setHkc304(hkc9.getHkc304());
/*     */     
/*  90 */     Hkc1 hkc1 = (Hkc1)sess.createQuery(
/*  91 */         "from Hkc1 where aac001=" + aac001 + " and aae100='1'")
/*  92 */       .uniqueResult();
/*  93 */     if (hkc1 == null) {
/*  94 */       throw new AppException("璇ヤ汉鍛樼殑鐢宠淇℃伅涓嶅瓨鍦紒");
/*     */     }
/*  96 */     BeanUtil.propertyCopy(hkc1, dto);
/*  97 */     Ac01 ac = (Ac01)sess.createQuery("from Ac01 where aac001=" + aac001).uniqueResult();
/*  98 */     if (ac == null) {
/*  99 */       throw new AppException("浜哄憳鍩烘湰淇℃伅涓嶅瓨鍦紒");
/*     */     }
/* 101 */     dto.setAac003(ac.getAac003());
/* 102 */     dto.setAac004(ac.getAac004());
/* 103 */     dto.setAae135(ac.getAae135());
/* 104 */     dto.setAac006((String)ac.getAac006());
/*     */ 
/*     */     
/* 107 */     Hkc8 hkc8 = (Hkc8)sess.createQuery("from Hkc8 where hkc001=" + hkc1.getHkc001()).uniqueResult();
/* 108 */     if (hkc8 != null) {
/* 109 */       BeanUtil.propertyCopy(hkc8, dto);
/*     */     }
/* 111 */     dto.setHkc078_q(SysUtil.getCacheCurrentUser().getUser().getOperatorname());
/* 112 */     dto.setHkc079_q(DateUtil.dateToString(HBUtil.getSysdate(), "yyyy-MM-dd"));
/* 113 */     return dto;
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
/* 125 */     HBSession sess = HBUtil.getHBSession();
/* 126 */     Hkc9 hkc9 = (Hkc9)sess.createQuery("from Hkc9 where aaz308=" + dto.getAaz308()).uniqueResult();
/* 127 */     if (hkc9 == null) {
/* 128 */       throw new AppException("涓嶅瓨鍦ㄤ慨鏀逛簨浠朵俊鎭紒");
/*     */     }
/* 130 */     if (hkc9.getHkc050().equals("6") || hkc9.getHkc050().equals("7")) {
/* 131 */       throw new AppException("璇ヤ俊鎭凡瀹℃壒锛?);
/*     */     }
/* 133 */     if (dto.getHkc053().equals("1")) {
/* 134 */       hkc9.setHkc050("6");
/*     */     } else {
/* 136 */       hkc9.setHkc050("7");
/*     */     } 
/* 138 */     Long aae002 = (new SysCal()).getPyym();
/* 139 */     hkc9.setAae002(aae002);
/* 140 */     hkc9.setAae013(dto.getAae013());
/* 141 */     hkc9.setEac061(dto.getEac061());
/* 142 */     dto.setHkc001(hkc9.getHkc001());
/* 143 */     dto.setAac001(hkc9.getAac001());
/* 144 */     sess.update(hkc9);
/*     */ 
/*     */     
/* 147 */     if (dto.getHkc053().equals("1")) {
/* 148 */       Hkc1 hkc1 = (Hkc1)sess.createQuery(
/* 149 */           "from Hkc1 where hkc001=" + dto.getHkc001() + " and aae100='1'")
/* 150 */         .uniqueResult();
/* 151 */       if (hkc1 == null) {
/* 152 */         throw new AppException("璇ヤ汉鍛樼殑鐢宠淇℃伅涓嶅瓨鍦紒");
/*     */       }
/* 154 */       hkc1.setAae100("0");
/* 155 */       sess.update(hkc1);
/* 156 */       String eae003 = "";
/* 157 */       if (hkc1.getHkc009().equals("1") || hkc1.getHkc009().equals("2")) {
/* 158 */         eae003 = "80";
/*     */       } else {
/* 160 */         eae003 = "81";
/*     */       } 
/*     */       
/* 163 */       Ac60 ac60 = (Ac60)sess.createQuery("from Ac60 where aac001=" + hkc1.getAac001() + " and eae003=" + eae003).uniqueResult();
/* 164 */       ac60.setAae116("2");
/* 165 */       ac60.setEae008(Long.valueOf(Long.parseLong(hkc9.getEac061().replace("-", "").substring(0, 6))));
/* 166 */       sess.update(ac60);
/*     */ 
/*     */       
/* 169 */       Hkcp hkcp = (Hkcp)sess.createQuery("from Hkcp where hkc001=" + dto.getHkc001()).uniqueResult();
/* 170 */       if (hkcp != null) {
/* 171 */         hkcp.setHkc323(Long.valueOf(0L));
/* 172 */         hkcp.setHkc324(null);
/* 173 */         hkcp.setHkc325("0");
/* 174 */         sess.update(hkcp);
/*     */       } 
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 180 */     HK25DTO dto1 = new HK25DTO();
/* 181 */     dto1.setHkc001(dto.getHkc001());
/* 182 */     dto1.setAac001(dto.getAac001());
/* 183 */     dto1.setAaz308(dto.getAaz308());
/* 184 */     dto1.setHkc310("5");
/* 185 */     dto1.setHkc037(dto.getHkc037());
/* 186 */     dto1.setHkc312("1");
/* 187 */     if (dto.getHkc053().equals("1") || dto.getHkc053().equals("3")) {
/* 188 */       dto1.setHkc313("1");
/*     */     } else {
/* 190 */       dto1.setHkc313("0");
/*     */     } 
/* 192 */     dto1.setHkc314("1");
/* 193 */     dto1.setHkc315("鏌ョ湅:queryinfo|娴佺▼:loginfo");
/* 194 */     dto1.setHkc316("3");
/* 195 */     dto1.setHkc184(dto.getHkc053());
/*     */ 
/*     */     
/* 198 */     (new CivilUtil()).saveHK25(dto1);
/* 199 */     BusinessLogBS.auditBusLog(dto.getAaz002(), "1", "2");
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\civilmgmt\districtteraudit\DistrictTerAuditBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
