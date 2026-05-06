/*     */ package WEB.com.insigma.siis.local.business.civilcheckmgmt.producereport;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.civilmgmt.bs.CivilUtil;
/*     */ import com.insigma.siis.local.business.civilmgmt.bs.HK25DTO;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hk01;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hk05;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hk06;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hk07;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hk10;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hk40;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hk42;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.module.civilcheckmgmt.producereport.ProduceReportFormDTO;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ProduceReportBS
/*     */ {
/*     */   public List<HK25DTO> takeInfo(Long aac001) throws AppException {
/*  36 */     HK25DTO dto = new HK25DTO();
/*  37 */     dto.setFunctionid("'60cba30300e5b6e349e2323250338189'");
/*     */ 
/*     */     
/*  40 */     String filter = " and exists(select 1 from Hk08 where hkc001=a.hkc001 and aae100='1' and hkc053='1' and a.opseno=opseno) and exists(select 1 from Hkc4 where hkc001=a.hkc001 and hkc051='H10005' and hkc184='1')  and not exists(select 1 from Hk10 where hkc001=a.hkc001 and aae100='1')";
/*     */ 
/*     */ 
/*     */     
/*  44 */     filter = String.valueOf(filter) + " and a.aae011 in (select username from sysuser where userid in(" + (new CivilUtil()).filterArea() + ")) ";
/*     */     
/*  46 */     return (new CivilUtil()).takeHK20(dto, filter);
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
/*     */   public ProduceReportFormDTO checkPerson(Long hkc001) throws AppException {
/*  58 */     ProduceReportFormDTO dto = new ProduceReportFormDTO();
/*  59 */     String message = "";
/*  60 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/*  62 */     Hk40 hk40 = (Hk40)sess.createQuery("from Hk40 where hkc001=" + hkc001 + " and aae100='1'").uniqueResult();
/*  63 */     if (hk40 == null) {
/*  64 */       message = "浜哄憳涓嶅瓨鍦ㄤ綆淇濆緟閬囧熀纭€淇℃伅锛?;
/*     */     } else {
/*  66 */       Ac01 ac01_h = (Ac01)sess.createQuery("from Ac01 where aac001=" + hk40.getAac001()).uniqueResult();
/*  67 */       if (ac01_h == null) {
/*  68 */         throw new AppException("浜哄憳鍩烘湰淇℃伅涓嶅瓨鍦紒");
/*     */       }
/*  70 */       BeanUtil.propertyCopy(hk40, dto);
/*     */ 
/*     */       
/*  73 */       dto.setAac003(ac01_h.getAac003());
/*  74 */       dto.setAae135(ac01_h.getAae135());
/*     */ 
/*     */ 
/*     */       
/*  78 */       Hk42 hk42 = (Hk42)sess.createQuery("from Hk42 where hkc001=" + hkc001).uniqueResult();
/*  79 */       if (hk42 != null) {
/*  80 */         BeanUtil.propertyCopy(hk42, dto);
/*     */       }
/*     */ 
/*     */       
/*  84 */       Hk05 hk05 = (Hk05)sess.createQuery("from Hk05 where hkc001=" + hkc001).uniqueResult();
/*  85 */       if (hk05 == null) {
/*  86 */         throw new AppException("璇ヤ汉鍛樹笉瀛樺湪姘戜富璇勮淇℃伅锛?);
/*     */       }
/*  88 */       BeanUtil.propertyCopy(hk05, dto);
/*     */       
/*  90 */       Hk06 hk06 = (Hk06)sess.createQuery("from Hk06 where hkc001=" + hkc001 + " and aae100='1'").uniqueResult();
/*  91 */       if (hk06 == null) {
/*  92 */         throw new AppException("璇ヤ汉鍛樹笉瀛樺湪鏉戞牳瀵逛俊鎭紒");
/*     */       }
/*  94 */       BeanUtil.propertyCopy(hk06, dto);
/*     */       
/*  96 */       Hk07 hk07 = (Hk07)sess.createQuery("from Hk07 where hkc001=" + hkc001 + " and aae100='1'").uniqueResult();
/*  97 */       if (hk07 == null) {
/*  98 */         throw new AppException("璇ヤ汉鍛樹笉瀛樺湪闀囪閬撳鏍镐俊鎭紒");
/*     */       }
/*     */     } 
/*     */ 
/*     */     
/* 103 */     dto.setMessage(message);
/* 104 */     return dto;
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
/*     */   public void save(ProduceReportFormDTO dto) throws AppException {
/* 117 */     HBSession sess = HBUtil.getHBSession();
/*     */ 
/*     */     
/* 120 */     CivilUtil cu = new CivilUtil();
/*     */ 
/*     */ 
/*     */     
/* 124 */     dto.setAae100("1");
/*     */ 
/*     */ 
/*     */     
/* 128 */     Hk10 hk10 = new Hk10();
/* 129 */     dto.setHkc300(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_HKC300"))));
/* 130 */     dto.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 131 */     dto.setAae217(HBUtil.getSysdate());
/* 132 */     BeanUtil.propertyCopy(dto, hk10);
/* 133 */     sess.save(hk10);
/*     */ 
/*     */     
/* 136 */     Hk01 hk01 = (Hk01)sess.createQuery("from Hk01 where hkc001=" + dto.getHkc001()).uniqueResult();
/* 137 */     if (hk01 == null) {
/* 138 */       throw new AppException("璇ヤ汉鍛樹笉瀛樺湪鐢宠淇℃伅锛?);
/*     */     }
/* 140 */     hk01.setAae100("2");
/* 141 */     sess.update(hk01);
/*     */     
/* 143 */     HK25DTO dto1 = new HK25DTO();
/* 144 */     dto1.setHkc001(dto.getHkc001());
/* 145 */     dto1.setAac001(dto.getAac001());
/*     */ 
/*     */     
/* 148 */     cu.saveHK25(dto1);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\civilcheckmgmt\producereport\ProduceReportBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
