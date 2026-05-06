/*     */ package WEB.com.insigma.siis.local.business.civilmgmt.townedgecheck;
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
/*     */ public class TownEdgeCheckBS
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
/*  49 */     String sql = "select a.hkc001,a.aac001,d.aac003,d.aae135,decode(b.hkc050,'8',e.hkc037,c.hkc037) hkc037, b.hkc051,decode(b.hkc050,'8',e.hkc052,c.hkc052) hkc052, c.hkc053,c.hkc075,c.hkc076,c.hkc077,decode(b.hkc050,'8',e.hkc078,c.hkc078) hkc078,decode(b.hkc050,'8',e.hkc079,c.hkc079) hkc079,  decode(a.hkc009,'1','1','2','1','2') flag  from hkc1 a,hkc4 b,hkc5 c,ac01 d,hkc7 e,sysuser g  where a.hkc001=b.hkc001 and a.hkc001=c.hkc001 and a.hkc001=e.hkc001(+)  and a.hkc036=g.username and g.userid in(" + (
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*  54 */       new CivilUtil()).filterArea() + ")" + 
/*  55 */       " and  a.hkc320='0' and a.aac001=d.aac001  and b.hkc050 in('2','8') and a.hkc009 in('3','4') " + 
/*  56 */       str;
/*     */     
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
/*     */   public AlterInfoDTO takeInfo(String aac001) throws AppException {
/*  72 */     AlterInfoDTO dto = new AlterInfoDTO();
/*  73 */     HBSession sess = HBUtil.getHBSession();
/*  74 */     Hkc1 hkc1 = (Hkc1)sess.createQuery(
/*  75 */         "from Hkc1 where aac001=" + aac001 + " and hkc320='0'")
/*  76 */       .uniqueResult();
/*  77 */     if (hkc1 == null) {
/*  78 */       throw new AppException("璇ヤ汉鍛樼殑鐢宠淇℃伅涓嶅瓨鍦紒");
/*     */     }
/*  80 */     BeanUtil.propertyCopy(hkc1, dto);
/*     */ 
/*     */     
/*  83 */     Ac01 ac = (Ac01)sess.createQuery("from Ac01 where aac001=" + aac001).uniqueResult();
/*  84 */     if (ac == null) {
/*  85 */       throw new AppException("浜哄憳鍩烘湰淇℃伅涓嶅瓨鍦紒");
/*     */     }
/*  87 */     dto.setAac003(ac.getAac003());
/*  88 */     dto.setAac004(ac.getAac004());
/*  89 */     dto.setAae135(ac.getAae135());
/*  90 */     dto.setAac006((String)ac.getAac006());
/*     */ 
/*     */     
/*  93 */     List<Hkc2> list_hkc2 = sess.createQuery(
/*  94 */         "from Hkc2 where hkc001=" + hkc1.getHkc001()).list();
/*  95 */     List<HKC2DTO> list = new ArrayList<HKC2DTO>();
/*  96 */     if (list_hkc2 != null && list_hkc2.size() > 0) {
/*  97 */       for (Hkc2 hkc2 : list_hkc2) {
/*  98 */         HKC2DTO hkc2dto = new HKC2DTO();
/*  99 */         Ac01 ac01 = (Ac01)sess.createQuery(
/* 100 */             "from Ac01 where aac001=" + hkc2.getId().getAac001())
/* 101 */           .uniqueResult();
/* 102 */         if (ac01 == null) {
/* 103 */           throw new AppException("浜哄憳鍩烘湰淇℃伅涓嶅瓨鍦紒");
/*     */         }
/* 105 */         BeanUtil.propertyCopy(hkc2, hkc2dto);
/* 106 */         BeanUtil.propertyCopy(hkc2.getId(), hkc2dto);
/* 107 */         hkc2dto.setAac003(ac01.getAac003());
/* 108 */         hkc2dto.setAae135(ac01.getAae135());
/* 109 */         hkc2dto.setAac004(ac01.getAac004());
/*     */         
/* 111 */         hkc2dto.setAac006((String)ac01.getAac006());
/* 112 */         hkc2dto.setAge(Long.valueOf(Long.parseLong((String)hkc2.getHkc024())));
/* 113 */         list.add(hkc2dto);
/*     */       } 
/*     */     }
/* 116 */     dto.setHkc2Data(list);
/*     */     
/* 118 */     Hkc3 hkc3 = (Hkc3)sess.createQuery(
/* 119 */         "from Hkc3 where hkc001=" + hkc1.getHkc001()).uniqueResult();
/* 120 */     if (hkc3 == null) {
/* 121 */       throw new AppException("瀹跺涵闄勫姞鏀跺叆淇℃伅涓嶅瓨鍦紒");
/*     */     }
/* 123 */     BeanUtil.propertyCopy(hkc3, dto);
/*     */ 
/*     */     
/* 126 */     Hkc8 hkc8 = (Hkc8)sess.createQuery("from Hkc8 where hkc001=" + hkc1.getHkc001()).uniqueResult();
/* 127 */     if (hkc8 != null) {
/* 128 */       BeanUtil.propertyCopy(hkc8, dto);
/*     */     }
/*     */     
/* 131 */     Hkc5 hkc5 = (Hkc5)sess.createQuery(
/* 132 */         "from Hkc5 where hkc001=" + hkc1.getHkc001()).uniqueResult();
/* 133 */     if (hkc5 == null) {
/* 134 */       throw new AppException("鏉戝鏍告剰瑙佷笉瀛樺湪!");
/*     */     }
/* 136 */     BeanUtil.propertyCopy(hkc5, dto);
/* 137 */     dto.setHkc078_z(SysUtil.getCacheCurrentUser().getUser().getOperatorname());
/* 138 */     dto.setHkc079_z(DateUtil.dateToString(HBUtil.getSysdate(), "yyyy-MM-dd"));
/* 139 */     return dto;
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
/* 150 */     HBSession sess = HBUtil.getHBSession();
/* 151 */     Long opseno = new Long(OpLogManager.getOpseno());
/* 152 */     Hkc6 hkc6 = (Hkc6)sess.createQuery("from Hkc6 where hkc001=" + dto.getHkc001()).uniqueResult();
/*     */     
/* 154 */     Long aaz308 = BusinessLogBS.initializeBusEvent(dto.getAaz002(), "HKCA");
/*     */     
/* 156 */     if (hkc6 != null) {
/* 157 */       BeanUtil.propertyCopy(dto, hkc6);
/* 158 */       hkc6.setHkc052(dto.getHkc052_z());
/* 159 */       hkc6.setHkc078(dto.getHkc078_z());
/* 160 */       hkc6.setHkc079(dto.getHkc079_z());
/* 161 */       hkc6.setOpseno(opseno);
/* 162 */       sess.update(hkc6);
/*     */     
/*     */     }
/*     */     else {
/*     */       
/* 167 */       hkc6 = new Hkc6();
/* 168 */       Hkc6Id id = new Hkc6Id();
/* 169 */       id.setHkc001(dto.getHkc001());
/* 170 */       id.setHkc051("1");
/* 171 */       BeanUtil.propertyCopy(dto, hkc6);
/* 172 */       hkc6.setId(id);
/* 173 */       hkc6.setHkc052(dto.getHkc052_z());
/* 174 */       hkc6.setHkc078(dto.getHkc078_z());
/* 175 */       hkc6.setHkc079(dto.getHkc079_z());
/* 176 */       hkc6.setOpseno(opseno);
/* 177 */       sess.save(hkc6);
/*     */     } 
/*     */ 
/*     */     
/* 181 */     Hkca hkca = new Hkca();
/* 182 */     BeanUtil.propertyCopy(hkc6.getId(), hkca);
/* 183 */     BeanUtil.propertyCopy(hkc6, hkca);
/* 184 */     hkca.setAaz308(aaz308);
/* 185 */     hkca.setOpseno(opseno);
/* 186 */     sess.save(hkca);
/*     */     
/* 188 */     Hkc4 hkc4 = (Hkc4)sess.createQuery("from Hkc4 where hkc001=" + dto.getHkc001()).uniqueResult();
/* 189 */     if (hkc4 == null) {
/* 190 */       throw new AppException("瀹℃壒璁板綍涓嶅瓨鍦紒");
/*     */     }
/* 192 */     if (dto.getHkc053() == null || dto.getHkc053().equals("")) {
/* 193 */       throw new AppException("璇烽€夋嫨璁惧鏍哥粨鏋滐紒");
/*     */     }
/* 195 */     if (dto.getHkc053().equals("1")) {
/* 196 */       hkc4.setHkc050("4");
/*     */     } else {
/* 198 */       hkc4.setHkc050("5");
/* 199 */       Hkc1 hkc1 = (Hkc1)sess.createQuery("from Hkc1 where hkc320='0' and hkc001=" + dto.getHkc001()).uniqueResult();
/* 200 */       if (hkc1 == null) {
/* 201 */         throw new AppException("璇ヤ汉鍛樹笉瀛樺湪鏈夋晥鐨勪綆淇濅俊鎭紒");
/*     */       }
/* 203 */       hkc1.setHkc320("2");
/* 204 */       sess.update(hkc1);
/*     */     } 
/* 206 */     hkc4.setHkc051("H00007");
/* 207 */     hkc4.setAaz002(dto.getAaz002());
/* 208 */     sess.update(hkc4);
/*     */     
/* 210 */     HK25DTO dto1 = new HK25DTO();
/* 211 */     dto1.setHkc001(dto.getHkc001());
/* 212 */     dto1.setAac001(dto.getAac001());
/* 213 */     dto1.setHkc310("2");
/* 214 */     dto1.setHkc037(dto.getHkc037());
/* 215 */     dto1.setHkc312("1");
/* 216 */     if (dto.getHkc053().equals("3")) {
/* 217 */       dto1.setHkc313("1");
/*     */     } else {
/* 219 */       dto1.setHkc313("0");
/*     */     } 
/* 221 */     dto1.setHkc314("1");
/* 222 */     dto1.setHkc315("鏌ョ湅:queryinfo|娴佺▼:loginfo");
/* 223 */     dto1.setHkc316("2");
/* 224 */     dto1.setHkc184(dto.getHkc053());
/*     */ 
/*     */     
/* 227 */     (new CivilUtil()).saveHK25(dto1);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\civilmgmt\townedgecheck\TownEdgeCheckBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
