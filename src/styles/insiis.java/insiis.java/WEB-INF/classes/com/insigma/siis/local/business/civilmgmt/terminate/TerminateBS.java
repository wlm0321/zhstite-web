/*     */ package WEB.com.insigma.siis.local.business.civilmgmt.terminate;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac60;
/*     */ import com.insigma.siis.local.business.civilmgmt.bs.CivilUtil;
/*     */ import com.insigma.siis.local.business.civilmgmt.bs.HK25DTO;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hk25;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hkc1;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hkc8;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hkc9;
/*     */ import com.insigma.siis.local.business.civilmgmt.inforeg.personInfoDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.module.civilmgmt.inforeg.AlterInfoDTO;
/*     */ import com.insigma.siis.local.module.civilmgmt.terminate.TerminateDTO;
/*     */ import com.insigma.siis.local.util.DateUtil;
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
/*     */ public class TerminateBS
/*     */ {
/*     */   public personInfoDTO checkPerson(String aac001) throws AppException {
/*  33 */     personInfoDTO dto = new personInfoDTO();
/*  34 */     HBSession sess = HBUtil.getHBSession();
/*  35 */     List<Hkc1> list_hkc1 = sess.createQuery("from Hkc1 where aac001=" + aac001 + " and aae100='1' and hkc009 in('1','2')").list();
/*  36 */     if (list_hkc1 != null && list_hkc1.size() > 1)
/*  37 */       throw new AppException("璇ヤ汉鍛樺瓨鍦ㄥ鏉℃湁鏁堢殑浣庝繚鐢宠淇℃伅锛?); 
/*  38 */     if (list_hkc1 != null && list_hkc1.size() == 1) {
/*  39 */       dto.setMessage("鏄惁淇敼鍏朵綆淇濈敵璇风櫥璁颁俊鎭紒");
/*     */     }
/*  41 */     Ac60 ac60 = (Ac60)sess.createQuery("from Ac60 where aac001=" + aac001 + " and eae003='80' and aae116='0'").uniqueResult();
/*  42 */     if (ac60 == null) {
/*  43 */       throw new AppException("璇ヤ汉鍛樹笉瀛樺湪浣庝繚寰呴亣姝ｅ父鍙戞斁璁板綍锛?);
/*     */     }
/*  45 */     Ac01 ac01 = (Ac01)sess.createQuery("from Ac01 where aac001=" + aac001).uniqueResult();
/*  46 */     if (ac01 == null) {
/*  47 */       throw new AppException("浜哄憳鍩烘湰淇℃伅涓嶅瓨鍦紒");
/*     */     }
/*  49 */     Hk25 hk25 = (Hk25)sess.createQuery("from  Hk25 where aac001=" + aac001 + " and hkc312='1' and hkc313='0' and hkc314='1'").uniqueResult();
/*  50 */     if (hk25 != null) {
/*  51 */       throw new AppException("璇ヤ汉鍛樺瓨鍦ㄨ繕鏈鏍哥殑<" + hk25.getTitle() + ">淇℃伅锛?);
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  57 */     BeanUtil.propertyCopy(ac01, dto);
/*  58 */     dto.setHkc078(SysUtil.getCacheCurrentUser().getUser().getOperatorname());
/*  59 */     dto.setHkc079(DateUtil.formatDate(HBUtil.getSysdate()));
/*  60 */     return dto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public AlterInfoDTO takeInfo(String aac001) throws AppException {
/*  71 */     AlterInfoDTO dto = new AlterInfoDTO();
/*  72 */     HBSession sess = HBUtil.getHBSession();
/*  73 */     Hkc1 hkc1 = (Hkc1)sess.createQuery("from Hkc1 where aac001=" + aac001 + " and aae100='1'").uniqueResult();
/*  74 */     if (hkc1 == null) {
/*  75 */       throw new AppException("璇ヤ汉鍛樼殑鐢宠淇℃伅涓嶅瓨鍦紒");
/*     */     }
/*  77 */     BeanUtil.propertyCopy(hkc1, dto);
/*     */     
/*  79 */     Hkc8 hkc8 = (Hkc8)sess.createQuery("from Hkc8 where hkc001=" + hkc1.getHkc001()).uniqueResult();
/*  80 */     if (hkc8 != null) {
/*  81 */       BeanUtil.propertyCopy(hkc8, dto);
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  87 */     Object obj = sess.createSQLQuery("select sum(aae019) from ac61 a,aa17 b where aac001=" + aac001 + " and a.aaa036=b.aaa036 and b.eae003='80'").uniqueResult();
/*  88 */     if (obj != null && !obj.toString().equals("")) {
/*  89 */       dto.setHkc054(obj.toString());
/*     */     } else {
/*  91 */       dto.setHkc054("0");
/*     */     } 
/*  93 */     dto.setEac061(DateUtil.dateToString(HBUtil.getSysdate(), "yyyy-MM-dd"));
/*  94 */     return dto;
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
/*     */   public void save(TerminateDTO dto) throws AppException {
/* 106 */     HBSession sess = HBUtil.getHBSession();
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
/* 122 */     Long aaz308 = BusinessLogBS.initializeBusEvent(dto.getAaz002(), "HKC9");
/* 123 */     dto.setAaz308(aaz308);
/* 124 */     Hkc9 hkc9 = new Hkc9();
/* 125 */     BeanUtil.propertyCopy(dto, hkc9);
/* 126 */     hkc9.setEae003("80");
/* 127 */     hkc9.setHkc050("1");
/* 128 */     sess.save(hkc9);
/*     */     
/* 130 */     Long hkc311 = Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_HKC311")));
/* 131 */     HK25DTO dto1 = new HK25DTO();
/* 132 */     dto1.setHkc001(dto.getHkc001());
/* 133 */     dto1.setAac001(dto.getAac001());
/* 134 */     dto1.setAaz308(hkc9.getAaz308());
/* 135 */     dto1.setHkc310("5");
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 141 */     dto1.setHkc311(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_HKC311"))));
/* 142 */     dto1.setHkc037(dto.getHkc037());
/* 143 */     dto1.setHkc312("1");
/* 144 */     dto1.setHkc313("0");
/* 145 */     dto1.setHkc314("1");
/* 146 */     dto1.setHkc315("鏌ョ湅:queryinfo|娴佺▼:loginfo");
/* 147 */     dto1.setHkc316("1");
/* 148 */     dto1.setHkc311(hkc311);
/*     */     
/* 150 */     (new CivilUtil()).saveHK25(dto1);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\civilmgmt\terminate\TerminateBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
