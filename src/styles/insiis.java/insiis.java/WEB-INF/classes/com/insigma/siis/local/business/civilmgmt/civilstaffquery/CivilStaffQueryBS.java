/*     */ package WEB.com.insigma.siis.local.business.civilmgmt.civilstaffquery;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.comm.entity.Aa10;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hkc1;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hkc2;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hkc3;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hkc8;
/*     */ import com.insigma.siis.local.business.civilmgmt.inforeg.HKC2DTO;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.module.civilmgmt.civilstaffquery.CivilStaffQueryDTO;
/*     */ import com.insigma.siis.local.module.civilmgmt.inforeg.AlterInfoDTO;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class CivilStaffQueryBS
/*     */ {
/*     */   public List<Aa10> takeUserAreaList(String userid) throws AppException {
/*  24 */     List<Aa10> list = new ArrayList<Aa10>();
/*  25 */     HBSession session = HBUtil.getHBSession();
/*  26 */     String sql = "select distinct t.aaa100,t.aaa102 from (select * from aa10 where aaa100 In ('AAB301', 'EAB009', 'EAB030') and aae100 = '1') t start with t.aaa102 In (Select areaid From Sysuserarearef Where userid = '" + 
/*     */ 
/*     */       
/*  29 */       userid + "') connect by  t.aaa102 =PRIOR  t.aaa105";
/*  30 */     List<Object[]> it = session.createSQLQuery(sql).list();
/*  31 */     for (Object[] obj : it) {
/*  32 */       if (obj != null) {
/*  33 */         Aa10 aa10 = new Aa10();
/*  34 */         if (obj[0] != null) aa10.setAaa100(obj[0].toString()); 
/*  35 */         if (obj[1] != null) aa10.setAaa102(obj[1].toString());
/*     */ 
/*     */ 
/*     */ 
/*     */         
/*  40 */         list.add(aa10);
/*     */       } 
/*     */     } 
/*  43 */     return list;
/*     */   }
/*     */ 
/*     */   
/*     */   public List<Aa10> takeElements(String aaa100, String aaa105) throws AppException {
/*  48 */     List<Aa10> list = new ArrayList<Aa10>();
/*  49 */     HBSession session = HBUtil.getHBSession();
/*  50 */     String sql = "select aaa100,aaa102,aaa103,aaa105,aae100,aaa104 from aa10 where aae100='1' and aaa100='" + aaa100 + "'";
/*  51 */     if (!aaa105.equals(null) && !aaa105.equals("")) {
/*  52 */       sql = String.valueOf(sql) + " and aaa105='" + aaa105 + "'";
/*     */     }
/*  54 */     List<Object[]> it = session.createSQLQuery(sql).list();
/*  55 */     for (Object[] obj : it) {
/*  56 */       if (obj != null) {
/*  57 */         Aa10 aa10 = new Aa10();
/*  58 */         if (obj[0] != null) aa10.setAaa100(obj[0].toString()); 
/*  59 */         if (obj[1] != null) aa10.setAaa102(obj[1].toString()); 
/*  60 */         if (obj[2] != null) aa10.setAaa103(obj[2].toString()); 
/*  61 */         if (obj[3] != null) aa10.setAaa105(obj[3].toString()); 
/*  62 */         if (obj[4] != null) aa10.setAae100(obj[4].toString()); 
/*  63 */         if (obj[5] != null) aa10.setAaa104(obj[5].toString()); 
/*  64 */         list.add(aa10);
/*     */       } 
/*     */     } 
/*  67 */     return list;
/*     */   }
/*     */ 
/*     */   
/*     */   public List<CivilStaffQueryDTO> takePerson(String filter) throws AppException {
/*  72 */     List<CivilStaffQueryDTO> list = new ArrayList<CivilStaffQueryDTO>();
/*  73 */     HBSession session = HBUtil.getHBSession();
/*  74 */     String sql = "select hkc1.aac001,hkc1.hkc001,ac01.aac003,ac01.aae135,hkc1.hkc009,hkc1.hkc013,hkc1.hkc010, hkc1.hkc014,hkc1.hkc176,hkc1.hkc178,hkc1.hkc177  from Hkc1 ,Ac01  where hkc1.aac001=ac01.aac001";
/*     */ 
/*     */ 
/*     */     
/*  78 */     List<Object[]> it = session.createSQLQuery(sql).list();
/*  79 */     for (Object[] obj : it) {
/*  80 */       if (obj != null) {
/*  81 */         CivilStaffQueryDTO dto = new CivilStaffQueryDTO();
/*  82 */         dto.setAac001(new Long(obj[0].toString()));
/*  83 */         dto.setHkc001(new Long(obj[1].toString()));
/*  84 */         dto.setAac003(obj[2].toString());
/*  85 */         list.add(dto);
/*     */       } 
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  93 */     return list;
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
/* 104 */     AlterInfoDTO dto = new AlterInfoDTO();
/* 105 */     HBSession sess = HBUtil.getHBSession();
/* 106 */     Hkc1 hkc1 = (Hkc1)sess.createQuery(
/* 107 */         "from Hkc1 where hkc001=" + hkc001 + " and aae100='1'")
/* 108 */       .uniqueResult();
/* 109 */     if (hkc1 == null) {
/* 110 */       throw new AppException("璇ヤ汉鍛樼殑鐢宠淇℃伅涓嶅瓨鍦紒");
/*     */     }
/* 112 */     BeanUtil.propertyCopy(hkc1, dto);
/*     */     
/* 114 */     Ac01 ac = (Ac01)sess.createQuery("from Ac01 where aac001=" + hkc1.getAac001()).uniqueResult();
/* 115 */     if (ac == null) {
/* 116 */       throw new AppException("浜哄憳鍩烘湰淇℃伅涓嶅瓨鍦紒");
/*     */     }
/* 118 */     dto.setAac003(ac.getAac003());
/* 119 */     dto.setAac004(ac.getAac004());
/* 120 */     dto.setAae135(ac.getAae135());
/* 121 */     dto.setAac006((String)ac.getAac006());
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 126 */     List<Hkc2> list_hkc2 = sess.createQuery(
/* 127 */         "from Hkc2 where hkc001=" + hkc001).list();
/* 128 */     List<HKC2DTO> list = new ArrayList<HKC2DTO>();
/* 129 */     if (list_hkc2 != null && list_hkc2.size() > 0) {
/* 130 */       for (Hkc2 hkc2 : list_hkc2) {
/* 131 */         HKC2DTO hkc2dto = new HKC2DTO();
/* 132 */         Ac01 ac01 = (Ac01)sess.createQuery(
/* 133 */             "from Ac01 where aac001=" + hkc2.getId().getAac001())
/* 134 */           .uniqueResult();
/* 135 */         if (ac01 == null) {
/* 136 */           throw new AppException("浜哄憳鍩烘湰淇℃伅涓嶅瓨鍦紒");
/*     */         }
/* 138 */         BeanUtil.propertyCopy(hkc2, hkc2dto);
/* 139 */         BeanUtil.propertyCopy(hkc2.getId(), hkc2dto);
/* 140 */         hkc2dto.setAac003(ac01.getAac003());
/* 141 */         hkc2dto.setAae135(ac01.getAae135());
/* 142 */         hkc2dto.setAac004(ac01.getAac004());
/*     */         
/* 144 */         hkc2dto.setAac006((String)ac01.getAac006());
/* 145 */         hkc2dto.setAge(Long.valueOf(Long.parseLong((String)hkc2.getHkc024())));
/* 146 */         list.add(hkc2dto);
/*     */       } 
/*     */     }
/* 149 */     dto.setHkc2Data(list);
/*     */ 
/*     */     
/* 152 */     Hkc3 hkc3 = (Hkc3)sess.createQuery(
/* 153 */         "from Hkc3 where hkc001=" + hkc1.getHkc001()).uniqueResult();
/* 154 */     if (hkc3 == null) {
/* 155 */       throw new AppException("瀹跺涵闄勫姞鏀跺叆淇℃伅涓嶅瓨鍦紒");
/*     */     }
/* 157 */     BeanUtil.propertyCopy(hkc3, dto);
/*     */ 
/*     */     
/* 160 */     Hkc8 hkc8 = (Hkc8)sess.createQuery("from Hkc8 where hkc001=" + hkc1.getHkc001()).uniqueResult();
/* 161 */     if (hkc8 != null) {
/* 162 */       BeanUtil.propertyCopy(hkc8, dto);
/*     */     }
/*     */     
/* 165 */     return dto;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\civilmgmt\civilstaffquery\CivilStaffQueryBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
