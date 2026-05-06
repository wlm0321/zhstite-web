/*     */ package WEB.com.insigma.siis.local.business.civilmgmt.distrctedgeteraudit;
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
/*     */ public class DistrictEdgeTerAuditBS
/*     */ {
/*     */   public List<TownCheckDTO> checkPerson(String aac001) throws AppException {
/*  38 */     List<TownCheckDTO> list = new ArrayList<TownCheckDTO>();
/*     */     
/*  40 */     HBSession sess = HBUtil.getHBSession();
/*  41 */     String str = "";
/*  42 */     if (aac001 != null && !aac001.equals("")) {
/*  43 */       str = " and a.aac001='" + aac001 + "'";
/*     */     }
/*  45 */     CommonQueryBS query_person = new CommonQueryBS();
/*  46 */     query_person.setConnection(sess.connection());
/*     */     
/*  48 */     String sql = "select a.aaz002,a.aaz308,a.hkc001,a.aac001,d.aac003,d.aae135,a.hkc037, b.aaa121 hkc051,a.eac060 hkc052, e.operatorname hkc078,to_char(b.aae217,'yyyy-mm-dd') hkc079,a.hkc303 from hkc9 a,Ae02 b,ac01 d,sysuser e  where a.aaz002=b.aaz002  and e.userid in(" + (
/*     */ 
/*     */ 
/*     */       
/*  52 */       new CivilUtil()).filterArea() + ")" + 
/*  53 */       " and  a.hkc050='4' and a.eae003='81' and b.aaa121='H00030' and a.aac001=d.aac001  and b.aae011=e.username" + 
/*  54 */       str;
/*  55 */     query_person.setQuerySQL(sql);
/*  56 */     Vector<?> vector_person = query_person.query();
/*  57 */     Iterator<?> iterator_person = vector_person.iterator();
/*  58 */     while (iterator_person.hasNext()) {
/*  59 */       HashMap tmp = (HashMap)iterator_person.next();
/*  60 */       TownCheckDTO dto = new TownCheckDTO();
/*  61 */       CopyIgnoreProperty.copyHashMap(tmp, dto);
/*  62 */       list.add(dto);
/*     */     } 
/*  64 */     return list;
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
/*  77 */     AlterInfoDTO dto = new AlterInfoDTO();
/*  78 */     HBSession sess = HBUtil.getHBSession();
/*  79 */     Hkc9 hkc9 = (Hkc9)sess.createQuery("from Hkc9 where aaz308=" + aaz308).uniqueResult();
/*  80 */     if (hkc9 == null) {
/*  81 */       throw new AppException("涓嶅瓨鍦ㄤ慨鏀逛簨浠朵俊鎭紒");
/*     */     }
/*  83 */     dto.setEac060(hkc9.getEac060());
/*  84 */     dto.setEac061(hkc9.getEac061());
/*  85 */     dto.setHkc303(hkc9.getHkc303());
/*  86 */     dto.setHkc304(hkc9.getHkc304());
/*     */     
/*  88 */     Hkc1 hkc1 = (Hkc1)sess.createQuery(
/*  89 */         "from Hkc1 where aac001=" + aac001 + " and aae100='1'")
/*  90 */       .uniqueResult();
/*  91 */     if (hkc1 == null) {
/*  92 */       throw new AppException("璇ヤ汉鍛樼殑鐢宠淇℃伅涓嶅瓨鍦紒");
/*     */     }
/*  94 */     BeanUtil.propertyCopy(hkc1, dto);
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
/* 105 */     Hkc8 hkc8 = (Hkc8)sess.createQuery("from Hkc8 where hkc001=" + hkc1.getHkc001()).uniqueResult();
/* 106 */     if (hkc8 != null) {
/* 107 */       BeanUtil.propertyCopy(hkc8, dto);
/*     */     }
/* 109 */     dto.setHkc078_q(SysUtil.getCacheCurrentUser().getUser().getOperatorname());
/* 110 */     dto.setHkc079_q(DateUtil.dateToString(HBUtil.getSysdate(), "yyyy-MM-dd"));
/* 111 */     return dto;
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
/* 123 */     HBSession sess = HBUtil.getHBSession();
/* 124 */     Hkc9 hkc9 = (Hkc9)sess.createQuery("from Hkc9 where aaz308=" + dto.getAaz308()).uniqueResult();
/* 125 */     if (hkc9 == null) {
/* 126 */       throw new AppException("涓嶅瓨鍦ㄤ慨鏀逛簨浠朵俊鎭紒");
/*     */     }
/* 128 */     if (hkc9.getHkc050().equals("6") || hkc9.getHkc050().equals("7")) {
/* 129 */       throw new AppException("璇ヤ俊鎭凡瀹℃壒锛?);
/*     */     }
/* 131 */     if (dto.getHkc053().equals("1")) {
/* 132 */       hkc9.setHkc050("6");
/*     */     } else {
/* 134 */       hkc9.setHkc050("7");
/*     */     } 
/* 136 */     hkc9.setAae013(dto.getAae013());
/* 137 */     hkc9.setEac061(dto.getEac061());
/* 138 */     dto.setHkc001(hkc9.getHkc001());
/* 139 */     dto.setAac001(hkc9.getAac001());
/* 140 */     sess.update(hkc9);
/*     */ 
/*     */     
/* 143 */     if (dto.getHkc053().equals("1")) {
/* 144 */       Hkc1 hkc1 = (Hkc1)sess.createQuery(
/* 145 */           "from Hkc1 where hkc001=" + dto.getHkc001() + " and aae100='1'")
/* 146 */         .uniqueResult();
/* 147 */       if (hkc1 == null) {
/* 148 */         throw new AppException("璇ヤ汉鍛樼殑鐢宠淇℃伅涓嶅瓨鍦紒");
/*     */       }
/* 150 */       hkc1.setAae100("0");
/* 151 */       sess.update(hkc1);
/* 152 */       String eae003 = "";
/* 153 */       if (hkc1.getHkc009().equals("1") || hkc1.getHkc009().equals("2")) {
/* 154 */         eae003 = "80";
/*     */       } else {
/* 156 */         eae003 = "81";
/*     */       } 
/*     */       
/* 159 */       Ac60 ac60 = (Ac60)sess.createQuery("from Ac60 where aac001=" + hkc1.getAac001() + " and eae003=" + eae003).uniqueResult();
/* 160 */       ac60.setAae116("2");
/* 161 */       ac60.setEae008(Long.valueOf(Long.parseLong(hkc9.getEac061().replace("-", "").substring(0, 6))));
/* 162 */       sess.update(ac60);
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 168 */     HK25DTO dto1 = new HK25DTO();
/* 169 */     dto1.setHkc001(dto.getHkc001());
/* 170 */     dto1.setAac001(dto.getAac001());
/* 171 */     dto1.setAaz308(dto.getAaz308());
/* 172 */     dto1.setHkc310("7");
/* 173 */     dto1.setHkc037(dto.getHkc037());
/* 174 */     dto1.setHkc312("1");
/* 175 */     if (dto.getHkc053().equals("1") || dto.getHkc053().equals("3")) {
/* 176 */       dto1.setHkc313("1");
/*     */     } else {
/* 178 */       dto1.setHkc313("0");
/*     */     } 
/* 180 */     dto1.setHkc314("1");
/* 181 */     dto1.setHkc315("鏌ョ湅:queryinfo|娴佺▼:loginfo");
/* 182 */     dto1.setHkc316("3");
/* 183 */     dto1.setHkc184(dto.getHkc053());
/*     */ 
/*     */     
/* 186 */     (new CivilUtil()).saveHK25(dto1);
/* 187 */     BusinessLogBS.auditBusLog(dto.getAaz002(), "1", "2");
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\civilmgmt\distrctedgeteraudit\DistrictEdgeTerAuditBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
