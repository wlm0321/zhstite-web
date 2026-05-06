/*     */ package WEB.com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PropertyAlterDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ShuXingAlterBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ab02;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac02;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac05;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac21;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac22;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac60;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessEventDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.entity.Aa50;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.DeferredContrApplyBS;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.StaffSubsequentCollectionBS;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.SubsequentCollectionCalculateIntFace;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.SubsequentCollectionDTO;
/*     */ import com.insigma.siis.local.business.transfer.util.DateFactory;
/*     */ import com.insigma.siis.local.common.qmcb.QmcbService;
/*     */ import com.insigma.siis.local.module.insuredmgmt.shixishenglaorengs.ShiXiShengLaoRenGSDTO;
/*     */ import com.insigma.siis.local.module.insuredmgmt.shixishenglaorengs.ShixiShengLaoRenForm;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.util.Date;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ShiXiShengRaoRenGSBS
/*     */ {
/*     */   public List<Ab02> getAb02Info(Long aaz001) {
/*  46 */     HBSession sess = HBUtil.getHBSession();
/*  47 */     String sql = "from Ab02 where aaz001=? and aae140 ='30'";
/*  48 */     Query query = sess.createQuery(sql);
/*  49 */     query.setLong(0, aaz001.longValue());
/*  50 */     List<Ab02> list = query.list();
/*  51 */     return list;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ShiXiShengLaoRenGSDTO getBaseInfo(Long aac001, Long aaz001) {
/*  62 */     ShiXiShengLaoRenGSDTO dto = new ShiXiShengLaoRenGSDTO();
/*  63 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/*  65 */     List<Object> li = sess.createSQLQuery("select eaa023 from aa02 where eaa022='02' and eaa021=(select max(eaa021) from aa02 where eaa022='02' ) order by eaz072 desc")
/*  66 */       .list();
/*  67 */     if (li.size() > 0) {
/*  68 */       dto.setAic020(Double.valueOf(Math.round(Double.parseDouble(li.get(0).toString()) / 120.0D) * 10.0D));
/*     */     }
/*  70 */     dto.setAae035(DateFactory.DateTranLong6(new Date()));
/*  71 */     return dto;
/*     */   }
/*     */   
/*     */   public ShiXiShengLaoRenGSDTO check(Long aac001, Long aaz001, String eac066) throws AppException {
/*  75 */     HBSession sess = HBUtil.getHBSession();
/*  76 */     if (aac001 == null)
/*     */     {
/*  78 */       throw new AppException("璇疯緭鍏ヤ汉鍛?);
/*     */     }
/*  80 */     if (eac066 == null || eac066.equals(""))
/*     */     {
/*  82 */       throw new AppException("璇烽€夋嫨浜哄憳韬唤");
/*     */     }
/*  84 */     List<Ac01> ac01 = sess.createQuery(" from Ac01 where aac001=?").setLong(0, aac001.longValue()).list();
/*     */     
/*  86 */     if (ac01.size() > 0) {
/*  87 */       List<Ac20> ac20 = sess.createQuery("from Ac20 where aae140='30' and aac001= ? and aac031='1'").setLong(0, aac001.longValue()).list();
/*  88 */       if (ac20.size() > 0) {
/*  89 */         throw new AppException("姝や汉鍛樻湁鍙傚姞杩囧伐浼?);
/*     */       }
/*  91 */       if (eac066.equals("160")) {
/*  92 */         Long aa = Long.valueOf(DateFactory.DateTranLong6(new Date()).longValue() - ((Ac01)ac01.get(0)).getAac006().longValue() / 100L);
/*  93 */         if (aa.longValue() < 1600L) {
/*  94 */           throw new AppException("璇ヤ汉鍛樻湭婊?6鍛ㄥ瞾");
/*     */         }
/*  96 */         if (aa.longValue() > 4000L) {
/*  97 */           throw new AppException("璇ヤ汉鍛樻湭婊?6鍛ㄥ瞾");
/*     */         }
/*  99 */         if (aa.longValue() >= 6000L && ((Ac01)ac01.get(0)).getAac004().equals("1")) {
/* 100 */           throw new AppException("瀹炰範鐢熺敺鎬у勾榫勪笉鍏佽澶т簬60鍛ㄥ瞾");
/*     */         }
/* 102 */         if (aa.longValue() >= 5000L && ((Ac01)ac01.get(0)).getAac004().equals("2")) {
/* 103 */           throw new AppException("瀹炰範鐢熷コ鎬у勾榫勪笉鍏佽澶т簬50鍛ㄥ瞾");
/*     */         }
/*     */       } 
/*     */       
/* 107 */       if (eac066.equals("170")) {
/* 108 */         Long aa = Long.valueOf(DateFactory.DateTranLong6(new Date()).longValue() - ((Ac01)ac01.get(0)).getAac006().longValue() / 100L);
/* 109 */         if (aa.longValue() >= 6500L && ((Ac01)ac01.get(0)).getAac004().equals("1")) {
/* 110 */           throw new AppException("鐢锋€у勾榫勪笉鍏佽瓒呰繃65鍛ㄥ瞾");
/*     */         }
/* 112 */         if (aa.longValue() >= 6000L && ((Ac01)ac01.get(0)).getAac004().equals("2")) {
/* 113 */           throw new AppException("濂虫€у勾榫勪笉鍏佽瓒呰繃60鍛ㄥ瞾");
/*     */         }
/* 115 */         if (aa.longValue() <= 6000L && ((Ac01)ac01.get(0)).getAac004().equals("1")) {
/* 116 */           throw new AppException("鐢锋€у勾榫勪笉鍏佽灏忎簬60鍛ㄥ瞾");
/*     */         }
/* 118 */         if (aa.longValue() <= 5000L && ((Ac01)ac01.get(0)).getAac004().equals("2")) {
/* 119 */           throw new AppException("濂虫€у勾榫勪笉鍏佽灏忎簬50鍛ㄥ瞾");
/*     */         }
/* 121 */         List<Ac60> ac60 = sess.createQuery("from Ac60 where eae003 in('10','11') and aae116='0' and aac001=?")
/* 122 */           .setLong(0, aac001.longValue()).list();
/* 123 */         if (ac60 == null || ac60.size() == 0) {
/*     */           
/*     */           try {
/* 126 */             (new QmcbService()).qmcb_6331(null, null, null, ((Ac01)ac01.get(0)).getAae135());
/* 127 */           } catch (Exception exception) {}
/*     */ 
/*     */ 
/*     */           
/* 131 */           List<Object> li = sess.createSQLQuery("select * from QMCB_CX_BC22 where aac002=?  and aae116='1' and aae140 in('110','120')")
/* 132 */             .setString(0, ((Ac01)ac01.get(0)).getAae135()).list();
/* 133 */           if (li.size() > 0) {
/* 134 */             throw new AppException("鍏ㄦ皯鍙備繚鏈夊緟閬?);
/*     */           }
/*     */         } else {
/*     */           
/* 138 */           throw new AppException("璇ヤ汉鍛樺凡浜彈寰呴亣");
/*     */         }
/*     */       
/*     */       } 
/*     */     } else {
/*     */       
/* 144 */       throw new AppException("杈撳叆浜哄憳鏈夎");
/*     */     } 
/* 146 */     return null;
/*     */   }
/*     */   
/*     */   public void save(ShixiShengLaoRenForm form) throws AppException {
/* 150 */     List<Ab02> ab02 = DateFactory.JsonOne(Ab02.class, form.getList2data(), null);
/* 151 */     HBSession sess = HBUtil.getHBSession();
/* 152 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/* 153 */     eventDto.setAaz309("AC21");
/* 154 */     eventDto.setAaz002(form.getAaz002());
/* 155 */     Long aaz159 = null;
/* 156 */     List<Ac20> ac20 = sess.createQuery("from Ac20 where aae140='30' and aac031='1' and aac001= ? ").setLong(0, form.getAac001().longValue()).list();
/* 157 */     if (ac20.size() > 0) {
/* 158 */       throw new AppException("姝や汉鍛樻湁鍙傚姞杩囧伐浼?);
/*     */     }
/* 160 */     List<Ac02> ac02 = sess.createQuery("from Ac02 where aae140='30' and aac001= ? ").setLong(0, form.getAac001().longValue()).list();
/* 161 */     if (ac02.size() > 0) {
/* 162 */       aaz159 = ((Ac02)ac02.get(0)).getAaz159();
/*     */     } else {
/* 164 */       aaz159 = Long.valueOf(Long.parseLong(HBUtil.getSequence("sq_aaz159")));
/*     */     } 
/* 166 */     for (int i = 0; i < ab02.size(); i++) {
/* 167 */       Long aaz308 = null;
/*     */       try {
/* 169 */         aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/* 170 */       } catch (Exception e) {
/* 171 */         throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!");
/*     */       } 
/* 173 */       Ac21 ac21 = new Ac21();
/* 174 */       ac21.setAaa027(((Ab02)ab02.get(i)).getAaa027());
/* 175 */       ac21.setAab050(DateFactory.DateTranLong8(new Date()));
/* 176 */       ac21.setAac001(form.getAac001());
/* 177 */       ac21.setAac033(DateFactory.DateTranLong8(new Date()));
/* 178 */       ac21.setAac050(form.getAac050());
/* 179 */       SysCal sys = new SysCal();
/* 180 */       ac21.setAae002(sys.getOpym());
/* 181 */       ac21.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 182 */       ac21.setAae013(form.getAae013());
/*     */       
/* 184 */       ac21.setAae030(Long.valueOf(form.getAae035().longValue() * 100L + 1L));
/* 185 */       ac21.setAae036(new Date());
/* 186 */       ac21.setAae140(((Ab02)ab02.get(i)).getAae140());
/* 187 */       ac21.setAae206(DateFactory.DateTranLong6(new Date()));
/* 188 */       ac21.setAaz159(aaz159);
/* 189 */       ac21.setAaz308(aaz308);
/* 190 */       ac21.setAic001(Long.valueOf(0L));
/* 191 */       ac21.setEac070(form.getEac070());
/* 192 */       ac21.setEac086(((Ab02)ab02.get(i)).getEac086());
/* 193 */       ac21.setEaz132("1");
/*     */ 
/*     */       
/* 196 */       ac21.setAaz308(aaz308);
/* 197 */       Ac05 ac05 = new Ac05();
/* 198 */       ac05.setAac050(form.getAac050());
/* 199 */       ac05.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 200 */       ac05.setAae013(form.getAae013());
/* 201 */       ac05.setAae035(form.getAae035());
/* 202 */       ac05.setAae036(new Date());
/* 203 */       ac05.setAae160(form.getAae160());
/* 204 */       ac05.setAaz159(ac21.getAaz159());
/* 205 */       ac05.setAaz308(aaz308);
/* 206 */       ac05.setAaz157(Long.valueOf(Long.parseLong(HBUtil.getSequence("sq_aaz157"))));
/*     */       
/* 208 */       Ac22 ac22 = new Ac22();
/* 209 */       CopyIgnoreProperty.copy(ac21, ac22);
/* 210 */       ac22.setAab033("2");
/* 211 */       ac22.setAac013(form.getAac013());
/* 212 */       ac22.setAaz001(form.getAaz001());
/* 213 */       ac22.setAaz157(ac05.getAaz157());
/* 214 */       ac22.setAae030(form.getAae035());
/* 215 */       ac22.setAaz289(((Ab02)ab02.get(i)).getAaz289());
/* 216 */       ac22.setAic020(form.getAic020());
/* 217 */       ac22.setEac066(form.getEac066());
/* 218 */       ac22.setEzd001("00");
/* 219 */       sess.save(ac21);
/* 220 */       sess.save(ac22);
/* 221 */       sess.save(ac05);
/*     */     } 
/*     */   }
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/* 226 */     HBSession sess = HBUtil.getHBSession();
/* 227 */     List<Aa50> aa50 = sess.createQuery("from Aa50 where aaz002=" + aaz002).list();
/* 228 */     for (int i = 0; i < aa50.size(); i++) {
/* 229 */       List<Ac21> ac21 = sess.createQuery("from Ac21 where aaz308=" + ((Aa50)aa50.get(i)).getAaz308()).list();
/*     */       
/* 231 */       Ac02 ac02 = null;
/* 232 */       for (int j = 0; j < ac21.size(); j++) {
/* 233 */         List<Ac02> li_ac02 = sess.createQuery("from Ac02 where aaz159=" + ((Ac21)ac21.get(j)).getAaz159()).list();
/* 234 */         for (int n = 0; n < li_ac02.size(); n++) {
/* 235 */           sess.delete(li_ac02.get(n));
/*     */         }
/* 237 */         ac02 = new Ac02();
/* 238 */         CopyIgnoreProperty.copy(ac21.get(j), ac02);
/* 239 */         ac02.setAac008("1");
/* 240 */         sess.save(ac02);
/*     */       } 
/* 242 */       List<Ac22> ac22 = sess.createQuery("from Ac22 where aaz308=" + ((Aa50)aa50.get(i)).getAaz308()).list();
/* 243 */       Ac20 ac20 = null;
/* 244 */       for (int k = 0; k < ac22.size(); k++) {
/* 245 */         List<Ac20> li_ac20 = sess.createQuery("from Ac20 where aaz159=" + ((Ac22)ac22.get(k)).getAaz159()).list();
/* 246 */         for (int n = 0; n < li_ac20.size(); n++) {
/* 247 */           sess.delete(li_ac20.get(n));
/*     */         }
/* 249 */         ac20 = new Ac20();
/* 250 */         CopyIgnoreProperty.copy(ac22.get(k), ac20);
/* 251 */         ac20.setAac031("1");
/* 252 */         sess.save(ac20);
/*     */         
/* 254 */         sess.flush();
/*     */ 
/*     */         
/* 257 */         SysCal syscal = new SysCal();
/* 258 */         DeferredContrApplyBS dcbs = new DeferredContrApplyBS();
/* 259 */         Long maxmonth = Long.valueOf(DateUtil.addMonths(Integer.parseInt(syscal.getOpym().toString()), -1));
/* 260 */         SubsequentCollectionDTO scdto = new SubsequentCollectionDTO();
/* 261 */         ShuXingAlterBS ppbs = new ShuXingAlterBS();
/* 262 */         PropertyAlterDTO propertydto = ppbs.getPersonInfotoo(ac20.getAac001(), ac20.getAaz001());
/* 263 */         if (propertydto.getEab014().equals("0") && 
/* 264 */           ac20.getAae140().equals("30"))
/*     */         {
/* 266 */           if (ac20.getAae030().longValue() <= maxmonth.longValue()) {
/*     */             
/* 268 */             scdto.setEaa035("1");
/*     */ 
/*     */ 
/*     */             
/* 272 */             scdto.setAaa115("8");
/* 273 */             scdto.setAab033("2");
/* 274 */             scdto.setAaa121("A20065");
/* 275 */             if (propertydto.getEab014().equals("0")) {
/* 276 */               scdto.setEaz133("1");
/*     */             } else {
/* 278 */               scdto.setEaz133("2");
/*     */             } 
/* 280 */             scdto.setSno(aaz002);
/* 281 */             scdto.setParameters(ac20.getAaz159(), ac20.getAaz157(), ac20.getAaz001(), ac20.getAac001(), propertydto.getAac003(), ac20.getAae140(), ac20.getEzd001(), ac20.getAic020().doubleValue(), ac20.getAic020().doubleValue(), "7", ac20.getAae030(), maxmonth);
/*     */           } 
/*     */         }
/*     */         
/* 285 */         dcbs.save(aaz002, scdto);
/* 286 */         List list = (new DeferredContrApplyBS(aaz002)).audit((SubsequentCollectionCalculateIntFace)new StaffSubsequentCollectionBS());
/*     */       } 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\archivesmgmt\archivesmaintenance\bs\ShiXiShengRaoRenGSBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
