/*     */ package WEB.com.insigma.siis.local.business.civilmgmt.allaroundquery;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hk46;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hkc1;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hkc2;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hkc3;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hkc8;
/*     */ import com.insigma.siis.local.business.civilmgmt.inforeg.HKC2DTO;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.module.civilmgmt.allaroundquery.AllAroundQueryDTO;
/*     */ import com.insigma.siis.local.module.civilmgmt.inforeg.AlterInfoDTO;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class AllAroundQueryBS
/*     */ {
/*     */   public List<AllAroundQueryDTO> takePerson(String filter) throws AppException {
/*  28 */     List<AllAroundQueryDTO> list = new ArrayList<AllAroundQueryDTO>();
/*  29 */     HBSession session = HBUtil.getHBSession();
/*  30 */     String sql = "select hkc1.aac001,hkc1.hkc001,ac01.aac003,ac01.aae135,hkc1.hkc009,hkc1.hkc013,hkc1.hkc010, hkc1.hkc014,hkc1.hkc176,hkc1.hkc178,hkc1.hkc177  from Hkc1 ,Ac01  where hkc1.aac001=ac01.aac001";
/*     */ 
/*     */ 
/*     */     
/*  34 */     List<Object[]> it = session.createSQLQuery(sql).list();
/*  35 */     for (Object[] obj : it) {
/*  36 */       if (obj != null) {
/*  37 */         AllAroundQueryDTO dto = new AllAroundQueryDTO();
/*  38 */         dto.setAac001(new Long(obj[0].toString()));
/*  39 */         dto.setHkc001(new Long(obj[1].toString()));
/*  40 */         dto.setAac003(obj[2].toString());
/*  41 */         list.add(dto);
/*     */       } 
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  49 */     return list;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public AlterInfoDTO checkFamilyInfo(Long hkc001) throws AppException {
/*  60 */     AlterInfoDTO dto = new AlterInfoDTO();
/*  61 */     HBSession sess = HBUtil.getHBSession();
/*  62 */     Hkc1 hkc1 = (Hkc1)sess.createQuery(
/*  63 */         "from Hkc1 where hkc001=" + hkc001 + " and aae100='1'")
/*  64 */       .uniqueResult();
/*  65 */     if (hkc1 == null) {
/*  66 */       throw new AppException("璇ヤ汉鍛樼殑鐢宠淇℃伅涓嶅瓨鍦紒");
/*     */     }
/*  68 */     BeanUtil.propertyCopy(hkc1, dto);
/*     */     
/*  70 */     Ac01 ac = (Ac01)sess.createQuery("from Ac01 where aac001=" + hkc1.getAac001()).uniqueResult();
/*  71 */     if (ac == null) {
/*  72 */       throw new AppException("浜哄憳鍩烘湰淇℃伅涓嶅瓨鍦紒");
/*     */     }
/*  74 */     dto.setAac003(ac.getAac003());
/*  75 */     dto.setAac004(ac.getAac004());
/*  76 */     dto.setAae135(ac.getAae135());
/*  77 */     dto.setAac006((String)ac.getAac006());
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  82 */     List<Hkc2> list_hkc2 = sess.createQuery(
/*  83 */         "from Hkc2 where hkc001=" + hkc001).list();
/*  84 */     List<HKC2DTO> list = new ArrayList<HKC2DTO>();
/*  85 */     if (list_hkc2 != null && list_hkc2.size() > 0) {
/*  86 */       for (Hkc2 hkc2 : list_hkc2) {
/*  87 */         HKC2DTO hkc2dto = new HKC2DTO();
/*  88 */         Ac01 ac01 = (Ac01)sess.createQuery(
/*  89 */             "from Ac01 where aac001=" + hkc2.getId().getAac001())
/*  90 */           .uniqueResult();
/*  91 */         if (ac01 == null) {
/*  92 */           throw new AppException("浜哄憳鍩烘湰淇℃伅涓嶅瓨鍦紒");
/*     */         }
/*  94 */         BeanUtil.propertyCopy(hkc2, hkc2dto);
/*  95 */         BeanUtil.propertyCopy(hkc2.getId(), hkc2dto);
/*  96 */         hkc2dto.setAac003(ac01.getAac003());
/*  97 */         hkc2dto.setAae135(ac01.getAae135());
/*  98 */         hkc2dto.setAac004(ac01.getAac004());
/*     */         
/* 100 */         hkc2dto.setAac006((String)ac01.getAac006());
/* 101 */         hkc2dto.setAge(Long.valueOf(Long.parseLong((String)hkc2.getHkc024())));
/* 102 */         list.add(hkc2dto);
/*     */       } 
/*     */     }
/* 105 */     dto.setHkc2Data(list);
/*     */ 
/*     */     
/* 108 */     Hkc3 hkc3 = (Hkc3)sess.createQuery(
/* 109 */         "from Hkc3 where hkc001=" + hkc1.getHkc001()).uniqueResult();
/* 110 */     if (hkc3 == null) {
/* 111 */       throw new AppException("瀹跺涵闄勫姞鏀跺叆淇℃伅涓嶅瓨鍦紒");
/*     */     }
/* 113 */     BeanUtil.propertyCopy(hkc3, dto);
/*     */ 
/*     */     
/* 116 */     Hkc8 hkc8 = (Hkc8)sess.createQuery("from Hkc8 where hkc001=" + hkc1.getHkc001()).uniqueResult();
/* 117 */     if (hkc8 != null) {
/* 118 */       BeanUtil.propertyCopy(hkc8, dto);
/*     */     }
/*     */     
/* 121 */     Hk46 hk46 = (Hk46)sess.createQuery("from Hk46 where hkc506 = '1' and hkc001=" + hkc1.getHkc001()).uniqueResult();
/* 122 */     if (hk46 != null) {
/* 123 */       dto.setHkc505(hk46.getHkc505());
/*     */     }
/*     */     
/* 126 */     return dto;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\civilmgmt\allaroundquery\AllAroundQueryBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
