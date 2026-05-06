/*     */ package WEB.com.insigma.siis.local.business.fundcollect.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ArchiveregDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.CollectRuleDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.OrgArchiveregEventBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonnelInsuranceBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.UnitsPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac04;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac05;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.entity.Ac24;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.PaymentWageEnableDTO;
/*     */ import com.insigma.siis.local.module.fundcollection.paymentwagedeclare.PaymentWageEnablesDTO;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insurereg.Ac20DTO;
/*     */ import com.insigma.siis.local.util.CopyEventBeanExtends;
/*     */ import com.insigma.siis.local.util.CopyEventBeanInterfaceTwo;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.insigma.siis.local.util.KeyAndValueDTO;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class PaymentWageEnableBS
/*     */   extends BSSupport
/*     */ {
/*     */   public KeyAndValueDTO getOrgFundPayBase() throws AppException {
/*  46 */     HBSession sess = HBUtil.getHBSession();
/*  47 */     CommonQueryBS query = new CommonQueryBS();
/*  48 */     query.setConnection(sess.connection());
/*  49 */     Long aae035 = DateUtil.sysDateToNum();
/*  50 */     String sql = "select count(distinct a.aaz001) aaz001,count(distinct aac001) aac001 from Ac04 a where a.eac108<>'2' and a.aae140 is not null and a.aae012 >= " + 
/*     */       
/*  52 */       Long.valueOf(String.valueOf(aae035.toString().substring(0, 4)) + "00");
/*  53 */     query.setQuerySQL(sql);
/*  54 */     Vector<?> vector = query.query();
/*  55 */     Iterator<?> iterator = vector.iterator();
/*  56 */     KeyAndValueDTO dto = null;
/*  57 */     while (iterator.hasNext()) {
/*  58 */       dto = new KeyAndValueDTO();
/*  59 */       HashMap tmp = (HashMap)iterator.next();
/*  60 */       dto.setKey(tmp.get("aaz001"));
/*  61 */       dto.setValue(tmp.get("aac001"));
/*     */     } 
/*  63 */     return dto;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void save(PaymentWageEnablesDTO sdto) throws AppException {
/* 100 */     HBSession sess = HBUtil.getHBSession();
/* 101 */     OrgArchiveregEventBS bs = new OrgArchiveregEventBS();
/* 102 */     PersonnelInsuranceBS insureBs = new PersonnelInsuranceBS();
/* 103 */     UnitsPublicBS upbs = new UnitsPublicBS();
/* 104 */     List<PaymentWageEnableDTO> list_dto = new ArrayList<PaymentWageEnableDTO>();
/* 105 */     Long aae035 = DateUtil.sysDateToNum();
/* 106 */     String hql = "from Ac04 a where a.eac108<>'2' and a.aae140 is not null  and a.aae012 >=" + 
/* 107 */       Long.valueOf(String.valueOf(aae035.toString().substring(0, 4)) + "00");
/* 108 */     Query query = sess.createQuery(hql);
/* 109 */     List<Ac04> list_ac04 = query.list();
/* 110 */     for (int i = 0; i < list_ac04.size(); i++) {
/*     */       
/* 112 */       Ac04 ac04 = list_ac04.get(i);
/* 113 */       ac04.setEac108("1");
/* 114 */       sess.update(ac04);
/*     */       
/* 116 */       List<ArchiveregDTO.ArchiveInsurePara> pLst = insureBs.getRecentlyPersonnelInsuranceInfo(ac04.getAac001(), ac04.getAaz001());
/* 117 */       for (int j = 0; j < pLst.size(); j++) {
/*     */         
/* 119 */         if (Integer.valueOf(((ArchiveregDTO.ArchiveInsurePara)pLst.get(j)).getAae140()).intValue() > 29 || Integer.valueOf(((ArchiveregDTO.ArchiveInsurePara)pLst.get(j)).getAae140()).intValue() < 20) {
/*     */           
/* 121 */           PaymentWageEnableDTO dto = new PaymentWageEnableDTO();
/* 122 */           CopyEventBeanExtends.copy(pLst.get(j), dto);
/* 123 */           dto.setAic020(ac04.getAic020());
/*     */           try {
/* 125 */             dto.setAaz308(bs.getAaz308(sdto.getAaz002(), "AC05"));
/* 126 */           } catch (Exception e) {
/* 127 */             throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!");
/*     */           } 
/* 129 */           CollectRuleDTO cdto = upbs.getAic020ByPayBaseControl(((ArchiveregDTO.ArchiveInsurePara)pLst.get(j)).getAaz289(), Long.valueOf(DateUtil.sysDateToNum().toString().substring(0, 6)));
/* 130 */           if (Double.valueOf(dto.getAic020().doubleValue()).doubleValue() - cdto.getAae180_lower().doubleValue() < 0.0D) {
/* 131 */             dto.setAic020(Double.valueOf(cdto.getAae180_lower().toString()));
/*     */           }
/* 133 */           if (Double.valueOf(dto.getAic020().doubleValue()).doubleValue() - cdto.getAae180_upper().doubleValue() > 0.0D) {
/* 134 */             dto.setAic020(Double.valueOf(cdto.getAae180_upper().toString()));
/*     */           }
/* 136 */           list_dto.add(dto);
/*     */         } 
/*     */       } 
/*     */     } 
/* 140 */     savePersonChangedInfo(list_dto);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void findPersonNoImport(Long aaz002) throws AppException {
/* 149 */     HBSession sess = HBUtil.getHBSession();
/* 150 */     CommonQueryBS query = new CommonQueryBS();
/* 151 */     query.setConnection(sess.connection());
/* 152 */     String sql = "With aa As (select a.aaz157,a.aae140,a.aaz289,a.aic020,c.eaa015,c.eaa016 from ac20 a,aa05 b,aa06 c  where a.aaz289=b.aaz289 and b.aaz136=c.aaz136 and (a.aae140<'20' or a.aae140>'29')  and aac001 not in (select distinct aac001 from ac04 where aae012>=to_number(to_char(sysdate,'yyyyMM'))))  select a.*,c.eaa023 from aa a, (select b.* from aa02 b,(select eaa022,max(eaa021) eaa021 from aa02  where eaa021 <=to_number(to_char(sysdate,'yyyyMM')) group by eaa022) d where b.eaa022=d.eaa022 and b.eaa021=d.eaa021) c  where (a.eaa015=c.eaa022 and a.aic020>c.eaa023) or (a.eaa016=c.eaa022 and a.aic020<c.eaa023)";
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 159 */     query.setQuerySQL(sql);
/* 160 */     Vector<?> vector = query.query();
/* 161 */     Iterator<?> iterator = vector.iterator();
/* 162 */     OrgArchiveregEventBS bs = new OrgArchiveregEventBS();
/* 163 */     List<PaymentWageEnableDTO> list_dto = new ArrayList<PaymentWageEnableDTO>();
/* 164 */     while (iterator.hasNext()) {
/* 165 */       Object[] tmp = (Object[])iterator.next();
/* 166 */       PaymentWageEnableDTO dto = new PaymentWageEnableDTO();
/* 167 */       dto.setAaz157((Long)tmp[0]);
/* 168 */       dto.setAic020((Double)tmp[6]);
/*     */       try {
/* 170 */         dto.setAaz308(bs.getAaz308(aaz002, "AC05"));
/* 171 */       } catch (Exception e) {
/* 172 */         throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!");
/*     */       } 
/* 174 */       list_dto.add(dto);
/*     */     } 
/* 176 */     savePersonChangedInfo(list_dto);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void savePersonChangedInfo(List<PaymentWageEnableDTO> newlist) throws AppException {
/* 186 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/* 188 */     for (int i = 0; i < newlist.size(); i++) {
/*     */       
/* 190 */       PaymentWageEnableDTO newdto = newlist.get(i);
/* 191 */       Ac20 ac20 = (Ac20)sess.get(Ac20.class, newdto.getAaz157());
/* 192 */       Ac20DTO ac20dto = new Ac20DTO();
/* 193 */       CopyEventBeanExtends.copy(ac20, ac20dto);
/* 194 */       ac20dto.setAaz308(newdto.getAaz308());
/* 195 */       ac20dto.setAic020(newdto.getAic020());
/*     */       
/* 197 */       Ac05 ac05 = new Ac05();
/* 198 */       ac05.setAac050("27");
/* 199 */       ac05.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/*     */ 
/*     */       
/* 202 */       ac05.setAae035(DateUtil.sysDateToNum());
/* 203 */       ac05.setAae036(HBUtil.getSysdate());
/* 204 */       ac05.setAae160("缂磋垂鍩烘暟鍚敤");
/* 205 */       ac05.setAaz157(newdto.getAaz157());
/* 206 */       ac05.setAaz159(ac20.getAaz159());
/* 207 */       ac05.setAaz308(newdto.getAaz308());
/* 208 */       sess.save(ac05);
/*     */       
/* 210 */       List<Ac24> ac24Lst = CopyEventBeanExtends.sidelongToLongitudinals(true, ac20, ac20dto, Ac24.class, (CopyEventBeanInterfaceTwo)new Object(this));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 220 */       if (ac24Lst.size() > 0)
/*     */       {
/* 222 */         for (int j = 0; j < ac24Lst.size(); j++) {
/* 223 */           ((Ac24)ac24Lst.get(j)).setAaz162(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ162"))));
/* 224 */           ((Ac24)ac24Lst.get(j)).setAaz308(newdto.getAaz308());
/* 225 */           sess.save(ac24Lst.get(j));
/* 226 */           sess.flush();
/*     */         } 
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Ac20DTO saveToAc20(Long aaz308) throws AppException {
/* 239 */     HBSession sess = HBUtil.getHBSession();
/* 240 */     Query query_ac05 = sess.createQuery("from Ac05 a where a.aaz308=:aaz308");
/* 241 */     query_ac05.setLong("aaz308", aaz308.longValue());
/* 242 */     if (query_ac05.list().size() < 0)
/* 243 */       throw new AppException("鑾峰彇浜哄憳鍙樻洿浜嬩欢澶辫触"); 
/* 244 */     Ac05 ac05 = (Ac05)query_ac05.uniqueResult();
/* 245 */     Query query_ac20 = sess.createQuery("from Ac20 a where a.aaz157=:aaz157");
/* 246 */     query_ac20.setLong("aaz157", ac05.getAaz157().longValue());
/* 247 */     if (query_ac20.list().size() < 0)
/* 248 */       throw new AppException("鑾峰彇浜哄憳鍘熸湁淇℃伅澶辫触"); 
/* 249 */     Ac20 ac20 = query_ac20.list().get(0);
/* 250 */     Ac20DTO ac20dto = new Ac20DTO();
/* 251 */     CopyEventBeanExtends.copy(ac20, ac20dto);
/* 252 */     Query query_ac24 = sess.createQuery("from Ac24 a where a.aaz308=:aaz308");
/* 253 */     query_ac24.setLong("aaz308", aaz308.longValue());
/* 254 */     if (query_ac24.list().size() < 0)
/* 255 */       throw new AppException("鑾峰彇浜哄憳鏇存柊淇℃伅澶辫触"); 
/* 256 */     List<Ac24> list_ac24 = query_ac24.list();
/* 257 */     ac20dto = (Ac20DTO)CopyEventBeanExtends.longitudinalsToSidelongTo(list_ac24, ac20dto, "aae122", "aae124");
/* 258 */     ac20dto.setAae031(ac05.getAae035());
/* 259 */     ac20dto.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 260 */     ac20dto.setAae036(HBUtil.getSysdate());
/*     */     
/* 262 */     Long aae035 = DateUtil.sysDateToNum();
/* 263 */     Query query_ac04 = sess.createQuery("from Ac04 where aaz157=:aaz157 and aae012 >=:aae012 ");
/* 264 */     query_ac04.setLong("aaz157", ac20dto.getAaz157().longValue());
/* 265 */     query_ac04.setLong("aae012", Long.valueOf(String.valueOf(aae035.toString().substring(0, 4)) + "00").longValue());
/* 266 */     Ac04 ac04 = (Ac04)query_ac04.uniqueResult();
/* 267 */     if (ac04 != null) {
/*     */       
/* 269 */       ac04.setEac108("2");
/* 270 */       sess.update(ac04);
/*     */     } 
/*     */     
/* 273 */     return ac20dto;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\fundcollect\bs\PaymentWageEnableBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
