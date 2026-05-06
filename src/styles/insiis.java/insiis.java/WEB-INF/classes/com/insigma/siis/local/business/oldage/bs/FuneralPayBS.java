/*     */ package WEB.com.insigma.siis.local.business.oldage.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac02;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitEventBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitItemDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac60;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac82;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Acd7;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.YearPolicyParaBS;
/*     */ import com.insigma.siis.local.business.common.entity.Ab01;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.business.common.entity.Ae10;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Ac43;
/*     */ import com.insigma.siis.local.business.oldage.bs.FuneralPayDTO;
/*     */ import com.insigma.siis.local.business.oldage.entity.Ic05;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ public class FuneralPayBS extends BSSupport {
/*     */   private FuneralPayDTO dto;
/*     */   
/*     */   public FuneralPayDTO checkpersno(Long aac001, Long aae042) throws AppException {
/*     */     Double aic249;
/*     */     Long aaz001;
/*  35 */     HBSession sess = HBUtil.getHBSession();
/*  36 */     YearPolicyParaBS bs = new YearPolicyParaBS();
/*     */ 
/*     */     
/*  39 */     FuneralPayDTO dto = new FuneralPayDTO();
/*  40 */     Ac01 ac01 = (Ac01)sess.load(Ac01.class, aac001);
/*  41 */     Query query = sess.createQuery("from Ac01 a where a.aae135=:aae135").setString("aae135", ac01.getAae135());
/*  42 */     List<Ac01> list_ac01 = query.list();
/*  43 */     if (list_ac01.size() > 1) {
/*  44 */       throw new AppException("璇ヤ汉鍛樿韩浠借瘉瀛樺湪澶氭潯淇℃伅锛?);
/*     */     }
/*     */     
/*  47 */     query = sess.createQuery("from Ac02 a where a.aac001=:aac001 and (a.aae140='12' or (a.aae140='10' and a.eac070 in ('2','4'))) amd a.aac008='1')").setLong("aac001", aac001.longValue());
/*  48 */     List<Ac02> list_ac02 = query.list();
/*  49 */     if (list_ac02.size() > 1) {
/*  50 */       throw new AppException("璇ヤ汉鍛樺悓鏃跺瓨鍦ㄤ紒涓氬吇鑰佸拰鍩庝埂灞呮皯鍏昏€佺殑鍙備繚淇℃伅锛?);
/*     */     }
/*  52 */     if (list_ac02.size() < 1) {
/*  53 */       throw new AppException("璇ヤ汉鍛樹笉瀛樺湪浼佷笟鍏昏€佹垨鍩庝埂灞呮皯鍏昏€佺殑鍙備繚淇℃伅锛?);
/*     */     }
/*  55 */     Ac02 ac02 = list_ac02.get(0);
/*     */     
/*  57 */     dto.setAae140(ac02.getAae140());
/*  58 */     dto.setAac001(ac02.getAac001());
/*  59 */     dto.setAaz159(ac02.getAaz159());
/*     */ 
/*     */ 
/*     */     
/*  63 */     if (ac02.getAae140().equals("10") || (ac02.getAae140().equals("12") && ac02.getEac070().equals("2"))) {
/*  64 */       query = sess.createQuery("from Ac60 a where a.id.aac001=:aac001 and a.id.eae003 in ('10','12') and a.aae116='0'").setLong("aac001", aac001.longValue());
/*  65 */       List<Ac60> list_Ac60 = query.list();
/*  66 */       if (list_Ac60.size() == 0) {
/*  67 */         throw new AppException("璇ヤ汉鍛樹笉瀛樺湪浼佷笟鍏昏€佹垨鍩庝埂灞呮皯鍏昏€佺殑姝ｅ父閫€浼戠姸鎬侊紒");
/*     */       }
/*  69 */       Ac60 ac60 = list_Ac60.get(0);
/*     */       
/*  71 */       query = sess.createQuery("from Ac82 a where a.aac001=:aac001 and a.eae003=:eae003 and a.aae002>:aae002 and a.eae014='1'");
/*  72 */       query.setLong("aac001", aac001.longValue());
/*  73 */       query.setString("eae003", ac02.getAae140());
/*  74 */       query.setLong("aae002", aae042.longValue());
/*  75 */       List<Ac82> list_Ac82 = query.list();
/*  76 */       if (list_Ac82.size() > 0) {
/*  77 */         throw new AppException("璇ヤ汉鍛橀渶鎵ｅ洖锛?);
/*     */       }
/*     */       
/*  80 */       if (ac60.getId().getEae003().equals("10")) {
/*  81 */         aic249 = Double.valueOf(bs.getYearPolicyPara("1001", aae042));
/*     */       } else {
/*  83 */         aic249 = Double.valueOf(bs.getYearPolicyPara("1290", aae042));
/*     */       } 
/*     */       
/*  86 */       aaz001 = ac60.getAaz001();
/*     */     } else {
/*     */       
/*  89 */       query = sess.createQuery("from Ac43 a where a.aac001=:aac001 and a.aae140='12' and a.aae017='0' and a.eac002='0' and a.aae078<>'0' order by a.aae003 desc");
/*  90 */       List<Ac43> list_ac43 = query.list();
/*  91 */       if (list_ac43.size() > 0) {
/*  92 */         aic249 = Double.valueOf(bs.getYearPolicyPara("1001", aae042));
/*  93 */         aaz001 = ((Ac43)list_ac43.get(0)).getAaz001();
/*     */       } else {
/*  95 */         throw new AppException("璇ヤ汉鍛樺煄涔″眳姘戝吇鑰佺殑鏈即璐癸紒");
/*     */       } 
/*     */     } 
/*     */     
/*  99 */     dto.setAaz001(aaz001);
/* 100 */     Ab01 ab01 = (Ab01)sess.load(Ab01.class, aaz001);
/* 101 */     Ae10 ae10 = (Ae10)sess.load(Ab01.class, aaz001);
/* 102 */     dto.setAab001(ab01.getAab001());
/* 103 */     dto.setAab004(ae10.getAab004());
/* 104 */     dto.setEac046(aic249);
/* 105 */     return dto;
/*     */   }
/*     */   
/*     */   public void save() throws AppException {
/* 109 */     HBSession sess = HBUtil.getHBSession();
/* 110 */     Ac02 ac02 = (Ac02)sess.load(Ac02.class, this.dto.getAac001());
/* 111 */     Long aaz308 = BusinessLogBS.initializeBusEvent(this.dto.getAaz002(), "IC05");
/* 112 */     Ic05 ic05 = new Ic05();
/* 113 */     BeanUtil.propertyCopy(this.dto, ic05);
/* 114 */     ic05.setAaz308(aaz308);
/* 115 */     ic05.setEac044("13");
/* 116 */     ic05.setAae014(DateUtil.dateToNormalString(this.dto.getAae014()));
/* 117 */     sess.save(ic05);
/*     */     
/* 119 */     if (!ac02.getEac070().equals("0")) {
/* 120 */       String aaa036; aaz308 = BusinessLogBS.initializeBusEvent(this.dto.getAaz002(), "ACD7");
/* 121 */       Acd7 acd7 = new Acd7();
/* 122 */       acd7.setAaz002(this.dto.getAaz002());
/* 123 */       acd7.setAaz308(aaz308);
/* 124 */       acd7.setAae002((new SysCal()).getPyym());
/* 125 */       acd7.setAac001(this.dto.getAac001());
/* 126 */       acd7.setAaz001(this.dto.getAaz001());
/* 127 */       acd7.setEae003(this.dto.getAae140());
/* 128 */       acd7.setEac059("1001");
/* 129 */       acd7.setEac060("100109");
/* 130 */       acd7.setEac061(this.dto.getAae042());
/* 131 */       acd7.setAae013(this.dto.getAae013());
/* 132 */       sess.save(acd7);
/*     */       
/* 134 */       aaz308 = BusinessLogBS.initializeBusEvent(acd7.getAaz002(), "ACD1");
/*     */       
/* 136 */       OnceBenefitDTO obDTO = new OnceBenefitDTO();
/* 137 */       BeanUtil.propertyCopy(this.dto, obDTO);
/* 138 */       obDTO.setAaz308(aaz308);
/* 139 */       obDTO.setAaz002(acd7.getAaz002());
/* 140 */       obDTO.setAae002(acd7.getAae002());
/* 141 */       obDTO.setAac001(acd7.getAac001());
/* 142 */       obDTO.setEae003(acd7.getEae003());
/* 143 */       obDTO.setEac046(this.dto.getEac046());
/* 144 */       obDTO.setAae013(this.dto.getAae013());
/*     */       
/* 146 */       List<OnceBenefitItemDTO> obiList = new ArrayList<OnceBenefitItemDTO>();
/* 147 */       OnceBenefitItemDTO obiDTO = new OnceBenefitItemDTO();
/* 148 */       obiDTO.setAaz308(aaz308);
/*     */ 
/*     */       
/* 151 */       if (ac02.getAae140().equals("12")) {
/* 152 */         aaa036 = "120009";
/*     */       } else {
/* 154 */         aaa036 = "101930";
/*     */       } 
/*     */       
/* 157 */       obiDTO.setAaa036(aaa036);
/* 158 */       obiDTO.setAae019(this.dto.getEac046());
/* 159 */       obiDTO.setAae041(acd7.getEac061());
/* 160 */       obiDTO.setAae042(null);
/* 161 */       obiList.add(obiDTO);
/*     */       
/* 163 */       OnceBenefitEventBS obeBS = new OnceBenefitEventBS();
/* 164 */       obeBS.setOnceBenefitDTO(obDTO);
/* 165 */       obeBS.setItems(obiList);
/* 166 */       obeBS.save();
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public FuneralPayDTO getDto() {
/* 172 */     return this.dto;
/*     */   }
/*     */   
/*     */   public void setDto(FuneralPayDTO dto) {
/* 176 */     this.dto = dto;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\oldage\bs\FuneralPayBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
