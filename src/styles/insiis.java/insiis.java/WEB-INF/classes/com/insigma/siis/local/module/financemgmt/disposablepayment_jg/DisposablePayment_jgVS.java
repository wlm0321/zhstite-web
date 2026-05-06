/*     */ package WEB.com.insigma.siis.local.module.financemgmt.disposablepayment_jg;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.comm.entity.VAa10;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.sys.print.PrintManager;
/*     */ import com.insigma.odin.framework.sysmanager.business.sysoprightacl.SysOpRightCommonBS;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.entity.Ic03;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.finance.bs.Ad11DTO;
/*     */ import com.insigma.siis.local.business.finance.bs.Ad11DTOS;
/*     */ import com.insigma.siis.local.business.finance.bs.Ad11DTOSS;
/*     */ import com.insigma.siis.local.business.finance.bs.DisposablePaymentDetailDTO;
/*     */ import com.insigma.siis.local.business.finance.bs.PerBankAccountDTO;
/*     */ import com.insigma.siis.local.business.finance.bs.PublicDefrayal;
/*     */ import com.insigma.siis.local.business.finance.entity.Ad11;
/*     */ import com.insigma.siis.local.business.finance.entity.Ad12;
/*     */ import com.insigma.siis.local.business.finance.entity.Ad13;
/*     */ import com.insigma.siis.local.business.finance.entity.Ad15;
/*     */ import com.insigma.siis.local.business.medicalmgmt.common.bs.FundReturnBS;
/*     */ import com.insigma.siis.local.business.transfer.util.DateFactory;
/*     */ import com.insigma.siis.local.business.zerobalance.FinanceTradeInterface;
/*     */ import com.insigma.siis.local.module.financemgmt.disposablepayment_jg.DisposablePayment_jgDTO;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.KeyAndValueDTO;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ import org.hibernate.SQLQuery;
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
/*     */ public class DisposablePayment_jgVS
/*     */   extends VSSupport
/*     */ {
/*     */   private Long sno;
/*     */   
/*     */   public List<KeyAndValueDTO<String, String>> getDataDictionary(String aaa102) throws AppException {
/*  54 */     return (new PublicDefrayal()).getDataDictionary("AAA121", aaa102);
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
/*     */   public List<Ad11DTO> getFinanceanteDefray(Long aac001, Long aaz001, String aaa121, String aae117, String begin_date, String end_date) throws AppException {
/*  69 */     PublicDefrayal bs = new PublicDefrayal();
/*  70 */     List<Ad11DTO> list = bs.getFinanceanteDefray(aac001, aaz001, aaa121, aae117, begin_date, end_date);
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  75 */     return list;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<DisposablePaymentDetailDTO> getDisposablePaymentDetail(Long ead001) throws AppException {
/*  85 */     return (new PublicDefrayal()).getDisposablePaymentDetail(ead001);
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
/*     */   public PerBankAccountDTO getPerBankAccountDTO(Long aac001, String aaa082) throws AppException {
/*  97 */     PerBankAccountDTO pdto = new PerBankAccountDTO();
/*     */     
/*  99 */     if ((new PublicDefrayal()).getPerBankAccountDTO(aac001, aaa082) != null) {
/* 100 */       BeanUtil.propertyCopy((new PublicDefrayal()).getPerBankAccountDTO(aac001, aaa082), pdto);
/*     */       
/* 102 */       String sql = " from VAa10 where aaa100='AAE008' and aaa102='" + pdto.getAae008() + "'";
/* 103 */       HBSession session = HBUtil.getHBSession();
/* 104 */       Query query = session.createQuery(sql);
/* 105 */       List<VAa10> listAb10 = query.list();
/*     */       
/* 107 */       pdto.setAae008(((VAa10)listAb10.get(0)).getId().getAaa103());
/*     */     } 
/*     */     
/* 110 */     return pdto;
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
/*     */   public PerBankAccountDTO getCBankAccountDTO(Long aac001, String aaa082, String aae140) throws AppException {
/* 122 */     String sql = "select b.aae008,b.aae009,b.aae010  from Ae52 b,Ac20 c where c.aaz001=b.aaz001 and c.aae140='" + aae140 + "' and b.aaa082='" + aaa082 + "' and c.aac001=" + aac001;
/* 123 */     HBSession session = HBUtil.getHBSession();
/* 124 */     SQLQuery sQLQuery = session.createSQLQuery(sql);
/* 125 */     List<Object[]> list = sQLQuery.list();
/*     */ 
/*     */     
/* 128 */     PerBankAccountDTO pdto = new PerBankAccountDTO();
/* 129 */     for (int i = 0; i < list.size(); i++) {
/*     */       
/* 131 */       pdto.setAae008(String.valueOf(String.valueOf(((Object[])list.get(i))[0])));
/* 132 */       pdto.setAae009(String.valueOf(String.valueOf(((Object[])list.get(i))[1])));
/* 133 */       pdto.setAae010(String.valueOf(String.valueOf(((Object[])list.get(i))[2])));
/*     */     } 
/*     */     
/* 136 */     return pdto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public PerBankAccountDTO getAccountDTO(Long aac001) throws AppException {
/* 144 */     PerBankAccountDTO pdto = new PerBankAccountDTO();
/* 145 */     HBSession session = HBUtil.getHBSession();
/* 146 */     String hql = "from Ic03 a where a.aac001=" + aac001;
/* 147 */     Query query = session.createQuery(hql);
/*     */ 
/*     */     
/* 150 */     List<Ic03> list = query.list();
/* 151 */     if (list.size() <= 0) {
/* 152 */       throw new AppException("璇ヤ汉鍛樻病鏈夎浆鍑虹敵璇?);
/*     */     }
/* 154 */     Ic03 ic03 = list.get(0);
/* 155 */     CopyIgnoreProperty.copy(ic03, pdto);
/* 156 */     pdto.setAae008(ic03.getAac080());
/* 157 */     pdto.setAae009(ic03.getEac073());
/* 158 */     pdto.setAae010(ic03.getAac078());
/* 159 */     return pdto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<KeyAndValueDTO<Long, String>> getCommunityBulwarkAccount(String aaa121) throws AppException {
/* 169 */     return (new PublicDefrayal()).getCommunityBulwarkAccount(aaa121);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<KeyAndValueDTO<String, String>> getPayPara(String aaa121) throws AppException {
/* 179 */     return (new PublicDefrayal()).getPayPara(aaa121, ",");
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
/*     */   public Object save(DisposablePayment_jgDTO dto) throws AppException {
/* 192 */     Ad11DTOS ad11dtos = new Ad11DTOS();
/* 193 */     BeanUtil.propertyCopy(dto, ad11dtos);
/* 194 */     ad11dtos.setAae117s(dto.getAae117s());
/* 195 */     if (dto.getAaa121().equals("K10074")) {
/*     */       
/* 197 */       List<Ad11DTOS> ad11s = new ArrayList<Ad11DTOS>();
/* 198 */       List<Ad11DTOSS> ad11ss = DateFactory.JsonOne(Ad11DTOSS.class, dto.getAd11listData(), null);
/* 199 */       for (Ad11DTOSS Dtoss : ad11ss) {
/* 200 */         if (Dtoss.getCheck().equals("true")) {
/* 201 */           Ad11DTOS dtos = new Ad11DTOS();
/* 202 */           BeanUtil.propertyCopy(Dtoss, dtos);
/* 203 */           dtos.setAac001s(Dtoss.getAac001());
/* 204 */           dtos.setAae036s(Dtoss.getAae036());
/* 205 */           dtos.setEad001s(Dtoss.getEad001());
/* 206 */           dtos.setEad050(dto.getEad050());
/* 207 */           dtos.setSum(Dtoss.getEad031().toString());
/* 208 */           ad11s.add(dtos);
/*     */         } 
/*     */       } 
/*     */       
/* 212 */       FinanceTradeInterface fTrade = new FinanceTradeInterface();
/* 213 */       boolean flag = fTrade.isCZ614CTRL(dto.getAaa121());
/* 214 */       flag = true;
/*     */       
/* 216 */       if (SysOpRightCommonBS.checkIsHoldTheRight("300003") && flag && dto.getEad040().equals("103"))
/*     */       {
/*     */         
/* 219 */         for (Ad11DTOS Dto : ad11s) {
/* 220 */           BeanUtil.propertyCopy(Dto, ad11dtos);
/* 221 */           String eaz052s = fTrade.sendCZ614(ad11dtos);
/* 222 */           dto.setEaz052s(eaz052s);
/* 223 */           HBSession sess = HBUtil.getHBSession();
/*     */           
/* 225 */           Long ead028 = Long.valueOf(HBUtil.getSequence("SQ_EAD028"));
/* 226 */           Long aaz308 = Long.valueOf(HBUtil.getSequence("SQ_AAZ308"));
/* 227 */           Ad11 ad11 = (Ad11)sess.load(Ad11.class, Long.valueOf(Dto.getEad001s()));
/* 228 */           List<Ad12> ad12List = sess.createQuery("from Ad12 where ead001='" + Dto.getEad001s() + "'").list();
/* 229 */           ad11.setEad028(ead028);
/* 230 */           ad11.setAae117("9");
/* 231 */           sess.update(ad11);
/*     */           
/* 233 */           Ad13 ad13 = new Ad13();
/* 234 */           ad13.setEad028(ead028);
/* 235 */           ad13.setEad030(Long.valueOf(0L));
/* 236 */           ad13.setAaa121(ad11.getAaa121());
/* 237 */           ad13.setEad130("1");
/* 238 */           ad13.setEad040(dto.getEad040());
/* 239 */           ad13.setEad041(Double.valueOf(Double.parseDouble(Dto.getSum())));
/* 240 */           ad13.setEad014(dto.getEad014());
/* 241 */           ad13.setAae008(Dto.getAae008());
/* 242 */           ad13.setAae010(Dto.getAae010());
/* 243 */           ad13.setAae009(Dto.getAae009());
/* 244 */           ad13.setEaz050(null);
/* 245 */           ad13.setEad131(dto.getEad131());
/* 246 */           ad13.setEad005("700");
/* 247 */           ad13.setAaz001(ad11.getAaz001());
/* 248 */           ad13.setAac001(ad11.getAac001());
/* 249 */           ad13.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 250 */           ad13.setAae036(HBUtil.getSysdate());
/* 251 */           ad13.setAaz308(aaz308);
/* 252 */           ad13.setAae013(Dto.getAac003());
/* 253 */           ad13.setEaz052s(eaz052s);
/* 254 */           ad13.setEzd405(ad11.getAae145());
/* 255 */           sess.save(ad13);
/*     */           
/* 257 */           for (int i = 0; i < ad12List.size(); i++) {
/* 258 */             Ad12 ad12 = ad12List.get(0);
/* 259 */             Ad15 ad151 = new Ad15();
/* 260 */             ad151.setEad141(Long.valueOf(HBUtil.getSequence("SQ_EAD141")));
/* 261 */             ad151.setEad028(ead028);
/* 262 */             ad151.setEad142("鏀胯皟浼?" + Dto.getAac003());
/* 263 */             ad151.setEad004("1006");
/* 264 */             ad151.setEad143(Double.valueOf(0.0D));
/* 265 */             ad151.setEad144(ad12.getEad018());
/* 266 */             ad151.setEad145(null);
/* 267 */             ad151.setEad146(null);
/* 268 */             ad151.setEad147(null);
/* 269 */             ad151.setEad148(null);
/* 270 */             ad151.setEad149("0");
/* 271 */             sess.save(ad151);
/*     */           } 
/* 273 */           Ad15 ad15 = new Ad15();
/* 274 */           ad15.setEad141(Long.valueOf(HBUtil.getSequence("SQ_EAD141")));
/* 275 */           ad15.setEad028(ead028);
/* 276 */           ad15.setEad142("鏀胯皟浼?);
/* 277 */           ad15.setEad004("11010703");
/* 278 */           ad15.setEad143(ad11.getEad031());
/* 279 */           ad15.setEad144(Double.valueOf(0.0D));
/* 280 */           ad15.setEad145(null);
/* 281 */           ad15.setEad146(null);
/* 282 */           ad15.setEad147(null);
/* 283 */           ad15.setEad148(null);
/* 284 */           ad15.setEad149("1");
/* 285 */           sess.save(ad15);
/*     */         }
/*     */       
/*     */       }
/*     */     } else {
/*     */       
/* 291 */       FinanceTradeInterface fTrade = new FinanceTradeInterface();
/* 292 */       boolean flag = fTrade.isCZ614CTRL(dto.getAaa121());
/* 293 */       flag = true;
/*     */       
/* 295 */       if (dto.getAaa121().equals("A20068") || dto.getAaa121().equals("K10017") || dto.getAaa121().equals("N10081") || dto.getAaa121().equals("N10082") || dto.getAaa121().equals("N10083") || 
/* 296 */         dto.getAaa121().equals("K10081") || dto.getAaa121().equals("K10082") || dto.getAaa121().equals("K10083") || 
/* 297 */         dto.getAaa121().equals("D10100") || dto.getAaa121().equals("D10101") || dto.getAaa121().equals("D10102") || 
/* 298 */         dto.getAaa121().equals("D10103") || dto.getAaa121().equals("D10104") || dto.getAaa121().equals("D10105") || dto.getAaa121().equals("D10106")) {
/* 299 */         HBSession sess = HBUtil.getHBSession();
/* 300 */         Ad11 ad11 = (Ad11)sess.load(Ad11.class, Long.valueOf(dto.getEad001s()));
/* 301 */         ad11.setAae117("7");
/* 302 */         sess.update(ad11);
/* 303 */         fTrade.FinanceCZ614Trade(Long.valueOf(dto.getEad001s()));
/*     */       } else {
/*     */         
/* 306 */         if (!dto.getAaa121().equals("T20017") && 
/* 307 */           SysOpRightCommonBS.checkIsHoldTheRight("300003") && flag && dto.getEad040().equals("103")) {
/* 308 */           String eaz052s = fTrade.sendCZ614(ad11dtos);
/* 309 */           dto.setEaz052s(eaz052s);
/*     */         } 
/*     */         
/* 312 */         PublicDefrayal def = new PublicDefrayal();
/* 313 */         def.getClass(); PublicDefrayal.Parameters p = new PublicDefrayal.Parameters(def, dto.getEad014(), dto.getEad131(), dto.getEad040(), dto.getAae008(), 
/* 314 */             dto.getAae009(), dto.getAae010(), dto.getEaz052(), dto.getEaz052s(), dto.getFlag(), dto.getAae013());
/* 315 */         this.sno = def.save(dto.getAaa121_s(), p, dto.getEad001_s());
/* 316 */         def.updatePayNunber(this.sno, dto.getEad050());
/*     */         
/* 318 */         AuditManager.addAudit(this.sno);
/* 319 */         if (dto.getAaa121_s().equals("D10020")) {
/* 320 */           if (dto.getEad040().equals("102")) {
/* 321 */             PrintManager.addBillPrint("YW01010009", "", "sno " + this.sno, true, 1);
/*     */           }
/*     */         }
/* 324 */         else if (dto.getEad040().equals("102")) {
/* 325 */           PrintManager.addBillPrint("YW01010019", "", "sno " + this.sno, false, 1);
/*     */         } 
/*     */       } 
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 335 */     return this.sno;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit(Long businessID) throws AppException {
/* 346 */     PublicDefrayal def = new PublicDefrayal();
/* 347 */     def.setSno(businessID);
/* 348 */     def.audit();
/* 349 */     BusinessLogBS.auditBusLog(businessID, "1", "1");
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void rollBack(Long ead001, String aaa121, String aaa121s) throws AppException {
/* 359 */     boolean flag = false;
/*     */ 
/*     */ 
/*     */     
/* 363 */     if (aaa121.equals("D10020") && !aaa121s.equals("K10053")) {
/* 364 */       flag = true;
/*     */     }
/* 366 */     if (flag) {
/* 367 */       throw new AppException("璇ヤ笟鍔′笉鏀寔閫€鍥炲姛鑳?);
/*     */     }
/* 369 */     if (aaa121s.equals("K10202")) {
/* 370 */       (new FundReturnBS()).backComIns(ead001);
/*     */     } else {
/* 372 */       (new FundReturnBS()).save(ead001);
/*     */     } 
/* 374 */     PublicDefrayal bs = new PublicDefrayal();
/* 375 */     bs.updateAae117(ead001, "4");
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Long getPayNumber(String aaa121) throws AppException {
/* 385 */     PublicDefrayal bs = new PublicDefrayal();
/* 386 */     return bs.getPayNumber(aaa121);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\financemgmt\disposablepayment_jg\DisposablePayment_jgVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
