/*     */ package WEB.com.insigma.siis.local.business.civilmgmt.towncheck;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.oplog.OpLogManager;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.civilmgmt.bs.CivilUtil;
/*     */ import com.insigma.siis.local.business.civilmgmt.bs.HK25DTO;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hkc1;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hkc2;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hkc3;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hkc4;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hkc5;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hkc6;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hkc6Id;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hkc8;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hkca;
/*     */ import com.insigma.siis.local.business.civilmgmt.inforeg.HKC2DTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.module.civilmgmt.inforeg.AlterInfoDTO;
/*     */ import com.insigma.siis.local.module.civilmgmt.towncheck.TownCheckDTO;
/*     */ import com.insigma.siis.local.module.civilmgmt.towncheck.TownCheckSaveDTO;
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
/*     */ public class TownCheckBS
/*     */ {
/*     */   public List<TownCheckDTO> checkPerson(String aac001) throws AppException {
/*  39 */     List<TownCheckDTO> list = new ArrayList<TownCheckDTO>();
/*     */     
/*  41 */     HBSession sess = HBUtil.getHBSession();
/*  42 */     String str = "";
/*  43 */     if (aac001 != null && !aac001.equals("")) {
/*  44 */       str = " and a.aac001='" + aac001 + "'";
/*     */     }
/*  46 */     CommonQueryBS query_person = new CommonQueryBS();
/*  47 */     query_person.setConnection(sess.connection());
/*     */     
/*  49 */     String sql1 = "select a.hkc001,a.aac001,d.aac003,d.aae135,decode(b.hkc050,'8',e.hkc037,c.hkc037) hkc037, b.hkc051,decode(b.hkc050,'8',e.hkc052,c.hkc052) hkc052, c.hkc053,c.hkc075,c.hkc076,c.hkc077,decode(b.hkc050,'8',e.hkc078,c.hkc078) hkc078,decode(b.hkc050,'8',e.hkc079,c.hkc079) hkc079,  decode(a.hkc009,'1','1','2','1','2') flag  from hkc1 a,hkc4 b,hkc5 c,ac01 d,hkc7 e ,sysuser g  where a.hkc001=b.hkc001 and a.hkc001=c.hkc001 and a.hkc001=e.hkc001(+)  and a.hkc036=g.username and g.userid in(" + (
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*  54 */       new CivilUtil()).filterArea() + ")" + 
/*  55 */       " and  a.hkc320='0' and a.aac001=d.aac001  and b.hkc050 in('2','8') and a.hkc009 in('1','2') " + 
/*  56 */       str;
/*  57 */     query_person.setQuerySQL(sql1);
/*  58 */     Vector<?> vector_person = query_person.query();
/*  59 */     Iterator<?> iterator_person = vector_person.iterator();
/*  60 */     while (iterator_person.hasNext()) {
/*  61 */       HashMap tmp = (HashMap)iterator_person.next();
/*  62 */       TownCheckDTO dto = new TownCheckDTO();
/*  63 */       CopyIgnoreProperty.copyHashMap(tmp, dto);
/*  64 */       list.add(dto);
/*     */     } 
/*     */ 
/*     */     
/*  68 */     String sql2 = "select a.hkc001,a.aac001,d.aac003,d.aae135,b.hkc037,'H00004' hkc051,b.hkc052 hkc052,b.hkc184 hkc053,' ' hkc075,e.hkc076,e.hkc077,e.hkc078,e.hkc079,decode(a.hkc009, '1', '1', '2', '1', '2') flag from hkc1 a, hk25 b, ac01 d, hkc7 e, sysuser g where a.hkc001 = b.hkc001 and a.hkc001 = e.hkc001(+) and a.hkc036 = g.username and g.userid in (" + (
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*  73 */       new CivilUtil()).filterArea() + ")  and a.hkc320 = '0' and " + 
/*  74 */       "a.aac001 = d.aac001 and b.hkc184 in ('2') and a.hkc009 in ('1', '2') and b.hkc312='1' " + 
/*  75 */       "and b.hkc313='0' and b.hkc314='1' " + 
/*  76 */       "and exists (select 1 from hk25 where hkc001=a.hkc001 and functionid='677ba783b2c57ec12e17cca41c470048') " + 
/*  77 */       str;
/*     */     
/*  79 */     query_person.setQuerySQL(sql2);
/*  80 */     Vector<?> vector_person2 = query_person.query();
/*  81 */     Iterator<?> iterator_person2 = vector_person2.iterator();
/*  82 */     while (iterator_person2.hasNext()) {
/*  83 */       HashMap tmp = (HashMap)iterator_person2.next();
/*  84 */       TownCheckDTO dto = new TownCheckDTO();
/*  85 */       CopyIgnoreProperty.copyHashMap(tmp, dto);
/*  86 */       list.add(dto);
/*     */     } 
/*     */     
/*  89 */     return list;
/*     */   }
/*     */ 
/*     */   
/*     */   public AlterInfoDTO takeInfo(String aac001) throws AppException {
/*  94 */     AlterInfoDTO dto = new AlterInfoDTO();
/*  95 */     HBSession sess = HBUtil.getHBSession();
/*  96 */     Hkc1 hkc1 = (Hkc1)sess.createQuery(
/*  97 */         "from Hkc1 where aac001=" + aac001 + " and hkc320='0'")
/*  98 */       .uniqueResult();
/*  99 */     if (hkc1 == null) {
/* 100 */       throw new AppException("璇ヤ汉鍛樼殑鐢宠淇℃伅涓嶅瓨鍦紒");
/*     */     }
/* 102 */     BeanUtil.propertyCopy(hkc1, dto);
/*     */ 
/*     */     
/* 105 */     Ac01 ac = (Ac01)sess.createQuery("from Ac01 where aac001=" + aac001).uniqueResult();
/* 106 */     if (ac == null) {
/* 107 */       throw new AppException("浜哄憳鍩烘湰淇℃伅涓嶅瓨鍦紒");
/*     */     }
/* 109 */     dto.setAac003(ac.getAac003());
/* 110 */     dto.setAac004(ac.getAac004());
/* 111 */     dto.setAae135(ac.getAae135());
/* 112 */     dto.setAac006((String)ac.getAac006());
/*     */ 
/*     */     
/* 115 */     List<Hkc2> list_hkc2 = sess.createQuery(
/* 116 */         "from Hkc2 where hkc001=" + hkc1.getHkc001()).list();
/* 117 */     List<HKC2DTO> list = new ArrayList<HKC2DTO>();
/* 118 */     if (list_hkc2 != null && list_hkc2.size() > 0) {
/* 119 */       for (Hkc2 hkc2 : list_hkc2) {
/* 120 */         HKC2DTO hkc2dto = new HKC2DTO();
/* 121 */         Ac01 ac01 = (Ac01)sess.createQuery(
/* 122 */             "from Ac01 where aac001=" + hkc2.getId().getAac001())
/* 123 */           .uniqueResult();
/* 124 */         if (ac01 == null) {
/* 125 */           throw new AppException("浜哄憳鍩烘湰淇℃伅涓嶅瓨鍦紒");
/*     */         }
/* 127 */         BeanUtil.propertyCopy(hkc2, hkc2dto);
/* 128 */         BeanUtil.propertyCopy(hkc2.getId(), hkc2dto);
/* 129 */         hkc2dto.setAac003(ac01.getAac003());
/* 130 */         hkc2dto.setAae135(ac01.getAae135());
/* 131 */         hkc2dto.setAac004(ac01.getAac004());
/*     */         
/* 133 */         hkc2dto.setAac006((String)ac01.getAac006());
/* 134 */         hkc2dto.setAge(Long.valueOf(Long.parseLong((String)hkc2.getHkc024())));
/* 135 */         list.add(hkc2dto);
/*     */       } 
/*     */     }
/* 138 */     dto.setHkc2Data(list);
/*     */     
/* 140 */     Hkc3 hkc3 = (Hkc3)sess.createQuery(
/* 141 */         "from Hkc3 where hkc001=" + hkc1.getHkc001()).uniqueResult();
/* 142 */     if (hkc3 == null) {
/* 143 */       throw new AppException("瀹跺涵闄勫姞鏀跺叆淇℃伅涓嶅瓨鍦紒");
/*     */     }
/* 145 */     BeanUtil.propertyCopy(hkc3, dto);
/*     */ 
/*     */     
/* 148 */     Hkc8 hkc8 = (Hkc8)sess.createQuery("from Hkc8 where hkc001=" + hkc1.getHkc001()).uniqueResult();
/* 149 */     if (hkc8 != null) {
/* 150 */       BeanUtil.propertyCopy(hkc8, dto);
/*     */     }
/*     */     
/* 153 */     Hkc5 hkc5 = (Hkc5)sess.createQuery(
/* 154 */         "from Hkc5 where hkc001=" + hkc1.getHkc001()).uniqueResult();
/* 155 */     if (hkc5 == null) {
/* 156 */       throw new AppException("鏉戝鏍告剰瑙佷笉瀛樺湪!");
/*     */     }
/* 158 */     BeanUtil.propertyCopy(hkc5, dto);
/*     */     
/* 160 */     dto.setHkc078_z(SysUtil.getCacheCurrentUser().getUser().getOperatorname());
/* 161 */     dto.setHkc079_z(DateUtil.dateToString(HBUtil.getSysdate(), "yyyy-MM-dd"));
/* 162 */     return dto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void save(TownCheckSaveDTO dto) throws AppException {
/* 173 */     HBSession sess = HBUtil.getHBSession();
/* 174 */     Long opseno = new Long(OpLogManager.getOpseno());
/* 175 */     Hkc6 hkc6 = (Hkc6)sess.createQuery("from Hkc6 where hkc001=" + dto.getHkc001()).uniqueResult();
/*     */     
/* 177 */     Long aaz308 = BusinessLogBS.initializeBusEvent(dto.getAaz002(), "HKCA");
/*     */     
/* 179 */     if (hkc6 != null) {
/* 180 */       BeanUtil.propertyCopy(dto, hkc6);
/* 181 */       hkc6.setHkc052(dto.getHkc052_z());
/* 182 */       hkc6.setHkc078(dto.getHkc078_z());
/* 183 */       hkc6.setHkc079(dto.getHkc079_z());
/* 184 */       hkc6.setOpseno(opseno);
/* 185 */       sess.update(hkc6);
/*     */     
/*     */     }
/*     */     else {
/*     */       
/* 190 */       hkc6 = new Hkc6();
/* 191 */       Hkc6Id id = new Hkc6Id();
/* 192 */       id.setHkc001(dto.getHkc001());
/* 193 */       id.setHkc051("1");
/* 194 */       BeanUtil.propertyCopy(dto, hkc6);
/* 195 */       hkc6.setId(id);
/* 196 */       hkc6.setHkc052(dto.getHkc052_z());
/* 197 */       hkc6.setHkc078(dto.getHkc078_z());
/* 198 */       hkc6.setHkc079(dto.getHkc079_z());
/* 199 */       hkc6.setOpseno(opseno);
/* 200 */       sess.save(hkc6);
/*     */     } 
/*     */ 
/*     */     
/* 204 */     Hkca hkca = new Hkca();
/* 205 */     BeanUtil.propertyCopy(hkc6.getId(), hkca);
/* 206 */     BeanUtil.propertyCopy(hkc6, hkca);
/* 207 */     hkca.setAaz308(aaz308);
/* 208 */     hkca.setOpseno(opseno);
/* 209 */     sess.save(hkca);
/*     */     
/* 211 */     Hkc4 hkc4 = (Hkc4)sess.createQuery("from Hkc4 where hkc001=" + dto.getHkc001()).uniqueResult();
/* 212 */     if (hkc4 == null) {
/* 213 */       throw new AppException("瀹℃壒璁板綍涓嶅瓨鍦紒");
/*     */     }
/* 215 */     if (dto.getHkc053() == null || dto.getHkc053().equals("")) {
/* 216 */       throw new AppException("璇烽€夋嫨璁惧鏍哥粨鏋滐紒");
/*     */     }
/* 218 */     if (dto.getHkc053().equals("1")) {
/* 219 */       hkc4.setHkc050("4");
/*     */     } else {
/* 221 */       hkc4.setHkc050("5");
/* 222 */       Hkc1 hkc1 = (Hkc1)sess.createQuery("from Hkc1 where hkc320='0' and hkc001=" + dto.getHkc001()).uniqueResult();
/* 223 */       if (hkc1 == null) {
/* 224 */         throw new AppException("璇ヤ汉鍛樹笉瀛樺湪鏈夋晥鐨勪綆淇濅俊鎭紒");
/*     */       }
/* 226 */       hkc1.setHkc320("2");
/* 227 */       sess.update(hkc1);
/*     */     } 
/* 229 */     hkc4.setHkc051("H00003");
/* 230 */     hkc4.setAaz002(dto.getAaz002());
/* 231 */     sess.update(hkc4);
/*     */     
/* 233 */     HK25DTO dto1 = new HK25DTO();
/* 234 */     dto1.setHkc001(dto.getHkc001());
/* 235 */     dto1.setAac001(dto.getAac001());
/* 236 */     dto1.setHkc310("1");
/* 237 */     dto1.setHkc037(dto.getHkc037());
/* 238 */     dto1.setHkc312("1");
/* 239 */     if (dto.getHkc053().equals("3")) {
/* 240 */       dto1.setHkc313("1");
/*     */     } else {
/* 242 */       dto1.setHkc313("0");
/*     */     } 
/* 244 */     dto1.setHkc314("1");
/* 245 */     dto1.setHkc315("鏌ョ湅:queryinfo|娴佺▼:loginfo");
/* 246 */     dto1.setHkc316("2");
/* 247 */     dto1.setHkc184(dto.getHkc053());
/*     */ 
/*     */     
/* 250 */     (new CivilUtil()).saveHK25(dto1);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\civilmgmt\towncheck\TownCheckBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
