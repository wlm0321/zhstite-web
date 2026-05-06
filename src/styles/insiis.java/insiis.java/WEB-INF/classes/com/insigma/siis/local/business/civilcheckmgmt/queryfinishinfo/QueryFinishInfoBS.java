/*     */ package WEB.com.insigma.siis.local.business.civilcheckmgmt.queryfinishinfo;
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
/*     */ public class QueryFinishInfoBS
/*     */ {
/*     */   public AlterInfoDTO checkPerson(Long aac001, Long hkc001) throws AppException {
/*  42 */     AlterInfoDTO dto = new AlterInfoDTO();
/*  43 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/*  45 */     Ac01 ac01_c = (Ac01)sess.createQuery("from Ac01 where aac001=" + aac001).uniqueResult();
/*  46 */     if (ac01_c == null) {
/*  47 */       throw new AppException("浜哄憳鍩烘湰淇℃伅涓嶅瓨鍦紒");
/*     */     }
/*  49 */     dto.setAac003(ac01_c.getAac003());
/*  50 */     dto.setAae135(ac01_c.getAae135());
/*  51 */     dto.setAac004(ac01_c.getAac004());
/*     */     
/*  53 */     Hk20 hk20 = (Hk20)sess.createQuery("from Hk20 where hkc001=" + hkc001).uniqueResult();
/*  54 */     if (hk20 == null) {
/*  55 */       throw new AppException("涓嶅瓨鍦ㄦ牳瀵圭敵璇蜂俊鎭紒");
/*     */     }
/*  57 */     BeanUtil.propertyCopy(hk20, dto);
/*     */ 
/*     */ 
/*     */     
/*  61 */     Hk01 hk01 = (Hk01)sess.createQuery("from Hk01 where hkc001=" + hkc001 + " and aae100='1' and hkc142='0'").uniqueResult();
/*  62 */     if (hk01 == null) {
/*  63 */       throw new AppException("璇ヤ汉鍛樼殑鐢宠淇℃伅涓嶅瓨鍦紒");
/*     */     }
/*  65 */     BeanUtil.propertyCopy(hk01, dto);
/*  66 */     List<Hk02> list_hkc2 = sess.createQuery("from Hk02 where hkc001=" + hk01.getHkc001()).list();
/*  67 */     List<HKC2DTO> list = new ArrayList<HKC2DTO>();
/*  68 */     if (list_hkc2 != null && list_hkc2.size() > 0) {
/*  69 */       for (Hk02 hkc2 : list_hkc2) {
/*  70 */         HKC2DTO hkc2dto = new HKC2DTO();
/*  71 */         Ac01 ac01 = (Ac01)sess.createQuery("from Ac01 where aac001=" + hkc2.getId().getAac001()).uniqueResult();
/*  72 */         if (ac01 == null) {
/*  73 */           throw new AppException("浜哄憳鍩烘湰淇℃伅涓嶅瓨鍦紒");
/*     */         }
/*  75 */         BeanUtil.propertyCopy(hkc2, hkc2dto);
/*  76 */         BeanUtil.propertyCopy(hkc2.getId(), hkc2dto);
/*  77 */         hkc2dto.setAac003(ac01.getAac003());
/*  78 */         hkc2dto.setAae135(ac01.getAae135());
/*  79 */         hkc2dto.setAac004(ac01.getAac004());
/*     */         
/*  81 */         hkc2dto.setAac006((String)ac01.getAac006());
/*  82 */         hkc2dto.setAge(Long.valueOf(Long.parseLong((String)hkc2.getHkc024())));
/*  83 */         list.add(hkc2dto);
/*     */       } 
/*     */     }
/*  86 */     dto.setHkc2Data(list);
/*     */     
/*  88 */     List<Hk11> list_hk11 = sess.createQuery("from Hk11 where hkc001=" + hk01.getHkc001()).list();
/*  89 */     List<HK11DTO> list_hk11dto = new ArrayList<HK11DTO>();
/*  90 */     if (list_hk11 != null && list_hk11.size() > 0) {
/*  91 */       for (Hk11 hk11 : list_hk11) {
/*  92 */         HK11DTO hk11dto = new HK11DTO();
/*  93 */         BeanUtil.propertyCopy(hk11, hk11dto);
/*  94 */         list_hk11dto.add(hk11dto);
/*     */       } 
/*     */     }
/*  97 */     dto.setHk11Data(list_hk11dto);
/*     */     
/*  99 */     List<Hk12> list_hk12 = sess.createQuery("from Hk12 where hkc001=" + hk01.getHkc001()).list();
/* 100 */     List<HK12DTO> list_hk12dto = new ArrayList<HK12DTO>();
/* 101 */     if (list_hk12 != null && list_hk12.size() > 0) {
/* 102 */       for (Hk12 hk12 : list_hk12) {
/* 103 */         HK12DTO hk12dto = new HK12DTO();
/* 104 */         BeanUtil.propertyCopy(hk12, hk12dto);
/* 105 */         list_hk12dto.add(hk12dto);
/*     */       } 
/*     */     }
/* 108 */     dto.setHk12Data(list_hk12dto);
/*     */     
/* 110 */     Hk03 hk03 = (Hk03)sess.createQuery("from Hk03 where hkc001=" + hk01.getHkc001()).uniqueResult();
/* 111 */     if (hk03 == null) {
/* 112 */       throw new AppException("瀹跺涵闄勫姞鏀跺叆淇℃伅涓嶅瓨鍦紒");
/*     */     }
/* 114 */     BeanUtil.propertyCopy(hk03, dto);
/*     */     
/* 116 */     Hk09 hk09 = (Hk09)sess.createQuery("from Hk09 where hkc001=" + hk01.getHkc001()).uniqueResult();
/* 117 */     BeanUtil.propertyCopy(hk09, dto);
/* 118 */     return dto;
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
/* 130 */     AlterInfoDTO dto = new AlterInfoDTO();
/* 131 */     String message = "";
/* 132 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/* 134 */     Hk40 hk40 = (Hk40)sess.createQuery("from Hk40 where hkc001=" + hkc001 + " and aae100='1'").uniqueResult();
/* 135 */     if (hk40 == null) {
/* 136 */       message = "浜哄憳涓嶅瓨鍦ㄤ綆淇濆緟閬囧熀纭€淇℃伅锛?;
/*     */     } else {
/* 138 */       Ac01 ac01_h = (Ac01)sess.createQuery("from Ac01 where aac001=" + hk40.getAac001()).uniqueResult();
/* 139 */       if (ac01_h == null) {
/* 140 */         throw new AppException("浜哄憳鍩烘湰淇℃伅涓嶅瓨鍦紒");
/*     */       }
/* 142 */       BeanUtil.propertyCopy(hk40, dto);
/*     */ 
/*     */       
/* 145 */       dto.setAac003(ac01_h.getAac003());
/* 146 */       dto.setAae135(ac01_h.getAae135());
/* 147 */       dto.setAac004(ac01_h.getAac004());
/* 148 */       dto.setAac006((String)ac01_h.getAac006());
/*     */ 
/*     */ 
/*     */       
/* 152 */       List<Hk41> list_hk41 = sess.createQuery("from Hk41 where hkc001=" + hkc001).list();
/* 153 */       List<HKC2DTO> list = new ArrayList<HKC2DTO>();
/* 154 */       if (list_hk41 != null && list_hk41.size() > 0) {
/* 155 */         for (Hk41 hk41 : list_hk41) {
/* 156 */           HKC2DTO hk02dto = new HKC2DTO();
/* 157 */           Ac01 ac01 = (Ac01)sess.createQuery("from Ac01 where aac001=" + hk41.getId().getAac001()).uniqueResult();
/* 158 */           if (ac01 == null) {
/* 159 */             throw new AppException("浜哄憳鍩烘湰淇℃伅涓嶅瓨鍦紒");
/*     */           }
/* 161 */           BeanUtil.propertyCopy(hk41, hk02dto);
/* 162 */           BeanUtil.propertyCopy(hk41.getId(), hk02dto);
/* 163 */           hk02dto.setAac003(ac01.getAac003());
/* 164 */           hk02dto.setAae135(ac01.getAae135());
/* 165 */           hk02dto.setAac004(ac01.getAac004());
/* 166 */           hk02dto.setAac011(ac01.getAac011());
/* 167 */           hk02dto.setAac006((String)ac01.getAac006());
/* 168 */           hk02dto.setAge(Long.valueOf(Long.parseLong((String)hk41.getHkc024())));
/*     */           
/* 170 */           list.add(hk02dto);
/*     */         } 
/*     */       }
/* 173 */       dto.setHkc2Data(list);
/*     */       
/* 175 */       List<Hk44> list_hk44 = sess.createQuery("from Hk44 where hkc001=" + hk40.getHkc001()).list();
/* 176 */       List<HK11DTO> list_hk11dto = new ArrayList<HK11DTO>();
/* 177 */       if (list_hk44 != null && list_hk44.size() > 0) {
/* 178 */         for (Hk44 hk44 : list_hk44) {
/* 179 */           HK11DTO hk11dto = new HK11DTO();
/* 180 */           BeanUtil.propertyCopy(hk44, hk11dto);
/* 181 */           list_hk11dto.add(hk11dto);
/*     */         } 
/*     */       }
/* 184 */       dto.setHk11Data(list_hk11dto);
/*     */       
/* 186 */       List<Hk45> list_hk45 = sess.createQuery("from Hk45 where hkc001=" + hk40.getHkc001()).list();
/* 187 */       List<HK12DTO> list_hk12dto = new ArrayList<HK12DTO>();
/* 188 */       if (list_hk45 != null && list_hk45.size() > 0) {
/* 189 */         for (Hk45 hk45 : list_hk45) {
/* 190 */           HK12DTO hk12dto = new HK12DTO();
/* 191 */           BeanUtil.propertyCopy(hk45, hk12dto);
/* 192 */           list_hk12dto.add(hk12dto);
/*     */         } 
/*     */       }
/* 195 */       dto.setHk12Data(list_hk12dto);
/*     */       
/* 197 */       Hk42 hk42 = (Hk42)sess.createQuery("from Hk42 where hkc001=" + hkc001).uniqueResult();
/* 198 */       if (hk42 != null) {
/* 199 */         BeanUtil.propertyCopy(hk42, dto);
/*     */       }
/*     */ 
/*     */       
/* 203 */       Hk43 hk43 = (Hk43)sess.createQuery("from Hk43 where hkc001=" + hkc001).uniqueResult();
/* 204 */       if (hk43 != null) {
/* 205 */         BeanUtil.propertyCopy(hk43, dto);
/*     */       }
/*     */ 
/*     */       
/* 209 */       Hk05 hk05 = (Hk05)sess.createQuery("from Hk05 where hkc001=" + hkc001).uniqueResult();
/* 210 */       if (hk05 == null) {
/* 211 */         throw new AppException("璇ヤ汉鍛樹笉瀛樺湪姘戜富璇勮淇℃伅锛?);
/*     */       }
/* 213 */       BeanUtil.propertyCopy(hk05, dto);
/* 214 */       Hk06 hk06 = (Hk06)sess.createQuery("from Hk06 where hkc001=" + hkc001 + " and aae100='1'").uniqueResult();
/* 215 */       if (hk06 != null) {
/* 216 */         BeanUtil.propertyCopy(hk06, dto);
/*     */       }
/* 218 */       dto.setHkc078_z(SysUtil.getCacheCurrentUser().getUser().getOperatorname());
/* 219 */       dto.setHkc079_z(DateUtil.formatDate(HBUtil.getSysdate()));
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 225 */     dto.setMessage(message);
/* 226 */     return dto;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\civilcheckmgmt\queryfinishinfo\QueryFinishInfoBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
