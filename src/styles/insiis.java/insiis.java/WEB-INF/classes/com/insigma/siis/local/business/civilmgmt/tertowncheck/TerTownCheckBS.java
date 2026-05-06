/*     */ package WEB.com.insigma.siis.local.business.civilmgmt.tertowncheck;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac60;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hkc1;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hkc6;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hkc6Id;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hkc9;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.module.civilmgmt.inforeg.AlterInfoDTO;
/*     */ import com.insigma.siis.local.module.civilmgmt.tertowncheck.TerTownCheckFormDTO;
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
/*     */ public class TerTownCheckBS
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
/*  46 */     String sql = "select a.hkc001,a.aac001,b.aac003,b.aae135,'2' hkc051,d.operatorname hkc078,to_char(c.aae217,'yyyy-mm-dd') hkc079 from hkc9 a,ac01 b,Ae02 c,sysuser d  where a.hkc050='2' and a.aac001=b.aac001 and a.aaz002=c.aaz002 and c.aae011=d.username" + 
/*     */ 
/*     */ 
/*     */       
/*  50 */       str;
/*  51 */     query_person.setQuerySQL(sql);
/*  52 */     Vector<?> vector_person = query_person.query();
/*  53 */     Iterator<?> iterator_person = vector_person.iterator();
/*  54 */     while (iterator_person.hasNext()) {
/*  55 */       HashMap tmp = (HashMap)iterator_person.next();
/*  56 */       TownCheckDTO dto = new TownCheckDTO();
/*  57 */       CopyIgnoreProperty.copyHashMap(tmp, dto);
/*  58 */       list.add(dto);
/*     */     } 
/*  60 */     return list;
/*     */   }
/*     */ 
/*     */   
/*     */   public AlterInfoDTO takeInfo(String aac001) throws AppException {
/*  65 */     AlterInfoDTO dto = new AlterInfoDTO();
/*  66 */     HBSession sess = HBUtil.getHBSession();
/*  67 */     Ac01 ac01 = (Ac01)sess.createQuery("from Ac01 where aac001=" + aac001).uniqueResult();
/*  68 */     if (ac01 == null) {
/*  69 */       throw new AppException("浜哄憳鍩烘湰淇℃伅涓嶅瓨鍦紒");
/*     */     }
/*     */     
/*  72 */     dto.setAac001(ac01.getAac001());
/*  73 */     dto.setAac003(ac01.getAac003());
/*  74 */     dto.setAae135(ac01.getAae135());
/*  75 */     dto.setAac004(ac01.getAac004());
/*  76 */     Hkc1 hkc1 = (Hkc1)sess.createQuery("from Hkc1 where aac001=" + aac001 + " and aae100='1'").uniqueResult();
/*  77 */     if (hkc1 == null) {
/*  78 */       throw new AppException("璇ヤ汉鍛樼殑鐢宠淇℃伅涓嶅瓨鍦紒");
/*     */     }
/*  80 */     BeanUtil.propertyCopy(hkc1, dto);
/*     */     
/*  82 */     Ac60 ac60 = (Ac60)sess.createQuery("from Ac60 where aac001=" + aac001 + " and eae003='80' and aae116='0'").uniqueResult();
/*  83 */     BeanUtil.propertyCopy(ac60, dto);
/*     */     
/*  85 */     Object obj = sess.createSQLQuery("select sum(aae019) from ac61 a,aa17 b where aac001=" + aac001 + " and a.aaa036=b.aaa036 and b.eae003='80'").uniqueResult();
/*  86 */     if (obj != null && !obj.toString().equals("")) {
/*  87 */       dto.setHkc054(obj.toString());
/*     */     } else {
/*  89 */       dto.setHkc054("0");
/*     */     } 
/*  91 */     Hkc9 hkc9 = (Hkc9)sess.createQuery("from Hkc9 where aac001=" + aac001 + " and hkc050='2'").uniqueResult();
/*  92 */     if (hkc9 == null) {
/*  93 */       throw new AppException("璇ヤ汉鍛樹笉瀛樺湪閫€淇濈敵璇蜂俊鎭紒");
/*     */     }
/*  95 */     dto.setEac060(hkc9.getEac060());
/*  96 */     dto.setEac061(hkc9.getEac061());
/*  97 */     dto.setAae013(hkc9.getAae013());
/*  98 */     dto.setHkc078_z(SysUtil.getCacheCurrentUser().getUser().getOperatorname());
/*  99 */     dto.setHkc079_z(DateUtil.dateToString(HBUtil.getSysdate(), "yyyy-MM-dd"));
/* 100 */     return dto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void save(TerTownCheckFormDTO dto) throws AppException {
/* 111 */     HBSession sess = HBUtil.getHBSession();
/* 112 */     Hkc6 hkc6 = new Hkc6();
/* 113 */     Hkc6Id id = new Hkc6Id();
/* 114 */     id.setHkc001(dto.getHkc001());
/* 115 */     BeanUtil.propertyCopy(dto, hkc6);
/* 116 */     id.setHkc051("2");
/* 117 */     hkc6.setId(id);
/* 118 */     hkc6.setHkc052(dto.getHkc052_z());
/* 119 */     hkc6.setHkc078(dto.getHkc078_z());
/* 120 */     hkc6.setHkc079(dto.getHkc079_z());
/* 121 */     sess.save(hkc6);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\civilmgmt\tertowncheck\TerTownCheckBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
