/*     */ package WEB.com.insigma.siis.local.business.oldage.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.odin.framework.util.DateUtil;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.ArchivesAlterDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.ArchivesAlterDetailDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.ArchivesAlterEventBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitPublicBS;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac60;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.business.common.entity.Ab01;
/*     */ import com.insigma.siis.local.business.common.entity.Ae10;
/*     */ import com.insigma.siis.local.business.oldage.bs.CompanyInfoDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.EnterprisealterDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.OldAgeArchivesAlterDTO;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import java.util.ArrayList;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Vector;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class EnterprisealterBS
/*     */   extends ArchivesAlterEventBS
/*     */ {
/*     */   private OldAgeArchivesAlterDTO oldAgeArchivesAlterDTO;
/*     */   
/*     */   public OldAgeArchivesAlterDTO getOldAgeArchivesAlterDTO() {
/*  37 */     return this.oldAgeArchivesAlterDTO;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setOldAgeArchivesAlterDTO(OldAgeArchivesAlterDTO oldAgeArchivesAlterDTO) {
/*  42 */     this.oldAgeArchivesAlterDTO = oldAgeArchivesAlterDTO;
/*     */   }
/*     */   
/*     */   public List<EnterprisealterDTO> findOldageInfo(String aaz001, String aac001, String param1) throws AppException {
/*  46 */     HBSession sess = HBUtil.getHBSession();
/*  47 */     String aae140 = "";
/*  48 */     if (param1.equals("RTTRMT_CALC_CORP")) {
/*  49 */       if (aaz001 != null && !aaz001.trim().equals("") && 
/*  50 */         !BenefitPublicBS.isUserArea(Long.valueOf(aaz001))) {
/*  51 */         throw new AppException("鎮ㄦ病鏈夎鍗曚綅鐨勬搷浣滄潈闄愶紒");
/*     */       }
/*     */       
/*  54 */       if (aac001 != null && !aac001.trim().equals("")) {
/*  55 */         Query ac60Query = HBUtil.getHBSession().createQuery(" from Ac60 t where t.id.aac001=:aac001 and t.aae116='0' ");
/*  56 */         ac60Query.setLong("aac001", Long.valueOf(aac001).longValue());
/*  57 */         Ac60 oldAc60 = ac60Query.list().get(0);
/*  58 */         if (!BenefitPublicBS.isUserArea(oldAc60.getAaz001())) {
/*  59 */           throw new AppException("鎮ㄦ病鏈夎鍗曚綅鐨勬搷浣滄潈闄愶紒");
/*     */         }
/*     */       } 
/*  62 */       aae140 = "('10','13','16')";
/*  63 */     } else if (param1.equals("RTTRMT_CALC_GOV")) {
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
/*  77 */       aae140 = "('11')";
/*     */     } else {
/*  79 */       throw new AppException("閫€浼戝崟浣嶅彉鍔ㄦā鍧楃被鍨嬭缃笉姝ｇ‘锛?);
/*     */     } 
/*     */     
/*  82 */     CommonQueryBS query = new CommonQueryBS();
/*  83 */     query.setConnection(sess.connection());
/*     */     
/*  85 */     SysCal syscal = new SysCal();
/*  86 */     int temp_date = DateUtil.addMonths(syscal.getPjym().intValue(), 1);
/*     */     
/*  88 */     String sql = "select ac01.aac001,ac60.aaz159,ac01.aae135,ac01.eac001,ac60.aaz001,ab01.aab001,ae10.aab004,ac01.aac003,ac01.aac004,ic10.aic161,to_char(ic10.aic162,'yyyy-MM-dd') aic162,ac60.eae007,ac61.txgz from Ac01 ac01,Ac60 ac60,Ic10 ic10,Ab01 ab01,Ae10 ae10,(select c.aac001,c.eae003,sum(a.aae019) txgz from Ac61 a,aa17 b,ac60 c where a.aaa036=b.aaa036 and a.aac001=c.aac001 and b.eae003=c.eae003 and c.eae003 in " + aae140 + " and ( " + 
/*  89 */       temp_date + 
/*  90 */       " >=a.aae041) and ( " + 
/*  91 */       temp_date + 
/*  92 */       " <=a.aae042 or a.aae042 is null) group by c.aac001,c.eae003) ac61 where ac01.aac001=ac60.aac001 and ac60.aaz001=ab01.aaz001 and ac60.aaz001=ae10.aaz001 ";
/*     */     
/*  94 */     if (aaz001 != null && !aaz001.equals("")) {
/*  95 */       sql = String.valueOf(sql) + " and ac60.aaz001=" + aaz001;
/*     */     }
/*     */     
/*  98 */     if (aac001 != null && !aac001.equals("")) {
/*  99 */       sql = String.valueOf(sql) + " and ac60.aac001=" + aac001;
/*     */     }
/*     */     
/* 102 */     sql = String.valueOf(sql) + " and ac60.aac001=ic10.aac001 and ac60.eae003 in " + aae140 + " and ac60.eae003=ic10.aae140 and  ac60.aae116='0' and ac60.aac001=ac61.aac001(+) and ac60.eae003=ac61.eae003(+) order by ac01.eac001";
/* 103 */     query.setQuerySQL(sql);
/* 104 */     Vector<?> vector = query.query();
/* 105 */     Iterator<?> iterator = vector.iterator();
/* 106 */     List<EnterprisealterDTO> list1 = new ArrayList<EnterprisealterDTO>();
/* 107 */     while (iterator.hasNext()) {
/* 108 */       HashMap tmp = (HashMap)iterator.next();
/* 109 */       EnterprisealterDTO dto = new EnterprisealterDTO();
/* 110 */       CopyIgnoreProperty.copyHashMap(tmp, dto);
/* 111 */       list1.add(dto);
/*     */     } 
/*     */     
/* 114 */     return list1;
/*     */   }
/*     */ 
/*     */   
/*     */   public CompanyInfoDTO getEnterpriseaInfo(String aab001n) throws AppException {
/* 119 */     HBSession session = HBUtil.getHBSession();
/* 120 */     CompanyInfoDTO dto = new CompanyInfoDTO();
/*     */     
/* 122 */     String strPayMode = HBUtil.getValueFromTab("aaa005", "aa01", "aaa001='LEN_AAB001'");
/* 123 */     if (strPayMode == null) {
/* 124 */       throw new AppException("绯荤粺鍗曚綅缂栫爜闀垮害鍙傛暟璁剧疆鍑洪敊锛岃涓庣郴缁熺鐞嗗憳鑱旂郴");
/*     */     }
/* 126 */     int aa = Integer.valueOf(strPayMode).intValue();
/* 127 */     int bb = aab001n.length();
/* 128 */     if (bb < aa) {
/* 129 */       for (int j = 0; j < aa - bb; j++) {
/* 130 */         aab001n = "0" + aab001n;
/*     */       }
/*     */     }
/* 133 */     String hql = "from Ab01 a where a.aab001=:aab001n";
/* 134 */     Query query = session.createQuery(hql);
/* 135 */     query.setString("aab001n", aab001n);
/* 136 */     Ab01 ab01 = (Ab01)query.uniqueResult();
/* 137 */     if (ab01 == null) {
/* 138 */       throw new AppException("璇ュ崟浣嶄笉瀛樺湪锛佽涓庣鐞嗗憳鑱旂郴锛?);
/*     */     }
/* 140 */     if (!BenefitPublicBS.isUserArea(ab01.getAaz001())) {
/* 141 */       throw new AppException("鎮ㄦ病鏈夎鍗曚綅鐨勬搷浣滄潈闄愶紒");
/*     */     }
/* 143 */     dto.setAaz001n(ab01.getAaz001());
/* 144 */     hql = "from Ae10 a where a.aaz001=:aaz001n";
/* 145 */     query = session.createQuery(hql);
/* 146 */     query.setLong("aaz001n", dto.getAaz001n().longValue());
/* 147 */     Ae10 ae10 = (Ae10)query.uniqueResult();
/* 148 */     if (ae10 == null) {
/* 149 */       throw new AppException("璇ュ崟浣嶄笉瀛樺湪锛佽涓庣鐞嗗憳鑱旂郴锛?);
/*     */     }
/* 151 */     dto.setAab004n(ae10.getAab004());
/* 152 */     dto.setAab001n(aab001n);
/* 153 */     return dto;
/*     */   }
/*     */   
/*     */   public List<ArchivesAlterDetailDTO> compare() throws AppException {
/* 157 */     Query ac60Query = HBUtil.getHBSession().createQuery(" from Ac60 t where t.id.aac001=:aac001 and t.id.eae003 in('10','11')");
/* 158 */     ac60Query.setLong("aac001", this.oldAgeArchivesAlterDTO.getAac001().longValue());
/* 159 */     Ac60 oldAc60 = ac60Query.list().get(0);
/* 160 */     Ac60 newAc60 = new Ac60();
/* 161 */     BeanUtil.propertyCopy(oldAc60, newAc60);
/*     */     
/* 163 */     newAc60.setAaz001(this.oldAgeArchivesAlterDTO.getAaz001());
/*     */     
/* 165 */     List<ArchivesAlterDetailDTO> ac60Items = ArchivesAlterEventBS.propertyCompare(oldAc60, 
/* 166 */         newAc60, "Ac60");
/* 167 */     return ac60Items;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit() throws AppException {
/* 174 */     HBSession sess = HBUtil.getHBSession();
/* 175 */     ArchivesAlterDTO archivesAlterDTO = getArchivesAlterDTO();
/* 176 */     Query ac60Query = 
/* 177 */       HBUtil.getHBSession()
/* 178 */       .createQuery(
/* 179 */         " from Ac60 t where t.id.aac001=:aac001 and t.id.eae003 in('10','11','13','16')");
/* 180 */     ac60Query.setLong("aac001", archivesAlterDTO.getAac001().longValue());
/* 181 */     Ac60 oldAc60 = ac60Query.list().get(0);
/*     */     
/* 183 */     setNewValue(oldAc60, "AC60");
/* 184 */     sess.update(oldAc60);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\oldage\bs\EnterprisealterBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
