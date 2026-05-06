/*     */ package WEB.com.insigma.siis.local.business.landlessmgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PeopertyDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ShuXingAlterBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessEventDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Ac43;
/*     */ import com.insigma.siis.local.business.landlessmgmt.bs.LandLessOnceLRDTO;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ import org.hibernate.SQLQuery;
/*     */ 
/*     */ public class LandLessOnceLREventBS
/*     */   extends BSSupport
/*     */ {
/*     */   public LandLessOnceLRDTO getPersonInfo(Long aac001) throws AppException {
/*  26 */     HBSession sess = HBUtil.getHBSession();
/*  27 */     LandLessOnceLRDTO dto = new LandLessOnceLRDTO();
/*  28 */     Query query_ac01 = sess.createQuery("from Ac01 a where a.aac001=:aac001");
/*  29 */     query_ac01.setLong("aac001", aac001.longValue());
/*  30 */     List<Ac01> ac01Lst = query_ac01.list();
/*  31 */     Ac01 ac01 = new Ac01();
/*  32 */     if (ac01Lst.size() > 0) {
/*  33 */       ac01 = ac01Lst.get(0);
/*     */     } else {
/*  35 */       throw new AppException("娌¤浜哄憳淇℃伅锛?);
/*     */     } 
/*  37 */     CopyIgnoreProperty.copy(ac01, dto);
/*     */ 
/*     */     
/*  40 */     SQLQuery sQLQuery1 = sess.createSQLQuery("select opseno from Sbds_userlog where aac001 = '" + aac001.toString() + "' and eae024 = '0' and functionid = '54AC8960782196B1765AC68A9B76DFC6' ");
/*  41 */     if (sQLQuery1.list().size() > 0) {
/*  42 */       throw new AppException("娌¤浜哄憳宸茬粡鍋氳繃涓€娆℃€х璧勫綍鍏ヤ笉鍏佽鍐嶆鎿嶄綔锛?);
/*     */     }
/*  44 */     SQLQuery sQLQuery2 = sess.createSQLQuery("select a.aaz159,a.aaz001,a.aaz289,a.aaz157,a.aac001 from ac20 a, ac02 b  where a.aae140 = '12' and a.aaz159 = b.aaz159 and   a.aac001 = b.aac001 and b.eac070 ='0' and b.aac008 = '1'  and a.aac001 =:aac001 ");
/*     */ 
/*     */ 
/*     */     
/*  48 */     sQLQuery2.setLong("aac001", aac001.longValue());
/*  49 */     List<Ac20> ac20Lst = sQLQuery2.list();
/*  50 */     if (ac20Lst.size() > 0) {
/*  51 */       Iterator<Object[]> ite = sQLQuery2.list().iterator();
/*  52 */       while (ite.hasNext()) {
/*  53 */         Object[] obj = ite.next();
/*  54 */         if (obj[0] != null)
/*  55 */           dto.setAaz159(Long.valueOf(obj[0].toString())); 
/*  56 */         if (obj[1] != null)
/*  57 */           dto.setAaz001(Long.valueOf(obj[1].toString())); 
/*  58 */         if (obj[2] != null)
/*  59 */           dto.setAaz289(Long.valueOf(obj[2].toString())); 
/*  60 */         if (obj[3] != null)
/*  61 */           dto.setAaz157(Long.valueOf(obj[3].toString())); 
/*     */       } 
/*     */     } else {
/*  64 */       throw new AppException("娌¤浜哄憳鍩庝埂灞呮皯鍙備繚淇℃伅锛?);
/*     */     } 
/*  66 */     SQLQuery sQLQuery3 = sess.createSQLQuery("select a.bac150 from Bc15 a where a.aac147=:aac147");
/*  67 */     sQLQuery3.setString("aac147", ac01.getAae135());
/*  68 */     if (sQLQuery3.list().get(0) != null && !sQLQuery3.list().get(0).equals("")) {
/*  69 */       String lx = sQLQuery3.list().get(0).toString();
/*  70 */       if (!lx.equals("C") && !lx.equals("E") && !lx.equals("G") && !lx.equals("H") && !lx.equals("F")) {
/*  71 */         throw new AppException("闈濩/E/F/G/H绫讳汉鍛樹笉鍏佽姝ゆ搷浣滐紒");
/*     */       }
/*  73 */       dto.setBac150(lx);
/*  74 */       SQLQuery sQLQuery4 = sess.createSQLQuery("select round((sum(aae058) - (sum(aae058) / 180 * (select count(distinct aae002) from ac82  where eae003 = '13' and eaz070 <> 0 and aac001 = a.aac001))) * 0.3,2) aae022, round((sum(aae058) - (sum(aae058) / 180 * (select count(distinct aae002) from ac82  where eae003 = '13' and eaz070 <> 0 and aac001 = a.aac001))) * 0.7,2) aae020 from ac43 a where aae140 = '13' and aae078 = '1' and aae017 = '0' and aac001 =:aac001 group by aac001 ");
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*  79 */       sQLQuery4.setLong("aac001", ac01.getAac001().longValue());
/*     */       
/*  81 */       SQLQuery sQLQuery5 = sess.createSQLQuery("select sum(a.eac046) from ac82 a where a.aac001=:aac001  and eae003 = '13' and eaz070 <> 0 ");
/*     */       
/*  83 */       sQLQuery5.setLong("aac001", ac01.getAac001().longValue());
/*     */ 
/*     */       
/*  86 */       dto.setYlqsbjf(Double.valueOf(0.0D));
/*     */       
/*  88 */       if (sQLQuery4.list().size() > 0) {
/*  89 */         Object[] obj = sQLQuery4.list().get(0);
/*  90 */         dto.setJtcz_3(Double.valueOf(obj[0].toString()));
/*  91 */         dto.setSbjfbzje(Double.valueOf(obj[1].toString()));
/*     */       } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 100 */       ShuXingAlterBS bs = new ShuXingAlterBS();
/* 101 */       PeopertyDTO dto1 = bs.getPeopertyDTO1(aac001);
/* 102 */       dto.setEaa082(dto1.getEaa082());
/* 103 */       dto.setEaa083(dto1.getEaa083());
/*     */     }
/*     */     else {
/*     */       
/* 107 */       throw new AppException("璇ヤ汉鍛樻病鏈夎繘琛岃寰佸湴鍒嗙被锛?);
/*     */     } 
/* 109 */     return dto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object save(LandLessOnceLRDTO savedto) throws AppException {
/* 119 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/* 121 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/* 122 */     eventDto.setAaz002(savedto.getAaz002());
/* 123 */     eventDto.setAaz309("AC43");
/* 124 */     Long aaz308 = null;
/*     */     try {
/* 126 */       aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/* 127 */     } catch (Exception e) {
/* 128 */       throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */     } 
/*     */     try {
/* 131 */       Ac43 ac43 = new Ac43();
/* 132 */       ac43.setAaz001(savedto.getAaz001());
/* 133 */       ac43.setAac001(savedto.getAac001());
/* 134 */       ac43.setAaz308(aaz308);
/* 135 */       ac43.setAaz159(savedto.getAaz159());
/* 136 */       ac43.setAae002((new SysCal()).getOpym());
/* 137 */       ac43.setAae003((new SysCal()).getOpym());
/* 138 */       ac43.setAaz223(Long.valueOf(HBUtil.getSequence("SQ_AAZ223")));
/* 139 */       ac43.setEaz058(Long.valueOf(0L));
/* 140 */       ac43.setEaz035(Long.valueOf(0L));
/* 141 */       ac43.setAaa115("4");
/* 142 */       ac43.setAab033("9");
/* 143 */       ac43.setAae140("12");
/* 144 */       ac43.setEac002("0");
/* 145 */       ac43.setEac003(Long.valueOf(0L));
/* 146 */       ac43.setAic020(Double.valueOf(0.0D));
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
/* 160 */       ac43.setAae020(savedto.getSbjfbzje());
/* 161 */       ac43.setAae021(savedto.getSbjfbzje());
/* 162 */       ac43.setAae022(savedto.getJtcz_3());
/* 163 */       ac43.setAae023(savedto.getJtcz_3());
/* 164 */       ac43.setAae024(Double.valueOf(savedto.getYlqsbjf().doubleValue() * -1.0D));
/* 165 */       ac43.setAae025(Double.valueOf(savedto.getYlqsbjf().doubleValue() * -1.0D));
/* 166 */       ac43.setAae026(Double.valueOf(0.0D));
/* 167 */       ac43.setAae027(Double.valueOf(0.0D));
/* 168 */       ac43.setAae028(Double.valueOf(0.0D));
/* 169 */       ac43.setAae029(Double.valueOf(0.0D));
/* 170 */       ac43.setAae058(savedto.getYcxtc());
/*     */ 
/*     */       
/* 173 */       ac43.setAaz157(savedto.getAaz157());
/* 174 */       ac43.setAaz289(savedto.getAaz289());
/* 175 */       ac43.setAae017("0");
/* 176 */       ac43.setAae078("1");
/* 177 */       ac43.setEzd001("00");
/* 178 */       ac43.setAaa121("A20999");
/* 179 */       ac43.setAae079(HBUtil.getSysdate());
/*     */       
/* 181 */       sess.save(ac43);
/* 182 */     } catch (Exception e) {
/* 183 */       throw new AppException("淇濆瓨澶辫触!", e);
/*     */     } 
/* 185 */     return null;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\landlessmgmt\bs\LandLessOnceLREventBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
