/*     */ package WEB.com.insigma.siis.local.business.civilmgmt.townedgetercheck;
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
/*     */ public class TownEdgeTerCheckBS
/*     */ {
/*     */   public List<TownCheckDTO> checkPerson(String aac001) throws AppException {
/*  36 */     List<TownCheckDTO> list = new ArrayList<TownCheckDTO>();
/*     */     
/*  38 */     HBSession sess = HBUtil.getHBSession();
/*  39 */     String str = "";
/*  40 */     if (aac001 != null && !aac001.equals("")) {
/*  41 */       str = " and a.aac001='" + aac001 + "'";
/*     */     }
/*  43 */     CommonQueryBS query_person = new CommonQueryBS();
/*  44 */     query_person.setConnection(sess.connection());
/*     */     
/*  46 */     String sql = "select a.aaz002,a.aaz308,a.hkc001,a.aac001,d.aac003,d.aae135,a.hkc037, b.aaa121 hkc051,a.eac060 hkc052, e.operatorname hkc078,to_char(b.aae217,'yyyy-mm-dd') hkc079,a.hkc303 from hkc9 a,Ae02 b,ac01 d,sysuser e  where a.aaz002=b.aaz002  and e.userid in(" + (
/*     */ 
/*     */ 
/*     */       
/*  50 */       new CivilUtil()).filterArea() + ")" + 
/*  51 */       " and  a.hkc050='1' and a.eae003='81' and b.aaa121='H00030' and a.aac001=d.aac001  and b.aae011=e.username" + 
/*  52 */       str;
/*  53 */     query_person.setQuerySQL(sql);
/*  54 */     Vector<?> vector_person = query_person.query();
/*  55 */     Iterator<?> iterator_person = vector_person.iterator();
/*  56 */     while (iterator_person.hasNext()) {
/*  57 */       HashMap tmp = (HashMap)iterator_person.next();
/*  58 */       TownCheckDTO dto = new TownCheckDTO();
/*  59 */       CopyIgnoreProperty.copyHashMap(tmp, dto);
/*  60 */       list.add(dto);
/*     */     } 
/*  62 */     return list;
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
/*  75 */     AlterInfoDTO dto = new AlterInfoDTO();
/*  76 */     HBSession sess = HBUtil.getHBSession();
/*  77 */     Hkc9 hkc9 = (Hkc9)sess.createQuery("from Hkc9 where aaz308=" + aaz308).uniqueResult();
/*  78 */     if (hkc9 == null) {
/*  79 */       throw new AppException("涓嶅瓨鍦ㄤ慨鏀逛簨浠朵俊鎭紒");
/*     */     }
/*  81 */     dto.setEac060(hkc9.getEac060());
/*  82 */     dto.setEac061(hkc9.getEac061());
/*  83 */     dto.setHkc303(hkc9.getHkc303());
/*  84 */     dto.setHkc304(hkc9.getHkc304());
/*     */     
/*  86 */     Hkc1 hkc1 = (Hkc1)sess.createQuery(
/*  87 */         "from Hkc1 where aac001=" + aac001 + " and aae100='1'")
/*  88 */       .uniqueResult();
/*  89 */     if (hkc1 == null) {
/*  90 */       throw new AppException("璇ヤ汉鍛樼殑鐢宠淇℃伅涓嶅瓨鍦紒");
/*     */     }
/*  92 */     BeanUtil.propertyCopy(hkc1, dto);
/*  93 */     Ac01 ac = (Ac01)sess.createQuery("from Ac01 where aac001=" + aac001).uniqueResult();
/*  94 */     if (ac == null) {
/*  95 */       throw new AppException("浜哄憳鍩烘湰淇℃伅涓嶅瓨鍦紒");
/*     */     }
/*  97 */     dto.setAac003(ac.getAac003());
/*  98 */     dto.setAac004(ac.getAac004());
/*  99 */     dto.setAae135(ac.getAae135());
/* 100 */     dto.setAac006((String)ac.getAac006());
/*     */ 
/*     */     
/* 103 */     Hkc8 hkc8 = (Hkc8)sess.createQuery("from Hkc8 where hkc001=" + hkc1.getHkc001()).uniqueResult();
/* 104 */     if (hkc8 != null) {
/* 105 */       BeanUtil.propertyCopy(hkc8, dto);
/*     */     }
/* 107 */     dto.setHkc078_q(SysUtil.getCacheCurrentUser().getUser().getOperatorname());
/* 108 */     dto.setHkc079_q(DateUtil.dateToString(HBUtil.getSysdate(), "yyyy-MM-dd"));
/* 109 */     return dto;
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
/* 121 */     HBSession sess = HBUtil.getHBSession();
/* 122 */     Hkc9 hkc9 = (Hkc9)sess.createQuery("from Hkc9 where aaz308=" + dto.getAaz308()).uniqueResult();
/* 123 */     if (hkc9 == null) {
/* 124 */       throw new AppException("涓嶅瓨鍦ㄤ慨鏀逛簨浠朵俊鎭紒");
/*     */     }
/* 126 */     if (!hkc9.getHkc050().equals("1")) {
/* 127 */       throw new AppException("璇ヤ俊鎭凡瀹℃牳锛?);
/*     */     }
/* 129 */     if (dto.getHkc053().equals("1")) {
/* 130 */       hkc9.setHkc050("4");
/*     */     } else {
/* 132 */       hkc9.setHkc050("5");
/*     */     } 
/* 134 */     hkc9.setHkc304(dto.getAae013());
/* 135 */     dto.setHkc001(hkc9.getHkc001());
/* 136 */     dto.setAac001(hkc9.getAac001());
/* 137 */     hkc9.setHkc037(dto.getHkc037());
/* 138 */     sess.update(hkc9);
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
/* 166 */     HK25DTO dto1 = new HK25DTO();
/* 167 */     dto1.setHkc001(dto.getHkc001());
/* 168 */     dto1.setAac001(dto.getAac001());
/* 169 */     dto1.setAaz308(dto.getAaz308());
/* 170 */     dto1.setHkc310("7");
/* 171 */     dto1.setHkc037(dto.getHkc037());
/* 172 */     dto1.setHkc312("1");
/* 173 */     if (dto.getHkc053().equals("3")) {
/* 174 */       dto1.setHkc313("1");
/*     */     } else {
/* 176 */       dto1.setHkc313("0");
/*     */     } 
/* 178 */     dto1.setHkc314("1");
/* 179 */     dto1.setHkc315("鏌ョ湅:queryinfo|娴佺▼:loginfo");
/* 180 */     dto1.setHkc316("2");
/* 181 */     dto1.setHkc184(dto.getHkc053());
/*     */ 
/*     */     
/* 184 */     (new CivilUtil()).saveHK25(dto1);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\civilmgmt\townedgetercheck\TownEdgeTerCheckBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
