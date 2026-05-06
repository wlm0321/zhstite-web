/*     */ package WEB.com.insigma.siis.local.business.civilmgmt.spendingpoverty;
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
/*     */ import com.insigma.siis.local.module.civilmgmt.spendingpoverty.SpendingPovertyDTO;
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
/*     */ 
/*     */ public class SpendingPovertyBS
/*     */ {
/*     */   public personInfoDTO checkPerson(String aac001) throws AppException {
/*  34 */     personInfoDTO dto = new personInfoDTO();
/*  35 */     HBSession sess = HBUtil.getHBSession();
/*  36 */     List<Hkc1> list_hkc1 = sess.createQuery("from Hkc1 where aac001=" + aac001 + " and aae100='1' and hkc009 in ('5','6')").list();
/*  37 */     if (list_hkc1 != null && list_hkc1.size() > 1)
/*  38 */       throw new AppException("璇ヤ汉鍛樺瓨鍦ㄥ鏉℃湁鏁堢殑鏀嚭鍨嬭传鍥扮敵璇蜂俊鎭紒"); 
/*  39 */     if (list_hkc1 != null && list_hkc1.size() == 1) {
/*  40 */       dto.setMessage("鏄惁淇敼鍏舵敮鍑哄瀷璐洶鐢宠鐧昏淇℃伅锛?);
/*     */     }
/*  42 */     Ac60 ac60 = (Ac60)sess.createQuery("from Ac60 where aac001=" + aac001 + " and eae003='83' and aae116='0'").uniqueResult();
/*  43 */     if (ac60 == null) {
/*  44 */       throw new AppException("璇ヤ汉鍛樹笉瀛樺湪鏀嚭鍨嬭传鍥板緟閬囨甯稿彂鏀捐褰曪紒");
/*     */     }
/*  46 */     Ac01 ac01 = (Ac01)sess.createQuery("from Ac01 where aac001=" + aac001).uniqueResult();
/*  47 */     if (ac01 == null) {
/*  48 */       throw new AppException("浜哄憳鍩烘湰淇℃伅涓嶅瓨鍦紒");
/*     */     }
/*  50 */     Hk25 hk25 = (Hk25)sess.createQuery("from  Hk25 where aac001=" + aac001 + " and hkc312='1' and hkc313='0' and hkc314='1'").uniqueResult();
/*  51 */     if (hk25 != null) {
/*  52 */       throw new AppException("璇ヤ汉鍛樺瓨鍦ㄨ繕鏈鏍哥殑<" + hk25.getTitle() + ">淇℃伅锛?);
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  58 */     BeanUtil.propertyCopy(ac01, dto);
/*  59 */     dto.setHkc078(SysUtil.getCacheCurrentUser().getUser().getOperatorname());
/*  60 */     dto.setHkc079(DateUtil.formatDate(HBUtil.getSysdate()));
/*  61 */     return dto;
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
/*  72 */     AlterInfoDTO dto = new AlterInfoDTO();
/*  73 */     HBSession sess = HBUtil.getHBSession();
/*  74 */     Hkc1 hkc1 = (Hkc1)sess.createQuery("from Hkc1 where aac001=" + aac001 + " and aae100='1'").uniqueResult();
/*  75 */     if (hkc1 == null) {
/*  76 */       throw new AppException("璇ヤ汉鍛樼殑鐢宠淇℃伅涓嶅瓨鍦紒");
/*     */     }
/*  78 */     BeanUtil.propertyCopy(hkc1, dto);
/*     */     
/*  80 */     Hkc8 hkc8 = (Hkc8)sess.createQuery("from Hkc8 where hkc001=" + hkc1.getHkc001()).uniqueResult();
/*  81 */     if (hkc8 != null) {
/*  82 */       BeanUtil.propertyCopy(hkc8, dto);
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  88 */     Object obj = sess.createSQLQuery("select sum(aae019) from ac61 a,aa17 b where aac001=" + aac001 + " and a.aaa036=b.aaa036 and b.eae003='83'").uniqueResult();
/*  89 */     if (obj != null && !obj.toString().equals("")) {
/*  90 */       dto.setHkc054(obj.toString());
/*     */     } else {
/*  92 */       dto.setHkc054("0");
/*     */     } 
/*  94 */     dto.setEac061(DateUtil.dateToString(HBUtil.getSysdate(), "yyyy-MM-dd"));
/*  95 */     return dto;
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
/*     */   public void save(SpendingPovertyDTO dto) throws AppException {
/* 107 */     HBSession sess = HBUtil.getHBSession();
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
/* 123 */     Long aaz308 = BusinessLogBS.initializeBusEvent(dto.getAaz002(), "HKC9");
/* 124 */     dto.setAaz308(aaz308);
/* 125 */     Hkc9 hkc9 = new Hkc9();
/* 126 */     BeanUtil.propertyCopy(dto, hkc9);
/* 127 */     hkc9.setEae003("83");
/* 128 */     hkc9.setHkc050("1");
/* 129 */     sess.save(hkc9);
/*     */     
/* 131 */     Long hkc311 = Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_HKC311")));
/* 132 */     HK25DTO dto1 = new HK25DTO();
/* 133 */     dto1.setHkc001(dto.getHkc001());
/* 134 */     dto1.setAac001(dto.getAac001());
/* 135 */     dto1.setAaz308(hkc9.getAaz308());
/* 136 */     dto1.setHkc310("10");
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 142 */     dto1.setHkc311(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_HKC311"))));
/* 143 */     dto1.setHkc037(dto.getHkc037());
/* 144 */     dto1.setHkc312("1");
/* 145 */     dto1.setHkc313("0");
/* 146 */     dto1.setHkc314("1");
/* 147 */     dto1.setHkc315("鏌ョ湅:queryinfo|娴佺▼:loginfo");
/* 148 */     dto1.setHkc316("1");
/* 149 */     dto1.setHkc311(hkc311);
/*     */     
/* 151 */     (new CivilUtil()).saveHK25(dto1);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\civilmgmt\spendingpoverty\SpendingPovertyBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
