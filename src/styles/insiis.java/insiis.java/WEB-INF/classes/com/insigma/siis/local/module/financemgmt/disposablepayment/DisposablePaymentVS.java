/*     */ package WEB.com.insigma.siis.local.module.financemgmt.disposablepayment;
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
/*     */ import com.insigma.siis.local.module.financemgmt.disposablepayment.DisposablePaymentDTO;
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
/*     */ 
/*     */ public class DisposablePaymentVS
/*     */   extends VSSupport
/*     */ {
/*     */   private Long sno;
/*     */   
/*     */   public List<KeyAndValueDTO<String, String>> getDataDictionary(String aaa102) throws AppException {
/*  55 */     return (new PublicDefrayal()).getDataDictionary("AAA121", aaa102);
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
/*  70 */     PublicDefrayal bs = new PublicDefrayal();
/*  71 */     List<Ad11DTO> list = bs.getFinanceanteDefray(aac001, aaz001, aaa121, aae117, begin_date, end_date);
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  76 */     return list;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<DisposablePaymentDetailDTO> getDisposablePaymentDetail(Long ead001) throws AppException {
/*  86 */     return (new PublicDefrayal()).getDisposablePaymentDetail(ead001);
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
/*  98 */     PerBankAccountDTO pdto = new PerBankAccountDTO();
/*     */     
/* 100 */     if ((new PublicDefrayal()).getPerBankAccountDTO(aac001, aaa082) != null) {
/* 101 */       BeanUtil.propertyCopy((new PublicDefrayal()).getPerBankAccountDTO(aac001, aaa082), pdto);
/*     */       
/* 103 */       String sql = " from VAa10 where aaa100='AAE008' and aaa102='" + pdto.getAae008() + "'";
/* 104 */       HBSession session = HBUtil.getHBSession();
/* 105 */       Query query = session.createQuery(sql);
/* 106 */       List<VAa10> listAb10 = query.list();
/*     */       
/* 108 */       pdto.setAae008(((VAa10)listAb10.get(0)).getId().getAaa103());
/*     */     } 
/*     */     
/* 111 */     return pdto;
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
/* 123 */     String sql = "select b.aae008,b.aae009,b.aae010  from Ae52 b,Ac20 c where c.aaz001=b.aaz001 and c.aae140='" + aae140 + "' and b.aaa082='" + aaa082 + "' and c.aac001=" + aac001;
/* 124 */     HBSession session = HBUtil.getHBSession();
/* 125 */     SQLQuery sQLQuery = session.createSQLQuery(sql);
/* 126 */     List<Object[]> list = sQLQuery.list();
/*     */ 
/*     */     
/* 129 */     PerBankAccountDTO pdto = new PerBankAccountDTO();
/* 130 */     for (int i = 0; i < list.size(); i++) {
/*     */       
/* 132 */       pdto.setAae008(String.valueOf(String.valueOf(((Object[])list.get(i))[0])));
/* 133 */       pdto.setAae009(String.valueOf(String.valueOf(((Object[])list.get(i))[1])));
/* 134 */       pdto.setAae010(String.valueOf(String.valueOf(((Object[])list.get(i))[2])));
/*     */     } 
/*     */     
/* 137 */     return pdto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public PerBankAccountDTO getAccountDTO(Long aac001) throws AppException {
/* 145 */     PerBankAccountDTO pdto = new PerBankAccountDTO();
/* 146 */     HBSession session = HBUtil.getHBSession();
/* 147 */     String hql = "from Ic03 a where a.aac001=" + aac001;
/* 148 */     Query query = session.createQuery(hql);
/*     */ 
/*     */     
/* 151 */     List<Ic03> list = query.list();
/* 152 */     if (list.size() <= 0) {
/* 153 */       throw new AppException("璇ヤ汉鍛樻病鏈夎浆鍑虹敵璇?);
/*     */     }
/* 155 */     Ic03 ic03 = list.get(0);
/* 156 */     CopyIgnoreProperty.copy(ic03, pdto);
/* 157 */     pdto.setAae008(ic03.getAac080());
/* 158 */     pdto.setAae009(ic03.getEac073());
/* 159 */     pdto.setAae010(ic03.getAac078());
/* 160 */     return pdto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<KeyAndValueDTO<Long, String>> getCommunityBulwarkAccount(String aaa121) throws AppException {
/* 170 */     return (new PublicDefrayal()).getCommunityBulwarkAccount(aaa121);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<KeyAndValueDTO<String, String>> getPayPara(String aaa121) throws AppException {
/* 180 */     return (new PublicDefrayal()).getPayPara(aaa121, ",");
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
/*     */   public Object save(DisposablePaymentDTO dto) throws AppException {
/* 193 */     Ad11DTOS ad11dtos = new Ad11DTOS();
/* 194 */     BeanUtil.propertyCopy(dto, ad11dtos);
/* 195 */     ad11dtos.setAae117s(dto.getAae117s());
/* 196 */     if (dto.getAaa121().equals("K10074")) {
/*     */       
/* 198 */       List<Ad11DTOS> ad11s = new ArrayList<Ad11DTOS>();
/* 199 */       List<Ad11DTOSS> ad11ss = DateFactory.JsonOne(Ad11DTOSS.class, dto.getAd11listData(), null);
/* 200 */       for (Ad11DTOSS Dtoss : ad11ss) {
/* 201 */         if (Dtoss.getCheck().equals("true")) {
/* 202 */           Ad11DTOS dtos = new Ad11DTOS();
/* 203 */           BeanUtil.propertyCopy(Dtoss, dtos);
/* 204 */           dtos.setAac001s(Dtoss.getAac001());
/* 205 */           dtos.setAae036s(Dtoss.getAae036());
/* 206 */           dtos.setEad001s(Dtoss.getEad001());
/* 207 */           dtos.setEad050(dto.getEad050());
/* 208 */           dtos.setSum(Dtoss.getEad031().toString());
/* 209 */           ad11s.add(dtos);
/*     */         } 
/*     */       } 
/*     */       
/* 213 */       FinanceTradeInterface fTrade = new FinanceTradeInterface();
/* 214 */       boolean flag = fTrade.isCZ614CTRL(dto.getAaa121());
/* 215 */       flag = true;
/*     */       
/* 217 */       if (SysOpRightCommonBS.checkIsHoldTheRight("300003") && flag && dto.getEad040().equals("103"))
/*     */       {
/*     */         
/* 220 */         for (Ad11DTOS Dto : ad11s) {
/* 221 */           BeanUtil.propertyCopy(Dto, ad11dtos);
/* 222 */           String eaz052s = fTrade.sendCZ614(ad11dtos);
/* 223 */           dto.setEaz052s(eaz052s);
/* 224 */           HBSession sess = HBUtil.getHBSession();
/*     */           
/* 226 */           Long ead028 = Long.valueOf(HBUtil.getSequence("SQ_EAD028"));
/* 227 */           Long aaz308 = Long.valueOf(HBUtil.getSequence("SQ_AAZ308"));
/* 228 */           Ad11 ad11 = (Ad11)sess.load(Ad11.class, Long.valueOf(Dto.getEad001s()));
/* 229 */           List<Ad12> ad12List = sess.createQuery("from Ad12 where ead001='" + Dto.getEad001s() + "'").list();
/* 230 */           ad11.setEad028(ead028);
/* 231 */           ad11.setAae117("9");
/* 232 */           sess.update(ad11);
/*     */           
/* 234 */           Ad13 ad13 = new Ad13();
/* 235 */           ad13.setEad028(ead028);
/* 236 */           ad13.setEad030(Long.valueOf(0L));
/* 237 */           ad13.setAaa121(ad11.getAaa121());
/* 238 */           ad13.setEad130("1");
/* 239 */           ad13.setEad040(dto.getEad040());
/* 240 */           ad13.setEad041(Double.valueOf(Double.parseDouble(Dto.getSum())));
/* 241 */           ad13.setEad014(dto.getEad014());
/* 242 */           ad13.setAae008(Dto.getAae008());
/* 243 */           ad13.setAae010(Dto.getAae010());
/* 244 */           ad13.setAae009(Dto.getAae009());
/* 245 */           ad13.setEaz050(null);
/* 246 */           ad13.setEad131(dto.getEad131());
/* 247 */           ad13.setEad005("700");
/* 248 */           ad13.setAaz001(ad11.getAaz001());
/* 249 */           ad13.setAac001(ad11.getAac001());
/* 250 */           ad13.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 251 */           ad13.setAae036(HBUtil.getSysdate());
/* 252 */           ad13.setAaz308(aaz308);
/* 253 */           ad13.setAae013(Dto.getAac003());
/* 254 */           ad13.setEaz052s(eaz052s);
/* 255 */           ad13.setEzd405(ad11.getAae145());
/* 256 */           sess.save(ad13);
/*     */           
/* 258 */           for (int i = 0; i < ad12List.size(); i++) {
/* 259 */             Ad12 ad12 = ad12List.get(0);
/* 260 */             Ad15 ad151 = new Ad15();
/* 261 */             ad151.setEad141(Long.valueOf(HBUtil.getSequence("SQ_EAD141")));
/* 262 */             ad151.setEad028(ead028);
/* 263 */             ad151.setEad142("鏀胯皟浼?" + Dto.getAac003());
/* 264 */             ad151.setEad004("1006");
/* 265 */             ad151.setEad143(Double.valueOf(0.0D));
/* 266 */             ad151.setEad144(ad12.getEad018());
/* 267 */             ad151.setEad145(null);
/* 268 */             ad151.setEad146(null);
/* 269 */             ad151.setEad147(null);
/* 270 */             ad151.setEad148(null);
/* 271 */             ad151.setEad149("0");
/* 272 */             sess.save(ad151);
/*     */           } 
/* 274 */           Ad15 ad15 = new Ad15();
/* 275 */           ad15.setEad141(Long.valueOf(HBUtil.getSequence("SQ_EAD141")));
/* 276 */           ad15.setEad028(ead028);
/* 277 */           ad15.setEad142("鏀胯皟浼?);
/* 278 */           ad15.setEad004("11010703");
/* 279 */           ad15.setEad143(ad11.getEad031());
/* 280 */           ad15.setEad144(Double.valueOf(0.0D));
/* 281 */           ad15.setEad145(null);
/* 282 */           ad15.setEad146(null);
/* 283 */           ad15.setEad147(null);
/* 284 */           ad15.setEad148(null);
/* 285 */           ad15.setEad149("1");
/* 286 */           sess.save(ad15);
/*     */         }
/*     */       
/*     */       }
/*     */     } else {
/*     */       
/* 292 */       FinanceTradeInterface fTrade = new FinanceTradeInterface();
/* 293 */       boolean flag = fTrade.isCZ614CTRL(dto.getAaa121());
/* 294 */       flag = true;
/*     */       
/* 296 */       if (dto.getAaa121().equals("A20068") || dto.getAaa121().equals("K10017") || dto.getAaa121().equals("N10081") || dto.getAaa121().equals("N10082") || dto.getAaa121().equals("N10083") || 
/* 297 */         dto.getAaa121().equals("K10081") || dto.getAaa121().equals("K10082") || dto.getAaa121().equals("K10083") || 
/* 298 */         dto.getAaa121().equals("D10100") || dto.getAaa121().equals("D10101") || dto.getAaa121().equals("D10102") || 
/* 299 */         dto.getAaa121().equals("D10103") || dto.getAaa121().equals("D10104") || dto.getAaa121().equals("D10105") || dto.getAaa121().equals("D10106") || dto.getAaa121().equals("K10086")) {
/* 300 */         HBSession sess = HBUtil.getHBSession();
/* 301 */         Ad11 ad11 = (Ad11)sess.load(Ad11.class, Long.valueOf(dto.getEad001s()));
/* 302 */         ad11.setAae117("7");
/* 303 */         sess.update(ad11);
/* 304 */         fTrade.FinanceCZ614Trade(Long.valueOf(dto.getEad001s()));
/*     */       } else {
/*     */         
/* 307 */         if (!dto.getAaa121().equals("T20017") && 
/* 308 */           SysOpRightCommonBS.checkIsHoldTheRight("300003") && flag && dto.getEad040().equals("103")) {
/* 309 */           String eaz052s = fTrade.sendCZ614(ad11dtos);
/* 310 */           dto.setEaz052s(eaz052s);
/*     */         } 
/*     */         
/* 313 */         PublicDefrayal def = new PublicDefrayal();
/* 314 */         def.getClass(); PublicDefrayal.Parameters p = new PublicDefrayal.Parameters(def, dto.getEad014(), dto.getEad131(), dto.getEad040(), dto.getAae008(), 
/* 315 */             dto.getAae009(), dto.getAae010(), dto.getEaz052(), dto.getEaz052s(), dto.getFlag(), dto.getAae013());
/* 316 */         this.sno = def.save(dto.getAaa121_s(), p, dto.getEad001_s());
/* 317 */         def.updatePayNunber(this.sno, dto.getEad050());
/*     */         
/* 319 */         AuditManager.addAudit(this.sno);
/* 320 */         if (dto.getAaa121_s().equals("D10020")) {
/* 321 */           if (dto.getEad040().equals("102")) {
/* 322 */             PrintManager.addBillPrint("YW01010009", "", "sno " + this.sno, true, 1);
/*     */           }
/*     */         }
/* 325 */         else if (dto.getEad040().equals("102")) {
/* 326 */           PrintManager.addBillPrint("YW01010019", "", "sno " + this.sno, false, 1);
/*     */         } 
/*     */       } 
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 336 */     return this.sno;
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
/* 347 */     PublicDefrayal def = new PublicDefrayal();
/* 348 */     def.setSno(businessID);
/* 349 */     def.audit();
/* 350 */     BusinessLogBS.auditBusLog(businessID, "1", "1");
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void rollBack(Long ead001, String aaa121, String aaa121s) throws AppException {
/* 360 */     boolean flag = false;
/*     */ 
/*     */ 
/*     */     
/* 364 */     if (aaa121.equals("D10020") && !aaa121s.equals("K10053")) {
/* 365 */       flag = true;
/*     */     }
/* 367 */     if (flag) {
/* 368 */       throw new AppException("璇ヤ笟鍔′笉鏀寔閫€鍥炲姛鑳?);
/*     */     }
/* 370 */     if (aaa121s.equals("K10202")) {
/* 371 */       (new FundReturnBS()).backComIns(ead001);
/* 372 */     } else if (aaa121s.equals("K10088") || aaa121s.equals("K10098")) {
/* 373 */       (new FundReturnBS()).backEasy(ead001);
/*     */     } else {
/* 375 */       (new FundReturnBS()).save(ead001);
/*     */     } 
/* 377 */     PublicDefrayal bs = new PublicDefrayal();
/* 378 */     bs.updateAae117(ead001, "4");
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Long getPayNumber(String aaa121) throws AppException {
/* 388 */     PublicDefrayal bs = new PublicDefrayal();
/* 389 */     return bs.getPayNumber(aaa121);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\financemgmt\disposablepayment\DisposablePaymentVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
