/*     */ package WEB.com.insigma.siis.local.business.civilcheckmgmt.queryresults;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hk01;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hk02;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hk03;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hk05;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hk06;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hk09;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hk11;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hk12;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hk20;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hk40;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hk41;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hk42;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hk43;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hk44;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hk45;
/*     */ import com.insigma.siis.local.business.civilmgmt.inforeg.HKC2DTO;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.module.civilcheckmgmt.checkapply.HK11DTO;
/*     */ import com.insigma.siis.local.module.civilcheckmgmt.checkapply.HK12DTO;
/*     */ import com.insigma.siis.local.module.civilmgmt.inforegmodify.AlterInfoDTO;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class QueryResultsBS
/*     */ {
/*     */   public AlterInfoDTO checkPerson(Long aac001, Long hkc001) throws AppException {
/*  43 */     AlterInfoDTO dto = new AlterInfoDTO();
/*  44 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/*  46 */     Ac01 ac01_c = (Ac01)sess.createQuery("from Ac01 where aac001=" + aac001).uniqueResult();
/*  47 */     if (ac01_c == null) {
/*  48 */       throw new AppException("浜哄憳鍩烘湰淇℃伅涓嶅瓨鍦紒");
/*     */     }
/*  50 */     dto.setAac003(ac01_c.getAac003());
/*  51 */     dto.setAae135(ac01_c.getAae135());
/*  52 */     dto.setAac004(ac01_c.getAac004());
/*     */     
/*  54 */     Hk20 hk20 = (Hk20)sess.createQuery("from Hk20 where hkc001=" + hkc001).uniqueResult();
/*  55 */     if (hk20 == null) {
/*  56 */       throw new AppException("涓嶅瓨鍦ㄦ牳瀵圭敵璇蜂俊鎭紒");
/*     */     }
/*  58 */     BeanUtil.propertyCopy(hk20, dto);
/*     */ 
/*     */ 
/*     */     
/*  62 */     Hk01 hk01 = (Hk01)sess.createQuery("from Hk01 where hkc001=" + hkc001 + " and aae100='1'").uniqueResult();
/*  63 */     if (hk01 == null) {
/*  64 */       throw new AppException("璇ヤ汉鍛樼殑鐢宠淇℃伅涓嶅瓨鍦紒");
/*     */     }
/*  66 */     BeanUtil.propertyCopy(hk01, dto);
/*  67 */     List<Hk02> list_hkc2 = sess.createQuery("from Hk02 where hkc001=" + hk01.getHkc001()).list();
/*  68 */     List<HKC2DTO> list = new ArrayList<HKC2DTO>();
/*  69 */     if (list_hkc2 != null && list_hkc2.size() > 0) {
/*  70 */       for (Hk02 hkc2 : list_hkc2) {
/*  71 */         HKC2DTO hkc2dto = new HKC2DTO();
/*  72 */         Ac01 ac01 = (Ac01)sess.createQuery("from Ac01 where aac001=" + hkc2.getId().getAac001()).uniqueResult();
/*  73 */         if (ac01 == null) {
/*  74 */           throw new AppException("浜哄憳鍩烘湰淇℃伅涓嶅瓨鍦紒");
/*     */         }
/*  76 */         BeanUtil.propertyCopy(hkc2, hkc2dto);
/*  77 */         BeanUtil.propertyCopy(hkc2.getId(), hkc2dto);
/*  78 */         hkc2dto.setAac003(ac01.getAac003());
/*  79 */         hkc2dto.setAae135(ac01.getAae135());
/*  80 */         hkc2dto.setAac004(ac01.getAac004());
/*     */         
/*  82 */         hkc2dto.setAac006((String)ac01.getAac006());
/*  83 */         hkc2dto.setAge(Long.valueOf(Long.parseLong((String)hkc2.getHkc024())));
/*  84 */         list.add(hkc2dto);
/*     */       } 
/*     */     }
/*  87 */     dto.setHkc2Data(list);
/*     */     
/*  89 */     List<Hk11> list_hk11 = sess.createQuery("from Hk11 where hkc001=" + hk01.getHkc001()).list();
/*  90 */     List<HK11DTO> list_hk11dto = new ArrayList<HK11DTO>();
/*  91 */     if (list_hk11 != null && list_hk11.size() > 0) {
/*  92 */       for (Hk11 hk11 : list_hk11) {
/*  93 */         HK11DTO hk11dto = new HK11DTO();
/*  94 */         BeanUtil.propertyCopy(hk11, hk11dto);
/*  95 */         list_hk11dto.add(hk11dto);
/*     */       } 
/*     */     }
/*  98 */     dto.setHk11Data(list_hk11dto);
/*     */     
/* 100 */     List<Hk12> list_hk12 = sess.createQuery("from Hk12 where hkc001=" + hk01.getHkc001()).list();
/* 101 */     List<HK12DTO> list_hk12dto = new ArrayList<HK12DTO>();
/* 102 */     if (list_hk12 != null && list_hk12.size() > 0) {
/* 103 */       for (Hk12 hk12 : list_hk12) {
/* 104 */         HK12DTO hk12dto = new HK12DTO();
/* 105 */         BeanUtil.propertyCopy(hk12, hk12dto);
/* 106 */         list_hk12dto.add(hk12dto);
/*     */       } 
/*     */     }
/* 109 */     dto.setHk12Data(list_hk12dto);
/*     */     
/* 111 */     Hk03 hk03 = (Hk03)sess.createQuery("from Hk03 where hkc001=" + hk01.getHkc001()).uniqueResult();
/* 112 */     if (hk03 == null) {
/* 113 */       throw new AppException("瀹跺涵闄勫姞鏀跺叆淇℃伅涓嶅瓨鍦紒");
/*     */     }
/* 115 */     BeanUtil.propertyCopy(hk03, dto);
/*     */     
/* 117 */     Hk09 hk09 = (Hk09)sess.createQuery("from Hk09 where hkc001=" + hk01.getHkc001()).uniqueResult();
/* 118 */     BeanUtil.propertyCopy(hk09, dto);
/* 119 */     return dto;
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
/*     */   public AlterInfoDTO checkPersonHD(Long hkc001) throws AppException {
/* 131 */     AlterInfoDTO dto = new AlterInfoDTO();
/* 132 */     String message = "";
/* 133 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/* 135 */     Hk40 hk40 = (Hk40)sess.createQuery("from Hk40 where hkc001=" + hkc001 + " and aae100='1'").uniqueResult();
/* 136 */     if (hk40 == null) {
/* 137 */       message = "浜哄憳涓嶅瓨鍦ㄤ綆淇濆緟閬囧熀纭€淇℃伅锛?;
/*     */     } else {
/* 139 */       Ac01 ac01_h = (Ac01)sess.createQuery("from Ac01 where aac001=" + hk40.getAac001()).uniqueResult();
/* 140 */       if (ac01_h == null) {
/* 141 */         throw new AppException("浜哄憳鍩烘湰淇℃伅涓嶅瓨鍦紒");
/*     */       }
/* 143 */       BeanUtil.propertyCopy(hk40, dto);
/*     */ 
/*     */       
/* 146 */       dto.setAac003(ac01_h.getAac003());
/* 147 */       dto.setAae135(ac01_h.getAae135());
/* 148 */       dto.setAac004(ac01_h.getAac004());
/* 149 */       dto.setAac006((String)ac01_h.getAac006());
/*     */ 
/*     */ 
/*     */       
/* 153 */       List<Hk41> list_hk41 = sess.createQuery("from Hk41 where hkc001=" + hkc001).list();
/* 154 */       List<HKC2DTO> list = new ArrayList<HKC2DTO>();
/* 155 */       if (list_hk41 != null && list_hk41.size() > 0) {
/* 156 */         for (Hk41 hk41 : list_hk41) {
/* 157 */           HKC2DTO hk02dto = new HKC2DTO();
/* 158 */           Ac01 ac01 = (Ac01)sess.createQuery("from Ac01 where aac001=" + hk41.getId().getAac001()).uniqueResult();
/* 159 */           if (ac01 == null) {
/* 160 */             throw new AppException("浜哄憳鍩烘湰淇℃伅涓嶅瓨鍦紒");
/*     */           }
/* 162 */           BeanUtil.propertyCopy(hk41, hk02dto);
/* 163 */           BeanUtil.propertyCopy(hk41.getId(), hk02dto);
/* 164 */           hk02dto.setAac003(ac01.getAac003());
/* 165 */           hk02dto.setAae135(ac01.getAae135());
/* 166 */           hk02dto.setAac004(ac01.getAac004());
/* 167 */           hk02dto.setAac011(ac01.getAac011());
/* 168 */           hk02dto.setAac006((String)ac01.getAac006());
/* 169 */           hk02dto.setAge(Long.valueOf(Long.parseLong((String)hk41.getHkc024())));
/*     */           
/* 171 */           list.add(hk02dto);
/*     */         } 
/*     */       }
/* 174 */       dto.setHkc2Data(list);
/*     */       
/* 176 */       List<Hk44> list_hk44 = sess.createQuery("from Hk44 where hkc001=" + hk40.getHkc001()).list();
/* 177 */       List<HK11DTO> list_hk11dto = new ArrayList<HK11DTO>();
/* 178 */       if (list_hk44 != null && list_hk44.size() > 0) {
/* 179 */         for (Hk44 hk44 : list_hk44) {
/* 180 */           HK11DTO hk11dto = new HK11DTO();
/* 181 */           BeanUtil.propertyCopy(hk44, hk11dto);
/* 182 */           list_hk11dto.add(hk11dto);
/*     */         } 
/*     */       }
/* 185 */       dto.setHk11Data(list_hk11dto);
/*     */       
/* 187 */       List<Hk45> list_hk45 = sess.createQuery("from Hk45 where hkc001=" + hk40.getHkc001()).list();
/* 188 */       List<HK12DTO> list_hk12dto = new ArrayList<HK12DTO>();
/* 189 */       if (list_hk45 != null && list_hk45.size() > 0) {
/* 190 */         for (Hk45 hk45 : list_hk45) {
/* 191 */           HK12DTO hk12dto = new HK12DTO();
/* 192 */           BeanUtil.propertyCopy(hk45, hk12dto);
/* 193 */           list_hk12dto.add(hk12dto);
/*     */         } 
/*     */       }
/* 196 */       dto.setHk12Data(list_hk12dto);
/*     */       
/* 198 */       Hk42 hk42 = (Hk42)sess.createQuery("from Hk42 where hkc001=" + hkc001).uniqueResult();
/* 199 */       if (hk42 != null) {
/* 200 */         BeanUtil.propertyCopy(hk42, dto);
/*     */       }
/*     */ 
/*     */       
/* 204 */       Hk43 hk43 = (Hk43)sess.createQuery("from Hk43 where hkc001=" + hkc001).uniqueResult();
/* 205 */       if (hk43 != null) {
/* 206 */         BeanUtil.propertyCopy(hk43, dto);
/*     */       }
/*     */ 
/*     */       
/* 210 */       Hk05 hk05 = (Hk05)sess.createQuery("from Hk05 where hkc001=" + hkc001).uniqueResult();
/* 211 */       if (hk05 == null) {
/* 212 */         throw new AppException("璇ヤ汉鍛樹笉瀛樺湪姘戜富璇勮淇℃伅锛?);
/*     */       }
/* 214 */       BeanUtil.propertyCopy(hk05, dto);
/* 215 */       Hk06 hk06 = (Hk06)sess.createQuery("from Hk06 where hkc001=" + hkc001 + " and aae100='1'").uniqueResult();
/* 216 */       if (hk06 != null) {
/* 217 */         BeanUtil.propertyCopy(hk06, dto);
/*     */       }
/* 219 */       dto.setHkc078_z(SysUtil.getCacheCurrentUser().getUser().getOperatorname());
/* 220 */       dto.setHkc079_z(DateUtil.formatDate(HBUtil.getSysdate()));
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 226 */     dto.setMessage(message);
/* 227 */     return dto;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\civilcheckmgmt\queryresults\QueryResultsBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
