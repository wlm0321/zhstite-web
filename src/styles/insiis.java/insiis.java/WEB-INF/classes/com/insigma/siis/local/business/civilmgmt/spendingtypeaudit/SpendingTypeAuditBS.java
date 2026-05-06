/*     */ package WEB.com.insigma.siis.local.business.civilmgmt.spendingtypeaudit;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.civilmgmt.bs.CivilUtil;
/*     */ import com.insigma.siis.local.business.civilmgmt.bs.HK25DTO;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hkc1;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hkc8;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hkc9;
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
/*     */ public class SpendingTypeAuditBS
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
/*  48 */     String sql = "select a.aaz002,a.aaz308,a.hkc001,a.aac001,d.aac003,d.aae135,a.hkc037, b.aaa121 hkc051,a.eac060 hkc052, e.operatorname hkc078,to_char(b.aae217,'yyyy-mm-dd') hkc079,hkc303 from hkc9 a,Ae02 b,ac01 d,sysuser e  where a.aaz002=b.aaz002  and e.userid in(" + (
/*     */ 
/*     */ 
/*     */       
/*  52 */       new CivilUtil()).filterArea() + ")" + 
/*  53 */       " and  a.hkc050='1' and a.eae003='83' and b.aaa121='H00005' and a.aac001=d.aac001  and b.aae011=e.username" + 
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
/*     */     
/*  87 */     Hkc1 hkc1 = (Hkc1)sess.createQuery(
/*  88 */         "from Hkc1 where aac001=" + aac001 + " and aae100='1'")
/*  89 */       .uniqueResult();
/*  90 */     if (hkc1 == null) {
/*  91 */       throw new AppException("璇ヤ汉鍛樼殑鐢宠淇℃伅涓嶅瓨鍦紒");
/*     */     }
/*  93 */     BeanUtil.propertyCopy(hkc1, dto);
/*  94 */     Ac01 ac = (Ac01)sess.createQuery("from Ac01 where aac001=" + aac001).uniqueResult();
/*  95 */     if (ac == null) {
/*  96 */       throw new AppException("浜哄憳鍩烘湰淇℃伅涓嶅瓨鍦紒");
/*     */     }
/*  98 */     dto.setAac003(ac.getAac003());
/*  99 */     dto.setAac004(ac.getAac004());
/* 100 */     dto.setAae135(ac.getAae135());
/* 101 */     dto.setAac006((String)ac.getAac006());
/*     */ 
/*     */     
/* 104 */     Hkc8 hkc8 = (Hkc8)sess.createQuery("from Hkc8 where hkc001=" + hkc1.getHkc001()).uniqueResult();
/* 105 */     if (hkc8 != null) {
/* 106 */       BeanUtil.propertyCopy(hkc8, dto);
/*     */     }
/* 108 */     dto.setHkc078_q(SysUtil.getCacheCurrentUser().getUser().getOperatorname());
/* 109 */     dto.setHkc079_q(DateUtil.dateToString(HBUtil.getSysdate(), "yyyy-MM-dd"));
/* 110 */     return dto;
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
/* 122 */     HBSession sess = HBUtil.getHBSession();
/* 123 */     Hkc9 hkc9 = (Hkc9)sess.createQuery("from Hkc9 where aaz308=" + dto.getAaz308()).uniqueResult();
/* 124 */     if (hkc9 == null) {
/* 125 */       throw new AppException("涓嶅瓨鍦ㄤ慨鏀逛簨浠朵俊鎭紒");
/*     */     }
/* 127 */     if (!hkc9.getHkc050().equals("1")) {
/* 128 */       throw new AppException("璇ヤ俊鎭凡瀹℃牳锛?);
/*     */     }
/* 130 */     if (dto.getHkc053().equals("1")) {
/* 131 */       hkc9.setHkc050("4");
/*     */     } else {
/* 133 */       hkc9.setHkc050("5");
/*     */     } 
/* 135 */     hkc9.setHkc304(dto.getAae013());
/* 136 */     dto.setHkc001(hkc9.getHkc001());
/* 137 */     dto.setAac001(hkc9.getAac001());
/* 138 */     hkc9.setHkc037(dto.getHkc037());
/* 139 */     sess.update(hkc9);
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
/* 167 */     HK25DTO dto1 = new HK25DTO();
/* 168 */     dto1.setHkc001(dto.getHkc001());
/* 169 */     dto1.setAac001(dto.getAac001());
/* 170 */     dto1.setAaz308(dto.getAaz308());
/* 171 */     dto1.setHkc310("10");
/* 172 */     dto1.setHkc037(dto.getHkc037());
/* 173 */     dto1.setHkc312("1");
/* 174 */     if (dto.getHkc053().equals("3")) {
/* 175 */       dto1.setHkc313("1");
/*     */     } else {
/* 177 */       dto1.setHkc313("0");
/*     */     } 
/* 179 */     dto1.setHkc314("1");
/* 180 */     dto1.setHkc315("鏌ョ湅:queryinfo|娴佺▼:loginfo");
/* 181 */     dto1.setHkc316("2");
/* 182 */     dto1.setHkc184(dto.getHkc053());
/*     */     
/* 184 */     (new CivilUtil()).saveHK25(dto1);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\civilmgmt\spendingtypeaudit\SpendingTypeAuditBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
