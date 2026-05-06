/*     */ package WEB.com.insigma.siis.local.business.civilmgmt.spendingtypeapproval;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac60;
/*     */ import com.insigma.siis.local.business.civilmgmt.bs.CivilUtil;
/*     */ import com.insigma.siis.local.business.civilmgmt.bs.HK25DTO;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hk46;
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
/*     */ public class SpendingTypeApprovalBS
/*     */ {
/*     */   public List<TownCheckDTO> checkPerson(String aac001) throws AppException {
/*  41 */     List<TownCheckDTO> list = new ArrayList<TownCheckDTO>();
/*     */     
/*  43 */     HBSession sess = HBUtil.getHBSession();
/*  44 */     String str = "";
/*  45 */     if (aac001 != null && !aac001.equals("")) {
/*  46 */       str = " and a.aac001='" + aac001 + "'";
/*     */     }
/*  48 */     CommonQueryBS query_person = new CommonQueryBS();
/*  49 */     query_person.setConnection(sess.connection());
/*     */     
/*  51 */     String sql = "select a.aaz002,a.aaz308,a.hkc001,a.aac001,d.aac003,d.aae135,a.hkc037, b.aaa121 hkc051,a.eac060 hkc052, e.operatorname hkc078,to_char(b.aae217,'yyyy-mm-dd') hkc079,a.hkc303  from hkc9 a,Ae02 b,ac01 d,sysuser e  where a.aaz002=b.aaz002  and e.userid in(" + (
/*     */ 
/*     */ 
/*     */       
/*  55 */       new CivilUtil()).filterArea() + ")" + 
/*  56 */       " and  a.hkc050='4' and a.eae003='83' and b.aaa121='H00005' and a.aac001=d.aac001  and b.aae011=e.username" + 
/*  57 */       str;
/*  58 */     query_person.setQuerySQL(sql);
/*  59 */     Vector<?> vector_person = query_person.query();
/*  60 */     Iterator<?> iterator_person = vector_person.iterator();
/*  61 */     while (iterator_person.hasNext()) {
/*  62 */       HashMap tmp = (HashMap)iterator_person.next();
/*  63 */       TownCheckDTO dto = new TownCheckDTO();
/*  64 */       CopyIgnoreProperty.copyHashMap(tmp, dto);
/*  65 */       list.add(dto);
/*     */     } 
/*  67 */     return list;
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
/*  80 */     AlterInfoDTO dto = new AlterInfoDTO();
/*  81 */     HBSession sess = HBUtil.getHBSession();
/*  82 */     Hkc9 hkc9 = (Hkc9)sess.createQuery("from Hkc9 where aaz308=" + aaz308).uniqueResult();
/*  83 */     if (hkc9 == null) {
/*  84 */       throw new AppException("涓嶅瓨鍦ㄤ慨鏀逛簨浠朵俊鎭紒");
/*     */     }
/*  86 */     dto.setEac060(hkc9.getEac060());
/*  87 */     dto.setEac061(hkc9.getEac061());
/*  88 */     dto.setHkc303(hkc9.getHkc303());
/*  89 */     dto.setHkc304(hkc9.getHkc304());
/*     */     
/*  91 */     Hkc1 hkc1 = (Hkc1)sess.createQuery(
/*  92 */         "from Hkc1 where aac001=" + aac001 + " and aae100='1'")
/*  93 */       .uniqueResult();
/*  94 */     if (hkc1 == null) {
/*  95 */       throw new AppException("璇ヤ汉鍛樼殑鐢宠淇℃伅涓嶅瓨鍦紒");
/*     */     }
/*  97 */     BeanUtil.propertyCopy(hkc1, dto);
/*  98 */     Ac01 ac = (Ac01)sess.createQuery("from Ac01 where aac001=" + aac001).uniqueResult();
/*  99 */     if (ac == null) {
/* 100 */       throw new AppException("浜哄憳鍩烘湰淇℃伅涓嶅瓨鍦紒");
/*     */     }
/* 102 */     dto.setAac003(ac.getAac003());
/* 103 */     dto.setAac004(ac.getAac004());
/* 104 */     dto.setAae135(ac.getAae135());
/* 105 */     dto.setAac006((String)ac.getAac006());
/*     */ 
/*     */     
/* 108 */     Hkc8 hkc8 = (Hkc8)sess.createQuery("from Hkc8 where hkc001=" + hkc1.getHkc001()).uniqueResult();
/* 109 */     if (hkc8 != null) {
/* 110 */       BeanUtil.propertyCopy(hkc8, dto);
/*     */     }
/* 112 */     dto.setHkc078_q(SysUtil.getCacheCurrentUser().getUser().getOperatorname());
/* 113 */     dto.setHkc079_q(DateUtil.dateToString(HBUtil.getSysdate(), "yyyy-MM-dd"));
/* 114 */     return dto;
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
/* 126 */     HBSession sess = HBUtil.getHBSession();
/* 127 */     Hkc9 hkc9 = (Hkc9)sess.createQuery("from Hkc9 where aaz308=" + dto.getAaz308()).uniqueResult();
/* 128 */     if (hkc9 == null) {
/* 129 */       throw new AppException("涓嶅瓨鍦ㄤ慨鏀逛簨浠朵俊鎭紒");
/*     */     }
/* 131 */     if (hkc9.getHkc050().equals("6") || hkc9.getHkc050().equals("7")) {
/* 132 */       throw new AppException("璇ヤ俊鎭凡瀹℃壒锛?);
/*     */     }
/* 134 */     if (dto.getHkc053().equals("1")) {
/* 135 */       hkc9.setHkc050("6");
/*     */     } else {
/* 137 */       hkc9.setHkc050("7");
/*     */     } 
/* 139 */     Long aae002 = (new SysCal()).getPyym();
/* 140 */     hkc9.setAae002(aae002);
/* 141 */     hkc9.setAae013(dto.getAae013());
/* 142 */     hkc9.setEac061(dto.getEac061());
/* 143 */     dto.setHkc001(hkc9.getHkc001());
/* 144 */     dto.setAac001(hkc9.getAac001());
/* 145 */     sess.update(hkc9);
/*     */ 
/*     */     
/* 148 */     if (dto.getHkc053().equals("1")) {
/* 149 */       Hkc1 hkc1 = (Hkc1)sess.createQuery(
/* 150 */           "from Hkc1 where hkc001=" + dto.getHkc001() + " and aae100='1'")
/* 151 */         .uniqueResult();
/* 152 */       if (hkc1 == null) {
/* 153 */         throw new AppException("璇ヤ汉鍛樼殑鐢宠淇℃伅涓嶅瓨鍦紒");
/*     */       }
/* 155 */       hkc1.setAae100("0");
/* 156 */       sess.update(hkc1);
/* 157 */       String eae003 = "";
/* 158 */       if (hkc1.getHkc009().equals("5") || hkc1.getHkc009().equals("6")) {
/* 159 */         eae003 = "83";
/*     */       } else {
/* 161 */         eae003 = "81";
/*     */       } 
/*     */       
/* 164 */       Ac60 ac60 = (Ac60)sess.createQuery("from Ac60 where aac001=" + hkc1.getAac001() + " and eae003=" + eae003).uniqueResult();
/* 165 */       ac60.setAae116("2");
/* 166 */       ac60.setEae008(Long.valueOf(Long.parseLong(hkc9.getEac061().replace("-", "").substring(0, 6))));
/* 167 */       sess.update(ac60);
/*     */ 
/*     */       
/* 170 */       Hk46 hk46 = (Hk46)sess.createQuery("from Hk46 where hkc506 ='1' and hkc001=" + hkc1.getHkc001()).uniqueResult();
/* 171 */       if (hk46 != null) {
/* 172 */         hk46.setHkc506("2");
/* 173 */         sess.update(hk46);
/*     */       } 
/*     */ 
/*     */ 
/*     */       
/* 178 */       Hkcp hkcp = (Hkcp)sess.createQuery("from Hkcp where hkc001=" + dto.getHkc001()).uniqueResult();
/* 179 */       if (hkcp != null) {
/* 180 */         hkcp.setHkc323(Long.valueOf(0L));
/* 181 */         hkcp.setHkc324(null);
/* 182 */         hkcp.setHkc325("0");
/* 183 */         sess.update(hkcp);
/*     */       } 
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 189 */     HK25DTO dto1 = new HK25DTO();
/* 190 */     dto1.setHkc001(dto.getHkc001());
/* 191 */     dto1.setAac001(dto.getAac001());
/* 192 */     dto1.setAaz308(dto.getAaz308());
/* 193 */     dto1.setHkc310("10");
/* 194 */     dto1.setHkc037(dto.getHkc037());
/* 195 */     dto1.setHkc312("1");
/* 196 */     if (dto.getHkc053().equals("1") || dto.getHkc053().equals("3")) {
/* 197 */       dto1.setHkc313("1");
/*     */     } else {
/* 199 */       dto1.setHkc313("0");
/*     */     } 
/* 201 */     dto1.setHkc314("1");
/* 202 */     dto1.setHkc315("鏌ョ湅:queryinfo|娴佺▼:loginfo");
/* 203 */     dto1.setHkc316("3");
/* 204 */     dto1.setHkc184(dto.getHkc053());
/*     */ 
/*     */     
/* 207 */     (new CivilUtil()).saveHK25(dto1);
/* 208 */     BusinessLogBS.auditBusLog(dto.getAaz002(), "1", "2");
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\civilmgmt\spendingtypeapproval\SpendingTypeApprovalBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
